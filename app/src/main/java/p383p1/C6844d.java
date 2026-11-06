package p383p1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p010B0.C0118I;
import p010B0.C0128T;

/* JADX INFO: renamed from: p1.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6844d extends AbstractC6842b {

    /* JADX INFO: renamed from: a */
    public final long f29771a;

    /* JADX INFO: renamed from: b */
    public final boolean f29772b;

    /* JADX INFO: renamed from: c */
    public final boolean f29773c;

    /* JADX INFO: renamed from: d */
    public final boolean f29774d;

    /* JADX INFO: renamed from: e */
    public final boolean f29775e;

    /* JADX INFO: renamed from: f */
    public final long f29776f;

    /* JADX INFO: renamed from: g */
    public final long f29777g;

    /* JADX INFO: renamed from: h */
    public final List f29778h;

    /* JADX INFO: renamed from: i */
    public final boolean f29779i;

    /* JADX INFO: renamed from: j */
    public final long f29780j;

    /* JADX INFO: renamed from: k */
    public final int f29781k;

    /* JADX INFO: renamed from: l */
    public final int f29782l;

    /* JADX INFO: renamed from: m */
    public final int f29783m;

    /* JADX INFO: renamed from: p1.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f29784a;

        /* JADX INFO: renamed from: b */
        public final long f29785b;

        /* JADX INFO: renamed from: c */
        public final long f29786c;

        private b(int i8, long j8, long j9) {
            this.f29784a = i8;
            this.f29785b = j8;
            this.f29786c = j9;
        }
    }

    private C6844d(long j8, boolean z8, boolean z9, boolean z10, boolean z11, long j9, long j10, List list, boolean z12, long j11, int i8, int i9, int i10) {
        this.f29771a = j8;
        this.f29772b = z8;
        this.f29773c = z9;
        this.f29774d = z10;
        this.f29775e = z11;
        this.f29776f = j9;
        this.f29777g = j10;
        this.f29778h = Collections.unmodifiableList(list);
        this.f29779i = z12;
        this.f29780j = j11;
        this.f29781k = i8;
        this.f29782l = i9;
        this.f29783m = i10;
    }

    /* JADX INFO: renamed from: d */
    static C6844d m32691d(C0118I c0118i, long j8, C0128T c0128t) {
        List list;
        long j9;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        int i8;
        int iM159T;
        int iM159T2;
        boolean z12;
        long jM161V = c0118i.m161V();
        boolean z13 = (c0118i.m159T() & 128) != 0;
        List list2 = Collections.EMPTY_LIST;
        long jM161V2 = -9223372036854775807L;
        if (z13) {
            list = list2;
            j9 = -9223372036854775807L;
            z8 = false;
            z9 = false;
            z10 = false;
            z11 = false;
            i8 = 0;
            iM159T = 0;
            iM159T2 = 0;
        } else {
            int iM159T3 = c0118i.m159T();
            boolean z14 = (iM159T3 & 128) != 0;
            boolean z15 = (iM159T3 & 64) != 0;
            boolean z16 = (iM159T3 & 32) != 0;
            boolean z17 = (iM159T3 & 16) != 0;
            long jM32696e = (!z15 || z17) ? -9223372036854775807L : C6847g.m32696e(c0118i, j8);
            if (!z15) {
                int iM159T4 = c0118i.m159T();
                ArrayList arrayList = new ArrayList(iM159T4);
                int i9 = 0;
                while (i9 < iM159T4) {
                    int iM159T5 = c0118i.m159T();
                    long jM32696e2 = !z17 ? C6847g.m32696e(c0118i, j8) : -9223372036854775807L;
                    arrayList.add(new b(iM159T5, jM32696e2, c0128t.m286b(jM32696e2)));
                    i9++;
                    iM159T4 = iM159T4;
                }
                list2 = arrayList;
            }
            if (z16) {
                long jM159T = c0118i.m159T();
                boolean z18 = (128 & jM159T) != 0;
                jM161V2 = ((((jM159T & 1) << 32) | c0118i.m161V()) * 1000) / 90;
                z12 = z18;
            } else {
                z12 = false;
            }
            int iM168b0 = c0118i.m168b0();
            long j10 = jM32696e;
            j9 = jM161V2;
            jM161V2 = j10;
            iM159T = c0118i.m159T();
            iM159T2 = c0118i.m159T();
            i8 = iM168b0;
            z11 = z12;
            z8 = z14;
            z9 = z15;
            list = list2;
            z10 = z17;
        }
        return new C6844d(jM161V, z13, z8, z9, z10, jM161V2, c0128t.m286b(jM161V2), list, z11, j9, i8, iM159T, iM159T2);
    }

    @Override // p383p1.AbstractC6842b
    public String toString() {
        return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.f29776f + ", programSplicePlaybackPositionUs= " + this.f29777g + " }";
    }
}
