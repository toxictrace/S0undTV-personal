package p425t7;

import p205W6.InterfaceC2717e;
import p434u7.AbstractC7459d;

/* JADX INFO: renamed from: t7.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7374A extends AbstractC7459d {

    /* JADX INFO: renamed from: a */
    public long f31906a = -1;

    /* JADX INFO: renamed from: b */
    public InterfaceC2717e f31907b;

    @Override // p434u7.AbstractC7459d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo34706a(C7404y c7404y) {
        if (this.f31906a >= 0) {
            return false;
        }
        this.f31906a = c7404y.m34827W();
        return true;
    }

    @Override // p434u7.AbstractC7459d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceC2717e[] mo34707b(C7404y c7404y) {
        long j8 = this.f31906a;
        this.f31906a = -1L;
        this.f31907b = null;
        return c7404y.m34826V(j8);
    }
}
