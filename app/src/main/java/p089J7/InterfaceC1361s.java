package p089J7;

import java.io.IOException;
import java.net.InetAddress;
import java.util.List;
import okhttp3.internal.platform.AbstractC6832c;
import p098K7.AbstractC1487h;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: J7.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1361s {

    /* JADX INFO: renamed from: a */
    public static final d f5649a = d.f5651a;

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1361s f5650b = new c();

    /* JADX INFO: renamed from: J7.s$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        f mo6119a();

        /* JADX INFO: renamed from: b */
        void mo6120b(b bVar);
    }

    /* JADX INFO: renamed from: J7.s$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo6121a(a aVar, IOException iOException);

        /* JADX INFO: renamed from: b */
        void mo6122b(a aVar, boolean z8, List list);
    }

    /* JADX INFO: renamed from: J7.s$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c implements InterfaceC1361s {
        c() {
        }

        @Override // p089J7.InterfaceC1361s
        /* JADX INFO: renamed from: a */
        public List mo6117a(String str) {
            AbstractC6232n.m31003e(str, "hostname");
            return AbstractC6832c.f29722a.m32669e().m32662n().mo6117a(str);
        }

        @Override // p089J7.InterfaceC1361s
        /* JADX INFO: renamed from: b */
        public a mo6118b(f fVar) {
            AbstractC6232n.m31003e(fVar, "request");
            return AbstractC6832c.f29722a.m32669e().m32662n().mo6118b(fVar);
        }

        public String toString() {
            return "Dns.SYSTEM";
        }
    }

    /* JADX INFO: renamed from: J7.s$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ d f5651a = new d();

        private d() {
        }
    }

    /* JADX INFO: renamed from: J7.s$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class e {

        /* JADX INFO: renamed from: J7.s$e$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a extends e {

            /* JADX INFO: renamed from: a */
            private final InetAddress f5652a;

            /* JADX INFO: renamed from: b */
            private final String f5653b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, InetAddress inetAddress) {
                super(null);
                AbstractC6232n.m31003e(str, "hostname");
                AbstractC6232n.m31003e(inetAddress, "address");
                this.f5652a = inetAddress;
                String strM6910k = AbstractC1487h.m6910k(str);
                if (strM6910k != null) {
                    this.f5653b = strM6910k;
                    return;
                }
                throw new IllegalArgumentException("unexpected hostname: " + str);
            }

            /* JADX INFO: renamed from: a */
            public final InetAddress m6123a() {
                return this.f5652a;
            }

            /* JADX INFO: renamed from: b */
            public String m6124b() {
                return this.f5653b;
            }

            public boolean equals(Object obj) {
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return AbstractC6232n.m30999a(aVar.m6124b(), m6124b()) && AbstractC6232n.m30999a(aVar.f5652a, this.f5652a);
            }

            public int hashCode() {
                return (m6124b().hashCode() * 31) + this.f5652a.hashCode();
            }

            public String toString() {
                return m6124b() + '/' + this.f5652a.getHostAddress();
            }
        }

        public /* synthetic */ e(AbstractC6226h abstractC6226h) {
            this();
        }

        private e() {
        }
    }

    /* JADX INFO: renamed from: J7.s$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class f {

        /* JADX INFO: renamed from: a */
        private final String f5654a;

        /* JADX INFO: renamed from: b */
        private final int f5655b;

        public f(String str, int i8) {
            AbstractC6232n.m31003e(str, "hostname");
            String strM6910k = AbstractC1487h.m6910k(str);
            if (strM6910k == null) {
                throw new IllegalArgumentException("unexpected hostname: " + str);
            }
            this.f5654a = strM6910k;
            if (i8 == -1) {
                i8 = 443;
            } else if (1 > i8 || i8 >= 65536) {
                throw new IllegalArgumentException("unexpected port: " + i8);
            }
            this.f5655b = i8;
        }

        /* JADX INFO: renamed from: a */
        public final String m6125a() {
            return this.f5654a;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return AbstractC6232n.m30999a(fVar.f5654a, this.f5654a) && fVar.f5655b == this.f5655b;
        }

        public int hashCode() {
            return (this.f5654a.hashCode() * 31) + this.f5655b;
        }

        public String toString() {
            if (this.f5655b == 443) {
                return this.f5654a;
            }
            return this.f5654a + ':' + this.f5655b;
        }
    }

    /* JADX INFO: renamed from: a */
    List mo6117a(String str);

    /* JADX INFO: renamed from: b */
    a mo6118b(f fVar);
}
