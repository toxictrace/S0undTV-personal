package p135P;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import p408s.C7176p;

/* JADX INFO: renamed from: P.b1 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1887b1 {

    /* JADX INFO: renamed from: a */
    private final g f8180a;

    /* JADX INFO: renamed from: P.b1$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a extends g {

        /* JADX INFO: renamed from: a */
        protected final Window f8181a;

        /* JADX INFO: renamed from: b */
        private final C1866S f8182b;

        a(Window window, C1866S c1866s) {
            this.f8181a = window;
            this.f8182b = c1866s;
        }

        /* JADX INFO: renamed from: f */
        private void m9088f(int i8) {
            if (i8 == 1) {
                m9092g(4);
                m9093h(1024);
            } else if (i8 == 2) {
                m9092g(2);
            } else {
                if (i8 != 8) {
                    return;
                }
                this.f8182b.m8920a();
            }
        }

        @Override // p135P.C1887b1.g
        /* JADX INFO: renamed from: c */
        void mo9089c(int i8) {
            for (int i9 = 1; i9 <= 512; i9 <<= 1) {
                if ((i8 & i9) != 0) {
                    m9088f(i9);
                }
            }
        }

        /* JADX INFO: renamed from: d */
        protected void m9090d(int i8) {
            View decorView = this.f8181a.getDecorView();
            decorView.setSystemUiVisibility(i8 | decorView.getSystemUiVisibility());
        }

        /* JADX INFO: renamed from: e */
        protected void m9091e(int i8) {
            this.f8181a.addFlags(i8);
        }

        /* JADX INFO: renamed from: g */
        protected void m9092g(int i8) {
            View decorView = this.f8181a.getDecorView();
            decorView.setSystemUiVisibility((~i8) & decorView.getSystemUiVisibility());
        }

        /* JADX INFO: renamed from: h */
        protected void m9093h(int i8) {
            this.f8181a.clearFlags(i8);
        }
    }

    /* JADX INFO: renamed from: P.b1$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b extends a {
        b(Window window, C1866S c1866s) {
            super(window, c1866s);
        }

        @Override // p135P.C1887b1.g
        /* JADX INFO: renamed from: b */
        public void mo9094b(boolean z8) {
            if (!z8) {
                m9092g(8192);
                return;
            }
            m9093h(67108864);
            m9091e(Integer.MIN_VALUE);
            m9090d(8192);
        }
    }

    /* JADX INFO: renamed from: P.b1$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c extends b {
        c(Window window, C1866S c1866s) {
            super(window, c1866s);
        }

        @Override // p135P.C1887b1.g
        /* JADX INFO: renamed from: a */
        public void mo9095a(boolean z8) {
            if (!z8) {
                m9092g(16);
                return;
            }
            m9093h(134217728);
            m9091e(Integer.MIN_VALUE);
            m9090d(16);
        }
    }

    /* JADX INFO: renamed from: P.b1$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class e extends d {
        e(Window window, C1887b1 c1887b1, C1866S c1866s) {
            super(window, c1887b1, c1866s);
        }

        e(WindowInsetsController windowInsetsController, C1887b1 c1887b1, C1866S c1866s) {
            super(windowInsetsController, c1887b1, c1866s);
        }
    }

    /* JADX INFO: renamed from: P.b1$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class f extends e {
        f(Window window, C1887b1 c1887b1, C1866S c1866s) {
            super(window, c1887b1, c1866s);
        }

        @Override // p135P.C1887b1.d, p135P.C1887b1.g
        /* JADX INFO: renamed from: a */
        public void mo9095a(boolean z8) {
            this.f8184b.setSystemBarsAppearance(z8 ? 16 : 0, 16);
        }

        @Override // p135P.C1887b1.d, p135P.C1887b1.g
        /* JADX INFO: renamed from: b */
        public void mo9094b(boolean z8) {
            this.f8184b.setSystemBarsAppearance(z8 ? 8 : 0, 8);
        }

        f(WindowInsetsController windowInsetsController, C1887b1 c1887b1, C1866S c1866s) {
            super(windowInsetsController, c1887b1, c1866s);
        }
    }

    private C1887b1(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f8180a = new f(windowInsetsController, this, new C1866S(windowInsetsController));
        } else {
            this.f8180a = new d(windowInsetsController, this, new C1866S(windowInsetsController));
        }
    }

    /* JADX INFO: renamed from: d */
    public static C1887b1 m9084d(WindowInsetsController windowInsetsController) {
        return new C1887b1(windowInsetsController);
    }

    /* JADX INFO: renamed from: a */
    public void m9085a(boolean z8) {
        this.f8180a.mo9095a(z8);
    }

    /* JADX INFO: renamed from: b */
    public void m9086b(boolean z8) {
        this.f8180a.mo9094b(z8);
    }

    /* JADX INFO: renamed from: c */
    public void m9087c(int i8) {
        this.f8180a.mo9089c(i8);
    }

    /* JADX INFO: renamed from: P.b1$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d extends g {

        /* JADX INFO: renamed from: a */
        final C1887b1 f8183a;

        /* JADX INFO: renamed from: b */
        final WindowInsetsController f8184b;

        /* JADX INFO: renamed from: c */
        final C1866S f8185c;

        /* JADX INFO: renamed from: d */
        private final C7176p f8186d;

        /* JADX INFO: renamed from: e */
        protected Window f8187e;

        d(Window window, C1887b1 c1887b1, C1866S c1866s) {
            this(window.getInsetsController(), c1887b1, c1866s);
            this.f8187e = window;
        }

        /* JADX INFO: renamed from: d */
        private void m9096d(boolean z8, int i8, int i9) {
            if (this.f8187e != null) {
                if (z8) {
                    m9097e(i8);
                    return;
                } else {
                    m9098f(i8);
                    return;
                }
            }
            if (z8) {
                this.f8184b.setSystemBarsAppearance(i9, i9);
            } else {
                this.f8184b.setSystemBarsAppearance(0, i9);
            }
        }

        @Override // p135P.C1887b1.g
        /* JADX INFO: renamed from: a */
        public void mo9095a(boolean z8) {
            m9096d(z8, 16, 16);
        }

        @Override // p135P.C1887b1.g
        /* JADX INFO: renamed from: b */
        public void mo9094b(boolean z8) {
            m9096d(z8, 8192, 8);
        }

        @Override // p135P.C1887b1.g
        /* JADX INFO: renamed from: c */
        void mo9089c(int i8) {
            if ((i8 & 8) != 0) {
                this.f8185c.m8920a();
            }
            this.f8184b.show(i8 & (-9));
        }

        /* JADX INFO: renamed from: e */
        protected void m9097e(int i8) {
            View decorView = this.f8187e.getDecorView();
            decorView.setSystemUiVisibility(i8 | decorView.getSystemUiVisibility());
        }

        /* JADX INFO: renamed from: f */
        protected void m9098f(int i8) {
            View decorView = this.f8187e.getDecorView();
            decorView.setSystemUiVisibility((~i8) & decorView.getSystemUiVisibility());
        }

        d(WindowInsetsController windowInsetsController, C1887b1 c1887b1, C1866S c1866s) {
            this.f8186d = new C7176p();
            this.f8184b = windowInsetsController;
            this.f8183a = c1887b1;
            this.f8185c = c1866s;
        }
    }

    public C1887b1(Window window, View view) {
        C1866S c1866s = new C1866S(view);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 35) {
            this.f8180a = new f(window, this, c1866s);
            return;
        }
        if (i8 >= 30) {
            this.f8180a = new d(window, this, c1866s);
        } else if (i8 >= 26) {
            this.f8180a = new c(window, c1866s);
        } else {
            this.f8180a = new b(window, c1866s);
        }
    }

    /* JADX INFO: renamed from: P.b1$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class g {
        g() {
        }

        /* JADX INFO: renamed from: b */
        public abstract void mo9094b(boolean z8);

        /* JADX INFO: renamed from: c */
        abstract void mo9089c(int i8);

        /* JADX INFO: renamed from: a */
        public void mo9095a(boolean z8) {
        }
    }
}
