package p172T0;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p154R0.AbstractC2198b;
import p463y0.C7857O;
import p463y0.C7889x;

/* JADX INFO: renamed from: T0.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2386c implements InterfaceC2402s {

    /* JADX INFO: renamed from: i */
    public static final Comparator f9827i = new Comparator() { // from class: T0.b
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Integer.compare(((C7889x) obj2).f34887k, ((C7889x) obj).f34887k);
        }
    };

    /* JADX INFO: renamed from: a */
    protected final C7857O f9828a;

    /* JADX INFO: renamed from: b */
    protected final int f9829b;

    /* JADX INFO: renamed from: c */
    protected final int[] f9830c;

    /* JADX INFO: renamed from: d */
    private final int f9831d;

    /* JADX INFO: renamed from: e */
    private final C7889x[] f9832e;

    /* JADX INFO: renamed from: f */
    private final long[] f9833f;

    /* JADX INFO: renamed from: g */
    private int f9834g;

    /* JADX INFO: renamed from: h */
    private boolean f9835h;

    public AbstractC2386c(C7857O c7857o, int... iArr) {
        this(c7857o, iArr, 0);
    }

    @Override // p172T0.InterfaceC2406w
    /* JADX INFO: renamed from: a */
    public final C7857O mo9720a() {
        return this.f9828a;
    }

    @Override // p172T0.InterfaceC2406w
    /* JADX INFO: renamed from: b */
    public final C7889x mo9721b(int i8) {
        return this.f9832e[i8];
    }

    @Override // p172T0.InterfaceC2406w
    /* JADX INFO: renamed from: c */
    public final int mo11145c(int i8) {
        return this.f9830c[i8];
    }

    @Override // p172T0.InterfaceC2406w
    /* JADX INFO: renamed from: d */
    public final int mo11146d(int i8) {
        for (int i9 = 0; i9 < this.f9829b; i9++) {
            if (this.f9830c[i9] == i8) {
                return i9;
            }
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AbstractC2386c abstractC2386c = (AbstractC2386c) obj;
            if (this.f9828a.equals(abstractC2386c.f9828a) && Arrays.equals(this.f9830c, abstractC2386c.f9830c)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final int m11147f(C7889x c7889x) {
        for (int i8 = 0; i8 < this.f9829b; i8++) {
            if (this.f9832e[i8] == c7889x) {
                return i8;
            }
        }
        return -1;
    }

    @Override // p172T0.InterfaceC2402s
    /* JADX INFO: renamed from: h */
    public boolean mo11148h(int i8, long j8) {
        return this.f9833f[i8] > j8;
    }

    public int hashCode() {
        if (this.f9834g == 0) {
            this.f9834g = (System.identityHashCode(this.f9828a) * 31) + Arrays.hashCode(this.f9830c);
        }
        return this.f9834g;
    }

    @Override // p172T0.InterfaceC2402s
    /* JADX INFO: renamed from: j */
    public /* synthetic */ boolean mo11149j(long j8, AbstractC2198b abstractC2198b, List list) {
        return AbstractC2401r.m11289c(this, j8, abstractC2198b, list);
    }

    @Override // p172T0.InterfaceC2402s
    /* JADX INFO: renamed from: k */
    public void mo11150k() {
        Arrays.fill(this.f9833f, 0L);
    }

    @Override // p172T0.InterfaceC2406w
    public final int length() {
        return this.f9830c.length;
    }

    @Override // p172T0.InterfaceC2402s
    /* JADX INFO: renamed from: m */
    public void mo11151m(boolean z8) {
        this.f9835h = z8;
    }

    @Override // p172T0.InterfaceC2402s
    /* JADX INFO: renamed from: o */
    public int mo11137o(long j8, List list) {
        return list.size();
    }

    @Override // p172T0.InterfaceC2402s
    /* JADX INFO: renamed from: p */
    public final int mo11152p() {
        return this.f9830c[mo11134i()];
    }

    @Override // p172T0.InterfaceC2402s
    /* JADX INFO: renamed from: q */
    public final C7889x mo9722q() {
        return this.f9832e[mo11134i()];
    }

    @Override // p172T0.InterfaceC2402s
    /* JADX INFO: renamed from: s */
    public boolean mo11153s(int i8, long j8) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zMo11148h = mo11148h(i8, jElapsedRealtime);
        int i9 = 0;
        while (i9 < this.f9829b && !zMo11148h) {
            zMo11148h = (i9 == i8 || mo11148h(i9, jElapsedRealtime)) ? false : true;
            i9++;
        }
        if (!zMo11148h) {
            return false;
        }
        long[] jArr = this.f9833f;
        jArr[i8] = Math.max(jArr[i8], AbstractC0144e0.m378c(jElapsedRealtime, j8, Long.MAX_VALUE));
        return true;
    }

    @Override // p172T0.InterfaceC2402s
    /* JADX INFO: renamed from: v */
    public /* synthetic */ void mo11154v() {
        AbstractC2401r.m11287a(this);
    }

    @Override // p172T0.InterfaceC2402s
    /* JADX INFO: renamed from: w */
    public /* synthetic */ void mo11155w() {
        AbstractC2401r.m11288b(this);
    }

    public AbstractC2386c(C7857O c7857o, int[] iArr, int i8) {
        this(c7857o, iArr, i8, f9827i);
    }

    protected AbstractC2386c(C7857O c7857o, int[] iArr, int i8, Comparator comparator) {
        AbstractC1315o.m5667u(iArr.length > 0);
        this.f9831d = i8;
        this.f9828a = (C7857O) AbstractC1315o.m5662p(c7857o);
        int length = iArr.length;
        this.f9829b = length;
        this.f9832e = new C7889x[length];
        for (int i9 = 0; i9 < iArr.length; i9++) {
            this.f9832e[i9] = c7857o.m36879a(iArr[i9]);
        }
        Arrays.sort(this.f9832e, (Comparator) AbstractC1315o.m5662p(comparator));
        this.f9830c = new int[this.f9829b];
        int i10 = 0;
        while (true) {
            int i11 = this.f9829b;
            if (i10 < i11) {
                this.f9830c[i10] = c7857o.m36880b(this.f9832e[i10]);
                i10++;
            } else {
                this.f9833f = new long[i11];
                this.f9835h = false;
                return;
            }
        }
    }

    @Override // p172T0.InterfaceC2402s
    /* JADX INFO: renamed from: g */
    public void mo11133g() {
    }

    @Override // p172T0.InterfaceC2402s
    /* JADX INFO: renamed from: n */
    public void mo11136n() {
    }

    @Override // p172T0.InterfaceC2402s
    /* JADX INFO: renamed from: t */
    public void mo11139t(float f9) {
    }
}
