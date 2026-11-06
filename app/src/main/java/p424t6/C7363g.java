package p424t6;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import p186U5.AbstractC2560k;
import p415s6.AbstractC7268s;
import p415s6.C7266q;

/* JADX INFO: renamed from: t6.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7363g {

    /* JADX INFO: renamed from: n */
    private static final String f31841n = "g";

    /* JADX INFO: renamed from: a */
    private C7367k f31842a;

    /* JADX INFO: renamed from: b */
    private C7366j f31843b;

    /* JADX INFO: renamed from: c */
    private C7364h f31844c;

    /* JADX INFO: renamed from: d */
    private Handler f31845d;

    /* JADX INFO: renamed from: e */
    private C7369m f31846e;

    /* JADX INFO: renamed from: h */
    private Handler f31849h;

    /* JADX INFO: renamed from: f */
    private boolean f31847f = false;

    /* JADX INFO: renamed from: g */
    private boolean f31848g = true;

    /* JADX INFO: renamed from: i */
    private C7365i f31850i = new C7365i();

    /* JADX INFO: renamed from: j */
    private Runnable f31851j = new a();

    /* JADX INFO: renamed from: k */
    private Runnable f31852k = new b();

    /* JADX INFO: renamed from: l */
    private Runnable f31853l = new c();

    /* JADX INFO: renamed from: m */
    private Runnable f31854m = new d();

    /* JADX INFO: renamed from: t6.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(C7363g.f31841n, "Opening camera");
                C7363g.this.f31844c.m34668l();
            } catch (Exception e9) {
                C7363g.this.m34640q(e9);
                Log.e(C7363g.f31841n, "Failed to open camera", e9);
            }
        }
    }

    /* JADX INFO: renamed from: t6.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(C7363g.f31841n, "Configuring camera");
                C7363g.this.f31844c.m34663e();
                if (C7363g.this.f31845d != null) {
                    C7363g.this.f31845d.obtainMessage(AbstractC2560k.f10888j, C7363g.this.m34639o()).sendToTarget();
                }
            } catch (Exception e9) {
                C7363g.this.m34640q(e9);
                Log.e(C7363g.f31841n, "Failed to configure camera", e9);
            }
        }
    }

    /* JADX INFO: renamed from: t6.g$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(C7363g.f31841n, "Starting preview");
                C7363g.this.f31844c.m34672s(C7363g.this.f31843b);
                C7363g.this.f31844c.m34674u();
            } catch (Exception e9) {
                C7363g.this.m34640q(e9);
                Log.e(C7363g.f31841n, "Failed to start preview", e9);
            }
        }
    }

    /* JADX INFO: renamed from: t6.g$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Log.d(C7363g.f31841n, "Closing camera");
                C7363g.this.f31844c.m34675v();
                C7363g.this.f31844c.m34662d();
            } catch (Exception e9) {
                Log.e(C7363g.f31841n, "Failed to close camera", e9);
            }
            C7363g.this.f31848g = true;
            C7363g.this.f31845d.sendEmptyMessage(AbstractC2560k.f10881c);
            C7363g.this.f31842a.m34692b();
        }
    }

    public C7363g(Context context) {
        AbstractC7268s.m34090a();
        this.f31842a = C7367k.m34690d();
        C7364h c7364h = new C7364h(context);
        this.f31844c = c7364h;
        c7364h.m34670o(this.f31850i);
        this.f31849h = new Handler();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m34630c(final C7363g c7363g, final InterfaceC7372p interfaceC7372p) {
        if (c7363g.f31847f) {
            c7363g.f31842a.m34693c(new Runnable() { // from class: t6.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f31839n.f31844c.m34669m(interfaceC7372p);
                }
            });
        } else {
            Log.d(f31841n, "Camera is closed, not requesting preview");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public C7266q m34639o() {
        return this.f31844c.m34665h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m34640q(Exception exc) {
        Handler handler = this.f31845d;
        if (handler != null) {
            handler.obtainMessage(AbstractC2560k.f10882d, exc).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: z */
    private void m34641z() {
        if (!this.f31847f) {
            throw new IllegalStateException("CameraInstance is not open");
        }
    }

    /* JADX INFO: renamed from: l */
    public void m34642l() {
        AbstractC7268s.m34090a();
        if (this.f31847f) {
            this.f31842a.m34693c(this.f31854m);
        } else {
            this.f31848g = true;
        }
        this.f31847f = false;
    }

    /* JADX INFO: renamed from: m */
    public void m34643m() {
        AbstractC7268s.m34090a();
        m34641z();
        this.f31842a.m34693c(this.f31852k);
    }

    /* JADX INFO: renamed from: n */
    public C7369m m34644n() {
        return this.f31846e;
    }

    /* JADX INFO: renamed from: p */
    public boolean m34645p() {
        return this.f31848g;
    }

    /* JADX INFO: renamed from: r */
    public void m34646r() {
        AbstractC7268s.m34090a();
        this.f31847f = true;
        this.f31848g = false;
        this.f31842a.m34694e(this.f31851j);
    }

    /* JADX INFO: renamed from: s */
    public void m34647s(final InterfaceC7372p interfaceC7372p) {
        this.f31849h.post(new Runnable() { // from class: t6.d
            @Override // java.lang.Runnable
            public final void run() {
                C7363g.m34630c(this.f31835n, interfaceC7372p);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public void m34648t(C7365i c7365i) {
        if (this.f31847f) {
            return;
        }
        this.f31850i = c7365i;
        this.f31844c.m34670o(c7365i);
    }

    /* JADX INFO: renamed from: u */
    public void m34649u(C7369m c7369m) {
        this.f31846e = c7369m;
        this.f31844c.m34671q(c7369m);
    }

    /* JADX INFO: renamed from: v */
    public void m34650v(Handler handler) {
        this.f31845d = handler;
    }

    /* JADX INFO: renamed from: w */
    public void m34651w(C7366j c7366j) {
        this.f31843b = c7366j;
    }

    /* JADX INFO: renamed from: x */
    public void m34652x(final boolean z8) {
        AbstractC7268s.m34090a();
        if (this.f31847f) {
            this.f31842a.m34693c(new Runnable() { // from class: t6.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f31837n.f31844c.m34673t(z8);
                }
            });
        }
    }

    /* JADX INFO: renamed from: y */
    public void m34653y() {
        AbstractC7268s.m34090a();
        m34641z();
        this.f31842a.m34693c(this.f31853l);
    }
}
