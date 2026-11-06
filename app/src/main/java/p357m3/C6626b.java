package p357m3;

import java.security.MessageDigest;
import p156R2.InterfaceC2253f;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: m3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6626b implements InterfaceC2253f {

    /* JADX INFO: renamed from: b */
    private final Object f29308b;

    public C6626b(Object obj) {
        this.f29308b = AbstractC6725k.m32302e(obj);
    }

    @Override // p156R2.InterfaceC2253f
    /* JADX INFO: renamed from: b */
    public void mo9456b(MessageDigest messageDigest) {
        messageDigest.update(this.f29308b.toString().getBytes(InterfaceC2253f.f9565a));
    }

    @Override // p156R2.InterfaceC2253f
    public boolean equals(Object obj) {
        if (obj instanceof C6626b) {
            return this.f29308b.equals(((C6626b) obj).f29308b);
        }
        return false;
    }

    @Override // p156R2.InterfaceC2253f
    public int hashCode() {
        return this.f29308b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f29308b + '}';
    }
}
