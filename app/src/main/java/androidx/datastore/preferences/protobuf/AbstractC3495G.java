package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3495G {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC3493E f15129a = m16048c();

    /* JADX INFO: renamed from: b */
    private static final InterfaceC3493E f15130b = new C3494F();

    /* JADX INFO: renamed from: a */
    static InterfaceC3493E m16046a() {
        return f15129a;
    }

    /* JADX INFO: renamed from: b */
    static InterfaceC3493E m16047b() {
        return f15130b;
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC3493E m16048c() {
        if (C3508U.f15162d) {
            return null;
        }
        try {
            return (InterfaceC3493E) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
