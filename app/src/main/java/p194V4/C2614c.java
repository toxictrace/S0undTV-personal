package p194V4;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: V4.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2614c {

    /* JADX INFO: renamed from: a */
    private final String f11069a;

    /* JADX INFO: renamed from: b */
    private final Set f11070b;

    /* JADX INFO: renamed from: c */
    private final Set f11071c;

    /* JADX INFO: renamed from: d */
    private final int f11072d;

    /* JADX INFO: renamed from: e */
    private final int f11073e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC2619h f11074f;

    /* JADX INFO: renamed from: g */
    private final Set f11075g;

    /* JADX INFO: renamed from: c */
    public static b m12325c(C2610F c2610f) {
        return new b(c2610f, new C2610F[0]);
    }

    /* JADX INFO: renamed from: d */
    public static b m12326d(C2610F c2610f, C2610F... c2610fArr) {
        return new b(c2610f, c2610fArr);
    }

    /* JADX INFO: renamed from: e */
    public static b m12327e(Class cls) {
        return new b(cls, new Class[0]);
    }

    /* JADX INFO: renamed from: f */
    public static b m12328f(Class cls, Class... clsArr) {
        return new b(cls, clsArr);
    }

    /* JADX INFO: renamed from: l */
    public static C2614c m12329l(final Object obj, Class cls) {
        return m12330m(cls).m12348e(new InterfaceC2619h() { // from class: V4.a
            @Override // p194V4.InterfaceC2619h
            /* JADX INFO: renamed from: a */
            public final Object mo74a(InterfaceC2616e interfaceC2616e) {
                return C2614c.m12324b(obj, interfaceC2616e);
            }
        }).m12346c();
    }

    /* JADX INFO: renamed from: m */
    public static b m12330m(Class cls) {
        return m12327e(cls).m12342f();
    }

    /* JADX INFO: renamed from: q */
    public static C2614c m12331q(final Object obj, Class cls, Class... clsArr) {
        return m12328f(cls, clsArr).m12348e(new InterfaceC2619h() { // from class: V4.b
            @Override // p194V4.InterfaceC2619h
            /* JADX INFO: renamed from: a */
            public final Object mo74a(InterfaceC2616e interfaceC2616e) {
                return C2614c.m12323a(obj, interfaceC2616e);
            }
        }).m12346c();
    }

    /* JADX INFO: renamed from: g */
    public Set m12332g() {
        return this.f11071c;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC2619h m12333h() {
        return this.f11074f;
    }

    /* JADX INFO: renamed from: i */
    public String m12334i() {
        return this.f11069a;
    }

    /* JADX INFO: renamed from: j */
    public Set m12335j() {
        return this.f11070b;
    }

    /* JADX INFO: renamed from: k */
    public Set m12336k() {
        return this.f11075g;
    }

    /* JADX INFO: renamed from: n */
    public boolean m12337n() {
        return this.f11072d == 1;
    }

    /* JADX INFO: renamed from: o */
    public boolean m12338o() {
        return this.f11072d == 2;
    }

    /* JADX INFO: renamed from: p */
    public boolean m12339p() {
        return this.f11073e == 0;
    }

    /* JADX INFO: renamed from: r */
    public C2614c m12340r(InterfaceC2619h interfaceC2619h) {
        return new C2614c(this.f11069a, this.f11070b, this.f11071c, this.f11072d, this.f11073e, interfaceC2619h, this.f11075g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f11070b.toArray()) + ">{" + this.f11072d + ", type=" + this.f11073e + ", deps=" + Arrays.toString(this.f11071c.toArray()) + "}";
    }

    /* JADX INFO: renamed from: V4.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private String f11076a;

        /* JADX INFO: renamed from: b */
        private final Set f11077b;

        /* JADX INFO: renamed from: c */
        private final Set f11078c;

        /* JADX INFO: renamed from: d */
        private int f11079d;

        /* JADX INFO: renamed from: e */
        private int f11080e;

        /* JADX INFO: renamed from: f */
        private InterfaceC2619h f11081f;

        /* JADX INFO: renamed from: g */
        private final Set f11082g;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public b m12342f() {
            this.f11080e = 1;
            return this;
        }

        /* JADX INFO: renamed from: h */
        private b m12343h(int i8) {
            AbstractC2609E.m12311d(this.f11079d == 0, "Instantiation type has already been set.");
            this.f11079d = i8;
            return this;
        }

        /* JADX INFO: renamed from: i */
        private void m12344i(C2610F c2610f) {
            AbstractC2609E.m12308a(!this.f11077b.contains(c2610f), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        /* JADX INFO: renamed from: b */
        public b m12345b(C2629r c2629r) {
            AbstractC2609E.m12310c(c2629r, "Null dependency");
            m12344i(c2629r.m12400c());
            this.f11078c.add(c2629r);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public C2614c m12346c() {
            AbstractC2609E.m12311d(this.f11081f != null, "Missing required property: factory.");
            return new C2614c(this.f11076a, new HashSet(this.f11077b), new HashSet(this.f11078c), this.f11079d, this.f11080e, this.f11081f, this.f11082g);
        }

        /* JADX INFO: renamed from: d */
        public b m12347d() {
            return m12343h(2);
        }

        /* JADX INFO: renamed from: e */
        public b m12348e(InterfaceC2619h interfaceC2619h) {
            this.f11081f = (InterfaceC2619h) AbstractC2609E.m12310c(interfaceC2619h, "Null factory");
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m12349g(String str) {
            this.f11076a = str;
            return this;
        }

        private b(Class cls, Class... clsArr) {
            this.f11076a = null;
            HashSet hashSet = new HashSet();
            this.f11077b = hashSet;
            this.f11078c = new HashSet();
            this.f11079d = 0;
            this.f11080e = 0;
            this.f11082g = new HashSet();
            AbstractC2609E.m12310c(cls, "Null interface");
            hashSet.add(C2610F.m12313b(cls));
            for (Class cls2 : clsArr) {
                AbstractC2609E.m12310c(cls2, "Null interface");
                this.f11077b.add(C2610F.m12313b(cls2));
            }
        }

        private b(C2610F c2610f, C2610F... c2610fArr) {
            this.f11076a = null;
            HashSet hashSet = new HashSet();
            this.f11077b = hashSet;
            this.f11078c = new HashSet();
            this.f11079d = 0;
            this.f11080e = 0;
            this.f11082g = new HashSet();
            AbstractC2609E.m12310c(c2610f, "Null interface");
            hashSet.add(c2610f);
            for (C2610F c2610f2 : c2610fArr) {
                AbstractC2609E.m12310c(c2610f2, "Null interface");
            }
            Collections.addAll(this.f11077b, c2610fArr);
        }
    }

    private C2614c(String str, Set set, Set set2, int i8, int i9, InterfaceC2619h interfaceC2619h, Set set3) {
        this.f11069a = str;
        this.f11070b = Collections.unmodifiableSet(set);
        this.f11071c = Collections.unmodifiableSet(set2);
        this.f11072d = i8;
        this.f11073e = i9;
        this.f11074f = interfaceC2619h;
        this.f11075g = Collections.unmodifiableSet(set3);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m12323a(Object obj, InterfaceC2616e interfaceC2616e) {
        return obj;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m12324b(Object obj, InterfaceC2616e interfaceC2616e) {
        return obj;
    }
}
