package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.Q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3505Q {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC3503O f15155a = m16139c();

    /* JADX INFO: renamed from: b */
    private static final InterfaceC3503O f15156b = new C3504P();

    /* JADX INFO: renamed from: a */
    static InterfaceC3503O m16137a() {
        return f15155a;
    }

    /* JADX INFO: renamed from: b */
    static InterfaceC3503O m16138b() {
        return f15156b;
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC3503O m16139c() {
        if (C3508U.f15162d) {
            return null;
        }
        try {
            return (InterfaceC3503O) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
