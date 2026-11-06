package p479z7;

import p443v7.AbstractC7618H;
import p443v7.C7615E;

/* JADX INFO: renamed from: z7.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8023l {

    /* JADX INFO: renamed from: a */
    private static final int f35520a = AbstractC7618H.m35197e("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);

    /* JADX INFO: renamed from: b */
    private static final C7615E f35521b = new C7615E("PERMIT");

    /* JADX INFO: renamed from: c */
    private static final C7615E f35522c = new C7615E("TAKEN");

    /* JADX INFO: renamed from: d */
    private static final C7615E f35523d = new C7615E("BROKEN");

    /* JADX INFO: renamed from: e */
    private static final C7615E f35524e = new C7615E("CANCELLED");

    /* JADX INFO: renamed from: f */
    private static final int f35525f = AbstractC7618H.m35197e("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    /* JADX INFO: renamed from: a */
    public static final InterfaceC8019h m37612a(int i8, int i9) {
        return new C8022k(i8, i9);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC8019h m37613b(int i8, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i9 = 0;
        }
        return m37612a(i8, i9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final C8024m m37621j(long j8, C8024m c8024m) {
        return new C8024m(j8, c8024m, 0);
    }
}
