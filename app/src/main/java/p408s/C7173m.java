package p408s;

import p160R6.AbstractC2290v;
import p169S6.AbstractC2364j;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p417t.AbstractC7295a;
import p417t.AbstractC7298d;

/* JADX INFO: renamed from: s.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7173m extends AbstractC7174n {

    /* JADX INFO: renamed from: f */
    private int f31228f;

    public /* synthetic */ C7173m(int i8, int i9, AbstractC6226h abstractC6226h) {
        this((i9 & 1) != 0 ? 6 : i8);
    }

    /* JADX INFO: renamed from: h */
    private final int m33852h(int i8) {
        int i9 = this.f31232d;
        int i10 = i8 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr = this.f31229a;
            int i12 = i10 >> 3;
            int i13 = (i10 & 7) << 3;
            long j8 = ((jArr[i12 + 1] << (64 - i13)) & ((-i13) >> 63)) | (jArr[i12] >>> i13);
            long j9 = j8 & ((~j8) << 7) & (-9187201950435737472L);
            if (j9 != 0) {
                return (i10 + (Long.numberOfTrailingZeros(j9) >> 3)) & i9;
            }
            i11 += 8;
            i10 = (i10 + i11) & i9;
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m33853j() {
        this.f31228f = AbstractC7175o.m33868a(m33865c()) - this.f31233e;
    }

    /* JADX INFO: renamed from: k */
    private final void m33854k(int i8) {
        long[] jArr;
        if (i8 == 0) {
            jArr = AbstractC7175o.f31234a;
        } else {
            long[] jArr2 = new long[((i8 + 15) & (-8)) >> 3];
            AbstractC2364j.m10996s(jArr2, -9187201950435737472L, 0, 0, 6, null);
            int i9 = i8 >> 3;
            long j8 = 255 << ((i8 & 7) << 3);
            jArr2[i9] = (jArr2[i9] & (~j8)) | j8;
            jArr = jArr2;
        }
        this.f31229a = jArr;
        m33853j();
    }

    /* JADX INFO: renamed from: l */
    private final void m33855l(int i8) {
        int iMax = i8 > 0 ? Math.max(7, AbstractC7175o.m33870c(i8)) : 0;
        this.f31232d = iMax;
        m33854k(iMax);
        this.f31230b = iMax == 0 ? AbstractC7295a.f31527c : new Object[iMax];
        this.f31231c = iMax == 0 ? AbstractC7295a.f31527c : new Object[iMax];
    }

    /* JADX INFO: renamed from: f */
    public final void m33856f() {
        if (this.f31232d <= 8 || Long.compare(AbstractC2290v.m10707b(AbstractC2290v.m10707b(this.f31233e) * 32) ^ Long.MIN_VALUE, AbstractC2290v.m10707b(AbstractC2290v.m10707b(this.f31232d) * 25) ^ Long.MIN_VALUE) > 0) {
            m33861o(AbstractC7175o.m33869b(this.f31232d));
        } else {
            m33857g();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m33857g() {
        long[] jArr = this.f31229a;
        int i8 = this.f31232d;
        Object[] objArr = this.f31230b;
        Object[] objArr2 = this.f31231c;
        int i9 = (i8 + 7) >> 3;
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            long j8 = jArr[i11] & (-9187201950435737472L);
            jArr[i11] = (-72340172838076674L) & ((~j8) + (j8 >>> 7));
        }
        int iC = AbstractC2364j.m11003C(jArr);
        int i12 = iC - 1;
        jArr[i12] = (jArr[i12] & 72057594037927935L) | (-72057594037927936L);
        jArr[iC] = jArr[0];
        int i13 = 0;
        while (i13 != i8) {
            int i14 = i13 >> 3;
            int i15 = (i13 & 7) << 3;
            long j9 = (jArr[i14] >> i15) & 255;
            if (j9 != 128 && j9 == 254) {
                Object obj = objArr[i13];
                int iHashCode = (obj != null ? obj.hashCode() : i10) * (-862048943);
                int i16 = iHashCode ^ (iHashCode << 16);
                int i17 = i16 >>> 7;
                int iM33852h = m33852h(i17);
                int i18 = i17 & i8;
                int i19 = i10;
                if (((iM33852h - i18) & i8) / 8 == ((i13 - i18) & i8) / 8) {
                    jArr[i14] = (((long) (i16 & 127)) << i15) | ((~(255 << i15)) & jArr[i14]);
                    jArr[AbstractC2364j.m11003C(jArr)] = jArr[i19];
                } else {
                    int i20 = iM33852h >> 3;
                    long j10 = jArr[i20];
                    int i21 = (iM33852h & 7) << 3;
                    if (((j10 >> i21) & 255) == 128) {
                        jArr[i20] = (((long) (i16 & 127)) << i21) | (j10 & (~(255 << i21)));
                        jArr[i14] = (jArr[i14] & (~(255 << i15))) | (128 << i15);
                        objArr[iM33852h] = objArr[i13];
                        objArr[i13] = null;
                        objArr2[iM33852h] = objArr2[i13];
                        objArr2[i13] = null;
                    } else {
                        jArr[i20] = (((long) (i16 & 127)) << i21) | (j10 & (~(255 << i21)));
                        Object obj2 = objArr[iM33852h];
                        objArr[iM33852h] = objArr[i13];
                        objArr[i13] = obj2;
                        Object obj3 = objArr2[iM33852h];
                        objArr2[iM33852h] = objArr2[i13];
                        objArr2[i13] = obj3;
                        i13--;
                    }
                    jArr[AbstractC2364j.m11003C(jArr)] = jArr[i19];
                }
                i13++;
                i10 = i19;
            } else {
                i13++;
            }
        }
        m33853j();
    }

    /* JADX INFO: renamed from: i */
    public final int m33858i(Object obj) {
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i8 = iHashCode ^ (iHashCode << 16);
        int i9 = i8 >>> 7;
        int i10 = i8 & 127;
        int i11 = this.f31232d;
        int i12 = i9 & i11;
        int i13 = 0;
        while (true) {
            long[] jArr = this.f31229a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j8 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j9 = i10;
            int i16 = i10;
            long j10 = j8 ^ (j9 * 72340172838076673L);
            for (long j11 = (~j10) & (j10 - 72340172838076673L) & (-9187201950435737472L); j11 != 0; j11 &= j11 - 1) {
                int iNumberOfTrailingZeros = (i12 + (Long.numberOfTrailingZeros(j11) >> 3)) & i11;
                if (AbstractC6232n.m30999a(this.f31230b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j8) << 6) & j8 & (-9187201950435737472L)) != 0) {
                int iM33852h = m33852h(i9);
                if (this.f31228f == 0 && ((this.f31229a[iM33852h >> 3] >> ((iM33852h & 7) << 3)) & 255) != 254) {
                    m33856f();
                    iM33852h = m33852h(i9);
                }
                this.f31233e++;
                int i17 = this.f31228f;
                long[] jArr2 = this.f31229a;
                int i18 = iM33852h >> 3;
                long j12 = jArr2[i18];
                int i19 = (iM33852h & 7) << 3;
                this.f31228f = i17 - (((j12 >> i19) & 255) == 128 ? 1 : 0);
                int i20 = this.f31232d;
                long j13 = ((~(255 << i19)) & j12) | (j9 << i19);
                jArr2[i18] = j13;
                jArr2[(((iM33852h - 7) & i20) + (i20 & 7)) >> 3] = j13;
                return ~iM33852h;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
            i10 = i16;
        }
    }

    /* JADX INFO: renamed from: m */
    public final Object m33859m(Object obj) {
        int iNumberOfTrailingZeros;
        int i8 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i9 = iHashCode ^ (iHashCode << 16);
        int i10 = i9 & 127;
        int i11 = this.f31232d;
        int i12 = i9 >>> 7;
        loop0: while (true) {
            int i13 = i12 & i11;
            long[] jArr = this.f31229a;
            int i14 = i13 >> 3;
            int i15 = (i13 & 7) << 3;
            long j8 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j9 = (((long) i10) * 72340172838076673L) ^ j8;
            for (long j10 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L); j10 != 0; j10 &= j10 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j10) >> 3) + i13) & i11;
                if (AbstractC6232n.m30999a(this.f31230b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j8 & ((~j8) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i8 += 8;
            i12 = i13 + i8;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return m33860n(iNumberOfTrailingZeros);
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public final Object m33860n(int i8) {
        this.f31233e--;
        long[] jArr = this.f31229a;
        int i9 = this.f31232d;
        int i10 = i8 >> 3;
        int i11 = (i8 & 7) << 3;
        long j8 = (jArr[i10] & (~(255 << i11))) | (254 << i11);
        jArr[i10] = j8;
        jArr[(((i8 - 7) & i9) + (i9 & 7)) >> 3] = j8;
        this.f31230b[i8] = null;
        Object[] objArr = this.f31231c;
        Object obj = objArr[i8];
        objArr[i8] = null;
        return obj;
    }

    /* JADX INFO: renamed from: o */
    public final void m33861o(int i8) {
        int i9;
        long[] jArr = this.f31229a;
        Object[] objArr = this.f31230b;
        Object[] objArr2 = this.f31231c;
        int i10 = this.f31232d;
        m33855l(i8);
        long[] jArr2 = this.f31229a;
        Object[] objArr3 = this.f31230b;
        Object[] objArr4 = this.f31231c;
        int i11 = this.f31232d;
        int i12 = 0;
        while (i12 < i10) {
            if (((jArr[i12 >> 3] >> ((i12 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i12];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i13 = iHashCode ^ (iHashCode << 16);
                int iM33852h = m33852h(i13 >>> 7);
                i9 = i12;
                long j8 = i13 & 127;
                int i14 = iM33852h >> 3;
                int i15 = (iM33852h & 7) << 3;
                long j9 = (j8 << i15) | (jArr2[i14] & (~(255 << i15)));
                jArr2[i14] = j9;
                jArr2[(((iM33852h - 7) & i11) + (i11 & 7)) >> 3] = j9;
                objArr3[iM33852h] = obj;
                objArr4[iM33852h] = objArr2[i9];
            } else {
                i9 = i12;
            }
            i12 = i9 + 1;
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m33862p(Object obj, Object obj2) {
        int iM33858i = m33858i(obj);
        if (iM33858i < 0) {
            iM33858i = ~iM33858i;
        }
        this.f31230b[iM33858i] = obj;
        this.f31231c[iM33858i] = obj2;
    }

    public C7173m(int i8) {
        super(null);
        if (!(i8 >= 0)) {
            AbstractC7298d.m34310a("Capacity must be a positive value.");
        }
        m33855l(AbstractC7175o.m33871d(i8));
    }
}
