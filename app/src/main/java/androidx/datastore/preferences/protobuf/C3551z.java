package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3551z implements InterfaceC3550y {
    C3551z() {
    }

    /* JADX INFO: renamed from: d */
    static AbstractC3546u.b m16820d(Object obj, long j8) {
        return (AbstractC3546u.b) AbstractC3531i0.m16598z(obj, j8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3550y
    /* JADX INFO: renamed from: a */
    public void mo16817a(Object obj, Object obj2, long j8) {
        AbstractC3546u.b bVarM16820d = m16820d(obj, j8);
        AbstractC3546u.b bVarM16820d2 = m16820d(obj2, j8);
        int size = bVarM16820d.size();
        int size2 = bVarM16820d2.size();
        if (size > 0 && size2 > 0) {
            if (!bVarM16820d.mo16283t()) {
                bVarM16820d = bVarM16820d.mo16148k(size2 + size);
            }
            bVarM16820d.addAll(bVarM16820d2);
        }
        if (size > 0) {
            bVarM16820d2 = bVarM16820d;
        }
        AbstractC3531i0.m16570O(obj, j8, bVarM16820d2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3550y
    /* JADX INFO: renamed from: b */
    public void mo16818b(Object obj, long j8) {
        m16820d(obj, j8).mo16282h();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3550y
    /* JADX INFO: renamed from: c */
    public List mo16819c(Object obj, long j8) {
        AbstractC3546u.b bVarM16820d = m16820d(obj, j8);
        if (bVarM16820d.mo16283t()) {
            return bVarM16820d;
        }
        int size = bVarM16820d.size();
        AbstractC3546u.b bVarMo16148k = bVarM16820d.mo16148k(size == 0 ? 10 : size * 2);
        AbstractC3531i0.m16570O(obj, j8, bVarMo16148k);
        return bVarMo16148k;
    }
}
