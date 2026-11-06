package p095K4;

import java.util.Comparator;

/* JADX INFO: renamed from: K4.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1442n {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1442n f6000a = new a();

    /* JADX INFO: renamed from: b */
    private static final AbstractC1442n f6001b = new b(-1);

    /* JADX INFO: renamed from: c */
    private static final AbstractC1442n f6002c = new b(1);

    /* JADX INFO: renamed from: K4.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC1442n {
        a() {
            super(null);
        }

        @Override // p095K4.AbstractC1442n
        /* JADX INFO: renamed from: d */
        public AbstractC1442n mo6694d(int i8, int i9) {
            return m6700k(Integer.compare(i8, i9));
        }

        @Override // p095K4.AbstractC1442n
        /* JADX INFO: renamed from: e */
        public AbstractC1442n mo6695e(long j8, long j9) {
            return m6700k(Long.compare(j8, j9));
        }

        @Override // p095K4.AbstractC1442n
        /* JADX INFO: renamed from: f */
        public AbstractC1442n mo6696f(Object obj, Object obj2, Comparator comparator) {
            return m6700k(comparator.compare(obj, obj2));
        }

        @Override // p095K4.AbstractC1442n
        /* JADX INFO: renamed from: g */
        public AbstractC1442n mo6697g(boolean z8, boolean z9) {
            return m6700k(Boolean.compare(z8, z9));
        }

        @Override // p095K4.AbstractC1442n
        /* JADX INFO: renamed from: h */
        public AbstractC1442n mo6698h(boolean z8, boolean z9) {
            return m6700k(Boolean.compare(z9, z8));
        }

        @Override // p095K4.AbstractC1442n
        /* JADX INFO: renamed from: i */
        public int mo6699i() {
            return 0;
        }

        /* JADX INFO: renamed from: k */
        AbstractC1442n m6700k(int i8) {
            if (i8 < 0) {
                return AbstractC1442n.f6001b;
            }
            return i8 > 0 ? AbstractC1442n.f6002c : AbstractC1442n.f6000a;
        }
    }

    /* synthetic */ AbstractC1442n(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC1442n m6693j() {
        return f6000a;
    }

    /* JADX INFO: renamed from: d */
    public abstract AbstractC1442n mo6694d(int i8, int i9);

    /* JADX INFO: renamed from: e */
    public abstract AbstractC1442n mo6695e(long j8, long j9);

    /* JADX INFO: renamed from: f */
    public abstract AbstractC1442n mo6696f(Object obj, Object obj2, Comparator comparator);

    /* JADX INFO: renamed from: g */
    public abstract AbstractC1442n mo6697g(boolean z8, boolean z9);

    /* JADX INFO: renamed from: h */
    public abstract AbstractC1442n mo6698h(boolean z8, boolean z9);

    /* JADX INFO: renamed from: i */
    public abstract int mo6699i();

    private AbstractC1442n() {
    }

    /* JADX INFO: renamed from: K4.n$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b extends AbstractC1442n {

        /* JADX INFO: renamed from: d */
        final int f6003d;

        b(int i8) {
            super(null);
            this.f6003d = i8;
        }

        @Override // p095K4.AbstractC1442n
        /* JADX INFO: renamed from: i */
        public int mo6699i() {
            return this.f6003d;
        }

        @Override // p095K4.AbstractC1442n
        /* JADX INFO: renamed from: d */
        public AbstractC1442n mo6694d(int i8, int i9) {
            return this;
        }

        @Override // p095K4.AbstractC1442n
        /* JADX INFO: renamed from: e */
        public AbstractC1442n mo6695e(long j8, long j9) {
            return this;
        }

        @Override // p095K4.AbstractC1442n
        /* JADX INFO: renamed from: g */
        public AbstractC1442n mo6697g(boolean z8, boolean z9) {
            return this;
        }

        @Override // p095K4.AbstractC1442n
        /* JADX INFO: renamed from: h */
        public AbstractC1442n mo6698h(boolean z8, boolean z9) {
            return this;
        }

        @Override // p095K4.AbstractC1442n
        /* JADX INFO: renamed from: f */
        public AbstractC1442n mo6696f(Object obj, Object obj2, Comparator comparator) {
            return this;
        }
    }
}
