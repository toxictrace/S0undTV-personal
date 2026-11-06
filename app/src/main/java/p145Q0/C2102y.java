package p145Q0;

import android.net.Uri;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import p028D0.C0291k;
import p095K4.AbstractC1453y;

/* JADX INFO: renamed from: Q0.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2102y {

    /* JADX INFO: renamed from: i */
    private static final AtomicLong f9026i = new AtomicLong();

    /* JADX INFO: renamed from: a */
    public final long f9027a;

    /* JADX INFO: renamed from: b */
    public final C0291k f9028b;

    /* JADX INFO: renamed from: c */
    public final Uri f9029c;

    /* JADX INFO: renamed from: d */
    public final String f9030d;

    /* JADX INFO: renamed from: e */
    public final Map f9031e;

    /* JADX INFO: renamed from: f */
    public final long f9032f;

    /* JADX INFO: renamed from: g */
    public final long f9033g;

    /* JADX INFO: renamed from: h */
    public final long f9034h;

    /* JADX INFO: renamed from: Q0.y$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private long f9035a;

        /* JADX INFO: renamed from: b */
        private C0291k f9036b;

        /* JADX INFO: renamed from: c */
        private long f9037c;

        /* JADX INFO: renamed from: d */
        private Uri f9038d;

        /* JADX INFO: renamed from: e */
        private String f9039e;

        /* JADX INFO: renamed from: f */
        private Map f9040f;

        /* JADX INFO: renamed from: g */
        private long f9041g;

        /* JADX INFO: renamed from: h */
        private long f9042h;

        /* JADX INFO: renamed from: i */
        public C2102y m10045i() {
            return new C2102y(this);
        }

        /* JADX INFO: renamed from: j */
        public b m10046j(long j8) {
            this.f9042h = j8;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public b m10047k(long j8) {
            this.f9041g = j8;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public b m10048l(long j8) {
            this.f9035a = j8;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public b m10049m(Map map) {
            this.f9040f = map;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public b m10050n(String str) {
            this.f9039e = str;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public b m10051o(Uri uri) {
            this.f9038d = uri;
            return this;
        }

        public b(long j8, C0291k c0291k, long j9) {
            this.f9035a = j8;
            this.f9036b = c0291k;
            this.f9038d = c0291k.f1091a;
            this.f9037c = j9;
            this.f9040f = AbstractC1453y.m6750j();
        }

        private b(C2102y c2102y) {
            this.f9035a = c2102y.f9027a;
            this.f9036b = c2102y.f9028b;
            this.f9038d = c2102y.f9029c;
            this.f9040f = c2102y.f9031e;
            this.f9037c = c2102y.f9032f;
            this.f9041g = c2102y.f9033g;
            this.f9042h = c2102y.f9034h;
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m10035b() {
        return f9026i.getAndIncrement();
    }

    /* JADX INFO: renamed from: a */
    public b m10036a() {
        return new b();
    }

    private C2102y(b bVar) {
        this.f9027a = bVar.f9035a;
        this.f9028b = bVar.f9036b;
        this.f9029c = bVar.f9038d;
        this.f9030d = bVar.f9039e;
        this.f9031e = bVar.f9040f;
        this.f9032f = bVar.f9037c;
        this.f9033g = bVar.f9041g;
        this.f9034h = bVar.f9042h;
    }
}
