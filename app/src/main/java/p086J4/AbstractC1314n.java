package p086J4;

/* JADX INFO: renamed from: J4.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1314n {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC1313m f5186a = m5642b();

    /* JADX INFO: renamed from: J4.n$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements InterfaceC1313m {
        private b() {
        }
    }

    /* JADX INFO: renamed from: a */
    static String m5641a(String str) {
        if (m5644d(str)) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC1313m m5642b() {
        return new b();
    }

    /* JADX INFO: renamed from: c */
    static String m5643c(String str) {
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: d */
    static boolean m5644d(String str) {
        return str == null || str.isEmpty();
    }
}
