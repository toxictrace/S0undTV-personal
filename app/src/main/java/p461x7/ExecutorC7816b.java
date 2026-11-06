package p461x7;

import java.util.concurrent.Executor;
import p205W6.C2722j;
import p205W6.InterfaceC2721i;
import p352l7.AbstractC6584d;
import p398q7.AbstractC6993K;
import p398q7.AbstractC7069s0;
import p443v7.AbstractC7616F;
import p443v7.AbstractC7618H;

/* JADX INFO: renamed from: x7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorC7816b extends AbstractC7069s0 implements Executor {

    /* JADX INFO: renamed from: q */
    public static final ExecutorC7816b f34062q = new ExecutorC7816b();

    /* JADX INFO: renamed from: r */
    private static final AbstractC6993K f34063r = AbstractC6993K.m33182i1(C7825k.f34080p, AbstractC7618H.m35197e("kotlinx.coroutines.io.parallelism", AbstractC6584d.m32088b(64, AbstractC7616F.m35183a()), 0, 0, 12, null), null, 2, null);

    private ExecutorC7816b() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: d1 */
    public void mo21992d1(InterfaceC2721i interfaceC2721i, Runnable runnable) {
        f34063r.mo21992d1(interfaceC2721i, runnable);
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: e1 */
    public void mo33183e1(InterfaceC2721i interfaceC2721i, Runnable runnable) {
        f34063r.mo33183e1(interfaceC2721i, runnable);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        mo21992d1(C2722j.f11421n, runnable);
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: h1 */
    public AbstractC6993K mo33185h1(int i8, String str) {
        return C7825k.f34080p.mo33185h1(i8, str);
    }

    @Override // p398q7.AbstractC6993K
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // p398q7.AbstractC7069s0
    /* JADX INFO: renamed from: j1 */
    public Executor mo33384j1() {
        return this;
    }
}
