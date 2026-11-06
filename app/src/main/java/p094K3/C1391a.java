package p094K3;

import p133O6.InterfaceC1807a;

/* JADX INFO: renamed from: K3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1391a implements InterfaceC1807a {

    /* JADX INFO: renamed from: c */
    private static final Object f5806c = new Object();

    /* JADX INFO: renamed from: a */
    private volatile InterfaceC1807a f5807a;

    /* JADX INFO: renamed from: b */
    private volatile Object f5808b = f5806c;

    private C1391a(InterfaceC1807a interfaceC1807a) {
        this.f5807a = interfaceC1807a;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC1807a m6337a(InterfaceC1807a interfaceC1807a) {
        AbstractC1394d.m6341b(interfaceC1807a);
        return interfaceC1807a instanceof C1391a ? interfaceC1807a : new C1391a(interfaceC1807a);
    }

    /* JADX INFO: renamed from: b */
    private static Object m6338b(Object obj, Object obj2) {
        if (obj == f5806c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // p133O6.InterfaceC1807a
    public Object get() {
        Object obj;
        Object obj2 = this.f5808b;
        Object obj3 = f5806c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f5808b;
                if (obj == obj3) {
                    obj = this.f5807a.get();
                    this.f5808b = m6338b(this.f5808b, obj);
                    this.f5807a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
