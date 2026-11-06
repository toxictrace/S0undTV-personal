package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: androidx.lifecycle.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3827x {

    /* JADX INFO: renamed from: a */
    public static final C3827x f17321a = new C3827x();

    /* JADX INFO: renamed from: b */
    private static final Map f17322b = new HashMap();

    /* JADX INFO: renamed from: c */
    private static final Map f17323c = new HashMap();

    private C3827x() {
    }

    /* JADX INFO: renamed from: a */
    private final InterfaceC3813j m19047a(Constructor constructor, Object obj) {
        try {
            Object objNewInstance = constructor.newInstance(obj);
            AbstractC6232n.m31000b(objNewInstance);
            return (InterfaceC3813j) objNewInstance;
        } catch (IllegalAccessException e9) {
            throw new RuntimeException(e9);
        } catch (InstantiationException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    private final Constructor m19048b(Class cls) {
        try {
            Package r8 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r8 != null ? r8.getName() : "";
            AbstractC6232n.m31000b(name);
            if (name.length() != 0) {
                AbstractC6232n.m31000b(canonicalName);
                canonicalName = canonicalName.substring(name.length() + 1);
                AbstractC6232n.m31002d(canonicalName, "substring(...)");
            }
            AbstractC6232n.m31000b(canonicalName);
            String strM19049c = m19049c(canonicalName);
            if (name.length() != 0) {
                strM19049c = name + "." + strM19049c;
            }
            Class<?> cls2 = Class.forName(strM19049c);
            AbstractC6232n.m31001c(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e9) {
            throw new RuntimeException(e9);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m19049c(String str) {
        AbstractC6232n.m31003e(str, "className");
        return AbstractC6817n.m32629J(str, ".", "_", false, 4, null) + "_LifecycleAdapter";
    }

    /* JADX INFO: renamed from: d */
    private final int m19050d(Class cls) {
        Map map = f17322b;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iM19053g = m19053g(cls);
        map.put(cls, Integer.valueOf(iM19053g));
        return iM19053g;
    }

    /* JADX INFO: renamed from: e */
    private final boolean m19051e(Class cls) {
        return cls != null && InterfaceC3819p.class.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC3818o m19052f(Object obj) {
        AbstractC6232n.m31003e(obj, "object");
        boolean z8 = obj instanceof InterfaceC3818o;
        boolean z9 = obj instanceof InterfaceC3809f;
        if (z8 && z9) {
            return new C3810g((InterfaceC3809f) obj, (InterfaceC3818o) obj);
        }
        if (z9) {
            return new C3810g((InterfaceC3809f) obj, null);
        }
        if (z8) {
            return (InterfaceC3818o) obj;
        }
        Class<?> cls = obj.getClass();
        C3827x c3827x = f17321a;
        if (c3827x.m19050d(cls) != 2) {
            return new C3781F(obj);
        }
        Object obj2 = f17323c.get(cls);
        AbstractC6232n.m31000b(obj2);
        List list = (List) obj2;
        if (list.size() == 1) {
            return new C3794T(c3827x.m19047a((Constructor) list.get(0), obj));
        }
        int size = list.size();
        InterfaceC3813j[] interfaceC3813jArr = new InterfaceC3813j[size];
        for (int i8 = 0; i8 < size; i8++) {
            interfaceC3813jArr[i8] = f17321a.m19047a((Constructor) list.get(i8), obj);
        }
        return new C3807d(interfaceC3813jArr);
    }

    /* JADX INFO: renamed from: g */
    private final int m19053g(Class cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor constructorM19048b = m19048b(cls);
        if (constructorM19048b != null) {
            f17323c.put(cls, AbstractC2370p.m11030d(constructorM19048b));
            return 2;
        }
        if (C3805c.f17269c.m18987d(cls)) {
            return 1;
        }
        Class superclass = cls.getSuperclass();
        if (m19051e(superclass)) {
            AbstractC6232n.m31000b(superclass);
            if (m19050d(superclass) == 1) {
                return 1;
            }
            Object obj = f17323c.get(superclass);
            AbstractC6232n.m31000b(obj);
            arrayList = new ArrayList((Collection) obj);
        } else {
            arrayList = null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        AbstractC6232n.m31002d(interfaces, "getInterfaces(...)");
        for (Class<?> cls2 : interfaces) {
            if (m19051e(cls2)) {
                AbstractC6232n.m31000b(cls2);
                if (m19050d(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj2 = f17323c.get(cls2);
                AbstractC6232n.m31000b(obj2);
                arrayList.addAll((Collection) obj2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f17323c.put(cls, arrayList);
        return 2;
    }
}
