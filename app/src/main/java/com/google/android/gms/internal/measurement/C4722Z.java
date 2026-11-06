package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4722Z extends AbstractC4785g0 {

    /* JADX INFO: renamed from: c */
    private final String f21277c;

    /* JADX INFO: renamed from: d */
    private final int f21278d;

    /* JADX INFO: renamed from: e */
    private final int f21279e;

    /* synthetic */ C4722Z(String str, boolean z8, int i8, InterfaceC4698W interfaceC4698W, InterfaceC4706X interfaceC4706X, int i9, byte[] bArr) {
        this.f21277c = str;
        this.f21278d = i8;
        this.f21279e = i9;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4785g0
    /* JADX INFO: renamed from: a */
    public final String mo24194a() {
        return this.f21277c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4785g0
    /* JADX INFO: renamed from: b */
    public final boolean mo24195b() {
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4785g0
    /* JADX INFO: renamed from: c */
    public final InterfaceC4698W mo24196c() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4785g0
    /* JADX INFO: renamed from: d */
    public final InterfaceC4706X mo24197d() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4785g0
    /* JADX INFO: renamed from: e */
    public final int mo24198e() {
        return this.f21278d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC4785g0) {
            AbstractC4785g0 abstractC4785g0 = (AbstractC4785g0) obj;
            if (this.f21277c.equals(abstractC4785g0.mo24194a())) {
                abstractC4785g0.mo24195b();
                int i8 = this.f21278d;
                int iMo24198e = abstractC4785g0.mo24198e();
                if (i8 == 0) {
                    throw null;
                }
                if (i8 == iMo24198e) {
                    abstractC4785g0.mo24196c();
                    abstractC4785g0.mo24197d();
                    int i9 = this.f21279e;
                    int iMo24199f = abstractC4785g0.mo24199f();
                    if (i9 == 0) {
                        throw null;
                    }
                    if (iMo24199f == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4785g0
    /* JADX INFO: renamed from: f */
    public final int mo24199f() {
        return this.f21279e;
    }

    public final int hashCode() {
        int iHashCode = this.f21277c.hashCode() ^ 1000003;
        int i8 = this.f21278d;
        if (i8 == 0) {
            throw null;
        }
        int i9 = (((iHashCode * 1000003) ^ 1237) * 1000003) ^ i8;
        if (this.f21279e != 0) {
            return (i9 * 583896283) ^ 1;
        }
        throw null;
    }

    public final String toString() {
        String str;
        int i8 = this.f21278d;
        if (i8 == 1) {
            str = "ALL_CHECKS";
        } else if (i8 == 2) {
            str = "SKIP_COMPLIANCE_CHECK";
        } else if (i8 != 3) {
            str = i8 != 4 ? "null" : "NO_CHECKS";
        } else {
            str = "SKIP_SECURITY_CHECK";
        }
        String str2 = this.f21279e == 1 ? "READ_AND_WRITE" : "null";
        String str3 = this.f21277c;
        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 73 + str.length() + 91 + str2.length() + 1);
        sb.append("FileComplianceOptions{fileOwner=");
        sb.append(str3);
        sb.append(", hasDifferentDmaOwner=false, fileChecks=");
        sb.append(str);
        sb.append(", dataForwardingNotAllowedResolver=null, multipleProductIdGroupsResolver=null, filePurpose=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }
}
