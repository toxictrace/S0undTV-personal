package p226Z0;

import java.util.ArrayList;
import java.util.List;
import p010B0.AbstractC0151i;
import p010B0.C0118I;
import p019C0.AbstractC0235h;
import p463y0.C7849G;

/* JADX INFO: renamed from: Z0.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3018e {

    /* JADX INFO: renamed from: a */
    public final List f12607a;

    /* JADX INFO: renamed from: b */
    public final int f12608b;

    /* JADX INFO: renamed from: c */
    public final int f12609c;

    /* JADX INFO: renamed from: d */
    public final int f12610d;

    /* JADX INFO: renamed from: e */
    public final int f12611e;

    /* JADX INFO: renamed from: f */
    public final int f12612f;

    /* JADX INFO: renamed from: g */
    public final int f12613g;

    /* JADX INFO: renamed from: h */
    public final int f12614h;

    /* JADX INFO: renamed from: i */
    public final int f12615i;

    /* JADX INFO: renamed from: j */
    public final int f12616j;

    /* JADX INFO: renamed from: k */
    public final float f12617k;

    /* JADX INFO: renamed from: l */
    public final String f12618l;

    private C3018e(List list, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f9, String str) {
        this.f12607a = list;
        this.f12608b = i8;
        this.f12609c = i9;
        this.f12610d = i10;
        this.f12611e = i11;
        this.f12612f = i12;
        this.f12613g = i13;
        this.f12614h = i14;
        this.f12615i = i15;
        this.f12616j = i16;
        this.f12617k = f9;
        this.f12618l = str;
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m13911a(C0118I c0118i) {
        int iM168b0 = c0118i.m168b0();
        int iM177h = c0118i.m177h();
        c0118i.m180j0(iM168b0);
        return AbstractC0151i.m484l(c0118i.m175g(), iM177h, iM168b0);
    }

    /* JADX INFO: renamed from: b */
    public static C3018e m13912b(C0118I c0118i) throws C7849G {
        String strM480h;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        float f9;
        int i14;
        int i15;
        try {
            c0118i.m180j0(4);
            int iM159T = (c0118i.m159T() & 3) + 1;
            if (iM159T == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iM159T2 = c0118i.m159T() & 31;
            for (int i16 = 0; i16 < iM159T2; i16++) {
                arrayList.add(m13911a(c0118i));
            }
            int iM159T3 = c0118i.m159T();
            for (int i17 = 0; i17 < iM159T3; i17++) {
                arrayList.add(m13911a(c0118i));
            }
            if (iM159T2 > 0) {
                AbstractC0235h.m mVarM875D = AbstractC0235h.m875D((byte[]) arrayList.get(0), AbstractC0235h.f760a.length, ((byte[]) arrayList.get(0)).length);
                int i18 = mVarM875D.f827f;
                int i19 = mVarM875D.f828g;
                int i20 = mVarM875D.f830i + 8;
                int i21 = mVarM875D.f831j + 8;
                int i22 = mVarM875D.f838q;
                int i23 = mVarM875D.f839r;
                int i24 = mVarM875D.f840s;
                int i25 = mVarM875D.f841t;
                float f10 = mVarM875D.f829h;
                strM480h = AbstractC0151i.m480h(mVarM875D.f822a, mVarM875D.f823b, mVarM875D.f824c);
                i12 = i24;
                i13 = i25;
                f9 = f10;
                i11 = i21;
                i14 = i22;
                i15 = i23;
                i8 = i18;
                i9 = i19;
                i10 = i20;
            } else {
                strM480h = null;
                i8 = -1;
                i9 = -1;
                i10 = -1;
                i11 = -1;
                i12 = -1;
                i13 = 16;
                f9 = 1.0f;
                i14 = -1;
                i15 = -1;
            }
            return new C3018e(arrayList, iM159T, i8, i9, i10, i11, i14, i15, i12, i13, f9, strM480h);
        } catch (ArrayIndexOutOfBoundsException e9) {
            throw C7849G.m36770a("Error parsing AVC config", e9);
        }
    }
}
