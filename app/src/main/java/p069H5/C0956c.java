package p069H5;

/* JADX INFO: renamed from: H5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0956c implements InterfaceC0955b {

    /* JADX INFO: renamed from: b */
    private static final C0956c f3798b = new C0956c(null);

    /* JADX INFO: renamed from: a */
    private final Object f3799a;

    private C0956c(Object obj) {
        this.f3799a = obj;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC0955b m4169a(Object obj) {
        return new C0956c(AbstractC0957d.m4172c(obj, "instance cannot be null"));
    }

    @Override // p133O6.InterfaceC1807a
    public Object get() {
        return this.f3799a;
    }
}
