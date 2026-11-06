package p021C2;

import android.graphics.PointF;

/* JADX INFO: renamed from: C2.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0251b {

    /* JADX INFO: renamed from: a */
    public String f977a;

    /* JADX INFO: renamed from: b */
    public String f978b;

    /* JADX INFO: renamed from: c */
    public float f979c;

    /* JADX INFO: renamed from: d */
    public a f980d;

    /* JADX INFO: renamed from: e */
    public int f981e;

    /* JADX INFO: renamed from: f */
    public float f982f;

    /* JADX INFO: renamed from: g */
    public float f983g;

    /* JADX INFO: renamed from: h */
    public int f984h;

    /* JADX INFO: renamed from: i */
    public int f985i;

    /* JADX INFO: renamed from: j */
    public float f986j;

    /* JADX INFO: renamed from: k */
    public boolean f987k;

    /* JADX INFO: renamed from: l */
    public PointF f988l;

    /* JADX INFO: renamed from: m */
    public PointF f989m;

    /* JADX INFO: renamed from: C2.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public C0251b(String str, String str2, float f9, a aVar, int i8, float f10, float f11, int i9, int i10, float f12, boolean z8, PointF pointF, PointF pointF2) {
        m1069a(str, str2, f9, aVar, i8, f10, f11, i9, i10, f12, z8, pointF, pointF2);
    }

    /* JADX INFO: renamed from: a */
    public void m1069a(String str, String str2, float f9, a aVar, int i8, float f10, float f11, int i9, int i10, float f12, boolean z8, PointF pointF, PointF pointF2) {
        this.f977a = str;
        this.f978b = str2;
        this.f979c = f9;
        this.f980d = aVar;
        this.f981e = i8;
        this.f982f = f10;
        this.f983g = f11;
        this.f984h = i9;
        this.f985i = i10;
        this.f986j = f12;
        this.f987k = z8;
        this.f988l = pointF;
        this.f989m = pointF2;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.f977a.hashCode() * 31) + this.f978b.hashCode()) * 31) + this.f979c)) * 31) + this.f980d.ordinal()) * 31) + this.f981e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f982f);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f984h;
    }

    public C0251b() {
    }
}
