package p123N5;

import com.google.gson.C5656h;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import p105L5.AbstractC1564o;

/* JADX INFO: renamed from: N5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1754a {

    /* JADX INFO: renamed from: a */
    private static final b f7762a;

    /* JADX INFO: renamed from: N5.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class b {
        private b() {
        }

        /* JADX INFO: renamed from: a */
        public abstract Method mo8377a(Class cls, Field field);

        /* JADX INFO: renamed from: b */
        abstract Constructor mo8378b(Class cls);

        /* JADX INFO: renamed from: c */
        abstract String[] mo8379c(Class cls);

        /* JADX INFO: renamed from: d */
        abstract boolean mo8380d(Class cls);
    }

    /* JADX INFO: renamed from: N5.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c extends b {
        private c() {
            super();
        }

        @Override // p123N5.AbstractC1754a.b
        /* JADX INFO: renamed from: a */
        public Method mo8377a(Class cls, Field field) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // p123N5.AbstractC1754a.b
        /* JADX INFO: renamed from: b */
        Constructor mo8378b(Class cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // p123N5.AbstractC1754a.b
        /* JADX INFO: renamed from: c */
        String[] mo8379c(Class cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // p123N5.AbstractC1754a.b
        /* JADX INFO: renamed from: d */
        boolean mo8380d(Class cls) {
            return false;
        }
    }

    /* JADX INFO: renamed from: N5.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d extends b {

        /* JADX INFO: renamed from: a */
        private final Method f7763a;

        /* JADX INFO: renamed from: b */
        private final Method f7764b;

        /* JADX INFO: renamed from: c */
        private final Method f7765c;

        /* JADX INFO: renamed from: d */
        private final Method f7766d;

        @Override // p123N5.AbstractC1754a.b
        /* JADX INFO: renamed from: a */
        public Method mo8377a(Class cls, Field field) {
            try {
                return cls.getMethod(field.getName(), null);
            } catch (ReflectiveOperationException e9) {
                throw AbstractC1754a.m8364d(e9);
            }
        }

        @Override // p123N5.AbstractC1754a.b
        /* JADX INFO: renamed from: b */
        public Constructor mo8378b(Class cls) {
            try {
                Object[] objArr = (Object[]) this.f7764b.invoke(cls, null);
                Class<?>[] clsArr = new Class[objArr.length];
                for (int i8 = 0; i8 < objArr.length; i8++) {
                    clsArr[i8] = (Class) this.f7766d.invoke(objArr[i8], null);
                }
                return cls.getDeclaredConstructor(clsArr);
            } catch (ReflectiveOperationException e9) {
                throw AbstractC1754a.m8364d(e9);
            }
        }

        @Override // p123N5.AbstractC1754a.b
        /* JADX INFO: renamed from: c */
        String[] mo8379c(Class cls) {
            try {
                Object[] objArr = (Object[]) this.f7764b.invoke(cls, null);
                String[] strArr = new String[objArr.length];
                for (int i8 = 0; i8 < objArr.length; i8++) {
                    strArr[i8] = (String) this.f7765c.invoke(objArr[i8], null);
                }
                return strArr;
            } catch (ReflectiveOperationException e9) {
                throw AbstractC1754a.m8364d(e9);
            }
        }

        @Override // p123N5.AbstractC1754a.b
        /* JADX INFO: renamed from: d */
        boolean mo8380d(Class cls) {
            try {
                return ((Boolean) this.f7763a.invoke(cls, null)).booleanValue();
            } catch (ReflectiveOperationException e9) {
                throw AbstractC1754a.m8364d(e9);
            }
        }

        private d() throws ClassNotFoundException {
            super();
            this.f7763a = Class.class.getMethod("isRecord", null);
            this.f7764b = Class.class.getMethod("getRecordComponents", null);
            Class<?> cls = Class.forName("java.lang.reflect.RecordComponent");
            this.f7765c = cls.getMethod("getName", null);
            this.f7766d = cls.getMethod("getType", null);
        }
    }

    static {
        b cVar;
        try {
            cVar = new d();
        } catch (ReflectiveOperationException unused) {
            cVar = new c();
        }
        f7762a = cVar;
    }

    /* JADX INFO: renamed from: b */
    private static void m8362b(AccessibleObject accessibleObject, StringBuilder sb) {
        sb.append('(');
        Class<?>[] parameterTypes = accessibleObject instanceof Method ? ((Method) accessibleObject).getParameterTypes() : ((Constructor) accessibleObject).getParameterTypes();
        for (int i8 = 0; i8 < parameterTypes.length; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            sb.append(parameterTypes[i8].getSimpleName());
        }
        sb.append(')');
    }

    /* JADX INFO: renamed from: c */
    public static String m8363c(Constructor constructor) {
        StringBuilder sb = new StringBuilder(constructor.getDeclaringClass().getName());
        m8362b(constructor, sb);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static RuntimeException m8364d(ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.11.0). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", reflectiveOperationException);
    }

    /* JADX INFO: renamed from: e */
    public static RuntimeException m8365e(IllegalAccessException illegalAccessException) {
        throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.11.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", illegalAccessException);
    }

    /* JADX INFO: renamed from: f */
    public static String m8366f(Field field) {
        return field.getDeclaringClass().getName() + "#" + field.getName();
    }

    /* JADX INFO: renamed from: g */
    public static String m8367g(AccessibleObject accessibleObject, boolean z8) {
        String str;
        if (accessibleObject instanceof Field) {
            str = "field '" + m8366f((Field) accessibleObject) + "'";
        } else if (accessibleObject instanceof Method) {
            Method method = (Method) accessibleObject;
            StringBuilder sb = new StringBuilder(method.getName());
            m8362b(method, sb);
            str = "method '" + method.getDeclaringClass().getName() + "#" + sb.toString() + "'";
        } else if (accessibleObject instanceof Constructor) {
            str = "constructor '" + m8363c((Constructor) accessibleObject) + "'";
        } else {
            str = "<unknown AccessibleObject> " + accessibleObject.toString();
        }
        if (!z8 || !Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    /* JADX INFO: renamed from: h */
    public static Method m8368h(Class cls, Field field) {
        return f7762a.mo8377a(cls, field);
    }

    /* JADX INFO: renamed from: i */
    public static Constructor m8369i(Class cls) {
        return f7762a.mo8378b(cls);
    }

    /* JADX INFO: renamed from: j */
    private static String m8370j(Exception exc) {
        if (!exc.getClass().getName().equals("java.lang.reflect.InaccessibleObjectException")) {
            return "";
        }
        String message = exc.getMessage();
        return "\nSee " + AbstractC1564o.m7371a((message == null || !message.contains("to module com.google.gson")) ? "reflection-inaccessible" : "reflection-inaccessible-to-module-gson");
    }

    /* JADX INFO: renamed from: k */
    public static String[] m8371k(Class cls) {
        return f7762a.mo8379c(cls);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m8372l(Class cls) {
        if (m8374n(cls)) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    /* JADX INFO: renamed from: m */
    public static boolean m8373m(Class cls) {
        return f7762a.mo8380d(cls);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m8374n(Class cls) {
        return Modifier.isStatic(cls.getModifiers());
    }

    /* JADX INFO: renamed from: o */
    public static void m8375o(AccessibleObject accessibleObject) {
        try {
            accessibleObject.setAccessible(true);
        } catch (Exception e9) {
            throw new C5656h("Failed making " + m8367g(accessibleObject, false) + " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type." + m8370j(e9), e9);
        }
    }

    /* JADX INFO: renamed from: p */
    public static String m8376p(Constructor constructor) {
        try {
            constructor.setAccessible(true);
            return null;
        } catch (Exception e9) {
            return "Failed making constructor '" + m8363c(constructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e9.getMessage() + m8370j(e9);
        }
    }
}
