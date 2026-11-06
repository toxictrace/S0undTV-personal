package p364n1;

import java.util.Arrays;

/* JADX INFO: renamed from: n1.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6700m extends AbstractC6697j {

    /* JADX INFO: renamed from: b */
    public final int f29420b;

    /* JADX INFO: renamed from: c */
    public final int f29421c;

    /* JADX INFO: renamed from: d */
    public final int f29422d;

    /* JADX INFO: renamed from: e */
    public final int[] f29423e;

    /* JADX INFO: renamed from: f */
    public final int[] f29424f;

    public C6700m(int i8, int i9, int i10, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f29420b = i8;
        this.f29421c = i9;
        this.f29422d = i10;
        this.f29423e = iArr;
        this.f29424f = iArr2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6700m.class == obj.getClass()) {
            C6700m c6700m = (C6700m) obj;
            if (this.f29420b == c6700m.f29420b && this.f29421c == c6700m.f29421c && this.f29422d == c6700m.f29422d && Arrays.equals(this.f29423e, c6700m.f29423e) && Arrays.equals(this.f29424f, c6700m.f29424f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f29420b) * 31) + this.f29421c) * 31) + this.f29422d) * 31) + Arrays.hashCode(this.f29423e)) * 31) + Arrays.hashCode(this.f29424f);
    }
}
