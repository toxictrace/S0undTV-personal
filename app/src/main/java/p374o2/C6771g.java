package p374o2;

import android.os.Build;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;
import p320i2.EnumC6341w;
import p365n2.C6708e;
import p384p2.AbstractC6855h;
import p402r2.C7123w;

/* JADX INFO: renamed from: o2.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6771g extends AbstractC6765a {

    /* JADX INFO: renamed from: c */
    public static final a f29637c = new a(null);

    /* JADX INFO: renamed from: d */
    private static final String f29638d;

    /* JADX INFO: renamed from: b */
    private final int f29639b;

    /* JADX INFO: renamed from: o2.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    static {
        String strM31331i = AbstractC6340v.m31331i("NetworkNotRoamingCtrlr");
        AbstractC6232n.m31002d(strM31331i, "tagWithPrefix(\"NetworkNotRoamingCtrlr\")");
        f29638d = strM31331i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6771g(AbstractC6855h abstractC6855h) {
        super(abstractC6855h);
        AbstractC6232n.m31003e(abstractC6855h, "tracker");
        this.f29639b = 7;
    }

    @Override // p374o2.InterfaceC6768d
    /* JADX INFO: renamed from: b */
    public boolean mo32237b(C7123w c7123w) {
        AbstractC6232n.m31003e(c7123w, "workSpec");
        return c7123w.f31024j.m31283f() == EnumC6341w.NOT_ROAMING;
    }

    @Override // p374o2.AbstractC6765a
    /* JADX INFO: renamed from: e */
    protected int mo32447e() {
        return this.f29639b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p374o2.AbstractC6765a
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean mo32448f(C6708e c6708e) {
        AbstractC6232n.m31003e(c6708e, "value");
        if (Build.VERSION.SDK_INT >= 24) {
            return (c6708e.m32242a() && c6708e.m32244c()) ? false : true;
        }
        AbstractC6340v.m31329e().mo31332a(f29638d, "Not-roaming network constraint is not supported before API 24, only checking for connected state.");
        return !c6708e.m32242a();
    }
}
