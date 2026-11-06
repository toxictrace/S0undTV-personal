package p434u7;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: u7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7456a extends CancellationException {

    /* JADX INFO: renamed from: n */
    public final transient Object f32468n;

    public C7456a(Object obj) {
        super("Flow was aborted, no more elements needed");
        this.f32468n = obj;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
