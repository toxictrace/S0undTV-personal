package p373o1;

import p131O4.AbstractC1794d;
import p463y0.AbstractC7846D;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7889x;

/* JADX INFO: renamed from: o1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6764c implements C7847E.a {

    /* JADX INFO: renamed from: a */
    public final float f29621a;

    /* JADX INFO: renamed from: b */
    public final int f29622b;

    public C6764c(float f9, int i8) {
        this.f29621a = f9;
        this.f29622b = i8;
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
        if (obj != null && C6764c.class == obj.getClass()) {
            C6764c c6764c = (C6764c) obj;
            if (this.f29621a == c6764c.f29621a && this.f29622b == c6764c.f29622b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + AbstractC1794d.m8533a(this.f29621a)) * 31) + this.f29622b;
    }

    public String toString() {
        return "smta: captureFrameRate=" + this.f29621a + ", svcTemporalLayerCount=" + this.f29622b;
    }
}
