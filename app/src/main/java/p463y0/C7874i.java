package p463y0;

/* JADX INFO: renamed from: y0.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7874i {

    /* JADX INFO: renamed from: a */
    public final int f34756a;

    /* JADX INFO: renamed from: b */
    public final float f34757b;

    public C7874i(int i8, float f9) {
        this.f34756a = i8;
        this.f34757b = f9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7874i.class == obj.getClass()) {
            C7874i c7874i = (C7874i) obj;
            if (this.f34756a == c7874i.f34756a && Float.compare(c7874i.f34757b, this.f34757b) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f34756a) * 31) + Float.floatToIntBits(this.f34757b);
    }
}
