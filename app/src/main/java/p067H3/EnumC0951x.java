package p067H3;

import android.util.SparseArray;

/* JADX INFO: renamed from: H3.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC0951x {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: u */
    private static final SparseArray f3788u;

    /* JADX INFO: renamed from: n */
    private final int f3790n;

    static {
        EnumC0951x enumC0951x = DEFAULT;
        EnumC0951x enumC0951x2 = UNMETERED_ONLY;
        EnumC0951x enumC0951x3 = UNMETERED_OR_DAILY;
        EnumC0951x enumC0951x4 = FAST_IF_RADIO_AWAKE;
        EnumC0951x enumC0951x5 = NEVER;
        EnumC0951x enumC0951x6 = UNRECOGNIZED;
        SparseArray sparseArray = new SparseArray();
        f3788u = sparseArray;
        sparseArray.put(0, enumC0951x);
        sparseArray.put(1, enumC0951x2);
        sparseArray.put(2, enumC0951x3);
        sparseArray.put(3, enumC0951x4);
        sparseArray.put(4, enumC0951x5);
        sparseArray.put(-1, enumC0951x6);
    }

    EnumC0951x(int i8) {
        this.f3790n = i8;
    }
}
