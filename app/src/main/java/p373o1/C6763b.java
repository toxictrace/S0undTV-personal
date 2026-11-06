package p373o1;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1442n;
import p463y0.AbstractC7846D;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7889x;

/* JADX INFO: renamed from: o1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6763b implements C7847E.a {

    /* JADX INFO: renamed from: a */
    public final List f29616a;

    /* JADX INFO: renamed from: o1.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: d */
        public static final Comparator f29617d = new Comparator() { // from class: o1.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                C6763b.a aVar = (C6763b.a) obj;
                C6763b.a aVar2 = (C6763b.a) obj2;
                return AbstractC1442n.m6693j().mo6695e(aVar.f29618a, aVar2.f29618a).mo6695e(aVar.f29619b, aVar2.f29619b).mo6694d(aVar.f29620c, aVar2.f29620c).mo6699i();
            }
        };

        /* JADX INFO: renamed from: a */
        public final long f29618a;

        /* JADX INFO: renamed from: b */
        public final long f29619b;

        /* JADX INFO: renamed from: c */
        public final int f29620c;

        public a(long j8, long j9, int i8) {
            AbstractC1315o.m5650d(j8 < j9);
            this.f29618a = j8;
            this.f29619b = j9;
            this.f29620c = i8;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f29618a == aVar.f29618a && this.f29619b == aVar.f29619b && this.f29620c == aVar.f29620c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.f29618a), Long.valueOf(this.f29619b), Integer.valueOf(this.f29620c));
        }

        public String toString() {
            return AbstractC0144e0.m332G("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f29618a), Long.valueOf(this.f29619b), Integer.valueOf(this.f29620c));
        }
    }

    public C6763b(List list) {
        this.f29616a = list;
        AbstractC1315o.m5650d(!m32444d(list));
    }

    /* JADX INFO: renamed from: d */
    private static boolean m32444d(List list) {
        if (list.isEmpty()) {
            return false;
        }
        long j8 = ((a) list.get(0)).f29619b;
        for (int i8 = 1; i8 < list.size(); i8++) {
            if (((a) list.get(i8)).f29618a < j8) {
                return true;
            }
            j8 = ((a) list.get(i8)).f29619b;
        }
        return false;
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
        if (obj == null || C6763b.class != obj.getClass()) {
            return false;
        }
        return this.f29616a.equals(((C6763b) obj).f29616a);
    }

    public int hashCode() {
        return this.f29616a.hashCode();
    }

    public String toString() {
        return "SlowMotion: segments=" + this.f29616a;
    }
}
