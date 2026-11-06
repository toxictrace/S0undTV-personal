package p154R0;

import p028D0.C0291k;
import p028D0.InterfaceC0287g;
import p086J4.AbstractC1315o;
import p463y0.C7889x;

/* JADX INFO: renamed from: R0.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2200d extends AbstractC2198b {

    /* JADX INFO: renamed from: k */
    public final long f9292k;

    public AbstractC2200d(InterfaceC0287g interfaceC0287g, C0291k c0291k, C7889x c7889x, int i8, Object obj, long j8, long j9, long j10, String str) {
        super(interfaceC0287g, c0291k, 1, c7889x, i8, obj, j8, j9, str);
        AbstractC1315o.m5662p(c7889x);
        this.f9292k = j10;
    }

    /* JADX INFO: renamed from: g */
    public long m10352g() {
        long j8 = this.f9292k;
        if (j8 != -1) {
            return j8 + 1;
        }
        return -1L;
    }
}
