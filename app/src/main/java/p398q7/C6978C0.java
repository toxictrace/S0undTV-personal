package p398q7;

import java.util.concurrent.CancellationException;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: q7.C0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6978C0 extends CancellationException {

    /* JADX INFO: renamed from: n */
    private final transient InterfaceC6976B0 f30665n;

    public C6978C0(String str, Throwable th, InterfaceC6976B0 interfaceC6976B0) {
        super(str);
        this.f30665n = interfaceC6976B0;
        if (th != null) {
            initCause(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC6976B0 m33060a() {
        InterfaceC6976B0 interfaceC6976B0 = this.f30665n;
        return interfaceC6976B0 == null ? C7000N0.f30695o : interfaceC6976B0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6978C0)) {
            return false;
        }
        C6978C0 c6978c0 = (C6978C0) obj;
        return AbstractC6232n.m30999a(c6978c0.getMessage(), getMessage()) && AbstractC6232n.m30999a(c6978c0.m33060a(), m33060a()) && AbstractC6232n.m30999a(c6978c0.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        AbstractC6232n.m31000b(message);
        int iHashCode = message.hashCode() * 31;
        InterfaceC6976B0 interfaceC6976B0M33060a = m33060a();
        int iHashCode2 = (iHashCode + (interfaceC6976B0M33060a != null ? interfaceC6976B0M33060a.hashCode() : 0)) * 31;
        Throwable cause = getCause();
        return iHashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + m33060a();
    }
}
