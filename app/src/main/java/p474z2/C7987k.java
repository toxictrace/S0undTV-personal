package p474z2;

import android.graphics.PointF;
import java.util.List;
import p093K2.C1387a;
import p093K2.C1389c;

/* JADX INFO: renamed from: z2.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7987k extends AbstractC7983g {

    /* JADX INFO: renamed from: i */
    private final PointF f35385i;

    public C7987k(List list) {
        super(list);
        this.f35385i = new PointF();
    }

    @Override // p474z2.AbstractC7977a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF mo37431i(C1387a c1387a, float f9) {
        return mo37432j(c1387a, f9, f9, f9);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p474z2.AbstractC7977a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public PointF mo37432j(C1387a c1387a, float f9, float f10, float f11) {
        Object obj;
        PointF pointF;
        Object obj2 = c1387a.f5779b;
        if (obj2 == null || (obj = c1387a.f5780c) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF2 = (PointF) obj2;
        PointF pointF3 = (PointF) obj;
        C1389c c1389c = this.f35354e;
        if (c1389c != null && (pointF = (PointF) c1389c.m6331b(c1387a.f5784g, c1387a.f5785h.floatValue(), pointF2, pointF3, f9, m37428e(), m37429f())) != null) {
            return pointF;
        }
        PointF pointF4 = this.f35385i;
        float f12 = pointF2.x;
        float f13 = f12 + (f10 * (pointF3.x - f12));
        float f14 = pointF2.y;
        pointF4.set(f13, f14 + (f11 * (pointF3.y - f14)));
        return this.f35385i;
    }
}
