package p479z7;

import p443v7.C7615E;

/* JADX INFO: renamed from: z7.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8018g {

    /* JADX INFO: renamed from: a */
    private static final C7615E f35508a = new C7615E("NO_OWNER");

    /* JADX INFO: renamed from: b */
    private static final C7615E f35509b = new C7615E("ALREADY_LOCKED_BY_OWNER");

    /* JADX INFO: renamed from: a */
    public static final InterfaceC8012a m37585a(boolean z8) {
        return new C8017f(z8);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC8012a m37586b(boolean z8, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            z8 = false;
        }
        return m37585a(z8);
    }
}
