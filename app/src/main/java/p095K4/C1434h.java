package p095K4;

import java.io.Serializable;
import p086J4.AbstractC1311k;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1306f;

/* JADX INFO: renamed from: K4.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1434h extends AbstractC1415V implements Serializable {

    /* JADX INFO: renamed from: n */
    final InterfaceC1306f f5970n;

    /* JADX INFO: renamed from: o */
    final AbstractC1415V f5971o;

    C1434h(InterfaceC1306f interfaceC1306f, AbstractC1415V abstractC1415V) {
        this.f5970n = (InterfaceC1306f) AbstractC1315o.m5662p(interfaceC1306f);
        this.f5971o = (AbstractC1415V) AbstractC1315o.m5662p(abstractC1415V);
    }

    @Override // p095K4.AbstractC1415V, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.f5971o.compare(this.f5970n.apply(obj), this.f5970n.apply(obj2));
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1434h) {
            C1434h c1434h = (C1434h) obj;
            if (this.f5970n.equals(c1434h.f5970n) && this.f5971o.equals(c1434h.f5971o)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC1311k.m5638b(this.f5970n, this.f5971o);
    }

    public String toString() {
        return this.f5971o + ".onResultOf(" + this.f5970n + ")";
    }
}
