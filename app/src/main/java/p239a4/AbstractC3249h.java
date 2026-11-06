package p239a4;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import java.util.concurrent.Executor;
import p211X3.C2835b;

/* JADX INFO: renamed from: a4.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3249h {

    /* JADX INFO: renamed from: a */
    private static final Object f13189a = new Object();

    /* JADX INFO: renamed from: b */
    private static int f13190b = 9;

    /* JADX INFO: renamed from: c */
    private static C3256k0 f13191c = null;

    /* JADX INFO: renamed from: d */
    static HandlerThread f13192d = null;

    /* JADX INFO: renamed from: e */
    private static Executor f13193e = null;

    /* JADX INFO: renamed from: f */
    private static boolean f13194f = false;

    /* JADX INFO: renamed from: a */
    public static AbstractC3249h m14608a(Context context) {
        synchronized (f13189a) {
            try {
                if (f13191c == null) {
                    f13191c = new C3256k0(context.getApplicationContext(), f13194f ? m14609b().getLooper() : context.getMainLooper(), f13193e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f13191c;
    }

    /* JADX INFO: renamed from: b */
    public static HandlerThread m14609b() {
        synchronized (f13189a) {
            try {
                HandlerThread handlerThread = f13192d;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", f13190b);
                f13192d = handlerThread2;
                handlerThread2.start();
                return f13192d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    protected abstract C2835b mo14610c(C3248g0 c3248g0, ServiceConnection serviceConnection, String str, Executor executor);

    /* JADX INFO: renamed from: d */
    protected abstract void mo14611d(C3248g0 c3248g0, ServiceConnection serviceConnection, String str);

    /* JADX INFO: renamed from: e */
    public final void m14612e(String str, String str2, int i8, ServiceConnection serviceConnection, String str3, boolean z8) {
        mo14611d(new C3248g0(str, str2, 4225, z8), serviceConnection, str3);
    }
}
