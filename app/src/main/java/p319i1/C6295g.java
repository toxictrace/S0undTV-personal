package p319i1;

import p131O4.AbstractC1800j;
import p463y0.AbstractC7846D;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7889x;

/* JADX INFO: renamed from: i1.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6295g implements C7847E.a {

    /* JADX INFO: renamed from: a */
    public final long f28071a;

    public C6295g(long j8) {
        this.f28071a = j8;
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
        return obj != null && C6295g.class == obj.getClass() && this.f28071a == ((C6295g) obj).f28071a;
    }

    public int hashCode() {
        return 527 + AbstractC1800j.m8581c(this.f28071a);
    }

    public String toString() {
        return "ThumbnailMetadata: presentationTimeUs=" + this.f28071a;
    }
}
