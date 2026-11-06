package p067H3;

import android.util.SparseArray;

/* JADX INFO: renamed from: H3.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0943p {

    /* JADX INFO: renamed from: H3.p$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract AbstractC0943p mo4092a();

        /* JADX INFO: renamed from: b */
        public abstract a mo4093b(AbstractC0946s abstractC0946s);

        /* JADX INFO: renamed from: c */
        public abstract a mo4094c(b bVar);
    }

    /* JADX INFO: renamed from: H3.p$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum b {
        NOT_SET(0),
        EVENT_OVERRIDE(5);


        /* JADX INFO: renamed from: q */
        private static final SparseArray f3733q;

        /* JADX INFO: renamed from: n */
        private final int f3735n;

        static {
            b bVar = NOT_SET;
            b bVar2 = EVENT_OVERRIDE;
            SparseArray sparseArray = new SparseArray();
            f3733q = sparseArray;
            sparseArray.put(0, bVar);
            sparseArray.put(5, bVar2);
        }

        b(int i8) {
            this.f3735n = i8;
        }
    }

    /* JADX INFO: renamed from: a */
    public static a m4149a() {
        return new C0933f.b();
    }

    /* JADX INFO: renamed from: b */
    public abstract AbstractC0946s mo4090b();

    /* JADX INFO: renamed from: c */
    public abstract b mo4091c();
}
