package p352l7;

import p169S6.AbstractC2344F;
import p232Z6.AbstractC3123c;
import p305g7.AbstractC6226h;

/* JADX INFO: renamed from: l7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C6581a implements Iterable {

    /* JADX INFO: renamed from: q */
    public static final a f28897q = new a(null);

    /* JADX INFO: renamed from: n */
    private final int f28898n;

    /* JADX INFO: renamed from: o */
    private final int f28899o;

    /* JADX INFO: renamed from: p */
    private final int f28900p;

    /* JADX INFO: renamed from: l7.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C6581a m32082a(int i8, int i9, int i10) {
            return new C6581a(i8, i9, i10);
        }

        private a() {
        }
    }

    public C6581a(int i8, int i9, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i10 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f28898n = i8;
        this.f28899o = AbstractC3123c.m14228b(i8, i9, i10);
        this.f28900p = i10;
    }

    /* JADX INFO: renamed from: b */
    public final int m32078b() {
        return this.f28898n;
    }

    /* JADX INFO: renamed from: d */
    public final int m32079d() {
        return this.f28899o;
    }

    /* JADX INFO: renamed from: e */
    public final int m32080e() {
        return this.f28900p;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C6581a)) {
            return false;
        }
        if (isEmpty() && ((C6581a) obj).isEmpty()) {
            return true;
        }
        C6581a c6581a = (C6581a) obj;
        return this.f28898n == c6581a.f28898n && this.f28899o == c6581a.f28899o && this.f28900p == c6581a.f28900p;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public AbstractC2344F iterator() {
        return new C6582b(this.f28898n, this.f28899o, this.f28900p);
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f28898n * 31) + this.f28899o) * 31) + this.f28900p;
    }

    public boolean isEmpty() {
        if (this.f28900p > 0) {
            return this.f28898n > this.f28899o;
        }
        return this.f28898n < this.f28899o;
    }

    public String toString() {
        StringBuilder sb;
        int i8;
        if (this.f28900p > 0) {
            sb = new StringBuilder();
            sb.append(this.f28898n);
            sb.append("..");
            sb.append(this.f28899o);
            sb.append(" step ");
            i8 = this.f28900p;
        } else {
            sb = new StringBuilder();
            sb.append(this.f28898n);
            sb.append(" downTo ");
            sb.append(this.f28899o);
            sb.append(" step ");
            i8 = -this.f28900p;
        }
        sb.append(i8);
        return sb.toString();
    }
}
