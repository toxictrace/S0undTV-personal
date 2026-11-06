package p447w2;

import android.content.Context;
import java.io.File;
import p003A2.C0018c;
import p003A2.InterfaceC0017b;
import p057G2.C0694b;
import p057G2.C0699g;
import p057G2.C0700h;
import p057G2.InterfaceC0697e;
import p057G2.InterfaceC0698f;
import p084J2.C1270i;

/* JADX INFO: renamed from: w2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7694e {

    /* JADX INFO: renamed from: a */
    public static boolean f33026a = false;

    /* JADX INFO: renamed from: b */
    private static boolean f33027b = false;

    /* JADX INFO: renamed from: c */
    private static boolean f33028c = true;

    /* JADX INFO: renamed from: d */
    private static boolean f33029d = false;

    /* JADX INFO: renamed from: f */
    private static InterfaceC0698f f33031f;

    /* JADX INFO: renamed from: g */
    private static InterfaceC0697e f33032g;

    /* JADX INFO: renamed from: h */
    private static volatile C0700h f33033h;

    /* JADX INFO: renamed from: i */
    private static volatile C0699g f33034i;

    /* JADX INFO: renamed from: j */
    private static ThreadLocal f33035j;

    /* JADX INFO: renamed from: e */
    private static EnumC7690a f33030e = EnumC7690a.AUTOMATIC;

    /* JADX INFO: renamed from: k */
    private static InterfaceC0017b f33036k = new C0018c();

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ File m35370a(Context context) {
        return new File(context.getCacheDir(), "lottie_network_cache");
    }

    /* JADX INFO: renamed from: b */
    public static void m35371b(String str) {
        if (f33027b) {
            m35376g().m5463a(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public static float m35372c(String str) {
        if (f33027b) {
            return m35376g().m5464b(str);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public static EnumC7690a m35373d() {
        return f33030e;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m35374e() {
        return f33029d;
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC0017b m35375f() {
        return f33036k;
    }

    /* JADX INFO: renamed from: g */
    private static C1270i m35376g() {
        C1270i c1270i = (C1270i) f33035j.get();
        if (c1270i != null) {
            return c1270i;
        }
        C1270i c1270i2 = new C1270i();
        f33035j.set(c1270i2);
        return c1270i2;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m35377h() {
        return f33027b;
    }

    /* JADX INFO: renamed from: i */
    public static C0699g m35378i(Context context) {
        C0699g c0699g;
        if (!f33028c) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        C0699g c0699g2 = f33034i;
        if (c0699g2 != null) {
            return c0699g2;
        }
        synchronized (C0699g.class) {
            try {
                c0699g = f33034i;
                if (c0699g == null) {
                    InterfaceC0697e interfaceC0697e = f33032g;
                    if (interfaceC0697e == null) {
                        interfaceC0697e = new InterfaceC0697e() { // from class: w2.d
                            @Override // p057G2.InterfaceC0697e
                            /* JADX INFO: renamed from: a */
                            public final File mo3150a() {
                                return AbstractC7694e.m35370a(applicationContext);
                            }
                        };
                    }
                    c0699g = new C0699g(interfaceC0697e);
                    f33034i = c0699g;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0699g;
    }

    /* JADX INFO: renamed from: j */
    public static C0700h m35379j(Context context) {
        C0700h c0700h;
        C0700h c0700h2 = f33033h;
        if (c0700h2 != null) {
            return c0700h2;
        }
        synchronized (C0700h.class) {
            try {
                c0700h = f33033h;
                if (c0700h == null) {
                    C0699g c0699gM35378i = m35378i(context);
                    InterfaceC0698f c0694b = f33031f;
                    if (c0694b == null) {
                        c0694b = new C0694b();
                    }
                    c0700h = new C0700h(c0699gM35378i, c0694b);
                    f33033h = c0700h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0700h;
    }
}
