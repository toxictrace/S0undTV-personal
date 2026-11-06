package p231Z5;

import java.util.List;
import java.util.Map;
import p141P5.C1976c;
import p141P5.C1981h;
import p141P5.C1986m;
import p141P5.C1990q;
import p141P5.C1992s;
import p141P5.EnumC1974a;
import p141P5.EnumC1978e;
import p141P5.EnumC1991r;
import p141P5.InterfaceC1988o;
import p204W5.C2698b;
import p204W5.C2701e;
import p204W5.C2703g;
import p241a6.C3284d;
import p253b6.C4312a;

/* JADX INFO: renamed from: Z5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3119a implements InterfaceC1988o {

    /* JADX INFO: renamed from: b */
    private static final C1992s[] f12853b = new C1992s[0];

    /* JADX INFO: renamed from: a */
    private final C3284d f12854a = new C3284d();

    /* JADX INFO: renamed from: c */
    private static C2698b m14221c(C2698b c2698b) throws C1986m {
        int[] iArrM12705o = c2698b.m12705o();
        int[] iArrM12701h = c2698b.m12701h();
        if (iArrM12705o == null || iArrM12701h == null) {
            throw C1986m.m9436a();
        }
        int iM14222d = m14222d(iArrM12705o, c2698b);
        int i8 = iArrM12705o[1];
        int i9 = iArrM12701h[1];
        int i10 = iArrM12705o[0];
        int i11 = ((iArrM12701h[0] - i10) + 1) / iM14222d;
        int i12 = ((i9 - i8) + 1) / iM14222d;
        if (i11 <= 0 || i12 <= 0) {
            throw C1986m.m9436a();
        }
        int i13 = iM14222d / 2;
        int i14 = i8 + i13;
        int i15 = i10 + i13;
        C2698b c2698b2 = new C2698b(i11, i12);
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = (i16 * iM14222d) + i14;
            for (int i18 = 0; i18 < i11; i18++) {
                if (c2698b.m12700g((i18 * iM14222d) + i15, i17)) {
                    c2698b2.m12710u(i18, i16);
                }
            }
        }
        return c2698b2;
    }

    /* JADX INFO: renamed from: d */
    private static int m14222d(int[] iArr, C2698b c2698b) throws C1986m {
        int iM12706p = c2698b.m12706p();
        int i8 = iArr[0];
        int i9 = iArr[1];
        while (i8 < iM12706p && c2698b.m12700g(i8, i9)) {
            i8++;
        }
        if (i8 == iM12706p) {
            throw C1986m.m9436a();
        }
        int i10 = i8 - iArr[0];
        if (i10 != 0) {
            return i10;
        }
        throw C1986m.m9436a();
    }

    @Override // p141P5.InterfaceC1988o
    /* JADX INFO: renamed from: a */
    public C1990q mo9431a(C1976c c1976c) {
        return mo9432b(c1976c, null);
    }

    @Override // p141P5.InterfaceC1988o
    /* JADX INFO: renamed from: b */
    public C1990q mo9432b(C1976c c1976c, Map map) throws C1986m, C1981h {
        C1992s[] c1992sArrM12743b;
        C2701e c2701eM14705b;
        if (map == null || !map.containsKey(EnumC1978e.PURE_BARCODE)) {
            C2703g c2703gM22613b = new C4312a(c1976c.m9411a()).m22613b();
            C2701e c2701eM14705b2 = this.f12854a.m14705b(c2703gM22613b.m12742a());
            c1992sArrM12743b = c2703gM22613b.m12743b();
            c2701eM14705b = c2701eM14705b2;
        } else {
            c2701eM14705b = this.f12854a.m14705b(m14221c(c1976c.m9411a()));
            c1992sArrM12743b = f12853b;
        }
        C1990q c1990q = new C1990q(c2701eM14705b.m12734k(), c2701eM14705b.m12730g(), c1992sArrM12743b, EnumC1974a.DATA_MATRIX);
        List listM12724a = c2701eM14705b.m12724a();
        if (listM12724a != null) {
            c1990q.m9445h(EnumC1991r.BYTE_SEGMENTS, listM12724a);
        }
        String strM12725b = c2701eM14705b.m12725b();
        if (strM12725b != null) {
            c1990q.m9445h(EnumC1991r.ERROR_CORRECTION_LEVEL, strM12725b);
        }
        c1990q.m9445h(EnumC1991r.ERRORS_CORRECTED, c2701eM14705b.m12727d());
        c1990q.m9445h(EnumC1991r.SYMBOLOGY_IDENTIFIER, "]d" + c2701eM14705b.m12733j());
        return c1990q;
    }

    @Override // p141P5.InterfaceC1988o
    public void reset() {
    }
}
