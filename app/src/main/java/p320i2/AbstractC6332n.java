package p320i2;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: i2.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6332n {
    /* JADX INFO: renamed from: a */
    public abstract AbstractC6331m mo31313a(String str);

    /* JADX INFO: renamed from: b */
    public final AbstractC6331m m31314b(String str) {
        AbstractC6232n.m31003e(str, "className");
        AbstractC6331m abstractC6331mMo31313a = mo31313a(str);
        return abstractC6331mMo31313a == null ? AbstractC6333o.m31315a(str) : abstractC6331mMo31313a;
    }
}
