package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.F */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3494F implements InterfaceC3493E {
    C3494F() {
    }

    /* JADX INFO: renamed from: i */
    private static int m16044i(int i8, Object obj, Object obj2) {
        C3492D c3492d = (C3492D) obj;
        C3491C c3491c = (C3491C) obj2;
        int iM16023a = 0;
        if (c3492d.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : c3492d.entrySet()) {
            iM16023a += c3491c.m16023a(i8, entry.getKey(), entry.getValue());
        }
        return iM16023a;
    }

    /* JADX INFO: renamed from: j */
    private static C3492D m16045j(Object obj, Object obj2) {
        C3492D c3492dM16035o = (C3492D) obj;
        C3492D c3492d = (C3492D) obj2;
        if (!c3492d.isEmpty()) {
            if (!c3492dM16035o.m16032i()) {
                c3492dM16035o = c3492dM16035o.m16035o();
            }
            c3492dM16035o.m16034l(c3492d);
        }
        return c3492dM16035o;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3493E
    /* JADX INFO: renamed from: a */
    public Object mo16036a(Object obj, Object obj2) {
        return m16045j(obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3493E
    /* JADX INFO: renamed from: b */
    public Object mo16037b(Object obj) {
        ((C3492D) obj).m16033j();
        return obj;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3493E
    /* JADX INFO: renamed from: c */
    public C3491C.a mo16038c(Object obj) {
        return ((C3491C) obj).m16024c();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3493E
    /* JADX INFO: renamed from: d */
    public Map mo16039d(Object obj) {
        return (C3492D) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3493E
    /* JADX INFO: renamed from: e */
    public Object mo16040e(Object obj) {
        return C3492D.m16028d().m16035o();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3493E
    /* JADX INFO: renamed from: f */
    public int mo16041f(int i8, Object obj, Object obj2) {
        return m16044i(i8, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3493E
    /* JADX INFO: renamed from: g */
    public boolean mo16042g(Object obj) {
        return !((C3492D) obj).m16032i();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3493E
    /* JADX INFO: renamed from: h */
    public Map mo16043h(Object obj) {
        return (C3492D) obj;
    }
}
