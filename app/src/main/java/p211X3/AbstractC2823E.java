package p211X3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.util.AbstractC4466a;
import com.google.android.gms.common.util.AbstractC4475j;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.util.concurrent.Callable;
import p239a4.AbstractBinderC3225P;
import p239a4.AbstractC3261n;
import p239a4.InterfaceC3226Q;
import p292f4.BinderC6072b;

/* JADX INFO: renamed from: X3.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC2823E {

    /* JADX INFO: renamed from: e */
    private static volatile InterfaceC3226Q f11846e;

    /* JADX INFO: renamed from: g */
    private static Context f11848g;

    /* JADX INFO: renamed from: a */
    static final AbstractBinderC2821C f11842a = new BinderC2856w(AbstractBinderC2819A.m13311i("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));

    /* JADX INFO: renamed from: b */
    static final AbstractBinderC2821C f11843b = new BinderC2857x(AbstractBinderC2819A.m13311i("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));

    /* JADX INFO: renamed from: c */
    static final AbstractBinderC2821C f11844c = new BinderC2858y(AbstractBinderC2819A.m13311i("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));

    /* JADX INFO: renamed from: d */
    static final AbstractBinderC2821C f11845d = new BinderC2859z(AbstractBinderC2819A.m13311i("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));

    /* JADX INFO: renamed from: f */
    private static final Object f11847f = new Object();

    /* JADX INFO: renamed from: a */
    static C2832N m13316a(String str, AbstractBinderC2819A abstractBinderC2819A, boolean z8, boolean z9) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return m13321f(str, abstractBinderC2819A, z8, z9);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    /* JADX INFO: renamed from: b */
    static C2832N m13317b(String str, boolean z8, boolean z9, boolean z10) {
        return m13322g(str, z8, false, false, true);
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ String m13318c(boolean z8, String str, AbstractBinderC2819A abstractBinderC2819A) {
        String str2 = (z8 || !m13321f(str, abstractBinderC2819A, true, false).f11865a) ? "not allowed" : "debug cert rejected";
        MessageDigest messageDigestM23438b = AbstractC4466a.m23438b("SHA-256");
        AbstractC3261n.m14643j(messageDigestM23438b);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", str2, str, AbstractC4475j.m23456a(messageDigestM23438b.digest(abstractBinderC2819A.mo13313c0())), Boolean.valueOf(z8), "12451000.false");
    }

    /* JADX INFO: renamed from: d */
    static synchronized void m13319d(Context context) {
        if (f11848g != null) {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
        } else if (context != null) {
            f11848g = context.getApplicationContext();
        }
    }

    /* JADX INFO: renamed from: e */
    static boolean m13320e() {
        boolean zMo14510g;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                m13323h();
                zMo14510g = f11846e.mo14510g();
            } finally {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            }
        } catch (RemoteException | DynamiteModule.C4488a e9) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e9);
            zMo14510g = false;
        }
        return zMo14510g;
    }

    /* JADX INFO: renamed from: f */
    private static C2832N m13321f(final String str, final AbstractBinderC2819A abstractBinderC2819A, final boolean z8, boolean z9) {
        try {
            m13323h();
            AbstractC3261n.m14643j(f11848g);
            try {
                return f11846e.mo14508A(new C2828J(str, abstractBinderC2819A, z8, z9), BinderC6072b.m30588c0(f11848g.getPackageManager())) ? C2832N.m13329b() : new C2830L(new Callable() { // from class: X3.v
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return AbstractC2823E.m13318c(z8, str, abstractBinderC2819A);
                    }
                }, null);
            } catch (RemoteException e9) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e9);
                return C2832N.m13331d("module call", e9);
            }
        } catch (DynamiteModule.C4488a e10) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
            return C2832N.m13331d("module init: ".concat(String.valueOf(e10.getMessage())), e10);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder, f4.a] */
    /* JADX INFO: renamed from: g */
    private static C2832N m13322g(String str, boolean z8, boolean z9, boolean z10, boolean z11) {
        C2832N c2832nM13331d;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            AbstractC3261n.m14643j(f11848g);
            try {
                m13323h();
                C2824F c2824f = new C2824F(str, z8, false, BinderC6072b.m30588c0(f11848g), false, true);
                try {
                    C2826H c2826hMo14511n = z11 ? f11846e.mo14511n(c2824f) : f11846e.mo14509C(c2824f);
                    if (c2826hMo14511n.m13325e()) {
                        c2832nM13331d = C2832N.m13332f(c2826hMo14511n.m13326l());
                    } else {
                        String strM13324d = c2826hMo14511n.m13324d();
                        PackageManager.NameNotFoundException nameNotFoundException = c2826hMo14511n.m13327m() == 4 ? new PackageManager.NameNotFoundException() : null;
                        if (strM13324d == null) {
                            strM13324d = "error checking package certificate";
                        }
                        c2832nM13331d = C2832N.m13333g(c2826hMo14511n.m13326l(), c2826hMo14511n.m13327m(), strM13324d, nameNotFoundException);
                    }
                } catch (RemoteException e9) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e9);
                    c2832nM13331d = C2832N.m13331d("module call", e9);
                }
            } catch (DynamiteModule.C4488a e10) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
                c2832nM13331d = C2832N.m13331d("module init: ".concat(String.valueOf(e10.getMessage())), e10);
            }
            return c2832nM13331d;
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m13323h() {
        if (f11846e != null) {
            return;
        }
        AbstractC3261n.m14643j(f11848g);
        synchronized (f11847f) {
            try {
                if (f11846e == null) {
                    f11846e = AbstractBinderC3225P.m14512h(DynamiteModule.m23481d(f11848g, DynamiteModule.f20895f, "com.google.android.gms.googlecertificates").m23489c("com.google.android.gms.common.GoogleCertificatesImpl"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
