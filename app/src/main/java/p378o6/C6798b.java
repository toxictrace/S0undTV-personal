package p378o6;

import java.util.Map;
import p141P5.EnumC1974a;
import p141P5.EnumC1980g;
import p141P5.InterfaceC1994u;
import p204W5.C2698b;
import p388p6.EnumC6917f;
import p406r6.AbstractC7148c;
import p406r6.C7147b;
import p406r6.C7152g;

/* JADX INFO: renamed from: o6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6798b implements InterfaceC1994u {
    /* JADX INFO: renamed from: b */
    public static C2698b m32498b(C7152g c7152g, int i8, int i9, int i10) {
        C7147b c7147bM33771a = c7152g.m33771a();
        if (c7147bM33771a == null) {
            throw new IllegalStateException();
        }
        int iM33683e = c7147bM33771a.m33683e();
        int iM33682d = c7147bM33771a.m33682d();
        int i11 = i10 * 2;
        int i12 = iM33683e + i11;
        int i13 = i11 + iM33682d;
        int iMax = Math.max(i8, i12);
        int iMax2 = Math.max(i9, i13);
        int iMin = Math.min(iMax / i12, iMax2 / i13);
        int i14 = (iMax - (iM33683e * iMin)) / 2;
        int i15 = (iMax2 - (iM33682d * iMin)) / 2;
        C2698b c2698b = new C2698b(iMax, iMax2);
        int i16 = 0;
        while (i16 < iM33682d) {
            int i17 = 0;
            int i18 = i14;
            while (i17 < iM33683e) {
                if (c7147bM33771a.m33680b(i17, i16) == 1) {
                    c2698b.m12711w(i18, i15, iMin, iMin);
                }
                i17++;
                i18 += iMin;
            }
            i16++;
            i15 += iMin;
        }
        return c2698b;
    }

    @Override // p141P5.InterfaceC1994u
    /* JADX INFO: renamed from: a */
    public C2698b mo9435a(String str, EnumC1974a enumC1974a, int i8, int i9, Map map) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (enumC1974a != EnumC1974a.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got " + enumC1974a);
        }
        if (i8 < 0 || i9 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i8 + 'x' + i9);
        }
        EnumC6917f enumC6917fValueOf = EnumC6917f.L;
        int i10 = 4;
        if (map != null) {
            EnumC1980g enumC1980g = EnumC1980g.ERROR_CORRECTION;
            if (map.containsKey(enumC1980g)) {
                enumC6917fValueOf = EnumC6917f.valueOf(map.get(enumC1980g).toString());
            }
            EnumC1980g enumC1980g2 = EnumC1980g.MARGIN;
            if (map.containsKey(enumC1980g2)) {
                i10 = Integer.parseInt(map.get(enumC1980g2).toString());
            }
        }
        return m32498b(AbstractC7148c.m33699n(str, enumC6917fValueOf, map), i8, i9, i10);
    }
}
