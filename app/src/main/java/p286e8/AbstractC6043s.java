package p286e8;

import java.util.concurrent.atomic.AtomicInteger;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: e8.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6043s {
    /* JADX INFO: renamed from: a */
    public static final int m30506a(AtomicInteger atomicInteger, int i8) {
        int i9;
        int i10;
        AbstractC6232n.m31003e(atomicInteger, "<this>");
        do {
            i9 = atomicInteger.get();
            if ((i9 & i8) != 0) {
                return 0;
            }
            i10 = i9 | i8;
        } while (!atomicInteger.compareAndSet(i9, i10));
        return i10;
    }
}
