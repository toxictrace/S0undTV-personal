package p478z6;

import androidx.activity.AbstractC3325r;
import androidx.media3.exoplayer.hls.C3898d;
import java.util.Iterator;
import java.util.List;
import p010B0.AbstractC0144e0;
import p082J0.InterfaceC1183A;
import p086J4.InterfaceC1321u;
import p100L0.C1519f;
import p145Q0.AbstractC2038F;
import p145Q0.AbstractC2097t0;
import p145Q0.AbstractC2100w;
import p145Q0.InterfaceC2039G;
import p181U0.InterfaceC2518m;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;
import p446w1.InterfaceC7679t;
import p463y0.AbstractC7856N;
import p463y0.C7843A;

/* JADX INFO: renamed from: z6.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8009g extends AbstractC2097t0 {

    /* JADX INFO: renamed from: m */
    private static final a f35481m = new a(null);

    /* JADX INFO: renamed from: z6.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: z6.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements InterfaceC2039G.a {

        /* JADX INFO: renamed from: a */
        private final InterfaceC2039G.a f35482a;

        public b(InterfaceC2039G.a aVar) {
            AbstractC6232n.m31003e(aVar, "factory");
            this.f35482a = aVar;
        }

        @Override // p145Q0.InterfaceC2039G.a
        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC2039G.a mo9679b(int i8) {
            return AbstractC2038F.m9663b(this, i8);
        }

        @Override // p145Q0.InterfaceC2039G.a
        /* JADX INFO: renamed from: c */
        public /* synthetic */ InterfaceC2039G.a mo9680c(boolean z8) {
            return AbstractC2038F.m9662a(this, z8);
        }

        @Override // p145Q0.InterfaceC2039G.a
        /* JADX INFO: renamed from: d */
        public InterfaceC2039G mo9681d(C7843A c7843a) {
            AbstractC6232n.m31003e(c7843a, "mediaItem");
            InterfaceC2039G interfaceC2039GMo9681d = this.f35482a.mo9681d(c7843a);
            AbstractC6232n.m31002d(interfaceC2039GMo9681d, "createMediaSource(...)");
            return new C8009g(interfaceC2039GMo9681d);
        }

        @Override // p145Q0.InterfaceC2039G.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public b mo9683f(InterfaceC1321u interfaceC1321u) {
            AbstractC6232n.m31003e(interfaceC1321u, "downloadExecutor");
            this.f35482a.mo9683f(interfaceC1321u);
            return this;
        }

        @Override // p145Q0.InterfaceC2039G.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public b mo9682e(InterfaceC1183A interfaceC1183A) {
            AbstractC6232n.m31003e(interfaceC1183A, "drmSessionManagerProvider");
            this.f35482a.mo9682e(interfaceC1183A);
            return this;
        }

        @Override // p145Q0.InterfaceC2039G.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public b mo9684g(InterfaceC2518m interfaceC2518m) {
            AbstractC6232n.m31003e(interfaceC2518m, "loadErrorHandlingPolicy");
            this.f35482a.mo9684g(interfaceC2518m);
            return this;
        }

        @Override // p145Q0.InterfaceC2039G.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public b mo9678a(InterfaceC7679t.a aVar) {
            AbstractC6232n.m31003e(aVar, "subtitleParserFactory");
            this.f35482a.mo9678a(aVar);
            return this;
        }
    }

    /* JADX INFO: renamed from: z6.g$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c extends AbstractC2100w {

        /* JADX INFO: renamed from: f */
        private final C7843A.g f35483f;

        /* JADX INFO: renamed from: g */
        private final long f35484g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC7856N abstractC7856N) {
            super(abstractC7856N);
            AbstractC6232n.m31003e(abstractC7856N, "timeline");
            this.f35483f = m37552t();
            this.f35484g = m37551s();
        }

        /* JADX INFO: renamed from: s */
        private final long m37551s() {
            if (this.f9020e.mo9640p() != 1) {
                return 0L;
            }
            AbstractC7856N.c cVarM36845n = this.f9020e.m36845n(0, new AbstractC7856N.c());
            AbstractC6232n.m31002d(cVarM36845n, "getWindow(...)");
            C7843A.g gVar = this.f35483f;
            if (gVar == null) {
                gVar = cVarM36845n.f34531j;
            }
            long j8 = gVar != null ? gVar.f34266a : -9223372036854775807L;
            if (!cVarM36845n.m36873f() || cVarM36845n.f34527f == -9223372036854775807L || j8 == -9223372036854775807L || cVarM36845n.f34533l == -9223372036854775807L || cVarM36845n.f34534m == -9223372036854775807L) {
                return 0L;
            }
            return AbstractC6584d.m32094h(AbstractC0144e0.m365W0((cVarM36845n.m36868a() - cVarM36845n.f34527f) - j8), 0L, cVarM36845n.f34534m) - cVarM36845n.f34533l;
        }

        /* JADX WARN: Code duplicated, block: B:34:0x0076  */
        /* JADX INFO: renamed from: t */
        private final C7843A.g m37552t() {
            C1519f c1519f;
            if (this.f9020e.mo9640p() != 1) {
                return null;
            }
            AbstractC7856N.c cVarM36845n = this.f9020e.m36845n(0, new AbstractC7856N.c());
            AbstractC6232n.m31002d(cVarM36845n, "getWindow(...)");
            C7843A.g gVar = cVarM36845n.f34531j;
            if (gVar == null) {
                return null;
            }
            Object obj = cVarM36845n.f34525d;
            C3898d c3898d = obj instanceof C3898d ? (C3898d) obj : null;
            if (c3898d != null && (c1519f = c3898d.f17819b) != null && !c1519f.f6235o && !c1519f.f6238r.isEmpty()) {
                List list = c1519f.f6238r;
                AbstractC6232n.m31002d(list, "segments");
                if (!AbstractC3325r.m14835a(list) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (AbstractC6232n.m30999a(((C1519f.f) it.next()).f6294y, "prefetch")) {
                        }
                    }
                    if (gVar.f34266a < 6000) {
                        return gVar.m36627a().m36638k(6000L).m36633f();
                    }
                } else if (gVar.f34266a < 6000) {
                    return gVar.m36627a().m36638k(6000L).m36633f();
                }
            }
            return null;
        }

        @Override // p145Q0.AbstractC2100w, p463y0.AbstractC7856N
        /* JADX INFO: renamed from: o */
        public AbstractC7856N.c mo2863o(int i8, AbstractC7856N.c cVar, long j8) {
            AbstractC6232n.m31003e(cVar, "window");
            super.mo2863o(i8, cVar, j8);
            C7843A.g gVar = this.f35483f;
            if (gVar != null) {
                cVar.f34531j = gVar;
            }
            long j9 = this.f35484g;
            if (j9 != 0) {
                long j10 = cVar.f34533l;
                if (j10 != -9223372036854775807L) {
                    long j11 = j10 + j9;
                    cVar.f34533l = j11;
                    if (j11 > cVar.f34534m) {
                        cVar.f34533l = -9223372036854775807L;
                    }
                }
            }
            return cVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8009g(InterfaceC2039G interfaceC2039G) {
        super(interfaceC2039G);
        AbstractC6232n.m31003e(interfaceC2039G, "mediaSource");
    }

    @Override // p145Q0.AbstractC2097t0
    /* JADX INFO: renamed from: Q */
    protected void mo9628Q(AbstractC7856N abstractC7856N) {
        AbstractC6232n.m31003e(abstractC7856N, "newTimeline");
        m9820B(new c(abstractC7856N));
    }
}
