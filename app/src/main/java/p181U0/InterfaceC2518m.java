package p181U0;

import java.io.IOException;
import p086J4.AbstractC1315o;
import p145Q0.C2034B;
import p145Q0.C2102y;

/* JADX INFO: renamed from: U0.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2518m {

    /* JADX INFO: renamed from: U0.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f10734a;

        /* JADX INFO: renamed from: b */
        public final int f10735b;

        /* JADX INFO: renamed from: c */
        public final int f10736c;

        /* JADX INFO: renamed from: d */
        public final int f10737d;

        /* JADX INFO: renamed from: e */
        public final boolean f10738e;

        public a(int i8, int i9, int i10, int i11, boolean z8) {
            this.f10734a = i8;
            this.f10735b = i9;
            this.f10736c = i10;
            this.f10737d = i11;
            this.f10738e = z8;
        }

        /* JADX INFO: renamed from: a */
        public boolean m12002a(int i8) {
            if (i8 == 1) {
                return this.f10734a - this.f10735b > 1;
            }
            return this.f10736c - this.f10737d > 1;
        }
    }

    /* JADX INFO: renamed from: U0.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f10739a;

        /* JADX INFO: renamed from: b */
        public final long f10740b;

        public b(int i8, long j8) {
            AbstractC1315o.m5650d(j8 >= 0);
            this.f10739a = i8;
            this.f10740b = j8;
        }
    }

    /* JADX INFO: renamed from: U0.m$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final C2102y f10741a;

        /* JADX INFO: renamed from: b */
        public final C2034B f10742b;

        /* JADX INFO: renamed from: c */
        public final IOException f10743c;

        /* JADX INFO: renamed from: d */
        public final int f10744d;

        public c(C2102y c2102y, C2034B c2034b, IOException iOException, int i8) {
            this.f10741a = c2102y;
            this.f10742b = c2034b;
            this.f10743c = iOException;
            this.f10744d = i8;
        }
    }

    /* JADX INFO: renamed from: a */
    long mo11996a(c cVar);

    /* JADX INFO: renamed from: b */
    void mo11997b(long j8);

    /* JADX INFO: renamed from: c */
    b mo11998c(a aVar, c cVar);

    /* JADX INFO: renamed from: d */
    int mo11999d(int i8);
}
