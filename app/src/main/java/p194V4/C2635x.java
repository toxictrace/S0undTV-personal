package p194V4;

import p432u5.InterfaceC7433b;

/* JADX INFO: renamed from: V4.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2635x implements InterfaceC7433b {

    /* JADX INFO: renamed from: c */
    private static final Object f11121c = new Object();

    /* JADX INFO: renamed from: a */
    private volatile Object f11122a = f11121c;

    /* JADX INFO: renamed from: b */
    private volatile InterfaceC7433b f11123b;

    public C2635x(InterfaceC7433b interfaceC7433b) {
        this.f11123b = interfaceC7433b;
    }

    @Override // p432u5.InterfaceC7433b
    public Object get() {
        Object obj;
        Object obj2 = this.f11122a;
        Object obj3 = f11121c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f11122a;
                if (obj == obj3) {
                    obj = this.f11123b.get();
                    this.f11122a = obj;
                    this.f11123b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
