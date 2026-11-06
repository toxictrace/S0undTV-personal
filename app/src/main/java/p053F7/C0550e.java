package p053F7;

import p035D7.InterfaceC0368d;
import p169S6.AbstractC2364j;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F7.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0550e {

    /* JADX INFO: renamed from: e */
    private static final a f2367e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final long[] f2368f = new long[0];

    /* JADX INFO: renamed from: a */
    private final InterfaceC0368d f2369a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6127p f2370b;

    /* JADX INFO: renamed from: c */
    private long f2371c;

    /* JADX INFO: renamed from: d */
    private final long[] f2372d;

    /* JADX INFO: renamed from: F7.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C0550e(InterfaceC0368d interfaceC0368d, InterfaceC6127p interfaceC6127p) {
        AbstractC6232n.m31003e(interfaceC0368d, "descriptor");
        AbstractC6232n.m31003e(interfaceC6127p, "readIfAbsent");
        this.f2369a = interfaceC0368d;
        this.f2370b = interfaceC6127p;
        int iMo1628f = interfaceC0368d.mo1628f();
        if (iMo1628f <= 64) {
            this.f2371c = iMo1628f != 64 ? (-1) << iMo1628f : 0L;
            this.f2372d = f2368f;
        } else {
            this.f2371c = 0L;
            this.f2372d = m2636e(iMo1628f);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m2634b(int i8) {
        int i9 = (i8 >>> 6) - 1;
        long[] jArr = this.f2372d;
        jArr[i9] = jArr[i9] | (1 << (i8 & 63));
    }

    /* JADX INFO: renamed from: c */
    private final int m2635c() {
        int length = this.f2372d.length;
        int i8 = 0;
        while (i8 < length) {
            int i9 = i8 + 1;
            int i10 = i9 * 64;
            long j8 = this.f2372d[i8];
            while (j8 != -1) {
                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j8);
                j8 |= 1 << iNumberOfTrailingZeros;
                int i11 = iNumberOfTrailingZeros + i10;
                if (((Boolean) this.f2370b.invoke(this.f2369a, Integer.valueOf(i11))).booleanValue()) {
                    this.f2372d[i8] = j8;
                    return i11;
                }
            }
            this.f2372d[i8] = j8;
            i8 = i9;
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    private final long[] m2636e(int i8) {
        long[] jArr = new long[(i8 - 1) >>> 6];
        if ((i8 & 63) != 0) {
            jArr[AbstractC2364j.m11003C(jArr)] = (-1) << i8;
        }
        return jArr;
    }

    /* JADX INFO: renamed from: a */
    public final void m2637a(int i8) {
        if (i8 < 64) {
            this.f2371c |= 1 << i8;
        } else {
            m2634b(i8);
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m2638d() {
        int iNumberOfTrailingZeros;
        int iMo1628f = this.f2369a.mo1628f();
        do {
            long j8 = this.f2371c;
            if (j8 == -1) {
                if (iMo1628f > 64) {
                    return m2635c();
                }
                return -1;
            }
            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j8);
            this.f2371c |= 1 << iNumberOfTrailingZeros;
        } while (!((Boolean) this.f2370b.invoke(this.f2369a, Integer.valueOf(iNumberOfTrailingZeros))).booleanValue());
        return iNumberOfTrailingZeros;
    }
}
