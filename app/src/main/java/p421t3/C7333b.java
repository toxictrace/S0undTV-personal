package p421t3;

import p305g7.AbstractC6226h;
import p315h7.AbstractC6281a;

/* JADX INFO: renamed from: t3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7333b {

    /* JADX INFO: renamed from: e */
    public static final a f31794e = new a(null);

    /* JADX INFO: renamed from: a */
    private final int f31795a;

    /* JADX INFO: renamed from: b */
    private final int f31796b;

    /* JADX INFO: renamed from: c */
    private final int f31797c;

    /* JADX INFO: renamed from: d */
    private final float f31798d;

    /* JADX INFO: renamed from: t3.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }
    }

    public C7333b(int i8, int i9, int i10, float f9) {
        this.f31795a = i8;
        this.f31796b = i9;
        this.f31797c = i10;
        this.f31798d = f9;
        boolean z8 = false;
        if (!(i8 >= 0 && 255 >= i8)) {
            throw new IllegalArgumentException(("r must be in range [0, 255] in " + this).toString());
        }
        if (!(i9 >= 0 && 255 >= i9)) {
            throw new IllegalArgumentException(("g must be in range [0, 255] in " + this).toString());
        }
        if (!(i10 >= 0 && 255 >= i10)) {
            throw new IllegalArgumentException(("b must be in range [0, 255] in " + this).toString());
        }
        if (f9 >= 0.0f && f9 <= 1.0f) {
            z8 = true;
        }
        if (z8) {
            return;
        }
        throw new IllegalArgumentException(("a must be in range [0, 1] in " + this).toString());
    }

    /* JADX INFO: renamed from: a */
    public final int m34569a() {
        return this.f31797c;
    }

    /* JADX INFO: renamed from: b */
    public final int m34570b() {
        return this.f31796b;
    }

    /* JADX INFO: renamed from: c */
    public final int m34571c() {
        return this.f31795a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7333b)) {
            return false;
        }
        C7333b c7333b = (C7333b) obj;
        return this.f31795a == c7333b.f31795a && this.f31796b == c7333b.f31796b && this.f31797c == c7333b.f31797c && Float.compare(this.f31798d, c7333b.f31798d) == 0;
    }

    public int hashCode() {
        return (((((this.f31795a * 31) + this.f31796b) * 31) + this.f31797c) * 31) + Float.floatToIntBits(this.f31798d);
    }

    public String toString() {
        return "RGB(r=" + this.f31795a + ", g=" + this.f31796b + ", b=" + this.f31797c + ", a=" + this.f31798d + ")";
    }

    public /* synthetic */ C7333b(int i8, int i9, int i10, float f9, int i11, AbstractC6226h abstractC6226h) {
        this(i8, i9, i10, (i11 & 8) != 0 ? 1.0f : f9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C7333b(float f9, float f10, float f11, float f12) {
        float f13 = 255;
        this(AbstractC6281a.m31207b(f9 * f13), AbstractC6281a.m31207b(f10 * f13), AbstractC6281a.m31207b(f11 * f13), f12);
    }

    public C7333b(double d9, double d10, double d11, double d12) {
        this((float) d9, (float) d10, (float) d11, (float) d12);
    }
}
