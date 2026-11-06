package p320i2;

/* JADX INFO: renamed from: i2.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6344z {

    /* JADX INFO: renamed from: a */
    public static final b.c f28184a;

    /* JADX INFO: renamed from: b */
    public static final b.C8135b f28185b;

    /* JADX INFO: renamed from: i2.z$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class b {

        /* JADX INFO: renamed from: i2.z$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            private final Throwable f28186a;

            public a(Throwable th) {
                this.f28186a = th;
            }

            public String toString() {
                return "FAILURE (" + this.f28186a.getMessage() + ")";
            }
        }

        /* JADX INFO: renamed from: i2.z$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8135b extends b {
            public String toString() {
                return "IN_PROGRESS";
            }

            private C8135b() {
            }
        }

        /* JADX INFO: renamed from: i2.z$b$c */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class c extends b {
            public String toString() {
                return "SUCCESS";
            }

            private c() {
            }
        }

        b() {
        }
    }

    static {
        f28184a = new b.c();
        f28185b = new b.C8135b();
    }
}
