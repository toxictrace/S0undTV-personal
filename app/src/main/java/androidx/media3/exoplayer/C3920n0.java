package androidx.media3.exoplayer;

import java.util.Objects;
import p086J4.AbstractC1315o;
import p145Q0.InterfaceC2039G;

/* JADX INFO: renamed from: androidx.media3.exoplayer.n0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3920n0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2039G.b f18088a;

    /* JADX INFO: renamed from: b */
    public final long f18089b;

    /* JADX INFO: renamed from: c */
    public final long f18090c;

    /* JADX INFO: renamed from: d */
    public final long f18091d;

    /* JADX INFO: renamed from: e */
    public final long f18092e;

    /* JADX INFO: renamed from: f */
    public final boolean f18093f;

    /* JADX INFO: renamed from: g */
    public final boolean f18094g;

    /* JADX INFO: renamed from: h */
    public final boolean f18095h;

    /* JADX INFO: renamed from: i */
    public final boolean f18096i;

    C3920n0(InterfaceC2039G.b bVar, long j8, long j9, long j10, long j11, boolean z8, boolean z9, boolean z10, boolean z11) {
        boolean z12 = true;
        AbstractC1315o.m5650d(!z11 || z9);
        AbstractC1315o.m5650d(!z10 || z9);
        if (z8 && (z9 || z10 || z11)) {
            z12 = false;
        }
        AbstractC1315o.m5650d(z12);
        this.f18088a = bVar;
        this.f18089b = j8;
        this.f18090c = j9;
        this.f18091d = j10;
        this.f18092e = j11;
        this.f18093f = z8;
        this.f18094g = z9;
        this.f18095h = z10;
        this.f18096i = z11;
    }

    /* JADX INFO: renamed from: a */
    public C3920n0 m19929a(long j8) {
        return j8 == this.f18091d ? this : new C3920n0(this.f18088a, this.f18089b, this.f18090c, j8, this.f18092e, this.f18093f, this.f18094g, this.f18095h, this.f18096i);
    }

    /* JADX INFO: renamed from: b */
    public C3920n0 m19930b(long j8, long j9) {
        return (j8 == this.f18089b && j9 == this.f18090c) ? this : new C3920n0(this.f18088a, j8, j9, this.f18091d, this.f18092e, this.f18093f, this.f18094g, this.f18095h, this.f18096i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C3920n0.class == obj.getClass()) {
            C3920n0 c3920n0 = (C3920n0) obj;
            if (this.f18089b == c3920n0.f18089b && this.f18091d == c3920n0.f18091d && this.f18092e == c3920n0.f18092e && this.f18093f == c3920n0.f18093f && this.f18094g == c3920n0.f18094g && this.f18095h == c3920n0.f18095h && this.f18096i == c3920n0.f18096i && Objects.equals(this.f18088a, c3920n0.f18088a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((527 + this.f18088a.hashCode()) * 31) + ((int) this.f18089b)) * 31) + ((int) this.f18091d)) * 31) + ((int) this.f18092e)) * 31) + (this.f18093f ? 1 : 0)) * 31) + (this.f18094g ? 1 : 0)) * 31) + (this.f18095h ? 1 : 0)) * 31) + (this.f18096i ? 1 : 0);
    }
}
