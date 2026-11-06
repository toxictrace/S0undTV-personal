package p262c5;

import androidx.privacysandbox.ads.adservices.measurement.ExecutorC4044k;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import p386p4.AbstractC6895l;
import p386p4.AbstractC6898o;
import p386p4.C6885b;
import p386p4.C6896m;
import p386p4.InterfaceC6886c;

/* JADX INFO: renamed from: c5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4348b {

    /* JADX INFO: renamed from: a */
    private static final Executor f20244a = new ExecutorC4044k();

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ AbstractC6895l m22772a(C6896m c6896m, AtomicBoolean atomicBoolean, C6885b c6885b, AbstractC6895l abstractC6895l) {
        if (abstractC6895l.mo32770m()) {
            c6896m.m32786d(abstractC6895l.mo32767j());
        } else if (abstractC6895l.mo32766i() != null) {
            c6896m.m32785c(abstractC6895l.mo32766i());
        } else if (atomicBoolean.getAndSet(true)) {
            c6885b.m32779a();
        }
        return AbstractC6898o.m32791e(null);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC6895l m22773b(AbstractC6895l abstractC6895l, AbstractC6895l abstractC6895l2) {
        final C6885b c6885b = new C6885b();
        final C6896m c6896m = new C6896m(c6885b.m32780b());
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        InterfaceC6886c interfaceC6886c = new InterfaceC6886c() { // from class: c5.a
            @Override // p386p4.InterfaceC6886c
            /* JADX INFO: renamed from: a */
            public final Object mo736a(AbstractC6895l abstractC6895l3) {
                return AbstractC4348b.m22772a(c6896m, atomicBoolean, c6885b, abstractC6895l3);
            }
        };
        Executor executor = f20244a;
        abstractC6895l.mo32765h(executor, interfaceC6886c);
        abstractC6895l2.mo32765h(executor, interfaceC6886c);
        return c6896m.m32783a();
    }
}
