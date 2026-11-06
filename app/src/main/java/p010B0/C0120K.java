package p010B0;

import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: B0.K */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0120K {

    /* JADX INFO: renamed from: c */
    public static final C0120K f393c = new C0120K(-1, -1);

    /* JADX INFO: renamed from: d */
    public static final C0120K f394d = new C0120K(0, 0);

    /* JADX INFO: renamed from: e */
    private static final String f395e = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: f */
    private static final String f396f = AbstractC0144e0.m337I0(1);

    /* JADX INFO: renamed from: a */
    private final int f397a;

    /* JADX INFO: renamed from: b */
    private final int f398b;

    public C0120K(int i8, int i9) {
        AbstractC1315o.m5650d((i8 == -1 || i8 >= 0) && (i9 == -1 || i9 >= 0));
        this.f397a = i8;
        this.f398b = i9;
    }

    /* JADX INFO: renamed from: a */
    public int m193a() {
        return this.f398b;
    }

    /* JADX INFO: renamed from: b */
    public int m194b() {
        return this.f397a;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0120K) {
            C0120K c0120k = (C0120K) obj;
            if (this.f397a == c0120k.f397a && this.f398b == c0120k.f398b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i8 = this.f398b;
        int i9 = this.f397a;
        return i8 ^ ((i9 >>> 16) | (i9 << 16));
    }

    public String toString() {
        return this.f397a + "x" + this.f398b;
    }
}
