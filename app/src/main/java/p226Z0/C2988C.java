package p226Z0;

import java.util.Collections;
import java.util.List;
import p010B0.AbstractC0144e0;
import p010B0.C0115F;
import p463y0.C7847E;
import p463y0.C7889x;

/* JADX INFO: renamed from: Z0.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2988C {

    /* JADX INFO: renamed from: a */
    public final int f12474a;

    /* JADX INFO: renamed from: b */
    public final int f12475b;

    /* JADX INFO: renamed from: c */
    public final int f12476c;

    /* JADX INFO: renamed from: d */
    public final int f12477d;

    /* JADX INFO: renamed from: e */
    public final int f12478e;

    /* JADX INFO: renamed from: f */
    public final int f12479f;

    /* JADX INFO: renamed from: g */
    public final int f12480g;

    /* JADX INFO: renamed from: h */
    public final int f12481h;

    /* JADX INFO: renamed from: i */
    public final int f12482i;

    /* JADX INFO: renamed from: j */
    public final long f12483j;

    /* JADX INFO: renamed from: k */
    public final a f12484k;

    /* JADX INFO: renamed from: l */
    private final C7847E f12485l;

    /* JADX INFO: renamed from: Z0.C$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final long[] f12486a;

        /* JADX INFO: renamed from: b */
        public final long[] f12487b;

        public a(long[] jArr, long[] jArr2) {
            this.f12486a = jArr;
            this.f12487b = jArr2;
        }
    }

    public C2988C(byte[] bArr, int i8) {
        C0115F c0115f = new C0115F(bArr);
        c0115f.m123p(i8 * 8);
        this.f12474a = c0115f.m115h(16);
        this.f12475b = c0115f.m115h(16);
        this.f12476c = c0115f.m115h(24);
        this.f12477d = c0115f.m115h(24);
        int iM115h = c0115f.m115h(20);
        this.f12478e = iM115h;
        this.f12479f = m13816j(iM115h);
        this.f12480g = c0115f.m115h(3) + 1;
        int iM115h2 = c0115f.m115h(5) + 1;
        this.f12481h = iM115h2;
        this.f12482i = m13815e(iM115h2);
        this.f12483j = c0115f.m117j(36);
        this.f12484k = null;
        this.f12485l = null;
    }

    /* JADX INFO: renamed from: e */
    private static int m13815e(int i8) {
        if (i8 == 8) {
            return 1;
        }
        if (i8 == 12) {
            return 2;
        }
        if (i8 == 16) {
            return 4;
        }
        if (i8 == 20) {
            return 5;
        }
        if (i8 != 24) {
            return i8 != 32 ? -1 : 7;
        }
        return 6;
    }

    /* JADX INFO: renamed from: j */
    private static int m13816j(int i8) {
        switch (i8) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public C2988C m13817a(List list) {
        return new C2988C(this.f12474a, this.f12475b, this.f12476c, this.f12477d, this.f12478e, this.f12480g, this.f12481h, this.f12483j, this.f12484k, m13823h(new C7847E(list)));
    }

    /* JADX INFO: renamed from: b */
    public C2988C m13818b(a aVar) {
        return new C2988C(this.f12474a, this.f12475b, this.f12476c, this.f12477d, this.f12478e, this.f12480g, this.f12481h, this.f12483j, aVar, this.f12485l);
    }

    /* JADX INFO: renamed from: c */
    public C2988C m13819c(List list) {
        return new C2988C(this.f12474a, this.f12475b, this.f12476c, this.f12477d, this.f12478e, this.f12480g, this.f12481h, this.f12483j, this.f12484k, m13823h(AbstractC3014b0.m13893b(list)));
    }

    /* JADX INFO: renamed from: d */
    public long m13820d() {
        long j8;
        long j9;
        int i8 = this.f12477d;
        if (i8 > 0) {
            j8 = (((long) i8) + ((long) this.f12476c)) / 2;
            j9 = 1;
        } else {
            int i9 = this.f12474a;
            j8 = ((((i9 != this.f12475b || i9 <= 0) ? 4096L : i9) * ((long) this.f12480g)) * ((long) this.f12481h)) / 8;
            j9 = 64;
        }
        return j8 + j9;
    }

    /* JADX INFO: renamed from: f */
    public long m13821f() {
        long j8 = this.f12483j;
        if (j8 == 0) {
            return -9223372036854775807L;
        }
        return (j8 * 1000000) / ((long) this.f12478e);
    }

    /* JADX INFO: renamed from: g */
    public C7889x m13822g(byte[] bArr, C7847E c7847e) {
        bArr[4] = -128;
        int i8 = this.f12477d;
        if (i8 <= 0) {
            i8 = -1;
        }
        return new C7889x.b().m37095G0("audio/flac").m37130u0(i8).m37108Y(this.f12480g).m37096H0(this.f12478e).m37135z0(AbstractC0144e0.m412n0(this.f12481h)).m37126q0(Collections.singletonList(bArr)).m37133x0(m13823h(c7847e)).m37104U();
    }

    /* JADX INFO: renamed from: h */
    public C7847E m13823h(C7847E c7847e) {
        C7847E c7847e2 = this.f12485l;
        return c7847e2 == null ? c7847e : c7847e2.m36741b(c7847e);
    }

    /* JADX INFO: renamed from: i */
    public long m13824i(long j8) {
        return AbstractC0144e0.m420q((j8 * ((long) this.f12478e)) / 1000000, 0L, this.f12483j - 1);
    }

    C2988C(int i8, int i9, int i10, int i11, int i12, int i13, int i14, long j8, a aVar, C7847E c7847e) {
        this.f12474a = i8;
        this.f12475b = i9;
        this.f12476c = i10;
        this.f12477d = i11;
        this.f12478e = i12;
        this.f12479f = m13816j(i12);
        this.f12480g = i13;
        this.f12481h = i14;
        this.f12482i = m13815e(i14);
        this.f12483j = j8;
        this.f12484k = aVar;
        this.f12485l = c7847e;
    }
}
