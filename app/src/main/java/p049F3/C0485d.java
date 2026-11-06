package p049F3;

import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;

/* JADX INFO: renamed from: F3.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0485d {

    /* JADX INFO: renamed from: g */
    public static final a f2076g = new a(null);

    /* JADX INFO: renamed from: h */
    private static int f2077h;

    /* JADX INFO: renamed from: a */
    private int f2078a;

    /* JADX INFO: renamed from: b */
    private final b f2079b;

    /* JADX INFO: renamed from: c */
    private int f2080c;

    /* JADX INFO: renamed from: d */
    private int f2081d;

    /* JADX INFO: renamed from: e */
    private float f2082e;

    /* JADX INFO: renamed from: f */
    private int f2083f;
    private Object[] objects;

    /* JADX INFO: renamed from: F3.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final synchronized C0485d m2360a(int i8, b bVar) {
            C0485d c0485d;
            AbstractC6232n.m31003e(bVar, "obj");
            c0485d = new C0485d(i8, bVar, null);
            c0485d.f2080c = C0485d.f2077h;
            C0485d.f2077h++;
            return c0485d;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: F3.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class b {

        /* JADX INFO: renamed from: o */
        public static final a f2084o = new a(null);

        /* JADX INFO: renamed from: n */
        private int f2085n = -1;

        /* JADX INFO: renamed from: F3.d$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {
            public /* synthetic */ a(AbstractC6226h abstractC6226h) {
                this();
            }

            private a() {
            }
        }

        /* JADX INFO: renamed from: a */
        public final int m2361a() {
            return this.f2085n;
        }

        /* JADX INFO: renamed from: b */
        public abstract b mo1096b();

        /* JADX INFO: renamed from: c */
        public final void m2362c(int i8) {
            this.f2085n = i8;
        }
    }

    public /* synthetic */ C0485d(int i8, b bVar, AbstractC6226h abstractC6226h) {
        this(i8, bVar);
    }

    /* JADX INFO: renamed from: d */
    private final void m2353d(b bVar) {
        if (bVar.m2361a() == -1) {
            return;
        }
        if (bVar.m2361a() == this.f2080c) {
            throw new IllegalArgumentException("The object passed is already stored in this pool!");
        }
        throw new IllegalArgumentException("The object to recycle already belongs to poolId " + bVar.m2361a() + ".  Object cannot belong to two different pool instances simultaneously!");
    }

    /* JADX INFO: renamed from: g */
    private final void m2354g(float f9) {
        int i8 = this.f2078a;
        int iG = AbstractC6584d.m32093g((int) (i8 * f9), 1, i8);
        for (int i9 = 0; i9 < iG; i9++) {
            this.objects[i9] = this.f2079b.mo1096b();
        }
        this.f2081d = iG - 1;
    }

    /* JADX INFO: renamed from: h */
    static /* synthetic */ void m2355h(C0485d c0485d, float f9, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            f9 = c0485d.f2082e;
        }
        c0485d.m2354g(f9);
    }

    /* JADX INFO: renamed from: i */
    private final void m2356i() {
        int i8 = this.f2078a;
        int i9 = i8 * 2;
        this.f2078a = i9;
        Object[] objArr = new Object[i9];
        for (int i10 = 0; i10 < i8; i10++) {
            objArr[i10] = this.objects[i10];
        }
        this.objects = objArr;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized b m2357e() {
        b bVar;
        try {
            if (this.f2081d == -1 && this.f2082e > 0.0f) {
                m2355h(this, 0.0f, 1, null);
            }
            Object obj = this.objects[this.f2081d];
            AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type T of com.github.mikephil.charting.utils.ObjectPool");
            bVar = (b) obj;
            this.objects[this.f2081d] = null;
            bVar.m2362c(-1);
            this.f2081d--;
        } catch (Throwable th) {
            throw th;
        }
        return bVar;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m2358f(b bVar) {
        try {
            AbstractC6232n.m31003e(bVar, "obj");
            m2353d(bVar);
            int i8 = this.f2081d;
            if (i8 + 1 >= this.f2083f) {
                return;
            }
            int i9 = i8 + 1;
            this.f2081d = i9;
            if (i9 >= this.objects.length) {
                m2356i();
            }
            bVar.m2362c(this.f2080c);
            this.objects[this.f2081d] = bVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m2359j(float f9) {
        this.f2082e = AbstractC6584d.m32092f(f9, 0.0f, 1.0f);
    }

    private C0485d(int i8, b bVar) {
        this.f2078a = i8;
        this.f2079b = bVar;
        this.f2082e = 1.0f;
        if (i8 <= 0) {
            throw new IllegalArgumentException("Object Pool must be instantiated with a capacity greater than 0!");
        }
        this.objects = new Object[i8];
        m2355h(this, 0.0f, 1, null);
        this.f2083f = 4096;
    }
}
