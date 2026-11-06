package androidx.media3.exoplayer;

import java.util.Objects;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: androidx.media3.exoplayer.l0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3916l0 {

    /* JADX INFO: renamed from: a */
    public final long f18056a;

    /* JADX INFO: renamed from: b */
    public final float f18057b;

    /* JADX INFO: renamed from: c */
    public final long f18058c;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.l0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private long f18059a;

        /* JADX INFO: renamed from: b */
        private float f18060b;

        /* JADX INFO: renamed from: c */
        private long f18061c;

        /* JADX INFO: renamed from: d */
        public C3916l0 m19889d() {
            return new C3916l0(this);
        }

        /* JADX INFO: renamed from: e */
        public b m19890e(long j8) {
            AbstractC1315o.m5650d(j8 >= 0 || j8 == -9223372036854775807L);
            this.f18061c = j8;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m19891f(long j8) {
            this.f18059a = j8;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m19892g(float f9) {
            AbstractC1315o.m5650d(f9 > 0.0f || f9 == -3.4028235E38f);
            this.f18060b = f9;
            return this;
        }

        public b() {
            this.f18059a = -9223372036854775807L;
            this.f18060b = -3.4028235E38f;
            this.f18061c = -9223372036854775807L;
        }

        private b(C3916l0 c3916l0) {
            this.f18059a = c3916l0.f18056a;
            this.f18060b = c3916l0.f18057b;
            this.f18061c = c3916l0.f18058c;
        }
    }

    /* JADX INFO: renamed from: a */
    public b m19885a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3916l0)) {
            return false;
        }
        C3916l0 c3916l0 = (C3916l0) obj;
        return this.f18056a == c3916l0.f18056a && this.f18057b == c3916l0.f18057b && this.f18058c == c3916l0.f18058c;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.f18056a), Float.valueOf(this.f18057b), Long.valueOf(this.f18058c));
    }

    private C3916l0(b bVar) {
        this.f18056a = bVar.f18059a;
        this.f18057b = bVar.f18060b;
        this.f18058c = bVar.f18061c;
    }
}
