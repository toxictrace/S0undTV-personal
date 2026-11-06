package p010B0;

import java.util.Arrays;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: B0.S */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0127S {

    /* JADX INFO: renamed from: a */
    private long[] f446a;

    /* JADX INFO: renamed from: b */
    private Object[] f447b;

    /* JADX INFO: renamed from: c */
    private int f448c;

    /* JADX INFO: renamed from: d */
    private int f449d;

    public C0127S() {
        this(10);
    }

    /* JADX INFO: renamed from: b */
    private void m270b(long j8, Object obj) {
        int i8 = this.f448c;
        int i9 = this.f449d;
        Object[] objArr = this.f447b;
        int length = (i8 + i9) % objArr.length;
        this.f446a[length] = j8;
        objArr[length] = obj;
        this.f449d = i9 + 1;
    }

    /* JADX INFO: renamed from: d */
    private void m271d(long j8) {
        int i8 = this.f449d;
        if (i8 > 0) {
            if (j8 <= this.f446a[((this.f448c + i8) - 1) % this.f447b.length]) {
                m277c();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m272e() {
        int length = this.f447b.length;
        if (this.f449d < length) {
            return;
        }
        int i8 = length * 2;
        long[] jArr = new long[i8];
        Object[] objArrM273f = m273f(i8);
        int i9 = this.f448c;
        int i10 = length - i9;
        System.arraycopy(this.f446a, i9, jArr, 0, i10);
        System.arraycopy(this.f447b, this.f448c, objArrM273f, 0, i10);
        int i11 = this.f448c;
        if (i11 > 0) {
            System.arraycopy(this.f446a, 0, jArr, i10, i11);
            System.arraycopy(this.f447b, 0, objArrM273f, i10, this.f448c);
        }
        this.f446a = jArr;
        this.f447b = objArrM273f;
        this.f448c = 0;
    }

    /* JADX INFO: renamed from: f */
    private static Object[] m273f(int i8) {
        return new Object[i8];
    }

    /* JADX INFO: renamed from: h */
    private Object m274h(long j8, boolean z8) {
        Object objM275k = null;
        long j9 = Long.MAX_VALUE;
        while (this.f449d > 0) {
            long j10 = j8 - this.f446a[this.f448c];
            if (j10 < 0 && (z8 || (-j10) >= j9)) {
                break;
            }
            objM275k = m275k();
            j9 = j10;
        }
        return objM275k;
    }

    /* JADX INFO: renamed from: k */
    private Object m275k() {
        AbstractC1315o.m5667u(this.f449d > 0);
        Object[] objArr = this.f447b;
        int i8 = this.f448c;
        Object obj = objArr[i8];
        objArr[i8] = null;
        this.f448c = (i8 + 1) % objArr.length;
        this.f449d--;
        return obj;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m276a(long j8, Object obj) {
        m271d(j8);
        m272e();
        m270b(j8, obj);
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m277c() {
        this.f448c = 0;
        this.f449d = 0;
        Arrays.fill(this.f447b, (Object) null);
    }

    /* JADX INFO: renamed from: g */
    public synchronized Object m278g(long j8) {
        return m274h(j8, false);
    }

    /* JADX INFO: renamed from: i */
    public synchronized Object m279i() {
        return this.f449d == 0 ? null : m275k();
    }

    /* JADX INFO: renamed from: j */
    public synchronized Object m280j(long j8) {
        return m274h(j8, true);
    }

    /* JADX INFO: renamed from: l */
    public synchronized int m281l() {
        return this.f449d;
    }

    public C0127S(int i8) {
        this.f446a = new long[i8];
        this.f447b = m273f(i8);
    }
}
