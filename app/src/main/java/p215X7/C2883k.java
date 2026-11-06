package p215X7;

import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import okhttp3.internal.platform.AbstractC6832c;
import okhttp3.internal.platform.C6831b;
import p276d8.C5926h;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;
import p379o7.C6807d;

/* JADX INFO: renamed from: X7.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C2883k implements InterfaceC2887o {

    /* JADX INFO: renamed from: f */
    public static final a f11944f;

    /* JADX INFO: renamed from: g */
    private static final C2886n.a f11945g;

    /* JADX INFO: renamed from: a */
    private final Class f11946a;

    /* JADX INFO: renamed from: b */
    private final Method f11947b;

    /* JADX INFO: renamed from: c */
    private final Method f11948c;

    /* JADX INFO: renamed from: d */
    private final Method f11949d;

    /* JADX INFO: renamed from: e */
    private final Method f11950e;

    /* JADX INFO: renamed from: X7.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: X7.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8070a implements C2886n.a {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f11951a;

            C8070a(String str) {
                this.f11951a = str;
            }

            @Override // p215X7.C2886n.a
            /* JADX INFO: renamed from: a */
            public boolean mo13448a(SSLSocket sSLSocket) {
                AbstractC6232n.m31003e(sSLSocket, "sslSocket");
                String name = sSLSocket.getClass().getName();
                AbstractC6232n.m31002d(name, "getName(...)");
                return AbstractC6817n.m32633N(name, this.f11951a + '.', false, 2, null);
            }

            @Override // p215X7.C2886n.a
            /* JADX INFO: renamed from: b */
            public InterfaceC2887o mo13449b(SSLSocket sSLSocket) {
                AbstractC6232n.m31003e(sSLSocket, "sslSocket");
                return C2883k.f11944f.m13445b(sSLSocket.getClass());
            }
        }

        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final C2883k m13445b(Class cls) {
            Class superclass = cls;
            while (superclass != null && !AbstractC6232n.m30999a(superclass.getSimpleName(), "OpenSSLSocketImpl")) {
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
                }
            }
            AbstractC6232n.m31000b(superclass);
            return new C2883k(superclass);
        }

        /* JADX INFO: renamed from: c */
        public final C2886n.a m13446c(String str) {
            AbstractC6232n.m31003e(str, "packageName");
            return new C8070a(str);
        }

        /* JADX INFO: renamed from: d */
        public final C2886n.a m13447d() {
            return C2883k.f11945g;
        }

        private a() {
        }
    }

    static {
        a aVar = new a(null);
        f11944f = aVar;
        f11945g = aVar.m13446c("com.google.android.gms.org.conscrypt");
    }

    public C2883k(Class cls) throws NoSuchMethodException {
        AbstractC6232n.m31003e(cls, "sslSocketClass");
        this.f11946a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        AbstractC6232n.m31002d(declaredMethod, "getDeclaredMethod(...)");
        this.f11947b = declaredMethod;
        this.f11948c = cls.getMethod("setHostname", String.class);
        this.f11949d = cls.getMethod("getAlpnSelectedProtocol", null);
        this.f11950e = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: a */
    public boolean mo13427a(SSLSocket sSLSocket) {
        AbstractC6232n.m31003e(sSLSocket, "sslSocket");
        return this.f11946a.isInstance(sSLSocket);
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: b */
    public boolean mo13428b() {
        return C6831b.f29715f.m32657c();
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: c */
    public String mo13429c(SSLSocket sSLSocket) {
        AbstractC6232n.m31003e(sSLSocket, "sslSocket");
        if (!mo13427a(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f11949d.invoke(sSLSocket, null);
            if (bArr != null) {
                return new String(bArr, C6807d.f29674b);
            }
            return null;
        } catch (IllegalAccessException e9) {
            throw new AssertionError(e9);
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if ((cause instanceof NullPointerException) && AbstractC6232n.m30999a(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            throw new AssertionError(e10);
        }
    }

    @Override // p215X7.InterfaceC2887o
    /* JADX INFO: renamed from: d */
    public void mo13430d(SSLSocket sSLSocket, String str, List list, C5926h c5926h) {
        AbstractC6232n.m31003e(sSLSocket, "sslSocket");
        AbstractC6232n.m31003e(list, "protocols");
        if (mo13427a(sSLSocket)) {
            try {
                this.f11947b.invoke(sSLSocket, Boolean.TRUE);
                if (str != null && Build.VERSION.SDK_INT <= 23) {
                    this.f11948c.invoke(sSLSocket, str);
                }
                this.f11950e.invoke(sSLSocket, AbstractC6832c.f29722a.m32668c(list));
            } catch (IllegalAccessException e9) {
                throw new AssertionError(e9);
            } catch (InvocationTargetException e10) {
                throw new AssertionError(e10);
            }
        }
    }
}
