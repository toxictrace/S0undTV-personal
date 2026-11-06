package p248b1;

import p010B0.C0118I;

/* JADX INFO: renamed from: b1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4232c implements InterfaceC4230a {

    /* JADX INFO: renamed from: a */
    public final int f19868a;

    /* JADX INFO: renamed from: b */
    public final int f19869b;

    /* JADX INFO: renamed from: c */
    public final int f19870c;

    /* JADX INFO: renamed from: d */
    public final int f19871d;

    private C4232c(int i8, int i9, int i10, int i11) {
        this.f19868a = i8;
        this.f19869b = i9;
        this.f19870c = i10;
        this.f19871d = i11;
    }

    /* JADX INFO: renamed from: c */
    public static C4232c m22225c(C0118I c0118i) {
        int iM146G = c0118i.m146G();
        c0118i.m180j0(8);
        int iM146G2 = c0118i.m146G();
        int iM146G3 = c0118i.m146G();
        c0118i.m180j0(4);
        int iM146G4 = c0118i.m146G();
        c0118i.m180j0(12);
        return new C4232c(iM146G, iM146G2, iM146G3, iM146G4);
    }

    @Override // p248b1.InterfaceC4230a
    /* JADX INFO: renamed from: a */
    public int mo22213a() {
        return 1751742049;
    }

    /* JADX INFO: renamed from: b */
    public boolean m22226b() {
        return (this.f19869b & 16) == 16;
    }
}
