package p410s1;

import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3001P;
import p226Z0.C3003S;
import p226Z0.InterfaceC3002Q;

/* JADX INFO: renamed from: s1.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7192m implements InterfaceC7189j {

    /* JADX INFO: renamed from: a */
    private final long f31313a;

    /* JADX INFO: renamed from: b */
    private final int f31314b;

    /* JADX INFO: renamed from: c */
    private final long f31315c;

    /* JADX INFO: renamed from: d */
    private final int f31316d;

    /* JADX INFO: renamed from: e */
    private final long f31317e;

    /* JADX INFO: renamed from: f */
    private final long f31318f;

    /* JADX INFO: renamed from: g */
    private final long[] f31319g;

    private C7192m(long j8, int i8, long j9, long j10, long[] jArr) {
        this.f31313a = j8;
        this.f31314b = i8;
        this.f31315c = j9;
        this.f31316d = AbstractC7188i.m33940a(j10 - ((long) i8), j9);
        this.f31317e = j10;
        this.f31319g = jArr;
        this.f31318f = j10 != -1 ? j8 + j10 : -1L;
    }

    /* JADX INFO: renamed from: i */
    public static C7192m m33946i(C7191l c7191l, long j8, long j9) {
        long jM33944a = c7191l.m33944a();
        if (jM33944a == -9223372036854775807L) {
            return null;
        }
        long jMin = c7191l.f31308c;
        if (jMin != -1 && j9 != -1 && j8 + jMin != j9) {
            long j10 = j9 - j8;
            AbstractC0172u.m611f("XingSeeker", "Data size mismatch between stream (" + j10 + ") and Xing frame (" + c7191l.f31308c + "), using smaller value.");
            jMin = Math.min(c7191l.f31308c, j10);
        }
        return new C7192m(j8, c7191l.f31306a.f12524c, jM33944a, jMin, c7191l.f31312g);
    }

    /* JADX INFO: renamed from: j */
    private long m33947j(int i8) {
        return (this.f31315c * ((long) i8)) / 100;
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: a */
    public long mo33906a() {
        return this.f31318f;
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: b */
    public long mo33907b() {
        return this.f31313a + ((long) this.f31314b);
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: c */
    public boolean mo3954c() {
        return this.f31319g != null;
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: d */
    public long mo33908d(long j8) {
        long j9 = j8 - this.f31313a;
        if (!mo3954c() || j9 <= this.f31314b) {
            return 0L;
        }
        long[] jArr = (long[]) AbstractC1315o.m5662p(this.f31319g);
        double d9 = (j9 * 256.0d) / this.f31317e;
        int iM393h = AbstractC0144e0.m393h(jArr, (long) d9, true, true);
        long jM33947j = m33947j(iM393h);
        long j10 = jArr[iM393h];
        int i8 = iM393h + 1;
        long jM33947j2 = m33947j(i8);
        long j11 = iM393h == 99 ? 256L : jArr[i8];
        return jM33947j + Math.round((j10 == j11 ? 0.0d : (d9 - j10) / (j11 - j10)) * (jM33947j2 - jM33947j));
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: e */
    public /* synthetic */ boolean mo3955e() {
        return AbstractC3001P.m13865a(this);
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: f */
    public InterfaceC3002Q.a mo3956f(long j8) {
        if (!mo3954c()) {
            return new InterfaceC3002Q.a(new C3003S(0L, this.f31313a + ((long) this.f31314b)));
        }
        long jM420q = AbstractC0144e0.m420q(j8, 0L, this.f31315c);
        double d9 = (jM420q * 100.0d) / this.f31315c;
        double d10 = 0.0d;
        if (d9 > 0.0d) {
            if (d9 >= 100.0d) {
                d10 = 256.0d;
            } else {
                int i8 = (int) d9;
                long[] jArr = (long[]) AbstractC1315o.m5662p(this.f31319g);
                double d11 = jArr[i8];
                d10 = d11 + ((d9 - ((double) i8)) * ((i8 == 99 ? 256.0d : jArr[i8 + 1]) - d11));
            }
        }
        return new InterfaceC3002Q.a(new C3003S(jM420q, this.f31313a + AbstractC0144e0.m420q(Math.round((d10 / 256.0d) * this.f31317e), this.f31314b, this.f31317e - 1)));
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: g */
    public int mo33909g() {
        return this.f31316d;
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: h */
    public long mo3957h() {
        return this.f31315c;
    }
}
