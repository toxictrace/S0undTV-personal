package androidx.leanback.widget;

/* JADX INFO: renamed from: androidx.leanback.widget.K */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3683K {

    /* JADX INFO: renamed from: a */
    private a[] f16592a = {new a()};

    /* JADX INFO: renamed from: androidx.leanback.widget.K$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        int f16593a = -1;

        /* JADX INFO: renamed from: b */
        int f16594b = -1;

        /* JADX INFO: renamed from: c */
        int f16595c = 0;

        /* JADX INFO: renamed from: d */
        float f16596d = 50.0f;

        /* JADX INFO: renamed from: e */
        boolean f16597e = false;

        /* JADX INFO: renamed from: f */
        private boolean f16598f;

        /* JADX INFO: renamed from: a */
        public final int m18332a() {
            int i8 = this.f16594b;
            return i8 != -1 ? i8 : this.f16593a;
        }

        /* JADX INFO: renamed from: b */
        public final int m18333b() {
            return this.f16595c;
        }

        /* JADX INFO: renamed from: c */
        public final float m18334c() {
            return this.f16596d;
        }

        /* JADX INFO: renamed from: d */
        public final int m18335d() {
            return this.f16593a;
        }

        /* JADX INFO: renamed from: e */
        public boolean m18336e() {
            return this.f16598f;
        }

        /* JADX INFO: renamed from: f */
        public final void m18337f(boolean z8) {
            this.f16598f = z8;
        }

        /* JADX INFO: renamed from: g */
        public final void m18338g(int i8) {
            this.f16594b = i8;
        }

        /* JADX INFO: renamed from: h */
        public final void m18339h(int i8) {
            this.f16595c = i8;
        }

        /* JADX INFO: renamed from: i */
        public final void m18340i(float f9) {
            if ((f9 < 0.0f || f9 > 100.0f) && f9 != -1.0f) {
                throw new IllegalArgumentException();
            }
            this.f16596d = f9;
        }

        /* JADX INFO: renamed from: j */
        public final void m18341j(boolean z8) {
            this.f16597e = z8;
        }

        /* JADX INFO: renamed from: k */
        public final void m18342k(int i8) {
            this.f16593a = i8;
        }
    }

    /* JADX INFO: renamed from: a */
    public a[] m18330a() {
        return this.f16592a;
    }

    /* JADX INFO: renamed from: b */
    public void m18331b(a[] aVarArr) {
        if (aVarArr == null || aVarArr.length < 1) {
            throw new IllegalArgumentException();
        }
        this.f16592a = aVarArr;
    }
}
