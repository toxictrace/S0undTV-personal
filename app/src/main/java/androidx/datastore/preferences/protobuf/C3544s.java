package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3544s implements InterfaceC3497I {

    /* JADX INFO: renamed from: a */
    private static final C3544s f15401a = new C3544s();

    private C3544s() {
    }

    /* JADX INFO: renamed from: c */
    public static C3544s m16754c() {
        return f15401a;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3497I
    /* JADX INFO: renamed from: a */
    public InterfaceC3496H mo16018a(Class cls) {
        if (!AbstractC3545t.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (InterfaceC3496H) AbstractC3545t.m16764u(cls.asSubclass(AbstractC3545t.class)).m16774i();
        } catch (Exception e9) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e9);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3497I
    /* JADX INFO: renamed from: b */
    public boolean mo16019b(Class cls) {
        return AbstractC3545t.class.isAssignableFrom(cls);
    }
}
