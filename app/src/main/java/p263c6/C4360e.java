package p263c6;

import java.util.Arrays;

/* JADX INFO: renamed from: c6.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4360e {

    /* JADX INFO: renamed from: a */
    private final CharSequence f20256a;

    /* JADX INFO: renamed from: b */
    private final int f20257b;

    /* JADX INFO: renamed from: c */
    private final int f20258c;

    /* JADX INFO: renamed from: d */
    private final byte[] f20259d;

    public C4360e(CharSequence charSequence, int i8, int i9) {
        this.f20256a = charSequence;
        this.f20258c = i8;
        this.f20257b = i9;
        byte[] bArr = new byte[i8 * i9];
        this.f20259d = bArr;
        Arrays.fill(bArr, (byte) -1);
    }

    /* JADX INFO: renamed from: a */
    private void m22821a(int i8) {
        m22825f(this.f20257b - 1, 0, i8, 1);
        m22825f(this.f20257b - 1, 1, i8, 2);
        m22825f(this.f20257b - 1, 2, i8, 3);
        m22825f(0, this.f20258c - 2, i8, 4);
        m22825f(0, this.f20258c - 1, i8, 5);
        m22825f(1, this.f20258c - 1, i8, 6);
        m22825f(2, this.f20258c - 1, i8, 7);
        m22825f(3, this.f20258c - 1, i8, 8);
    }

    /* JADX INFO: renamed from: b */
    private void m22822b(int i8) {
        m22825f(this.f20257b - 3, 0, i8, 1);
        m22825f(this.f20257b - 2, 0, i8, 2);
        m22825f(this.f20257b - 1, 0, i8, 3);
        m22825f(0, this.f20258c - 4, i8, 4);
        m22825f(0, this.f20258c - 3, i8, 5);
        m22825f(0, this.f20258c - 2, i8, 6);
        m22825f(0, this.f20258c - 1, i8, 7);
        m22825f(1, this.f20258c - 1, i8, 8);
    }

    /* JADX INFO: renamed from: c */
    private void m22823c(int i8) {
        m22825f(this.f20257b - 3, 0, i8, 1);
        m22825f(this.f20257b - 2, 0, i8, 2);
        m22825f(this.f20257b - 1, 0, i8, 3);
        m22825f(0, this.f20258c - 2, i8, 4);
        m22825f(0, this.f20258c - 1, i8, 5);
        m22825f(1, this.f20258c - 1, i8, 6);
        m22825f(2, this.f20258c - 1, i8, 7);
        m22825f(3, this.f20258c - 1, i8, 8);
    }

    /* JADX INFO: renamed from: d */
    private void m22824d(int i8) {
        m22825f(this.f20257b - 1, 0, i8, 1);
        m22825f(this.f20257b - 1, this.f20258c - 1, i8, 2);
        m22825f(0, this.f20258c - 3, i8, 3);
        m22825f(0, this.f20258c - 2, i8, 4);
        m22825f(0, this.f20258c - 1, i8, 5);
        m22825f(1, this.f20258c - 3, i8, 6);
        m22825f(1, this.f20258c - 2, i8, 7);
        m22825f(1, this.f20258c - 1, i8, 8);
    }

    /* JADX INFO: renamed from: f */
    private void m22825f(int i8, int i9, int i10, int i11) {
        if (i8 < 0) {
            int i12 = this.f20257b;
            i8 += i12;
            i9 += 4 - ((i12 + 4) % 8);
        }
        if (i9 < 0) {
            int i13 = this.f20258c;
            i9 += i13;
            i8 += 4 - ((i13 + 4) % 8);
        }
        m22827i(i9, i8, (this.f20256a.charAt(i10) & (1 << (8 - i11))) != 0);
    }

    /* JADX INFO: renamed from: g */
    private boolean m22826g(int i8, int i9) {
        return this.f20259d[(i9 * this.f20258c) + i8] < 0;
    }

    /* JADX INFO: renamed from: i */
    private void m22827i(int i8, int i9, boolean z8) {
        this.f20259d[(i9 * this.f20258c) + i8] = z8 ? (byte) 1 : (byte) 0;
    }

    /* JADX INFO: renamed from: j */
    private void m22828j(int i8, int i9, int i10) {
        int i11 = i8 - 2;
        int i12 = i9 - 2;
        m22825f(i11, i12, i10, 1);
        int i13 = i9 - 1;
        m22825f(i11, i13, i10, 2);
        int i14 = i8 - 1;
        m22825f(i14, i12, i10, 3);
        m22825f(i14, i13, i10, 4);
        m22825f(i14, i9, i10, 5);
        m22825f(i8, i12, i10, 6);
        m22825f(i8, i13, i10, 7);
        m22825f(i8, i9, i10, 8);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m22829e(int i8, int i9) {
        return this.f20259d[(i9 * this.f20258c) + i8] == 1;
    }

    /* JADX INFO: renamed from: h */
    public final void m22830h() {
        int i8;
        int i9;
        int i10 = 0;
        int i11 = 0;
        int i12 = 4;
        while (true) {
            if (i12 == this.f20257b && i10 == 0) {
                m22821a(i11);
                i11++;
            }
            if (i12 == this.f20257b - 2 && i10 == 0 && this.f20258c % 4 != 0) {
                m22822b(i11);
                i11++;
            }
            if (i12 == this.f20257b - 2 && i10 == 0 && this.f20258c % 8 == 4) {
                m22823c(i11);
                i11++;
            }
            if (i12 == this.f20257b + 4 && i10 == 2 && this.f20258c % 8 == 0) {
                m22824d(i11);
                i11++;
            }
            while (true) {
                if (i12 < this.f20257b && i10 >= 0 && m22826g(i10, i12)) {
                    m22828j(i12, i10, i11);
                    i11++;
                }
                int i13 = i12 - 2;
                int i14 = i10 + 2;
                if (i13 < 0 || i14 >= this.f20258c) {
                    break;
                }
                i12 = i13;
                i10 = i14;
            }
            int i15 = i12 - 1;
            int i16 = i10 + 5;
            while (true) {
                if (i15 >= 0 && i16 < this.f20258c && m22826g(i16, i15)) {
                    m22828j(i15, i16, i11);
                    i11++;
                }
                int i17 = i15 + 2;
                int i18 = i16 - 2;
                i8 = this.f20257b;
                if (i17 >= i8 || i18 < 0) {
                    break;
                }
                i15 = i17;
                i16 = i18;
            }
            i12 = i15 + 5;
            i10 = i16 - 1;
            if (i12 >= i8 && i10 >= (i9 = this.f20258c)) {
                break;
            }
        }
        if (m22826g(i9 - 1, i8 - 1)) {
            m22827i(this.f20258c - 1, this.f20257b - 1, true);
            m22827i(this.f20258c - 2, this.f20257b - 2, true);
        }
    }
}
