package p215X7;

import java.util.logging.Handler;
import java.util.logging.LogRecord;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: X7.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2881i extends Handler {

    /* JADX INFO: renamed from: a */
    public static final C2881i f11943a = new C2881i();

    private C2881i() {
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord logRecord) {
        AbstractC6232n.m31003e(logRecord, "record");
        C2880h c2880h = C2880h.f11940a;
        String loggerName = logRecord.getLoggerName();
        AbstractC6232n.m31002d(loggerName, "getLoggerName(...)");
        int iM13442b = AbstractC2882j.m13442b(logRecord);
        String message = logRecord.getMessage();
        AbstractC6232n.m31002d(message, "getMessage(...)");
        c2880h.m13439a(loggerName, iM13442b, message, logRecord.getThrown());
    }

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }
}
