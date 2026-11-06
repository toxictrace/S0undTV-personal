package p076I3;

import java.util.concurrent.Executor;
import p094K3.AbstractC1394d;
import p094K3.InterfaceC1392b;

/* JADX INFO: renamed from: I3.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1124k implements InterfaceC1392b {

    /* JADX INFO: renamed from: I3.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private static final C1124k f4499a = new C1124k();
    }

    /* JADX INFO: renamed from: a */
    public static C1124k m5057a() {
        return a.f4499a;
    }

    /* JADX INFO: renamed from: b */
    public static Executor m5058b() {
        return (Executor) AbstractC1394d.m6343d(AbstractC1123j.m5056a());
    }

    @Override // p133O6.InterfaceC1807a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Executor get() {
        return m5058b();
    }
}
