package p221Y4;

import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import p283e5.AbstractC5992F;
import p283e5.AbstractC5993G;
import p432u5.InterfaceC7432a;
import p432u5.InterfaceC7433b;

/* JADX INFO: renamed from: Y4.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2966d implements InterfaceC2963a {

    /* JADX INFO: renamed from: c */
    private static final InterfaceC2970h f12433c = new b();

    /* JADX INFO: renamed from: a */
    private final InterfaceC7432a f12434a;

    /* JADX INFO: renamed from: b */
    private final AtomicReference f12435b = new AtomicReference(null);

    /* JADX INFO: renamed from: Y4.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements InterfaceC2970h {
        private b() {
        }

        @Override // p221Y4.InterfaceC2970h
        /* JADX INFO: renamed from: a */
        public File mo13737a() {
            return null;
        }

        @Override // p221Y4.InterfaceC2970h
        /* JADX INFO: renamed from: b */
        public File mo13738b() {
            return null;
        }

        @Override // p221Y4.InterfaceC2970h
        /* JADX INFO: renamed from: c */
        public File mo13739c() {
            return null;
        }

        @Override // p221Y4.InterfaceC2970h
        /* JADX INFO: renamed from: d */
        public AbstractC5992F.a mo13740d() {
            return null;
        }

        @Override // p221Y4.InterfaceC2970h
        /* JADX INFO: renamed from: e */
        public File mo13741e() {
            return null;
        }

        @Override // p221Y4.InterfaceC2970h
        /* JADX INFO: renamed from: f */
        public File mo13742f() {
            return null;
        }

        @Override // p221Y4.InterfaceC2970h
        /* JADX INFO: renamed from: g */
        public File mo13743g() {
            return null;
        }
    }

    public C2966d(InterfaceC7432a interfaceC7432a) {
        this.f12434a = interfaceC7432a;
        interfaceC7432a.mo12306a(new InterfaceC7432a.a() { // from class: Y4.b
            @Override // p432u5.InterfaceC7432a.a
            /* JADX INFO: renamed from: a */
            public final void mo12300a(InterfaceC7433b interfaceC7433b) {
                C2966d.m13736f(this.f12428a, interfaceC7433b);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m13736f(C2966d c2966d, InterfaceC7433b interfaceC7433b) {
        c2966d.getClass();
        C2969g.m13753f().m13754b("Crashlytics native component now available.");
        c2966d.f12435b.set((InterfaceC2963a) interfaceC7433b.get());
    }

    @Override // p221Y4.InterfaceC2963a
    /* JADX INFO: renamed from: a */
    public InterfaceC2970h mo13731a(String str) {
        InterfaceC2963a interfaceC2963a = (InterfaceC2963a) this.f12435b.get();
        return interfaceC2963a == null ? f12433c : interfaceC2963a.mo13731a(str);
    }

    @Override // p221Y4.InterfaceC2963a
    /* JADX INFO: renamed from: b */
    public boolean mo13732b() {
        InterfaceC2963a interfaceC2963a = (InterfaceC2963a) this.f12435b.get();
        return interfaceC2963a != null && interfaceC2963a.mo13732b();
    }

    @Override // p221Y4.InterfaceC2963a
    /* JADX INFO: renamed from: c */
    public boolean mo13733c(String str) {
        InterfaceC2963a interfaceC2963a = (InterfaceC2963a) this.f12435b.get();
        return interfaceC2963a != null && interfaceC2963a.mo13733c(str);
    }

    @Override // p221Y4.InterfaceC2963a
    /* JADX INFO: renamed from: d */
    public void mo13734d(final String str, final String str2, final long j8, final AbstractC5993G abstractC5993G) {
        C2969g.m13753f().m13760i("Deferring native open session: " + str);
        this.f12434a.mo12306a(new InterfaceC7432a.a() { // from class: Y4.c
            @Override // p432u5.InterfaceC7432a.a
            /* JADX INFO: renamed from: a */
            public final void mo12300a(InterfaceC7433b interfaceC7433b) {
                ((InterfaceC2963a) interfaceC7433b.get()).mo13734d(str, str2, j8, abstractC5993G);
            }
        });
    }
}
