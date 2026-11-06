package p408s;

import java.util.Arrays;
import p169S6.AbstractC2364j;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p417t.AbstractC7295a;

/* JADX INFO: renamed from: s.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7177q implements Cloneable {

    /* JADX INFO: renamed from: n */
    public /* synthetic */ boolean f31239n;

    /* JADX INFO: renamed from: o */
    public /* synthetic */ int[] f31240o;

    /* JADX INFO: renamed from: p */
    public /* synthetic */ Object[] f31241p;

    /* JADX INFO: renamed from: q */
    public /* synthetic */ int f31242q;

    public C7177q() {
        this(0, 1, null);
    }

    /* JADX INFO: renamed from: a */
    public void m33879a(int i8, Object obj) {
        int i9 = this.f31242q;
        if (i9 != 0 && i8 <= this.f31240o[i9 - 1]) {
            m33886i(i8, obj);
            return;
        }
        if (this.f31239n && i9 >= this.f31240o.length) {
            AbstractC7178r.m33893e(this);
        }
        int i10 = this.f31242q;
        if (i10 >= this.f31240o.length) {
            int iM34303e = AbstractC7295a.m34303e(i10 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.f31240o, iM34303e);
            AbstractC6232n.m31002d(iArrCopyOf, "copyOf(...)");
            this.f31240o = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f31241p, iM34303e);
            AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
            this.f31241p = objArrCopyOf;
        }
        this.f31240o[i10] = i8;
        this.f31241p[i10] = obj;
        this.f31242q = i10 + 1;
    }

    /* JADX INFO: renamed from: b */
    public void m33880b() {
        int i8 = this.f31242q;
        Object[] objArr = this.f31241p;
        for (int i9 = 0; i9 < i8; i9++) {
            objArr[i9] = null;
        }
        this.f31242q = 0;
        this.f31239n = false;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C7177q clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        AbstractC6232n.m31001c(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        C7177q c7177q = (C7177q) objClone;
        c7177q.f31240o = (int[]) this.f31240o.clone();
        c7177q.f31241p = (Object[]) this.f31241p.clone();
        return c7177q;
    }

    /* JADX INFO: renamed from: d */
    public Object m33882d(int i8) {
        return AbstractC7178r.m33891c(this, i8);
    }

    /* JADX INFO: renamed from: e */
    public Object m33883e(int i8, Object obj) {
        return AbstractC7178r.m33892d(this, i8, obj);
    }

    /* JADX INFO: renamed from: g */
    public int m33884g(Object obj) {
        if (this.f31239n) {
            AbstractC7178r.m33893e(this);
        }
        int i8 = this.f31242q;
        for (int i9 = 0; i9 < i8; i9++) {
            if (this.f31241p[i9] == obj) {
                return i9;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    public int m33885h(int i8) {
        if (this.f31239n) {
            AbstractC7178r.m33893e(this);
        }
        return this.f31240o[i8];
    }

    /* JADX INFO: renamed from: i */
    public void m33886i(int i8, Object obj) {
        int iM34299a = AbstractC7295a.m34299a(this.f31240o, this.f31242q, i8);
        if (iM34299a >= 0) {
            this.f31241p[iM34299a] = obj;
            return;
        }
        int i9 = ~iM34299a;
        if (i9 < this.f31242q && this.f31241p[i9] == AbstractC7178r.f31243a) {
            this.f31240o[i9] = i8;
            this.f31241p[i9] = obj;
            return;
        }
        if (this.f31239n && this.f31242q >= this.f31240o.length) {
            AbstractC7178r.m33893e(this);
            i9 = ~AbstractC7295a.m34299a(this.f31240o, this.f31242q, i8);
        }
        int i10 = this.f31242q;
        if (i10 >= this.f31240o.length) {
            int iM34303e = AbstractC7295a.m34303e(i10 + 1);
            int[] iArrCopyOf = Arrays.copyOf(this.f31240o, iM34303e);
            AbstractC6232n.m31002d(iArrCopyOf, "copyOf(...)");
            this.f31240o = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f31241p, iM34303e);
            AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
            this.f31241p = objArrCopyOf;
        }
        int i11 = this.f31242q;
        if (i11 - i9 != 0) {
            int[] iArr = this.f31240o;
            int i12 = i9 + 1;
            AbstractC2364j.m10984g(iArr, iArr, i12, i9, i11);
            Object[] objArr = this.f31241p;
            AbstractC2364j.m10986i(objArr, objArr, i12, i9, this.f31242q);
        }
        this.f31240o[i9] = i8;
        this.f31241p[i9] = obj;
        this.f31242q++;
    }

    /* JADX INFO: renamed from: j */
    public int m33887j() {
        if (this.f31239n) {
            AbstractC7178r.m33893e(this);
        }
        return this.f31242q;
    }

    /* JADX INFO: renamed from: l */
    public Object m33888l(int i8) {
        if (this.f31239n) {
            AbstractC7178r.m33893e(this);
        }
        Object[] objArr = this.f31241p;
        if (i8 < objArr.length) {
            return objArr[i8];
        }
        C7167g c7167g = C7167g.f31210a;
        throw new ArrayIndexOutOfBoundsException();
    }

    public String toString() {
        if (m33887j() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f31242q * 28);
        sb.append('{');
        int i8 = this.f31242q;
        for (int i9 = 0; i9 < i8; i9++) {
            if (i9 > 0) {
                sb.append(", ");
            }
            sb.append(m33885h(i9));
            sb.append('=');
            Object objM33888l = m33888l(i9);
            if (objM33888l != this) {
                sb.append(objM33888l);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        AbstractC6232n.m31002d(string, "toString(...)");
        return string;
    }

    public C7177q(int i8) {
        if (i8 == 0) {
            this.f31240o = AbstractC7295a.f31525a;
            this.f31241p = AbstractC7295a.f31527c;
        } else {
            int iM34303e = AbstractC7295a.m34303e(i8);
            this.f31240o = new int[iM34303e];
            this.f31241p = new Object[iM34303e];
        }
    }

    public /* synthetic */ C7177q(int i8, int i9, AbstractC6226h abstractC6226h) {
        this((i9 & 1) != 0 ? 10 : i8);
    }
}
