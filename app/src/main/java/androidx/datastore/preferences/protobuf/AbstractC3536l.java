package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3536l {

    /* JADX INFO: renamed from: a */
    static final Class f15317a = m16711c();

    /* JADX INFO: renamed from: a */
    public static C3538m m16709a() {
        C3538m c3538mM16710b = m16710b("getEmptyRegistry");
        return c3538mM16710b != null ? c3538mM16710b : C3538m.f15322c;
    }

    /* JADX INFO: renamed from: b */
    private static final C3538m m16710b(String str) {
        Class cls = f15317a;
        if (cls == null) {
            return null;
        }
        try {
            return (C3538m) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    static Class m16711c() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
