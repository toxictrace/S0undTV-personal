package p229Z3;

import p211X3.C2837d;
import p220Y3.C2954a;
import p239a4.AbstractC3261n;
import p386p4.C6896m;

/* JADX INFO: renamed from: Z3.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3100n {

    /* JADX INFO: renamed from: a */
    private final C2837d[] f12811a;

    /* JADX INFO: renamed from: b */
    private final boolean f12812b;

    /* JADX INFO: renamed from: c */
    private final int f12813c;

    /* JADX INFO: renamed from: Z3.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private InterfaceC3098l f12814a;

        /* JADX INFO: renamed from: c */
        private C2837d[] f12816c;

        /* JADX INFO: renamed from: b */
        private boolean f12815b = true;

        /* JADX INFO: renamed from: d */
        private int f12817d = 0;

        /* synthetic */ a(AbstractC3074P abstractC3074P) {
        }

        /* JADX INFO: renamed from: a */
        public AbstractC3100n m14169a() {
            AbstractC3261n.m14635b(this.f12814a != null, "execute parameter required");
            return new C3073O(this, this.f12816c, this.f12815b, this.f12817d);
        }

        /* JADX INFO: renamed from: b */
        public a m14170b(InterfaceC3098l interfaceC3098l) {
            this.f12814a = interfaceC3098l;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m14171c(boolean z8) {
            this.f12815b = z8;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m14172d(C2837d... c2837dArr) {
            this.f12816c = c2837dArr;
            return this;
        }
    }

    protected AbstractC3100n(C2837d[] c2837dArr, boolean z8, int i8) {
        this.f12811a = c2837dArr;
        boolean z9 = false;
        if (c2837dArr != null && z8) {
            z9 = true;
        }
        this.f12812b = z9;
        this.f12813c = i8;
    }

    /* JADX INFO: renamed from: a */
    public static a m14164a() {
        return new a(null);
    }

    /* JADX INFO: renamed from: b */
    protected abstract void mo14068b(C2954a.b bVar, C6896m c6896m);

    /* JADX INFO: renamed from: c */
    public boolean m14165c() {
        return this.f12812b;
    }

    /* JADX INFO: renamed from: d */
    public final int m14166d() {
        return this.f12813c;
    }

    /* JADX INFO: renamed from: e */
    public final C2837d[] m14167e() {
        return this.f12811a;
    }
}
