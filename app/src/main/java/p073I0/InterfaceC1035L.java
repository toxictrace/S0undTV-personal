package p073I0;

import android.os.Handler;
import androidx.media3.exoplayer.C3880b;
import p010B0.AbstractC0144e0;
import p055G0.C0627c;
import p055G0.C0628d;
import p086J4.AbstractC1315o;
import p463y0.C7889x;

/* JADX INFO: renamed from: I0.L */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1035L {

    /* JADX INFO: renamed from: I0.L$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final Handler f4134a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC1035L f4135b;

        public a(Handler handler, InterfaceC1035L interfaceC1035L) {
            this.f4134a = interfaceC1035L != null ? (Handler) AbstractC1315o.m5662p(handler) : null;
            this.f4135b = interfaceC1035L;
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m4627d(a aVar, C0627c c0627c) {
            aVar.getClass();
            c0627c.m2872c();
            ((InterfaceC1035L) AbstractC0144e0.m396i(aVar.f4135b)).mo4617l(c0627c);
        }

        /* JADX INFO: renamed from: A */
        public void m4638A(final boolean z8) {
            Handler handler = this.f4134a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: I0.K
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1035L) AbstractC0144e0.m396i(this.f4132n.f4135b)).mo4615f(z8);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: B */
        public void m4639B(final int i8, final long j8, final long j9) {
            Handler handler = this.f4134a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: I0.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1035L) AbstractC0144e0.m396i(this.f4387n.f4135b)).mo4610A(i8, j8, j9);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: o */
        public void m4640o(final Exception exc) {
            Handler handler = this.f4134a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: I0.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1035L) AbstractC0144e0.m396i(this.f4383n.f4135b)).mo4623w(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: p */
        public void m4641p(final C3880b c3880b) {
            Handler handler = this.f4134a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: I0.H
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1035L) AbstractC0144e0.m396i(this.f4096n.f4135b)).mo4611D(c3880b);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: q */
        public void m4642q(final int i8) {
            Handler handler = this.f4134a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: I0.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1035L) AbstractC0144e0.m396i(this.f4385n.f4135b)).mo4614e(i8);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: r */
        public void m4643r(final Exception exc) {
            Handler handler = this.f4134a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: I0.F
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1035L) AbstractC0144e0.m396i(this.f4090n.f4135b)).mo4616g(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: s */
        public void m4644s(final InterfaceC1037M.c cVar) {
            Handler handler = this.f4134a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: I0.J
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1035L) AbstractC0144e0.m396i(this.f4125n.f4135b)).mo4613d(cVar);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: t */
        public void m4645t(final InterfaceC1037M.c cVar) {
            Handler handler = this.f4134a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: I0.B
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1035L) AbstractC0144e0.m396i(this.f3970n.f4135b)).mo4612c(cVar);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: u */
        public void m4646u(final String str, final long j8, final long j9) {
            Handler handler = this.f4134a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: I0.C
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1035L) AbstractC0144e0.m396i(this.f3973n.f4135b)).mo4620o(str, j8, j9);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: v */
        public void m4647v(final String str) {
            Handler handler = this.f4134a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: I0.D
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1035L) AbstractC0144e0.m396i(this.f3978n.f4135b)).mo4619n(str);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: w */
        public void m4648w(final C0627c c0627c) {
            c0627c.m2872c();
            Handler handler = this.f4134a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: I0.I
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1035L.a.m4627d(this.f4102n, c0627c);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: x */
        public void m4649x(final C0627c c0627c) {
            Handler handler = this.f4134a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: I0.E
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1035L) AbstractC0144e0.m396i(this.f4072n.f4135b)).mo4618m(c0627c);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: y */
        public void m4650y(final C7889x c7889x, final C0628d c0628d) {
            Handler handler = this.f4134a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: I0.G
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1035L) AbstractC0144e0.m396i(this.f4092n.f4135b)).mo4622v(c7889x, c0628d);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: z */
        public void m4651z(final long j8) {
            Handler handler = this.f4134a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: I0.A
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC1035L) AbstractC0144e0.m396i(this.f3966n.f4135b)).mo4621t(j8);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: A */
    void mo4610A(int i8, long j8, long j9);

    /* JADX INFO: renamed from: D */
    void mo4611D(C3880b c3880b);

    /* JADX INFO: renamed from: c */
    void mo4612c(InterfaceC1037M.c cVar);

    /* JADX INFO: renamed from: d */
    void mo4613d(InterfaceC1037M.c cVar);

    /* JADX INFO: renamed from: e */
    void mo4614e(int i8);

    /* JADX INFO: renamed from: f */
    void mo4615f(boolean z8);

    /* JADX INFO: renamed from: g */
    void mo4616g(Exception exc);

    /* JADX INFO: renamed from: l */
    void mo4617l(C0627c c0627c);

    /* JADX INFO: renamed from: m */
    void mo4618m(C0627c c0627c);

    /* JADX INFO: renamed from: n */
    void mo4619n(String str);

    /* JADX INFO: renamed from: o */
    void mo4620o(String str, long j8, long j9);

    /* JADX INFO: renamed from: t */
    void mo4621t(long j8);

    /* JADX INFO: renamed from: v */
    void mo4622v(C7889x c7889x, C0628d c0628d);

    /* JADX INFO: renamed from: w */
    void mo4623w(Exception exc);
}
