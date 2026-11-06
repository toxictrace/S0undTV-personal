package p156R2;

import java.security.MessageDigest;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: R2.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2255h {

    /* JADX INFO: renamed from: e */
    private static final b f9567e = new a();

    /* JADX INFO: renamed from: a */
    private final Object f9568a;

    /* JADX INFO: renamed from: b */
    private final b f9569b;

    /* JADX INFO: renamed from: c */
    private final String f9570c;

    /* JADX INFO: renamed from: d */
    private volatile byte[] f9571d;

    /* JADX INFO: renamed from: R2.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo10638a(byte[] bArr, Object obj, MessageDigest messageDigest);
    }

    private C2255h(String str, Object obj, b bVar) {
        this.f9570c = AbstractC6725k.m32300c(str);
        this.f9568a = obj;
        this.f9569b = (b) AbstractC6725k.m32302e(bVar);
    }

    /* JADX INFO: renamed from: a */
    public static C2255h m10631a(String str, Object obj, b bVar) {
        return new C2255h(str, obj, bVar);
    }

    /* JADX INFO: renamed from: b */
    private static b m10632b() {
        return f9567e;
    }

    /* JADX INFO: renamed from: d */
    private byte[] m10633d() {
        if (this.f9571d == null) {
            this.f9571d = this.f9570c.getBytes(InterfaceC2253f.f9565a);
        }
        return this.f9571d;
    }

    /* JADX INFO: renamed from: e */
    public static C2255h m10634e(String str) {
        return new C2255h(str, null, m10632b());
    }

    /* JADX INFO: renamed from: f */
    public static C2255h m10635f(String str, Object obj) {
        return new C2255h(str, obj, m10632b());
    }

    /* JADX INFO: renamed from: c */
    public Object m10636c() {
        return this.f9568a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C2255h) {
            return this.f9570c.equals(((C2255h) obj).f9570c);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public void m10637g(Object obj, MessageDigest messageDigest) {
        this.f9569b.mo10638a(m10633d(), obj, messageDigest);
    }

    public int hashCode() {
        return this.f9570c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f9570c + "'}";
    }

    /* JADX INFO: renamed from: R2.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements b {
        a() {
        }

        @Override // p156R2.C2255h.b
        /* JADX INFO: renamed from: a */
        public void mo10638a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }
}
