package p305g7;

import java.io.Serializable;

/* JADX INFO: renamed from: g7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C6219a implements InterfaceC6228j, Serializable {

    /* JADX INFO: renamed from: n */
    protected final Object f27853n;

    /* JADX INFO: renamed from: o */
    private final Class f27854o;

    /* JADX INFO: renamed from: p */
    private final String f27855p;

    /* JADX INFO: renamed from: q */
    private final String f27856q;

    /* JADX INFO: renamed from: r */
    private final boolean f27857r;

    /* JADX INFO: renamed from: s */
    private final int f27858s;

    /* JADX INFO: renamed from: t */
    private final int f27859t;

    public C6219a(int i8, Object obj, Class cls, String str, String str2, int i9) {
        this.f27853n = obj;
        this.f27854o = cls;
        this.f27855p = str;
        this.f27856q = str2;
        this.f27857r = (i9 & 1) == 1;
        this.f27858s = i8;
        this.f27859t = i9 >> 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6219a)) {
            return false;
        }
        C6219a c6219a = (C6219a) obj;
        return this.f27857r == c6219a.f27857r && this.f27858s == c6219a.f27858s && this.f27859t == c6219a.f27859t && AbstractC6232n.m30999a(this.f27853n, c6219a.f27853n) && AbstractC6232n.m30999a(this.f27854o, c6219a.f27854o) && this.f27855p.equals(c6219a.f27855p) && this.f27856q.equals(c6219a.f27856q);
    }

    @Override // p305g7.InterfaceC6228j
    public int getArity() {
        return this.f27858s;
    }

    public int hashCode() {
        Object obj = this.f27853n;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.f27854o;
        return ((((((((((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31) + this.f27855p.hashCode()) * 31) + this.f27856q.hashCode()) * 31) + (this.f27857r ? 1231 : 1237)) * 31) + this.f27858s) * 31) + this.f27859t;
    }

    public String toString() {
        return AbstractC6215C.m30958g(this);
    }
}
