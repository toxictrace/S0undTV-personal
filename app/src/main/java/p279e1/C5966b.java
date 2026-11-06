package p279e1;

import java.util.Objects;
import p226Z0.AbstractC3019f;
import p226Z0.AbstractC3020g;
import p226Z0.AbstractC3039z;
import p226Z0.C2988C;
import p226Z0.InterfaceC3033t;

/* JADX INFO: renamed from: e1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5966b extends AbstractC3019f {

    /* JADX INFO: renamed from: e1.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements AbstractC3019f.f {

        /* JADX INFO: renamed from: a */
        private final C2988C f26585a;

        /* JADX INFO: renamed from: b */
        private final int f26586b;

        /* JADX INFO: renamed from: c */
        private final AbstractC3039z.a f26587c;

        /* JADX INFO: renamed from: c */
        private long m29969c(InterfaceC3033t interfaceC3033t) {
            while (interfaceC3033t.mo13830f() < interfaceC3033t.mo13826b() - 6 && !AbstractC3039z.m14024i(interfaceC3033t, this.f26585a, this.f26586b, this.f26587c)) {
                interfaceC3033t.mo13831g(1);
            }
            if (interfaceC3033t.mo13830f() < interfaceC3033t.mo13826b() - 6) {
                return this.f26587c.f12708a;
            }
            interfaceC3033t.mo13831g((int) (interfaceC3033t.mo13826b() - interfaceC3033t.mo13830f()));
            return this.f26585a.f12483j;
        }

        @Override // p226Z0.AbstractC3019f.f
        /* JADX INFO: renamed from: a */
        public AbstractC3019f.e mo2909a(InterfaceC3033t interfaceC3033t, long j8) {
            long position = interfaceC3033t.getPosition();
            long jM29969c = m29969c(interfaceC3033t);
            long jMo13830f = interfaceC3033t.mo13830f();
            interfaceC3033t.mo13831g(Math.max(6, this.f26585a.f12476c));
            long jM29969c2 = m29969c(interfaceC3033t);
            long jMo13830f2 = interfaceC3033t.mo13830f();
            if (jM29969c > j8 || jM29969c2 <= j8) {
                return jM29969c2 <= j8 ? AbstractC3019f.e.m13950f(jM29969c2, jMo13830f2) : AbstractC3019f.e.m13948d(jM29969c, position);
            }
            return AbstractC3019f.e.m13949e(jMo13830f);
        }

        @Override // p226Z0.AbstractC3019f.f
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo2910b() {
            AbstractC3020g.m13951a(this);
        }

        private b(C2988C c2988c, int i8) {
            this.f26585a = c2988c;
            this.f26586b = i8;
            this.f26587c = new AbstractC3039z.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5966b(final C2988C c2988c, int i8, long j8, long j9) {
        super(new AbstractC3019f.d() { // from class: e1.a
            @Override // p226Z0.AbstractC3019f.d
            /* JADX INFO: renamed from: a */
            public final long mo13928a(long j10) {
                return c2988c.m13824i(j10);
            }
        }, new b(c2988c, i8), c2988c.m13821f(), 0L, c2988c.f12483j, j8, j9, c2988c.m13820d(), Math.max(6, c2988c.f12476c));
        Objects.requireNonNull(c2988c);
    }
}
