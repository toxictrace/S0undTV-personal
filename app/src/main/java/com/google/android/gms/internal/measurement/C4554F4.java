package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.F4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4554F4 extends AbstractC4545E4 {

    /* JADX INFO: renamed from: p */
    protected final byte[] f20952p;

    C4554F4(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.f20952p = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4563G4
    /* JADX INFO: renamed from: b */
    public byte mo23555b(int i8) {
        return this.f20952p[i8];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4563G4
    /* JADX INFO: renamed from: d */
    byte mo23556d(int i8) {
        return this.f20952p[i8];
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4563G4
    /* JADX INFO: renamed from: e */
    public int mo23557e() {
        return this.f20952p.length;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4563G4
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC4563G4) || mo23557e() != ((AbstractC4563G4) obj).mo23557e()) {
            return false;
        }
        if (mo23557e() == 0) {
            return true;
        }
        if (!(obj instanceof C4554F4)) {
            return obj.equals(this);
        }
        C4554F4 c4554f4 = (C4554F4) obj;
        int iM23679o = m23679o();
        int iM23679o2 = c4554f4.m23679o();
        if (iM23679o != 0 && iM23679o2 != 0 && iM23679o != iM23679o2) {
            return false;
        }
        int iMo23557e = mo23557e();
        if (iMo23557e > c4554f4.mo23557e()) {
            int iMo23557e2 = mo23557e();
            StringBuilder sb = new StringBuilder(String.valueOf(iMo23557e).length() + 18 + String.valueOf(iMo23557e2).length());
            sb.append("Length too large: ");
            sb.append(iMo23557e);
            sb.append(iMo23557e2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (iMo23557e > c4554f4.mo23557e()) {
            int iMo23557e3 = c4554f4.mo23557e();
            StringBuilder sb2 = new StringBuilder(String.valueOf(iMo23557e).length() + 27 + String.valueOf(iMo23557e3).length());
            sb2.append("Ran off end of other: 0, ");
            sb2.append(iMo23557e);
            sb2.append(", ");
            sb2.append(iMo23557e3);
            throw new IllegalArgumentException(sb2.toString());
        }
        byte[] bArr = this.f20952p;
        byte[] bArr2 = c4554f4.f20952p;
        c4554f4.mo23558u();
        int i8 = 0;
        int i9 = 0;
        while (i8 < iMo23557e) {
            if (bArr[i8] != bArr2[i9]) {
                return false;
            }
            i8++;
            i9++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4563G4
    /* JADX INFO: renamed from: f */
    public final AbstractC4563G4 mo23650f(int i8, int i9) {
        int iM23678r = AbstractC4563G4.m23678r(0, i9, mo23557e());
        return iM23678r == 0 ? AbstractC4563G4.f20962o : new C4518B4(this.f20952p, 0, iM23678r);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4563G4
    /* JADX INFO: renamed from: l */
    final void mo23651l(AbstractC4942x4 abstractC4942x4) {
        ((C4590J4) abstractC4942x4).m23708F(this.f20952p, 0, mo23557e());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4563G4
    /* JADX INFO: renamed from: m */
    protected final int mo23652m(int i8, int i9, int i10) {
        return AbstractC4808i5.m24644c(i8, this.f20952p, 0, i10);
    }

    /* JADX INFO: renamed from: u */
    protected int mo23558u() {
        return 0;
    }
}
