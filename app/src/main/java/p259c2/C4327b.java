package p259c2;

import p227Z1.InterfaceC3042c;
import p237a2.InterfaceC3146e;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: c2.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4327b implements InterfaceC3042c {

    /* JADX INFO: renamed from: a */
    private final InterfaceC3146e f20201a;

    public C4327b(InterfaceC3146e interfaceC3146e) {
        AbstractC6232n.m31003e(interfaceC3146e, "openHelper");
        this.f20201a = interfaceC3146e;
    }

    @Override // p227Z1.InterfaceC3042c
    /* JADX INFO: renamed from: b */
    public boolean mo10494b() {
        return true;
    }

    @Override // p227Z1.InterfaceC3042c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C4326a mo10493a(String str) {
        AbstractC6232n.m31003e(str, "fileName");
        String databaseName = this.f20201a.getDatabaseName();
        if (databaseName == null) {
            if (!AbstractC6232n.m30999a(str, ":memory:")) {
                throw new IllegalArgumentException(("This driver is configured to open an in-memory database but a file-based named '" + str + "' was requested.").toString());
            }
        } else if (!AbstractC6232n.m30999a(databaseName, str) && !AbstractC6232n.m30999a(AbstractC6817n.m32522S0(databaseName, '/', null, 2, null), AbstractC6817n.m32522S0(str, '/', null, 2, null))) {
            throw new IllegalArgumentException(("This driver is configured to open a database named '" + this.f20201a.getDatabaseName() + "' but '" + str + "' was requested.").toString());
        }
        return new C4326a(this.f20201a.mo12215o0());
    }
}
