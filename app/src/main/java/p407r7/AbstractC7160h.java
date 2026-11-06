package p407r7;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import p160R6.AbstractC2284p;
import p160R6.C2283o;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: r7.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7160h {

    /* JADX INFO: renamed from: a */
    public static final AbstractC7159g f31185a;
    private static volatile Choreographer choreographer;

    static {
        Object objM10694b;
        try {
            C2283o.a aVar = C2283o.f9622o;
            objM10694b = C2283o.m10694b(new C7158f(m33789a(Looper.getMainLooper(), true), null, 2, null));
        } catch (Throwable th) {
            C2283o.a aVar2 = C2283o.f9622o;
            objM10694b = C2283o.m10694b(AbstractC2284p.m10702a(th));
        }
        f31185a = (AbstractC7159g) (C2283o.m10698f(objM10694b) ? null : objM10694b);
    }

    /* JADX INFO: renamed from: a */
    public static final Handler m33789a(Looper looper, boolean z8) throws IllegalAccessException, InvocationTargetException {
        if (!z8) {
            return new Handler(looper);
        }
        if (Build.VERSION.SDK_INT < 28) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            }
        }
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        AbstractC6232n.m31001c(objInvoke, "null cannot be cast to non-null type android.os.Handler");
        return (Handler) objInvoke;
    }
}
