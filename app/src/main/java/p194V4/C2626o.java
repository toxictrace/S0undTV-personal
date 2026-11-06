package p194V4;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p118N0.AbstractC1725j;
import p368n5.InterfaceC6733a;
import p414s5.InterfaceC7248c;
import p414s5.InterfaceC7249d;
import p432u5.InterfaceC7432a;
import p432u5.InterfaceC7433b;

/* JADX INFO: renamed from: V4.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2626o implements InterfaceC2616e, InterfaceC6733a {

    /* JADX INFO: renamed from: i */
    private static final InterfaceC7433b f11094i = new InterfaceC7433b() { // from class: V4.k
        @Override // p432u5.InterfaceC7433b
        public final Object get() {
            return Collections.EMPTY_SET;
        }
    };

    /* JADX INFO: renamed from: a */
    private final Map f11095a;

    /* JADX INFO: renamed from: b */
    private final Map f11096b;

    /* JADX INFO: renamed from: c */
    private final Map f11097c;

    /* JADX INFO: renamed from: d */
    private final List f11098d;

    /* JADX INFO: renamed from: e */
    private Set f11099e;

    /* JADX INFO: renamed from: f */
    private final C2633v f11100f;

    /* JADX INFO: renamed from: g */
    private final AtomicReference f11101g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC2621j f11102h;

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Object m12363j(C2626o c2626o, C2614c c2614c) {
        c2626o.getClass();
        return c2614c.m12333h().mo74a(new C2611G(c2614c, c2626o));
    }

    /* JADX INFO: renamed from: m */
    public static b m12366m(Executor executor) {
        return new b(executor);
    }

    /* JADX INFO: renamed from: n */
    private void m12367n(List list) {
        int i8;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.f11098d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((InterfaceC7433b) it.next()).get();
                    if (componentRegistrar != null) {
                        list.addAll(this.f11102h.mo5703a(componentRegistrar));
                        it.remove();
                    }
                } catch (C2634w e9) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e9);
                }
            }
            Iterator it2 = list.iterator();
            while (true) {
                i8 = 0;
                if (!it2.hasNext()) {
                    break;
                }
                Object[] array = ((C2614c) it2.next()).m12335j().toArray();
                int length = array.length;
                while (i8 < length) {
                    Object obj = array[i8];
                    if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (this.f11099e.contains(obj.toString())) {
                            it2.remove();
                            break;
                        }
                        this.f11099e.add(obj.toString());
                    }
                    i8++;
                }
            }
            if (this.f11095a.isEmpty()) {
                AbstractC2628q.m12381a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f11095a.keySet());
                arrayList2.addAll(list);
                AbstractC2628q.m12381a(arrayList2);
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                final C2614c c2614c = (C2614c) it3.next();
                this.f11095a.put(c2614c, new C2635x(new InterfaceC7433b() { // from class: V4.l
                    @Override // p432u5.InterfaceC7433b
                    public final Object get() {
                        return C2626o.m12363j(this.f11088a, c2614c);
                    }
                }));
            }
            arrayList.addAll(m12372t(list));
            arrayList.addAll(m12373u());
            m12371s();
        }
        int size = arrayList.size();
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            ((Runnable) obj2).run();
        }
        m12370r();
    }

    /* JADX INFO: renamed from: o */
    private void m12368o(Map map, boolean z8) {
        for (Map.Entry entry : map.entrySet()) {
            C2614c c2614c = (C2614c) entry.getKey();
            InterfaceC7433b interfaceC7433b = (InterfaceC7433b) entry.getValue();
            if (c2614c.m12337n() || (c2614c.m12338o() && z8)) {
                interfaceC7433b.get();
            }
        }
        this.f11100f.m12408c();
    }

    /* JADX INFO: renamed from: q */
    private static List m12369q(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: r */
    private void m12370r() {
        Boolean bool = (Boolean) this.f11101g.get();
        if (bool != null) {
            m12368o(this.f11095a, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: s */
    private void m12371s() {
        for (C2614c c2614c : this.f11095a.keySet()) {
            for (C2629r c2629r : c2614c.m12332g()) {
                if (c2629r.m12404g() && !this.f11097c.containsKey(c2629r.m12400c())) {
                    this.f11097c.put(c2629r.m12400c(), C2636y.m12410b(Collections.EMPTY_SET));
                } else if (this.f11096b.containsKey(c2629r.m12400c())) {
                    continue;
                } else {
                    if (c2629r.m12403f()) {
                        throw new C2637z(String.format("Unsatisfied dependency for component %s: %s", c2614c, c2629r.m12400c()));
                    }
                    if (!c2629r.m12404g()) {
                        this.f11096b.put(c2629r.m12400c(), C2608D.m12304e());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private List m12372t(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2614c c2614c = (C2614c) it.next();
            if (c2614c.m12339p()) {
                final InterfaceC7433b interfaceC7433b = (InterfaceC7433b) this.f11095a.get(c2614c);
                for (C2610F c2610f : c2614c.m12335j()) {
                    if (this.f11096b.containsKey(c2610f)) {
                        final C2608D c2608d = (C2608D) ((InterfaceC7433b) this.f11096b.get(c2610f));
                        arrayList.add(new Runnable() { // from class: V4.m
                            @Override // java.lang.Runnable
                            public final void run() {
                                c2608d.m12307g(interfaceC7433b);
                            }
                        });
                    } else {
                        this.f11096b.put(c2610f, interfaceC7433b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: u */
    private List m12373u() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f11095a.entrySet()) {
            C2614c c2614c = (C2614c) entry.getKey();
            if (!c2614c.m12339p()) {
                InterfaceC7433b interfaceC7433b = (InterfaceC7433b) entry.getValue();
                for (C2610F c2610f : c2614c.m12335j()) {
                    if (!map.containsKey(c2610f)) {
                        map.put(c2610f, new HashSet());
                    }
                    ((Set) map.get(c2610f)).add(interfaceC7433b);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.f11097c.containsKey(entry2.getKey())) {
                final C2636y c2636y = (C2636y) this.f11097c.get(entry2.getKey());
                for (final InterfaceC7433b interfaceC7433b2 : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: V4.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            c2636y.m12412a(interfaceC7433b2);
                        }
                    });
                }
            } else {
                this.f11097c.put((C2610F) entry2.getKey(), C2636y.m12410b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Override // p194V4.InterfaceC2616e
    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object mo12314a(Class cls) {
        return AbstractC2615d.m12351b(this, cls);
    }

    @Override // p194V4.InterfaceC2616e
    /* JADX INFO: renamed from: b */
    public /* synthetic */ Set mo12315b(C2610F c2610f) {
        return AbstractC2615d.m12354e(this, c2610f);
    }

    @Override // p194V4.InterfaceC2616e
    /* JADX INFO: renamed from: c */
    public synchronized InterfaceC7433b mo12316c(C2610F c2610f) {
        AbstractC2609E.m12310c(c2610f, "Null interface requested.");
        return (InterfaceC7433b) this.f11096b.get(c2610f);
    }

    @Override // p194V4.InterfaceC2616e
    /* JADX INFO: renamed from: d */
    public /* synthetic */ InterfaceC7433b mo12317d(Class cls) {
        return AbstractC2615d.m12353d(this, cls);
    }

    @Override // p194V4.InterfaceC2616e
    /* JADX INFO: renamed from: e */
    public InterfaceC7432a mo12318e(C2610F c2610f) {
        InterfaceC7433b interfaceC7433bMo12316c = mo12316c(c2610f);
        if (interfaceC7433bMo12316c == null) {
            return C2608D.m12304e();
        }
        return interfaceC7433bMo12316c instanceof C2608D ? (C2608D) interfaceC7433bMo12316c : C2608D.m12305f(interfaceC7433bMo12316c);
    }

    @Override // p194V4.InterfaceC2616e
    /* JADX INFO: renamed from: f */
    public synchronized InterfaceC7433b mo12319f(C2610F c2610f) {
        C2636y c2636y = (C2636y) this.f11097c.get(c2610f);
        if (c2636y != null) {
            return c2636y;
        }
        return f11094i;
    }

    @Override // p194V4.InterfaceC2616e
    /* JADX INFO: renamed from: g */
    public /* synthetic */ Set mo12320g(Class cls) {
        return AbstractC2615d.m12355f(this, cls);
    }

    @Override // p194V4.InterfaceC2616e
    /* JADX INFO: renamed from: h */
    public /* synthetic */ Object mo12321h(C2610F c2610f) {
        return AbstractC2615d.m12350a(this, c2610f);
    }

    @Override // p194V4.InterfaceC2616e
    /* JADX INFO: renamed from: i */
    public /* synthetic */ InterfaceC7432a mo12322i(Class cls) {
        return AbstractC2615d.m12352c(this, cls);
    }

    /* JADX INFO: renamed from: p */
    public void m12374p(boolean z8) {
        HashMap map;
        if (AbstractC1725j.m8233a(this.f11101g, null, Boolean.valueOf(z8))) {
            synchronized (this) {
                map = new HashMap(this.f11095a);
            }
            m12368o(map, z8);
        }
    }

    private C2626o(Executor executor, Iterable iterable, Collection collection, InterfaceC2621j interfaceC2621j) {
        this.f11095a = new HashMap();
        this.f11096b = new HashMap();
        this.f11097c = new HashMap();
        this.f11099e = new HashSet();
        this.f11101g = new AtomicReference();
        C2633v c2633v = new C2633v(executor);
        this.f11100f = c2633v;
        this.f11102h = interfaceC2621j;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C2614c.m12331q(c2633v, C2633v.class, InterfaceC7249d.class, InterfaceC7248c.class));
        arrayList.add(C2614c.m12331q(this, InterfaceC6733a.class, new Class[0]));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            C2614c c2614c = (C2614c) it.next();
            if (c2614c != null) {
                arrayList.add(c2614c);
            }
        }
        this.f11098d = m12369q(iterable);
        m12367n(arrayList);
    }

    /* JADX INFO: renamed from: V4.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final Executor f11103a;

        /* JADX INFO: renamed from: b */
        private final List f11104b = new ArrayList();

        /* JADX INFO: renamed from: c */
        private final List f11105c = new ArrayList();

        /* JADX INFO: renamed from: d */
        private InterfaceC2621j f11106d = InterfaceC2621j.f11087a;

        b(Executor executor) {
            this.f11103a = executor;
        }

        /* JADX INFO: renamed from: b */
        public b m12376b(C2614c c2614c) {
            this.f11105c.add(c2614c);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m12377c(final ComponentRegistrar componentRegistrar) {
            this.f11104b.add(new InterfaceC7433b() { // from class: V4.p
                @Override // p432u5.InterfaceC7433b
                public final Object get() {
                    return C2626o.b.m12375a(componentRegistrar);
                }
            });
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m12378d(Collection collection) {
            this.f11104b.addAll(collection);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public C2626o m12379e() {
            return new C2626o(this.f11103a, this.f11104b, this.f11105c, this.f11106d);
        }

        /* JADX INFO: renamed from: f */
        public b m12380f(InterfaceC2621j interfaceC2621j) {
            this.f11106d = interfaceC2621j;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ ComponentRegistrar m12375a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }
    }
}
