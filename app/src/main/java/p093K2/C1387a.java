package p093K2;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import p447w2.C7698i;

/* JADX INFO: renamed from: K2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1387a {

    /* JADX INFO: renamed from: a */
    private final C7698i f5778a;

    /* JADX INFO: renamed from: b */
    public final Object f5779b;

    /* JADX INFO: renamed from: c */
    public Object f5780c;

    /* JADX INFO: renamed from: d */
    public final Interpolator f5781d;

    /* JADX INFO: renamed from: e */
    public final Interpolator f5782e;

    /* JADX INFO: renamed from: f */
    public final Interpolator f5783f;

    /* JADX INFO: renamed from: g */
    public final float f5784g;

    /* JADX INFO: renamed from: h */
    public Float f5785h;

    /* JADX INFO: renamed from: i */
    private float f5786i;

    /* JADX INFO: renamed from: j */
    private float f5787j;

    /* JADX INFO: renamed from: k */
    private int f5788k;

    /* JADX INFO: renamed from: l */
    private int f5789l;

    /* JADX INFO: renamed from: m */
    private float f5790m;

    /* JADX INFO: renamed from: n */
    private float f5791n;

    /* JADX INFO: renamed from: o */
    public PointF f5792o;

    /* JADX INFO: renamed from: p */
    public PointF f5793p;

    public C1387a(C7698i c7698i, Object obj, Object obj2, Interpolator interpolator, float f9, Float f10) {
        this.f5786i = -3987645.8f;
        this.f5787j = -3987645.8f;
        this.f5788k = 784923401;
        this.f5789l = 784923401;
        this.f5790m = Float.MIN_VALUE;
        this.f5791n = Float.MIN_VALUE;
        this.f5792o = null;
        this.f5793p = null;
        this.f5778a = c7698i;
        this.f5779b = obj;
        this.f5780c = obj2;
        this.f5781d = interpolator;
        this.f5782e = null;
        this.f5783f = null;
        this.f5784g = f9;
        this.f5785h = f10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m6313a(float f9) {
        return f9 >= m6318f() && f9 < m6315c();
    }

    /* JADX INFO: renamed from: b */
    public C1387a m6314b(Object obj, Object obj2) {
        return new C1387a(obj, obj2);
    }

    /* JADX INFO: renamed from: c */
    public float m6315c() {
        if (this.f5778a == null) {
            return 1.0f;
        }
        if (this.f5791n == Float.MIN_VALUE) {
            if (this.f5785h == null) {
                this.f5791n = 1.0f;
            } else {
                float fM6318f = m6318f();
                this.f5791n = (float) (((double) fM6318f) + (((double) (this.f5785h.floatValue() - this.f5784g)) / ((double) this.f5778a.m35384e())));
            }
        }
        return this.f5791n;
    }

    /* JADX INFO: renamed from: d */
    public float m6316d() {
        if (this.f5787j == -3987645.8f) {
            this.f5787j = ((Float) this.f5780c).floatValue();
        }
        return this.f5787j;
    }

    /* JADX INFO: renamed from: e */
    public int m6317e() {
        if (this.f5789l == 784923401) {
            this.f5789l = ((Integer) this.f5780c).intValue();
        }
        return this.f5789l;
    }

    /* JADX INFO: renamed from: f */
    public float m6318f() {
        C7698i c7698i = this.f5778a;
        if (c7698i == null) {
            return 0.0f;
        }
        if (this.f5790m == Float.MIN_VALUE) {
            this.f5790m = (this.f5784g - c7698i.m35395p()) / this.f5778a.m35384e();
        }
        return this.f5790m;
    }

    /* JADX INFO: renamed from: g */
    public float m6319g() {
        if (this.f5786i == -3987645.8f) {
            this.f5786i = ((Float) this.f5779b).floatValue();
        }
        return this.f5786i;
    }

    /* JADX INFO: renamed from: h */
    public int m6320h() {
        if (this.f5788k == 784923401) {
            this.f5788k = ((Integer) this.f5779b).intValue();
        }
        return this.f5788k;
    }

    /* JADX INFO: renamed from: i */
    public boolean m6321i() {
        return this.f5781d == null && this.f5782e == null && this.f5783f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f5779b + ", endValue=" + this.f5780c + ", startFrame=" + this.f5784g + ", endFrame=" + this.f5785h + ", interpolator=" + this.f5781d + '}';
    }

    public C1387a(C7698i c7698i, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, float f9, Float f10) {
        this.f5786i = -3987645.8f;
        this.f5787j = -3987645.8f;
        this.f5788k = 784923401;
        this.f5789l = 784923401;
        this.f5790m = Float.MIN_VALUE;
        this.f5791n = Float.MIN_VALUE;
        this.f5792o = null;
        this.f5793p = null;
        this.f5778a = c7698i;
        this.f5779b = obj;
        this.f5780c = obj2;
        this.f5781d = null;
        this.f5782e = interpolator;
        this.f5783f = interpolator2;
        this.f5784g = f9;
        this.f5785h = f10;
    }

    protected C1387a(C7698i c7698i, Object obj, Object obj2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f9, Float f10) {
        this.f5786i = -3987645.8f;
        this.f5787j = -3987645.8f;
        this.f5788k = 784923401;
        this.f5789l = 784923401;
        this.f5790m = Float.MIN_VALUE;
        this.f5791n = Float.MIN_VALUE;
        this.f5792o = null;
        this.f5793p = null;
        this.f5778a = c7698i;
        this.f5779b = obj;
        this.f5780c = obj2;
        this.f5781d = interpolator;
        this.f5782e = interpolator2;
        this.f5783f = interpolator3;
        this.f5784g = f9;
        this.f5785h = f10;
    }

    public C1387a(Object obj) {
        this.f5786i = -3987645.8f;
        this.f5787j = -3987645.8f;
        this.f5788k = 784923401;
        this.f5789l = 784923401;
        this.f5790m = Float.MIN_VALUE;
        this.f5791n = Float.MIN_VALUE;
        this.f5792o = null;
        this.f5793p = null;
        this.f5778a = null;
        this.f5779b = obj;
        this.f5780c = obj;
        this.f5781d = null;
        this.f5782e = null;
        this.f5783f = null;
        this.f5784g = Float.MIN_VALUE;
        this.f5785h = Float.valueOf(Float.MAX_VALUE);
    }

    private C1387a(Object obj, Object obj2) {
        this.f5786i = -3987645.8f;
        this.f5787j = -3987645.8f;
        this.f5788k = 784923401;
        this.f5789l = 784923401;
        this.f5790m = Float.MIN_VALUE;
        this.f5791n = Float.MIN_VALUE;
        this.f5792o = null;
        this.f5793p = null;
        this.f5778a = null;
        this.f5779b = obj;
        this.f5780c = obj2;
        this.f5781d = null;
        this.f5782e = null;
        this.f5783f = null;
        this.f5784g = Float.MIN_VALUE;
        this.f5785h = Float.valueOf(Float.MAX_VALUE);
    }
}
