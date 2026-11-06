package p105L5;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: L5.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1565p {

    /* JADX INFO: renamed from: a */
    public static final AbstractC1565p f6778a = m7374c();

    /* JADX INFO: renamed from: L5.p$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC1565p {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Method f6779b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Object f6780c;

        a(Method method, Object obj) {
            this.f6779b = method;
            this.f6780c = obj;
        }

        @Override // p105L5.AbstractC1565p
        /* JADX INFO: renamed from: d */
        public Object mo7375d(Class cls) {
            AbstractC1565p.m7373b(cls);
            return this.f6779b.invoke(this.f6780c, cls);
        }
    }

    /* JADX INFO: renamed from: L5.p$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractC1565p {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Method f6781b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f6782c;

        b(Method method, int i8) {
            this.f6781b = method;
            this.f6782c = i8;
        }

        @Override // p105L5.AbstractC1565p
        /* JADX INFO: renamed from: d */
        public Object mo7375d(Class cls) {
            AbstractC1565p.m7373b(cls);
            return this.f6781b.invoke(null, cls, Integer.valueOf(this.f6782c));
        }
    }

    /* JADX INFO: renamed from: L5.p$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends AbstractC1565p {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Method f6783b;

        c(Method method) {
            this.f6783b = method;
        }

        @Override // p105L5.AbstractC1565p
        /* JADX INFO: renamed from: d */
        public Object mo7375d(Class cls) {
            AbstractC1565p.m7373b(cls);
            return this.f6783b.invoke(null, cls, Object.class);
        }
    }

    /* JADX INFO: renamed from: L5.p$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d extends AbstractC1565p {
        d() {
        }

        @Override // p105L5.AbstractC1565p
        /* JADX INFO: renamed from: d */
        public Object mo7375d(Class cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m7373b(Class cls) {
        String strM7318a = C1552c.m7318a(cls);
        if (strM7318a == null) {
            return;
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: " + strM7318a);
    }

    /* JADX INFO: renamed from: c */
    private static AbstractC1565p m7374c() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    return new b(declaredMethod2, iIntValue);
                } catch (Exception unused2) {
                    Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod3.setAccessible(true);
                    return new c(declaredMethod3);
                }
            } catch (Exception unused3) {
                return new d();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract Object mo7375d(Class cls);
}
