package pe.mediplan.app;

import java.time.Instant;

import pe.mediplan.domain.schedule.ManualScheduleEngine;

final class PreviewSourceProvider {
    private PreviewSourceProvider() {}

    static PreviewSource create(Instant now) {
        return new PreviewSource(new ManualScheduleEngine(), null);
    }
}
