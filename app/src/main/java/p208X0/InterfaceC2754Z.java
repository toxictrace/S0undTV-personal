package p208X0;

import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
import p010B0.C0120K;
import p463y0.C7864W;
import p463y0.C7889x;

/* JADX INFO: renamed from: X0.Z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2754Z {

    /* JADX INFO: renamed from: X0.Z$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {

        /* JADX INFO: renamed from: a */
        public static final a f11510a = new C8067a();

        /* JADX INFO: renamed from: X0.Z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class C8067a implements a {
            C8067a() {
            }

            @Override // p208X0.InterfaceC2754Z.a
            /* JADX INFO: renamed from: a */
            public /* synthetic */ void mo12953a(C7864W c7864w) {
                AbstractC2753Y.m12928d(this, c7864w);
            }

            @Override // p208X0.InterfaceC2754Z.a
            /* JADX INFO: renamed from: b */
            public /* synthetic */ void mo12954b() {
                AbstractC2753Y.m12925a(this);
            }

            @Override // p208X0.InterfaceC2754Z.a
            /* JADX INFO: renamed from: c */
            public /* synthetic */ void mo12955c() {
                AbstractC2753Y.m12927c(this);
            }

            @Override // p208X0.InterfaceC2754Z.a
            /* JADX INFO: renamed from: d */
            public /* synthetic */ void mo12956d() {
                AbstractC2753Y.m12926b(this);
            }
        }

        /* JADX INFO: renamed from: a */
        void mo12953a(C7864W c7864w);

        /* JADX INFO: renamed from: b */
        void mo12954b();

        /* JADX INFO: renamed from: c */
        void mo12955c();

        /* JADX INFO: renamed from: d */
        void mo12956d();
    }

    /* JADX INFO: renamed from: X0.Z$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo12957a(long j8);

        /* JADX INFO: renamed from: b */
        void mo12958b();
    }

    /* JADX INFO: renamed from: X0.Z$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c extends Exception {

        /* JADX INFO: renamed from: n */
        public final C7889x f11511n;

        public c(Throwable th, C7889x c7889x) {
            super(th);
            this.f11511n = c7889x;
        }
    }

    /* JADX INFO: renamed from: A */
    void mo12929A();

    /* JADX INFO: renamed from: B */
    boolean mo12930B(C7889x c7889x);

    /* JADX INFO: renamed from: a */
    boolean mo12931a();

    /* JADX INFO: renamed from: b */
    void mo12932b();

    /* JADX INFO: renamed from: c */
    boolean mo12933c();

    /* JADX INFO: renamed from: h */
    void mo12934h(float f9);

    /* JADX INFO: renamed from: i */
    void mo12935i(long j8, long j9);

    /* JADX INFO: renamed from: j */
    Surface mo12936j();

    /* JADX INFO: renamed from: k */
    void mo12937k();

    /* JADX INFO: renamed from: l */
    void mo12938l(int i8, C7889x c7889x, long j8, int i9, List list);

    /* JADX INFO: renamed from: m */
    void mo12939m();

    /* JADX INFO: renamed from: n */
    void mo12940n(long j8);

    /* JADX INFO: renamed from: o */
    void mo12941o(a aVar, Executor executor);

    /* JADX INFO: renamed from: p */
    void mo12942p(InterfaceC2780z interfaceC2780z);

    /* JADX INFO: renamed from: q */
    void mo12943q();

    /* JADX INFO: renamed from: r */
    void mo12944r(int i8);

    /* JADX INFO: renamed from: s */
    void mo12945s();

    /* JADX INFO: renamed from: t */
    void mo12946t(boolean z8);

    /* JADX INFO: renamed from: u */
    void mo12947u(List list);

    /* JADX INFO: renamed from: v */
    void mo12948v(boolean z8);

    /* JADX INFO: renamed from: w */
    boolean mo12949w(boolean z8);

    /* JADX INFO: renamed from: x */
    void mo12950x(Surface surface, C0120K c0120k);

    /* JADX INFO: renamed from: y */
    void mo12951y();

    /* JADX INFO: renamed from: z */
    boolean mo12952z(long j8, b bVar);
}
