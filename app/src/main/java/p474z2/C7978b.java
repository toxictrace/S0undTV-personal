package p474z2;

import java.util.List;
import p084J2.AbstractC1266e;
import p084J2.AbstractC1273l;
import p093K2.C1387a;
import p093K2.C1389c;

/* JADX INFO: renamed from: z2.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7978b extends AbstractC7983g {
    public C7978b(List list) {
        super(list);
    }

    /* JADX INFO: renamed from: r */
    public int m37445r() {
        return m37446s(m37425b(), m37427d());
    }

    /* JADX INFO: renamed from: s */
    public int m37446s(C1387a c1387a, float f9) {
        float f10;
        Float f11;
        if (c1387a.f5779b == null || c1387a.f5780c == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        C1389c c1389c = this.f35354e;
        if (c1389c == null || (f11 = c1387a.f5785h) == null) {
            f10 = f9;
        } else {
            f10 = f9;
            Integer num = (Integer) c1389c.m6331b(c1387a.f5784g, f11.floatValue(), (Integer) c1387a.f5779b, (Integer) c1387a.f5780c, f10, m37428e(), m37429f());
            if (num != null) {
                return num.intValue();
            }
        }
        return AbstractC1266e.m5453c(AbstractC1273l.m5492b(f10, 0.0f, 1.0f), ((Integer) c1387a.f5779b).intValue(), ((Integer) c1387a.f5780c).intValue());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p474z2.AbstractC7977a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Integer mo37431i(C1387a c1387a, float f9) {
        return Integer.valueOf(m37446s(c1387a, f9));
    }
}
