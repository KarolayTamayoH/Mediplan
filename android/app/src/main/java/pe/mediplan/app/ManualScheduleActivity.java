package pe.mediplan.app;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.view.WindowInsets;
import android.view.inputmethod.EditorInfo;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Map;

import pe.mediplan.domain.schedule.ManualCadence;
import pe.mediplan.domain.schedule.ManualScheduleContractKt;
import pe.mediplan.domain.schedule.ManualScheduleDraft;
import pe.mediplan.domain.schedule.ManualScheduleRequest;
import pe.mediplan.domain.schedule.ScheduleField;
import pe.mediplan.domain.schedule.ScheduleIssue;
import pe.mediplan.domain.schedule.SchedulePreview;

public final class ManualScheduleActivity extends Activity {
    private static final int TEXT_INPUT = InputType.TYPE_CLASS_TEXT
            | InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS;
    private static final DateTimeFormatter DATE_TIME = DateTimeFormatter
            .ofPattern("uuuu-MM-dd HH:mm").withResolverStyle(ResolverStyle.STRICT);
    private static final DateTimeFormatter TIME = DateTimeFormatter
            .ofPattern("HH:mm").withResolverStyle(ResolverStyle.STRICT);

    private final Map<ScheduleField, EditText> fields = new EnumMap<>(ScheduleField.class);
    private PreviewSource source;
    private ScrollView scroll;
    private EditText presentation;
    private Spinner cadenceType;
    private TextView cadenceLabel;
    private TextView status;
    private LinearLayout review;
    private TextView reviewDetails;
    private LinearLayout preview;
    private ManualScheduleRequest pendingReview;

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);
        source = PreviewSourceProvider.create(Instant.now());
        scroll = new ScrollView(this);
        // Keep the draft in view memory and out of Android autofill or saved instance state.
        scroll.setImportantForAutofill(View.IMPORTANT_FOR_AUTOFILL_NO_EXCLUDE_DESCENDANTS);
        LinearLayout content = column();
        int margin = dp(20);
        content.setPadding(margin, margin, margin, margin);
        scroll.addView(content);
        if (Build.VERSION.SDK_INT >= 30) {
            scroll.setOnApplyWindowInsetsListener((view, insets) -> {
                var safe = insets.getInsets(WindowInsets.Type.systemBars()
                        | WindowInsets.Type.displayCutout() | WindowInsets.Type.ime());
                view.setPadding(safe.left, safe.top, safe.right, safe.bottom);
                return insets;
            });
        } else {
            scroll.setFitsSystemWindows(true);
        }
        setContentView(scroll);

        heading(content, R.string.manual_title, 28);
        paragraph(content, R.string.manual_intro);
        if (source.example != null) {
            button(content, R.string.manual_example_button, this::loadExample);
        }

        field(content, ScheduleField.MEDICATION, R.string.manual_medication, TEXT_INPUT);
        field(content, ScheduleField.AMOUNT, R.string.manual_amount,
                InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        field(content, ScheduleField.UNIT, R.string.manual_unit, TEXT_INPUT);
        field(content, ScheduleField.ROUTE, R.string.manual_route, TEXT_INPUT);
        presentation = field(content, null, R.string.manual_presentation, TEXT_INPUT);
        field(content, ScheduleField.START, R.string.manual_start, TEXT_INPUT);
        field(content, ScheduleField.ZONE, R.string.manual_zone, TEXT_INPUT);
        field(content, ScheduleField.DOSE_COUNT, R.string.manual_count, InputType.TYPE_CLASS_NUMBER);
        createCadenceInputs(content);
        paragraph(content, R.string.manual_supported_schedules);

        status = paragraph(content, 0);
        status.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE);
        button(content, R.string.manual_review_button, this::showReview);

        review = column();
        content.addView(review);
        heading(review, R.string.manual_review_title, 22);
        reviewDetails = paragraph(review, 0);
        button(review, R.string.manual_confirm_button, this::showPreview);
        review.setVisibility(View.GONE);

        preview = column();
        content.addView(preview);
        preview.setVisibility(View.GONE);
    }

    private void createCadenceInputs(LinearLayout content) {
        TextView label = paragraph(content, R.string.manual_cadence);
        cadenceType = new Spinner(this);
        cadenceType.setId(View.generateViewId());
        cadenceType.setSaveEnabled(false);
        label.setLabelFor(cadenceType.getId());
        ArrayAdapter<CharSequence> choices = ArrayAdapter.createFromResource(
                this, R.array.manual_cadence_choices, android.R.layout.simple_spinner_item);
        choices.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        cadenceType.setAdapter(choices);
        content.addView(cadenceType, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(52)));

        cadenceLabel = paragraph(content, R.string.manual_interval);
        addField(content, ScheduleField.CADENCE, cadenceLabel, TEXT_INPUT);
        cadenceType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                cadenceLabel.setText(position == 0
                        ? R.string.manual_interval : R.string.manual_local_times);
                invalidateReview();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void showReview() {
        invalidateReview();
        EditText firstInvalid = null;
        for (ScheduleField field : ScheduleField.values()) {
            EditText input = fields.get(field);
            if (input != null && value(field).isEmpty()) {
                input.setError(getText(R.string.manual_error_required));
                if (firstInvalid == null) firstInvalid = input;
            }
        }
        if (firstInvalid != null) {
            status.setText(R.string.manual_error_form);
            firstInvalid.requestFocus();
            return;
        }
        try {
            ManualScheduleDraft draft = new ManualScheduleDraft(
                    value(ScheduleField.MEDICATION),
                    parse(ScheduleField.AMOUNT, this::parseAmount),
                    value(ScheduleField.UNIT),
                    value(ScheduleField.ROUTE),
                    presentation.getText().toString().trim(),
                    parse(ScheduleField.START, raw -> LocalDateTime.parse(raw, DATE_TIME)),
                    parse(ScheduleField.ZONE, raw -> {
                        if (!ZoneId.getAvailableZoneIds().contains(raw)) {
                            throw new IllegalArgumentException("Unsupported zone");
                        }
                        return ZoneId.of(raw);
                    }),
                    parse(ScheduleField.CADENCE, this::parseCadence),
                    parse(ScheduleField.DOSE_COUNT, raw ->
                            parsePositiveInt(raw, ManualScheduleContractKt.MAX_MANUAL_DOSES)));
            pendingReview = new ManualScheduleRequest(draft, false, Instant.now());
            renderReview(draft);
        } catch (InvalidField error) {
            markField(error.field, getText(R.string.manual_error_format));
        }
    }

    private BigDecimal parseAmount(String raw) {
        if (!raw.matches("[0-9]+([.,][0-9]+)?")) {
            throw new NumberFormatException();
        }
        BigDecimal amount = new BigDecimal(raw.replace(',', '.'));
        if (amount.signum() <= 0) throw new NumberFormatException();
        return amount;
    }

    private ManualCadence parseCadence(String raw) {
        if (cadenceType.getSelectedItemPosition() == 0) {
            return new ManualCadence.EveryHours(parsePositiveInt(raw, Integer.MAX_VALUE));
        }
        ArrayList<LocalTime> times = new ArrayList<>();
        for (String time : raw.split(",", -1)) {
            times.add(LocalTime.parse(time.trim(), TIME));
        }
        return new ManualCadence.AtLocalTimes(times);
    }

    private static int parsePositiveInt(String raw, int maximum) {
        if (!raw.matches("[0-9]+")) throw new NumberFormatException();
        int value = Integer.parseInt(raw);
        if (value < 1 || value > maximum) throw new NumberFormatException();
        return value;
    }

    private void renderReview(ManualScheduleDraft draft) {
        String cadence = draft.getCadence() instanceof ManualCadence.EveryHours interval
                ? getString(R.string.manual_review_interval, interval.getHours())
                : value(ScheduleField.CADENCE);
        String summary = getString(R.string.manual_review_details,
                draft.getMedication(), draft.getAmount().toPlainString(), draft.getUnit(),
                draft.getRoute(), cadence, DATE_TIME.format(draft.getStart()),
                draft.getZone().getId(), draft.getDoseCount());
        if (!draft.getPresentation().isEmpty()) {
            summary += "\n" + getString(R.string.manual_review_presentation, draft.getPresentation());
        }
        reviewDetails.setText(summary);
        review.setVisibility(View.VISIBLE);
        reveal(review);
    }

    private void showPreview() {
        if (pendingReview == null) return;

        preview.removeAllViews();
        preview.setVisibility(View.GONE);
        status.setText("");
        if (source.previewer == null) {
            status.setText(R.string.manual_engine_pending);
            return;
        }
        if (source.example != null && !source.example.equals(pendingReview.getDraft())) {
            status.setText(R.string.manual_example_only);
            return;
        }
        ManualScheduleRequest confirmed = new ManualScheduleRequest(
                pendingReview.getDraft(), true, pendingReview.getReferenceInstant());
        SchedulePreview result = source.previewer.preview(confirmed);
        if (result instanceof SchedulePreview.Blocked blocked) {
            invalidateReview();
            EditText firstInvalid = null;
            for (ScheduleIssue issue : blocked.getIssues()) {
                EditText input = fields.get(issue.getField());
                if (input != null) {
                    input.setError(issueMessage(issue));
                    if (firstInvalid == null) firstInvalid = input;
                }
            }
            status.setText(R.string.manual_error_review);
            if (firstInvalid != null) firstInvalid.requestFocus();
        } else if (result instanceof SchedulePreview.Ready ready) {
            heading(preview, R.string.manual_preview_title, 22);
            if (source.example != null) paragraph(preview, R.string.manual_example_preview);
            for (ZonedDateTime dose : ready.getDoses()) {
                TextView entry = paragraph(preview, 0);
                String offset = dose.getOffset().getTotalSeconds() == 0
                        ? "UTC" : "UTC" + dose.getOffset().getId();
                entry.setText(getString(R.string.manual_preview_row,
                        DATE_TIME.format(dose), dose.getZone().getId(), offset));
            }
            preview.setVisibility(View.VISIBLE);
            reveal(preview);
        }
    }

    private CharSequence issueMessage(ScheduleIssue issue) {
        return getText(switch (issue.getKind()) {
            case REQUIRED -> R.string.manual_error_required;
            case START_IN_PAST -> R.string.manual_error_past;
            case LIMIT_EXCEEDED -> R.string.manual_error_limit;
            case DUPLICATE_TIMES -> R.string.manual_error_duplicates;
            case START_NOT_IN_TIMES -> R.string.manual_error_schedule_start;
            case AMBIGUOUS_LOCAL_TIME, NONEXISTENT_LOCAL_TIME -> R.string.manual_error_civil_time;
            case DATE_OUT_OF_RANGE -> R.string.manual_error_date_range;
            case NOT_CONFIRMED, INVALID -> R.string.manual_error_format;
        });
    }

    private void loadExample() {
        var example = source.example;
        if (example == null) return;
        fields.get(ScheduleField.MEDICATION).setText(example.getMedication());
        fields.get(ScheduleField.AMOUNT).setText(example.getAmount().toPlainString());
        fields.get(ScheduleField.UNIT).setText(example.getUnit());
        fields.get(ScheduleField.ROUTE).setText(example.getRoute());
        presentation.setText(example.getPresentation());
        fields.get(ScheduleField.START).setText(DATE_TIME.format(example.getStart()));
        fields.get(ScheduleField.ZONE).setText(example.getZone().getId());
        fields.get(ScheduleField.DOSE_COUNT).setText(String.valueOf(example.getDoseCount()));
        cadenceType.setSelection(0);
        fields.get(ScheduleField.CADENCE).setText(
                String.valueOf(((ManualCadence.EveryHours) example.getCadence()).getHours()));
    }

    private void invalidateReview() {
        pendingReview = null;
        if (status != null) status.setText("");
        if (review != null) review.setVisibility(View.GONE);
        if (preview != null) {
            preview.removeAllViews();
            preview.setVisibility(View.GONE);
        }
    }

    private void markField(ScheduleField field, CharSequence message) {
        status.setText(R.string.manual_error_form);
        EditText input = fields.get(field);
        if (input != null) {
            input.setError(message);
            input.requestFocus();
        }
    }

    private String value(ScheduleField field) {
        return fields.get(field).getText().toString().trim();
    }

    private <T> T parse(ScheduleField field, java.util.function.Function<String, T> parser) {
        try {
            return parser.apply(value(field));
        } catch (IllegalArgumentException | java.time.DateTimeException error) {
            throw new InvalidField(field);
        }
    }

    private static final class InvalidField extends RuntimeException {
        final ScheduleField field;

        InvalidField(ScheduleField field) {
            this.field = field;
        }
    }

    private EditText field(LinearLayout parent, ScheduleField field, int labelId, int inputType) {
        return addField(parent, field, paragraph(parent, labelId), inputType);
    }

    private EditText addField(LinearLayout parent, ScheduleField field, TextView label, int inputType) {
        EditText input = new EditText(this);
        input.setId(View.generateViewId());
        input.setSaveEnabled(false);
        input.setSingleLine(true);
        input.setInputType(inputType);
        input.setImeOptions(EditorInfo.IME_FLAG_NO_PERSONALIZED_LEARNING);
        input.setMinHeight(dp(52));
        input.addTextChangedListener(new android.text.TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                input.setError(null);
                invalidateReview();
            }
            @Override public void afterTextChanged(android.text.Editable s) {}
        });
        label.setLabelFor(input.getId());
        parent.addView(input, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        if (field != null) fields.put(field, input);
        return input;
    }

    private void heading(LinearLayout parent, int label, int sizeSp) {
        TextView view = paragraph(parent, label);
        view.setTextSize(sizeSp);
        view.setTypeface(null, android.graphics.Typeface.BOLD);
        view.setAccessibilityHeading(true);
    }

    private TextView paragraph(LinearLayout parent, int label) {
        TextView view = new TextView(this);
        view.setTextSize(16);
        view.setPadding(0, dp(8), 0, dp(4));
        if (label != 0) view.setText(label);
        parent.addView(view);
        return view;
    }

    private void button(LinearLayout parent, int label, Runnable action) {
        Button button = new Button(this);
        button.setText(label);
        button.setAllCaps(false);
        button.setMinHeight(dp(48));
        button.setOnClickListener(view -> action.run());
        parent.addView(button, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
    }

    private LinearLayout column() {
        var column = new LinearLayout(this);
        column.setOrientation(LinearLayout.VERTICAL);
        return column;
    }

    private void reveal(LinearLayout section) {
        scroll.post(() -> scroll.smoothScrollTo(0, section.getTop()));
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
