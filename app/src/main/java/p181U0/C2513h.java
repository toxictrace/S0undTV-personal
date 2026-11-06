package p181U0;

import java.util.Arrays;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: U0.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2513h implements InterfaceC2507b {

    /* JADX INFO: renamed from: a */
    private final boolean f10696a;

    /* JADX INFO: renamed from: b */
    private final int f10697b;

    /* JADX INFO: renamed from: c */
    private final byte[] f10698c;

    /* JADX INFO: renamed from: d */
    private int f10699d;

    /* JADX INFO: renamed from: e */
    private int f10700e;

    /* JADX INFO: renamed from: f */
    private int f10701f;

    /* JADX INFO: renamed from: g */
    private C2506a[] f10702g;

    public C2513h(boolean z8, int i8) {
        this(z8, i8, 0);
    }

    @Override // p181U0.InterfaceC2507b
    /* JADX INFO: renamed from: a */
    public synchronized void mo11960a(C2506a c2506a) {
        C2506a[] c2506aArr = this.f10702g;
        int i8 = this.f10701f;
        this.f10701f = i8 + 1;
        c2506aArr[i8] = c2506a;
        this.f10700e--;
    }

    @Override // p181U0.InterfaceC2507b
    /* JADX INFO: renamed from: b */
    public synchronized C2506a mo11961b() {
        C2506a c2506a;
        try {
            this.f10700e++;
            int i8 = this.f10701f;
            if (i8 > 0) {
                C2506a[] c2506aArr = this.f10702g;
                int i9 = i8 - 1;
                this.f10701f = i9;
                c2506a = (C2506a) AbstractC1315o.m5662p(c2506aArr[i9]);
                this.f10702g[this.f10701f] = null;
            } else {
                c2506a = new C2506a(new byte[this.f10697b], 0);
                int i10 = this.f10700e;
                C2506a[] c2506aArr2 = this.f10702g;
                if (i10 > c2506aArr2.length) {
                    this.f10702g = (C2506a[]) Arrays.copyOf(c2506aArr2, c2506aArr2.length * 2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return c2506a;
    }

    @Override // p181U0.InterfaceC2507b
    /* JADX INFO: renamed from: c */
    public synchronized void mo11962c() {
        try {
            int i8 = 0;
            int iMax = Math.max(0, AbstractC0144e0.m402k(this.f10699d, this.f10697b) - this.f10700e);
            int i9 = this.f10701f;
            if (iMax >= i9) {
                return;
            }
            if (this.f10698c != null) {
                int i10 = i9 - 1;
                while (i8 <= i10) {
                    C2506a c2506a = (C2506a) AbstractC1315o.m5662p(this.f10702g[i8]);
                    if (c2506a.f10685a == this.f10698c) {
                        i8++;
                    } else {
                        C2506a c2506a2 = (C2506a) AbstractC1315o.m5662p(this.f10702g[i10]);
                        if (c2506a2.f10685a != this.f10698c) {
                            i10--;
                        } else {
                            C2506a[] c2506aArr = this.f10702g;
                            c2506aArr[i8] = c2506a2;
                            c2506aArr[i10] = c2506a;
                            i10--;
                            i8++;
                        }
                    }
                }
                iMax = Math.max(iMax, i8);
                if (iMax >= this.f10701f) {
                    return;
                }
            }
            Arrays.fill(this.f10702g, iMax, this.f10701f, (Object) null);
            this.f10701f = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p181U0.InterfaceC2507b
    /* JADX INFO: renamed from: d */
    public synchronized void mo11963d(InterfaceC2507b.a aVar) {
        while (aVar != null) {
            C2506a[] c2506aArr = this.f10702g;
            int i8 = this.f10701f;
            this.f10701f = i8 + 1;
            c2506aArr[i8] = aVar.mo9855a();
            this.f10700e--;
            aVar = aVar.next();
        }
    }

    @Override // p181U0.InterfaceC2507b
    /* JADX INFO: renamed from: e */
    public int mo11964e() {
        return this.f10697b;
    }

    /* JADX INFO: renamed from: f */
    public synchronized int m11982f() {
        return this.f10701f * this.f10697b;
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m11983g() {
        if (this.f10696a) {
            m11984h(0);
        }
    }

    /* JADX INFO: renamed from: h */
    public synchronized void m11984h(int i8) {
        boolean z8 = i8 < this.f10699d;
        this.f10699d = i8;
        if (z8) {
            mo11962c();
        }
    }

    public C2513h(boolean z8, int i8, int i9) {
        AbstractC1315o.m5650d(i8 > 0);
        AbstractC1315o.m5650d(i9 >= 0);
        this.f10696a = z8;
        this.f10697b = i8;
        this.f10701f = i9;
        this.f10702g = new C2506a[i9 + 100];
        if (i9 <= 0) {
            this.f10698c = null;
            return;
        }
        this.f10698c = new byte[i9 * i8];
        for (int i10 = 0; i10 < i9; i10++) {
            this.f10702g[i10] = new C2506a(this.f10698c, i10 * i8);
        }
    }
}
