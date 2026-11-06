package p378o6;

import java.util.List;
import java.util.Map;
import p141P5.C1976c;
import p141P5.C1977d;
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
import p388p6.C6916e;
import p388p6.C6920i;
import p397q6.C6969c;

/* JADX INFO: renamed from: o6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C6797a implements InterfaceC1988o {

    /* JADX INFO: renamed from: b */
    private static final C1992s[] f29666b = new C1992s[0];

    /* JADX INFO: renamed from: a */
    private final C6916e f29667a = new C6916e();

    /* JADX INFO: renamed from: c */
    private static C2698b m32496c(C2698b c2698b) throws C1986m {
        int[] iArrM12705o = c2698b.m12705o();
        int[] iArrM12701h = c2698b.m12701h();
        if (iArrM12705o == null || iArrM12701h == null) {
            throw C1986m.m9436a();
        }
        float fM32497d = m32497d(iArrM12705o, c2698b);
        int i8 = iArrM12705o[1];
        int i9 = iArrM12701h[1];
        int i10 = iArrM12705o[0];
        int i11 = iArrM12701h[0];
        if (i10 >= i11 || i8 >= i9) {
            throw C1986m.m9436a();
        }
        int i12 = i9 - i8;
        if (i12 != i11 - i10 && (i11 = i10 + i12) >= c2698b.m12706p()) {
            throw C1986m.m9436a();
        }
        int iRound = Math.round(((i11 - i10) + 1) / fM32497d);
        int iRound2 = Math.round((i12 + 1) / fM32497d);
        if (iRound <= 0 || iRound2 <= 0) {
            throw C1986m.m9436a();
        }
        if (iRound2 != iRound) {
            throw C1986m.m9436a();
        }
        int i13 = (int) (fM32497d / 2.0f);
        int i14 = i8 + i13;
        int i15 = i10 + i13;
        int i16 = (((int) ((iRound - 1) * fM32497d)) + i15) - i11;
        if (i16 > 0) {
            if (i16 > i13) {
                throw C1986m.m9436a();
            }
            i15 -= i16;
        }
        int i17 = (((int) ((iRound2 - 1) * fM32497d)) + i14) - i9;
        if (i17 > 0) {
            if (i17 > i13) {
                throw C1986m.m9436a();
            }
            i14 -= i17;
        }
        C2698b c2698b2 = new C2698b(iRound, iRound2);
        for (int i18 = 0; i18 < iRound2; i18++) {
            int i19 = ((int) (i18 * fM32497d)) + i14;
            for (int i20 = 0; i20 < iRound; i20++) {
                if (c2698b.m12700g(((int) (i20 * fM32497d)) + i15, i19)) {
                    c2698b2.m12710u(i20, i18);
                }
            }
        }
        return c2698b2;
    }

    /* JADX INFO: renamed from: d */
    private static float m32497d(int[] iArr, C2698b c2698b) throws C1986m {
        int iM12703j = c2698b.m12703j();
        int iM12706p = c2698b.m12706p();
        int i8 = iArr[0];
        boolean z8 = true;
        int i9 = iArr[1];
        int i10 = 0;
        while (i8 < iM12706p && i9 < iM12703j) {
            if (z8 != c2698b.m12700g(i8, i9)) {
                i10++;
                if (i10 == 5) {
                    break;
                }
                z8 = !z8;
            }
            i8++;
            i9++;
        }
        if (i8 == iM12706p || i9 == iM12703j) {
            throw C1986m.m9436a();
        }
        return (i8 - iArr[0]) / 7.0f;
    }

    @Override // p141P5.InterfaceC1988o
    /* JADX INFO: renamed from: a */
    public C1990q mo9431a(C1976c c1976c) {
        return mo9432b(c1976c, null);
    }

    @Override // p141P5.InterfaceC1988o
    /* JADX INFO: renamed from: b */
    public final C1990q mo9432b(C1976c c1976c, Map map) throws C1986m, C1981h, C1977d {
        C1992s[] c1992sArrM12743b;
        C2701e c2701eM32831b;
        if (map == null || !map.containsKey(EnumC1978e.PURE_BARCODE)) {
            C2703g c2703gM33013e = new C6969c(c1976c.m9411a()).m33013e(map);
            C2701e c2701eM32831b2 = this.f29667a.m32831b(c2703gM33013e.m12742a(), map);
            c1992sArrM12743b = c2703gM33013e.m12743b();
            c2701eM32831b = c2701eM32831b2;
        } else {
            c2701eM32831b = this.f29667a.m32831b(m32496c(c1976c.m9411a()), map);
            c1992sArrM12743b = f29666b;
        }
        if (c2701eM32831b.m12729f() instanceof C6920i) {
            ((C6920i) c2701eM32831b.m12729f()).m32844a(c1992sArrM12743b);
        }
        C1990q c1990q = new C1990q(c2701eM32831b.m12734k(), c2701eM32831b.m12730g(), c1992sArrM12743b, EnumC1974a.QR_CODE);
        List listM12724a = c2701eM32831b.m12724a();
        if (listM12724a != null) {
            c1990q.m9445h(EnumC1991r.BYTE_SEGMENTS, listM12724a);
        }
        String strM12725b = c2701eM32831b.m12725b();
        if (strM12725b != null) {
            c1990q.m9445h(EnumC1991r.ERROR_CORRECTION_LEVEL, strM12725b);
        }
        if (c2701eM32831b.m12735l()) {
            c1990q.m9445h(EnumC1991r.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(c2701eM32831b.m12732i()));
            c1990q.m9445h(EnumC1991r.STRUCTURED_APPEND_PARITY, Integer.valueOf(c2701eM32831b.m12731h()));
        }
        c1990q.m9445h(EnumC1991r.ERRORS_CORRECTED, c2701eM32831b.m12727d());
        c1990q.m9445h(EnumC1991r.SYMBOLOGY_IDENTIFIER, "]Q" + c2701eM32831b.m12733j());
        return c1990q;
    }

    @Override // p141P5.InterfaceC1988o
    public void reset() {
    }
}
