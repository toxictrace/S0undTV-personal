package androidx.fragment.app;

import p408s.C7176p;

/* JADX INFO: renamed from: androidx.fragment.app.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3598m {

    /* JADX INFO: renamed from: a */
    private static final C7176p f15761a = new C7176p();

    /* JADX INFO: renamed from: b */
    static boolean m17293b(ClassLoader classLoader, String str) {
        try {
            return ComponentCallbacksC3594i.class.isAssignableFrom(m17294c(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private static Class m17294c(ClassLoader classLoader, String str) throws ClassNotFoundException {
        C7176p c7176p = f15761a;
        C7176p c7176p2 = (C7176p) c7176p.get(classLoader);
        if (c7176p2 == null) {
            c7176p2 = new C7176p();
            c7176p.put(classLoader, c7176p2);
        }
        Class cls = (Class) c7176p2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        c7176p2.put(str, cls2);
        return cls2;
    }

    /* JADX INFO: renamed from: d */
    public static Class m17295d(ClassLoader classLoader, String str) {
        try {
            return m17294c(classLoader, str);
        } catch (ClassCastException e9) {
            throw new ComponentCallbacksC3594i.l("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e9);
        } catch (ClassNotFoundException e10) {
            throw new ComponentCallbacksC3594i.l("Unable to instantiate fragment " + str + ": make sure class name exists", e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract ComponentCallbacksC3594i mo17296a(ClassLoader classLoader, String str);
}
