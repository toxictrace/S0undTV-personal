package p019C0;

import p086J4.AbstractC1315o;
import p131O4.AbstractC1794d;
import p463y0.AbstractC7846D;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7889x;

/* JADX INFO: renamed from: C0.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0233f implements C7847E.a {

    /* JADX INFO: renamed from: a */
    public final float f755a;

    /* JADX INFO: renamed from: b */
    public final float f756b;

    public C0233f(float f9, float f10) {
        AbstractC1315o.m5651e(f9 >= -90.0f && f9 <= 90.0f && f10 >= -180.0f && f10 <= 180.0f, "Invalid latitude or longitude");
        this.f755a = f9;
        this.f756b = f10;
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: a */
    public /* synthetic */ C7889x mo863a() {
        return AbstractC7846D.m36737b(this);
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo864b(C7845C.b bVar) {
        AbstractC7846D.m36738c(this, bVar);
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: c */
    public /* synthetic */ byte[] mo865c() {
        return AbstractC7846D.m36736a(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0233f.class == obj.getClass()) {
            C0233f c0233f = (C0233f) obj;
            if (this.f755a == c0233f.f755a && this.f756b == c0233f.f756b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + AbstractC1794d.m8533a(this.f755a)) * 31) + AbstractC1794d.m8533a(this.f756b);
    }

    public String toString() {
        return "xyz: latitude=" + this.f755a + ", longitude=" + this.f756b;
    }
}
