package p231Z5;

import android.support.v4.media.session.AbstractC3307b;
import java.nio.charset.Charset;
import java.util.Map;
import p141P5.EnumC1974a;
import p141P5.EnumC1980g;
import p141P5.InterfaceC1994u;
import p204W5.C2698b;
import p263c6.AbstractC4364i;
import p263c6.AbstractC4365j;
import p263c6.AbstractC4366k;
import p263c6.C4360e;
import p263c6.C4367l;
import p263c6.EnumC4368m;
import p406r6.C7147b;

/* JADX INFO: renamed from: Z5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3120b implements InterfaceC1994u {
    /* JADX INFO: renamed from: b */
    private static C2698b m14223b(C7147b c7147b, int i8, int i9) {
        C2698b c2698b;
        int iM33683e = c7147b.m33683e();
        int iM33682d = c7147b.m33682d();
        int iMax = Math.max(i8, iM33683e);
        int iMax2 = Math.max(i9, iM33682d);
        int iMin = Math.min(iMax / iM33683e, iMax2 / iM33682d);
        int i10 = (iMax - (iM33683e * iMin)) / 2;
        int i11 = (iMax2 - (iM33682d * iMin)) / 2;
        if (i9 < iM33682d || i8 < iM33683e) {
            c2698b = new C2698b(iM33683e, iM33682d);
            i10 = 0;
            i11 = 0;
        } else {
            c2698b = new C2698b(i8, i9);
        }
        c2698b.m12696b();
        int i12 = 0;
        while (i12 < iM33682d) {
            int i13 = i10;
            int i14 = 0;
            while (i14 < iM33683e) {
                if (c7147b.m33680b(i14, i12) == 1) {
                    c2698b.m12711w(i13, i11, iMin, iMin);
                }
                i14++;
                i13 += iMin;
            }
            i12++;
            i11 += iMin;
        }
        return c2698b;
    }

    /* JADX INFO: renamed from: c */
    private static C2698b m14224c(C4360e c4360e, C4367l c4367l, int i8, int i9) {
        int iM22930h = c4367l.m22930h();
        int iM22929g = c4367l.m22929g();
        C7147b c7147b = new C7147b(c4367l.m22932j(), c4367l.m22931i());
        int i10 = 0;
        for (int i11 = 0; i11 < iM22929g; i11++) {
            if (i11 % c4367l.f20298e == 0) {
                int i12 = 0;
                for (int i13 = 0; i13 < c4367l.m22932j(); i13++) {
                    c7147b.m33685g(i12, i10, i13 % 2 == 0);
                    i12++;
                }
                i10++;
            }
            int i14 = 0;
            for (int i15 = 0; i15 < iM22930h; i15++) {
                if (i15 % c4367l.f20297d == 0) {
                    c7147b.m33685g(i14, i10, true);
                    i14++;
                }
                c7147b.m33685g(i14, i10, c4360e.m22829e(i15, i11));
                int i16 = i14 + 1;
                int i17 = c4367l.f20297d;
                if (i15 % i17 == i17 - 1) {
                    c7147b.m33685g(i16, i10, i11 % 2 == 0);
                    i14 += 2;
                } else {
                    i14 = i16;
                }
            }
            int i18 = i10 + 1;
            int i19 = c4367l.f20298e;
            if (i11 % i19 == i19 - 1) {
                int i20 = 0;
                for (int i21 = 0; i21 < c4367l.m22932j(); i21++) {
                    c7147b.m33685g(i20, i18, true);
                    i20++;
                }
                i10 += 2;
            } else {
                i10 = i18;
            }
        }
        return m14223b(c7147b, i8, i9);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    @Override // p141P5.InterfaceC1994u
    /* JADX INFO: renamed from: a */
    public C2698b mo9435a(String str, EnumC1974a enumC1974a, int i8, int i9, Map map) {
        String strM22857b;
        EnumC1980g enumC1980g;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (enumC1974a != EnumC1974a.DATA_MATRIX) {
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got " + enumC1974a);
        }
        if (i8 < 0 || i9 < 0) {
            throw new IllegalArgumentException("Requested dimensions can't be negative: " + i8 + 'x' + i9);
        }
        EnumC4368m enumC4368m = EnumC4368m.FORCE_NONE;
        if (map != null) {
            EnumC4368m enumC4368m2 = (EnumC4368m) map.get(EnumC1980g.DATA_MATRIX_SHAPE);
            if (enumC4368m2 != null) {
                enumC4368m = enumC4368m2;
            }
            AbstractC3307b.m14783a(map.get(EnumC1980g.MIN_SIZE));
            AbstractC3307b.m14783a(map.get(EnumC1980g.MAX_SIZE));
        }
        boolean z8 = false;
        if (map != null) {
            EnumC1980g enumC1980g2 = EnumC1980g.DATA_MATRIX_COMPACT;
            if (map.containsKey(enumC1980g2) && Boolean.parseBoolean(map.get(enumC1980g2).toString())) {
                EnumC1980g enumC1980g3 = EnumC1980g.GS1_FORMAT;
                if (map.containsKey(enumC1980g3) && Boolean.parseBoolean(map.get(enumC1980g3).toString())) {
                    z8 = true;
                }
                EnumC1980g enumC1980g4 = EnumC1980g.CHARACTER_SET;
                strM22857b = AbstractC4366k.m22881h(str, map.containsKey(enumC1980g4) ? Charset.forName(map.get(enumC1980g4).toString()) : null, z8 ? 29 : -1, enumC4368m);
            } else {
                if (map != null) {
                    enumC1980g = EnumC1980g.FORCE_C40;
                    if (map.containsKey(enumC1980g) && Boolean.parseBoolean(map.get(enumC1980g).toString())) {
                        z8 = true;
                    }
                }
                strM22857b = AbstractC4365j.m22857b(str, enumC4368m, null, null, z8);
            }
        } else {
            if (map != null) {
                enumC1980g = EnumC1980g.FORCE_C40;
                if (map.containsKey(enumC1980g)) {
                    z8 = true;
                }
            }
            strM22857b = AbstractC4365j.m22857b(str, enumC4368m, null, null, z8);
        }
        C4367l c4367lM22925l = C4367l.m22925l(strM22857b.length(), enumC4368m, null, null, true);
        C4360e c4360e = new C4360e(AbstractC4364i.m22855b(strM22857b, c4367lM22925l), c4367lM22925l.m22930h(), c4367lM22925l.m22929g());
        c4360e.m22830h();
        return m14224c(c4360e, c4367lM22925l, i8, i9);
    }
}
