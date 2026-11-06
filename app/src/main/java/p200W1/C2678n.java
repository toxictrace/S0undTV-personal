package p200W1;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p227Z1.InterfaceC3041b;
import p237a2.InterfaceC3145d;
import p259c2.C4326a;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: W1.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2678n {

    /* JADX INFO: renamed from: e */
    public static final b f11245e = new b(null);

    /* JADX INFO: renamed from: a */
    public final String f11246a;

    /* JADX INFO: renamed from: b */
    public final Map f11247b;

    /* JADX INFO: renamed from: c */
    public final Set f11248c;

    /* JADX INFO: renamed from: d */
    public final Set f11249d;

    /* JADX INFO: renamed from: W1.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: h */
        public static final C8066a f11250h = new C8066a(null);

        /* JADX INFO: renamed from: a */
        public final String f11251a;

        /* JADX INFO: renamed from: b */
        public final String f11252b;

        /* JADX INFO: renamed from: c */
        public final boolean f11253c;

        /* JADX INFO: renamed from: d */
        public final int f11254d;

        /* JADX INFO: renamed from: e */
        public final String f11255e;

        /* JADX INFO: renamed from: f */
        public final int f11256f;

        /* JADX INFO: renamed from: g */
        public final int f11257g;

        /* JADX INFO: renamed from: W1.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8066a {
            public /* synthetic */ C8066a(AbstractC6226h abstractC6226h) {
                this();
            }

            private C8066a() {
            }
        }

        public a(String str, String str2, boolean z8, int i8, String str3, int i9) {
            AbstractC6232n.m31003e(str, "name");
            AbstractC6232n.m31003e(str2, "type");
            this.f11251a = str;
            this.f11252b = str2;
            this.f11253c = z8;
            this.f11254d = i8;
            this.f11255e = str3;
            this.f11256f = i9;
            this.f11257g = AbstractC2677m.m12620a(str2);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m12629a() {
            return this.f11254d > 0;
        }

        public boolean equals(Object obj) {
            return AbstractC2679o.m12634c(this, obj);
        }

        public int hashCode() {
            return AbstractC2679o.m12639h(this);
        }

        public String toString() {
            return AbstractC2679o.m12645n(this);
        }
    }

    /* JADX INFO: renamed from: W1.n$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2678n m12630a(InterfaceC3041b interfaceC3041b, String str) {
            AbstractC6232n.m31003e(interfaceC3041b, "connection");
            AbstractC6232n.m31003e(str, "tableName");
            return AbstractC2677m.m12626g(interfaceC3041b, str);
        }

        /* JADX INFO: renamed from: b */
        public final C2678n m12631b(InterfaceC3145d interfaceC3145d, String str) {
            AbstractC6232n.m31003e(interfaceC3145d, "database");
            AbstractC6232n.m31003e(str, "tableName");
            return m12630a(new C4326a(interfaceC3145d), str);
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: W1.n$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final String f11258a;

        /* JADX INFO: renamed from: b */
        public final String f11259b;

        /* JADX INFO: renamed from: c */
        public final String f11260c;

        /* JADX INFO: renamed from: d */
        public final List f11261d;

        /* JADX INFO: renamed from: e */
        public final List f11262e;

        public c(String str, String str2, String str3, List list, List list2) {
            AbstractC6232n.m31003e(str, "referenceTable");
            AbstractC6232n.m31003e(str2, "onDelete");
            AbstractC6232n.m31003e(str3, "onUpdate");
            AbstractC6232n.m31003e(list, "columnNames");
            AbstractC6232n.m31003e(list2, "referenceColumnNames");
            this.f11258a = str;
            this.f11259b = str2;
            this.f11260c = str3;
            this.f11261d = list;
            this.f11262e = list2;
        }

        public boolean equals(Object obj) {
            return AbstractC2679o.m12635d(this, obj);
        }

        public int hashCode() {
            return AbstractC2679o.m12640i(this);
        }

        public String toString() {
            return AbstractC2679o.m12646o(this);
        }
    }

    /* JADX INFO: renamed from: W1.n$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d {

        /* JADX INFO: renamed from: e */
        public static final a f11263e = new a(null);

        /* JADX INFO: renamed from: a */
        public final String f11264a;

        /* JADX INFO: renamed from: b */
        public final boolean f11265b;

        /* JADX INFO: renamed from: c */
        public final List f11266c;

        /* JADX INFO: renamed from: d */
        public List f11267d;

        /* JADX INFO: renamed from: W1.n$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {
            public /* synthetic */ a(AbstractC6226h abstractC6226h) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
        public d(String str, boolean z8, List list, List list2) {
            AbstractC6232n.m31003e(str, "name");
            AbstractC6232n.m31003e(list, "columns");
            AbstractC6232n.m31003e(list2, "orders");
            this.f11264a = str;
            this.f11265b = z8;
            this.f11266c = list;
            this.f11267d = list2;
            if (list2.isEmpty()) {
                int size = list.size();
                list2 = new ArrayList(size);
                for (int i8 = 0; i8 < size; i8++) {
                    list2.add("ASC");
                }
            }
            this.f11267d = list2;
        }

        public boolean equals(Object obj) {
            return AbstractC2679o.m12636e(this, obj);
        }

        public int hashCode() {
            return AbstractC2679o.m12641j(this);
        }

        public String toString() {
            return AbstractC2679o.m12647p(this);
        }
    }

    public C2678n(String str, Map map, Set set, Set set2) {
        AbstractC6232n.m31003e(str, "name");
        AbstractC6232n.m31003e(map, "columns");
        AbstractC6232n.m31003e(set, "foreignKeys");
        this.f11246a = str;
        this.f11247b = map;
        this.f11248c = set;
        this.f11249d = set2;
    }

    /* JADX INFO: renamed from: a */
    public static final C2678n m12627a(InterfaceC3041b interfaceC3041b, String str) {
        return f11245e.m12630a(interfaceC3041b, str);
    }

    /* JADX INFO: renamed from: b */
    public static final C2678n m12628b(InterfaceC3145d interfaceC3145d, String str) {
        return f11245e.m12631b(interfaceC3145d, str);
    }

    public boolean equals(Object obj) {
        return AbstractC2679o.m12637f(this, obj);
    }

    public int hashCode() {
        return AbstractC2679o.m12642k(this);
    }

    public String toString() {
        return AbstractC2679o.m12648q(this);
    }
}
