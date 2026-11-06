package p069H5;

/* JADX INFO: renamed from: H5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0954a implements InterfaceC0958e {

    /* JADX INFO: renamed from: c */
    private static final Object f3795c = new Object();

    /* JADX INFO: renamed from: a */
    private volatile InterfaceC0958e f3796a;

    /* JADX INFO: renamed from: b */
    private volatile Object f3797b = f3795c;

    private C0954a(InterfaceC0958e interfaceC0958e) {
        this.f3796a = interfaceC0958e;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC0958e m4167a(InterfaceC0958e interfaceC0958e) {
        AbstractC0957d.m4171b(interfaceC0958e);
        return interfaceC0958e instanceof C0954a ? interfaceC0958e : new C0954a(interfaceC0958e);
    }

    /* JADX INFO: renamed from: b */
    private static Object m4168b(Object obj, Object obj2) {
        if (obj == f3795c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // p133O6.InterfaceC1807a
    public Object get() {
        Object obj;
        Object obj2 = this.f3797b;
        Object obj3 = f3795c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f3797b;
                if (obj == obj3) {
                    obj = this.f3796a.get();
                    this.f3797b = m4168b(this.f3797b, obj);
                    this.f3796a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
