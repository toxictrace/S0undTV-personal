package p329j2;

import android.content.Context;
import p182U1.AbstractC2527b;
import p237a2.InterfaceC3145d;
import p305g7.AbstractC6232n;
import p411s2.AbstractC7218n;
import p411s2.C7193A;

/* JADX INFO: renamed from: j2.T */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6429T extends AbstractC2527b {

    /* JADX INFO: renamed from: c */
    private final Context f28410c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6429T(Context context) {
        super(9, 10);
        AbstractC6232n.m31003e(context, "context");
        this.f28410c = context;
    }

    @Override // p182U1.AbstractC2527b
    /* JADX INFO: renamed from: b */
    public void mo12047b(InterfaceC3145d interfaceC3145d) {
        AbstractC6232n.m31003e(interfaceC3145d, "db");
        interfaceC3145d.mo12225B("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        C7193A.m33948c(this.f28410c, interfaceC3145d);
        AbstractC7218n.m34001c(this.f28410c, interfaceC3145d);
    }
}
