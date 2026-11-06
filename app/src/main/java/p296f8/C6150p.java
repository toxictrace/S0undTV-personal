package p296f8;

import android.support.v4.media.session.AbstractC3307b;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p316h8.InterfaceC6284a;

/* JADX INFO: renamed from: f8.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
class C6150p {

    /* JADX INFO: renamed from: d */
    private static final Map f27359d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e */
    private static final a[] f27360e = new a[4];

    /* JADX INFO: renamed from: a */
    private List f27361a;

    /* JADX INFO: renamed from: b */
    private final boolean f27362b;

    /* JADX INFO: renamed from: c */
    private final boolean f27363c;

    /* JADX INFO: renamed from: f8.p$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {

        /* JADX INFO: renamed from: a */
        final List f27364a = new ArrayList();

        /* JADX INFO: renamed from: b */
        final Map f27365b = new HashMap();

        /* JADX INFO: renamed from: c */
        final Map f27366c = new HashMap();

        /* JADX INFO: renamed from: d */
        final StringBuilder f27367d = new StringBuilder(128);

        /* JADX INFO: renamed from: e */
        Class f27368e;

        /* JADX INFO: renamed from: f */
        Class f27369f;

        /* JADX INFO: renamed from: g */
        boolean f27370g;

        a() {
        }

        /* JADX INFO: renamed from: b */
        private boolean m30756b(Method method, Class cls) {
            this.f27367d.setLength(0);
            this.f27367d.append(method.getName());
            StringBuilder sb = this.f27367d;
            sb.append('>');
            sb.append(cls.getName());
            String string = this.f27367d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class cls2 = (Class) this.f27366c.put(string, declaringClass);
            if (cls2 == null || cls2.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f27366c.put(string, cls2);
            return false;
        }

        /* JADX INFO: renamed from: a */
        boolean m30757a(Method method, Class cls) {
            Object objPut = this.f27365b.put(cls, method);
            if (objPut == null) {
                return true;
            }
            if (objPut instanceof Method) {
                if (!m30756b((Method) objPut, cls)) {
                    throw new IllegalStateException();
                }
                this.f27365b.put(cls, this);
            }
            return m30756b(method, cls);
        }

        /* JADX INFO: renamed from: c */
        void m30758c(Class cls) {
            this.f27369f = cls;
            this.f27368e = cls;
            this.f27370g = false;
        }

        /* JADX INFO: renamed from: d */
        void m30759d() {
            if (this.f27370g) {
                this.f27369f = null;
                return;
            }
            Class superclass = this.f27369f.getSuperclass();
            this.f27369f = superclass;
            String name = superclass.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
                this.f27369f = null;
            }
        }

        /* JADX INFO: renamed from: e */
        void m30760e() {
            this.f27364a.clear();
            this.f27365b.clear();
            this.f27366c.clear();
            this.f27367d.setLength(0);
            this.f27368e = null;
            this.f27369f = null;
            this.f27370g = false;
        }
    }

    C6150p(List list, boolean z8, boolean z9) {
        this.f27361a = list;
        this.f27362b = z8;
        this.f27363c = z9;
    }

    /* JADX INFO: renamed from: b */
    private List m30749b(Class cls) {
        a aVarM30754g = m30754g();
        aVarM30754g.m30758c(cls);
        while (aVarM30754g.f27369f != null) {
            m30753f(aVarM30754g);
            m30751d(aVarM30754g);
            aVarM30754g.m30759d();
        }
        return m30752e(aVarM30754g);
    }

    /* JADX INFO: renamed from: c */
    private List m30750c(Class cls) {
        a aVarM30754g = m30754g();
        aVarM30754g.m30758c(cls);
        while (aVarM30754g.f27369f != null) {
            m30751d(aVarM30754g);
            aVarM30754g.m30759d();
        }
        return m30752e(aVarM30754g);
    }

    /* JADX INFO: renamed from: d */
    private void m30751d(a aVar) {
        Method[] methods;
        try {
            try {
                methods = aVar.f27369f.getDeclaredMethods();
            } catch (Throwable unused) {
                methods = aVar.f27369f.getMethods();
                aVar.f27370g = true;
            }
            for (Method method : methods) {
                int modifiers = method.getModifiers();
                if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length == 1) {
                        InterfaceC6147m interfaceC6147m = (InterfaceC6147m) method.getAnnotation(InterfaceC6147m.class);
                        if (interfaceC6147m != null) {
                            Class<?> cls = parameterTypes[0];
                            if (aVar.m30757a(method, cls)) {
                                aVar.f27364a.add(new C6149o(method, cls, interfaceC6147m.threadMode(), interfaceC6147m.priority(), interfaceC6147m.sticky()));
                            }
                        }
                    } else if (this.f27362b && method.isAnnotationPresent(InterfaceC6147m.class)) {
                        throw new C6139e("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                    }
                } else if (this.f27362b && method.isAnnotationPresent(InterfaceC6147m.class)) {
                    throw new C6139e((method.getDeclaringClass().getName() + "." + method.getName()) + " is a illegal @Subscribe method: must be public, non-static, and non-abstract");
                }
            }
        } catch (LinkageError e9) {
            String str = "Could not inspect methods of " + aVar.f27369f.getName();
            throw new C6139e(this.f27363c ? str + ". Please consider using EventBus annotation processor to avoid reflection." : str + ". Please make this class visible to EventBus annotation processor to avoid reflection.", e9);
        }
    }

    /* JADX INFO: renamed from: e */
    private List m30752e(a aVar) {
        ArrayList arrayList = new ArrayList(aVar.f27364a);
        aVar.m30760e();
        synchronized (f27360e) {
            for (int i8 = 0; i8 < 4; i8++) {
                try {
                    a[] aVarArr = f27360e;
                    if (aVarArr[i8] == null) {
                        aVarArr[i8] = aVar;
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    private InterfaceC6284a m30753f(a aVar) {
        aVar.getClass();
        List list = this.f27361a;
        if (list != null) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                AbstractC3307b.m14783a(it.next());
                throw null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private a m30754g() {
        synchronized (f27360e) {
            for (int i8 = 0; i8 < 4; i8++) {
                try {
                    a[] aVarArr = f27360e;
                    a aVar = aVarArr[i8];
                    if (aVar != null) {
                        aVarArr[i8] = null;
                        return aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new a();
        }
    }

    /* JADX INFO: renamed from: a */
    List m30755a(Class cls) {
        Map map = f27359d;
        List list = (List) map.get(cls);
        if (list != null) {
            return list;
        }
        List listM30750c = this.f27363c ? m30750c(cls) : m30749b(cls);
        if (!listM30750c.isEmpty()) {
            map.put(cls, listM30750c);
            return listM30750c;
        }
        throw new C6139e("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }
}
