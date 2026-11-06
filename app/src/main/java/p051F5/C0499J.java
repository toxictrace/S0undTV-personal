package p051F5;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F5.J */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0499J {

    /* JADX INFO: renamed from: a */
    private final EnumC0527k f2160a;

    /* JADX INFO: renamed from: b */
    private final C0506Q f2161b;

    /* JADX INFO: renamed from: c */
    private final C0517b f2162c;

    public C0499J(EnumC0527k enumC0527k, C0506Q c0506q, C0517b c0517b) {
        AbstractC6232n.m31003e(enumC0527k, "eventType");
        AbstractC6232n.m31003e(c0506q, "sessionData");
        AbstractC6232n.m31003e(c0517b, "applicationInfo");
        this.f2160a = enumC0527k;
        this.f2161b = c0506q;
        this.f2162c = c0517b;
    }

    /* JADX INFO: renamed from: a */
    public final C0517b m2500a() {
        return this.f2162c;
    }

    /* JADX INFO: renamed from: b */
    public final EnumC0527k m2501b() {
        return this.f2160a;
    }

    /* JADX INFO: renamed from: c */
    public final C0506Q m2502c() {
        return this.f2161b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0499J)) {
            return false;
        }
        C0499J c0499j = (C0499J) obj;
        return this.f2160a == c0499j.f2160a && AbstractC6232n.m30999a(this.f2161b, c0499j.f2161b) && AbstractC6232n.m30999a(this.f2162c, c0499j.f2162c);
    }

    public int hashCode() {
        return (((this.f2160a.hashCode() * 31) + this.f2161b.hashCode()) * 31) + this.f2162c.hashCode();
    }

    public String toString() {
        return "SessionEvent(eventType=" + this.f2160a + ", sessionData=" + this.f2161b + ", applicationInfo=" + this.f2162c + ')';
    }
}
