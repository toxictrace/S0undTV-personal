package p474z2;

import java.util.List;
import p084J2.AbstractC1273l;
import p093K2.C1387a;
import p093K2.C1389c;
import p093K2.C1390d;

/* JADX INFO: renamed from: z2.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7988l extends AbstractC7983g {

    /* JADX INFO: renamed from: i */
    private final C1390d f35386i;

    public C7988l(List list) {
        super(list);
        this.f35386i = new C1390d();
    }

    @Override // p474z2.AbstractC7977a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C1390d mo37431i(C1387a c1387a, float f9) {
        Object obj;
        float f10;
        Object obj2 = c1387a.f5779b;
        if (obj2 == null || (obj = c1387a.f5780c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C1390d c1390d = (C1390d) obj2;
        C1390d c1390d2 = (C1390d) obj;
        C1389c c1389c = this.f35354e;
        if (c1389c != null) {
            f10 = f9;
            C1390d c1390d3 = (C1390d) c1389c.m6331b(c1387a.f5784g, c1387a.f5785h.floatValue(), c1390d, c1390d2, f10, m37428e(), m37429f());
            if (c1390d3 != null) {
                return c1390d3;
            }
        } else {
            f10 = f9;
        }
        this.f35386i.m6336d(AbstractC1273l.m5499i(c1390d.m6334b(), c1390d2.m6334b(), f10), AbstractC1273l.m5499i(c1390d.m6335c(), c1390d2.m6335c(), f10));
        return this.f35386i;
    }
}
