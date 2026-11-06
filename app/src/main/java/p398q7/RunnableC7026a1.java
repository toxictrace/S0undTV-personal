package p398q7;

import p205W6.InterfaceC2717e;
import p443v7.C7611A;

/* JADX INFO: renamed from: q7.a1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class RunnableC7026a1 extends C7611A implements Runnable {

    /* JADX INFO: renamed from: r */
    public final long f30716r;

    public RunnableC7026a1(long j8, InterfaceC2717e interfaceC2717e) {
        super(interfaceC2717e.getContext(), interfaceC2717e);
        this.f30716r = j8;
    }

    @Override // p398q7.AbstractC7024a, p398q7.C6988H0
    /* JADX INFO: renamed from: o0 */
    public String mo33139o0() {
        return super.mo33139o0() + "(timeMillis=" + this.f30716r + ')';
    }

    @Override // java.lang.Runnable
    public void run() {
        m33119D(AbstractC7029b1.m33245a(this.f30716r, AbstractC7022Z.m33235b(getContext()), this));
    }
}
