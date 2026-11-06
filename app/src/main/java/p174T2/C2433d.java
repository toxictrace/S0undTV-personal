package p174T2;

import java.security.MessageDigest;
import p156R2.InterfaceC2253f;

/* JADX INFO: renamed from: T2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2433d implements InterfaceC2253f {

    /* JADX INFO: renamed from: b */
    private final InterfaceC2253f f10180b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC2253f f10181c;

    C2433d(InterfaceC2253f interfaceC2253f, InterfaceC2253f interfaceC2253f2) {
        this.f10180b = interfaceC2253f;
        this.f10181c = interfaceC2253f2;
    }

    @Override // p156R2.InterfaceC2253f
    /* JADX INFO: renamed from: b */
    public void mo9456b(MessageDigest messageDigest) {
        this.f10180b.mo9456b(messageDigest);
        this.f10181c.mo9456b(messageDigest);
    }

    @Override // p156R2.InterfaceC2253f
    public boolean equals(Object obj) {
        if (obj instanceof C2433d) {
            C2433d c2433d = (C2433d) obj;
            if (this.f10180b.equals(c2433d.f10180b) && this.f10181c.equals(c2433d.f10181c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p156R2.InterfaceC2253f
    public int hashCode() {
        return (this.f10180b.hashCode() * 31) + this.f10181c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f10180b + ", signature=" + this.f10181c + '}';
    }
}
