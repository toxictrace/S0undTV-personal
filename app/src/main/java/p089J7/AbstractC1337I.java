package p089J7;

import java.io.Closeable;
import java.io.InputStream;
import java.nio.charset.Charset;
import p098K7.AbstractC1481b;
import p098K7.AbstractC1489j;
import p098K7.AbstractC1492m;
import p160R6.AbstractC2269a;
import p276d8.C5920e;
import p276d8.C5926h;
import p276d8.InterfaceC5924g;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: J7.I */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1337I implements Closeable {

    /* JADX INFO: renamed from: n */
    public static final a f5380n;

    /* JADX INFO: renamed from: o */
    public static final AbstractC1337I f5381o;

    /* JADX INFO: renamed from: J7.I$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: J7.I$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8033a extends AbstractC1337I {

            /* JADX INFO: renamed from: p */
            final /* synthetic */ C1331C f5382p;

            /* JADX INFO: renamed from: q */
            final /* synthetic */ long f5383q;

            /* JADX INFO: renamed from: r */
            final /* synthetic */ InterfaceC5924g f5384r;

            C8033a(C1331C c1331c, long j8, InterfaceC5924g interfaceC5924g) {
                this.f5382p = c1331c;
                this.f5383q = j8;
                this.f5384r = interfaceC5924g;
            }

            @Override // p089J7.AbstractC1337I
            /* JADX INFO: renamed from: c */
            public long mo5952c() {
                return this.f5383q;
            }

            @Override // p089J7.AbstractC1337I
            /* JADX INFO: renamed from: k */
            public C1331C mo5953k() {
                return this.f5382p;
            }

            @Override // p089J7.AbstractC1337I
            /* JADX INFO: renamed from: m */
            public InterfaceC5924g mo5954m() {
                return this.f5384r;
            }
        }

        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ AbstractC1337I m5956c(a aVar, C5926h c5926h, C1331C c1331c, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                c1331c = null;
            }
            return aVar.m5958b(c5926h, c1331c);
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC1337I m5957a(InterfaceC5924g interfaceC5924g, C1331C c1331c, long j8) {
            AbstractC6232n.m31003e(interfaceC5924g, "<this>");
            return new C8033a(c1331c, j8, interfaceC5924g);
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC1337I m5958b(C5926h c5926h, C1331C c1331c) {
            AbstractC6232n.m31003e(c5926h, "<this>");
            return m5957a(new C5920e().mo29623N(c5926h), c1331c, c5926h.size());
        }

        private a() {
        }
    }

    static {
        a aVar = new a(null);
        f5380n = aVar;
        f5381o = a.m5956c(aVar, C5926h.f26437r, null, 1, null);
    }

    /* JADX INFO: renamed from: b */
    private final Charset m5950b() {
        return AbstractC1481b.m6866a(mo5953k());
    }

    /* JADX INFO: renamed from: a */
    public final InputStream m5951a() {
        return mo5954m().mo29649c1();
    }

    /* JADX INFO: renamed from: c */
    public abstract long mo5952c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC1489j.m6925f(mo5954m());
    }

    /* JADX INFO: renamed from: k */
    public abstract C1331C mo5953k();

    /* JADX INFO: renamed from: m */
    public abstract InterfaceC5924g mo5954m();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX INFO: renamed from: n */
    public final String m5955n() {
        InterfaceC5924g interfaceC5924gMo5954m = mo5954m();
        String th = null;
        try {
            String strMo29653s0 = interfaceC5924gMo5954m.mo29653s0(AbstractC1492m.m6959n(interfaceC5924gMo5954m, m5950b()));
            if (interfaceC5924gMo5954m != null) {
                try {
                    interfaceC5924gMo5954m.close();
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            th = th;
            th = strMo29653s0;
        } catch (Throwable th3) {
            th = th3;
            if (interfaceC5924gMo5954m != null) {
                try {
                    interfaceC5924gMo5954m.close();
                } catch (Throwable th4) {
                    AbstractC2269a.m10681a(th, th4);
                }
            }
        }
        if (th == 0) {
            return th;
        }
        throw th;
    }
}
