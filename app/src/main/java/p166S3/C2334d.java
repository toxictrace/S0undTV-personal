package p166S3;

import p094K3.AbstractC1394d;
import p094K3.InterfaceC1392b;

/* JADX INFO: renamed from: S3.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2334d implements InterfaceC1392b {

    /* JADX INFO: renamed from: S3.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private static final C2334d f9736a = new C2334d();
    }

    /* JADX INFO: renamed from: a */
    public static C2334d m10871a() {
        return a.f9736a;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC2331a m10872c() {
        return (InterfaceC2331a) AbstractC1394d.m6343d(AbstractC2332b.m10866b());
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC2331a get() {
        return m10872c();
    }
}
