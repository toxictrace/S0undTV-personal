package p145Q0;

import android.net.Uri;
import androidx.media3.exoplayer.C3916l0;
import com.google.common.util.concurrent.InterfaceFutureC5571h;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p046F0.C0459i;
import p055G0.C0613M;
import p055G0.C0623X;
import p172T0.InterfaceC2402s;
import p463y0.C7857O;
import p463y0.C7889x;

/* JADX INFO: renamed from: Q0.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2098u implements InterfaceC2036D {

    /* JADX INFO: renamed from: n */
    private final Uri f9008n;

    /* JADX INFO: renamed from: o */
    private final C2093r0 f9009o;

    /* JADX INFO: renamed from: p */
    private final byte[] f9010p;

    /* JADX INFO: renamed from: q */
    private final AtomicBoolean f9011q = new AtomicBoolean();

    /* JADX INFO: renamed from: r */
    private final AtomicReference f9012r = new AtomicReference();

    /* JADX INFO: renamed from: s */
    private final ArrayList f9013s = new ArrayList();

    /* JADX INFO: renamed from: t */
    private InterfaceFutureC5571h f9014t;

    /* JADX INFO: renamed from: Q0.u$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class a implements InterfaceC2071g0 {

        /* JADX INFO: renamed from: a */
        private int f9015a = 0;

        public a() {
        }

        @Override // p145Q0.InterfaceC2071g0
        /* JADX INFO: renamed from: a */
        public int mo9737a(C0613M c0613m, C0459i c0459i, int i8) {
            int i9 = this.f9015a;
            if (i9 == 2) {
                c0459i.m2110k(4);
                return -4;
            }
            if ((i8 & 2) != 0 || i9 == 0) {
                c0613m.f2482b = C2098u.this.f9009o.m10017b(0).m36879a(0);
                this.f9015a = 1;
                return -5;
            }
            if (!C2098u.this.f9011q.get()) {
                return -3;
            }
            int length = C2098u.this.f9010p.length;
            c0459i.m2110k(1);
            c0459i.f1843s = 0L;
            if ((i8 & 4) == 0) {
                c0459i.m2136w(length);
                c0459i.f1841q.put(C2098u.this.f9010p, 0, length);
            }
            if ((i8 & 1) == 0) {
                this.f9015a = 2;
            }
            return -4;
        }

        @Override // p145Q0.InterfaceC2071g0
        /* JADX INFO: renamed from: b */
        public /* synthetic */ int mo9738b() {
            return AbstractC2069f0.m9943a(this);
        }

        @Override // p145Q0.InterfaceC2071g0
        /* JADX INFO: renamed from: c */
        public void mo9739c() throws IOException {
            Throwable th = (Throwable) C2098u.this.f9012r.get();
            if (th != null) {
                throw new IOException(th);
            }
        }

        @Override // p145Q0.InterfaceC2071g0
        /* JADX INFO: renamed from: d */
        public int mo9740d(long j8) {
            return 0;
        }

        /* JADX INFO: renamed from: e */
        public void m10032e() {
            if (this.f9015a == 2) {
                this.f9015a = 1;
            }
        }

        @Override // p145Q0.InterfaceC2071g0
        /* JADX INFO: renamed from: f */
        public boolean mo9741f() {
            return C2098u.this.f9011q.get();
        }
    }

    public C2098u(Uri uri, String str, InterfaceC2096t interfaceC2096t) {
        this.f9008n = uri;
        this.f9009o = new C2093r0(new C7857O(new C7889x.b().m37095G0(str).m37104U()));
        this.f9010p = uri.toString().getBytes(StandardCharsets.UTF_8);
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: a */
    public boolean mo9643a(C3916l0 c3916l0) {
        return !this.f9011q.get();
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: b */
    public long mo9644b() {
        return this.f9011q.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: c */
    public boolean mo9645c() {
        return !this.f9011q.get();
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: d */
    public long mo9646d() {
        return this.f9011q.get() ? Long.MIN_VALUE : 0L;
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: h */
    public /* synthetic */ long mo9648h(long j8) {
        return AbstractC2035C.m9641a(this, j8);
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void mo9650j() {
        AbstractC2035C.m9642b(this);
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: k */
    public long mo9651k(InterfaceC2402s[] interfaceC2402sArr, boolean[] zArr, InterfaceC2071g0[] interfaceC2071g0Arr, boolean[] zArr2, long j8) {
        for (int i8 = 0; i8 < interfaceC2402sArr.length; i8++) {
            InterfaceC2071g0 interfaceC2071g0 = interfaceC2071g0Arr[i8];
            if (interfaceC2071g0 != null && (interfaceC2402sArr[i8] == null || !zArr[i8])) {
                this.f9013s.remove(interfaceC2071g0);
                interfaceC2071g0Arr[i8] = null;
            }
            if (interfaceC2071g0Arr[i8] == null && interfaceC2402sArr[i8] != null) {
                a aVar = new a();
                this.f9013s.add(aVar);
                interfaceC2071g0Arr[i8] = aVar;
                zArr2[i8] = true;
            }
        }
        return j8;
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: m */
    public long mo9653m(long j8) {
        for (int i8 = 0; i8 < this.f9013s.size(); i8++) {
            ((a) this.f9013s.get(i8)).m10032e();
        }
        return j8;
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: o */
    public void mo9654o(InterfaceC2036D.a aVar, long j8) {
        aVar.mo9658p(this);
        new InterfaceC2096t.a(this.f9008n);
        throw null;
    }

    /* JADX INFO: renamed from: q */
    public void m10031q() {
        InterfaceFutureC5571h interfaceFutureC5571h = this.f9014t;
        if (interfaceFutureC5571h != null) {
            interfaceFutureC5571h.cancel(false);
        }
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: t */
    public long mo9655t() {
        return -9223372036854775807L;
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: u */
    public C2093r0 mo9656u() {
        return this.f9009o;
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: l */
    public void mo9652l() {
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: e */
    public void mo9647e(long j8) {
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: i */
    public long mo9649i(long j8, C0623X c0623x) {
        return j8;
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: x */
    public void mo9657x(long j8, boolean z8) {
    }
}
