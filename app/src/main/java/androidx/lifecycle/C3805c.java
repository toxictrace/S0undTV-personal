package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3805c {

    /* JADX INFO: renamed from: c */
    static C3805c f17269c = new C3805c();

    /* JADX INFO: renamed from: a */
    private final Map f17270a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Map f17271b = new HashMap();

    /* JADX INFO: renamed from: androidx.lifecycle.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {

        /* JADX INFO: renamed from: a */
        final Map f17272a = new HashMap();

        /* JADX INFO: renamed from: b */
        final Map f17273b;

        a(Map map) {
            this.f17273b = map;
            for (Map.Entry entry : map.entrySet()) {
                AbstractC3816m.a aVar = (AbstractC3816m.a) entry.getValue();
                List arrayList = (List) this.f17272a.get(aVar);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f17272a.put(aVar, arrayList);
                }
                arrayList.add((b) entry.getKey());
            }
        }

        /* JADX INFO: renamed from: b */
        private static void m18988b(List list, InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((b) list.get(size)).m18990a(interfaceC3820q, aVar, obj);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        void m18989a(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar, Object obj) {
            m18988b((List) this.f17272a.get(aVar), interfaceC3820q, aVar, obj);
            m18988b((List) this.f17272a.get(AbstractC3816m.a.ON_ANY), interfaceC3820q, aVar, obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b {

        /* JADX INFO: renamed from: a */
        final int f17274a;

        /* JADX INFO: renamed from: b */
        final Method f17275b;

        b(int i8, Method method) {
            this.f17274a = i8;
            this.f17275b = method;
            method.setAccessible(true);
        }

        /* JADX INFO: renamed from: a */
        void m18990a(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar, Object obj) {
            try {
                int i8 = this.f17274a;
                if (i8 == 0) {
                    this.f17275b.invoke(obj, null);
                } else if (i8 == 1) {
                    this.f17275b.invoke(obj, interfaceC3820q);
                } else {
                    if (i8 != 2) {
                        return;
                    }
                    this.f17275b.invoke(obj, interfaceC3820q, aVar);
                }
            } catch (IllegalAccessException e9) {
                throw new RuntimeException(e9);
            } catch (InvocationTargetException e10) {
                throw new RuntimeException("Failed to call observer method", e10.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f17274a == bVar.f17274a && this.f17275b.getName().equals(bVar.f17275b.getName());
        }

        public int hashCode() {
            return (this.f17274a * 31) + this.f17275b.getName().hashCode();
        }
    }

    C3805c() {
    }

    /* JADX INFO: renamed from: a */
    private a m18983a(Class cls, Method[] methodArr) {
        int i8;
        a aVarM18986c;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarM18986c = m18986c(superclass)) != null) {
            map.putAll(aVarM18986c.f17273b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : m18986c(cls2).f17273b.entrySet()) {
                m18985e(map, (b) entry.getKey(), (AbstractC3816m.a) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = m18984b(cls);
        }
        boolean z8 = false;
        for (Method method : methodArr) {
            InterfaceC3778C interfaceC3778C = (InterfaceC3778C) method.getAnnotation(InterfaceC3778C.class);
            if (interfaceC3778C != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i8 = 0;
                } else {
                    if (!InterfaceC3820q.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i8 = 1;
                }
                AbstractC3816m.a aVarValue = interfaceC3778C.value();
                if (parameterTypes.length > 1) {
                    if (!AbstractC3816m.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != AbstractC3816m.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i8 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                m18985e(map, new b(i8, method), aVarValue, cls);
                z8 = true;
            }
        }
        a aVar = new a(map);
        this.f17270a.put(cls, aVar);
        this.f17271b.put(cls, Boolean.valueOf(z8));
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    private Method[] m18984b(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e9) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e9);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m18985e(Map map, b bVar, AbstractC3816m.a aVar, Class cls) {
        AbstractC3816m.a aVar2 = (AbstractC3816m.a) map.get(bVar);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(bVar, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.f17275b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + String.valueOf(aVar2) + ", new value " + String.valueOf(aVar));
    }

    /* JADX INFO: renamed from: c */
    a m18986c(Class cls) {
        a aVar = (a) this.f17270a.get(cls);
        return aVar != null ? aVar : m18983a(cls, null);
    }

    /* JADX INFO: renamed from: d */
    boolean m18987d(Class cls) {
        Boolean bool = (Boolean) this.f17271b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrM18984b = m18984b(cls);
        for (Method method : methodArrM18984b) {
            if (((InterfaceC3778C) method.getAnnotation(InterfaceC3778C.class)) != null) {
                m18983a(cls, methodArrM18984b);
                return true;
            }
        }
        this.f17271b.put(cls, Boolean.FALSE);
        return false;
    }
}
