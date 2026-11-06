package p410s1;

import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p226Z0.AbstractC2998M;
import p463y0.C7847E;

/* JADX INFO: renamed from: s1.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7191l {

    /* JADX INFO: renamed from: a */
    public final AbstractC2998M.a f31306a;

    /* JADX INFO: renamed from: b */
    public final long f31307b;

    /* JADX INFO: renamed from: c */
    public final long f31308c;

    /* JADX INFO: renamed from: d */
    public final C7187h f31309d;

    /* JADX INFO: renamed from: e */
    public final int f31310e;

    /* JADX INFO: renamed from: f */
    public final int f31311f;

    /* JADX INFO: renamed from: g */
    public final long[] f31312g;

    private C7191l(AbstractC2998M.a aVar, long j8, long j9, long[] jArr, C7187h c7187h, int i8, int i9) {
        this.f31306a = new AbstractC2998M.a(aVar);
        this.f31307b = j8;
        this.f31308c = j9;
        this.f31312g = jArr;
        this.f31309d = c7187h;
        this.f31310e = i8;
        this.f31311f = i9;
    }

    /* JADX INFO: renamed from: c */
    public static C7191l m33942c(AbstractC2998M.a aVar, C0118I c0118i) {
        long[] jArr;
        int i8;
        int i9;
        int iM142C = c0118i.m142C();
        int iM163X = (iM142C & 1) != 0 ? c0118i.m163X() : -1;
        long jM161V = (iM142C & 2) != 0 ? c0118i.m161V() : -1L;
        C7187h c7187hM33937d = null;
        if ((iM142C & 4) == 4) {
            long[] jArr2 = new long[100];
            for (int i10 = 0; i10 < 100; i10++) {
                jArr2[i10] = c0118i.m159T();
            }
            jArr = jArr2;
        } else {
            jArr = null;
        }
        if ((iM142C & 8) != 0) {
            c0118i.m180j0(4);
        }
        if (c0118i.m167b() >= 24) {
            String strM156Q = c0118i.m156Q(9);
            c0118i.m180j0(2);
            c7187hM33937d = C7187h.m33937d(c0118i.m141B(), c0118i.m168b0(), c0118i.m168b0());
            c0118i.m180j0(2);
            int iM162W = c0118i.m162W();
            int i11 = (16773120 & iM162W) >> 12;
            int iMax = iM162W & 4095;
            if (m33943d(strM156Q)) {
                i11 += 529;
                iMax = Math.max(0, iMax - 529);
            }
            i9 = iMax;
            i8 = i11;
        } else {
            i8 = -1;
            i9 = -1;
        }
        return new C7191l(aVar, iM163X, jM161V, jArr, c7187hM33937d, i8, i9);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m33943d(String str) {
        return str.startsWith("LAME") || str.startsWith("Lavf") || str.startsWith("Lavc");
    }

    /* JADX INFO: renamed from: a */
    public long m33944a() {
        int i8;
        long j8 = this.f31307b;
        if (j8 == -1 || j8 == 0) {
            return -9223372036854775807L;
        }
        AbstractC2998M.a aVar = this.f31306a;
        long j9 = j8 * ((long) aVar.f12528g);
        int i9 = this.f31310e;
        if (i9 != -1 && (i8 = this.f31311f) != -1) {
            j9 -= (long) (i9 + i8);
        }
        if (j9 <= 0) {
            return -9223372036854775807L;
        }
        return AbstractC0144e0.m404k1(j9 - 1, aVar.f12525d);
    }

    /* JADX INFO: renamed from: b */
    public C7847E m33945b() {
        C7187h c7187h = this.f31309d;
        if (c7187h != null) {
            return new C7847E(c7187h);
        }
        return null;
    }
}
