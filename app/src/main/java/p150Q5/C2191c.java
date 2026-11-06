package p150Q5;

import java.nio.charset.Charset;
import java.util.Map;
import p141P5.EnumC1974a;
import p141P5.EnumC1980g;
import p141P5.InterfaceC1994u;
import p177T5.AbstractC2463c;
import p177T5.C2461a;
import p204W5.C2698b;

/* JADX INFO: renamed from: Q5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2191c implements InterfaceC1994u {
    /* JADX INFO: renamed from: b */
    private static C2698b m10332b(String str, EnumC1974a enumC1974a, int i8, int i9, Charset charset, int i10, int i11) {
        if (enumC1974a == EnumC1974a.AZTEC) {
            return m10333c(AbstractC2463c.m11573d(str, i10, i11, charset), i8, i9);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got " + enumC1974a);
    }

    /* JADX INFO: renamed from: c */
    private static C2698b m10333c(C2461a c2461a, int i8, int i9) {
        C2698b c2698bM11563a = c2461a.m11563a();
        if (c2698bM11563a == null) {
            throw new IllegalStateException();
        }
        int iM12706p = c2698bM11563a.m12706p();
        int iM12703j = c2698bM11563a.m12703j();
        int iMax = Math.max(i8, iM12706p);
        int iMax2 = Math.max(i9, iM12703j);
        int iMin = Math.min(iMax / iM12706p, iMax2 / iM12703j);
        int i10 = (iMax - (iM12706p * iMin)) / 2;
        int i11 = (iMax2 - (iM12703j * iMin)) / 2;
        C2698b c2698b = new C2698b(iMax, iMax2);
        int i12 = 0;
        while (i12 < iM12703j) {
            int i13 = 0;
            int i14 = i10;
            while (i13 < iM12706p) {
                if (c2698bM11563a.m12700g(i13, i12)) {
                    c2698b.m12711w(i14, i11, iMin, iMin);
                }
                i13++;
                i14 += iMin;
            }
            i12++;
            i11 += iMin;
        }
        return c2698b;
    }

    @Override // p141P5.InterfaceC1994u
    /* JADX INFO: renamed from: a */
    public C2698b mo9435a(String str, EnumC1974a enumC1974a, int i8, int i9, Map map) {
        Charset charsetForName = null;
        int i10 = 33;
        int i11 = 0;
        if (map != null) {
            EnumC1980g enumC1980g = EnumC1980g.CHARACTER_SET;
            charsetForName = map.containsKey(enumC1980g) ? Charset.forName(map.get(enumC1980g).toString()) : null;
            EnumC1980g enumC1980g2 = EnumC1980g.ERROR_CORRECTION;
            i10 = map.containsKey(enumC1980g2) ? Integer.parseInt(map.get(enumC1980g2).toString()) : 33;
            EnumC1980g enumC1980g3 = EnumC1980g.AZTEC_LAYERS;
            if (map.containsKey(enumC1980g3)) {
                i11 = Integer.parseInt(map.get(enumC1980g3).toString());
            }
        }
        return m10332b(str, enumC1974a, i8, i9, charsetForName, i10, i11);
    }
}
