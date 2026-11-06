package p329j2;

import p182U1.AbstractC2527b;
import p237a2.InterfaceC3145d;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: j2.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6451n extends AbstractC2527b {

    /* JADX INFO: renamed from: c */
    public static final C6451n f28487c = new C6451n();

    private C6451n() {
        super(6, 7);
    }

    @Override // p182U1.AbstractC2527b
    /* JADX INFO: renamed from: b */
    public void mo12047b(InterfaceC3145d interfaceC3145d) {
        AbstractC6232n.m31003e(interfaceC3145d, "db");
        interfaceC3145d.mo12225B("\n    CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress`\n    BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
    }
}
