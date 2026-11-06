package p304g6;

import p141P5.C1992s;

/* JADX INFO: renamed from: g6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6209c {

    /* JADX INFO: renamed from: a */
    private final int f27834a;

    /* JADX INFO: renamed from: b */
    private final int[] f27835b;

    /* JADX INFO: renamed from: c */
    private final C1992s[] f27836c;

    public C6209c(int i8, int[] iArr, int i9, int i10, int i11) {
        this.f27834a = i8;
        this.f27835b = iArr;
        float f9 = i9;
        float f10 = i11;
        this.f27836c = new C1992s[]{new C1992s(f9, f10), new C1992s(i10, f10)};
    }

    /* JADX INFO: renamed from: a */
    public C1992s[] m30936a() {
        return this.f27836c;
    }

    /* JADX INFO: renamed from: b */
    public int[] m30937b() {
        return this.f27835b;
    }

    /* JADX INFO: renamed from: c */
    public int m30938c() {
        return this.f27834a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C6209c) && this.f27834a == ((C6209c) obj).f27834a;
    }

    public int hashCode() {
        return this.f27834a;
    }
}
