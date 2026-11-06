package p118N0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: N0.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1725j {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m8233a(AtomicReference atomicReference, Object obj, Object obj2) {
        while (!atomicReference.compareAndSet(obj, obj2)) {
            if (atomicReference.get() != obj) {
                return false;
            }
        }
        return true;
    }
}
