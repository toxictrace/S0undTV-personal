package p226Z0;

import java.util.Collections;
import java.util.List;
import p010B0.AbstractC0151i;
import p010B0.C0118I;
import p019C0.AbstractC0235h;
import p463y0.C7849G;

/* JADX INFO: renamed from: Z0.J */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2995J {

    /* JADX INFO: renamed from: a */
    public final List f12494a;

    /* JADX INFO: renamed from: b */
    public final int f12495b;

    /* JADX INFO: renamed from: c */
    public final int f12496c;

    /* JADX INFO: renamed from: d */
    public final int f12497d;

    /* JADX INFO: renamed from: e */
    public final int f12498e;

    /* JADX INFO: renamed from: f */
    public final int f12499f;

    /* JADX INFO: renamed from: g */
    public final int f12500g;

    /* JADX INFO: renamed from: h */
    public final int f12501h;

    /* JADX INFO: renamed from: i */
    public final int f12502i;

    /* JADX INFO: renamed from: j */
    public final int f12503j;

    /* JADX INFO: renamed from: k */
    public final int f12504k;

    /* JADX INFO: renamed from: l */
    public final int f12505l;

    /* JADX INFO: renamed from: m */
    public final int f12506m;

    /* JADX INFO: renamed from: n */
    public final float f12507n;

    /* JADX INFO: renamed from: o */
    public final int f12508o;

    /* JADX INFO: renamed from: p */
    public final String f12509p;

    /* JADX INFO: renamed from: q */
    public final AbstractC0235h.k f12510q;

    private C2995J(List list, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, float f9, int i20, String str, AbstractC0235h.k kVar) {
        this.f12494a = list;
        this.f12495b = i8;
        this.f12496c = i9;
        this.f12497d = i10;
        this.f12498e = i11;
        this.f12499f = i12;
        this.f12500g = i13;
        this.f12501h = i14;
        this.f12502i = i15;
        this.f12503j = i16;
        this.f12504k = i17;
        this.f12505l = i18;
        this.f12506m = i19;
        this.f12507n = f9;
        this.f12508o = i20;
        this.f12509p = str;
        this.f12510q = kVar;
    }

    /* JADX INFO: renamed from: a */
    public static C2995J m13842a(C0118I c0118i) {
        return m13843b(c0118i, false, null);
    }

    /* JADX INFO: renamed from: b */
    private static C2995J m13843b(C0118I c0118i, boolean z8, AbstractC0235h.k kVar) throws C7849G {
        boolean z9;
        int i8;
        AbstractC0235h.g gVarM905u;
        try {
            if (z8) {
                c0118i.m180j0(4);
            } else {
                c0118i.m180j0(21);
            }
            int iM159T = c0118i.m159T() & 3;
            int iM159T2 = c0118i.m159T();
            int iM177h = c0118i.m177h();
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                z9 = true;
                if (i10 >= iM159T2) {
                    break;
                }
                c0118i.m180j0(1);
                int iM168b0 = c0118i.m168b0();
                for (int i12 = 0; i12 < iM168b0; i12++) {
                    int iM168b1 = c0118i.m168b0();
                    i11 += iM168b1 + 4;
                    c0118i.m180j0(iM168b1);
                }
                i10++;
            }
            c0118i.m179i0(iM177h);
            byte[] bArr = new byte[i11];
            AbstractC0235h.k kVar2 = kVar;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            int i20 = -1;
            int i21 = -1;
            int i22 = -1;
            int i23 = -1;
            int i24 = -1;
            float f9 = 1.0f;
            String strM482j = null;
            int i25 = 0;
            int i26 = 0;
            while (i25 < iM159T2) {
                int iM159T3 = c0118i.m159T() & 63;
                int iM168b2 = c0118i.m168b0();
                int i27 = i9;
                AbstractC0235h.k kVarM910z = kVar2;
                while (i27 < iM168b2) {
                    int iM168b3 = c0118i.m168b0();
                    boolean z10 = z9;
                    byte[] bArr2 = AbstractC0235h.f760a;
                    int i28 = iM159T;
                    System.arraycopy(bArr2, i9, bArr, i26, bArr2.length);
                    int length = i26 + bArr2.length;
                    System.arraycopy(c0118i.m175g(), c0118i.m177h(), bArr, length, iM168b3);
                    if (iM159T3 == 32 && i27 == 0) {
                        kVarM910z = AbstractC0235h.m910z(bArr, length, length + iM168b3);
                        i8 = iM159T2;
                    } else {
                        if (iM159T3 == 33 && i27 == 0) {
                            AbstractC0235h.h hVarM906v = AbstractC0235h.m906v(bArr, length, length + iM168b3, kVarM910z);
                            i13 = hVarM906v.f794b + 1;
                            i14 = hVarM906v.f800h;
                            int i29 = hVarM906v.f801i;
                            int i30 = hVarM906v.f802j;
                            i8 = iM159T2;
                            int i31 = hVarM906v.f803k;
                            i18 = hVarM906v.f797e + 8;
                            i19 = hVarM906v.f798f + 8;
                            int i32 = hVarM906v.f806n;
                            int i33 = hVarM906v.f807o;
                            int i34 = hVarM906v.f808p;
                            float f10 = hVarM906v.f804l;
                            int i35 = hVarM906v.f805m;
                            AbstractC0235h.c cVar = hVarM906v.f795c;
                            if (cVar != null) {
                                strM482j = AbstractC0151i.m482j(cVar.f769a, cVar.f770b, cVar.f771c, cVar.f772d, cVar.f773e, cVar.f774f);
                            }
                            f9 = f10;
                            i24 = i35;
                            i21 = i33;
                            i22 = i34;
                            i17 = i31;
                            i20 = i32;
                            i16 = i30;
                            i15 = i29;
                        } else {
                            i8 = iM159T2;
                            if (iM159T3 == 39 && i27 == 0 && (gVarM905u = AbstractC0235h.m905u(bArr, length, length + iM168b3)) != null && kVarM910z != null) {
                                i9 = 0;
                                i23 = gVarM905u.f787d == ((AbstractC0235h.a) kVarM910z.f815b.get(0)).f765b ? 4 : 5;
                            }
                        }
                        i9 = 0;
                    }
                    i26 = length + iM168b3;
                    c0118i.m180j0(iM168b3);
                    i27++;
                    z9 = z10;
                    iM159T = i28;
                    iM159T2 = i8;
                }
                i25++;
                kVar2 = kVarM910z;
            }
            return new C2995J(i11 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iM159T + 1, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, f9, i24, strM482j, kVar2);
        } catch (ArrayIndexOutOfBoundsException e9) {
            StringBuilder sb = new StringBuilder();
            sb.append("Error parsing");
            sb.append(z8 ? "L-HEVC config" : "HEVC config");
            throw C7849G.m36770a(sb.toString(), e9);
        }
    }

    /* JADX INFO: renamed from: c */
    public static C2995J m13844c(C0118I c0118i, AbstractC0235h.k kVar) {
        return m13843b(c0118i, true, kVar);
    }
}
