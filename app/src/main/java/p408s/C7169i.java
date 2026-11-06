package p408s;

import java.util.Arrays;
import p169S6.AbstractC2364j;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p417t.AbstractC7295a;
import p417t.AbstractC7298d;

/* JADX INFO: renamed from: s.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7169i implements Cloneable {

    /* JADX INFO: renamed from: n */
    public /* synthetic */ boolean f31214n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ long[] f31215o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object[] f31216p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ int f31217q;

    public C7169i() {
        this(0, 1, null);
    }

    /* JADX INFO: renamed from: a */
    public void m33827a(long j8, Object obj) {
        int i8 = this.f31217q;
        if (i8 != 0 && j8 <= this.f31215o[i8 - 1]) {
            m33835j(j8, obj);
            return;
        }
        if (this.f31214n) {
            long[] jArr = this.f31215o;
            if (i8 >= jArr.length) {
                Object[] objArr = this.f31216p;
                int i9 = 0;
                for (int i10 = 0; i10 < i8; i10++) {
                    Object obj2 = objArr[i10];
                    if (obj2 != AbstractC7170j.f31218a) {
                        if (i10 != i9) {
                            jArr[i9] = jArr[i10];
                            objArr[i9] = obj2;
                            objArr[i10] = null;
                        }
                        i9++;
                    }
                }
                this.f31214n = false;
                this.f31217q = i9;
            }
        }
        int i11 = this.f31217q;
        if (i11 >= this.f31215o.length) {
            int iM34304f = AbstractC7295a.m34304f(i11 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.f31215o, iM34304f);
            AbstractC6232n.m31002d(jArrCopyOf, "copyOf(...)");
            this.f31215o = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f31216p, iM34304f);
            AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
            this.f31216p = objArrCopyOf;
        }
        this.f31215o[i11] = j8;
        this.f31216p[i11] = obj;
        this.f31217q = i11 + 1;
    }

    /* JADX INFO: renamed from: b */
    public void m33828b() {
        int i8 = this.f31217q;
        Object[] objArr = this.f31216p;
        for (int i9 = 0; i9 < i8; i9++) {
            objArr[i9] = null;
        }
        this.f31217q = 0;
        this.f31214n = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C7169i clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        AbstractC6232n.m31001c(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C7169i c7169i = (C7169i) objClone;
        c7169i.f31215o = (long[]) this.f31215o.clone();
        c7169i.f31216p = (Object[]) this.f31216p.clone();
        return c7169i;
    }

    /* JADX INFO: renamed from: d */
    public boolean m33830d(long j8) {
        return m33833h(j8) >= 0;
    }

    /* JADX INFO: renamed from: e */
    public Object m33831e(long j8) {
        int iM34300b = AbstractC7295a.m34300b(this.f31215o, this.f31217q, j8);
        if (iM34300b < 0 || this.f31216p[iM34300b] == AbstractC7170j.f31218a) {
            return null;
        }
        return this.f31216p[iM34300b];
    }

    /* JADX INFO: renamed from: g */
    public Object m33832g(long j8, Object obj) {
        int iM34300b = AbstractC7295a.m34300b(this.f31215o, this.f31217q, j8);
        return (iM34300b < 0 || this.f31216p[iM34300b] == AbstractC7170j.f31218a) ? obj : this.f31216p[iM34300b];
    }

    /* JADX INFO: renamed from: h */
    public int m33833h(long j8) {
        if (this.f31214n) {
            int i8 = this.f31217q;
            long[] jArr = this.f31215o;
            Object[] objArr = this.f31216p;
            int i9 = 0;
            for (int i10 = 0; i10 < i8; i10++) {
                Object obj = objArr[i10];
                if (obj != AbstractC7170j.f31218a) {
                    if (i10 != i9) {
                        jArr[i9] = jArr[i10];
                        objArr[i9] = obj;
                        objArr[i10] = null;
                    }
                    i9++;
                }
            }
            this.f31214n = false;
            this.f31217q = i9;
        }
        return AbstractC7295a.m34300b(this.f31215o, this.f31217q, j8);
    }

    /* JADX INFO: renamed from: i */
    public long m33834i(int i8) {
        if (!(i8 >= 0 && i8 < this.f31217q)) {
            AbstractC7298d.m34310a("Expected index to be within 0..size()-1, but was " + i8);
        }
        if (this.f31214n) {
            int i9 = this.f31217q;
            long[] jArr = this.f31215o;
            Object[] objArr = this.f31216p;
            int i10 = 0;
            for (int i11 = 0; i11 < i9; i11++) {
                Object obj = objArr[i11];
                if (obj != AbstractC7170j.f31218a) {
                    if (i11 != i10) {
                        jArr[i10] = jArr[i11];
                        objArr[i10] = obj;
                        objArr[i11] = null;
                    }
                    i10++;
                }
            }
            this.f31214n = false;
            this.f31217q = i10;
        }
        return this.f31215o[i8];
    }

    /* JADX INFO: renamed from: j */
    public void m33835j(long j8, Object obj) {
        int iM34300b = AbstractC7295a.m34300b(this.f31215o, this.f31217q, j8);
        if (iM34300b >= 0) {
            this.f31216p[iM34300b] = obj;
            return;
        }
        int i8 = ~iM34300b;
        if (i8 < this.f31217q && this.f31216p[i8] == AbstractC7170j.f31218a) {
            this.f31215o[i8] = j8;
            this.f31216p[i8] = obj;
            return;
        }
        if (this.f31214n) {
            int i9 = this.f31217q;
            long[] jArr = this.f31215o;
            if (i9 >= jArr.length) {
                Object[] objArr = this.f31216p;
                int i10 = 0;
                for (int i11 = 0; i11 < i9; i11++) {
                    Object obj2 = objArr[i11];
                    if (obj2 != AbstractC7170j.f31218a) {
                        if (i11 != i10) {
                            jArr[i10] = jArr[i11];
                            objArr[i10] = obj2;
                            objArr[i11] = null;
                        }
                        i10++;
                    }
                }
                this.f31214n = false;
                this.f31217q = i10;
                i8 = ~AbstractC7295a.m34300b(this.f31215o, i10, j8);
            }
        }
        int i12 = this.f31217q;
        if (i12 >= this.f31215o.length) {
            int iM34304f = AbstractC7295a.m34304f(i12 + 1);
            long[] jArrCopyOf = Arrays.copyOf(this.f31215o, iM34304f);
            AbstractC6232n.m31002d(jArrCopyOf, "copyOf(...)");
            this.f31215o = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f31216p, iM34304f);
            AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
            this.f31216p = objArrCopyOf;
        }
        int i13 = this.f31217q;
        if (i13 - i8 != 0) {
            long[] jArr2 = this.f31215o;
            int i14 = i8 + 1;
            AbstractC2364j.m10985h(jArr2, jArr2, i14, i8, i13);
            Object[] objArr2 = this.f31216p;
            AbstractC2364j.m10986i(objArr2, objArr2, i14, i8, this.f31217q);
        }
        this.f31215o[i8] = j8;
        this.f31216p[i8] = obj;
        this.f31217q++;
    }

    /* JADX INFO: renamed from: l */
    public void m33836l(long j8) {
        int iM34300b = AbstractC7295a.m34300b(this.f31215o, this.f31217q, j8);
        if (iM34300b < 0 || this.f31216p[iM34300b] == AbstractC7170j.f31218a) {
            return;
        }
        this.f31216p[iM34300b] = AbstractC7170j.f31218a;
        this.f31214n = true;
    }

    /* JADX INFO: renamed from: o */
    public void m33837o(int i8) {
        if (this.f31216p[i8] != AbstractC7170j.f31218a) {
            this.f31216p[i8] = AbstractC7170j.f31218a;
            this.f31214n = true;
        }
    }

    /* JADX INFO: renamed from: p */
    public int m33838p() {
        if (this.f31214n) {
            int i8 = this.f31217q;
            long[] jArr = this.f31215o;
            Object[] objArr = this.f31216p;
            int i9 = 0;
            for (int i10 = 0; i10 < i8; i10++) {
                Object obj = objArr[i10];
                if (obj != AbstractC7170j.f31218a) {
                    if (i10 != i9) {
                        jArr[i9] = jArr[i10];
                        objArr[i9] = obj;
                        objArr[i10] = null;
                    }
                    i9++;
                }
            }
            this.f31214n = false;
            this.f31217q = i9;
        }
        return this.f31217q;
    }

    /* JADX INFO: renamed from: q */
    public Object m33839q(int i8) {
        if (!(i8 >= 0 && i8 < this.f31217q)) {
            AbstractC7298d.m34310a("Expected index to be within 0..size()-1, but was " + i8);
        }
        if (this.f31214n) {
            int i9 = this.f31217q;
            long[] jArr = this.f31215o;
            Object[] objArr = this.f31216p;
            int i10 = 0;
            for (int i11 = 0; i11 < i9; i11++) {
                Object obj = objArr[i11];
                if (obj != AbstractC7170j.f31218a) {
                    if (i11 != i10) {
                        jArr[i10] = jArr[i11];
                        objArr[i10] = obj;
                        objArr[i11] = null;
                    }
                    i10++;
                }
            }
            this.f31214n = false;
            this.f31217q = i10;
        }
        return this.f31216p[i8];
    }

    public String toString() {
        if (m33838p() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f31217q * 28);
        sb.append('{');
        int i8 = this.f31217q;
        for (int i9 = 0; i9 < i8; i9++) {
            if (i9 > 0) {
                sb.append(", ");
            }
            sb.append(m33834i(i9));
            sb.append('=');
            Object objM33839q = m33839q(i9);
            if (objM33839q != sb) {
                sb.append(objM33839q);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        AbstractC6232n.m31002d(string, "toString(...)");
        return string;
    }

    public C7169i(int i8) {
        if (i8 == 0) {
            this.f31215o = AbstractC7295a.f31526b;
            this.f31216p = AbstractC7295a.f31527c;
        } else {
            int iM34304f = AbstractC7295a.m34304f(i8);
            this.f31215o = new long[iM34304f];
            this.f31216p = new Object[iM34304f];
        }
    }

    public /* synthetic */ C7169i(int i8, int i9, AbstractC6226h abstractC6226h) {
        this((i9 & 1) != 0 ? 10 : i8);
    }
}
