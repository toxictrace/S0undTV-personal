package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Y5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4720Y5 {

    /* JADX INFO: renamed from: f */
    private static final C4720Y5 f21271f = new C4720Y5(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    private int f21272a;

    /* JADX INFO: renamed from: b */
    private int[] f21273b;

    /* JADX INFO: renamed from: c */
    private Object[] f21274c;

    /* JADX INFO: renamed from: d */
    private int f21275d = -1;

    /* JADX INFO: renamed from: e */
    private boolean f21276e;

    private C4720Y5(int i8, int[] iArr, Object[] objArr, boolean z8) {
        this.f21272a = i8;
        this.f21273b = iArr;
        this.f21274c = objArr;
        this.f21276e = z8;
    }

    /* JADX INFO: renamed from: a */
    public static C4720Y5 m24181a() {
        return f21271f;
    }

    /* JADX INFO: renamed from: b */
    static C4720Y5 m24182b() {
        return new C4720Y5(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: c */
    static C4720Y5 m24183c(C4720Y5 c4720y5, C4720Y5 c4720y6) {
        int i8 = c4720y5.f21272a + c4720y6.f21272a;
        int[] iArrCopyOf = Arrays.copyOf(c4720y5.f21273b, i8);
        System.arraycopy(c4720y6.f21273b, 0, iArrCopyOf, c4720y5.f21272a, c4720y6.f21272a);
        Object[] objArrCopyOf = Arrays.copyOf(c4720y5.f21274c, i8);
        System.arraycopy(c4720y6.f21274c, 0, objArrCopyOf, c4720y5.f21272a, c4720y6.f21272a);
        return new C4720Y5(i8, iArrCopyOf, objArrCopyOf, true);
    }

    /* JADX INFO: renamed from: l */
    private final void m24184l(int i8) {
        int[] iArr = this.f21273b;
        if (i8 > iArr.length) {
            int i9 = this.f21272a;
            int i10 = i9 + (i9 / 2);
            if (i10 >= i8) {
                i8 = i10;
            }
            if (i8 < 8) {
                i8 = 8;
            }
            this.f21273b = Arrays.copyOf(iArr, i8);
            this.f21274c = Arrays.copyOf(this.f21274c, i8);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m24185d() {
        if (this.f21276e) {
            this.f21276e = false;
        }
    }

    /* JADX INFO: renamed from: e */
    final void m24186e() {
        if (!this.f21276e) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C4720Y5)) {
            return false;
        }
        C4720Y5 c4720y5 = (C4720Y5) obj;
        int i8 = this.f21272a;
        if (i8 == c4720y5.f21272a) {
            int[] iArr = this.f21273b;
            int[] iArr2 = c4720y5.f21273b;
            for (int i9 = 0; i9 < i8; i9++) {
                if (iArr[i9] == iArr2[i9]) {
                }
            }
            Object[] objArr = this.f21274c;
            Object[] objArr2 = c4720y5.f21274c;
            int i10 = this.f21272a;
            for (int i11 = 0; i11 < i10; i11++) {
                if (objArr[i11].equals(objArr2[i11])) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m24187f(InterfaceC4827k6 interfaceC4827k6) {
        if (this.f21272a != 0) {
            for (int i8 = 0; i8 < this.f21272a; i8++) {
                int i9 = this.f21273b[i8];
                Object obj = this.f21274c[i8];
                int i10 = i9 & 7;
                int i11 = i9 >>> 3;
                if (i10 == 0) {
                    interfaceC4827k6.mo23828i(i11, ((Long) obj).longValue());
                } else if (i10 == 1) {
                    interfaceC4827k6.mo23821b(i11, ((Long) obj).longValue());
                } else if (i10 == 2) {
                    interfaceC4827k6.mo23820a(i11, (AbstractC4563G4) obj);
                } else if (i10 == 3) {
                    interfaceC4827k6.mo23834o(i11);
                    ((C4720Y5) obj).m24187f(interfaceC4827k6);
                    interfaceC4827k6.mo23837r(i11);
                } else {
                    if (i10 != 5) {
                        throw new RuntimeException(new C4817j5("Protocol message tag had invalid wire type."));
                    }
                    interfaceC4827k6.mo23825f(i11, ((Integer) obj).intValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m24188g() {
        int i8 = this.f21275d;
        if (i8 != -1) {
            return i8;
        }
        int iM23771E = 0;
        for (int i9 = 0; i9 < this.f21272a; i9++) {
            int i10 = this.f21273b[i9] >>> 3;
            AbstractC4563G4 abstractC4563G4 = (AbstractC4563G4) this.f21274c[i9];
            int iM23771E2 = AbstractC4608L4.m23771E(8);
            int iM23771E3 = AbstractC4608L4.m23771E(16) + AbstractC4608L4.m23771E(i10);
            int iM23771E4 = AbstractC4608L4.m23771E(24);
            int iMo23557e = abstractC4563G4.mo23557e();
            iM23771E += iM23771E2 + iM23771E2 + iM23771E3 + iM23771E4 + AbstractC4608L4.m23771E(iMo23557e) + iMo23557e;
        }
        this.f21275d = iM23771E;
        return iM23771E;
    }

    /* JADX INFO: renamed from: h */
    public final int m24189h() {
        int iM23771E;
        int iM23772a;
        int iM23771E2;
        int i8 = this.f21275d;
        if (i8 != -1) {
            return i8;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < this.f21272a; i10++) {
            int i11 = this.f21273b[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 != 0) {
                if (i13 == 1) {
                    ((Long) this.f21274c[i10]).getClass();
                    iM23771E2 = AbstractC4608L4.m23771E(i12 << 3) + 8;
                } else if (i13 == 2) {
                    int i14 = i12 << 3;
                    AbstractC4563G4 abstractC4563G4 = (AbstractC4563G4) this.f21274c[i10];
                    int iM23771E3 = AbstractC4608L4.m23771E(i14);
                    int iMo23557e = abstractC4563G4.mo23557e();
                    iM23771E2 = iM23771E3 + AbstractC4608L4.m23771E(iMo23557e) + iMo23557e;
                } else if (i13 == 3) {
                    int iM23771E4 = AbstractC4608L4.m23771E(i12 << 3);
                    iM23771E = iM23771E4 + iM23771E4;
                    iM23772a = ((C4720Y5) this.f21274c[i10]).m24189h();
                } else {
                    if (i13 != 5) {
                        throw new IllegalStateException(new C4817j5("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f21274c[i10]).getClass();
                    iM23771E2 = AbstractC4608L4.m23771E(i12 << 3) + 4;
                }
                i9 += iM23771E2;
            } else {
                int i15 = i12 << 3;
                long jLongValue = ((Long) this.f21274c[i10]).longValue();
                iM23771E = AbstractC4608L4.m23771E(i15);
                iM23772a = AbstractC4608L4.m23772a(jLongValue);
            }
            iM23771E2 = iM23771E + iM23772a;
            i9 += iM23771E2;
        }
        this.f21275d = i9;
        return i9;
    }

    public final int hashCode() {
        int i8 = this.f21272a;
        int i9 = i8 + 527;
        int[] iArr = this.f21273b;
        int iHashCode = 17;
        int i10 = 17;
        for (int i11 = 0; i11 < i8; i11++) {
            i10 = (i10 * 31) + iArr[i11];
        }
        int i12 = ((i9 * 31) + i10) * 31;
        Object[] objArr = this.f21274c;
        int i13 = this.f21272a;
        for (int i14 = 0; i14 < i13; i14++) {
            iHashCode = (iHashCode * 31) + objArr[i14].hashCode();
        }
        return i12 + iHashCode;
    }

    /* JADX INFO: renamed from: i */
    final void m24190i(StringBuilder sb, int i8) {
        for (int i9 = 0; i9 < this.f21272a; i9++) {
            AbstractC4537D5.m23579b(sb, i8, String.valueOf(this.f21273b[i9] >>> 3), this.f21274c[i9]);
        }
    }

    /* JADX INFO: renamed from: j */
    final void m24191j(int i8, Object obj) {
        m24186e();
        m24184l(this.f21272a + 1);
        int[] iArr = this.f21273b;
        int i9 = this.f21272a;
        iArr[i9] = i8;
        this.f21274c[i9] = obj;
        this.f21272a = i9 + 1;
    }

    /* JADX INFO: renamed from: k */
    final C4720Y5 m24192k(C4720Y5 c4720y5) {
        if (c4720y5.equals(f21271f)) {
            return this;
        }
        m24186e();
        int i8 = this.f21272a + c4720y5.f21272a;
        m24184l(i8);
        System.arraycopy(c4720y5.f21273b, 0, this.f21273b, this.f21272a, c4720y5.f21272a);
        System.arraycopy(c4720y5.f21274c, 0, this.f21274c, this.f21272a, c4720y5.f21272a);
        this.f21272a = i8;
        return this;
    }
}
