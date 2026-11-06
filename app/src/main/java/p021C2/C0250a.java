package p021C2;

import android.graphics.PointF;

/* JADX INFO: renamed from: C2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0250a {

    /* JADX INFO: renamed from: a */
    private final PointF f974a;

    /* JADX INFO: renamed from: b */
    private final PointF f975b;

    /* JADX INFO: renamed from: c */
    private final PointF f976c;

    public C0250a() {
        this.f974a = new PointF();
        this.f975b = new PointF();
        this.f976c = new PointF();
    }

    /* JADX INFO: renamed from: a */
    public PointF m1063a() {
        return this.f974a;
    }

    /* JADX INFO: renamed from: b */
    public PointF m1064b() {
        return this.f975b;
    }

    /* JADX INFO: renamed from: c */
    public PointF m1065c() {
        return this.f976c;
    }

    /* JADX INFO: renamed from: d */
    public void m1066d(float f9, float f10) {
        this.f974a.set(f9, f10);
    }

    /* JADX INFO: renamed from: e */
    public void m1067e(float f9, float f10) {
        this.f975b.set(f9, f10);
    }

    /* JADX INFO: renamed from: f */
    public void m1068f(float f9, float f10) {
        this.f976c.set(f9, f10);
    }

    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.f976c.x), Float.valueOf(this.f976c.y), Float.valueOf(this.f974a.x), Float.valueOf(this.f974a.y), Float.valueOf(this.f975b.x), Float.valueOf(this.f975b.y));
    }

    public C0250a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f974a = pointF;
        this.f975b = pointF2;
        this.f976c = pointF3;
    }
}
