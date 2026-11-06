package p015B5;

import com.google.firebase.remoteconfig.internal.C5631m;

/* JADX INFO: renamed from: B5.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0199m {

    /* JADX INFO: renamed from: a */
    private final long f646a;

    /* JADX INFO: renamed from: b */
    private final long f647b;

    /* JADX INFO: renamed from: B5.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private long f648a = 60;

        /* JADX INFO: renamed from: b */
        private long f649b = C5631m.f24380j;

        /* JADX INFO: renamed from: c */
        public C0199m m743c() {
            return new C0199m(this);
        }

        /* JADX INFO: renamed from: d */
        public b m744d(long j8) {
            if (j8 >= 0) {
                this.f649b = j8;
                return this;
            }
            throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j8 + " is an invalid argument");
        }
    }

    /* JADX INFO: renamed from: a */
    public long m739a() {
        return this.f646a;
    }

    /* JADX INFO: renamed from: b */
    public long m740b() {
        return this.f647b;
    }

    private C0199m(b bVar) {
        this.f646a = bVar.f648a;
        this.f647b = bVar.f649b;
    }
}
