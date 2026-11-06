package p148Q3;

import p094K3.AbstractC1394d;
import p094K3.InterfaceC1392b;

/* JADX INFO: renamed from: Q3.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2153g implements InterfaceC1392b {

    /* JADX INFO: renamed from: Q3.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private static final C2153g f9214a = new C2153g();
    }

    /* JADX INFO: renamed from: a */
    public static C2153g m10270a() {
        return a.f9214a;
    }

    /* JADX INFO: renamed from: b */
    public static String m10271b() {
        return (String) AbstractC1394d.m6343d(AbstractC2152f.m10266a());
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get() {
        return m10271b();
    }
}
