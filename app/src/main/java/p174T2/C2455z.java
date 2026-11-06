package p174T2;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p156R2.C2256i;
import p156R2.InterfaceC2253f;
import p156R2.InterfaceC2260m;
import p183U2.InterfaceC2529b;
import p366n3.AbstractC6726l;
import p366n3.C6722h;

/* JADX INFO: renamed from: T2.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2455z implements InterfaceC2253f {

    /* JADX INFO: renamed from: j */
    private static final C6722h f10375j = new C6722h(50);

    /* JADX INFO: renamed from: b */
    private final InterfaceC2529b f10376b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC2253f f10377c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC2253f f10378d;

    /* JADX INFO: renamed from: e */
    private final int f10379e;

    /* JADX INFO: renamed from: f */
    private final int f10380f;

    /* JADX INFO: renamed from: g */
    private final Class f10381g;

    /* JADX INFO: renamed from: h */
    private final C2256i f10382h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC2260m f10383i;

    C2455z(InterfaceC2529b interfaceC2529b, InterfaceC2253f interfaceC2253f, InterfaceC2253f interfaceC2253f2, int i8, int i9, InterfaceC2260m interfaceC2260m, Class cls, C2256i c2256i) {
        this.f10376b = interfaceC2529b;
        this.f10377c = interfaceC2253f;
        this.f10378d = interfaceC2253f2;
        this.f10379e = i8;
        this.f10380f = i9;
        this.f10383i = interfaceC2260m;
        this.f10381g = cls;
        this.f10382h = c2256i;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: c */
    private byte[] m11549c() {
        C6722h c6722h = f10375j;
        byte[] bArr = (byte[]) c6722h.m32290h(this.f10381g);
        if (bArr != null) {
            return bArr;
        }
        byte[] bytes = this.f10381g.getName().getBytes(InterfaceC2253f.f9565a);
        c6722h.m32292l(this.f10381g, bytes);
        return bytes;
    }

    @Override // p156R2.InterfaceC2253f
    /* JADX INFO: renamed from: b */
    public void mo9456b(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f10376b.mo12053c(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f10379e).putInt(this.f10380f).array();
        this.f10378d.mo9456b(messageDigest);
        this.f10377c.mo9456b(messageDigest);
        messageDigest.update(bArr);
        InterfaceC2260m interfaceC2260m = this.f10383i;
        if (interfaceC2260m != null) {
            interfaceC2260m.mo9456b(messageDigest);
        }
        this.f10382h.mo9456b(messageDigest);
        messageDigest.update(m11549c());
        this.f10376b.put(bArr);
    }

    @Override // p156R2.InterfaceC2253f
    public boolean equals(Object obj) {
        if (obj instanceof C2455z) {
            C2455z c2455z = (C2455z) obj;
            if (this.f10380f == c2455z.f10380f && this.f10379e == c2455z.f10379e && AbstractC6726l.m32308e(this.f10383i, c2455z.f10383i) && this.f10381g.equals(c2455z.f10381g) && this.f10377c.equals(c2455z.f10377c) && this.f10378d.equals(c2455z.f10378d) && this.f10382h.equals(c2455z.f10382h)) {
                return true;
            }
        }
        return false;
    }

    @Override // p156R2.InterfaceC2253f
    public int hashCode() {
        int iHashCode = (((((this.f10377c.hashCode() * 31) + this.f10378d.hashCode()) * 31) + this.f10379e) * 31) + this.f10380f;
        InterfaceC2260m interfaceC2260m = this.f10383i;
        if (interfaceC2260m != null) {
            iHashCode = (iHashCode * 31) + interfaceC2260m.hashCode();
        }
        return (((iHashCode * 31) + this.f10381g.hashCode()) * 31) + this.f10382h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f10377c + ", signature=" + this.f10378d + ", width=" + this.f10379e + ", height=" + this.f10380f + ", decodedResourceClass=" + this.f10381g + ", transformation='" + this.f10383i + "', options=" + this.f10382h + '}';
    }
}
