package p135P;

import android.annotation.SuppressLint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import p054G.C0578d;
import p126O.AbstractC1765c;
import p126O.AbstractC1770h;

/* JADX INFO: renamed from: P.y0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1935y0 {

    /* JADX INFO: renamed from: b */
    public static final C1935y0 f8276b;

    /* JADX INFO: renamed from: a */
    private final r f8277a;

    /* JADX INFO: renamed from: P.y0$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d extends c {
        d() {
        }

        @Override // p135P.C1935y0.i
        /* JADX INFO: renamed from: d */
        void mo9296d(int i8, C0578d c0578d) {
            this.f8285f.setInsets(t.m9342a(i8), c0578d.m2723f());
        }

        d(C1935y0 c1935y0) {
            super(c1935y0);
        }
    }

    /* JADX INFO: renamed from: P.y0$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class e extends d {
        e() {
        }

        e(C1935y0 c1935y0) {
            super(c1935y0);
        }
    }

    /* JADX INFO: renamed from: P.y0$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class f extends e {
        f() {
        }

        @Override // p135P.C1935y0.d, p135P.C1935y0.i
        /* JADX INFO: renamed from: d */
        void mo9296d(int i8, C0578d c0578d) {
            this.f8285f.setInsets(u.m9343a(i8), c0578d.m2723f());
        }

        f(C1935y0 c1935y0) {
            super(c1935y0);
        }
    }

    /* JADX INFO: renamed from: P.y0$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class h extends g {
        h() {
        }

        h(C1935y0 c1935y0) {
            super(c1935y0);
        }
    }

    /* JADX INFO: renamed from: P.y0$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class i {

        /* JADX INFO: renamed from: a */
        private final C1935y0 f8288a;

        /* JADX INFO: renamed from: b */
        C0578d[] f8289b;

        /* JADX INFO: renamed from: c */
        C1926u f8290c;

        /* JADX INFO: renamed from: d */
        Rect[][] f8291d;

        /* JADX INFO: renamed from: e */
        Rect[][] f8292e;

        i() {
            this(new C1935y0((C1935y0) null));
        }

        /* JADX INFO: renamed from: a */
        protected final void m9298a() {
            C0578d[] c0578dArr = this.f8289b;
            if (c0578dArr != null) {
                C0578d c0578dM9266g = c0578dArr[s.m9337b(1)];
                C0578d c0578dM9266g2 = this.f8289b[s.m9337b(2)];
                if (c0578dM9266g2 == null) {
                    c0578dM9266g2 = this.f8288a.m9266g(2);
                }
                if (c0578dM9266g == null) {
                    c0578dM9266g = this.f8288a.m9266g(1);
                }
                mo9292h(C0578d.m2718a(c0578dM9266g, c0578dM9266g2));
                C0578d c0578d = this.f8289b[s.m9337b(16)];
                if (c0578d != null) {
                    mo9294g(c0578d);
                }
                C0578d c0578d2 = this.f8289b[s.m9337b(32)];
                if (c0578d2 != null) {
                    mo9293e(c0578d2);
                }
                C0578d c0578d3 = this.f8289b[s.m9337b(64)];
                if (c0578d3 != null) {
                    mo9295i(c0578d3);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        abstract C1935y0 mo9290b();

        /* JADX INFO: renamed from: c */
        void mo9297c(C1935y0 c1935y0) {
            for (int i8 = 1; i8 <= 512; i8 <<= 1) {
                List listM9263d = c1935y0.m9263d(i8);
                int iM9337b = s.m9337b(i8);
                this.f8291d[iM9337b] = (Rect[]) listM9263d.toArray(new Rect[listM9263d.size()]);
                if (i8 != 8) {
                    List listM9264e = c1935y0.m9264e(i8);
                    this.f8292e[iM9337b] = (Rect[]) listM9264e.toArray(new Rect[listM9264e.size()]);
                }
            }
        }

        /* JADX INFO: renamed from: d */
        void mo9296d(int i8, C0578d c0578d) {
            if (this.f8289b == null) {
                this.f8289b = new C0578d[10];
            }
            for (int i9 = 1; i9 <= 512; i9 <<= 1) {
                if ((i8 & i9) != 0) {
                    this.f8289b[s.m9337b(i9)] = c0578d;
                }
            }
        }

        /* JADX INFO: renamed from: f */
        abstract void mo9291f(C0578d c0578d);

        /* JADX INFO: renamed from: h */
        abstract void mo9292h(C0578d c0578d);

        i(C1935y0 c1935y0) {
            this.f8291d = new Rect[10][];
            this.f8292e = new Rect[10][];
            this.f8288a = c1935y0;
            mo9297c(c1935y0);
        }

        /* JADX INFO: renamed from: e */
        void mo9293e(C0578d c0578d) {
        }

        /* JADX INFO: renamed from: g */
        void mo9294g(C0578d c0578d) {
        }

        /* JADX INFO: renamed from: i */
        void mo9295i(C0578d c0578d) {
        }
    }

    /* JADX INFO: renamed from: P.y0$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class l extends k {
        l(C1935y0 c1935y0, WindowInsets windowInsets) {
            super(c1935y0, windowInsets);
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: a */
        C1935y0 mo9331a() {
            return C1935y0.m9255C(this.f8298c.consumeDisplayCutout());
        }

        @Override // p135P.C1935y0.j, p135P.C1935y0.r
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return Objects.equals(this.f8298c, lVar.f8298c) && Objects.equals(this.f8302g, lVar.f8302g) && j.m9306K(this.f8303h, lVar.f8303h);
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: h */
        C1924t mo9332h() {
            return C1924t.m9228e(this.f8298c.getDisplayCutout());
        }

        @Override // p135P.C1935y0.r
        public int hashCode() {
            return this.f8298c.hashCode();
        }

        l(C1935y0 c1935y0, l lVar) {
            super(c1935y0, lVar);
        }
    }

    /* JADX INFO: renamed from: P.y0$n */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class n extends m {

        /* JADX INFO: renamed from: w */
        static final C1935y0 f8313w = C1935y0.m9255C(WindowInsets.CONSUMED);

        n(C1935y0 c1935y0, WindowInsets windowInsets) {
            super(c1935y0, windowInsets);
        }

        @Override // p135P.C1935y0.j, p135P.C1935y0.r
        /* JADX INFO: renamed from: i */
        public C0578d mo9314i(int i8) {
            return C0578d.m2722e(this.f8298c.getInsets(t.m9342a(i8)));
        }

        @Override // p135P.C1935y0.j, p135P.C1935y0.r
        /* JADX INFO: renamed from: j */
        public C0578d mo9315j(int i8) {
            return C0578d.m2722e(this.f8298c.getInsetsIgnoringVisibility(t.m9342a(i8)));
        }

        n(C1935y0 c1935y0, n nVar) {
            super(c1935y0, nVar);
        }

        @Override // p135P.C1935y0.j, p135P.C1935y0.r
        /* JADX INFO: renamed from: d */
        final void mo9310d(View view) {
        }
    }

    /* JADX INFO: renamed from: P.y0$o */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class o extends n {
        o(C1935y0 c1935y0, WindowInsets windowInsets) {
            super(c1935y0, windowInsets);
        }

        o(C1935y0 c1935y0, o oVar) {
            super(c1935y0, oVar);
        }
    }

    /* JADX INFO: renamed from: P.y0$p */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class p extends o {

        /* JADX INFO: renamed from: x */
        static final C1935y0 f8314x = C1935y0.m9255C(WindowInsets.CONSUMED);

        p(C1935y0 c1935y0, WindowInsets windowInsets) {
            super(c1935y0, windowInsets);
        }

        @Override // p135P.C1935y0.n, p135P.C1935y0.j, p135P.C1935y0.r
        /* JADX INFO: renamed from: i */
        public C0578d mo9314i(int i8) {
            return C0578d.m2722e(this.f8298c.getInsets(u.m9343a(i8)));
        }

        @Override // p135P.C1935y0.n, p135P.C1935y0.j, p135P.C1935y0.r
        /* JADX INFO: renamed from: j */
        public C0578d mo9315j(int i8) {
            return C0578d.m2722e(this.f8298c.getInsetsIgnoringVisibility(u.m9343a(i8)));
        }

        p(C1935y0 c1935y0, p pVar) {
            super(c1935y0, pVar);
        }

        @Override // p135P.C1935y0.j, p135P.C1935y0.r
        /* JADX INFO: renamed from: p */
        void mo9317p(View view) {
        }
    }

    /* JADX INFO: renamed from: P.y0$q */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class q extends p {
        q(C1935y0 c1935y0, WindowInsets windowInsets) {
            super(c1935y0, windowInsets);
        }

        @Override // p135P.C1935y0.j, p135P.C1935y0.r
        /* JADX INFO: renamed from: f */
        List<Rect> mo9312f(int i8) {
            return this.f8298c.getBoundingRects(u.m9343a(i8));
        }

        @Override // p135P.C1935y0.j, p135P.C1935y0.r
        /* JADX INFO: renamed from: g */
        List<Rect> mo9313g(int i8) {
            return this.f8298c.getBoundingRectsIgnoringVisibility(u.m9343a(i8));
        }

        q(C1935y0 c1935y0, q qVar) {
            super(c1935y0, qVar);
        }

        @Override // p135P.C1935y0.j, p135P.C1935y0.r
        /* JADX INFO: renamed from: q */
        void mo9318q() {
        }
    }

    /* JADX INFO: renamed from: P.y0$s */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class s {
        /* JADX INFO: renamed from: a */
        public static int m9336a() {
            return 8;
        }

        /* JADX INFO: renamed from: b */
        static int m9337b(int i8) {
            if (i8 == 1) {
                return 0;
            }
            if (i8 == 2) {
                return 1;
            }
            if (i8 == 4) {
                return 2;
            }
            if (i8 == 8) {
                return 3;
            }
            if (i8 == 16) {
                return 4;
            }
            if (i8 == 32) {
                return 5;
            }
            if (i8 == 64) {
                return 6;
            }
            if (i8 == 128) {
                return 7;
            }
            if (i8 == 256) {
                return 8;
            }
            if (i8 == 512) {
                return 9;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i8);
        }

        /* JADX INFO: renamed from: c */
        public static int m9338c() {
            return 32;
        }

        /* JADX INFO: renamed from: d */
        public static int m9339d() {
            return 2;
        }

        /* JADX INFO: renamed from: e */
        public static int m9340e() {
            return 519;
        }

        /* JADX INFO: renamed from: f */
        public static int m9341f() {
            return 64;
        }
    }

    /* JADX INFO: renamed from: P.y0$t */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class t {
        /* JADX INFO: renamed from: a */
        static int m9342a(int i8) {
            int iStatusBars;
            int i9 = 0;
            for (int i10 = 1; i10 <= 512; i10 <<= 1) {
                if ((i8 & i10) != 0) {
                    if (i10 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i10 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i10 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i10 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i10 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i10 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i10 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i10 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i9 |= iStatusBars;
                }
            }
            return i9;
        }
    }

    /* JADX INFO: renamed from: P.y0$u */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class u {
        /* JADX INFO: renamed from: a */
        static int m9343a(int i8) {
            int iStatusBars;
            int i9 = 0;
            for (int i10 = 1; i10 <= 512; i10 <<= 1) {
                if ((i8 & i10) != 0) {
                    if (i10 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i10 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i10 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i10 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i10 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i10 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i10 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i10 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    } else if (i10 == 512) {
                        iStatusBars = WindowInsets.Type.systemOverlays();
                    }
                    i9 |= iStatusBars;
                }
            }
            return i9;
        }
    }

    static {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 34) {
            f8276b = p.f8314x;
        } else if (i8 >= 30) {
            f8276b = n.f8313w;
        } else {
            f8276b = r.f8315b;
        }
    }

    private C1935y0(WindowInsets windowInsets) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 35) {
            this.f8277a = new q(this, windowInsets);
            return;
        }
        if (i8 >= 34) {
            this.f8277a = new p(this, windowInsets);
            return;
        }
        if (i8 >= 31) {
            this.f8277a = new o(this, windowInsets);
            return;
        }
        if (i8 >= 30) {
            this.f8277a = new n(this, windowInsets);
            return;
        }
        if (i8 >= 29) {
            this.f8277a = new m(this, windowInsets);
        } else if (i8 >= 28) {
            this.f8277a = new l(this, windowInsets);
        } else {
            this.f8277a = new k(this, windowInsets);
        }
    }

    /* JADX INFO: renamed from: C */
    public static C1935y0 m9255C(WindowInsets windowInsets) {
        return m9256D(windowInsets, null);
    }

    /* JADX INFO: renamed from: D */
    public static C1935y0 m9256D(WindowInsets windowInsets, View view) {
        C1935y0 c1935y0 = new C1935y0((WindowInsets) AbstractC1770h.m8443g(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            c1935y0.m9281w(AbstractC1883a0.m8958A(view));
            c1935y0.m9274o(view.getRootView());
            c1935y0.m9283y(view.getWindowSystemUiVisibility());
        }
        return c1935y0;
    }

    /* JADX INFO: renamed from: q */
    static C0578d m9257q(C0578d c0578d, int i8, int i9, int i10, int i11) {
        int iMax = Math.max(0, c0578d.f2446a - i8);
        int iMax2 = Math.max(0, c0578d.f2447b - i9);
        int iMax3 = Math.max(0, c0578d.f2448c - i10);
        int iMax4 = Math.max(0, c0578d.f2449d - i11);
        return (iMax == i8 && iMax2 == i9 && iMax3 == i10 && iMax4 == i11) ? c0578d : C0578d.m2720c(iMax, iMax2, iMax3, iMax4);
    }

    /* JADX INFO: renamed from: A */
    void m9258A(Rect[][] rectArr) {
        this.f8277a.mo9308B(rectArr);
    }

    /* JADX INFO: renamed from: B */
    public WindowInsets m9259B() {
        r rVar = this.f8277a;
        if (rVar instanceof j) {
            return ((j) rVar).f8298c;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C1935y0 m9260a() {
        return this.f8277a.mo9331a();
    }

    /* JADX INFO: renamed from: b */
    public C1935y0 m9261b() {
        return this.f8277a.mo9326b();
    }

    /* JADX INFO: renamed from: c */
    public C1935y0 m9262c() {
        return this.f8277a.mo9327c();
    }

    /* JADX INFO: renamed from: d */
    public List m9263d(int i8) {
        return this.f8277a.mo9312f(i8);
    }

    /* JADX INFO: renamed from: e */
    public List m9264e(int i8) {
        return this.f8277a.mo9313g(i8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1935y0) {
            return AbstractC1765c.m8430a(this.f8277a, ((C1935y0) obj).f8277a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public C1924t m9265f() {
        return this.f8277a.mo9332h();
    }

    /* JADX INFO: renamed from: g */
    public C0578d m9266g(int i8) {
        return this.f8277a.mo9314i(i8);
    }

    /* JADX INFO: renamed from: h */
    public C0578d m9267h(int i8) {
        return this.f8277a.mo9315j(i8);
    }

    public int hashCode() {
        r rVar = this.f8277a;
        if (rVar == null) {
            return 0;
        }
        return rVar.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public C0578d m9268i() {
        return this.f8277a.mo9328l();
    }

    /* JADX INFO: renamed from: j */
    public int m9269j() {
        return this.f8277a.mo9316n().f2449d;
    }

    /* JADX INFO: renamed from: k */
    public int m9270k() {
        return this.f8277a.mo9316n().f2446a;
    }

    /* JADX INFO: renamed from: l */
    public int m9271l() {
        return this.f8277a.mo9316n().f2448c;
    }

    /* JADX INFO: renamed from: m */
    public int m9272m() {
        return this.f8277a.mo9316n().f2447b;
    }

    /* JADX INFO: renamed from: n */
    public C0578d m9273n() {
        return this.f8277a.mo9316n();
    }

    /* JADX INFO: renamed from: o */
    void m9274o(View view) {
        this.f8277a.mo9310d(view);
        this.f8277a.mo9317p(view);
        this.f8277a.mo9318q();
    }

    /* JADX INFO: renamed from: p */
    public C1935y0 m9275p(int i8, int i9, int i10, int i11) {
        return this.f8277a.mo9319r(i8, i9, i10, i11);
    }

    /* JADX INFO: renamed from: r */
    public boolean m9276r() {
        return this.f8277a.mo9329s();
    }

    /* JADX INFO: renamed from: s */
    public boolean m9277s() {
        return this.f8277a.mo9320t();
    }

    /* JADX INFO: renamed from: t */
    void m9278t(C1926u c1926u) {
        this.f8277a.mo9321u(c1926u);
    }

    /* JADX INFO: renamed from: u */
    void m9279u(C0578d[] c0578dArr) {
        this.f8277a.mo9322v(c0578dArr);
    }

    /* JADX INFO: renamed from: v */
    void m9280v(C0578d c0578d) {
        this.f8277a.mo9323w(c0578d);
    }

    /* JADX INFO: renamed from: w */
    void m9281w(C1935y0 c1935y0) {
        this.f8277a.mo9324x(c1935y0);
    }

    /* JADX INFO: renamed from: x */
    void m9282x(C0578d c0578d) {
        this.f8277a.mo9330y(c0578d);
    }

    /* JADX INFO: renamed from: y */
    void m9283y(int i8) {
        this.f8277a.mo9325z(i8);
    }

    /* JADX INFO: renamed from: z */
    void m9284z(Rect[][] rectArr) {
        this.f8277a.mo9307A(rectArr);
    }

    /* JADX INFO: renamed from: P.y0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b extends i {

        /* JADX INFO: renamed from: h */
        private static Field f8279h = null;

        /* JADX INFO: renamed from: i */
        private static boolean f8280i = false;

        /* JADX INFO: renamed from: j */
        private static Constructor f8281j = null;

        /* JADX INFO: renamed from: k */
        private static boolean f8282k = false;

        /* JADX INFO: renamed from: f */
        private WindowInsets f8283f;

        /* JADX INFO: renamed from: g */
        private C0578d f8284g;

        b() {
            this.f8283f = m9289j();
        }

        /* JADX INFO: renamed from: j */
        private static WindowInsets m9289j() {
            if (!f8280i) {
                try {
                    f8279h = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e9) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e9);
                }
                f8280i = true;
            }
            Field field = f8279h;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e10) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e10);
                }
            }
            if (!f8282k) {
                try {
                    f8281j = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e11) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e11);
                }
                f8282k = true;
            }
            Constructor constructor = f8281j;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e12) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e12);
                }
            }
            return null;
        }

        @Override // p135P.C1935y0.i
        /* JADX INFO: renamed from: b */
        C1935y0 mo9290b() {
            m9298a();
            C1935y0 c1935y0M9255C = C1935y0.m9255C(this.f8283f);
            c1935y0M9255C.m9279u(this.f8289b);
            c1935y0M9255C.m9282x(this.f8284g);
            c1935y0M9255C.m9278t(this.f8290c);
            c1935y0M9255C.m9284z(this.f8291d);
            c1935y0M9255C.m9258A(this.f8292e);
            return c1935y0M9255C;
        }

        @Override // p135P.C1935y0.i
        /* JADX INFO: renamed from: f */
        void mo9291f(C0578d c0578d) {
            this.f8284g = c0578d;
        }

        @Override // p135P.C1935y0.i
        /* JADX INFO: renamed from: h */
        void mo9292h(C0578d c0578d) {
            WindowInsets windowInsets = this.f8283f;
            if (windowInsets != null) {
                this.f8283f = windowInsets.replaceSystemWindowInsets(c0578d.f2446a, c0578d.f2447b, c0578d.f2448c, c0578d.f2449d);
            }
        }

        b(C1935y0 c1935y0) {
            super(c1935y0);
            this.f8283f = c1935y0.m9259B();
        }
    }

    /* JADX INFO: renamed from: P.y0$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c extends i {

        /* JADX INFO: renamed from: f */
        final WindowInsets.Builder f8285f;

        c() {
            this.f8285f = AbstractC1844G0.m8893a();
        }

        @Override // p135P.C1935y0.i
        /* JADX INFO: renamed from: b */
        C1935y0 mo9290b() {
            m9298a();
            C1935y0 c1935y0M9255C = C1935y0.m9255C(this.f8285f.build());
            c1935y0M9255C.m9279u(this.f8289b);
            c1935y0M9255C.m9278t(this.f8290c);
            c1935y0M9255C.m9284z(this.f8291d);
            c1935y0M9255C.m9258A(this.f8292e);
            return c1935y0M9255C;
        }

        @Override // p135P.C1935y0.i
        /* JADX INFO: renamed from: e */
        void mo9293e(C0578d c0578d) {
            this.f8285f.setMandatorySystemGestureInsets(c0578d.m2723f());
        }

        @Override // p135P.C1935y0.i
        /* JADX INFO: renamed from: f */
        void mo9291f(C0578d c0578d) {
            this.f8285f.setStableInsets(c0578d.m2723f());
        }

        @Override // p135P.C1935y0.i
        /* JADX INFO: renamed from: g */
        void mo9294g(C0578d c0578d) {
            this.f8285f.setSystemGestureInsets(c0578d.m2723f());
        }

        @Override // p135P.C1935y0.i
        /* JADX INFO: renamed from: h */
        void mo9292h(C0578d c0578d) {
            this.f8285f.setSystemWindowInsets(c0578d.m2723f());
        }

        @Override // p135P.C1935y0.i
        /* JADX INFO: renamed from: i */
        void mo9295i(C0578d c0578d) {
            this.f8285f.setTappableElementInsets(c0578d.m2723f());
        }

        c(C1935y0 c1935y0) {
            WindowInsets.Builder builderM8893a;
            super(c1935y0);
            WindowInsets windowInsetsM9259B = c1935y0.m9259B();
            if (windowInsetsM9259B != null) {
                builderM8893a = AbstractC1842F0.m8888a(windowInsetsM9259B);
            } else {
                builderM8893a = AbstractC1844G0.m8893a();
            }
            this.f8285f = builderM8893a;
        }
    }

    /* JADX INFO: renamed from: P.y0$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class k extends j {

        /* JADX INFO: renamed from: s */
        private C0578d f8309s;

        k(C1935y0 c1935y0, WindowInsets windowInsets) {
            super(c1935y0, windowInsets);
            this.f8309s = null;
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: b */
        C1935y0 mo9326b() {
            return C1935y0.m9255C(this.f8298c.consumeStableInsets());
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: c */
        C1935y0 mo9327c() {
            return C1935y0.m9255C(this.f8298c.consumeSystemWindowInsets());
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: l */
        final C0578d mo9328l() {
            if (this.f8309s == null) {
                this.f8309s = C0578d.m2720c(this.f8298c.getStableInsetLeft(), this.f8298c.getStableInsetTop(), this.f8298c.getStableInsetRight(), this.f8298c.getStableInsetBottom());
            }
            return this.f8309s;
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: s */
        boolean mo9329s() {
            return this.f8298c.isConsumed();
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: y */
        public void mo9330y(C0578d c0578d) {
            this.f8309s = c0578d;
        }

        k(C1935y0 c1935y0, k kVar) {
            super(c1935y0, kVar);
            this.f8309s = null;
            this.f8309s = kVar.f8309s;
        }
    }

    /* JADX INFO: renamed from: P.y0$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class g extends f {

        /* JADX INFO: renamed from: g */
        private boolean f8286g;

        /* JADX INFO: renamed from: h */
        private boolean f8287h;

        g() {
            this.f8286g = false;
            this.f8287h = false;
        }

        @Override // p135P.C1935y0.f, p135P.C1935y0.d, p135P.C1935y0.i
        /* JADX INFO: renamed from: d */
        void mo9296d(int i8, C0578d c0578d) {
            super.mo9296d(i8, c0578d);
            this.f8286g = true;
        }

        g(C1935y0 c1935y0) {
            super(c1935y0);
            this.f8286g = false;
            this.f8287h = false;
            if (c1935y0.m9276r()) {
                return;
            }
            this.f8286g = true;
            this.f8287h = true;
        }

        @Override // p135P.C1935y0.i
        /* JADX INFO: renamed from: c */
        void mo9297c(C1935y0 c1935y0) {
        }
    }

    /* JADX INFO: renamed from: P.y0$m */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class m extends l {

        /* JADX INFO: renamed from: t */
        private C0578d f8310t;

        /* JADX INFO: renamed from: u */
        private C0578d f8311u;

        /* JADX INFO: renamed from: v */
        private C0578d f8312v;

        m(C1935y0 c1935y0, WindowInsets windowInsets) {
            super(c1935y0, windowInsets);
            this.f8310t = null;
            this.f8311u = null;
            this.f8312v = null;
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: k */
        C0578d mo9333k() {
            if (this.f8311u == null) {
                this.f8311u = C0578d.m2722e(this.f8298c.getMandatorySystemGestureInsets());
            }
            return this.f8311u;
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: m */
        C0578d mo9334m() {
            if (this.f8310t == null) {
                this.f8310t = C0578d.m2722e(this.f8298c.getSystemGestureInsets());
            }
            return this.f8310t;
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: o */
        C0578d mo9335o() {
            if (this.f8312v == null) {
                this.f8312v = C0578d.m2722e(this.f8298c.getTappableElementInsets());
            }
            return this.f8312v;
        }

        @Override // p135P.C1935y0.j, p135P.C1935y0.r
        /* JADX INFO: renamed from: r */
        C1935y0 mo9319r(int i8, int i9, int i10, int i11) {
            return C1935y0.m9255C(this.f8298c.inset(i8, i9, i10, i11));
        }

        m(C1935y0 c1935y0, m mVar) {
            super(c1935y0, mVar);
            this.f8310t = null;
            this.f8311u = null;
            this.f8312v = null;
        }

        @Override // p135P.C1935y0.k, p135P.C1935y0.r
        /* JADX INFO: renamed from: y */
        public void mo9330y(C0578d c0578d) {
        }
    }

    /* JADX INFO: renamed from: P.y0$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class j extends r {

        /* JADX INFO: renamed from: n */
        private static boolean f8293n = false;

        /* JADX INFO: renamed from: o */
        private static Method f8294o;

        /* JADX INFO: renamed from: p */
        private static Class f8295p;

        /* JADX INFO: renamed from: q */
        private static Field f8296q;

        /* JADX INFO: renamed from: r */
        private static Field f8297r;

        /* JADX INFO: renamed from: c */
        final WindowInsets f8298c;

        /* JADX INFO: renamed from: d */
        private C0578d[] f8299d;

        /* JADX INFO: renamed from: e */
        private C0578d f8300e;

        /* JADX INFO: renamed from: f */
        private C1935y0 f8301f;

        /* JADX INFO: renamed from: g */
        C0578d f8302g;

        /* JADX INFO: renamed from: h */
        int f8303h;

        /* JADX INFO: renamed from: i */
        C1926u f8304i;

        /* JADX INFO: renamed from: j */
        int f8305j;

        /* JADX INFO: renamed from: k */
        int f8306k;

        /* JADX INFO: renamed from: l */
        private Rect[][] f8307l;

        /* JADX INFO: renamed from: m */
        private Rect[][] f8308m;

        j(C1935y0 c1935y0, WindowInsets windowInsets) {
            super(c1935y0);
            this.f8300e = null;
            this.f8307l = new Rect[10][];
            this.f8308m = new Rect[10][];
            this.f8298c = windowInsets;
        }

        /* JADX INFO: renamed from: C */
        private C1926u m9299C(View view) {
            Display display;
            if (view == null || (display = view.getDisplay()) == null) {
                return null;
            }
            Point point = new Point();
            display.getRealSize(point);
            if (this.f8316a.m9277s()) {
                return C1926u.m9238a(point.x, point.y, true, 0, 0, 0, 0);
            }
            C1859O c1859oM9224a = AbstractC1920r.m9224a(display, 0);
            C1859O c1859oM9224a2 = AbstractC1920r.m9224a(display, 1);
            C1859O c1859oM9224a3 = AbstractC1920r.m9224a(display, 2);
            C1859O c1859oM9224a4 = AbstractC1920r.m9224a(display, 3);
            return C1926u.m9238a(point.x, point.y, false, c1859oM9224a != null ? c1859oM9224a.m8912b() : 0, c1859oM9224a2 != null ? c1859oM9224a2.m8912b() : 0, c1859oM9224a3 != null ? c1859oM9224a3.m8912b() : 0, c1859oM9224a4 != null ? c1859oM9224a4.m8912b() : 0);
        }

        /* JADX INFO: renamed from: D */
        private static List<Rect> m9300D(Rect[][] rectArr, int i8) {
            Rect[] rectArr2;
            Rect[] rectArr3 = null;
            for (int i9 = 1; i9 <= 512; i9 <<= 1) {
                if ((i8 & i9) != 0 && (rectArr2 = rectArr[s.m9337b(i9)]) != null) {
                    if (rectArr3 == null) {
                        rectArr3 = rectArr2;
                    } else {
                        Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                        System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                        System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                        rectArr3 = rectArr4;
                    }
                }
            }
            return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
        }

        /* JADX INFO: renamed from: E */
        private Rect[] m9301E(C0578d c0578d) {
            ArrayList arrayList = new ArrayList();
            if (c0578d.f2446a != 0) {
                arrayList.add(new Rect(0, 0, c0578d.f2446a, this.f8305j));
            }
            if (c0578d.f2447b != 0) {
                arrayList.add(new Rect(0, 0, this.f8306k, c0578d.f2447b));
            }
            if (c0578d.f2448c != 0) {
                int i8 = this.f8306k;
                arrayList.add(new Rect(i8 - c0578d.f2448c, 0, i8, this.f8305j));
            }
            if (c0578d.f2449d != 0) {
                int i9 = this.f8305j;
                arrayList.add(new Rect(0, i9 - c0578d.f2449d, this.f8306k, i9));
            }
            return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
        }

        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: F */
        private C0578d m9302F(int i8, boolean z8) {
            C0578d c0578dM2718a = C0578d.f2445e;
            for (int i9 = 1; i9 <= 512; i9 <<= 1) {
                if ((i8 & i9) != 0) {
                    c0578dM2718a = C0578d.m2718a(c0578dM2718a, m9309G(i9, z8));
                }
            }
            return c0578dM2718a;
        }

        /* JADX INFO: renamed from: H */
        private C0578d m9303H() {
            C1935y0 c1935y0 = this.f8301f;
            return c1935y0 != null ? c1935y0.m9268i() : C0578d.f2445e;
        }

        /* JADX INFO: renamed from: I */
        private C0578d m9304I(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f8293n) {
                m9305J();
            }
            Method method = f8294o;
            if (method != null && f8295p != null && f8296q != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f8296q.get(f8297r.get(objInvoke));
                    if (rect != null) {
                        return C0578d.m2721d(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e9) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e9.getMessage(), e9);
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        /* JADX INFO: renamed from: J */
        private static void m9305J() {
            try {
                f8294o = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f8295p = cls;
                f8296q = cls.getDeclaredField("mVisibleInsets");
                f8297r = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f8296q.setAccessible(true);
                f8297r.setAccessible(true);
            } catch (ReflectiveOperationException e9) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e9.getMessage(), e9);
            }
            f8293n = true;
        }

        /* JADX INFO: renamed from: K */
        static boolean m9306K(int i8, int i9) {
            return (i8 & 6) == (i9 & 6);
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: A */
        void mo9307A(Rect[][] rectArr) {
            Objects.requireNonNull(rectArr);
            this.f8307l = (Rect[][]) rectArr.clone();
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: B */
        void mo9308B(Rect[][] rectArr) {
            Objects.requireNonNull(rectArr);
            this.f8308m = (Rect[][]) rectArr.clone();
        }

        /* JADX INFO: renamed from: G */
        protected C0578d m9309G(int i8, boolean z8) {
            C0578d c0578dM9268i;
            int i9;
            if (i8 == 1) {
                if (z8) {
                    return C0578d.m2720c(0, Math.max(m9303H().f2447b, mo9316n().f2447b), 0, 0);
                }
                return (this.f8303h & 4) != 0 ? C0578d.f2445e : C0578d.m2720c(0, mo9316n().f2447b, 0, 0);
            }
            if (i8 == 2) {
                if (z8) {
                    C0578d c0578dM9303H = m9303H();
                    C0578d c0578dMo9328l = mo9328l();
                    return C0578d.m2720c(Math.max(c0578dM9303H.f2446a, c0578dMo9328l.f2446a), 0, Math.max(c0578dM9303H.f2448c, c0578dMo9328l.f2448c), Math.max(c0578dM9303H.f2449d, c0578dMo9328l.f2449d));
                }
                if ((this.f8303h & 2) != 0) {
                    return C0578d.f2445e;
                }
                C0578d c0578dMo9316n = mo9316n();
                C1935y0 c1935y0 = this.f8301f;
                c0578dM9268i = c1935y0 != null ? c1935y0.m9268i() : null;
                int iMin = c0578dMo9316n.f2449d;
                if (c0578dM9268i != null) {
                    iMin = Math.min(iMin, c0578dM9268i.f2449d);
                }
                return C0578d.m2720c(c0578dMo9316n.f2446a, 0, c0578dMo9316n.f2448c, iMin);
            }
            if (i8 != 8) {
                if (i8 == 16) {
                    return mo9334m();
                }
                if (i8 == 32) {
                    return mo9333k();
                }
                if (i8 == 64) {
                    return mo9335o();
                }
                if (i8 != 128) {
                    return C0578d.f2445e;
                }
                C1935y0 c1935y1 = this.f8301f;
                C1924t c1924tM9265f = c1935y1 != null ? c1935y1.m9265f() : mo9332h();
                return c1924tM9265f != null ? C0578d.m2720c(c1924tM9265f.m9230b(), c1924tM9265f.m9232d(), c1924tM9265f.m9231c(), c1924tM9265f.m9229a()) : C0578d.f2445e;
            }
            C0578d[] c0578dArr = this.f8299d;
            c0578dM9268i = c0578dArr != null ? c0578dArr[s.m9337b(8)] : null;
            if (c0578dM9268i != null) {
                return c0578dM9268i;
            }
            C0578d c0578dMo9316n2 = mo9316n();
            C0578d c0578dM9303H2 = m9303H();
            int i10 = c0578dMo9316n2.f2449d;
            if (i10 > c0578dM9303H2.f2449d) {
                return C0578d.m2720c(0, 0, 0, i10);
            }
            C0578d c0578d = this.f8302g;
            return (c0578d == null || c0578d.equals(C0578d.f2445e) || (i9 = this.f8302g.f2449d) <= c0578dM9303H2.f2449d) ? C0578d.f2445e : C0578d.m2720c(0, 0, 0, i9);
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: d */
        void mo9310d(View view) {
            this.f8306k = view.getWidth();
            this.f8305j = view.getHeight();
            C0578d c0578dM9304I = m9304I(view);
            if (c0578dM9304I == null) {
                c0578dM9304I = C0578d.f2445e;
            }
            mo9323w(c0578dM9304I);
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: e */
        void mo9311e(C1935y0 c1935y0) {
            c1935y0.m9281w(this.f8301f);
            c1935y0.m9280v(this.f8302g);
            c1935y0.m9283y(this.f8303h);
            c1935y0.m9278t(this.f8304i);
            c1935y0.m9284z(this.f8307l);
            c1935y0.m9258A(this.f8308m);
        }

        @Override // p135P.C1935y0.r
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            j jVar = (j) obj;
            return Objects.equals(this.f8302g, jVar.f8302g) && m9306K(this.f8303h, jVar.f8303h);
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: f */
        List<Rect> mo9312f(int i8) {
            return m9300D(this.f8307l, i8);
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: g */
        List<Rect> mo9313g(int i8) {
            return m9300D(this.f8308m, i8);
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: i */
        public C0578d mo9314i(int i8) {
            return m9302F(i8, false);
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: j */
        public C0578d mo9315j(int i8) {
            return m9302F(i8, true);
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: n */
        final C0578d mo9316n() {
            if (this.f8300e == null) {
                this.f8300e = C0578d.m2720c(this.f8298c.getSystemWindowInsetLeft(), this.f8298c.getSystemWindowInsetTop(), this.f8298c.getSystemWindowInsetRight(), this.f8298c.getSystemWindowInsetBottom());
            }
            return this.f8300e;
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: p */
        void mo9317p(View view) {
            this.f8304i = m9299C(view);
        }

        @Override // p135P.C1935y0.r
        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: q */
        void mo9318q() {
            for (int i8 = 1; i8 <= 512; i8 <<= 1) {
                int iM9337b = s.m9337b(i8);
                this.f8307l[iM9337b] = m9301E(mo9314i(i8));
                if (i8 != 8) {
                    this.f8308m[iM9337b] = m9301E(mo9315j(i8));
                }
            }
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: r */
        C1935y0 mo9319r(int i8, int i9, int i10, int i11) {
            a aVar = new a(C1935y0.m9255C(this.f8298c));
            aVar.m9288d(C1935y0.m9257q(mo9316n(), i8, i9, i10, i11));
            aVar.m9287c(C1935y0.m9257q(mo9328l(), i8, i9, i10, i11));
            return aVar.m9285a();
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: t */
        boolean mo9320t() {
            return this.f8298c.isRound();
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: u */
        public void mo9321u(C1926u c1926u) {
            this.f8304i = c1926u;
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: v */
        public void mo9322v(C0578d[] c0578dArr) {
            this.f8299d = c0578dArr;
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: w */
        void mo9323w(C0578d c0578d) {
            this.f8302g = c0578d;
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: x */
        void mo9324x(C1935y0 c1935y0) {
            this.f8301f = c1935y0;
        }

        @Override // p135P.C1935y0.r
        /* JADX INFO: renamed from: z */
        void mo9325z(int i8) {
            this.f8303h = i8;
        }

        j(C1935y0 c1935y0, j jVar) {
            this(c1935y0, new WindowInsets(jVar.f8298c));
        }
    }

    /* JADX INFO: renamed from: P.y0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final i f8278a;

        public a() {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 36) {
                this.f8278a = new h();
                return;
            }
            if (i8 >= 35) {
                this.f8278a = new g();
                return;
            }
            if (i8 >= 34) {
                this.f8278a = new f();
                return;
            }
            if (i8 >= 31) {
                this.f8278a = new e();
                return;
            }
            if (i8 >= 30) {
                this.f8278a = new d();
            } else if (i8 >= 29) {
                this.f8278a = new c();
            } else {
                this.f8278a = new b();
            }
        }

        /* JADX INFO: renamed from: a */
        public C1935y0 m9285a() {
            return this.f8278a.mo9290b();
        }

        /* JADX INFO: renamed from: b */
        public a m9286b(int i8, C0578d c0578d) {
            this.f8278a.mo9296d(i8, c0578d);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m9287c(C0578d c0578d) {
            this.f8278a.mo9291f(c0578d);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m9288d(C0578d c0578d) {
            this.f8278a.mo9292h(c0578d);
            return this;
        }

        public a(C1935y0 c1935y0) {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 36) {
                this.f8278a = new h(c1935y0);
                return;
            }
            if (i8 >= 35) {
                this.f8278a = new g(c1935y0);
                return;
            }
            if (i8 >= 34) {
                this.f8278a = new f(c1935y0);
                return;
            }
            if (i8 >= 31) {
                this.f8278a = new e(c1935y0);
                return;
            }
            if (i8 >= 30) {
                this.f8278a = new d(c1935y0);
            } else if (i8 >= 29) {
                this.f8278a = new c(c1935y0);
            } else {
                this.f8278a = new b(c1935y0);
            }
        }
    }

    public C1935y0(C1935y0 c1935y0) {
        if (c1935y0 != null) {
            r rVar = c1935y0.f8277a;
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 35 && (rVar instanceof q)) {
                this.f8277a = new q(this, (q) rVar);
            } else if (i8 >= 34 && (rVar instanceof p)) {
                this.f8277a = new p(this, (p) rVar);
            } else if (i8 >= 31 && (rVar instanceof o)) {
                this.f8277a = new o(this, (o) rVar);
            } else if (i8 >= 30 && (rVar instanceof n)) {
                this.f8277a = new n(this, (n) rVar);
            } else if (i8 >= 29 && (rVar instanceof m)) {
                this.f8277a = new m(this, (m) rVar);
            } else if (i8 >= 28 && (rVar instanceof l)) {
                this.f8277a = new l(this, (l) rVar);
            } else if (rVar instanceof k) {
                this.f8277a = new k(this, (k) rVar);
            } else if (rVar instanceof j) {
                this.f8277a = new j(this, (j) rVar);
            } else {
                this.f8277a = new r(this);
            }
            rVar.mo9311e(this);
            return;
        }
        this.f8277a = new r(this);
    }

    /* JADX INFO: renamed from: P.y0$r */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class r {

        /* JADX INFO: renamed from: b */
        static final C1935y0 f8315b = new a().m9285a().m9260a().m9261b().m9262c();

        /* JADX INFO: renamed from: a */
        final C1935y0 f8316a;

        r(C1935y0 c1935y0) {
            this.f8316a = c1935y0;
        }

        /* JADX INFO: renamed from: a */
        C1935y0 mo9331a() {
            return this.f8316a;
        }

        /* JADX INFO: renamed from: b */
        C1935y0 mo9326b() {
            return this.f8316a;
        }

        /* JADX INFO: renamed from: c */
        C1935y0 mo9327c() {
            return this.f8316a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof r)) {
                return false;
            }
            r rVar = (r) obj;
            return mo9320t() == rVar.mo9320t() && mo9329s() == rVar.mo9329s() && AbstractC1765c.m8430a(mo9316n(), rVar.mo9316n()) && AbstractC1765c.m8430a(mo9328l(), rVar.mo9328l()) && AbstractC1765c.m8430a(mo9332h(), rVar.mo9332h());
        }

        /* JADX INFO: renamed from: f */
        List<Rect> mo9312f(int i8) {
            return Collections.EMPTY_LIST;
        }

        /* JADX INFO: renamed from: g */
        List<Rect> mo9313g(int i8) {
            return Collections.EMPTY_LIST;
        }

        /* JADX INFO: renamed from: h */
        C1924t mo9332h() {
            return null;
        }

        public int hashCode() {
            return AbstractC1765c.m8431b(Boolean.valueOf(mo9320t()), Boolean.valueOf(mo9329s()), mo9316n(), mo9328l(), mo9332h());
        }

        /* JADX INFO: renamed from: i */
        C0578d mo9314i(int i8) {
            return C0578d.f2445e;
        }

        /* JADX INFO: renamed from: j */
        C0578d mo9315j(int i8) {
            if ((i8 & 8) == 0) {
                return C0578d.f2445e;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        /* JADX INFO: renamed from: k */
        C0578d mo9333k() {
            return mo9316n();
        }

        /* JADX INFO: renamed from: l */
        C0578d mo9328l() {
            return C0578d.f2445e;
        }

        /* JADX INFO: renamed from: m */
        C0578d mo9334m() {
            return mo9316n();
        }

        /* JADX INFO: renamed from: n */
        C0578d mo9316n() {
            return C0578d.f2445e;
        }

        /* JADX INFO: renamed from: o */
        C0578d mo9335o() {
            return mo9316n();
        }

        /* JADX INFO: renamed from: r */
        C1935y0 mo9319r(int i8, int i9, int i10, int i11) {
            return f8315b;
        }

        /* JADX INFO: renamed from: s */
        boolean mo9329s() {
            return false;
        }

        /* JADX INFO: renamed from: t */
        boolean mo9320t() {
            return false;
        }

        /* JADX INFO: renamed from: q */
        void mo9318q() {
        }

        /* JADX INFO: renamed from: A */
        void mo9307A(Rect[][] rectArr) {
        }

        /* JADX INFO: renamed from: B */
        void mo9308B(Rect[][] rectArr) {
        }

        /* JADX INFO: renamed from: d */
        void mo9310d(View view) {
        }

        /* JADX INFO: renamed from: e */
        void mo9311e(C1935y0 c1935y0) {
        }

        /* JADX INFO: renamed from: p */
        void mo9317p(View view) {
        }

        /* JADX INFO: renamed from: u */
        public void mo9321u(C1926u c1926u) {
        }

        /* JADX INFO: renamed from: v */
        public void mo9322v(C0578d[] c0578dArr) {
        }

        /* JADX INFO: renamed from: w */
        void mo9323w(C0578d c0578d) {
        }

        /* JADX INFO: renamed from: x */
        void mo9324x(C1935y0 c1935y0) {
        }

        /* JADX INFO: renamed from: y */
        public void mo9330y(C0578d c0578d) {
        }

        /* JADX INFO: renamed from: z */
        void mo9325z(int i8) {
        }
    }
}
