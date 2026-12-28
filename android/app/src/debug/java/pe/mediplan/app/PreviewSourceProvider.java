package pe.mediplan.app;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

import pe.mediplan.domain.schedule.ManualCadence;
import pe.mediplan.domain.schedule.ManualScheduleDraft;
import pe.mediplan.domain.schedule.ManualScheduleEngine;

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
        return new PreviewSource(new ManualScheduleEngine(), example);
    }
}
