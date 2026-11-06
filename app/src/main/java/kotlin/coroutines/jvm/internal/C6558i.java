package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Method;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: kotlin.coroutines.jvm.internal.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C6558i {

    /* JADX INFO: renamed from: a */
    public static final C6558i f28847a = new C6558i();

    /* JADX INFO: renamed from: b */
    private static final a f28848b = new a(null, null, null);

    /* JADX INFO: renamed from: c */
    private static a f28849c;

    /* JADX INFO: renamed from: kotlin.coroutines.jvm.internal.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public final Method f28850a;

        /* JADX INFO: renamed from: b */
        public final Method f28851b;

        /* JADX INFO: renamed from: c */
        public final Method f28852c;

        public a(Method method, Method method2, Method method3) {
            this.f28850a = method;
            this.f28851b = method2;
            this.f28852c = method3;
        }
    }

    private C6558i() {
    }

    /* JADX INFO: renamed from: a */
    private final a m32031a(AbstractC6550a abstractC6550a) {
        try {
            a aVar = new a(Class.class.getDeclaredMethod("getModule", null), abstractC6550a.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), abstractC6550a.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
            f28849c = aVar;
            return aVar;
        } catch (Exception unused) {
            a aVar2 = f28848b;
            f28849c = aVar2;
            return aVar2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m32032b(AbstractC6550a abstractC6550a) {
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        AbstractC6232n.m31003e(abstractC6550a, "continuation");
        a aVarM32031a = f28849c;
        if (aVarM32031a == null) {
            aVarM32031a = m32031a(abstractC6550a);
        }
        if (aVarM32031a != f28848b && (method = aVarM32031a.f28850a) != null && (objInvoke = method.invoke(abstractC6550a.getClass(), null)) != null && (method2 = aVarM32031a.f28851b) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = aVarM32031a.f28852c;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                return (String) objInvoke3;
            }
        }
        return null;
    }
}
