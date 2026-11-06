package p019C0;

import p131O4.AbstractC1800j;
import p463y0.AbstractC7846D;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7889x;

/* JADX INFO: renamed from: C0.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0234g implements C7847E.a {

    /* JADX INFO: renamed from: a */
    public final long f757a;

    /* JADX INFO: renamed from: b */
    public final long f758b;

    /* JADX INFO: renamed from: c */
    public final long f759c;

    public C0234g(long j8, long j9, long j10) {
        this.f757a = j8;
        this.f758b = j9;
        this.f759c = j10;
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
        if (!(obj instanceof C0234g)) {
            return false;
        }
        C0234g c0234g = (C0234g) obj;
        return this.f757a == c0234g.f757a && this.f758b == c0234g.f758b && this.f759c == c0234g.f759c;
    }

    public int hashCode() {
        return ((((527 + AbstractC1800j.m8581c(this.f757a)) * 31) + AbstractC1800j.m8581c(this.f758b)) * 31) + AbstractC1800j.m8581c(this.f759c);
    }

    public String toString() {
        return "Mp4Timestamp: creation time=" + this.f757a + ", modification time=" + this.f758b + ", timescale=" + this.f759c;
    }
}
