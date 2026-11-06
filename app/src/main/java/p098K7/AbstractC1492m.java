package p098K7;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p089J7.AbstractC1362t;
import p089J7.C1329A;
import p089J7.C1332D;
import p089J7.C1336H;
import p089J7.C1359q;
import p089J7.C1368z;
import p089J7.InterfaceC1347e;
import p118N0.AbstractC1725j;
import p169S6.AbstractC2344F;
import p169S6.AbstractC2364j;
import p169S6.AbstractC2370p;
import p179T7.C2480d;
import p276d8.C5920e;
import p276d8.InterfaceC5921e0;
import p276d8.InterfaceC5924g;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;
import p305g7.C6217E;
import p352l7.AbstractC6584d;
import p352l7.C6583c;
import p379o7.AbstractC6817n;
import p379o7.C6807d;

/* JADX INFO: renamed from: K7.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1492m {

    /* JADX INFO: renamed from: a */
    public static final TimeZone f6148a;

    /* JADX INFO: renamed from: b */
    public static final boolean f6149b;

    /* JADX INFO: renamed from: c */
    public static final String f6150c;

    static {
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        AbstractC6232n.m31000b(timeZone);
        f6148a = timeZone;
        f6149b = false;
        String name = C1332D.class.getName();
        AbstractC6232n.m31002d(name, "getName(...)");
        f6150c = AbstractC6817n.m32560z0(AbstractC6817n.m32559y0(name, "okhttp3."), "Client");
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC1362t.c m6948c(final AbstractC1362t abstractC1362t) {
        AbstractC6232n.m31003e(abstractC1362t, "<this>");
        return new AbstractC1362t.c() { // from class: K7.k
            @Override // p089J7.AbstractC1362t.c
            /* JADX INFO: renamed from: a */
            public final AbstractC1362t mo6159a(InterfaceC1347e interfaceC1347e) {
                return AbstractC1492m.m6949d(abstractC1362t, interfaceC1347e);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final AbstractC1362t m6949d(AbstractC1362t abstractC1362t, InterfaceC1347e interfaceC1347e) {
        AbstractC6232n.m31003e(interfaceC1347e, "it");
        return abstractC1362t;
    }

    /* JADX INFO: renamed from: e */
    public static final void m6950e(C1359q c1359q) {
        AbstractC6232n.m31003e(c1359q, "<this>");
        if (f6149b && Thread.holdsLock(c1359q)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + c1359q);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m6951f(C1329A c1329a, C1329A c1329a2) {
        AbstractC6232n.m31003e(c1329a, "<this>");
        AbstractC6232n.m31003e(c1329a2, "other");
        return AbstractC6232n.m30999a(c1329a.m5715g(), c1329a2.m5715g()) && c1329a.m5719l() == c1329a2.m5719l() && AbstractC6232n.m30999a(c1329a.m5723p(), c1329a2.m5723p());
    }

    /* JADX INFO: renamed from: g */
    public static final int m6952g(String str, long j8, TimeUnit timeUnit) {
        AbstractC6232n.m31003e(str, "name");
        AbstractC6232n.m31003e(timeUnit, "unit");
        if (j8 < 0) {
            throw new IllegalStateException((str + " < 0").toString());
        }
        long millis = timeUnit.toMillis(j8);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException((str + " too large").toString());
        }
        if (millis != 0 || j8 <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException((str + " too small").toString());
    }

    /* JADX INFO: renamed from: h */
    public static final void m6953h(Socket socket) {
        AbstractC6232n.m31003e(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e9) {
            throw e9;
        } catch (RuntimeException e10) {
            if (!AbstractC6232n.m30999a(e10.getMessage(), "bio == null")) {
                throw e10;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m6954i(InterfaceC5921e0 interfaceC5921e0, int i8, TimeUnit timeUnit) {
        AbstractC6232n.m31003e(interfaceC5921e0, "<this>");
        AbstractC6232n.m31003e(timeUnit, "timeUnit");
        try {
            return m6960o(interfaceC5921e0, i8, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: j */
    public static final String m6955j(String str, Object... objArr) {
        AbstractC6232n.m31003e(str, "format");
        AbstractC6232n.m31003e(objArr, "args");
        C6217E c6217e = C6217E.f27852a;
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str2 = String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        AbstractC6232n.m31002d(str2, "format(...)");
        return str2;
    }

    /* JADX INFO: renamed from: k */
    public static final long m6956k(C1336H c1336h) {
        AbstractC6232n.m31003e(c1336h, "<this>");
        String strM6176b = c1336h.m5915X().m6176b("Content-Length");
        if (strM6176b != null) {
            return AbstractC1489j.m6914C(strM6176b, -1L);
        }
        return -1L;
    }

    /* JADX INFO: renamed from: l */
    public static final List m6957l(Object... objArr) {
        AbstractC6232n.m31003e(objArr, "elements");
        return m6971z(objArr);
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m6958m(Socket socket, InterfaceC5924g interfaceC5924g) {
        AbstractC6232n.m31003e(socket, "<this>");
        AbstractC6232n.m31003e(interfaceC5924g, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !interfaceC5924g.mo29638M();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    /* JADX INFO: renamed from: n */
    public static final Charset m6959n(InterfaceC5924g interfaceC5924g, Charset charset) {
        AbstractC6232n.m31003e(interfaceC5924g, "<this>");
        AbstractC6232n.m31003e(charset, "default");
        int iMo29637I0 = interfaceC5924g.mo29637I0(AbstractC1489j.m6932m());
        if (iMo29637I0 == -1) {
            return charset;
        }
        if (iMo29637I0 == 0) {
            return C6807d.f29674b;
        }
        if (iMo29637I0 == 1) {
            return C6807d.f29676d;
        }
        if (iMo29637I0 == 2) {
            return C6807d.f29673a.m32570b();
        }
        if (iMo29637I0 == 3) {
            return C6807d.f29677e;
        }
        if (iMo29637I0 == 4) {
            return C6807d.f29673a.m32569a();
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: o */
    public static final boolean m6960o(InterfaceC5921e0 interfaceC5921e0, int i8, TimeUnit timeUnit) {
        AbstractC6232n.m31003e(interfaceC5921e0, "<this>");
        AbstractC6232n.m31003e(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jMo29766c = interfaceC5921e0.mo6869e().mo29768e() ? interfaceC5921e0.mo6869e().mo29766c() - jNanoTime : Long.MAX_VALUE;
        interfaceC5921e0.mo6869e().mo29767d(Math.min(jMo29766c, timeUnit.toNanos(i8)) + jNanoTime);
        try {
            C5920e c5920e = new C5920e();
            while (interfaceC5921e0.mo6870p(c5920e, 8192L) != -1) {
                c5920e.m29735a();
            }
            if (jMo29766c == Long.MAX_VALUE) {
                interfaceC5921e0.mo6869e().mo29764a();
                return true;
            }
            interfaceC5921e0.mo6869e().mo29767d(jNanoTime + jMo29766c);
            return true;
        } catch (InterruptedIOException unused) {
            if (jMo29766c == Long.MAX_VALUE) {
                interfaceC5921e0.mo6869e().mo29764a();
                return false;
            }
            interfaceC5921e0.mo6869e().mo29767d(jNanoTime + jMo29766c);
            return false;
        } catch (Throwable th) {
            if (jMo29766c == Long.MAX_VALUE) {
                interfaceC5921e0.mo6869e().mo29764a();
            } else {
                interfaceC5921e0.mo6869e().mo29767d(jNanoTime + jMo29766c);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: p */
    public static final Object m6961p(AtomicReference atomicReference, Object obj, InterfaceC6123l interfaceC6123l) {
        Object obj2;
        AbstractC6232n.m31003e(atomicReference, "<this>");
        AbstractC6232n.m31003e(interfaceC6123l, "condition");
        do {
            obj2 = atomicReference.get();
            if (!((Boolean) interfaceC6123l.mo103a(obj2)).booleanValue()) {
                break;
            }
        } while (!AbstractC1725j.m8233a(atomicReference, obj2, obj));
        return obj2;
    }

    /* JADX INFO: renamed from: q */
    public static final ThreadFactory m6962q(final String str, final boolean z8) {
        AbstractC6232n.m31003e(str, "name");
        return new ThreadFactory() { // from class: K7.l
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return AbstractC1492m.m6963r(str, z8, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final Thread m6963r(String str, boolean z8, Runnable runnable) {
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(z8);
        return thread;
    }

    /* JADX INFO: renamed from: s */
    public static final List m6964s(C1368z c1368z) {
        AbstractC6232n.m31003e(c1368z, "<this>");
        C6583c c6583cK = AbstractC6584d.m32097k(0, c1368z.size());
        ArrayList arrayList = new ArrayList(AbstractC2370p.m11047u(c6583cK, 10));
        Iterator it = c6583cK.iterator();
        while (it.hasNext()) {
            int iNextInt = ((AbstractC2344F) it).nextInt();
            arrayList.add(new C2480d(c1368z.m6178e(iNextInt), c1368z.m6181m(iNextInt)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: t */
    public static final C1368z m6965t(List list) {
        AbstractC6232n.m31003e(list, "<this>");
        C1368z.a aVar = new C1368z.a();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2480d c2480d = (C2480d) it.next();
            aVar.m6185c(c2480d.m11716a().m29785O(), c2480d.m11717b().m29785O());
        }
        return aVar.m6186d();
    }

    /* JADX INFO: renamed from: u */
    public static final String m6966u(int i8) {
        String hexString = Integer.toHexString(i8);
        AbstractC6232n.m31002d(hexString, "toHexString(...)");
        return hexString;
    }

    /* JADX INFO: renamed from: v */
    public static final String m6967v(long j8) {
        String hexString = Long.toHexString(j8);
        AbstractC6232n.m31002d(hexString, "toHexString(...)");
        return hexString;
    }

    /* JADX INFO: renamed from: w */
    public static final String m6968w(C1329A c1329a, boolean z8) {
        String strM5715g;
        AbstractC6232n.m31003e(c1329a, "<this>");
        if (AbstractC6817n.m32523T(c1329a.m5715g(), ":", false, 2, null)) {
            strM5715g = '[' + c1329a.m5715g() + ']';
        } else {
            strM5715g = c1329a.m5715g();
        }
        if (!z8 && c1329a.m5719l() == C1329A.f5221j.m5756b(c1329a.m5723p())) {
            return strM5715g;
        }
        return strM5715g + ':' + c1329a.m5719l();
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ String m6969x(C1329A c1329a, boolean z8, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            z8 = false;
        }
        return m6968w(c1329a, z8);
    }

    /* JADX INFO: renamed from: y */
    public static final List m6970y(List list) {
        AbstractC6232n.m31003e(list, "<this>");
        if (list.isEmpty()) {
            return AbstractC2370p.m11036j();
        }
        if (list.size() == 1) {
            List listSingletonList = Collections.singletonList(list.get(0));
            AbstractC6232n.m31002d(listSingletonList, "singletonList(...)");
            return listSingletonList;
        }
        Object[] array = list.toArray();
        AbstractC6232n.m31002d(array, "toArray(...)");
        List listUnmodifiableList = Collections.unmodifiableList(AbstractC2364j.m10982e(array));
        AbstractC6232n.m31002d(listUnmodifiableList, "unmodifiableList(...)");
        AbstractC6232n.m31001c(listUnmodifiableList, "null cannot be cast to non-null type kotlin.collections.List<T of okhttp3.internal._UtilJvmKt.toImmutableList>");
        return listUnmodifiableList;
    }

    /* JADX INFO: renamed from: z */
    public static final List m6971z(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return AbstractC2370p.m11036j();
        }
        if (objArr.length == 1) {
            List listSingletonList = Collections.singletonList(objArr[0]);
            AbstractC6232n.m31002d(listSingletonList, "singletonList(...)");
            return listSingletonList;
        }
        List listUnmodifiableList = Collections.unmodifiableList(AbstractC2364j.m10982e((Object[]) objArr.clone()));
        AbstractC6232n.m31002d(listUnmodifiableList, "unmodifiableList(...)");
        return listUnmodifiableList;
    }
}
