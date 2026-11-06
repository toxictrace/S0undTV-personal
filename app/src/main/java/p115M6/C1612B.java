package p115M6;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.gson.AbstractC5655g;
import com.google.gson.C5653e;
import com.google.gson.C5654f;
import com.google.gson.C5675j;
import com.google.gson.C5676k;
import com.google.gson.C5677l;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import p089J7.AbstractC1335G;
import p089J7.C1331C;
import p089J7.C1332D;
import p089J7.C1334F;
import p089J7.C1336H;
import p089J7.C1345c;
import p089J7.C1346d;
import p089J7.InterfaceC1347e;
import p089J7.InterfaceC1348f;
import p160R6.AbstractC2276h;
import p160R6.InterfaceC2275g;
import p264c7.AbstractC4373c;
import p264c7.AbstractC4378h;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: M6.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1612B {

    /* JADX INFO: renamed from: d */
    private static volatile File f6951d;

    /* JADX INFO: renamed from: a */
    public static final C1612B f6948a = new C1612B();

    /* JADX INFO: renamed from: b */
    private static final C5653e f6949b = new C5653e();

    /* JADX INFO: renamed from: c */
    private static final Handler f6950c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e */
    private static final InterfaceC2275g f6952e = AbstractC2276h.m10687b(new InterfaceC6112a() { // from class: M6.r
        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: c */
        public final Object mo1354c() {
            return C1612B.m7558f();
        }
    });

    /* JADX INFO: renamed from: M6.B$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final String f6953a;

        /* JADX INFO: renamed from: b */
        private final String f6954b;

        /* JADX INFO: renamed from: c */
        private final WeakReference f6955c;

        /* JADX INFO: renamed from: d */
        private final LinkedHashMap f6956d;

        /* JADX INFO: renamed from: e */
        private int f6957e;

        /* JADX INFO: renamed from: f */
        private AbstractC1335G f6958f;

        /* JADX INFO: renamed from: g */
        private boolean f6959g;

        /* JADX INFO: renamed from: M6.B$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8043a implements InterfaceC1348f {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ InterfaceC1613C f6961b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ InterfaceC6123l f6962c;

            C8043a(InterfaceC1613C interfaceC1613C, InterfaceC6123l interfaceC6123l) {
                this.f6961b = interfaceC1613C;
                this.f6962c = interfaceC6123l;
            }

            @Override // p089J7.InterfaceC1348f
            /* JADX INFO: renamed from: a */
            public void mo1646a(InterfaceC1347e interfaceC1347e, C1336H c1336h) {
                AbstractC6232n.m31003e(interfaceC1347e, "call");
                AbstractC6232n.m31003e(c1336h, "response");
                try {
                    try {
                        Object objMo103a = this.f6962c.mo103a(a.this.m7573K(c1336h));
                        AbstractC4373c.m22937a(c1336h, null);
                        a.this.m7565A(this.f6961b, null, objMo103a);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC4373c.m22937a(c1336h, th);
                            throw th2;
                        }
                    }
                } catch (Exception e9) {
                    a.this.m7565A(this.f6961b, e9, null);
                }
            }

            @Override // p089J7.InterfaceC1348f
            /* JADX INFO: renamed from: b */
            public void mo1647b(InterfaceC1347e interfaceC1347e, IOException iOException) {
                AbstractC6232n.m31003e(interfaceC1347e, "call");
                AbstractC6232n.m31003e(iOException, "e");
                a.this.m7565A(this.f6961b, iOException, null);
            }
        }

        public a(Context context, String str, String str2) {
            AbstractC6232n.m31003e(str, "method");
            AbstractC6232n.m31003e(str2, "url");
            this.f6953a = str;
            this.f6954b = str2;
            this.f6955c = new WeakReference(context);
            this.f6956d = new LinkedHashMap();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: A */
        public final void m7565A(final InterfaceC1613C interfaceC1613C, final Exception exc, final Object obj) {
            if (interfaceC1613C == null) {
                return;
            }
            C1612B.f6950c.post(new Runnable() { // from class: M6.x
                @Override // java.lang.Runnable
                public final void run() {
                    C1612B.a.m7566B(this.f7268n, interfaceC1613C, exc, obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: B */
        public static final void m7566B(a aVar, InterfaceC1613C interfaceC1613C, Exception exc, Object obj) {
            if (aVar.m7570G()) {
                interfaceC1613C.mo87a(exc, obj);
            }
        }

        /* JADX INFO: renamed from: C */
        private final void m7567C(InterfaceC1613C interfaceC1613C, InterfaceC6123l interfaceC6123l) {
            m7571H().mo6047k(new C8043a(interfaceC1613C, interfaceC6123l));
        }

        /* JADX INFO: renamed from: D */
        private final Object m7568D(final InterfaceC6123l interfaceC6123l) throws Throwable {
            if (AbstractC6232n.m30999a(Looper.myLooper(), Looper.getMainLooper())) {
                try {
                    return C1612B.f6948a.m7561i().m5803m().m6111c().submit(new Callable() { // from class: M6.v
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return C1612B.a.m7569E(this.f7265a, interfaceC6123l);
                        }
                    }).get();
                } catch (ExecutionException e9) {
                    Throwable cause = e9.getCause();
                    if (cause == null) {
                        throw e9;
                    }
                    throw cause;
                }
            }
            C1336H c1336hMo6046f = m7571H().mo6046f();
            try {
                Object objMo103a = interfaceC6123l.mo103a(m7573K(c1336hMo6046f));
                AbstractC4373c.m22937a(c1336hMo6046f, null);
                return objMo103a;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC4373c.m22937a(c1336hMo6046f, th);
                    throw th2;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: E */
        public static final Object m7569E(a aVar, InterfaceC6123l interfaceC6123l) throws IOException {
            C1336H c1336hMo6046f = aVar.m7571H().mo6046f();
            try {
                Object objMo103a = interfaceC6123l.mo103a(aVar.m7573K(c1336hMo6046f));
                AbstractC4373c.m22937a(c1336hMo6046f, null);
                return objMo103a;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC4373c.m22937a(c1336hMo6046f, th);
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: G */
        private final boolean m7570G() {
            Context context = (Context) this.f6955c.get();
            return ((context instanceof Activity) && ((Activity) context).isFinishing()) ? false : true;
        }

        /* JADX INFO: renamed from: H */
        private final InterfaceC1347e m7571H() {
            C1332D c1332dM7561i;
            C1334F.a aVarM5894s = new C1334F.a().m5894s(this.f6954b);
            if (this.f6959g) {
                aVarM5894s.m5879c(C1346d.f5449o);
            }
            for (Map.Entry entry : this.f6956d.entrySet()) {
                aVarM5894s.m5888m((String) entry.getKey(), (String) entry.getValue());
            }
            AbstractC1335G abstractC1335GM5903f = this.f6958f;
            if (abstractC1335GM5903f == null) {
                abstractC1335GM5903f = AbstractC6232n.m30999a(this.f6953a, "POST") ? AbstractC1335G.a.m5903f(AbstractC1335G.f5339a, new byte[0], null, 0, 0, 7, null) : null;
            }
            aVarM5894s.m5890o(this.f6953a, abstractC1335GM5903f);
            if (this.f6957e > 0) {
                C1332D.a aVarM5816z = C1612B.f6948a.m7561i().m5816z();
                long j8 = this.f6957e;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                c1332dM7561i = aVarM5816z.m5836c(j8, timeUnit).m5833Q(this.f6957e, timeUnit).m5831O(this.f6957e, timeUnit).m5834a();
            } else {
                c1332dM7561i = C1612B.f6948a.m7561i();
            }
            return c1332dM7561i.mo5793a(aVarM5894s.m5878b());
        }

        /* JADX INFO: renamed from: J */
        private final AbstractC5655g m7572J(String str) {
            if (AbstractC6817n.m32542h0(str)) {
                throw new C5676k("empty response body");
            }
            AbstractC5655g abstractC5655gM28326d = C5677l.m28326d(str);
            AbstractC6232n.m31002d(abstractC5655gM28326d, "parseString(...)");
            return abstractC5655gM28326d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: K */
        public final String m7573K(C1336H c1336h) {
            return c1336h.m5918b().m5955n();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public static final C5654f m7585n(a aVar, String str) {
            AbstractC6232n.m31003e(str, "it");
            C5654f c5654fM28182l = aVar.m7572J(str).m28182l();
            AbstractC6232n.m31002d(c5654fM28182l, "getAsJsonArray(...)");
            return c5654fM28182l;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public static final C5654f m7586o(a aVar, String str) {
            AbstractC6232n.m31003e(str, "it");
            return aVar.m7572J(str).m28182l();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public static final C5675j m7587r(a aVar, String str) {
            AbstractC6232n.m31003e(str, "it");
            C5675j c5675jM28183m = aVar.m7572J(str).m28183m();
            AbstractC6232n.m31002d(c5675jM28183m, "getAsJsonObject(...)");
            return c5675jM28183m;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public static final C5675j m7588s(a aVar, String str) {
            AbstractC6232n.m31003e(str, "it");
            return aVar.m7572J(str).m28183m();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: v */
        public static final String m7589v(String str) {
            AbstractC6232n.m31003e(str, "it");
            return str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: w */
        public static final String m7590w(String str) {
            AbstractC6232n.m31003e(str, "it");
            return str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: y */
        public static final Object m7591y(Type type, String str) {
            AbstractC6232n.m31003e(str, "it");
            return C1612B.f6949b.m28155m(str, type);
        }

        /* JADX INFO: renamed from: F */
        public final a m7592F(String str, String str2) {
            AbstractC6232n.m31003e(str, "name");
            AbstractC6232n.m31003e(str2, "value");
            this.f6956d.put(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: I */
        public final a m7593I() {
            this.f6959g = true;
            return this;
        }

        /* JADX INFO: renamed from: L */
        public final a m7594L(int i8) {
            this.f6957e = i8;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public final C5654f m7595l() throws Throwable {
            Object objM7568D = m7568D(new InterfaceC6123l() { // from class: M6.z
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return C1612B.a.m7586o(this.f7273n, (String) obj);
                }
            });
            AbstractC6232n.m31002d(objM7568D, "execute(...)");
            return (C5654f) objM7568D;
        }

        /* JADX INFO: renamed from: m */
        public final void m7596m(InterfaceC1613C interfaceC1613C) {
            m7567C(interfaceC1613C, new InterfaceC6123l() { // from class: M6.A
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return C1612B.a.m7585n(this.f6947n, (String) obj);
                }
            });
        }

        /* JADX INFO: renamed from: p */
        public final C5675j m7597p() throws Throwable {
            Object objM7568D = m7568D(new InterfaceC6123l() { // from class: M6.s
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return C1612B.a.m7588s(this.f7264n, (String) obj);
                }
            });
            AbstractC6232n.m31002d(objM7568D, "execute(...)");
            return (C5675j) objM7568D;
        }

        /* JADX INFO: renamed from: q */
        public final void m7598q(InterfaceC1613C interfaceC1613C) {
            m7567C(interfaceC1613C, new InterfaceC6123l() { // from class: M6.w
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return C1612B.a.m7587r(this.f7267n, (String) obj);
                }
            });
        }

        /* JADX INFO: renamed from: t */
        public final String m7599t() {
            return (String) m7568D(new InterfaceC6123l() { // from class: M6.u
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return C1612B.a.m7589v((String) obj);
                }
            });
        }

        /* JADX INFO: renamed from: u */
        public final void m7600u(InterfaceC1613C interfaceC1613C) {
            m7567C(interfaceC1613C, new InterfaceC6123l() { // from class: M6.t
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return C1612B.a.m7590w((String) obj);
                }
            });
        }

        /* JADX INFO: renamed from: x */
        public final void m7601x(final Type type, InterfaceC1613C interfaceC1613C) {
            AbstractC6232n.m31003e(type, "type");
            m7567C(interfaceC1613C, new InterfaceC6123l() { // from class: M6.y
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return C1612B.a.m7591y(type, (String) obj);
                }
            });
        }

        /* JADX INFO: renamed from: z */
        public final a m7602z(String str) {
            AbstractC6232n.m31003e(str, "content");
            AbstractC1335G.a aVar = AbstractC1335G.f5339a;
            C1331C.a aVar2 = C1331C.f5239e;
            String str2 = (String) this.f6956d.get("Content-Type");
            if (str2 == null) {
                str2 = "text/plain";
            }
            this.f6958f = aVar.m5905b(str, aVar2.m5777b(str2));
            return this;
        }
    }

    private C1612B() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final C1332D m7558f() {
        C1332D.a aVar = new C1332D.a();
        File file = f6951d;
        if (file != null) {
            aVar.m5835b(new C1345c(file, 10485760L));
        }
        return aVar.m5834a();
    }

    /* JADX INFO: renamed from: g */
    public static final a m7559g(Context context, String str) {
        AbstractC6232n.m31003e(str, "url");
        return new a(context, "DELETE", str);
    }

    /* JADX INFO: renamed from: h */
    public static final a m7560h(Context context, String str) {
        AbstractC6232n.m31003e(str, "url");
        return new a(context, "GET", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final C1332D m7561i() {
        return (C1332D) f6952e.getValue();
    }

    /* JADX INFO: renamed from: j */
    public static final void m7562j(Context context) {
        AbstractC6232n.m31003e(context, "context");
        File cacheDir = context.getApplicationContext().getCacheDir();
        f6951d = new File(cacheDir, "http");
        final File file = new File(cacheDir, "ion");
        if (file.exists()) {
            new Thread(new Runnable() { // from class: M6.q
                @Override // java.lang.Runnable
                public final void run() {
                    C1612B.m7563k(file);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m7563k(File file) {
        AbstractC4378h.m22954d(file);
    }

    /* JADX INFO: renamed from: l */
    public static final a m7564l(Context context, String str) {
        AbstractC6232n.m31003e(str, "url");
        return new a(context, "POST", str);
    }
}
