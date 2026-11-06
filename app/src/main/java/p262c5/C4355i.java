package p262c5;

import android.os.Looper;
import java.util.concurrent.ExecutorService;
import p221Y4.C2969g;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6230l;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: c5.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4355i {

    /* JADX INFO: renamed from: e */
    public static final a f20250e = new a(null);

    /* JADX INFO: renamed from: f */
    private static boolean f20251f;

    /* JADX INFO: renamed from: a */
    public final ExecutorC4351e f20252a;

    /* JADX INFO: renamed from: b */
    public final ExecutorC4351e f20253b;

    /* JADX INFO: renamed from: c */
    public final ExecutorC4351e f20254c;

    /* JADX INFO: renamed from: d */
    public final ExecutorC4351e f20255d;

    /* JADX INFO: renamed from: c5.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: c5.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        /* synthetic */ class C8112a extends AbstractC6230l implements InterfaceC6112a {
            C8112a(Object obj) {
                super(0, obj, a.class, "isBackgroundThread", "isBackgroundThread()Z", 0);
            }

            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public final Boolean mo1354c() {
                return Boolean.valueOf(((a) this.f27864o).m22796p());
            }
        }

        /* JADX INFO: renamed from: c5.i$a$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        /* synthetic */ class b extends AbstractC6230l implements InterfaceC6112a {
            b(Object obj) {
                super(0, obj, a.class, "isBlockingThread", "isBlockingThread()Z", 0);
            }

            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public final Boolean mo1354c() {
                return Boolean.valueOf(((a) this.f27864o).m22797q());
            }
        }

        /* JADX INFO: renamed from: c5.i$a$c */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        /* synthetic */ class c extends AbstractC6230l implements InterfaceC6112a {
            c(Object obj) {
                super(0, obj, a.class, "isNotMainThread", "isNotMainThread()Z", 0);
            }

            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public final Boolean mo1354c() {
                return Boolean.valueOf(((a) this.f27864o).m22798r());
            }
        }

        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public static final String m22791h() {
            return "Must be called on a background thread, was called on " + C4355i.f20250e.m22795o() + '.';
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public static final String m22792j() {
            return "Must be called on a blocking thread, was called on " + C4355i.f20250e.m22795o() + '.';
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public static final String m22793l() {
            return "Must not be called on a main thread, was called on " + C4355i.f20250e.m22795o() + '.';
        }

        /* JADX INFO: renamed from: m */
        private final void m22794m(InterfaceC6112a interfaceC6112a, InterfaceC6112a interfaceC6112a2) {
            if (((Boolean) interfaceC6112a.mo1354c()).booleanValue()) {
                return;
            }
            C2969g.m13753f().m13754b((String) interfaceC6112a2.mo1354c());
            m22802n();
        }

        /* JADX INFO: renamed from: o */
        private final String m22795o() {
            return Thread.currentThread().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public final boolean m22796p() {
            String strM22795o = m22795o();
            AbstractC6232n.m31002d(strM22795o, "<get-threadName>(...)");
            return AbstractC6817n.m32523T(strM22795o, "Firebase Background Thread #", false, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public final boolean m22797q() {
            String strM22795o = m22795o();
            AbstractC6232n.m31002d(strM22795o, "<get-threadName>(...)");
            return AbstractC6817n.m32523T(strM22795o, "Firebase Blocking Thread #", false, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public final boolean m22798r() {
            return !Looper.getMainLooper().isCurrentThread();
        }

        /* JADX INFO: renamed from: g */
        public final void m22799g() {
            m22794m(new C8112a(this), new InterfaceC6112a() { // from class: c5.f
                @Override // p295f7.InterfaceC6112a
                /* JADX INFO: renamed from: c */
                public final Object mo1354c() {
                    return C4355i.a.m22791h();
                }
            });
        }

        /* JADX INFO: renamed from: i */
        public final void m22800i() {
            m22794m(new b(this), new InterfaceC6112a() { // from class: c5.h
                @Override // p295f7.InterfaceC6112a
                /* JADX INFO: renamed from: c */
                public final Object mo1354c() {
                    return C4355i.a.m22792j();
                }
            });
        }

        /* JADX INFO: renamed from: k */
        public final void m22801k() {
            m22794m(new c(this), new InterfaceC6112a() { // from class: c5.g
                @Override // p295f7.InterfaceC6112a
                /* JADX INFO: renamed from: c */
                public final Object mo1354c() {
                    return C4355i.a.m22793l();
                }
            });
        }

        /* JADX INFO: renamed from: n */
        public final boolean m22802n() {
            return C4355i.f20251f;
        }

        /* JADX INFO: renamed from: s */
        public final void m22803s(boolean z8) {
            C4355i.f20251f = z8;
        }

        private a() {
        }
    }

    public C4355i(ExecutorService executorService, ExecutorService executorService2) {
        AbstractC6232n.m31003e(executorService, "backgroundExecutorService");
        AbstractC6232n.m31003e(executorService2, "blockingExecutorService");
        this.f20252a = new ExecutorC4351e(executorService);
        this.f20253b = new ExecutorC4351e(executorService);
        this.f20254c = new ExecutorC4351e(executorService);
        this.f20255d = new ExecutorC4351e(executorService2);
    }

    /* JADX INFO: renamed from: c */
    public static final void m22781c() {
        f20250e.m22799g();
    }

    /* JADX INFO: renamed from: d */
    public static final void m22782d() {
        f20250e.m22800i();
    }

    /* JADX INFO: renamed from: e */
    public static final void m22783e() {
        f20250e.m22801k();
    }

    /* JADX INFO: renamed from: f */
    public static final void m22784f(boolean z8) {
        f20250e.m22803s(z8);
    }
}
