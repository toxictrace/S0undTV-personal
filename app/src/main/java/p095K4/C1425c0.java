package p095K4;

import java.io.Serializable;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: K4.c0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1425c0 extends AbstractC1415V implements Serializable {

    /* JADX INFO: renamed from: n */
    final AbstractC1415V f5917n;

    C1425c0(AbstractC1415V abstractC1415V) {
        this.f5917n = (AbstractC1415V) AbstractC1315o.m5662p(abstractC1415V);
    }

    @Override // p095K4.AbstractC1415V, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f5917n.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1425c0) {
            return this.f5917n.equals(((C1425c0) obj).f5917n);
        }
        return false;
    }

    @Override // p095K4.AbstractC1415V
    /* JADX INFO: renamed from: g */
    public AbstractC1415V mo6493g() {
        return this.f5917n;
    }

    public int hashCode() {
        return -this.f5917n.hashCode();
    }

    public String toString() {
        return this.f5917n + ".reverse()";
    }
}
