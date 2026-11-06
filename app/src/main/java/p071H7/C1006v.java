package p071H7;

import java.util.Arrays;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;

/* JADX INFO: renamed from: H7.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1006v implements InterfaceC0996l {

    /* JADX INFO: renamed from: a */
    private char[] f3942a = C0988d.f3921c.m4311d();

    /* JADX INFO: renamed from: b */
    private int f3943b;

    /* JADX INFO: renamed from: d */
    private final void m4375d(int i8, int i9, String str) {
        byte b9;
        int length = str.length();
        while (i8 < length) {
            int iM4377f = m4377f(i9, 2);
            char cCharAt = str.charAt(i8);
            if (cCharAt >= AbstractC0982C.m4264a().length || (b9 = AbstractC0982C.m4264a()[cCharAt]) == 0) {
                int i10 = iM4377f + 1;
                this.f3942a[iM4377f] = cCharAt;
                i9 = i10;
            } else if (b9 == 1) {
                String str2 = AbstractC0982C.m4265b()[cCharAt];
                AbstractC6232n.m31000b(str2);
                int iM4377f2 = m4377f(iM4377f, str2.length());
                str2.getChars(0, str2.length(), this.f3942a, iM4377f2);
                i9 = iM4377f2 + str2.length();
                this.f3943b = i9;
            } else {
                char[] cArr = this.f3942a;
                cArr[iM4377f] = '\\';
                cArr[iM4377f + 1] = (char) b9;
                i9 = iM4377f + 2;
                this.f3943b = i9;
            }
            i8++;
        }
        int iM4377f3 = m4377f(i9, 1);
        this.f3942a[iM4377f3] = '\"';
        this.f3943b = iM4377f3 + 1;
    }

    /* JADX INFO: renamed from: e */
    private final void m4376e(int i8) {
        m4377f(this.f3943b, i8);
    }

    /* JADX INFO: renamed from: f */
    private final int m4377f(int i8, int i9) {
        int i10 = i9 + i8;
        char[] cArr = this.f3942a;
        if (cArr.length <= i10) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, AbstractC6584d.m32088b(i10, i8 * 2));
            AbstractC6232n.m31002d(cArrCopyOf, "copyOf(...)");
            this.f3942a = cArrCopyOf;
        }
        return i8;
    }

    @Override // p071H7.InterfaceC0996l
    /* JADX INFO: renamed from: a */
    public void mo4339a(char c9) {
        m4376e(1);
        char[] cArr = this.f3942a;
        int i8 = this.f3943b;
        this.f3943b = i8 + 1;
        cArr[i8] = c9;
    }

    @Override // p071H7.InterfaceC0996l
    /* JADX INFO: renamed from: b */
    public void mo4340b(String str) {
        AbstractC6232n.m31003e(str, "text");
        m4376e(str.length() + 2);
        char[] cArr = this.f3942a;
        int i8 = this.f3943b;
        int i9 = i8 + 1;
        cArr[i8] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i9);
        int i10 = length + i9;
        for (int i11 = i9; i11 < i10; i11++) {
            char c9 = cArr[i11];
            if (c9 < AbstractC0982C.m4264a().length && AbstractC0982C.m4264a()[c9] != 0) {
                m4375d(i11 - i9, i11, str);
                return;
            }
        }
        cArr[i10] = '\"';
        this.f3943b = i10 + 1;
    }

    @Override // p071H7.InterfaceC0996l
    /* JADX INFO: renamed from: c */
    public void mo4341c(String str) {
        AbstractC6232n.m31003e(str, "text");
        int length = str.length();
        if (length == 0) {
            return;
        }
        m4376e(length);
        str.getChars(0, str.length(), this.f3942a, this.f3943b);
        this.f3943b += length;
    }

    /* JADX INFO: renamed from: g */
    public void m4378g() {
        C0988d.f3921c.m4310c(this.f3942a);
    }

    public String toString() {
        return new String(this.f3942a, 0, this.f3943b);
    }

    @Override // p071H7.InterfaceC0996l
    public void writeLong(long j8) {
        mo4341c(String.valueOf(j8));
    }
}
