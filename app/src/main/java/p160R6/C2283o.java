package p160R6;

import java.io.Serializable;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R6.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2283o implements Serializable {

    /* JADX INFO: renamed from: o */
    public static final a f9622o = new a(null);

    /* JADX INFO: renamed from: n */
    private final Object f9623n;

    /* JADX INFO: renamed from: R6.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: R6.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements Serializable {

        /* JADX INFO: renamed from: n */
        public final Throwable f9624n;

        public b(Throwable th) {
            AbstractC6232n.m31003e(th, "exception");
            this.f9624n = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof b) && AbstractC6232n.m30999a(this.f9624n, ((b) obj).f9624n);
        }

        public int hashCode() {
            return this.f9624n.hashCode();
        }

        public String toString() {
            return "Failure(" + this.f9624n + ')';
        }
    }

    private /* synthetic */ C2283o(Object obj) {
        this.f9623n = obj;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C2283o m10693a(Object obj) {
        return new C2283o(obj);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m10695c(Object obj, Object obj2) {
        return (obj2 instanceof C2283o) && AbstractC6232n.m30999a(obj, ((C2283o) obj2).m10701i());
    }

    /* JADX INFO: renamed from: d */
    public static final Throwable m10696d(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).f9624n;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static int m10697e(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m10698f(Object obj) {
        return obj instanceof b;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m10699g(Object obj) {
        return !(obj instanceof b);
    }

    /* JADX INFO: renamed from: h */
    public static String m10700h(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).toString();
        }
        return "Success(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m10695c(this.f9623n, obj);
    }

    public int hashCode() {
        return m10697e(this.f9623n);
    }

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Object m10701i() {
        return this.f9623n;
    }

    public String toString() {
        return m10700h(this.f9623n);
    }

    /* JADX INFO: renamed from: b */
    public static Object m10694b(Object obj) {
        return obj;
    }
}
