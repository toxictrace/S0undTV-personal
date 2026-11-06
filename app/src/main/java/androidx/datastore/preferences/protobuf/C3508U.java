package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.U */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3508U {

    /* JADX INFO: renamed from: c */
    private static final C3508U f15161c = new C3508U();

    /* JADX INFO: renamed from: d */
    static boolean f15162d = false;

    /* JADX INFO: renamed from: b */
    private final ConcurrentMap f15164b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    private final InterfaceC3513Z f15163a = new C3490B();

    private C3508U() {
    }

    /* JADX INFO: renamed from: a */
    public static C3508U m16140a() {
        return f15161c;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC3512Y m16141b(Class cls, InterfaceC3512Y interfaceC3512Y) {
        AbstractC3546u.m16795b(cls, "messageType");
        AbstractC3546u.m16795b(interfaceC3512Y, "schema");
        return (InterfaceC3512Y) this.f15164b.putIfAbsent(cls, interfaceC3512Y);
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC3512Y m16142c(Class cls) {
        InterfaceC3512Y interfaceC3512YM16141b;
        AbstractC3546u.m16795b(cls, "messageType");
        InterfaceC3512Y interfaceC3512YMo16017a = (InterfaceC3512Y) this.f15164b.get(cls);
        return (interfaceC3512YMo16017a != null || (interfaceC3512YM16141b = m16141b(cls, (interfaceC3512YMo16017a = this.f15163a.mo16017a(cls)))) == null) ? interfaceC3512YMo16017a : interfaceC3512YM16141b;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC3512Y m16143d(Object obj) {
        return m16142c(obj.getClass());
    }
}
