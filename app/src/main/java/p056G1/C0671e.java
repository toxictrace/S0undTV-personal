package p056G1;

import android.net.Uri;
import java.util.List;
import java.util.Map;
import p010B0.C0118I;
import p226Z0.AbstractC3015c;
import p226Z0.AbstractC3031r;
import p226Z0.AbstractC3037x;
import p226Z0.C3000O;
import p226Z0.InterfaceC3002Q;
import p226Z0.InterfaceC3032s;
import p226Z0.InterfaceC3033t;
import p226Z0.InterfaceC3034u;
import p226Z0.InterfaceC3038y;
import p446w1.InterfaceC7679t;

/* JADX INFO: renamed from: G1.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0671e implements InterfaceC3032s {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC3038y f2675d = new InterfaceC3038y() { // from class: G1.d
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
            return C0671e.m3012h();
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
    private final C0672f f2676a = new C0672f("audio/ac4");

    /* JADX INFO: renamed from: b */
    private final C0118I f2677b = new C0118I(16384);

    /* JADX INFO: renamed from: c */
    private boolean f2678c;

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ InterfaceC3032s[] m3012h() {
        return new InterfaceC3032s[]{new C0671e()};
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: a */
    public void mo2932a(long j8, long j9) {
        this.f2678c = false;
        this.f2676a.mo3007b();
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: c */
    public void mo2934c(InterfaceC3034u interfaceC3034u) {
        this.f2676a.mo3011f(interfaceC3034u, new InterfaceC0663M.d(0, 1));
        interfaceC3034u.mo9798q();
        interfaceC3034u.mo9797n(new InterfaceC3002Q.b(-9223372036854775807L));
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: d */
    public /* synthetic */ InterfaceC3032s mo2935d() {
        return AbstractC3031r.m14004b(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: e */
    public int mo2936e(InterfaceC3033t interfaceC3033t, C3000O c3000o) {
        int i8 = interfaceC3033t.read(this.f2677b.m175g(), 0, 16384);
        if (i8 == -1) {
            return -1;
        }
        this.f2677b.m179i0(0);
        this.f2677b.m178h0(i8);
        if (!this.f2678c) {
            this.f2676a.mo3010e(0L, 4);
            this.f2678c = true;
        }
        this.f2676a.mo3006a(this.f2677b);
        return 0;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: f */
    public boolean mo2937f(InterfaceC3033t interfaceC3033t) {
        C0118I c0118i = new C0118I(10);
        int i8 = 0;
        while (true) {
            interfaceC3033t.mo13836p(c0118i.m175g(), 0, 10);
            c0118i.m179i0(0);
            if (c0118i.m162W() != 4801587) {
                break;
            }
            c0118i.m180j0(3);
            int iM158S = c0118i.m158S();
            i8 += iM158S + 10;
            interfaceC3033t.mo13831g(iM158S);
        }
        interfaceC3033t.mo13833j();
        interfaceC3033t.mo13831g(i8);
        int i9 = 0;
        int i10 = i8;
        while (true) {
            interfaceC3033t.mo13836p(c0118i.m175g(), 0, 7);
            c0118i.m179i0(0);
            int iM168b0 = c0118i.m168b0();
            if (iM168b0 == 44096 || iM168b0 == 44097) {
                i9++;
                if (i9 >= 4) {
                    return true;
                }
                int iM13902h = AbstractC3015c.m13902h(c0118i.m175g(), iM168b0);
                if (iM13902h == -1) {
                    return false;
                }
                interfaceC3033t.mo13831g(iM13902h - 7);
            } else {
                interfaceC3033t.mo13833j();
                i10++;
                if (i10 - i8 >= 8192) {
                    return false;
                }
                interfaceC3033t.mo13831g(i10);
                i9 = 0;
            }
        }
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: g */
    public /* synthetic */ List mo2938g() {
        return AbstractC3031r.m14003a(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: b */
    public void mo2933b() {
    }
}
