package p443v7;

/* JADX INFO: renamed from: v7.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class AbstractC7617G {

    /* JADX INFO: renamed from: a */
    private static final int f32852a = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: a */
    public static final int m35191a() {
        return f32852a;
    }

    /* JADX INFO: renamed from: b */
    public static final String m35192b(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
