package p463y0;

import p010B0.AbstractC0144e0;

/* JADX INFO: renamed from: y0.W */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7864W {

    /* JADX INFO: renamed from: e */
    public static final C7864W f34683e = new C7864W(0, 0);

    /* JADX INFO: renamed from: f */
    private static final String f34684f = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: g */
    private static final String f34685g = AbstractC0144e0.m337I0(1);

    /* JADX INFO: renamed from: h */
    private static final String f34686h = AbstractC0144e0.m337I0(3);

    /* JADX INFO: renamed from: a */
    public final int f34687a;

    /* JADX INFO: renamed from: b */
    public final int f34688b;

    /* JADX INFO: renamed from: c */
    public final int f34689c;

    /* JADX INFO: renamed from: d */
    public final float f34690d;

    public C7864W(int i8, int i9) {
        this(i8, i9, 1.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7864W) {
            C7864W c7864w = (C7864W) obj;
            if (this.f34687a == c7864w.f34687a && this.f34688b == c7864w.f34688b && this.f34690d == c7864w.f34690d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((217 + this.f34687a) * 31) + this.f34688b) * 31) + Float.floatToRawIntBits(this.f34690d);
    }

    public C7864W(int i8, int i9, float f9) {
        this.f34687a = i8;
        this.f34688b = i9;
        this.f34689c = 0;
        this.f34690d = f9;
    }
}
