package p463y0;

import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: y0.I */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7851I {

    /* JADX INFO: renamed from: d */
    public static final C7851I f34452d = new C7851I(1.0f);

    /* JADX INFO: renamed from: e */
    private static final String f34453e = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: f */
    private static final String f34454f = AbstractC0144e0.m337I0(1);

    /* JADX INFO: renamed from: a */
    public final float f34455a;

    /* JADX INFO: renamed from: b */
    public final float f34456b;

    /* JADX INFO: renamed from: c */
    private final int f34457c;

    public C7851I(float f9) {
        this(f9, 1.0f);
    }

    /* JADX INFO: renamed from: a */
    public long m36775a(long j8) {
        return j8 * ((long) this.f34457c);
    }

    /* JADX INFO: renamed from: b */
    public C7851I m36776b(float f9) {
        return new C7851I(f9, this.f34456b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7851I.class == obj.getClass()) {
            C7851I c7851i = (C7851I) obj;
            if (this.f34455a == c7851i.f34455a && this.f34456b == c7851i.f34456b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.f34455a)) * 31) + Float.floatToRawIntBits(this.f34456b);
    }

    public String toString() {
        return AbstractC0144e0.m332G("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f34455a), Float.valueOf(this.f34456b));
    }

    public C7851I(float f9, float f10) {
        AbstractC1315o.m5650d(f9 > 0.0f);
        AbstractC1315o.m5650d(f10 > 0.0f);
        this.f34455a = f9;
        this.f34456b = f10;
        this.f34457c = Math.round(f9 * 1000.0f);
    }
}
