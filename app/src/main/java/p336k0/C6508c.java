package p336k0;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractC3602q;
import androidx.fragment.app.ComponentCallbacksC3594i;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p169S6.AbstractC2345G;
import p169S6.AbstractC2351M;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: k0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6508c {

    /* JADX INFO: renamed from: a */
    public static final C6508c f28704a = new C6508c();

    /* JADX INFO: renamed from: b */
    private static c f28705b = c.f28717d;

    /* JADX INFO: renamed from: k0.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_WRONG_NESTED_HIERARCHY,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    /* JADX INFO: renamed from: k0.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
    }

    /* JADX INFO: renamed from: k0.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {

        /* JADX INFO: renamed from: c */
        public static final a f28716c = new a(null);

        /* JADX INFO: renamed from: d */
        public static final c f28717d = new c(AbstractC2351M.m10940d(), null, AbstractC2345G.m10924i());

        /* JADX INFO: renamed from: a */
        private final Set f28718a;

        /* JADX INFO: renamed from: b */
        private final Map f28719b;

        /* JADX INFO: renamed from: k0.c$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {
            public /* synthetic */ a(AbstractC6226h abstractC6226h) {
                this();
            }

            private a() {
            }
        }

        public c(Set set, b bVar, Map map) {
            AbstractC6232n.m31003e(set, "flags");
            AbstractC6232n.m31003e(map, "allowedViolations");
            this.f28718a = set;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put((String) entry.getKey(), (Set) entry.getValue());
            }
            this.f28719b = linkedHashMap;
        }

        /* JADX INFO: renamed from: a */
        public final Set m31863a() {
            return this.f28718a;
        }

        /* JADX INFO: renamed from: b */
        public final b m31864b() {
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final Map m31865c() {
            return this.f28719b;
        }
    }

    private C6508c() {
    }

    /* JADX INFO: renamed from: b */
    private final c m31851b(ComponentCallbacksC3594i componentCallbacksC3594i) {
        while (componentCallbacksC3594i != null) {
            if (componentCallbacksC3594i.m17216j0()) {
                AbstractC3602q abstractC3602qM17181Q = componentCallbacksC3594i.m17181Q();
                AbstractC6232n.m31002d(abstractC3602qM17181Q, "declaringFragment.parentFragmentManager");
                if (abstractC3602qM17181Q.m17355A0() != null) {
                    c cVarM17355A0 = abstractC3602qM17181Q.m17355A0();
                    AbstractC6232n.m31000b(cVarM17355A0);
                    return cVarM17355A0;
                }
            }
            componentCallbacksC3594i = componentCallbacksC3594i.m17178P();
        }
        return f28705b;
    }

    /* JADX INFO: renamed from: c */
    private final void m31852c(c cVar, final AbstractC6512g abstractC6512g) {
        ComponentCallbacksC3594i componentCallbacksC3594iM31866a = abstractC6512g.m31866a();
        final String name = componentCallbacksC3594iM31866a.getClass().getName();
        if (cVar.m31863a().contains(a.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in " + name, abstractC6512g);
        }
        cVar.m31864b();
        if (cVar.m31863a().contains(a.PENALTY_DEATH)) {
            m31860k(componentCallbacksC3594iM31866a, new Runnable() { // from class: k0.b
                @Override // java.lang.Runnable
                public final void run() {
                    C6508c.m31853d(name, abstractC6512g);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m31853d(String str, AbstractC6512g abstractC6512g) {
        AbstractC6232n.m31003e(abstractC6512g, "$violation");
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, abstractC6512g);
        throw abstractC6512g;
    }

    /* JADX INFO: renamed from: e */
    private final void m31854e(AbstractC6512g abstractC6512g) {
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "StrictMode violation in " + abstractC6512g.m31866a().getClass().getName(), abstractC6512g);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m31855f(ComponentCallbacksC3594i componentCallbacksC3594i, String str) {
        AbstractC6232n.m31003e(componentCallbacksC3594i, "fragment");
        AbstractC6232n.m31003e(str, "previousFragmentId");
        C6506a c6506a = new C6506a(componentCallbacksC3594i, str);
        C6508c c6508c = f28704a;
        c6508c.m31854e(c6506a);
        c cVarM31851b = c6508c.m31851b(componentCallbacksC3594i);
        if (cVarM31851b.m31863a().contains(a.DETECT_FRAGMENT_REUSE) && c6508c.m31861l(cVarM31851b, componentCallbacksC3594i.getClass(), c6506a.getClass())) {
            c6508c.m31852c(cVarM31851b, c6506a);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m31856g(ComponentCallbacksC3594i componentCallbacksC3594i, ViewGroup viewGroup) {
        AbstractC6232n.m31003e(componentCallbacksC3594i, "fragment");
        C6509d c6509d = new C6509d(componentCallbacksC3594i, viewGroup);
        C6508c c6508c = f28704a;
        c6508c.m31854e(c6509d);
        c cVarM31851b = c6508c.m31851b(componentCallbacksC3594i);
        if (cVarM31851b.m31863a().contains(a.DETECT_FRAGMENT_TAG_USAGE) && c6508c.m31861l(cVarM31851b, componentCallbacksC3594i.getClass(), c6509d.getClass())) {
            c6508c.m31852c(cVarM31851b, c6509d);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m31857h(ComponentCallbacksC3594i componentCallbacksC3594i) {
        AbstractC6232n.m31003e(componentCallbacksC3594i, "fragment");
        C6510e c6510e = new C6510e(componentCallbacksC3594i);
        C6508c c6508c = f28704a;
        c6508c.m31854e(c6510e);
        c cVarM31851b = c6508c.m31851b(componentCallbacksC3594i);
        if (cVarM31851b.m31863a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && c6508c.m31861l(cVarM31851b, componentCallbacksC3594i.getClass(), c6510e.getClass())) {
            c6508c.m31852c(cVarM31851b, c6510e);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m31858i(ComponentCallbacksC3594i componentCallbacksC3594i, ViewGroup viewGroup) {
        AbstractC6232n.m31003e(componentCallbacksC3594i, "fragment");
        AbstractC6232n.m31003e(viewGroup, "container");
        C6513h c6513h = new C6513h(componentCallbacksC3594i, viewGroup);
        C6508c c6508c = f28704a;
        c6508c.m31854e(c6513h);
        c cVarM31851b = c6508c.m31851b(componentCallbacksC3594i);
        if (cVarM31851b.m31863a().contains(a.DETECT_WRONG_FRAGMENT_CONTAINER) && c6508c.m31861l(cVarM31851b, componentCallbacksC3594i.getClass(), c6513h.getClass())) {
            c6508c.m31852c(cVarM31851b, c6513h);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m31859j(ComponentCallbacksC3594i componentCallbacksC3594i, ComponentCallbacksC3594i componentCallbacksC3594i2, int i8) {
        AbstractC6232n.m31003e(componentCallbacksC3594i, "fragment");
        AbstractC6232n.m31003e(componentCallbacksC3594i2, "expectedParentFragment");
        C6514i c6514i = new C6514i(componentCallbacksC3594i, componentCallbacksC3594i2, i8);
        C6508c c6508c = f28704a;
        c6508c.m31854e(c6514i);
        c cVarM31851b = c6508c.m31851b(componentCallbacksC3594i);
        if (cVarM31851b.m31863a().contains(a.DETECT_WRONG_NESTED_HIERARCHY) && c6508c.m31861l(cVarM31851b, componentCallbacksC3594i.getClass(), c6514i.getClass())) {
            c6508c.m31852c(cVarM31851b, c6514i);
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m31860k(ComponentCallbacksC3594i componentCallbacksC3594i, Runnable runnable) {
        if (!componentCallbacksC3594i.m17216j0()) {
            runnable.run();
            return;
        }
        Handler handlerM17300v = componentCallbacksC3594i.m17181Q().m17425u0().m17300v();
        AbstractC6232n.m31002d(handlerM17300v, "fragment.parentFragmentManager.host.handler");
        if (AbstractC6232n.m30999a(handlerM17300v.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handlerM17300v.post(runnable);
        }
    }

    /* JADX INFO: renamed from: l */
    private final boolean m31861l(c cVar, Class cls, Class cls2) {
        Set set = (Set) cVar.m31865c().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (AbstractC6232n.m30999a(cls2.getSuperclass(), AbstractC6512g.class) || !AbstractC2370p.m11059G(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}
