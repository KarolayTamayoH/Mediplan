package pe.mediplan.app;

import pe.mediplan.domain.schedule.ManualScheduleDraft;
import pe.mediplan.domain.schedule.ManualSchedulePreviewer;

final class PreviewSource {
    final ManualSchedulePreviewer previewer;
    final ManualScheduleDraft example;

    PreviewSource(ManualSchedulePreviewer previewer, ManualScheduleDraft example) {
        this.previewer = previewer;
        this.example = example;
    }
}
