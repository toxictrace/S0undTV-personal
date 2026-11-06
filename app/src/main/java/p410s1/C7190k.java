package p410s1;

import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p226Z0.AbstractC2998M;
import p226Z0.AbstractC3001P;
import p226Z0.C3003S;
import p226Z0.InterfaceC3002Q;

/* JADX INFO: renamed from: s1.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7190k implements InterfaceC7189j {

    /* JADX INFO: renamed from: a */
    private final long[] f31300a;

    /* JADX INFO: renamed from: b */
    private final long[] f31301b;

    /* JADX INFO: renamed from: c */
    private final long f31302c;

    /* JADX INFO: renamed from: d */
    private final long f31303d;

    /* JADX INFO: renamed from: e */
    private final long f31304e;

    /* JADX INFO: renamed from: f */
    private final int f31305f;

    private C7190k(long[] jArr, long[] jArr2, long j8, long j9, long j10) {
        this.f31300a = jArr;
        this.f31301b = jArr2;
        this.f31302c = j8;
        this.f31303d = j9;
        this.f31304e = j10;
        this.f31305f = AbstractC7188i.m33940a(j10 - j9, j8);
    }

    /* JADX INFO: renamed from: i */
    public static C7190k m33941i(long j8, long j9, AbstractC2998M.a aVar, C0118I c0118i) {
        int iM159T;
        c0118i.m180j0(6);
        int iM142C = c0118i.m142C();
        long j10 = j9 + ((long) aVar.f12524c);
        long jMax = ((long) iM142C) + j10;
        int iM142C2 = c0118i.m142C();
        if (iM142C2 <= 0) {
            return null;
        }
        long jM404k1 = AbstractC0144e0.m404k1((((long) iM142C2) * ((long) aVar.f12528g)) - 1, aVar.f12525d);
        int iM168b0 = c0118i.m168b0();
        int iM168b1 = c0118i.m168b0();
        int iM168b2 = c0118i.m168b0();
        c0118i.m180j0(2);
        int i8 = iM168b1;
        long[] jArr = new long[iM168b0];
        long[] jArr2 = new long[iM168b0];
        int i9 = 0;
        long j11 = j9 + ((long) aVar.f12524c);
        while (i9 < iM168b0) {
            long[] jArr3 = jArr2;
            jArr[i9] = (((long) i9) * jM404k1) / ((long) iM168b0);
            jArr3[i9] = j11;
            if (iM168b2 == 1) {
                iM159T = c0118i.m159T();
            } else if (iM168b2 == 2) {
                iM159T = c0118i.m168b0();
            } else if (iM168b2 == 3) {
                iM159T = c0118i.m162W();
            } else {
                if (iM168b2 != 4) {
                    return null;
                }
                iM159T = c0118i.m163X();
            }
            int i10 = i8;
            j11 += ((long) i10) * iM159T;
            i9++;
            i8 = i10;
            iM168b0 = iM168b0;
            jArr2 = jArr3;
        }
        long[] jArr4 = jArr2;
        if (j8 != -1 && j8 != jMax) {
            AbstractC0172u.m613h("VbriSeeker", "VBRI data size mismatch: " + j8 + ", " + jMax);
        }
        if (jMax != j11) {
            AbstractC0172u.m613h("VbriSeeker", "VBRI bytes and ToC mismatch (using max): " + jMax + ", " + j11 + "\nSeeking will be inaccurate.");
            jMax = Math.max(jMax, j11);
        }
        return new C7190k(jArr, jArr4, jM404k1, j10, jMax);
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: a */
    public long mo33906a() {
        return this.f31304e;
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: b */
    public long mo33907b() {
        return this.f31303d;
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: c */
    public boolean mo3954c() {
        return true;
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: d */
    public long mo33908d(long j8) {
        return this.f31300a[AbstractC0144e0.m393h(this.f31301b, j8, true, true)];
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: e */
    public /* synthetic */ boolean mo3955e() {
        return AbstractC3001P.m13865a(this);
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: f */
    public InterfaceC3002Q.a mo3956f(long j8) {
        int iM393h = AbstractC0144e0.m393h(this.f31300a, j8, true, true);
        C3003S c3003s = new C3003S(this.f31300a[iM393h], this.f31301b[iM393h]);
        if (c3003s.f12535a >= j8 || iM393h == this.f31300a.length - 1) {
            return new InterfaceC3002Q.a(c3003s);
        }
        int i8 = iM393h + 1;
        return new InterfaceC3002Q.a(c3003s, new C3003S(this.f31300a[i8], this.f31301b[i8]));
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: g */
    public int mo33909g() {
        return this.f31305f;
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: h */
    public long mo3957h() {
        return this.f31302c;
    }
}
