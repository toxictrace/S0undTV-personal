package p089J7;

import java.nio.charset.Charset;
import p098K7.AbstractC1481b;
import p098K7.AbstractC1489j;
import p160R6.C2282n;
import p276d8.C5926h;
import p276d8.InterfaceC5922f;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: J7.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1335G {

    /* JADX INFO: renamed from: a */
    public static final a f5339a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC1335G f5340b;

    /* JADX INFO: renamed from: J7.G$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: J7.G$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8032a extends AbstractC1335G {

            /* JADX INFO: renamed from: c */
            final /* synthetic */ C1331C f5341c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ C5926h f5342d;

            C8032a(C1331C c1331c, C5926h c5926h) {
                this.f5341c = c1331c;
                this.f5342d = c5926h;
            }

            @Override // p089J7.AbstractC1335G
            /* JADX INFO: renamed from: a */
            public long mo5897a() {
                return this.f5342d.size();
            }

            @Override // p089J7.AbstractC1335G
            /* JADX INFO: renamed from: b */
            public C1331C mo5898b() {
                return this.f5341c;
            }

            @Override // p089J7.AbstractC1335G
            /* JADX INFO: renamed from: g */
            public void mo5901g(InterfaceC5922f interfaceC5922f) {
                AbstractC6232n.m31003e(interfaceC5922f, "sink");
                interfaceC5922f.mo29623N(this.f5342d);
            }
        }

        /* JADX INFO: renamed from: J7.G$a$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class b extends AbstractC1335G {

            /* JADX INFO: renamed from: c */
            final /* synthetic */ C1331C f5343c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ int f5344d;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ byte[] f5345e;

            /* JADX INFO: renamed from: f */
            final /* synthetic */ int f5346f;

            b(C1331C c1331c, int i8, byte[] bArr, int i9) {
                this.f5343c = c1331c;
                this.f5344d = i8;
                this.f5345e = bArr;
                this.f5346f = i9;
            }

            @Override // p089J7.AbstractC1335G
            /* JADX INFO: renamed from: a */
            public long mo5897a() {
                return this.f5344d;
            }

            @Override // p089J7.AbstractC1335G
            /* JADX INFO: renamed from: b */
            public C1331C mo5898b() {
                return this.f5343c;
            }

            @Override // p089J7.AbstractC1335G
            /* JADX INFO: renamed from: g */
            public void mo5901g(InterfaceC5922f interfaceC5922f) {
                AbstractC6232n.m31003e(interfaceC5922f, "sink");
                interfaceC5922f.write(this.f5345e, this.f5346f, this.f5344d);
            }
        }

        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ AbstractC1335G m5902e(a aVar, C5926h c5926h, C1331C c1331c, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                c1331c = null;
            }
            return aVar.m5904a(c5926h, c1331c);
        }

        /* JADX INFO: renamed from: f */
        public static /* synthetic */ AbstractC1335G m5903f(a aVar, byte[] bArr, C1331C c1331c, int i8, int i9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                c1331c = null;
            }
            if ((i10 & 2) != 0) {
                i8 = 0;
            }
            if ((i10 & 4) != 0) {
                i9 = bArr.length;
            }
            return aVar.m5907d(bArr, c1331c, i8, i9);
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC1335G m5904a(C5926h c5926h, C1331C c1331c) {
            AbstractC6232n.m31003e(c5926h, "<this>");
            return new C8032a(c1331c, c5926h);
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC1335G m5905b(String str, C1331C c1331c) {
            AbstractC6232n.m31003e(str, "<this>");
            C2282n c2282nM6867b = AbstractC1481b.m6867b(c1331c);
            Charset charset = (Charset) c2282nM6867b.m10689a();
            C1331C c1331c2 = (C1331C) c2282nM6867b.m10690b();
            byte[] bytes = str.getBytes(charset);
            AbstractC6232n.m31002d(bytes, "getBytes(...)");
            return m5907d(bytes, c1331c2, 0, bytes.length);
        }

        /* JADX INFO: renamed from: c */
        public final AbstractC1335G m5906c(byte[] bArr) {
            AbstractC6232n.m31003e(bArr, "<this>");
            return m5903f(this, bArr, null, 0, 0, 7, null);
        }

        /* JADX INFO: renamed from: d */
        public final AbstractC1335G m5907d(byte[] bArr, C1331C c1331c, int i8, int i9) {
            AbstractC6232n.m31003e(bArr, "<this>");
            AbstractC1489j.m6924e(bArr.length, i8, i9);
            return new b(c1331c, i9, bArr, i8);
        }

        private a() {
        }
    }

    static {
        a aVar = new a(null);
        f5339a = aVar;
        f5340b = a.m5902e(aVar, C5926h.f26437r, null, 1, null);
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC1335G m5895c(String str, C1331C c1331c) {
        return f5339a.m5905b(str, c1331c);
    }

    /* JADX INFO: renamed from: d */
    public static final AbstractC1335G m5896d(byte[] bArr) {
        return f5339a.m5906c(bArr);
    }

    /* JADX INFO: renamed from: a */
    public abstract long mo5897a();

    /* JADX INFO: renamed from: b */
    public abstract C1331C mo5898b();

    /* JADX INFO: renamed from: e */
    public boolean m5899e() {
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m5900f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo5901g(InterfaceC5922f interfaceC5922f);
}
