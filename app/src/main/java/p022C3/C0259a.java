package p022C3;

import android.view.View;
import p049F3.C0485d;
import p049F3.C0486e;
import p049F3.C0488g;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: C3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0259a extends AbstractRunnableC0260b {
    private static final C0485d pool;

    /* JADX INFO: renamed from: u */
    public static final a f1015u = new a(null);

    /* JADX INFO: renamed from: C3.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C0259a m1097a(C0488g c0488g, float f9, float f10, C0486e c0486e, View view) {
            AbstractC6232n.m31003e(c0488g, "viewPortHandler");
            AbstractC6232n.m31003e(c0486e, "transformer");
            AbstractC6232n.m31003e(view, "view");
            C0259a c0259a = (C0259a) C0259a.pool.m2357e();
            c0259a.m1108m(c0488g);
            c0259a.m1109n(f9);
            c0259a.m1110o(f10);
            c0259a.m1106k(c0486e);
            c0259a.m1107l(view);
            return c0259a;
        }

        /* JADX INFO: renamed from: b */
        public final void m1098b(C0259a c0259a) {
            AbstractC6232n.m31003e(c0259a, "instance");
            C0259a.pool.m2358f(c0259a);
        }

        private a() {
        }
    }

    static {
        C0485d c0485dM2360a = C0485d.f2076g.m2360a(2, new C0259a(null, 0.0f, 0.0f, null, null));
        c0485dM2360a.m2359j(0.5f);
        pool = c0485dM2360a;
    }

    public C0259a(C0488g c0488g, float f9, float f10, C0486e c0486e, View view) {
        super(c0488g, f9, f10, c0486e, view);
    }

    @Override // p049F3.C0485d.b
    /* JADX INFO: renamed from: b */
    public C0485d.b mo1096b() {
        return new C0259a(m1102g(), m1103h(), m1104i(), m1100e(), m1101f());
    }

    @Override // java.lang.Runnable
    public void run() {
        C0488g c0488gM1102g;
        View viewM1101f;
        C0486e c0486eM1100e = m1100e();
        if (c0486eM1100e == null || (c0488gM1102g = m1102g()) == null || (viewM1101f = m1101f()) == null) {
            return;
        }
        m1099d()[0] = m1103h();
        m1099d()[1] = m1104i();
        c0486eM1100e.m2368f(m1099d());
        c0488gM1102g.m2417a(m1099d(), viewM1101f);
        m1105j();
        f1015u.m1098b(this);
    }
}
