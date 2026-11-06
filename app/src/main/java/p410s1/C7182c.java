package p410s1;

import android.util.Pair;
import p010B0.AbstractC0144e0;
import p226Z0.AbstractC3001P;
import p226Z0.C3003S;
import p226Z0.InterfaceC3002Q;
import p364n1.C6700m;

/* JADX INFO: renamed from: s1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7182c implements InterfaceC7189j {

    /* JADX INFO: renamed from: a */
    private final long[] f31267a;

    /* JADX INFO: renamed from: b */
    private final long[] f31268b;

    /* JADX INFO: renamed from: c */
    private final long f31269c;

    private C7182c(long[] jArr, long[] jArr2, long j8) {
        this.f31267a = jArr;
        this.f31268b = jArr2;
        this.f31269c = j8 == -9223372036854775807L ? AbstractC0144e0.m365W0(jArr2[jArr2.length - 1]) : j8;
    }

    /* JADX INFO: renamed from: i */
    public static C7182c m33914i(long j8, C6700m c6700m, long j9) {
        int length = c6700m.f29423e.length;
        int i8 = length + 1;
        long[] jArr = new long[i8];
        long[] jArr2 = new long[i8];
        jArr[0] = j8;
        long j10 = 0;
        jArr2[0] = 0;
        for (int i9 = 1; i9 <= length; i9++) {
            int i10 = i9 - 1;
            j8 += (long) (c6700m.f29421c + c6700m.f29423e[i10]);
            j10 += (long) (c6700m.f29422d + c6700m.f29424f[i10]);
            jArr[i9] = j8;
            jArr2[i9] = j10;
        }
        return new C7182c(jArr, jArr2, j9);
    }

    /* JADX INFO: renamed from: j */
    private static Pair m33915j(long j8, long[] jArr, long[] jArr2) {
        int iM393h = AbstractC0144e0.m393h(jArr, j8, true, true);
        long j9 = jArr[iM393h];
        long j10 = jArr2[iM393h];
        int i8 = iM393h + 1;
        if (i8 == jArr.length) {
            return Pair.create(Long.valueOf(j9), Long.valueOf(j10));
        }
        long j11 = jArr[i8];
        return Pair.create(Long.valueOf(j8), Long.valueOf(((long) ((j11 == j9 ? 0.0d : (j8 - j9) / (j11 - j9)) * (jArr2[i8] - j10))) + j10));
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: a */
    public long mo33906a() {
        return -1L;
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: b */
    public long mo33907b() {
        return 0L;
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: c */
    public boolean mo3954c() {
        return true;
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: d */
    public long mo33908d(long j8) {
        return AbstractC0144e0.m365W0(((Long) m33915j(j8, this.f31267a, this.f31268b).second).longValue());
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: e */
    public /* synthetic */ boolean mo3955e() {
        return AbstractC3001P.m13865a(this);
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: f */
    public InterfaceC3002Q.a mo3956f(long j8) {
        Pair pairM33915j = m33915j(AbstractC0144e0.m323B1(AbstractC0144e0.m420q(j8, 0L, this.f31269c)), this.f31268b, this.f31267a);
        return new InterfaceC3002Q.a(new C3003S(AbstractC0144e0.m365W0(((Long) pairM33915j.first).longValue()), ((Long) pairM33915j.second).longValue()));
    }

    @Override // p410s1.InterfaceC7189j
    /* JADX INFO: renamed from: g */
    public int mo33909g() {
        return -2147483647;
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: h */
    public long mo3957h() {
        return this.f31269c;
    }
}
