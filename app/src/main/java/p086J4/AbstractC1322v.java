package p086J4;

import java.io.Serializable;

/* JADX INFO: renamed from: J4.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1322v {

    /* JADX INFO: renamed from: J4.v$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a implements InterfaceC1321u, Serializable {

        /* JADX INFO: renamed from: n */
        private transient Object f5207n = new Object();

        /* JADX INFO: renamed from: o */
        final InterfaceC1321u f5208o;

        /* JADX INFO: renamed from: p */
        volatile transient boolean f5209p;

        /* JADX INFO: renamed from: q */
        transient Object f5210q;

        a(InterfaceC1321u interfaceC1321u) {
            this.f5208o = (InterfaceC1321u) AbstractC1315o.m5662p(interfaceC1321u);
        }

        @Override // p086J4.InterfaceC1321u
        public Object get() {
            if (!this.f5209p) {
                synchronized (this.f5207n) {
                    try {
                        if (!this.f5209p) {
                            Object obj = this.f5208o.get();
                            this.f5210q = obj;
                            this.f5209p = true;
                            return obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return AbstractC1310j.m5636a(this.f5210q);
        }

        public String toString() {
            Object obj;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (this.f5209p) {
                obj = "<supplier that returned " + this.f5210q + ">";
            } else {
                obj = this.f5208o;
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: J4.v$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b implements InterfaceC1321u {

        /* JADX INFO: renamed from: q */
        private static final InterfaceC1321u f5211q = new InterfaceC1321u() { // from class: J4.w
            @Override // p086J4.InterfaceC1321u
            public final Object get() {
                return AbstractC1322v.b.m5701a();
            }
        };

        /* JADX INFO: renamed from: n */
        private final Object f5212n = new Object();

        /* JADX INFO: renamed from: o */
        private volatile InterfaceC1321u f5213o;

        /* JADX INFO: renamed from: p */
        private Object f5214p;

        b(InterfaceC1321u interfaceC1321u) {
            this.f5213o = (InterfaceC1321u) AbstractC1315o.m5662p(interfaceC1321u);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Void m5701a() {
            throw new IllegalStateException();
        }

        @Override // p086J4.InterfaceC1321u
        public Object get() {
            InterfaceC1321u interfaceC1321u = this.f5213o;
            InterfaceC1321u interfaceC1321u2 = f5211q;
            if (interfaceC1321u != interfaceC1321u2) {
                synchronized (this.f5212n) {
                    try {
                        if (this.f5213o != interfaceC1321u2) {
                            Object obj = this.f5213o.get();
                            this.f5214p = obj;
                            this.f5213o = interfaceC1321u2;
                            return obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return AbstractC1310j.m5636a(this.f5214p);
        }

        public String toString() {
            Object obj = this.f5213o;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (obj == f5211q) {
                obj = "<supplier that returned " + this.f5214p + ">";
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: J4.v$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c implements InterfaceC1321u, Serializable {

        /* JADX INFO: renamed from: n */
        final Object f5215n;

        c(Object obj) {
            this.f5215n = obj;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return AbstractC1311k.m5637a(this.f5215n, ((c) obj).f5215n);
            }
            return false;
        }

        @Override // p086J4.InterfaceC1321u
        public Object get() {
            return this.f5215n;
        }

        public int hashCode() {
            return AbstractC1311k.m5638b(this.f5215n);
        }

        public String toString() {
            return "Suppliers.ofInstance(" + this.f5215n + ")";
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC1321u m5699a(InterfaceC1321u interfaceC1321u) {
        if ((interfaceC1321u instanceof b) || (interfaceC1321u instanceof a)) {
            return interfaceC1321u;
        }
        return interfaceC1321u instanceof Serializable ? new a(interfaceC1321u) : new b(interfaceC1321u);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC1321u m5700b(Object obj) {
        return new c(obj);
    }
}
