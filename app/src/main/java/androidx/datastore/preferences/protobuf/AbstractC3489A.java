package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3489A {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC3550y f15114a = m16011c();

    /* JADX INFO: renamed from: b */
    private static final InterfaceC3550y f15115b = new C3551z();

    /* JADX INFO: renamed from: a */
    static InterfaceC3550y m16009a() {
        return f15114a;
    }

    /* JADX INFO: renamed from: b */
    static InterfaceC3550y m16010b() {
        return f15115b;
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC3550y m16011c() {
        if (C3508U.f15162d) {
            return null;
        }
        try {
            return (InterfaceC3550y) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
