package pe.mediplan.app;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.Collections;

import pe.mediplan.domain.schedule.ManualCadence;
import pe.mediplan.domain.schedule.ManualScheduleDraft;
import pe.mediplan.domain.schedule.ScheduleField;
import pe.mediplan.domain.schedule.ScheduleIssue;
import pe.mediplan.domain.schedule.ScheduleIssueKind;
import pe.mediplan.domain.schedule.SchedulePreview;

final class PreviewSourceProvider {
    private PreviewSourceProvider() {}

    static PreviewSource create(Instant now) {
        ZoneId zone = ZoneId.of("America/Lima");
        LocalDateTime start = now.atZone(zone).toLocalDate().plusDays(1).atTime(8, 0);
        ManualScheduleDraft example = new ManualScheduleDraft(
                "Medicamento ficticio A",
                BigDecimal.ONE,
                "unidad ficticia",
                "vía ficticia",
                "",
                start,
                zone,
                new ManualCadence.EveryHours(8),
                3);
        ZonedDateTime first = start.atZone(zone);
        return new PreviewSource(request -> {
            if (!request.getConfirmed() || !example.equals(request.getDraft())) {
                return new SchedulePreview.Blocked(Collections.singletonList(
                        new ScheduleIssue(ScheduleField.CONFIRMATION, ScheduleIssueKind.NOT_CONFIRMED)));
            }
            if (first.toInstant().isBefore(request.getReferenceInstant())) {
                return new SchedulePreview.Blocked(Collections.singletonList(
                        new ScheduleIssue(ScheduleField.START, ScheduleIssueKind.START_IN_PAST)));
            }
            return new SchedulePreview.Ready(Arrays.asList(
                    first, start.toLocalDate().atTime(16, 0).atZone(zone),
                    start.toLocalDate().plusDays(1).atStartOfDay(zone)));
        }, example);
    }
}
