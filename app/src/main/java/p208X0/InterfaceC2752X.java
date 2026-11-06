package p208X0;

import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.exoplayer.C3880b;
import p010B0.AbstractC0144e0;
import p055G0.C0627c;
import p055G0.C0628d;
import p086J4.AbstractC1315o;
import p463y0.C7864W;
import p463y0.C7889x;

/* JADX INFO: renamed from: X0.X */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2752X {

    /* JADX INFO: renamed from: X0.X$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final Handler f11508a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC2752X f11509b;

        public a(Handler handler, InterfaceC2752X interfaceC2752X) {
            this.f11508a = interfaceC2752X != null ? (Handler) AbstractC1315o.m5662p(handler) : null;
            this.f11509b = interfaceC2752X;
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m12906d(a aVar, C0627c c0627c) {
            aVar.getClass();
            c0627c.m2872c();
            ((InterfaceC2752X) AbstractC0144e0.m396i(aVar.f11509b)).mo12898q(c0627c);
        }

        /* JADX INFO: renamed from: l */
        public void m12914l(final String str, final long j8, final long j9) {
            Handler handler = this.f11508a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: X0.L
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2752X) AbstractC0144e0.m396i(this.f11480n.f11509b)).mo12896k(str, j8, j9);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: m */
        public void m12915m(final String str) {
            Handler handler = this.f11508a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: X0.M
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2752X) AbstractC0144e0.m396i(this.f11484n.f11509b)).mo12895h(str);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: n */
        public void m12916n(final C0627c c0627c) {
            c0627c.m2872c();
            Handler handler = this.f11508a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: X0.V
                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2752X.a.m12906d(this.f11504n, c0627c);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: o */
        public void m12917o(final int i8, final long j8) {
            Handler handler = this.f11508a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: X0.O
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2752X) AbstractC0144e0.m396i(this.f11488n.f11509b)).mo12897p(i8, j8);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: p */
        public void m12918p(final C0627c c0627c) {
            Handler handler = this.f11508a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: X0.T
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2752X) AbstractC0144e0.m396i(this.f11499n.f11509b)).mo12902z(c0627c);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: q */
        public void m12919q(final C7889x c7889x, final C0628d c0628d) {
            Handler handler = this.f11508a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: X0.U
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2752X) AbstractC0144e0.m396i(this.f11501n.f11509b)).mo12900x(c7889x, c0628d);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: r */
        public void m12920r(final Object obj) {
            if (this.f11508a != null) {
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.f11508a.post(new Runnable() { // from class: X0.P
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2752X) AbstractC0144e0.m396i(this.f11491n.f11509b)).mo12899r(obj, jElapsedRealtime);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: s */
        public void m12921s(final long j8, final int i8) {
            Handler handler = this.f11508a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: X0.Q
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2752X) AbstractC0144e0.m396i(this.f11494n.f11509b)).mo12892B(j8, i8);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: t */
        public void m12922t(final Exception exc) {
            Handler handler = this.f11508a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: X0.S
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2752X) AbstractC0144e0.m396i(this.f11497n.f11509b)).mo12901y(exc);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: u */
        public void m12923u(final C3880b c3880b) {
            Handler handler = this.f11508a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: X0.W
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2752X) AbstractC0144e0.m396i(this.f11506n.f11509b)).mo12894b(c3880b);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: v */
        public void m12924v(final C7864W c7864w) {
            Handler handler = this.f11508a;
            if (handler != null) {
                handler.post(new Runnable() { // from class: X0.N
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC2752X) AbstractC0144e0.m396i(this.f11486n.f11509b)).mo12893a(c7864w);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: B */
    void mo12892B(long j8, int i8);

    /* JADX INFO: renamed from: a */
    void mo12893a(C7864W c7864w);

    /* JADX INFO: renamed from: b */
    void mo12894b(C3880b c3880b);

    /* JADX INFO: renamed from: h */
    void mo12895h(String str);

    /* JADX INFO: renamed from: k */
    void mo12896k(String str, long j8, long j9);

    /* JADX INFO: renamed from: p */
    void mo12897p(int i8, long j8);

    /* JADX INFO: renamed from: q */
    void mo12898q(C0627c c0627c);

    /* JADX INFO: renamed from: r */
    void mo12899r(Object obj, long j8);

    /* JADX INFO: renamed from: x */
    void mo12900x(C7889x c7889x, C0628d c0628d);

    /* JADX INFO: renamed from: y */
    void mo12901y(Exception exc);

    /* JADX INFO: renamed from: z */
    void mo12902z(C0627c c0627c);
}
