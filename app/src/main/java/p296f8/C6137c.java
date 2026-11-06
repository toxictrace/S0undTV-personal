package p296f8;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.ThreadMode;
import p306g8.AbstractC6246b;

/* JADX INFO: renamed from: f8.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C6137c {

    /* JADX INFO: renamed from: s */
    static volatile C6137c f27295s;

    /* JADX INFO: renamed from: t */
    private static final C6138d f27296t = new C6138d();

    /* JADX INFO: renamed from: u */
    private static final Map f27297u = new HashMap();

    /* JADX INFO: renamed from: a */
    private final Map f27298a;

    /* JADX INFO: renamed from: b */
    private final Map f27299b;

    /* JADX INFO: renamed from: c */
    private final Map f27300c;

    /* JADX INFO: renamed from: d */
    private final ThreadLocal f27301d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC6142h f27302e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC6146l f27303f;

    /* JADX INFO: renamed from: g */
    private final RunnableC6136b f27304g;

    /* JADX INFO: renamed from: h */
    private final RunnableC6135a f27305h;

    /* JADX INFO: renamed from: i */
    private final C6150p f27306i;

    /* JADX INFO: renamed from: j */
    private final ExecutorService f27307j;

    /* JADX INFO: renamed from: k */
    private final boolean f27308k;

    /* JADX INFO: renamed from: l */
    private final boolean f27309l;

    /* JADX INFO: renamed from: m */
    private final boolean f27310m;

    /* JADX INFO: renamed from: n */
    private final boolean f27311n;

    /* JADX INFO: renamed from: o */
    private final boolean f27312o;

    /* JADX INFO: renamed from: p */
    private final boolean f27313p;

    /* JADX INFO: renamed from: q */
    private final int f27314q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC6141g f27315r;

    /* JADX INFO: renamed from: f8.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c initialValue() {
            return new c();
        }
    }

    /* JADX INFO: renamed from: f8.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f27317a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f27317a = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27317a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27317a[ThreadMode.MAIN_ORDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f27317a[ThreadMode.BACKGROUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f27317a[ThreadMode.ASYNC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: f8.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c {

        /* JADX INFO: renamed from: a */
        final List f27318a = new ArrayList();

        /* JADX INFO: renamed from: b */
        boolean f27319b;

        /* JADX INFO: renamed from: c */
        boolean f27320c;

        /* JADX INFO: renamed from: d */
        C6151q f27321d;

        /* JADX INFO: renamed from: e */
        Object f27322e;

        /* JADX INFO: renamed from: f */
        boolean f27323f;

        c() {
        }
    }

    public C6137c() {
        this(f27296t);
    }

    /* JADX INFO: renamed from: a */
    static void m30715a(List list, Class[] clsArr) {
        for (Class cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                m30715a(list, cls.getInterfaces());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m30716b(C6151q c6151q, Object obj) {
        if (obj != null) {
            m30723o(c6151q, obj, m30719i());
        }
    }

    /* JADX INFO: renamed from: c */
    public static C6137c m30717c() {
        C6137c c6137c;
        C6137c c6137c2 = f27295s;
        if (c6137c2 != null) {
            return c6137c2;
        }
        synchronized (C6137c.class) {
            try {
                c6137c = f27295s;
                if (c6137c == null) {
                    c6137c = new C6137c();
                    f27295s = c6137c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c6137c;
    }

    /* JADX INFO: renamed from: f */
    private void m30718f(C6151q c6151q, Object obj, Throwable th) {
        if (!(obj instanceof C6148n)) {
            if (this.f27308k) {
                throw new C6139e("Invoking subscriber failed", th);
            }
            if (this.f27309l) {
                this.f27315r.mo30739b(Level.SEVERE, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + c6151q.f27371a.getClass(), th);
            }
            if (this.f27311n) {
                m30730k(new C6148n(this, th, obj, c6151q.f27371a));
                return;
            }
            return;
        }
        if (this.f27309l) {
            InterfaceC6141g interfaceC6141g = this.f27315r;
            Level level = Level.SEVERE;
            interfaceC6141g.mo30739b(level, "SubscriberExceptionEvent subscriber " + c6151q.f27371a.getClass() + " threw an exception", th);
            C6148n c6148n = (C6148n) obj;
            this.f27315r.mo30739b(level, "Initial event " + c6148n.f27351c + " caused exception in " + c6148n.f27352d, c6148n.f27350b);
        }
    }

    /* JADX INFO: renamed from: i */
    private boolean m30719i() {
        InterfaceC6142h interfaceC6142h = this.f27302e;
        return interfaceC6142h == null || interfaceC6142h.mo30742b();
    }

    /* JADX INFO: renamed from: j */
    private static List m30720j(Class cls) {
        List arrayList;
        Map map = f27297u;
        synchronized (map) {
            try {
                arrayList = (List) map.get(cls);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    for (Class superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                        arrayList.add(superclass);
                        m30715a(arrayList, superclass.getInterfaces());
                    }
                    f27297u.put(cls, arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    private void m30721l(Object obj, c cVar) {
        boolean zM30722m;
        Class<?> cls = obj.getClass();
        if (this.f27313p) {
            List listM30720j = m30720j(cls);
            int size = listM30720j.size();
            zM30722m = false;
            for (int i8 = 0; i8 < size; i8++) {
                zM30722m |= m30722m(obj, cVar, (Class) listM30720j.get(i8));
            }
        } else {
            zM30722m = m30722m(obj, cVar, cls);
        }
        if (zM30722m) {
            return;
        }
        if (this.f27310m) {
            this.f27315r.mo30738a(Level.FINE, "No subscribers registered for event " + cls);
        }
        if (!this.f27312o || cls == C6143i.class || cls == C6148n.class) {
            return;
        }
        m30730k(new C6143i(this, obj));
    }

    /* JADX INFO: renamed from: m */
    private boolean m30722m(Object obj, c cVar, Class cls) {
        CopyOnWriteArrayList<C6151q> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.f27298a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (C6151q c6151q : copyOnWriteArrayList) {
            cVar.f27322e = obj;
            cVar.f27321d = c6151q;
            try {
                m30723o(c6151q, obj, cVar.f27320c);
                boolean z8 = cVar.f27323f;
                cVar.f27322e = null;
                cVar.f27321d = null;
                cVar.f27323f = false;
                if (z8) {
                    return true;
                }
            } catch (Throwable th) {
                cVar.f27322e = null;
                cVar.f27321d = null;
                cVar.f27323f = false;
                throw th;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    private void m30723o(C6151q c6151q, Object obj, boolean z8) {
        int i8 = b.f27317a[c6151q.f27372b.f27354b.ordinal()];
        if (i8 == 1) {
            m30729h(c6151q, obj);
            return;
        }
        if (i8 == 2) {
            if (z8) {
                m30729h(c6151q, obj);
                return;
            } else {
                this.f27303f.mo30714a(c6151q, obj);
                return;
            }
        }
        if (i8 == 3) {
            InterfaceC6146l interfaceC6146l = this.f27303f;
            if (interfaceC6146l != null) {
                interfaceC6146l.mo30714a(c6151q, obj);
                return;
            } else {
                m30729h(c6151q, obj);
                return;
            }
        }
        if (i8 == 4) {
            if (z8) {
                this.f27304g.mo30714a(c6151q, obj);
                return;
            } else {
                m30729h(c6151q, obj);
                return;
            }
        }
        if (i8 == 5) {
            this.f27305h.mo30714a(c6151q, obj);
            return;
        }
        throw new IllegalStateException("Unknown thread mode: " + c6151q.f27372b.f27354b);
    }

    /* JADX INFO: renamed from: r */
    private void m30724r(Object obj, C6149o c6149o) {
        Class cls = c6149o.f27355c;
        C6151q c6151q = new C6151q(obj, c6149o);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f27298a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            this.f27298a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(c6151q)) {
            throw new C6139e("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i8 = 0; i8 <= size; i8++) {
            if (i8 == size || c6149o.f27356d > ((C6151q) copyOnWriteArrayList.get(i8)).f27372b.f27356d) {
                copyOnWriteArrayList.add(i8, c6151q);
                break;
            }
        }
        List arrayList = (List) this.f27299b.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f27299b.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (c6149o.f27357e) {
            if (!this.f27313p) {
                m30716b(c6151q, this.f27300c.get(cls));
                return;
            }
            for (Map.Entry entry : this.f27300c.entrySet()) {
                if (cls.isAssignableFrom((Class) entry.getKey())) {
                    m30716b(c6151q, entry.getValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m30725t(Object obj, Class cls) {
        List list = (List) this.f27298a.get(cls);
        if (list != null) {
            int size = list.size();
            int i8 = 0;
            while (i8 < size) {
                C6151q c6151q = (C6151q) list.get(i8);
                if (c6151q.f27371a == obj) {
                    c6151q.f27373c = false;
                    list.remove(i8);
                    i8--;
                    size--;
                }
                i8++;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    ExecutorService m30726d() {
        return this.f27307j;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC6141g m30727e() {
        return this.f27315r;
    }

    /* JADX INFO: renamed from: g */
    void m30728g(C6144j c6144j) {
        Object obj = c6144j.f27344a;
        C6151q c6151q = c6144j.f27345b;
        C6144j.m30744b(c6144j);
        if (c6151q.f27373c) {
            m30729h(c6151q, obj);
        }
    }

    /* JADX INFO: renamed from: h */
    void m30729h(C6151q c6151q, Object obj) {
        try {
            c6151q.f27372b.f27353a.invoke(c6151q.f27371a, obj);
        } catch (IllegalAccessException e9) {
            throw new IllegalStateException("Unexpected exception", e9);
        } catch (InvocationTargetException e10) {
            m30718f(c6151q, obj, e10.getCause());
        }
    }

    /* JADX INFO: renamed from: k */
    public void m30730k(Object obj) {
        c cVar = (c) this.f27301d.get();
        List list = cVar.f27318a;
        list.add(obj);
        if (cVar.f27319b) {
            return;
        }
        cVar.f27320c = m30719i();
        cVar.f27319b = true;
        if (cVar.f27323f) {
            throw new C6139e("Internal error. Abort state was not reset");
        }
        while (!list.isEmpty()) {
            try {
                m30721l(list.remove(0), cVar);
            } catch (Throwable th) {
                cVar.f27319b = false;
                cVar.f27320c = false;
                throw th;
            }
        }
        cVar.f27319b = false;
        cVar.f27320c = false;
    }

    /* JADX INFO: renamed from: n */
    public void m30731n(Object obj) {
        synchronized (this.f27300c) {
            this.f27300c.put(obj.getClass(), obj);
        }
        m30730k(obj);
    }

    /* JADX INFO: renamed from: p */
    public void m30732p(Object obj) {
        if (AbstractC6246b.m31021c() && !AbstractC6246b.m31019a()) {
            throw new RuntimeException("It looks like you are using EventBus on Android, make sure to add the \"eventbus\" Android library to your dependencies.");
        }
        List listM30755a = this.f27306i.m30755a(obj.getClass());
        synchronized (this) {
            try {
                Iterator it = listM30755a.iterator();
                while (it.hasNext()) {
                    m30724r(obj, (C6149o) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public void m30733q() {
        synchronized (this.f27300c) {
            this.f27300c.clear();
        }
    }

    /* JADX INFO: renamed from: s */
    public synchronized void m30734s(Object obj) {
        try {
            List list = (List) this.f27299b.get(obj);
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    m30725t(obj, (Class) it.next());
                }
                this.f27299b.remove(obj);
            } else {
                this.f27315r.mo30738a(Level.WARNING, "Subscriber to unregister was not registered before: " + obj.getClass());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f27314q + ", eventInheritance=" + this.f27313p + "]";
    }

    C6137c(C6138d c6138d) {
        this.f27301d = new a();
        this.f27315r = c6138d.m30736a();
        this.f27298a = new HashMap();
        this.f27299b = new HashMap();
        this.f27300c = new ConcurrentHashMap();
        InterfaceC6142h interfaceC6142hM30737b = c6138d.m30737b();
        this.f27302e = interfaceC6142hM30737b;
        this.f27303f = interfaceC6142hM30737b != null ? interfaceC6142hM30737b.mo30741a(this) : null;
        this.f27304g = new RunnableC6136b(this);
        this.f27305h = new RunnableC6135a(this);
        List list = c6138d.f27334j;
        this.f27314q = list != null ? list.size() : 0;
        this.f27306i = new C6150p(c6138d.f27334j, c6138d.f27332h, c6138d.f27331g);
        this.f27309l = c6138d.f27325a;
        this.f27310m = c6138d.f27326b;
        this.f27311n = c6138d.f27327c;
        this.f27312o = c6138d.f27328d;
        this.f27308k = c6138d.f27329e;
        this.f27313p = c6138d.f27330f;
        this.f27307j = c6138d.f27333i;
    }
}
