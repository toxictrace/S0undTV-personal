package p294f6;

import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;
import p141P5.EnumC1974a;
import p141P5.EnumC1980g;
import p141P5.InterfaceC1994u;
import p204W5.C2698b;

/* JADX INFO: renamed from: f6.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6104s implements InterfaceC1994u {

    /* JADX INFO: renamed from: a */
    private static final Pattern f27271a = Pattern.compile("[0-9]+");

    /* JADX INFO: renamed from: b */
    protected static int m30692b(boolean[] zArr, int i8, int[] iArr, boolean z8) {
        int i9 = 0;
        for (int i10 : iArr) {
            int i11 = 0;
            while (i11 < i10) {
                zArr[i8] = z8;
                i11++;
                i8++;
            }
            i9 += i10;
            z8 = !z8;
        }
        return i9;
    }

    /* JADX INFO: renamed from: c */
    protected static void m30693c(String str) {
        if (!f27271a.matcher(str).matches()) {
            throw new IllegalArgumentException("Input should only contain digits 0-9");
        }
    }

    /* JADX INFO: renamed from: h */
    private static C2698b m30694h(boolean[] zArr, int i8, int i9, int i10) {
        int length = zArr.length;
        int i11 = i10 + length;
        int iMax = Math.max(i8, i11);
        int iMax2 = Math.max(1, i9);
        int i12 = iMax / i11;
        int i13 = (iMax - (length * i12)) / 2;
        C2698b c2698b = new C2698b(iMax, iMax2);
        int i14 = 0;
        while (i14 < length) {
            if (zArr[i14]) {
                c2698b.m12711w(i13, 0, i12, iMax2);
            }
            i14++;
            i13 += i12;
        }
        return c2698b;
    }

    @Override // p141P5.InterfaceC1994u
    /* JADX INFO: renamed from: a */
    public C2698b mo9435a(String str, EnumC1974a enumC1974a, int i8, int i9, Map map) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (i8 < 0 || i9 < 0) {
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i8 + 'x' + i9);
        }
        Collection collectionMo30637g = mo30637g();
        if (collectionMo30637g == null || collectionMo30637g.contains(enumC1974a)) {
            int iMo30695f = mo30695f();
            if (map != null) {
                EnumC1980g enumC1980g = EnumC1980g.MARGIN;
                if (map.containsKey(enumC1980g)) {
                    iMo30695f = Integer.parseInt(map.get(enumC1980g).toString());
                }
            }
            return m30694h(mo30652e(str, map), i8, i9, iMo30695f);
        }
        throw new IllegalArgumentException("Can only encode " + collectionMo30637g + ", but got " + enumC1974a);
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean[] mo30636d(String str);

    /* JADX INFO: renamed from: e */
    public boolean[] mo30652e(String str, Map map) {
        return mo30636d(str);
    }

    /* JADX INFO: renamed from: f */
    public int mo30695f() {
        return 10;
    }

    /* JADX INFO: renamed from: g */
    protected abstract Collection mo30637g();
}
