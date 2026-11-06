package p415s6;

/* JADX INFO: renamed from: s6.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7266q implements Comparable {

    /* JADX INFO: renamed from: n */
    public final int f31439n;

    /* JADX INFO: renamed from: o */
    public final int f31440o;

    public C7266q(int i8, int i9) {
        this.f31439n = i8;
        this.f31440o = i9;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(C7266q c7266q) {
        int i8 = this.f31440o * this.f31439n;
        int i9 = c7266q.f31440o * c7266q.f31439n;
        if (i9 < i8) {
            return 1;
        }
        return i9 > i8 ? -1 : 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C7266q c7266q = (C7266q) obj;
            if (this.f31439n == c7266q.f31439n && this.f31440o == c7266q.f31440o) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public C7266q m34081f() {
        return new C7266q(this.f31440o, this.f31439n);
    }

    public int hashCode() {
        return (this.f31439n * 31) + this.f31440o;
    }

    /* JADX INFO: renamed from: i */
    public C7266q m34082i(C7266q c7266q) {
        int i8 = this.f31439n;
        int i9 = c7266q.f31440o;
        int i10 = i8 * i9;
        int i11 = c7266q.f31439n;
        int i12 = this.f31440o;
        return i10 <= i11 * i12 ? new C7266q(i11, (i12 * i11) / i8) : new C7266q((i8 * i9) / i12, i9);
    }

    /* JADX INFO: renamed from: j */
    public C7266q m34083j(C7266q c7266q) {
        int i8 = this.f31439n;
        int i9 = c7266q.f31440o;
        int i10 = i8 * i9;
        int i11 = c7266q.f31439n;
        int i12 = this.f31440o;
        return i10 >= i11 * i12 ? new C7266q(i11, (i12 * i11) / i8) : new C7266q((i8 * i9) / i12, i9);
    }

    public String toString() {
        return this.f31439n + "x" + this.f31440o;
    }
}
