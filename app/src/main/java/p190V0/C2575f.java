package p190V0;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p010B0.AbstractC0130V;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.InterfaceC0149h;
import p010B0.InterfaceC0167q;
import p028D0.C0291k;
import p028D0.C0302v;
import p028D0.InterfaceC0287g;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1321u;
import p095K4.AbstractC1453y;
import p145Q0.C2102y;
import p145Q0.InterfaceC2047O;
import p181U0.C2520o;
import p181U0.C2522q;
import p199W0.InterfaceExecutorC2653b;

/* JADX INFO: renamed from: V0.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2575f {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0287g.a f10935a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1321u f10936b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0149h f10937c;

    /* JADX INFO: renamed from: d */
    private final c f10938d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0167q f10939e;

    /* JADX INFO: renamed from: f */
    private Uri f10940f;

    /* JADX INFO: renamed from: g */
    private b f10941g;

    /* JADX INFO: renamed from: h */
    private InterfaceC2047O.a f10942h;

    /* JADX INFO: renamed from: i */
    private C2571b f10943i;

    /* JADX INFO: renamed from: j */
    private InterfaceC0167q f10944j;

    /* JADX INFO: renamed from: k */
    private C2520o f10945k;

    /* JADX INFO: renamed from: l */
    private boolean f10946l;

    /* JADX INFO: renamed from: V0.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo6238a(IOException iOException, boolean z8);

        /* JADX INFO: renamed from: b */
        AbstractC1453y mo6239b();

        /* JADX INFO: renamed from: c */
        void mo6240c(C2571b c2571b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V0.f$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements C2520o.b {
        private c() {
        }

        @Override // p181U0.C2520o.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo7067w(C2522q c2522q, long j8, long j9, boolean z8) {
            if (C2575f.this.f10946l) {
                ((InterfaceC2047O.a) AbstractC1315o.m5662p(C2575f.this.f10942h)).m9701l(C2575f.m12187n(c2522q, j8, j9), 8);
            }
        }

        @Override // p181U0.C2520o.b
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7064s(C2522q c2522q, long j8, long j9) {
            if (C2575f.this.f10946l) {
                final C2571b c2571b = (C2571b) AbstractC1315o.m5662p((C2571b) c2522q.m12029e());
                C2575f.this.f10943i = c2571b;
                C2575f.this.f10939e.mo252a(new Runnable() { // from class: V0.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        ((C2575f.b) AbstractC1315o.m5662p(C2575f.this.f10941g)).mo6240c(c2571b);
                    }
                });
                C2575f c2575f = C2575f.this;
                c2575f.f10940f = C2575f.m12188o((Uri) AbstractC1315o.m5662p(c2575f.f10940f), c2571b.f10925c);
                long j10 = c2571b.f10924b;
                if (j10 == -9223372036854775807L) {
                    j10 = 300000;
                }
                InterfaceC0167q interfaceC0167q = (InterfaceC0167q) AbstractC1315o.m5662p(C2575f.this.f10944j);
                final C2575f c2575f2 = C2575f.this;
                interfaceC0167q.mo257f(new Runnable() { // from class: V0.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        c2575f2.m12189p();
                    }
                }, j10);
                ((InterfaceC2047O.a) AbstractC1315o.m5662p(C2575f.this.f10942h)).m9704o(C2575f.m12187n(c2522q, j8, j9), 8);
            }
        }

        @Override // p181U0.C2520o.b
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public C2520o.c mo7061p(C2522q c2522q, long j8, long j9, final IOException iOException, int i8) {
            long j10;
            if (!C2575f.this.f10946l) {
                return C2520o.f10747f;
            }
            int i9 = iOException instanceof C0302v ? ((C0302v) iOException).f1159q : Integer.MAX_VALUE;
            if (i9 == 410) {
                ((C2520o) AbstractC1315o.m5662p(C2575f.this.f10945k)).m12014l();
                ((InterfaceC0167q) AbstractC1315o.m5662p(C2575f.this.f10944j)).mo264m(null);
                j10 = -9223372036854775807L;
            } else {
                j10 = 300000;
                if (i9 == 429) {
                    List list = (List) c2522q.m12028d().get("Retry-After");
                    if (list != null) {
                        try {
                            j10 = Long.parseLong((String) list.get(0)) * 1000;
                        } catch (NumberFormatException unused) {
                            AbstractC0172u.m613h("SteeringManifestTracker", "Retry-After header string doesn't contain a parsable long");
                        }
                    }
                } else if (C2575f.this.f10943i != null && C2575f.this.f10943i.f10924b != -9223372036854775807L) {
                    j10 = C2575f.this.f10943i.f10924b;
                }
            }
            if (j10 != -9223372036854775807L) {
                InterfaceC0167q interfaceC0167q = (InterfaceC0167q) AbstractC1315o.m5662p(C2575f.this.f10944j);
                final C2575f c2575f = C2575f.this;
                interfaceC0167q.mo257f(new Runnable() { // from class: V0.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        c2575f.m12189p();
                    }
                }, j10);
            }
            final boolean z8 = j10 == -9223372036854775807L;
            C2575f.this.f10939e.mo252a(new Runnable() { // from class: V0.j
                @Override // java.lang.Runnable
                public final void run() {
                    ((C2575f.b) AbstractC1315o.m5662p(C2575f.this.f10941g)).mo6238a(iOException, z8);
                }
            });
            ((InterfaceC2047O.a) AbstractC1315o.m5662p(C2575f.this.f10942h)).m9708s(C2575f.m12187n(c2522q, j8, j9), 8, iOException, z8);
            return C2520o.f10747f;
        }

        @Override // p181U0.C2520o.b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo7063r(C2522q c2522q, long j8, long j9, int i8) {
            if (C2575f.this.f10946l) {
                ((InterfaceC2047O.a) AbstractC1315o.m5662p(C2575f.this.f10942h)).m9710u(C2575f.m12187n(c2522q, j8, j9), 8, i8);
            }
        }
    }

    public C2575f(InterfaceC0287g.a aVar, InterfaceC1321u interfaceC1321u) {
        this(aVar, interfaceC1321u, InterfaceC0149h.f495a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static C2102y m12187n(C2522q c2522q, long j8, long j9) {
        return new C2102y.b(c2522q.f10765a, c2522q.f10766b, j8).m10051o(c2522q.m12030f()).m10049m(c2522q.m12028d()).m10047k(j9).m10046j(c2522q.m12027b()).m10045i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static Uri m12188o(Uri uri, Uri uri2) {
        if (uri2 == null) {
            return uri;
        }
        return AbstractC0130V.m297b(uri2.toString()) ? uri2 : AbstractC0130V.m300e(uri.toString(), uri2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m12189p() {
        AbstractC1315o.m5667u(this.f10946l);
        Uri.Builder builderBuildUpon = ((Uri) AbstractC1315o.m5662p(this.f10940f)).buildUpon();
        for (Map.Entry entry : new TreeMap(((b) AbstractC1315o.m5662p(this.f10941g)).mo6239b()).entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        ((C2520o) AbstractC1315o.m5662p(this.f10945k)).m12016n(new C2522q(this.f10935a.mo1230a(), new C0291k.b().m1248i((Uri) AbstractC1315o.m5662p(builderBuildUpon.build())).m1240a(), 8, new C2574e()), this.f10938d, 0);
    }

    /* JADX INFO: renamed from: q */
    public void m12190q(Uri uri, b bVar, InterfaceC2047O.a aVar) {
        this.f10940f = uri;
        this.f10941g = bVar;
        this.f10942h = aVar;
        this.f10944j = this.f10937c.mo247e(AbstractC0144e0.m370Z(), null);
        this.f10945k = this.f10936b != null ? new C2520o((InterfaceExecutorC2653b) this.f10936b.get()) : new C2520o("SteeringManifestTracker");
        this.f10946l = true;
        m12189p();
    }

    /* JADX INFO: renamed from: r */
    public void m12191r() {
        C2520o c2520o = this.f10945k;
        if (c2520o != null) {
            c2520o.m12014l();
            this.f10945k = null;
        }
        InterfaceC0167q interfaceC0167q = this.f10944j;
        if (interfaceC0167q != null) {
            interfaceC0167q.mo264m(null);
            this.f10944j = null;
        }
        this.f10941g = null;
        this.f10943i = null;
        this.f10942h = null;
        this.f10946l = false;
    }

    C2575f(InterfaceC0287g.a aVar, InterfaceC1321u interfaceC1321u, InterfaceC0149h interfaceC0149h) {
        this.f10935a = aVar;
        this.f10936b = interfaceC1321u;
        this.f10937c = interfaceC0149h;
        this.f10938d = new c();
        this.f10939e = interfaceC0149h.mo247e(AbstractC0144e0.m370Z(), null);
    }
}
