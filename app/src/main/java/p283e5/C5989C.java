package p283e5;

import p221Y4.C2968f;

/* JADX INFO: renamed from: e5.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5989C extends AbstractC5993G.a {

    /* JADX INFO: renamed from: a */
    private final String f26667a;

    /* JADX INFO: renamed from: b */
    private final String f26668b;

    /* JADX INFO: renamed from: c */
    private final String f26669c;

    /* JADX INFO: renamed from: d */
    private final String f26670d;

    /* JADX INFO: renamed from: e */
    private final int f26671e;

    /* JADX INFO: renamed from: f */
    private final C2968f f26672f;

    C5989C(String str, String str2, String str3, String str4, int i8, C2968f c2968f) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.f26667a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.f26668b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.f26669c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.f26670d = str4;
        this.f26671e = i8;
        if (c2968f == null) {
            throw new NullPointerException("Null developmentPlatformProvider");
        }
        this.f26672f = c2968f;
    }

    @Override // p283e5.AbstractC5993G.a
    /* JADX INFO: renamed from: a */
    public String mo30046a() {
        return this.f26667a;
    }

    @Override // p283e5.AbstractC5993G.a
    /* JADX INFO: renamed from: c */
    public int mo30047c() {
        return this.f26671e;
    }

    @Override // p283e5.AbstractC5993G.a
    /* JADX INFO: renamed from: d */
    public C2968f mo30048d() {
        return this.f26672f;
    }

    @Override // p283e5.AbstractC5993G.a
    /* JADX INFO: renamed from: e */
    public String mo30049e() {
        return this.f26670d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5993G.a) {
            AbstractC5993G.a aVar = (AbstractC5993G.a) obj;
            if (this.f26667a.equals(aVar.mo30046a()) && this.f26668b.equals(aVar.mo30050f()) && this.f26669c.equals(aVar.mo30051g()) && this.f26670d.equals(aVar.mo30049e()) && this.f26671e == aVar.mo30047c() && this.f26672f.equals(aVar.mo30048d())) {
                return true;
            }
        }
        return false;
    }

    @Override // p283e5.AbstractC5993G.a
    /* JADX INFO: renamed from: f */
    public String mo30050f() {
        return this.f26668b;
    }

    @Override // p283e5.AbstractC5993G.a
    /* JADX INFO: renamed from: g */
    public String mo30051g() {
        return this.f26669c;
    }

    public int hashCode() {
        return ((((((((((this.f26667a.hashCode() ^ 1000003) * 1000003) ^ this.f26668b.hashCode()) * 1000003) ^ this.f26669c.hashCode()) * 1000003) ^ this.f26670d.hashCode()) * 1000003) ^ this.f26671e) * 1000003) ^ this.f26672f.hashCode();
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.f26667a + ", versionCode=" + this.f26668b + ", versionName=" + this.f26669c + ", installUuid=" + this.f26670d + ", deliveryMechanism=" + this.f26671e + ", developmentPlatformProvider=" + this.f26672f + "}";
    }
}
