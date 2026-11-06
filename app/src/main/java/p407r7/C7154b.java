package p407r7;

import android.os.Build;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import p205W6.AbstractC2713a;
import p205W6.InterfaceC2721i;
import p398q7.InterfaceC6995L;

/* JADX INFO: renamed from: r7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7154b extends AbstractC2713a implements InterfaceC6995L {
    private volatile Object _preHandler;

    public C7154b() {
        super(InterfaceC6995L.f30691k);
        this._preHandler = this;
    }

    /* JADX INFO: renamed from: d1 */
    private final Method m33780d1() {
        Object obj = this._preHandler;
        if (obj != this) {
            return (Method) obj;
        }
        Method method = null;
        try {
            Method declaredMethod = Thread.class.getDeclaredMethod("getUncaughtExceptionPreHandler", null);
            if (Modifier.isPublic(declaredMethod.getModifiers()) && Modifier.isStatic(declaredMethod.getModifiers())) {
                method = declaredMethod;
            }
        } catch (Throwable unused) {
        }
        this._preHandler = method;
        return method;
    }

    @Override // p398q7.InterfaceC6995L
    /* JADX INFO: renamed from: c0 */
    public void mo33188c0(InterfaceC2721i interfaceC2721i, Throwable th) {
        int i8 = Build.VERSION.SDK_INT;
        if (26 > i8 || i8 >= 28) {
            return;
        }
        Method methodM33780d1 = m33780d1();
        Object objInvoke = methodM33780d1 != null ? methodM33780d1.invoke(null, null) : null;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = objInvoke instanceof Thread.UncaughtExceptionHandler ? (Thread.UncaughtExceptionHandler) objInvoke : null;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
        }
    }
}
