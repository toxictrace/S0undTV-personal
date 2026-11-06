package p474z2;

import android.graphics.Path;
import android.graphics.PointF;
import p084J2.AbstractC1287z;
import p093K2.C1387a;
import p447w2.C7698i;

/* JADX INFO: renamed from: z2.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7985i extends C1387a {

    /* JADX INFO: renamed from: q */
    private Path f35378q;

    /* JADX INFO: renamed from: r */
    private final C1387a f35379r;

    public C7985i(C7698i c7698i, C1387a c1387a) {
        super(c7698i, (PointF) c1387a.f5779b, (PointF) c1387a.f5780c, c1387a.f5781d, c1387a.f5782e, c1387a.f5783f, c1387a.f5784g, c1387a.f5785h);
        this.f35379r = c1387a;
        m37464j();
    }

    /* JADX INFO: renamed from: j */
    public void m37464j() {
        Object obj;
        Object obj2;
        Object obj3 = this.f5780c;
        boolean z8 = (obj3 == null || (obj2 = this.f5779b) == null || !((PointF) obj2).equals(((PointF) obj3).x, ((PointF) obj3).y)) ? false : true;
        Object obj4 = this.f5779b;
        if (obj4 == null || (obj = this.f5780c) == null || z8) {
            return;
        }
        C1387a c1387a = this.f35379r;
        this.f35378q = AbstractC1287z.m5537d((PointF) obj4, (PointF) obj, c1387a.f5792o, c1387a.f5793p);
    }

    /* JADX INFO: renamed from: k */
    Path m37465k() {
        return this.f35378q;
    }
}
