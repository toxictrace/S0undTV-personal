package p276d8;

import java.util.concurrent.atomic.AtomicReference;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.a0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5913a0 {

    /* JADX INFO: renamed from: a */
    public static final C5913a0 f26403a = new C5913a0();

    /* JADX INFO: renamed from: b */
    private static final int f26404b = 65536;

    /* JADX INFO: renamed from: c */
    private static final C5911Z f26405c = new C5911Z(new byte[0], 0, 0, false, false);

    /* JADX INFO: renamed from: d */
    private static final int f26406d;

    /* JADX INFO: renamed from: e */
    private static final AtomicReference[] f26407e;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f26406d = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i8 = 0; i8 < iHighestOneBit; i8++) {
            atomicReferenceArr[i8] = new AtomicReference();
        }
        f26407e = atomicReferenceArr;
    }

    private C5913a0() {
    }

    /* JADX INFO: renamed from: a */
    private final AtomicReference m29667a() {
        return f26407e[(int) (Thread.currentThread().getId() & (((long) f26406d) - 1))];
    }

    /* JADX INFO: renamed from: b */
    public static final void m29668b(C5911Z c5911z) {
        AbstractC6232n.m31003e(c5911z, "segment");
        if (c5911z.f26399f != null || c5911z.f26400g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (c5911z.f26397d) {
            return;
        }
        AtomicReference atomicReferenceM29667a = f26403a.m29667a();
        C5911Z c5911z2 = f26405c;
        C5911Z c5911z3 = (C5911Z) atomicReferenceM29667a.getAndSet(c5911z2);
        if (c5911z3 == c5911z2) {
            return;
        }
        int i8 = c5911z3 != null ? c5911z3.f26396c : 0;
        if (i8 >= f26404b) {
            atomicReferenceM29667a.set(c5911z3);
            return;
        }
        c5911z.f26399f = c5911z3;
        c5911z.f26395b = 0;
        c5911z.f26396c = i8 + 8192;
        atomicReferenceM29667a.set(c5911z);
    }

    /* JADX INFO: renamed from: c */
    public static final C5911Z m29669c() {
        AtomicReference atomicReferenceM29667a = f26403a.m29667a();
        C5911Z c5911z = f26405c;
        C5911Z c5911z2 = (C5911Z) atomicReferenceM29667a.getAndSet(c5911z);
        if (c5911z2 == c5911z) {
            return new C5911Z();
        }
        if (c5911z2 == null) {
            atomicReferenceM29667a.set(null);
            return new C5911Z();
        }
        atomicReferenceM29667a.set(c5911z2.f26399f);
        c5911z2.f26399f = null;
        c5911z2.f26396c = 0;
        return c5911z2;
    }
}
