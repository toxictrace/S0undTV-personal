package p416s7;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: renamed from: s7.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC7280l {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m34269a(AtomicReferenceArray atomicReferenceArray, int i8, Object obj, Object obj2) {
        while (!atomicReferenceArray.compareAndSet(i8, obj, obj2)) {
            if (atomicReferenceArray.get(i8) != obj) {
                return false;
            }
        }
        return true;
    }
}
