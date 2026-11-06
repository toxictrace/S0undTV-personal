package p419t1;

import p010B0.C0118I;
import p226Z0.InterfaceC3033t;

/* JADX INFO: renamed from: t1.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7327z {

    /* JADX INFO: renamed from: a */
    public C7304c f31767a;

    /* JADX INFO: renamed from: b */
    public long f31768b;

    /* JADX INFO: renamed from: c */
    public long f31769c;

    /* JADX INFO: renamed from: d */
    public long f31770d;

    /* JADX INFO: renamed from: e */
    public int f31771e;

    /* JADX INFO: renamed from: f */
    public int f31772f;

    /* JADX INFO: renamed from: l */
    public boolean f31778l;

    /* JADX INFO: renamed from: n */
    public C7326y f31780n;

    /* JADX INFO: renamed from: p */
    public boolean f31782p;

    /* JADX INFO: renamed from: q */
    public long f31783q;

    /* JADX INFO: renamed from: r */
    public boolean f31784r;

    /* JADX INFO: renamed from: g */
    public long[] f31773g = new long[0];

    /* JADX INFO: renamed from: h */
    public int[] f31774h = new int[0];

    /* JADX INFO: renamed from: i */
    public int[] f31775i = new int[0];

    /* JADX INFO: renamed from: j */
    public long[] f31776j = new long[0];

    /* JADX INFO: renamed from: k */
    public boolean[] f31777k = new boolean[0];

    /* JADX INFO: renamed from: m */
    public boolean[] f31779m = new boolean[0];

    /* JADX INFO: renamed from: o */
    public final C0118I f31781o = new C0118I();

    /* JADX INFO: renamed from: a */
    public void m34553a(C0118I c0118i) {
        c0118i.m189x(this.f31781o.m175g(), 0, this.f31781o.m182l());
        this.f31781o.m179i0(0);
        this.f31782p = false;
    }

    /* JADX INFO: renamed from: b */
    public void m34554b(InterfaceC3033t interfaceC3033t) {
        interfaceC3033t.readFully(this.f31781o.m175g(), 0, this.f31781o.m182l());
        this.f31781o.m179i0(0);
        this.f31782p = false;
    }

    /* JADX INFO: renamed from: c */
    public long m34555c(int i8) {
        return this.f31776j[i8];
    }

    /* JADX INFO: renamed from: d */
    public void m34556d(int i8) {
        this.f31781o.m173e0(i8);
        this.f31778l = true;
        this.f31782p = true;
    }

    /* JADX INFO: renamed from: e */
    public void m34557e(int i8, int i9) {
        this.f31771e = i8;
        this.f31772f = i9;
        if (this.f31774h.length < i8) {
            this.f31773g = new long[i8];
            this.f31774h = new int[i8];
        }
        if (this.f31775i.length < i9) {
            int i10 = (i9 * 125) / 100;
            this.f31775i = new int[i10];
            this.f31776j = new long[i10];
            this.f31777k = new boolean[i10];
            this.f31779m = new boolean[i10];
        }
    }

    /* JADX INFO: renamed from: f */
    public void m34558f() {
        this.f31771e = 0;
        this.f31783q = 0L;
        this.f31784r = false;
        this.f31778l = false;
        this.f31782p = false;
        this.f31780n = null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m34559g(int i8) {
        return this.f31778l && this.f31779m[i8];
    }
}
