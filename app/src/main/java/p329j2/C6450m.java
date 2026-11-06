package p329j2;

import p182U1.AbstractC2527b;
import p237a2.InterfaceC3145d;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: j2.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6450m extends AbstractC2527b {

    /* JADX INFO: renamed from: c */
    public static final C6450m f28486c = new C6450m();

    private C6450m() {
        super(4, 5);
    }

    @Override // p182U1.AbstractC2527b
    /* JADX INFO: renamed from: b */
    public void mo12047b(InterfaceC3145d interfaceC3145d) {
        AbstractC6232n.m31003e(interfaceC3145d, "db");
        interfaceC3145d.mo12225B("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
        interfaceC3145d.mo12225B("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
    }
}
