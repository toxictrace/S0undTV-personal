package p156R2;

import java.security.MessageDigest;
import p366n3.C6716b;
import p408s.C7161a;

/* JADX INFO: renamed from: R2.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2256i implements InterfaceC2253f {

    /* JADX INFO: renamed from: b */
    private final C7161a f9572b = new C6716b();

    /* JADX INFO: renamed from: f */
    private static void m10639f(C2255h c2255h, Object obj, MessageDigest messageDigest) {
        c2255h.m10637g(obj, messageDigest);
    }

    @Override // p156R2.InterfaceC2253f
    /* JADX INFO: renamed from: b */
    public void mo9456b(MessageDigest messageDigest) {
        for (int i8 = 0; i8 < this.f9572b.size(); i8++) {
            m10639f((C2255h) this.f9572b.m33877f(i8), this.f9572b.m33878j(i8), messageDigest);
        }
    }

    /* JADX INFO: renamed from: c */
    public Object m10640c(C2255h c2255h) {
        return this.f9572b.containsKey(c2255h) ? this.f9572b.get(c2255h) : c2255h.m10636c();
    }

    /* JADX INFO: renamed from: d */
    public void m10641d(C2256i c2256i) {
        this.f9572b.mo32273g(c2256i.f9572b);
    }

    /* JADX INFO: renamed from: e */
    public C2256i m10642e(C2255h c2255h, Object obj) {
        this.f9572b.put(c2255h, obj);
        return this;
    }

    @Override // p156R2.InterfaceC2253f
    public boolean equals(Object obj) {
        if (obj instanceof C2256i) {
            return this.f9572b.equals(((C2256i) obj).f9572b);
        }
        return false;
    }

    @Override // p156R2.InterfaceC2253f
    public int hashCode() {
        return this.f9572b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f9572b + '}';
    }
}
