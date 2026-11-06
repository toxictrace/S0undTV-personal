package p148Q3;

import p094K3.AbstractC1394d;
import p094K3.InterfaceC1392b;

/* JADX INFO: renamed from: Q3.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2156j implements InterfaceC1392b {

    /* JADX INFO: renamed from: Q3.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private static final C2156j f9217a = new C2156j();
    }

    /* JADX INFO: renamed from: a */
    public static C2156j m10281a() {
        return a.f9217a;
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC2151e m10282c() {
        return (AbstractC2151e) AbstractC1394d.m6343d(AbstractC2152f.m10269d());
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC2151e get() {
        return m10282c();
    }
}
