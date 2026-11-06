package p319i1;

import p131O4.AbstractC1800j;
import p463y0.AbstractC7846D;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7889x;

/* JADX INFO: renamed from: i1.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6293e implements C7847E.a {

    /* JADX INFO: renamed from: a */
    public final long f28066a;

    /* JADX INFO: renamed from: b */
    public final long f28067b;

    /* JADX INFO: renamed from: c */
    public final long f28068c;

    /* JADX INFO: renamed from: d */
    public final long f28069d;

    /* JADX INFO: renamed from: e */
    public final long f28070e;

    public C6293e(long j8, long j9, long j10, long j11, long j12) {
        this.f28066a = j8;
        this.f28067b = j9;
        this.f28068c = j10;
        this.f28069d = j11;
        this.f28070e = j12;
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
        if (obj != null && C6293e.class == obj.getClass()) {
            C6293e c6293e = (C6293e) obj;
            if (this.f28066a == c6293e.f28066a && this.f28067b == c6293e.f28067b && this.f28068c == c6293e.f28068c && this.f28069d == c6293e.f28069d && this.f28070e == c6293e.f28070e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + AbstractC1800j.m8581c(this.f28066a)) * 31) + AbstractC1800j.m8581c(this.f28067b)) * 31) + AbstractC1800j.m8581c(this.f28068c)) * 31) + AbstractC1800j.m8581c(this.f28069d)) * 31) + AbstractC1800j.m8581c(this.f28070e);
    }

    public String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f28066a + ", photoSize=" + this.f28067b + ", photoPresentationTimestampUs=" + this.f28068c + ", videoStartPosition=" + this.f28069d + ", videoSize=" + this.f28070e;
    }
}
