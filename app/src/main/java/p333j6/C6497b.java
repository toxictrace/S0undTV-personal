package p333j6;

import java.util.ArrayList;
import java.util.Map;
import p141P5.C1976c;
import p141P5.C1986m;
import p141P5.C1990q;
import p141P5.C1992s;
import p141P5.EnumC1974a;
import p141P5.EnumC1991r;
import p141P5.InterfaceC1988o;
import p204W5.C2701e;
import p342k6.AbstractC6548j;
import p360m6.AbstractC6674a;
import p360m6.C6675b;

/* JADX INFO: renamed from: j6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6497b implements InterfaceC1988o {

    /* JADX INFO: renamed from: a */
    private static final C1990q[] f28668a = new C1990q[0];

    /* JADX INFO: renamed from: c */
    private static C1990q[] m31818c(C1976c c1976c, Map map, boolean z8) {
        ArrayList arrayList = new ArrayList();
        C6675b c6675bM32181d = AbstractC6674a.m32181d(c1976c, map, z8);
        for (C1992s[] c1992sArr : c6675bM32181d.m32187b()) {
            C2701e c2701eM32002i = AbstractC6548j.m32002i(c6675bM32181d.m32186a(), c1992sArr[4], c1992sArr[5], c1992sArr[6], c1992sArr[7], m31821f(c1992sArr), m31819d(c1992sArr));
            C1990q c1990q = new C1990q(c2701eM32002i.m12734k(), c2701eM32002i.m12730g(), c1992sArr, EnumC1974a.PDF_417);
            c1990q.m9445h(EnumC1991r.ERROR_CORRECTION_LEVEL, c2701eM32002i.m12725b());
            c1990q.m9445h(EnumC1991r.ERRORS_CORRECTED, c2701eM32002i.m12727d());
            c1990q.m9445h(EnumC1991r.ERASURES_CORRECTED, c2701eM32002i.m12726c());
            C6498c c6498c = (C6498c) c2701eM32002i.m12729f();
            if (c6498c != null) {
                c1990q.m9445h(EnumC1991r.PDF417_EXTRA_METADATA, c6498c);
            }
            c1990q.m9445h(EnumC1991r.ORIENTATION, Integer.valueOf(c6675bM32181d.m32188c()));
            c1990q.m9445h(EnumC1991r.SYMBOLOGY_IDENTIFIER, "]L" + c2701eM32002i.m12733j());
            arrayList.add(c1990q);
        }
        return (C1990q[]) arrayList.toArray(f28668a);
    }

    /* JADX INFO: renamed from: d */
    private static int m31819d(C1992s[] c1992sArr) {
        return Math.max(Math.max(m31820e(c1992sArr[0], c1992sArr[4]), (m31820e(c1992sArr[6], c1992sArr[2]) * 17) / 18), Math.max(m31820e(c1992sArr[1], c1992sArr[5]), (m31820e(c1992sArr[7], c1992sArr[3]) * 17) / 18));
    }

    /* JADX INFO: renamed from: e */
    private static int m31820e(C1992s c1992s, C1992s c1992s2) {
        if (c1992s == null || c1992s2 == null) {
            return 0;
        }
        return (int) Math.abs(c1992s.m9450c() - c1992s2.m9450c());
    }

    /* JADX INFO: renamed from: f */
    private static int m31821f(C1992s[] c1992sArr) {
        return Math.min(Math.min(m31822g(c1992sArr[0], c1992sArr[4]), (m31822g(c1992sArr[6], c1992sArr[2]) * 17) / 18), Math.min(m31822g(c1992sArr[1], c1992sArr[5]), (m31822g(c1992sArr[7], c1992sArr[3]) * 17) / 18));
    }

    /* JADX INFO: renamed from: g */
    private static int m31822g(C1992s c1992s, C1992s c1992s2) {
        if (c1992s == null || c1992s2 == null) {
            return Integer.MAX_VALUE;
        }
        return (int) Math.abs(c1992s.m9450c() - c1992s2.m9450c());
    }

    @Override // p141P5.InterfaceC1988o
    /* JADX INFO: renamed from: a */
    public C1990q mo9431a(C1976c c1976c) {
        return mo9432b(c1976c, null);
    }

    @Override // p141P5.InterfaceC1988o
    /* JADX INFO: renamed from: b */
    public C1990q mo9432b(C1976c c1976c, Map map) throws C1986m {
        C1990q c1990q;
        C1990q[] c1990qArrM31818c = m31818c(c1976c, map, false);
        if (c1990qArrM31818c.length == 0 || (c1990q = c1990qArrM31818c[0]) == null) {
            throw C1986m.m9436a();
        }
        return c1990q;
    }

    @Override // p141P5.InterfaceC1988o
    public void reset() {
    }
}
