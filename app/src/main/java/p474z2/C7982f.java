package p474z2;

import java.util.List;
import p084J2.AbstractC1273l;
import p093K2.C1387a;
import p093K2.C1389c;

/* JADX INFO: renamed from: z2.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7982f extends AbstractC7983g {
    public C7982f(List list) {
        super(list);
    }

    /* JADX INFO: renamed from: r */
    int m37459r(C1387a c1387a, float f9) {
        float f10;
        if (c1387a.f5779b == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        int iM6320h = c1387a.f5780c == null ? c1387a.m6320h() : c1387a.m6317e();
        C1389c c1389c = this.f35354e;
        if (c1389c != null) {
            f10 = f9;
            Integer num = (Integer) c1389c.m6331b(c1387a.f5784g, c1387a.f5785h.floatValue(), (Integer) c1387a.f5779b, Integer.valueOf(iM6320h), f10, m37428e(), m37429f());
            if (num != null) {
                return num.intValue();
            }
        } else {
            f10 = f9;
        }
        return AbstractC1273l.m5500j(c1387a.m6320h(), iM6320h, f10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p474z2.AbstractC7977a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Integer mo37431i(C1387a c1387a, float f9) {
        return Integer.valueOf(m37459r(c1387a, f9));
    }
}
