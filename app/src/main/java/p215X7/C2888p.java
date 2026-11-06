package p215X7;

import p089J7.C1332D;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: X7.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2888p extends C2883k {

    /* JADX INFO: renamed from: j */
    public static final a f11960j = new a(null);

    /* JADX INFO: renamed from: h */
    private final Class f11961h;

    /* JADX INFO: renamed from: i */
    private final Class f11962i;

    /* JADX INFO: renamed from: X7.p$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ InterfaceC2887o m13460b(a aVar, String str, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                str = "com.android.org.conscrypt";
            }
            return aVar.m13461a(str);
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC2887o m13461a(String str) {
            AbstractC6232n.m31003e(str, "packageName");
            try {
                Class<?> cls = Class.forName(str + ".OpenSSLSocketImpl");
                AbstractC6232n.m31001c(cls, "null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocket>");
                Class<?> cls2 = Class.forName(str + ".OpenSSLSocketFactoryImpl");
                AbstractC6232n.m31001c(cls2, "null cannot be cast to non-null type java.lang.Class<in javax.net.ssl.SSLSocketFactory>");
                Class<?> cls3 = Class.forName(str + ".SSLParametersImpl");
                AbstractC6232n.m31000b(cls3);
                return new C2888p(cls, cls2, cls3);
            } catch (Exception e9) {
                C2880h c2880h = C2880h.f11940a;
                String name = C1332D.class.getName();
                AbstractC6232n.m31002d(name, "getName(...)");
                c2880h.m13439a(name, 5, "unable to load android socket classes", e9);
                return null;
            }
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2888p(Class cls, Class cls2, Class cls3) {
        super(cls);
        AbstractC6232n.m31003e(cls, "sslSocketClass");
        AbstractC6232n.m31003e(cls2, "sslSocketFactoryClass");
        AbstractC6232n.m31003e(cls3, "paramClass");
        this.f11961h = cls2;
        this.f11962i = cls3;
    }
}
