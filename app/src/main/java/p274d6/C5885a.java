package p274d6;

import java.util.Map;
import p141P5.C1976c;
import p141P5.C1977d;
import p141P5.C1981h;
import p141P5.C1986m;
import p141P5.C1990q;
import p141P5.C1992s;
import p141P5.EnumC1974a;
import p141P5.EnumC1991r;
import p141P5.InterfaceC1988o;
import p204W5.C2698b;
import p204W5.C2701e;
import p284e6.C6022c;

/* JADX INFO: renamed from: d6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5885a implements InterfaceC1988o {

    /* JADX INFO: renamed from: b */
    private static final C1992s[] f26367b = new C1992s[0];

    /* JADX INFO: renamed from: a */
    private final C6022c f26368a = new C6022c();

    /* JADX INFO: renamed from: c */
    private static C2698b m29543c(C2698b c2698b) throws C1986m {
        int[] iArrM12702i = c2698b.m12702i();
        if (iArrM12702i == null) {
            throw C1986m.m9436a();
        }
        int i8 = iArrM12702i[0];
        int i9 = iArrM12702i[1];
        int i10 = iArrM12702i[2];
        int i11 = iArrM12702i[3];
        C2698b c2698b2 = new C2698b(30, 33);
        for (int i12 = 0; i12 < 33; i12++) {
            int iMin = Math.min(((i12 * i11) + (i11 / 2)) / 33, i11 - 1) + i9;
            for (int i13 = 0; i13 < 30; i13++) {
                if (c2698b.m12700g(Math.min((((i13 * i10) + (i10 / 2)) + (((i12 & 1) * i10) / 2)) / 30, i10 - 1) + i8, iMin)) {
                    c2698b2.m12710u(i13, i12);
                }
            }
        }
        return c2698b2;
    }

    @Override // p141P5.InterfaceC1988o
    /* JADX INFO: renamed from: a */
    public C1990q mo9431a(C1976c c1976c) {
        return mo9432b(c1976c, null);
    }

    @Override // p141P5.InterfaceC1988o
    /* JADX INFO: renamed from: b */
    public C1990q mo9432b(C1976c c1976c, Map map) throws C1986m, C1981h, C1977d {
        C2701e c2701eM30408b = this.f26368a.m30408b(m29543c(c1976c.m9411a()), map);
        C1990q c1990q = new C1990q(c2701eM30408b.m12734k(), c2701eM30408b.m12730g(), f26367b, EnumC1974a.MAXICODE);
        c1990q.m9445h(EnumC1991r.ERRORS_CORRECTED, c2701eM30408b.m12727d());
        String strM12725b = c2701eM30408b.m12725b();
        if (strM12725b != null) {
            c1990q.m9445h(EnumC1991r.ERROR_CORRECTION_LEVEL, strM12725b);
        }
        return c1990q;
    }

    @Override // p141P5.InterfaceC1988o
    public void reset() {
    }
}
