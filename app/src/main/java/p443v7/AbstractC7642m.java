package p443v7;

import p398q7.AbstractC6993K;

/* JADX INFO: renamed from: v7.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7642m {
    /* JADX INFO: renamed from: a */
    public static final void m35271a(int i8) {
        if (i8 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but got " + i8).toString());
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC6993K m35272b(AbstractC6993K abstractC6993K, String str) {
        return str != null ? new C7652w(abstractC6993K, str) : abstractC6993K;
    }
}
