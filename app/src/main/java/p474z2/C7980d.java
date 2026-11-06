package p474z2;

import java.util.List;
import p084J2.AbstractC1273l;
import p093K2.C1387a;
import p093K2.C1389c;

/* JADX INFO: renamed from: z2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7980d extends AbstractC7983g {
    public C7980d(List list) {
        super(list);
    }

    /* JADX INFO: renamed from: r */
    public float m37455r() {
        return m37456s(m37425b(), m37427d());
    }

    /* JADX INFO: renamed from: s */
    float m37456s(C1387a c1387a, float f9) {
        float f10;
        if (c1387a.f5779b == null || c1387a.f5780c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C1389c c1389c = this.f35354e;
        if (c1389c != null) {
            f10 = f9;
            Float f11 = (Float) c1389c.m6331b(c1387a.f5784g, c1387a.f5785h.floatValue(), (Float) c1387a.f5779b, (Float) c1387a.f5780c, f10, m37428e(), m37429f());
            if (f11 != null) {
                return f11.floatValue();
            }
        } else {
            f10 = f9;
        }
        return AbstractC1273l.m5499i(c1387a.m6319g(), c1387a.m6316d(), f10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p474z2.AbstractC7977a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Float mo37431i(C1387a c1387a, float f9) {
        return Float.valueOf(m37456s(c1387a, f9));
    }
}
