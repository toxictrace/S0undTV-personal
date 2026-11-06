package p416s7;

import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: s7.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7279k {

    /* JADX INFO: renamed from: b */
    public static final b f31506b = new b(null);

    /* JADX INFO: renamed from: c */
    private static final c f31507c = new c();

    /* JADX INFO: renamed from: a */
    private final Object f31508a;

    /* JADX INFO: renamed from: s7.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends c {

        /* JADX INFO: renamed from: a */
        public final Throwable f31509a;

        public a(Throwable th) {
            this.f31509a = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && AbstractC6232n.m30999a(this.f31509a, ((a) obj).f31509a);
        }

        public int hashCode() {
            Throwable th = this.f31509a;
            if (th != null) {
                return th.hashCode();
            }
            return 0;
        }

        @Override // p416s7.C7279k.c
        public String toString() {
            return "Closed(" + this.f31509a + ')';
        }
    }

    /* JADX INFO: renamed from: s7.k$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Object m34266a(Throwable th) {
            return C7279k.m34257c(new a(th));
        }

        /* JADX INFO: renamed from: b */
        public final Object m34267b() {
            return C7279k.m34257c(C7279k.f31507c);
        }

        /* JADX INFO: renamed from: c */
        public final Object m34268c(Object obj) {
            return C7279k.m34257c(obj);
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: s7.k$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c {
        public String toString() {
            return "Failed";
        }
    }

    private /* synthetic */ C7279k(Object obj) {
        this.f31508a = obj;
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ C7279k m34256b(Object obj) {
        return new C7279k(obj);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m34258d(Object obj, Object obj2) {
        return (obj2 instanceof C7279k) && AbstractC6232n.m30999a(obj, ((C7279k) obj2).m34265k());
    }

    /* JADX INFO: renamed from: e */
    public static final Throwable m34259e(Object obj) {
        a aVar = obj instanceof a ? (a) obj : null;
        if (aVar != null) {
            return aVar.f31509a;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final Object m34260f(Object obj) {
        if (obj instanceof c) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: g */
    public static int m34261g(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m34262h(Object obj) {
        return obj instanceof a;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m34263i(Object obj) {
        return !(obj instanceof c);
    }

    /* JADX INFO: renamed from: j */
    public static String m34264j(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).toString();
        }
        return "Value(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m34258d(this.f31508a, obj);
    }

    public int hashCode() {
        return m34261g(this.f31508a);
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object m34265k() {
        return this.f31508a;
    }

    public String toString() {
        return m34264j(this.f31508a);
    }

    /* JADX INFO: renamed from: c */
    public static Object m34257c(Object obj) {
        return obj;
    }
}
