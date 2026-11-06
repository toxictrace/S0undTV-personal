package p095K4;

import java.io.Serializable;

/* JADX INFO: renamed from: K4.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C1450v extends AbstractC1428e implements Serializable {

    /* JADX INFO: renamed from: n */
    final Object f6010n;

    /* JADX INFO: renamed from: o */
    final Object f6011o;

    C1450v(Object obj, Object obj2) {
        this.f6010n = obj;
        this.f6011o = obj2;
    }

    @Override // p095K4.AbstractC1428e, java.util.Map.Entry
    public final Object getKey() {
        return this.f6010n;
    }

    @Override // p095K4.AbstractC1428e, java.util.Map.Entry
    public final Object getValue() {
        return this.f6011o;
    }

    @Override // p095K4.AbstractC1428e, java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }
}
