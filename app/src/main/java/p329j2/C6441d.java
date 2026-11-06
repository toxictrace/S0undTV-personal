package p329j2;

import p155R1.AbstractC2246y;
import p237a2.InterfaceC3145d;
import p305g7.AbstractC6232n;
import p320i2.InterfaceC6320b;

/* JADX INFO: renamed from: j2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6441d extends AbstractC2246y.b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6320b f28478a;

    public C6441d(InterfaceC6320b interfaceC6320b) {
        AbstractC6232n.m31003e(interfaceC6320b, "clock");
        this.f28478a = interfaceC6320b;
    }

    /* JADX INFO: renamed from: g */
    private final long m31643g() {
        return this.f28478a.mo31230a() - AbstractC6419I.f28385a;
    }

    /* JADX INFO: renamed from: h */
    private final String m31644h() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + m31643g() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    @Override // p155R1.AbstractC2246y.b
    /* JADX INFO: renamed from: f */
    public void mo10545f(InterfaceC3145d interfaceC3145d) {
        AbstractC6232n.m31003e(interfaceC3145d, "db");
        super.mo10545f(interfaceC3145d);
        interfaceC3145d.mo12237o();
        try {
            interfaceC3145d.mo12225B(m31644h());
            interfaceC3145d.mo12231e0();
        } finally {
            interfaceC3145d.mo12240t0();
        }
    }
}
