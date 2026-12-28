package pe.mediplan.app;

import java.time.Instant;

final class PreviewSourceProvider {
    private PreviewSourceProvider() {}

    static PreviewSource create(Instant now) {
        return new PreviewSource(null, null);
    }
}
