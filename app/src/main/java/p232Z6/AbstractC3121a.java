package p232Z6;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p169S6.AbstractC2364j;
import p305g7.AbstractC6232n;
import p334j7.AbstractC6502c;
import p334j7.C6501b;

/* JADX INFO: renamed from: Z6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3121a {

    /* JADX INFO: renamed from: Z6.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f12855a = new a();

        /* JADX INFO: renamed from: b */
        public static final Method f12856b;

        /* JADX INFO: renamed from: c */
        public static final Method f12857c;

        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            AbstractC6232n.m31000b(methods);
            int length = methods.length;
            int i8 = 0;
            while (true) {
                method = null;
                if (i8 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i8];
                if (AbstractC6232n.m30999a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    AbstractC6232n.m31002d(parameterTypes, "getParameterTypes(...)");
                    if (AbstractC6232n.m30999a(AbstractC2364j.m11015O(parameterTypes), Throwable.class)) {
                        break;
                    }
                }
                i8++;
            }
            f12856b = method2;
            for (Method method3 : methods) {
                if (AbstractC6232n.m30999a(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
            }
            f12857c = method;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo14225a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        AbstractC6232n.m31003e(th, "cause");
        AbstractC6232n.m31003e(th2, "exception");
        Method method = a.f12856b;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public AbstractC6502c mo14226b() {
        return new C6501b();
    }
}
