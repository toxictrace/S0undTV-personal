package p365n2;

import p320i2.AbstractC6323e;

/* JADX INFO: renamed from: n2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6708e {

    /* JADX INFO: renamed from: a */
    private final boolean f29451a;

    /* JADX INFO: renamed from: b */
    private final boolean f29452b;

    /* JADX INFO: renamed from: c */
    private final boolean f29453c;

    /* JADX INFO: renamed from: d */
    private final boolean f29454d;

    public C6708e(boolean z8, boolean z9, boolean z10, boolean z11) {
        this.f29451a = z8;
        this.f29452b = z9;
        this.f29453c = z10;
        this.f29454d = z11;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m32242a() {
        return this.f29451a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m32243b() {
        return this.f29453c;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m32244c() {
        return this.f29454d;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m32245d() {
        return this.f29452b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6708e)) {
            return false;
        }
        C6708e c6708e = (C6708e) obj;
        return this.f29451a == c6708e.f29451a && this.f29452b == c6708e.f29452b && this.f29453c == c6708e.f29453c && this.f29454d == c6708e.f29454d;
    }

    public int hashCode() {
        return (((((AbstractC6323e.m31291a(this.f29451a) * 31) + AbstractC6323e.m31291a(this.f29452b)) * 31) + AbstractC6323e.m31291a(this.f29453c)) * 31) + AbstractC6323e.m31291a(this.f29454d);
    }

    public String toString() {
        return "NetworkState(isConnected=" + this.f29451a + ", isValidated=" + this.f29452b + ", isMetered=" + this.f29453c + ", isNotRoaming=" + this.f29454d + ')';
    }
}
