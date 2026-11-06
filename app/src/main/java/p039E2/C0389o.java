package p039E2;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import p021C2.C0250a;
import p084J2.AbstractC1268g;
import p084J2.AbstractC1273l;

/* JADX INFO: renamed from: E2.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0389o {

    /* JADX INFO: renamed from: a */
    private final List f1570a;

    /* JADX INFO: renamed from: b */
    private PointF f1571b;

    /* JADX INFO: renamed from: c */
    private boolean f1572c;

    public C0389o(PointF pointF, boolean z8, List list) {
        this.f1571b = pointF;
        this.f1572c = z8;
        this.f1570a = new ArrayList(list);
    }

    /* JADX INFO: renamed from: a */
    public List m1742a() {
        return this.f1570a;
    }

    /* JADX INFO: renamed from: b */
    public PointF m1743b() {
        return this.f1571b;
    }

    /* JADX INFO: renamed from: c */
    public void m1744c(C0389o c0389o, C0389o c0389o2, float f9) {
        if (this.f1571b == null) {
            this.f1571b = new PointF();
        }
        this.f1572c = c0389o.m1745d() || c0389o2.m1745d();
        if (c0389o.m1742a().size() != c0389o2.m1742a().size()) {
            AbstractC1268g.m5461c("Curves must have the same number of control points. Shape 1: " + c0389o.m1742a().size() + "\tShape 2: " + c0389o2.m1742a().size());
        }
        int iMin = Math.min(c0389o.m1742a().size(), c0389o2.m1742a().size());
        if (this.f1570a.size() < iMin) {
            for (int size = this.f1570a.size(); size < iMin; size++) {
                this.f1570a.add(new C0250a());
            }
        } else if (this.f1570a.size() > iMin) {
            for (int size2 = this.f1570a.size() - 1; size2 >= iMin; size2--) {
                List list = this.f1570a;
                list.remove(list.size() - 1);
            }
        }
        PointF pointFM1743b = c0389o.m1743b();
        PointF pointFM1743b2 = c0389o2.m1743b();
        m1747f(AbstractC1273l.m5499i(pointFM1743b.x, pointFM1743b2.x, f9), AbstractC1273l.m5499i(pointFM1743b.y, pointFM1743b2.y, f9));
        for (int size3 = this.f1570a.size() - 1; size3 >= 0; size3--) {
            C0250a c0250a = (C0250a) c0389o.m1742a().get(size3);
            C0250a c0250a2 = (C0250a) c0389o2.m1742a().get(size3);
            PointF pointFM1063a = c0250a.m1063a();
            PointF pointFM1064b = c0250a.m1064b();
            PointF pointFM1065c = c0250a.m1065c();
            PointF pointFM1063a2 = c0250a2.m1063a();
            PointF pointFM1064b2 = c0250a2.m1064b();
            PointF pointFM1065c2 = c0250a2.m1065c();
            ((C0250a) this.f1570a.get(size3)).m1066d(AbstractC1273l.m5499i(pointFM1063a.x, pointFM1063a2.x, f9), AbstractC1273l.m5499i(pointFM1063a.y, pointFM1063a2.y, f9));
            ((C0250a) this.f1570a.get(size3)).m1067e(AbstractC1273l.m5499i(pointFM1064b.x, pointFM1064b2.x, f9), AbstractC1273l.m5499i(pointFM1064b.y, pointFM1064b2.y, f9));
            ((C0250a) this.f1570a.get(size3)).m1068f(AbstractC1273l.m5499i(pointFM1065c.x, pointFM1065c2.x, f9), AbstractC1273l.m5499i(pointFM1065c.y, pointFM1065c2.y, f9));
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m1745d() {
        return this.f1572c;
    }

    /* JADX INFO: renamed from: e */
    public void m1746e(boolean z8) {
        this.f1572c = z8;
    }

    /* JADX INFO: renamed from: f */
    public void m1747f(float f9, float f10) {
        if (this.f1571b == null) {
            this.f1571b = new PointF();
        }
        this.f1571b.set(f9, f10);
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f1570a.size() + "closed=" + this.f1572c + '}';
    }

    public C0389o() {
        this.f1570a = new ArrayList();
    }
}
