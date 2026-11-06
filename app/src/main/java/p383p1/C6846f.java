package p383p1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p010B0.C0118I;

/* JADX INFO: renamed from: p1.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6846f extends AbstractC6842b {

    /* JADX INFO: renamed from: a */
    public final List f29787a;

    /* JADX INFO: renamed from: p1.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f29788a;

        /* JADX INFO: renamed from: b */
        public final long f29789b;

        private b(int i8, long j8) {
            this.f29788a = i8;
            this.f29789b = j8;
        }
    }

    /* JADX INFO: renamed from: p1.f$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final long f29790a;

        /* JADX INFO: renamed from: b */
        public final boolean f29791b;

        /* JADX INFO: renamed from: c */
        public final boolean f29792c;

        /* JADX INFO: renamed from: d */
        public final boolean f29793d;

        /* JADX INFO: renamed from: e */
        public final long f29794e;

        /* JADX INFO: renamed from: f */
        public final List f29795f;

        /* JADX INFO: renamed from: g */
        public final boolean f29796g;

        /* JADX INFO: renamed from: h */
        public final long f29797h;

        /* JADX INFO: renamed from: i */
        public final int f29798i;

        /* JADX INFO: renamed from: j */
        public final int f29799j;

        /* JADX INFO: renamed from: k */
        public final int f29800k;

        private c(long j8, boolean z8, boolean z9, boolean z10, List list, long j9, boolean z11, long j10, int i8, int i9, int i10) {
            this.f29790a = j8;
            this.f29791b = z8;
            this.f29792c = z9;
            this.f29793d = z10;
            this.f29795f = Collections.unmodifiableList(list);
            this.f29794e = j9;
            this.f29796g = z11;
            this.f29797h = j10;
            this.f29798i = i8;
            this.f29799j = i9;
            this.f29800k = i10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static c m32694b(C0118I c0118i) {
            ArrayList arrayList;
            boolean z8;
            boolean z9;
            long j8;
            boolean z10;
            long j9;
            int i8;
            int i9;
            int iM159T;
            boolean z11;
            long jM161V;
            long jM161V2 = c0118i.m161V();
            boolean z12 = true;
            if ((c0118i.m159T() & 128) == 0) {
                z12 = false;
            }
            ArrayList arrayList2 = new ArrayList();
            if (z12) {
                arrayList = arrayList2;
                z8 = false;
                z9 = false;
                j8 = -9223372036854775807L;
                z10 = false;
                j9 = -9223372036854775807L;
                i8 = 0;
                i9 = 0;
                iM159T = 0;
            } else {
                int iM159T2 = c0118i.m159T();
                boolean z13 = (iM159T2 & 128) != 0;
                boolean z14 = (iM159T2 & 64) != 0 ? z12 : false;
                boolean z15 = (iM159T2 & 32) != 0 ? z12 : false;
                long jM161V3 = z14 ? c0118i.m161V() : -9223372036854775807L;
                if (!z14) {
                    int iM159T3 = c0118i.m159T();
                    ArrayList arrayList3 = new ArrayList(iM159T3);
                    int i10 = 0;
                    while (i10 < iM159T3) {
                        arrayList3.add(new b(c0118i.m159T(), c0118i.m161V()));
                        i10++;
                        iM159T3 = iM159T3;
                    }
                    arrayList2 = arrayList3;
                }
                if (z15) {
                    long jM159T = c0118i.m159T();
                    boolean z16 = (128 & jM159T) != 0;
                    jM161V = ((((jM159T & 1) << 32) | c0118i.m161V()) * 1000) / 90;
                    z11 = z16;
                } else {
                    z11 = false;
                    jM161V = -9223372036854775807L;
                }
                int iM168b0 = c0118i.m168b0();
                int iM159T4 = c0118i.m159T();
                boolean z17 = z13;
                z10 = z11;
                z8 = z17;
                iM159T = c0118i.m159T();
                long j10 = jM161V3;
                i8 = iM168b0;
                i9 = iM159T4;
                long j11 = jM161V;
                arrayList = arrayList2;
                z9 = z14;
                j8 = j10;
                j9 = j11;
            }
            return new c(jM161V2, z12, z8, z9, arrayList, j8, z10, j9, i8, i9, iM159T);
        }
    }

    private C6846f(List list) {
        this.f29787a = Collections.unmodifiableList(list);
    }

    /* JADX INFO: renamed from: d */
    static C6846f m32692d(C0118I c0118i) {
        int iM159T = c0118i.m159T();
        ArrayList arrayList = new ArrayList(iM159T);
        for (int i8 = 0; i8 < iM159T; i8++) {
            arrayList.add(c.m32694b(c0118i));
        }
        return new C6846f(arrayList);
    }
}
