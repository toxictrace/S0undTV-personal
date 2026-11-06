package p192V2;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p126O.InterfaceC1767e;
import p156R2.InterfaceC2253f;
import p366n3.AbstractC6725k;
import p366n3.AbstractC6726l;
import p366n3.C6722h;
import p375o3.AbstractC6774a;
import p375o3.AbstractC6776c;

/* JADX INFO: renamed from: V2.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2603j {

    /* JADX INFO: renamed from: a */
    private final C6722h f11041a = new C6722h(1000);

    /* JADX INFO: renamed from: b */
    private final InterfaceC1767e f11042b = AbstractC6774a.m32461d(10, new a());

    /* JADX INFO: renamed from: V2.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements AbstractC6774a.d {
        a() {
        }

        @Override // p375o3.AbstractC6774a.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b mo11494a() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e9) {
                throw new RuntimeException(e9);
            }
        }
    }

    /* JADX INFO: renamed from: V2.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements AbstractC6774a.f {

        /* JADX INFO: renamed from: n */
        final MessageDigest f11044n;

        /* JADX INFO: renamed from: o */
        private final AbstractC6776c f11045o = AbstractC6776c.m32473a();

        b(MessageDigest messageDigest) {
            this.f11044n = messageDigest;
        }

        @Override // p375o3.AbstractC6774a.f
        /* JADX INFO: renamed from: j */
        public AbstractC6776c mo11453j() {
            return this.f11045o;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m12293a(InterfaceC2253f interfaceC2253f) {
        b bVar = (b) AbstractC6725k.m32302e((b) this.f11042b.mo8435b());
        try {
            interfaceC2253f.mo9456b(bVar.f11044n);
            return AbstractC6726l.m32329z(bVar.f11044n.digest());
        } finally {
            this.f11042b.mo8434a(bVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public String m12294b(InterfaceC2253f interfaceC2253f) {
        String strM12293a;
        synchronized (this.f11041a) {
            strM12293a = (String) this.f11041a.m32290h(interfaceC2253f);
        }
        if (strM12293a == null) {
            strM12293a = m12293a(interfaceC2253f);
        }
        synchronized (this.f11041a) {
            this.f11041a.m32292l(interfaceC2253f, strM12293a);
        }
        return strM12293a;
    }
}
