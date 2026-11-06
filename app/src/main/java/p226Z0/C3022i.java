package p226Z0;

import java.util.Arrays;
import p010B0.AbstractC0144e0;

/* JADX INFO: renamed from: Z0.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3022i implements InterfaceC3002Q {

    /* JADX INFO: renamed from: a */
    public final int f12642a;

    /* JADX INFO: renamed from: b */
    public final int[] f12643b;

    /* JADX INFO: renamed from: c */
    public final long[] f12644c;

    /* JADX INFO: renamed from: d */
    public final long[] f12645d;

    /* JADX INFO: renamed from: e */
    public final long[] f12646e;

    /* JADX INFO: renamed from: f */
    private final long f12647f;

    public C3022i(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f12643b = iArr;
        this.f12644c = jArr;
        this.f12645d = jArr2;
        this.f12646e = jArr3;
        int length = iArr.length;
        this.f12642a = length;
        if (length > 0) {
            this.f12647f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f12647f = 0L;
        }
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: c */
    public boolean mo3954c() {
        return true;
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: e */
    public /* synthetic */ boolean mo3955e() {
        return AbstractC3001P.m13865a(this);
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: f */
    public InterfaceC3002Q.a mo3956f(long j8) {
        int iM13955i = m13955i(j8);
        C3003S c3003s = new C3003S(this.f12646e[iM13955i], this.f12644c[iM13955i]);
        if (c3003s.f12535a >= j8 || iM13955i == this.f12642a - 1) {
            return new InterfaceC3002Q.a(c3003s);
        }
        int i8 = iM13955i + 1;
        return new InterfaceC3002Q.a(c3003s, new C3003S(this.f12646e[i8], this.f12644c[i8]));
    }

    @Override // p226Z0.InterfaceC3002Q
    /* JADX INFO: renamed from: h */
    public long mo3957h() {
        return this.f12647f;
    }

    /* JADX INFO: renamed from: i */
    public int m13955i(long j8) {
        return AbstractC0144e0.m393h(this.f12646e, j8, true, true);
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f12642a + ", sizes=" + Arrays.toString(this.f12643b) + ", offsets=" + Arrays.toString(this.f12644c) + ", timeUs=" + Arrays.toString(this.f12646e) + ", durationsUs=" + Arrays.toString(this.f12645d) + ")";
    }
}
