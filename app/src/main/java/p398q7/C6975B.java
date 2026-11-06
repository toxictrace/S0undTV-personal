package p398q7;

import p295f7.InterfaceC6128q;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: q7.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C6975B {

    /* JADX INFO: renamed from: a */
    public final Object f30656a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7056m f30657b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC6128q f30658c;

    /* JADX INFO: renamed from: d */
    public final Object f30659d;

    /* JADX INFO: renamed from: e */
    public final Throwable f30660e;

    public C6975B(Object obj, InterfaceC7056m interfaceC7056m, InterfaceC6128q interfaceC6128q, Object obj2, Throwable th) {
        this.f30656a = obj;
        this.f30657b = interfaceC7056m;
        this.f30658c = interfaceC6128q;
        this.f30659d = obj2;
        this.f30660e = th;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C6975B m33041b(C6975B c6975b, Object obj, InterfaceC7056m interfaceC7056m, InterfaceC6128q interfaceC6128q, Object obj2, Throwable th, int i8, Object obj3) {
        if ((i8 & 1) != 0) {
            obj = c6975b.f30656a;
        }
        if ((i8 & 2) != 0) {
            interfaceC7056m = c6975b.f30657b;
        }
        if ((i8 & 4) != 0) {
            interfaceC6128q = c6975b.f30658c;
        }
        if ((i8 & 8) != 0) {
            obj2 = c6975b.f30659d;
        }
        if ((i8 & 16) != 0) {
            th = c6975b.f30660e;
        }
        Throwable th2 = th;
        InterfaceC6128q interfaceC6128q2 = interfaceC6128q;
        return c6975b.m33042a(obj, interfaceC7056m, interfaceC6128q2, obj2, th2);
    }

    /* JADX INFO: renamed from: a */
    public final C6975B m33042a(Object obj, InterfaceC7056m interfaceC7056m, InterfaceC6128q interfaceC6128q, Object obj2, Throwable th) {
        return new C6975B(obj, interfaceC7056m, interfaceC6128q, obj2, th);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m33043c() {
        return this.f30660e != null;
    }

    /* JADX INFO: renamed from: d */
    public final void m33044d(C7062p c7062p, Throwable th) {
        InterfaceC7056m interfaceC7056m = this.f30657b;
        if (interfaceC7056m != null) {
            c7062p.m33372j(interfaceC7056m, th);
        }
        InterfaceC6128q interfaceC6128q = this.f30658c;
        if (interfaceC6128q != null) {
            c7062p.m33373m(interfaceC6128q, th, this.f30656a);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6975B)) {
            return false;
        }
        C6975B c6975b = (C6975B) obj;
        return AbstractC6232n.m30999a(this.f30656a, c6975b.f30656a) && AbstractC6232n.m30999a(this.f30657b, c6975b.f30657b) && AbstractC6232n.m30999a(this.f30658c, c6975b.f30658c) && AbstractC6232n.m30999a(this.f30659d, c6975b.f30659d) && AbstractC6232n.m30999a(this.f30660e, c6975b.f30660e);
    }

    public int hashCode() {
        Object obj = this.f30656a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        InterfaceC7056m interfaceC7056m = this.f30657b;
        int iHashCode2 = (iHashCode + (interfaceC7056m == null ? 0 : interfaceC7056m.hashCode())) * 31;
        InterfaceC6128q interfaceC6128q = this.f30658c;
        int iHashCode3 = (iHashCode2 + (interfaceC6128q == null ? 0 : interfaceC6128q.hashCode())) * 31;
        Object obj2 = this.f30659d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f30660e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.f30656a + ", cancelHandler=" + this.f30657b + ", onCancellation=" + this.f30658c + ", idempotentResume=" + this.f30659d + ", cancelCause=" + this.f30660e + ')';
    }

    public /* synthetic */ C6975B(Object obj, InterfaceC7056m interfaceC7056m, InterfaceC6128q interfaceC6128q, Object obj2, Throwable th, int i8, AbstractC6226h abstractC6226h) {
        this(obj, (i8 & 2) != 0 ? null : interfaceC7056m, (i8 & 4) != 0 ? null : interfaceC6128q, (i8 & 8) != 0 ? null : obj2, (i8 & 16) != 0 ? null : th);
    }
}
