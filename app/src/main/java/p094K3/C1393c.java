package p094K3;

/* JADX INFO: renamed from: K3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1393c implements InterfaceC1392b {

    /* JADX INFO: renamed from: b */
    private static final C1393c f5809b = new C1393c(null);

    /* JADX INFO: renamed from: a */
    private final Object f5810a;

    private C1393c(Object obj) {
        this.f5810a = obj;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC1392b m6339a(Object obj) {
        return new C1393c(AbstractC1394d.m6342c(obj, "instance cannot be null"));
    }

    @Override // p133O6.InterfaceC1807a
    public Object get() {
        return this.f5810a;
    }
}
