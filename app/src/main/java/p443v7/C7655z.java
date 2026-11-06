package p443v7;

import java.util.concurrent.atomic.AtomicReferenceArray;
import p352l7.AbstractC6584d;

/* JADX INFO: renamed from: v7.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7655z {
    private volatile AtomicReferenceArray<Object> array;

    public C7655z(int i8) {
        this.array = new AtomicReferenceArray<>(i8);
    }

    /* JADX INFO: renamed from: a */
    public final int m35322a() {
        return this.array.length();
    }

    /* JADX INFO: renamed from: b */
    public final Object m35323b(int i8) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        if (i8 < atomicReferenceArray.length()) {
            return atomicReferenceArray.get(i8);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m35324c(int i8, Object obj) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        int length = atomicReferenceArray.length();
        if (i8 < length) {
            atomicReferenceArray.set(i8, obj);
            return;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(AbstractC6584d.m32088b(i8 + 1, length * 2));
        for (int i9 = 0; i9 < length; i9++) {
            atomicReferenceArray2.set(i9, atomicReferenceArray.get(i9));
        }
        atomicReferenceArray2.set(i8, obj);
        this.array = atomicReferenceArray2;
    }
}
