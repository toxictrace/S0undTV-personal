package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3541p {

    /* JADX INFO: renamed from: a */
    private static final AbstractC3539n f15326a = new C3540o();

    /* JADX INFO: renamed from: b */
    private static final AbstractC3539n f15327b = m16726c();

    /* JADX INFO: renamed from: a */
    static AbstractC3539n m16724a() {
        AbstractC3539n abstractC3539n = f15327b;
        if (abstractC3539n != null) {
            return abstractC3539n;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    /* JADX INFO: renamed from: b */
    static AbstractC3539n m16725b() {
        return f15326a;
    }

    /* JADX INFO: renamed from: c */
    private static AbstractC3539n m16726c() {
        if (C3508U.f15162d) {
            return null;
        }
        try {
            return (AbstractC3539n) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
