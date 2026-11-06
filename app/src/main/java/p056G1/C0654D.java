package p056G1;

import android.net.Uri;
import android.util.SparseArray;
import java.util.List;
import java.util.Map;
import p010B0.C0115F;
import p010B0.C0118I;
import p010B0.C0128T;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3031r;
import p226Z0.AbstractC3037x;
import p226Z0.C3000O;
import p226Z0.InterfaceC3002Q;
import p226Z0.InterfaceC3032s;
import p226Z0.InterfaceC3033t;
import p226Z0.InterfaceC3034u;
import p226Z0.InterfaceC3038y;
import p446w1.InterfaceC7679t;

/* JADX INFO: renamed from: G1.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0654D implements InterfaceC3032s {

    /* JADX INFO: renamed from: l */
    public static final InterfaceC3038y f2566l = new InterfaceC3038y() { // from class: G1.C
        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: a */
        public /* synthetic */ InterfaceC3038y mo2924a(InterfaceC7679t.a aVar) {
            return AbstractC3037x.m14014d(this, aVar);
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: b */
        public /* synthetic */ InterfaceC3038y mo2925b(int i8) {
            return AbstractC3037x.m14012b(this, i8);
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: c */
        public final InterfaceC3032s[] mo2926c() {
            return C0654D.m2929h();
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: d */
        public /* synthetic */ InterfaceC3038y mo2927d(boolean z8) {
            return AbstractC3037x.m14013c(this, z8);
        }

        @Override // p226Z0.InterfaceC3038y
        /* JADX INFO: renamed from: e */
        public /* synthetic */ InterfaceC3032s[] mo2928e(Uri uri, Map map) {
            return AbstractC3037x.m14011a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: a */
    private final C0128T f2567a;

    /* JADX INFO: renamed from: b */
    private final SparseArray f2568b;

    /* JADX INFO: renamed from: c */
    private final C0118I f2569c;

    /* JADX INFO: renamed from: d */
    private final C0652B f2570d;

    /* JADX INFO: renamed from: e */
    private boolean f2571e;

    /* JADX INFO: renamed from: f */
    private boolean f2572f;

    /* JADX INFO: renamed from: g */
    private boolean f2573g;

    /* JADX INFO: renamed from: h */
    private long f2574h;

    /* JADX INFO: renamed from: i */
    private C0651A f2575i;

    /* JADX INFO: renamed from: j */
    private InterfaceC3034u f2576j;

    /* JADX INFO: renamed from: k */
    private boolean f2577k;

    /* JADX INFO: renamed from: G1.D$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final InterfaceC0680n f2578a;

        /* JADX INFO: renamed from: b */
        private final C0128T f2579b;

        /* JADX INFO: renamed from: c */
        private final C0115F f2580c = new C0115F(new byte[64]);

        /* JADX INFO: renamed from: d */
        private boolean f2581d;

        /* JADX INFO: renamed from: e */
        private boolean f2582e;

        /* JADX INFO: renamed from: f */
        private boolean f2583f;

        /* JADX INFO: renamed from: g */
        private int f2584g;

        /* JADX INFO: renamed from: h */
        private long f2585h;

        public a(InterfaceC0680n interfaceC0680n, C0128T c0128t) {
            this.f2578a = interfaceC0680n;
            this.f2579b = c0128t;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m2940c() {
            this.f2578a.mo3009d();
        }

        /* JADX INFO: renamed from: d */
        private void m2941d() {
            this.f2580c.m125r(8);
            this.f2581d = this.f2580c.m114g();
            this.f2582e = this.f2580c.m114g();
            this.f2580c.m125r(6);
            this.f2584g = this.f2580c.m115h(8);
        }

        /* JADX INFO: renamed from: e */
        private void m2942e() {
            this.f2585h = 0L;
            if (this.f2581d) {
                this.f2580c.m125r(4);
                long jM115h = ((long) this.f2580c.m115h(3)) << 30;
                this.f2580c.m125r(1);
                long jM115h2 = jM115h | ((long) (this.f2580c.m115h(15) << 15));
                this.f2580c.m125r(1);
                long jM115h3 = jM115h2 | ((long) this.f2580c.m115h(15));
                this.f2580c.m125r(1);
                if (!this.f2583f && this.f2582e) {
                    this.f2580c.m125r(4);
                    long jM115h4 = ((long) this.f2580c.m115h(3)) << 30;
                    this.f2580c.m125r(1);
                    long jM115h5 = jM115h4 | ((long) (this.f2580c.m115h(15) << 15));
                    this.f2580c.m125r(1);
                    long jM115h6 = jM115h5 | ((long) this.f2580c.m115h(15));
                    this.f2580c.m125r(1);
                    this.f2579b.m286b(jM115h6);
                    this.f2583f = true;
                }
                this.f2585h = this.f2579b.m286b(jM115h3);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m2943b(C0118I c0118i) {
            c0118i.m189x(this.f2580c.f381a, 0, 3);
            this.f2580c.m123p(0);
            m2941d();
            c0118i.m189x(this.f2580c.f381a, 0, this.f2584g);
            this.f2580c.m123p(0);
            m2942e();
            this.f2578a.mo3010e(this.f2585h, 4);
            this.f2578a.mo3006a(c0118i);
            this.f2578a.mo3008c();
        }

        /* JADX INFO: renamed from: f */
        public void m2944f() {
            this.f2583f = false;
            this.f2578a.mo3007b();
        }
    }

    public C0654D() {
        this(new C0128T(0L));
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ InterfaceC3032s[] m2929h() {
        return new InterfaceC3032s[]{new C0654D()};
    }

    /* JADX INFO: renamed from: i */
    private void m2930i(long j8) {
        if (this.f2577k) {
            return;
        }
        this.f2577k = true;
        if (this.f2570d.m2920c() == -9223372036854775807L) {
            this.f2576j.mo9797n(new InterfaceC3002Q.b(this.f2570d.m2920c()));
            return;
        }
        C0651A c0651a = new C0651A(this.f2570d.m2921d(), this.f2570d.m2920c(), j8);
        this.f2575i = c0651a;
        this.f2576j.mo9797n(c0651a.m13914b());
    }

    /* JADX INFO: renamed from: j */
    private void m2931j() {
        for (int i8 = 0; i8 < this.f2568b.size(); i8++) {
            ((a) this.f2568b.valueAt(i8)).m2940c();
        }
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: a */
    public void mo2932a(long j8, long j9) {
        boolean z8 = this.f2567a.m290f() == -9223372036854775807L;
        if (!z8) {
            long jM288d = this.f2567a.m288d();
            z8 = (jM288d == -9223372036854775807L || jM288d == 0 || jM288d == j9) ? false : true;
        }
        if (z8) {
            this.f2567a.m292i(j9);
        }
        C0651A c0651a = this.f2575i;
        if (c0651a != null) {
            c0651a.m13920h(j9);
        }
        for (int i8 = 0; i8 < this.f2568b.size(); i8++) {
            ((a) this.f2568b.valueAt(i8)).m2944f();
        }
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: c */
    public void mo2934c(InterfaceC3034u interfaceC3034u) {
        this.f2576j = interfaceC3034u;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: d */
    public /* synthetic */ InterfaceC3032s mo2935d() {
        return AbstractC3031r.m14004b(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: e */
    public int mo2936e(InterfaceC3033t interfaceC3033t, C3000O c3000o) {
        InterfaceC0680n c0681o;
        AbstractC1315o.m5662p(this.f2576j);
        long jMo13826b = interfaceC3033t.mo13826b();
        if (jMo13826b != -1 && !this.f2570d.m2922e()) {
            return this.f2570d.m2923g(interfaceC3033t, c3000o);
        }
        m2930i(jMo13826b);
        C0651A c0651a = this.f2575i;
        if (c0651a != null && c0651a.m13916d()) {
            return this.f2575i.m13915c(interfaceC3033t, c3000o);
        }
        interfaceC3033t.mo13833j();
        long jMo13830f = jMo13826b != -1 ? jMo13826b - interfaceC3033t.mo13830f() : -1L;
        if (jMo13830f != -1 && jMo13830f < 4) {
            m2931j();
            return -1;
        }
        if (!interfaceC3033t.mo13829e(this.f2569c.m175g(), 0, 4, true)) {
            m2931j();
            return -1;
        }
        this.f2569c.m179i0(0);
        int iM142C = this.f2569c.m142C();
        if (iM142C == 441) {
            m2931j();
            return -1;
        }
        if (iM142C == 442) {
            interfaceC3033t.mo13836p(this.f2569c.m175g(), 0, 10);
            this.f2569c.m179i0(9);
            interfaceC3033t.mo13834k((this.f2569c.m159T() & 7) + 14);
            return 0;
        }
        if (iM142C == 443) {
            interfaceC3033t.mo13836p(this.f2569c.m175g(), 0, 2);
            this.f2569c.m179i0(0);
            interfaceC3033t.mo13834k(this.f2569c.m168b0() + 6);
            return 0;
        }
        if (((iM142C & (-256)) >> 8) != 1) {
            interfaceC3033t.mo13834k(1);
            return 0;
        }
        int i8 = iM142C & 255;
        a aVar = (a) this.f2568b.get(i8);
        if (!this.f2571e) {
            if (aVar == null) {
                if (i8 == 189) {
                    c0681o = new C0669c("video/mp2p");
                    this.f2572f = true;
                    this.f2574h = interfaceC3033t.getPosition();
                } else if ((iM142C & 224) == 192) {
                    c0681o = new C0687u("video/mp2p");
                    this.f2572f = true;
                    this.f2574h = interfaceC3033t.getPosition();
                } else if ((iM142C & 240) == 224) {
                    c0681o = new C0681o("video/mp2p");
                    this.f2573g = true;
                    this.f2574h = interfaceC3033t.getPosition();
                } else {
                    c0681o = null;
                }
                if (c0681o != null) {
                    c0681o.mo3011f(this.f2576j, new InterfaceC0663M.d(i8, 256));
                    aVar = new a(c0681o, this.f2567a);
                    this.f2568b.put(i8, aVar);
                }
            }
            if (interfaceC3033t.getPosition() > ((this.f2572f && this.f2573g) ? this.f2574h + 8192 : 1048576L)) {
                this.f2571e = true;
                this.f2576j.mo9798q();
            }
        }
        interfaceC3033t.mo13836p(this.f2569c.m175g(), 0, 2);
        this.f2569c.m179i0(0);
        int iM168b0 = this.f2569c.m168b0() + 6;
        if (aVar == null) {
            interfaceC3033t.mo13834k(iM168b0);
        } else {
            this.f2569c.m173e0(iM168b0);
            interfaceC3033t.readFully(this.f2569c.m175g(), 0, iM168b0);
            this.f2569c.m179i0(6);
            aVar.m2943b(this.f2569c);
            C0118I c0118i = this.f2569c;
            c0118i.m178h0(c0118i.m169c());
        }
        return 0;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: f */
    public boolean mo2937f(InterfaceC3033t interfaceC3033t) {
        byte[] bArr = new byte[14];
        interfaceC3033t.mo13836p(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        interfaceC3033t.mo13831g(bArr[13] & 7);
        interfaceC3033t.mo13836p(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: g */
    public /* synthetic */ List mo2938g() {
        return AbstractC3031r.m14003a(this);
    }

    public C0654D(C0128T c0128t) {
        this.f2567a = c0128t;
        this.f2569c = new C0118I(4096);
        this.f2568b = new SparseArray();
        this.f2570d = new C0652B();
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: b */
    public void mo2933b() {
    }
}
