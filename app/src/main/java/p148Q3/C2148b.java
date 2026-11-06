package p148Q3;

import p076I3.AbstractC1122i;
import p076I3.AbstractC1129p;

/* JADX INFO: renamed from: Q3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2148b extends AbstractC2157k {

    /* JADX INFO: renamed from: a */
    private final long f9210a;

    /* JADX INFO: renamed from: b */
    private final AbstractC1129p f9211b;

    /* JADX INFO: renamed from: c */
    private final AbstractC1122i f9212c;

    C2148b(long j8, AbstractC1129p abstractC1129p, AbstractC1122i abstractC1122i) {
        this.f9210a = j8;
        if (abstractC1129p == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f9211b = abstractC1129p;
        if (abstractC1122i == null) {
            throw new NullPointerException("Null event");
        }
        this.f9212c = abstractC1122i;
    }

    @Override // p148Q3.AbstractC2157k
    /* JADX INFO: renamed from: b */
    public AbstractC1122i mo10262b() {
        return this.f9212c;
    }

    @Override // p148Q3.AbstractC2157k
    /* JADX INFO: renamed from: c */
    public long mo10263c() {
        return this.f9210a;
    }

    @Override // p148Q3.AbstractC2157k
    /* JADX INFO: renamed from: d */
    public AbstractC1129p mo10264d() {
        return this.f9211b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC2157k) {
            AbstractC2157k abstractC2157k = (AbstractC2157k) obj;
            if (this.f9210a == abstractC2157k.mo10263c() && this.f9211b.equals(abstractC2157k.mo10264d()) && this.f9212c.equals(abstractC2157k.mo10262b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j8 = this.f9210a;
        return ((((((int) (j8 ^ (j8 >>> 32))) ^ 1000003) * 1000003) ^ this.f9211b.hashCode()) * 1000003) ^ this.f9212c.hashCode();
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f9210a + ", transportContext=" + this.f9211b + ", event=" + this.f9212c + "}";
    }
}
