package p182U1;

import p160R6.C2281m;
import p227Z1.InterfaceC3041b;
import p237a2.InterfaceC3145d;
import p259c2.C4326a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: U1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2527b {

    /* JADX INFO: renamed from: a */
    public final int f10789a;

    /* JADX INFO: renamed from: b */
    public final int f10790b;

    public AbstractC2527b(int i8, int i9) {
        this.f10789a = i8;
        this.f10790b = i9;
    }

    /* JADX INFO: renamed from: a */
    public void m12046a(InterfaceC3041b interfaceC3041b) {
        AbstractC6232n.m31003e(interfaceC3041b, "connection");
        if (!(interfaceC3041b instanceof C4326a)) {
            throw new C2281m("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
        }
        mo12047b(((C4326a) interfaceC3041b).m22716a());
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo12047b(InterfaceC3145d interfaceC3145d);
}
