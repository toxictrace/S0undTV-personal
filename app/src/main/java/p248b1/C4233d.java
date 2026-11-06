package p248b1;

import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.C0118I;

/* JADX INFO: renamed from: b1.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4233d implements InterfaceC4230a {

    /* JADX INFO: renamed from: a */
    public final int f19872a;

    /* JADX INFO: renamed from: b */
    public final int f19873b;

    /* JADX INFO: renamed from: c */
    public final int f19874c;

    /* JADX INFO: renamed from: d */
    public final int f19875d;

    /* JADX INFO: renamed from: e */
    public final int f19876e;

    /* JADX INFO: renamed from: f */
    public final int f19877f;

    /* JADX INFO: renamed from: g */
    public final int f19878g;

    private C4233d(int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        this.f19872a = i8;
        this.f19873b = i9;
        this.f19874c = i10;
        this.f19875d = i11;
        this.f19876e = i12;
        this.f19877f = i13;
        this.f19878g = i14;
    }

    /* JADX INFO: renamed from: d */
    public static C4233d m22227d(C0118I c0118i) {
        int iM146G = c0118i.m146G();
        c0118i.m180j0(12);
        int iM146G2 = c0118i.m146G();
        int iM146G3 = c0118i.m146G();
        int iM146G4 = c0118i.m146G();
        c0118i.m180j0(4);
        int iM146G5 = c0118i.m146G();
        int iM146G6 = c0118i.m146G();
        c0118i.m180j0(4);
        return new C4233d(iM146G, iM146G2, iM146G3, iM146G4, iM146G5, iM146G6, c0118i.m146G());
    }

    @Override // p248b1.InterfaceC4230a
    /* JADX INFO: renamed from: a */
    public int mo22213a() {
        return 1752331379;
    }

    /* JADX INFO: renamed from: b */
    public long m22228b() {
        return AbstractC0144e0.m407l1(this.f19876e, ((long) this.f19874c) * 1000000, this.f19875d);
    }

    /* JADX INFO: renamed from: c */
    public int m22229c() {
        int i8 = this.f19872a;
        if (i8 == 1935960438) {
            return 2;
        }
        if (i8 == 1935963489) {
            return 1;
        }
        if (i8 == 1937012852) {
            return 3;
        }
        AbstractC0172u.m613h("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.f19872a));
        return -1;
    }
}
