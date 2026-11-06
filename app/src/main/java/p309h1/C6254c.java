package p309h1;

import java.util.List;
import p319i1.C6293e;

/* JADX INFO: renamed from: h1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6254c {

    /* JADX INFO: renamed from: a */
    public final long f27995a;

    /* JADX INFO: renamed from: b */
    public final List f27996b;

    /* JADX INFO: renamed from: h1.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f27997a;

        /* JADX INFO: renamed from: b */
        public final String f27998b;

        /* JADX INFO: renamed from: c */
        public final long f27999c;

        /* JADX INFO: renamed from: d */
        public final long f28000d;

        public a(String str, String str2, long j8, long j9) {
            this.f27997a = str;
            this.f27998b = str2;
            this.f27999c = j8;
            this.f28000d = j9;
        }
    }

    public C6254c(long j8, List list) {
        this.f27995a = j8;
        this.f27996b = list;
    }

    /* JADX INFO: renamed from: a */
    public C6293e m31104a(long j8) {
        long j9;
        C6293e c6293e = null;
        if (this.f27996b.size() < 2) {
            return null;
        }
        boolean z8 = true;
        int size = this.f27996b.size() - 1;
        long j10 = j8;
        long j11 = -1;
        long j12 = -1;
        long j13 = -1;
        long j14 = -1;
        while (size >= 0) {
            a aVar = (a) this.f27996b.get(size);
            boolean z9 = (aVar.f27997a.equals("video/mp4") || aVar.f27997a.equals("video/quicktime")) ? z8 : false;
            if (size == 0) {
                j10 -= aVar.f28000d;
                j9 = 0;
            } else {
                j9 = j10 - aVar.f27999c;
            }
            long j15 = j10;
            j10 = j9;
            if (z9 && j10 != j15) {
                j14 = j15 - j10;
                j13 = j10;
            }
            if (size == 0) {
                j12 = j15;
                j11 = j10;
            }
            size--;
            c6293e = c6293e;
            z8 = true;
        }
        return (j13 == -1 || j14 == -1 || j11 == -1 || j12 == -1) ? c6293e : new C6293e(j11, j12, this.f27995a, j13, j14);
    }
}
