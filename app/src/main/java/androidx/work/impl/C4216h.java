package androidx.work.impl;

import p182U1.AbstractC2527b;
import p237a2.InterfaceC3145d;

/* JADX INFO: renamed from: androidx.work.impl.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4216h extends AbstractC2527b {
    public C4216h() {
        super(20, 21);
    }

    @Override // p182U1.AbstractC2527b
    /* JADX INFO: renamed from: b */
    public void mo12047b(InterfaceC3145d interfaceC3145d) {
        interfaceC3145d.mo12225B("ALTER TABLE `WorkSpec` ADD COLUMN `required_network_request` BLOB NOT NULL DEFAULT x''");
    }
}
