package com.google.android.gms.internal.measurement;

import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.J4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4590J4 extends AbstractC4608L4 {

    /* JADX INFO: renamed from: e */
    private final byte[] f20995e;

    /* JADX INFO: renamed from: f */
    private final int f20996f;

    /* JADX INFO: renamed from: g */
    private int f20997g;

    C4590J4(byte[] bArr, int i8, int i9) {
        super(null);
        int length = bArr.length;
        if (((length - i9) | i9) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i9)));
        }
        this.f20995e = bArr;
        this.f20997g = 0;
        this.f20996f = i9;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: A */
    public final void mo23704A(long j8) throws C4599K4 {
        int i8 = this.f20997g;
        try {
            byte[] bArr = this.f20995e;
            bArr[i8] = (byte) j8;
            bArr[i8 + 1] = (byte) (j8 >> 8);
            bArr[i8 + 2] = (byte) (j8 >> 16);
            bArr[i8 + 3] = (byte) (j8 >> 24);
            bArr[i8 + 4] = (byte) (j8 >> 32);
            bArr[i8 + 5] = (byte) (j8 >> 40);
            bArr[i8 + 6] = (byte) (j8 >> 48);
            bArr[i8 + 7] = (byte) (j8 >> 56);
            this.f20997g = i8 + 8;
        } catch (IndexOutOfBoundsException e9) {
            throw new C4599K4(i8, this.f20996f, 8, e9);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: B */
    public final void mo23705B(byte[] bArr, int i8, int i9) {
        m23708F(bArr, 0, i9);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: C */
    public final void mo23706C(String str) throws C4599K4 {
        int i8 = this.f20997g;
        try {
            int iM23771E = AbstractC4608L4.m23771E(str.length() * 3);
            int iM23771E2 = AbstractC4608L4.m23771E(str.length());
            if (iM23771E2 != iM23771E) {
                mo23724x(AbstractC4800h6.m24628b(str));
                byte[] bArr = this.f20995e;
                int i9 = this.f20997g;
                this.f20997g = AbstractC4800h6.m24629c(str, bArr, i9, this.f20996f - i9);
                return;
            }
            int i10 = i8 + iM23771E2;
            this.f20997g = i10;
            int iM24629c = AbstractC4800h6.m24629c(str, this.f20995e, i10, this.f20996f - i10);
            this.f20997g = i8;
            mo23724x((iM24629c - i8) - iM23771E2);
            this.f20997g = iM24629c;
        } catch (C4791g6 e9) {
            this.f20997g = i8;
            m23779f(str, e9);
        } catch (IndexOutOfBoundsException e10) {
            throw new C4599K4(e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: D */
    public final int mo23707D() {
        return this.f20996f - this.f20997g;
    }

    /* JADX INFO: renamed from: F */
    public final void m23708F(byte[] bArr, int i8, int i9) {
        try {
            System.arraycopy(bArr, 0, this.f20995e, this.f20997g, i9);
            this.f20997g += i9;
        } catch (IndexOutOfBoundsException e9) {
            throw new C4599K4(this.f20997g, this.f20996f, i9, e9);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: i */
    public final void mo23709i(int i8, int i9) throws C4599K4 {
        mo23724x((i8 << 3) | i9);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: j */
    public final void mo23710j(int i8, int i9) throws C4599K4 {
        mo23724x(i8 << 3);
        mo23723w(i9);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: k */
    public final void mo23711k(int i8, int i9) throws C4599K4 {
        mo23724x(i8 << 3);
        mo23724x(i9);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: l */
    public final void mo23712l(int i8, int i9) throws C4599K4 {
        mo23724x((i8 << 3) | 5);
        mo23725y(i9);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: m */
    public final void mo23713m(int i8, long j8) throws C4599K4 {
        mo23724x(i8 << 3);
        mo23726z(j8);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: n */
    public final void mo23714n(int i8, long j8) throws C4599K4 {
        mo23724x((i8 << 3) | 1);
        mo23704A(j8);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: o */
    public final void mo23715o(int i8, boolean z8) throws C4599K4 {
        mo23724x(i8 << 3);
        mo23722v(z8 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: p */
    public final void mo23716p(int i8, String str) throws C4599K4 {
        mo23724x((i8 << 3) | 2);
        mo23706C(str);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: q */
    public final void mo23717q(int i8, AbstractC4563G4 abstractC4563G4) throws C4599K4 {
        mo23724x((i8 << 3) | 2);
        mo23718r(abstractC4563G4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: r */
    public final void mo23718r(AbstractC4563G4 abstractC4563G4) throws C4599K4 {
        mo23724x(abstractC4563G4.mo23557e());
        abstractC4563G4.mo23651l(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: s */
    public final void mo23719s(byte[] bArr, int i8, int i9) throws C4599K4 {
        mo23724x(i9);
        m23708F(bArr, 0, i9);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: t */
    final void mo23720t(int i8, InterfaceC4519B5 interfaceC4519B5, InterfaceC4618M5 interfaceC4618M5) throws C4599K4 {
        mo23724x((i8 << 3) | 2);
        mo23724x(((AbstractC4897s4) interfaceC4519B5).mo24403f(interfaceC4618M5));
        interfaceC4618M5.mo23640h(interfaceC4519B5, this.f21021a);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: u */
    public final void mo23721u(InterfaceC4519B5 interfaceC4519B5) throws C4599K4 {
        mo23724x(interfaceC4519B5.mo23559a());
        interfaceC4519B5.mo23561c(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: v */
    public final void mo23722v(byte b9) throws C4599K4 {
        int i8 = this.f20997g;
        try {
            int i9 = i8 + 1;
            try {
                this.f20995e[i8] = b9;
                this.f20997g = i9;
            } catch (IndexOutOfBoundsException e9) {
                e = e9;
                i8 = i9;
                throw new C4599K4(i8, this.f20996f, 1, e);
            }
        } catch (IndexOutOfBoundsException e10) {
            e = e10;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: w */
    public final void mo23723w(int i8) throws C4599K4 {
        if (i8 >= 0) {
            mo23724x(i8);
        } else {
            mo23726z(i8);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: x */
    public final void mo23724x(int i8) throws C4599K4 {
        int i9;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i10 = this.f20997g;
        while ((i8 & (-128)) != 0) {
            try {
                i9 = i10 + 1;
                try {
                    this.f20995e[i10] = (byte) (i8 | 128);
                    i8 >>>= 7;
                    i10 = i9;
                } catch (IndexOutOfBoundsException e9) {
                    indexOutOfBoundsException = e9;
                    i10 = i9;
                    throw new C4599K4(i10, this.f20996f, 1, indexOutOfBoundsException);
                }
            } catch (IndexOutOfBoundsException e10) {
                indexOutOfBoundsException = e10;
                throw new C4599K4(i10, this.f20996f, 1, indexOutOfBoundsException);
            }
        }
        i9 = i10 + 1;
        this.f20995e[i10] = (byte) i8;
        this.f20997g = i9;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: y */
    public final void mo23725y(int i8) throws C4599K4 {
        int i9 = this.f20997g;
        try {
            byte[] bArr = this.f20995e;
            bArr[i9] = (byte) i8;
            bArr[i9 + 1] = (byte) (i8 >> 8);
            bArr[i9 + 2] = (byte) (i8 >> 16);
            bArr[i9 + 3] = (byte) (i8 >> 24);
            this.f20997g = i9 + 4;
        } catch (IndexOutOfBoundsException e9) {
            throw new C4599K4(i9, this.f20996f, 4, e9);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4608L4
    /* JADX INFO: renamed from: z */
    public final void mo23726z(long j8) throws C4599K4 {
        int i8;
        IndexOutOfBoundsException indexOutOfBoundsException;
        boolean z8 = AbstractC4608L4.f21019c;
        int i9 = this.f20997g;
        if (!z8 || this.f20996f - i9 < 10) {
            while ((j8 & (-128)) != 0) {
                try {
                    int i10 = i9 + 1;
                    try {
                        this.f20995e[i9] = (byte) (((int) j8) | 128);
                        j8 >>>= 7;
                        i9 = i10;
                    } catch (IndexOutOfBoundsException e9) {
                        indexOutOfBoundsException = e9;
                        i9 = i10;
                        throw new C4599K4(i9, this.f20996f, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e10) {
                    indexOutOfBoundsException = e10;
                }
            }
            i8 = i9 + 1;
            try {
                this.f20995e[i9] = (byte) j8;
            } catch (IndexOutOfBoundsException e11) {
                indexOutOfBoundsException = e11;
                i9 = i8;
                throw new C4599K4(i9, this.f20996f, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j8 & (-128)) != 0) {
                AbstractC4773e6.m24524u(this.f20995e, i9, (byte) (((int) j8) | 128));
                j8 >>>= 7;
                i9++;
            }
            i8 = i9 + 1;
            AbstractC4773e6.m24524u(this.f20995e, i9, (byte) j8);
        }
        this.f20997g = i8;
    }
}
