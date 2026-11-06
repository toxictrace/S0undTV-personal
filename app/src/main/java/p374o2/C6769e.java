package p374o2;

import android.os.Build;
import p305g7.AbstractC6232n;
import p320i2.EnumC6341w;
import p365n2.C6708e;
import p384p2.AbstractC6855h;
import p402r2.C7123w;

/* JADX INFO: renamed from: o2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6769e extends AbstractC6765a {

    /* JADX INFO: renamed from: b */
    private final int f29633b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6769e(AbstractC6855h abstractC6855h) {
        super(abstractC6855h);
        AbstractC6232n.m31003e(abstractC6855h, "tracker");
        this.f29633b = 7;
    }

    @Override // p374o2.InterfaceC6768d
    /* JADX INFO: renamed from: b */
    public boolean mo32237b(C7123w c7123w) {
        AbstractC6232n.m31003e(c7123w, "workSpec");
        return c7123w.f31024j.m31283f() == EnumC6341w.CONNECTED;
    }

    @Override // p374o2.AbstractC6765a
    /* JADX INFO: renamed from: e */
    protected int mo32447e() {
        return this.f29633b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p374o2.AbstractC6765a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean mo32448f(C6708e c6708e) {
        AbstractC6232n.m31003e(c6708e, "value");
        if (Build.VERSION.SDK_INT >= 26) {
            return (c6708e.m32242a() && c6708e.m32245d()) ? false : true;
        }
        return !c6708e.m32242a();
    }
}
