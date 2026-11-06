package p474z2;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;
import p093K2.C1387a;
import p093K2.C1389c;

/* JADX INFO: renamed from: z2.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7986j extends AbstractC7983g {

    /* JADX INFO: renamed from: i */
    private final PointF f35380i;

    /* JADX INFO: renamed from: j */
    private final float[] f35381j;

    /* JADX INFO: renamed from: k */
    private final float[] f35382k;

    /* JADX INFO: renamed from: l */
    private final PathMeasure f35383l;

    /* JADX INFO: renamed from: m */
    private C7985i f35384m;

    public C7986j(List list) {
        super(list);
        this.f35380i = new PointF();
        this.f35381j = new float[2];
        this.f35382k = new float[2];
        this.f35383l = new PathMeasure();
    }

    @Override // p474z2.AbstractC7977a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF mo37431i(C1387a c1387a, float f9) {
        float f10;
        C7985i c7985i = (C7985i) c1387a;
        Path pathM37465k = c7985i.m37465k();
        C1389c c1389c = this.f35354e;
        if (c1389c == null || c1387a.f5785h == null) {
            f10 = f9;
        } else {
            f10 = f9;
            PointF pointF = (PointF) c1389c.m6331b(c7985i.f5784g, c7985i.f5785h.floatValue(), (PointF) c7985i.f5779b, (PointF) c7985i.f5780c, m37428e(), f10, m37429f());
            if (pointF != null) {
                return pointF;
            }
        }
        if (pathM37465k == null) {
            return (PointF) c1387a.f5779b;
        }
        if (this.f35384m != c7985i) {
            this.f35383l.setPath(pathM37465k, false);
            this.f35384m = c7985i;
        }
        float length = this.f35383l.getLength();
        float f11 = f10 * length;
        this.f35383l.getPosTan(f11, this.f35381j, this.f35382k);
        PointF pointF2 = this.f35380i;
        float[] fArr = this.f35381j;
        pointF2.set(fArr[0], fArr[1]);
        if (f11 < 0.0f) {
            PointF pointF3 = this.f35380i;
            float[] fArr2 = this.f35382k;
            pointF3.offset(fArr2[0] * f11, fArr2[1] * f11);
        } else if (f11 > length) {
            PointF pointF4 = this.f35380i;
            float[] fArr3 = this.f35382k;
            float f12 = f11 - length;
            pointF4.offset(fArr3[0] * f12, fArr3[1] * f12);
        }
        return this.f35380i;
    }
}
