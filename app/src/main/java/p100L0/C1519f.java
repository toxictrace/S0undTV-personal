package p100L0;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1399E;
import p095K4.AbstractC1451w;
import p095K4.AbstractC1453y;
import p463y0.C7884s;

/* JADX INFO: renamed from: L0.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1519f extends AbstractC1523j {

    /* JADX INFO: renamed from: d */
    public final int f6224d;

    /* JADX INFO: renamed from: e */
    public final long f6225e;

    /* JADX INFO: renamed from: f */
    public final boolean f6226f;

    /* JADX INFO: renamed from: g */
    public final boolean f6227g;

    /* JADX INFO: renamed from: h */
    public final long f6228h;

    /* JADX INFO: renamed from: i */
    public final boolean f6229i;

    /* JADX INFO: renamed from: j */
    public final int f6230j;

    /* JADX INFO: renamed from: k */
    public final long f6231k;

    /* JADX INFO: renamed from: l */
    public final int f6232l;

    /* JADX INFO: renamed from: m */
    public final long f6233m;

    /* JADX INFO: renamed from: n */
    public final long f6234n;

    /* JADX INFO: renamed from: o */
    public final boolean f6235o;

    /* JADX INFO: renamed from: p */
    public final boolean f6236p;

    /* JADX INFO: renamed from: q */
    public final C7884s f6237q;

    /* JADX INFO: renamed from: r */
    public final List f6238r;

    /* JADX INFO: renamed from: s */
    public final List f6239s;

    /* JADX INFO: renamed from: t */
    public final Map f6240t;

    /* JADX INFO: renamed from: u */
    public final long f6241u;

    /* JADX INFO: renamed from: v */
    public final h f6242v;

    /* JADX INFO: renamed from: w */
    public final AbstractC1451w f6243w;

    /* JADX INFO: renamed from: x */
    public final f f6244x;

    /* JADX INFO: renamed from: L0.f$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final String f6249a;

        /* JADX INFO: renamed from: b */
        public final Uri f6250b;

        /* JADX INFO: renamed from: c */
        public final Uri f6251c;

        /* JADX INFO: renamed from: d */
        public final long f6252d;

        /* JADX INFO: renamed from: e */
        public final long f6253e;

        /* JADX INFO: renamed from: f */
        public final long f6254f;

        /* JADX INFO: renamed from: g */
        public final long f6255g;

        /* JADX INFO: renamed from: h */
        public final List f6256h;

        /* JADX INFO: renamed from: i */
        public final boolean f6257i;

        /* JADX INFO: renamed from: j */
        public final long f6258j;

        /* JADX INFO: renamed from: k */
        public final long f6259k;

        /* JADX INFO: renamed from: l */
        public final AbstractC1451w f6260l;

        /* JADX INFO: renamed from: m */
        public final AbstractC1451w f6261m;

        /* JADX INFO: renamed from: n */
        public final AbstractC1451w f6262n;

        /* JADX INFO: renamed from: o */
        public final boolean f6263o;

        /* JADX INFO: renamed from: p */
        public final String f6264p;

        /* JADX INFO: renamed from: q */
        public final String f6265q;

        /* JADX INFO: renamed from: r */
        public final long f6266r;

        /* JADX INFO: renamed from: s */
        public final long f6267s;

        /* JADX INFO: renamed from: t */
        public final String f6268t;

        /* JADX INFO: renamed from: L0.f$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {

            /* JADX INFO: renamed from: a */
            private final String f6269a;

            /* JADX INFO: renamed from: c */
            private Uri f6271c;

            /* JADX INFO: renamed from: d */
            private Uri f6272d;

            /* JADX INFO: renamed from: j */
            private boolean f6278j;

            /* JADX INFO: renamed from: o */
            private Boolean f6283o;

            /* JADX INFO: renamed from: p */
            private String f6284p;

            /* JADX INFO: renamed from: q */
            private String f6285q;

            /* JADX INFO: renamed from: t */
            private String f6288t;

            /* JADX INFO: renamed from: b */
            private final Map f6270b = new HashMap();

            /* JADX INFO: renamed from: e */
            private long f6273e = -9223372036854775807L;

            /* JADX INFO: renamed from: f */
            private long f6274f = -9223372036854775807L;

            /* JADX INFO: renamed from: g */
            private long f6275g = -9223372036854775807L;

            /* JADX INFO: renamed from: h */
            private long f6276h = -9223372036854775807L;

            /* JADX INFO: renamed from: i */
            private List f6277i = new ArrayList();

            /* JADX INFO: renamed from: k */
            private long f6279k = -9223372036854775807L;

            /* JADX INFO: renamed from: l */
            private long f6280l = -9223372036854775807L;

            /* JADX INFO: renamed from: m */
            private List f6281m = new ArrayList();

            /* JADX INFO: renamed from: n */
            private List f6282n = new ArrayList();

            /* JADX INFO: renamed from: r */
            private long f6286r = -9223372036854775807L;

            /* JADX INFO: renamed from: s */
            private long f6287s = -9223372036854775807L;

            public a(String str) {
                this.f6269a = str;
            }

            /* JADX INFO: renamed from: a */
            public c m7136a() {
                Uri uri = this.f6272d;
                if ((uri != null || this.f6271c == null) && (uri == null || this.f6271c != null)) {
                    return null;
                }
                long j8 = this.f6273e;
                if (j8 == -9223372036854775807L) {
                    return null;
                }
                String str = this.f6269a;
                Uri uri2 = this.f6271c;
                long j9 = this.f6274f;
                long j10 = this.f6275g;
                long j11 = this.f6276h;
                List list = this.f6277i;
                boolean z8 = this.f6278j;
                long j12 = this.f6279k;
                long j13 = this.f6280l;
                List list2 = this.f6281m;
                List list3 = this.f6282n;
                ArrayList arrayList = new ArrayList(this.f6270b.values());
                Boolean bool = this.f6283o;
                boolean z9 = bool == null || bool.booleanValue();
                String str2 = this.f6284p;
                if (str2 == null) {
                    str2 = "POINT";
                }
                String str3 = str2;
                String str4 = this.f6285q;
                if (str4 == null) {
                    str4 = "HIGHLIGHT";
                }
                return new c(str, uri2, uri, j8, j9, j10, j11, list, z8, j12, j13, list2, list3, arrayList, z9, str3, str4, this.f6286r, this.f6287s, this.f6288t);
            }

            /* JADX INFO: renamed from: b */
            public a m7137b(Uri uri) {
                if (uri == null) {
                    return this;
                }
                Uri uri2 = this.f6272d;
                if (uri2 != null) {
                    AbstractC1315o.m5658l(uri2.equals(uri), "Can't change assetListUri from %s to %s", this.f6272d, uri);
                }
                this.f6272d = uri;
                return this;
            }

            /* JADX INFO: renamed from: c */
            public a m7138c(Uri uri) {
                if (uri == null) {
                    return this;
                }
                Uri uri2 = this.f6271c;
                if (uri2 != null) {
                    AbstractC1315o.m5658l(uri2.equals(uri), "Can't change assetUri from %s to %s", this.f6271c, uri);
                }
                this.f6271c = uri;
                return this;
            }

            /* JADX INFO: renamed from: d */
            public a m7139d(List list) {
                if (!list.isEmpty()) {
                    for (int i8 = 0; i8 < list.size(); i8++) {
                        b bVar = (b) list.get(i8);
                        String str = bVar.f6245a;
                        b bVar2 = (b) this.f6270b.get(str);
                        if (bVar2 != null) {
                            AbstractC1315o.m5659m(bVar2.equals(bVar), "Can't change %s from %s %s to %s %s", str, bVar2.f6248d, Double.valueOf(bVar2.f6247c), bVar.f6248d, Double.valueOf(bVar.f6247c));
                        }
                        this.f6270b.put(str, bVar);
                    }
                }
                return this;
            }

            /* JADX INFO: renamed from: e */
            public a m7140e(Boolean bool) {
                if (bool == null) {
                    return this;
                }
                Boolean bool2 = this.f6283o;
                if (bool2 != null) {
                    AbstractC1315o.m5658l(bool2.equals(bool), "Can't change contentMayVary from %s to %s", this.f6283o, bool);
                }
                this.f6283o = bool;
                return this;
            }

            /* JADX INFO: renamed from: f */
            public a m7141f(List list) {
                if (list.isEmpty()) {
                    return this;
                }
                if (!this.f6277i.isEmpty()) {
                    AbstractC1315o.m5651e(this.f6277i.equals(list), "Can't change cue from " + AbstractC1521h.m7159a(", ", this.f6277i) + " to " + AbstractC1521h.m7159a(", ", list));
                }
                this.f6277i = list;
                return this;
            }

            /* JADX INFO: renamed from: g */
            public a m7142g(long j8) {
                long j9;
                if (j8 == -9223372036854775807L) {
                    return this;
                }
                long j10 = this.f6275g;
                if (j10 != -9223372036854775807L) {
                    j9 = j8;
                    AbstractC1315o.m5656j(j10 == j8, "Can't change durationUs from %s to %s", j10, j9);
                } else {
                    j9 = j8;
                }
                this.f6275g = j9;
                return this;
            }

            /* JADX INFO: renamed from: h */
            public a m7143h(long j8) {
                long j9;
                if (j8 == -9223372036854775807L) {
                    return this;
                }
                long j10 = this.f6274f;
                if (j10 != -9223372036854775807L) {
                    j9 = j8;
                    AbstractC1315o.m5656j(j10 == j8, "Can't change endDateUnixUs from %s to %s", j10, j9);
                } else {
                    j9 = j8;
                }
                this.f6274f = j9;
                return this;
            }

            /* JADX INFO: renamed from: i */
            public a m7144i(boolean z8) {
                if (!z8) {
                    return this;
                }
                this.f6278j = true;
                return this;
            }

            /* JADX INFO: renamed from: j */
            public a m7145j(long j8) {
                long j9;
                if (j8 == -9223372036854775807L) {
                    return this;
                }
                long j10 = this.f6276h;
                if (j10 != -9223372036854775807L) {
                    j9 = j8;
                    AbstractC1315o.m5656j(j10 == j8, "Can't change plannedDurationUs from %s to %s", j10, j9);
                } else {
                    j9 = j8;
                }
                this.f6276h = j9;
                return this;
            }

            /* JADX INFO: renamed from: k */
            public a m7146k(long j8) {
                long j9;
                if (j8 == -9223372036854775807L) {
                    return this;
                }
                long j10 = this.f6280l;
                if (j10 != -9223372036854775807L) {
                    j9 = j8;
                    AbstractC1315o.m5656j(j10 == j8, "Can't change playoutLimitUs from %s to %s", j10, j9);
                } else {
                    j9 = j8;
                }
                this.f6280l = j9;
                return this;
            }

            /* JADX INFO: renamed from: l */
            public a m7147l(List list) {
                if (list.isEmpty()) {
                    return this;
                }
                if (!this.f6282n.isEmpty()) {
                    AbstractC1315o.m5651e(this.f6282n.equals(list), "Can't change restrictions from " + AbstractC1521h.m7159a(", ", this.f6282n) + " to " + AbstractC1521h.m7159a(", ", list));
                }
                this.f6282n = list;
                return this;
            }

            /* JADX INFO: renamed from: m */
            public a m7148m(long j8) {
                long j9;
                if (j8 == -9223372036854775807L) {
                    return this;
                }
                long j10 = this.f6279k;
                if (j10 != -9223372036854775807L) {
                    j9 = j8;
                    AbstractC1315o.m5656j(j10 == j8, "Can't change resumeOffsetUs from %s to %s", j10, j9);
                } else {
                    j9 = j8;
                }
                this.f6279k = j9;
                return this;
            }

            /* JADX INFO: renamed from: n */
            public a m7149n(long j8) {
                long j9;
                if (j8 == -9223372036854775807L) {
                    return this;
                }
                long j10 = this.f6287s;
                if (j10 != -9223372036854775807L) {
                    j9 = j8;
                    AbstractC1315o.m5656j(j10 == j8, "Can't change skipControlDurationUs from %s to %s", j10, j9);
                } else {
                    j9 = j8;
                }
                this.f6287s = j9;
                return this;
            }

            /* JADX INFO: renamed from: o */
            public a m7150o(String str) {
                if (str == null) {
                    return this;
                }
                String str2 = this.f6288t;
                if (str2 != null) {
                    AbstractC1315o.m5658l(str2.equals(str), "Can't change skipControlLabelId from %s to %s", this.f6288t, str);
                }
                this.f6288t = str;
                return this;
            }

            /* JADX INFO: renamed from: p */
            public a m7151p(long j8) {
                long j9;
                if (j8 == -9223372036854775807L) {
                    return this;
                }
                long j10 = this.f6286r;
                if (j10 != -9223372036854775807L) {
                    j9 = j8;
                    AbstractC1315o.m5656j(j10 == j8, "Can't change skipControlOffsetUs from %s to %s", j10, j9);
                } else {
                    j9 = j8;
                }
                this.f6286r = j9;
                return this;
            }

            /* JADX INFO: renamed from: q */
            public a m7152q(List list) {
                if (list.isEmpty()) {
                    return this;
                }
                if (!this.f6281m.isEmpty()) {
                    AbstractC1315o.m5651e(this.f6281m.equals(list), "Can't change snapTypes from " + AbstractC1521h.m7159a(", ", this.f6281m) + " to " + AbstractC1521h.m7159a(", ", list));
                }
                this.f6281m = list;
                return this;
            }

            /* JADX INFO: renamed from: r */
            public a m7153r(long j8) {
                long j9;
                if (j8 == -9223372036854775807L) {
                    return this;
                }
                long j10 = this.f6273e;
                if (j10 != -9223372036854775807L) {
                    j9 = j8;
                    AbstractC1315o.m5656j(j10 == j8, "Can't change startDateUnixUs from %s to %s", j10, j9);
                } else {
                    j9 = j8;
                }
                this.f6273e = j9;
                return this;
            }

            /* JADX INFO: renamed from: s */
            public a m7154s(String str) {
                if (str == null) {
                    return this;
                }
                String str2 = this.f6284p;
                if (str2 != null) {
                    AbstractC1315o.m5658l(str2.equals(str), "Can't change timelineOccupies from %s to %s", this.f6284p, str);
                }
                this.f6284p = str;
                return this;
            }

            /* JADX INFO: renamed from: t */
            public a m7155t(String str) {
                if (str == null) {
                    return this;
                }
                String str2 = this.f6285q;
                if (str2 != null) {
                    AbstractC1315o.m5658l(str2.equals(str), "Can't change timelineStyle from %s to %s", this.f6285q, str);
                }
                this.f6285q = str;
                return this;
            }
        }

        public c(String str, Uri uri, Uri uri2, long j8, long j9, long j10, long j11, List list, boolean z8, long j12, long j13, List list2, List list3, List list4, boolean z9, String str2, String str3, long j14, long j15, String str4) {
            AbstractC1315o.m5650d((uri == null || uri2 == null) && !(uri == null && uri2 == null));
            this.f6249a = str;
            this.f6250b = uri;
            this.f6251c = uri2;
            this.f6252d = j8;
            this.f6253e = j9;
            this.f6254f = j10;
            this.f6255g = j11;
            this.f6256h = list;
            this.f6257i = z8;
            this.f6258j = j12;
            this.f6259k = j13;
            this.f6260l = AbstractC1451w.m6729x(list2);
            this.f6261m = AbstractC1451w.m6729x(list3);
            this.f6262n = AbstractC1451w.m6723J(new Comparator() { // from class: L0.g
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ((C1519f.b) obj).f6245a.compareTo(((C1519f.b) obj2).f6245a);
                }
            }, list4);
            this.f6263o = z9;
            this.f6264p = str2;
            this.f6265q = str3;
            this.f6266r = j14;
            this.f6267s = j15;
            this.f6268t = str4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f6252d == cVar.f6252d && this.f6253e == cVar.f6253e && this.f6254f == cVar.f6254f && this.f6255g == cVar.f6255g && this.f6257i == cVar.f6257i && this.f6258j == cVar.f6258j && this.f6259k == cVar.f6259k && this.f6263o == cVar.f6263o && this.f6266r == cVar.f6266r && this.f6267s == cVar.f6267s && Objects.equals(this.f6249a, cVar.f6249a) && Objects.equals(this.f6250b, cVar.f6250b) && Objects.equals(this.f6251c, cVar.f6251c) && Objects.equals(this.f6256h, cVar.f6256h) && Objects.equals(this.f6260l, cVar.f6260l) && Objects.equals(this.f6261m, cVar.f6261m) && Objects.equals(this.f6262n, cVar.f6262n) && Objects.equals(this.f6264p, cVar.f6264p) && Objects.equals(this.f6265q, cVar.f6265q) && Objects.equals(this.f6268t, cVar.f6268t);
        }

        public int hashCode() {
            return Objects.hash(this.f6249a, this.f6250b, this.f6251c, Long.valueOf(this.f6252d), Long.valueOf(this.f6253e), Long.valueOf(this.f6254f), Long.valueOf(this.f6255g), this.f6256h, Boolean.valueOf(this.f6257i), Long.valueOf(this.f6258j), Long.valueOf(this.f6259k), this.f6260l, this.f6261m, this.f6262n, Boolean.valueOf(this.f6263o), this.f6264p, this.f6265q, Long.valueOf(this.f6266r), Long.valueOf(this.f6267s), this.f6268t);
        }
    }

    /* JADX INFO: renamed from: L0.f$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class d extends g {

        /* JADX INFO: renamed from: y */
        public final boolean f6289y;

        /* JADX INFO: renamed from: z */
        public final boolean f6290z;

        public d(String str, f fVar, long j8, int i8, long j9, C7884s c7884s, String str2, String str3, long j10, long j11, boolean z8, boolean z9, boolean z10) {
            super(str, fVar, j8, i8, j9, c7884s, str2, str3, j10, j11, z8);
            this.f6289y = z9;
            this.f6290z = z10;
        }

        /* JADX INFO: renamed from: f */
        public d m7156f(long j8, int i8) {
            return new d(this.f6296n, this.f6297o, this.f6298p, i8, j8, this.f6301s, this.f6302t, this.f6303u, this.f6304v, this.f6305w, this.f6306x, this.f6289y, this.f6290z);
        }
    }

    /* JADX INFO: renamed from: L0.f$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final Uri f6291a;

        /* JADX INFO: renamed from: b */
        public final long f6292b;

        /* JADX INFO: renamed from: c */
        public final int f6293c;

        public e(Uri uri, long j8, int i8) {
            this.f6291a = uri;
            this.f6292b = j8;
            this.f6293c = i8;
        }
    }

    /* JADX INFO: renamed from: L0.f$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class g implements Comparable {

        /* JADX INFO: renamed from: n */
        public final String f6296n;

        /* JADX INFO: renamed from: o */
        public final f f6297o;

        /* JADX INFO: renamed from: p */
        public final long f6298p;

        /* JADX INFO: renamed from: q */
        public final int f6299q;

        /* JADX INFO: renamed from: r */
        public final long f6300r;

        /* JADX INFO: renamed from: s */
        public final C7884s f6301s;

        /* JADX INFO: renamed from: t */
        public final String f6302t;

        /* JADX INFO: renamed from: u */
        public final String f6303u;

        /* JADX INFO: renamed from: v */
        public final long f6304v;

        /* JADX INFO: renamed from: w */
        public final long f6305w;

        /* JADX INFO: renamed from: x */
        public final boolean f6306x;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(Long l8) {
            if (this.f6300r > l8.longValue()) {
                return 1;
            }
            return this.f6300r < l8.longValue() ? -1 : 0;
        }

        private g(String str, f fVar, long j8, int i8, long j9, C7884s c7884s, String str2, String str3, long j10, long j11, boolean z8) {
            this.f6296n = str;
            this.f6297o = fVar;
            this.f6298p = j8;
            this.f6299q = i8;
            this.f6300r = j9;
            this.f6301s = c7884s;
            this.f6302t = str2;
            this.f6303u = str3;
            this.f6304v = j10;
            this.f6305w = j11;
            this.f6306x = z8;
        }
    }

    /* JADX INFO: renamed from: L0.f$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class h {

        /* JADX INFO: renamed from: a */
        public final long f6307a;

        /* JADX INFO: renamed from: b */
        public final boolean f6308b;

        /* JADX INFO: renamed from: c */
        public final long f6309c;

        /* JADX INFO: renamed from: d */
        public final long f6310d;

        /* JADX INFO: renamed from: e */
        public final boolean f6311e;

        public h(long j8, boolean z8, long j9, long j10, boolean z9) {
            this.f6307a = j8;
            this.f6308b = z8;
            this.f6309c = j9;
            this.f6310d = j10;
            this.f6311e = z9;
        }
    }

    public C1519f(int i8, String str, List list, long j8, boolean z8, long j9, boolean z9, int i9, long j10, int i10, long j11, long j12, boolean z10, boolean z11, boolean z12, C7884s c7884s, List list2, List list3, h hVar, Map map, List list4, f fVar) {
        super(str, list, z10);
        this.f6224d = i8;
        this.f6228h = j9;
        this.f6227g = z8;
        this.f6229i = z9;
        this.f6230j = i9;
        this.f6231k = j10;
        this.f6232l = i10;
        this.f6233m = j11;
        this.f6234n = j12;
        this.f6235o = z11;
        this.f6236p = z12;
        this.f6237q = c7884s;
        this.f6238r = AbstractC1451w.m6729x(list2);
        this.f6239s = AbstractC1451w.m6729x(list3);
        this.f6240t = AbstractC1453y.m6749c(map);
        this.f6243w = AbstractC1451w.m6729x(list4);
        this.f6244x = fVar;
        if (!list3.isEmpty()) {
            d dVar = (d) AbstractC1399E.m6385d(list3);
            this.f6241u = dVar.f6300r + dVar.f6298p;
        } else if (list2.isEmpty()) {
            this.f6241u = 0L;
        } else {
            f fVar2 = (f) AbstractC1399E.m6385d(list2);
            this.f6241u = fVar2.f6300r + fVar2.f6298p;
        }
        this.f6225e = j8 != -9223372036854775807L ? j8 >= 0 ? Math.min(this.f6241u, j8) : Math.max(0L, this.f6241u + j8) : -9223372036854775807L;
        this.f6226f = j8 >= 0;
        this.f6242v = hVar;
    }

    /* JADX INFO: renamed from: c */
    public C1519f m7129c(long j8, int i8) {
        return new C1519f(this.f6224d, this.f6339a, this.f6340b, this.f6225e, this.f6227g, j8, true, i8, this.f6231k, this.f6232l, this.f6233m, this.f6234n, this.f6341c, this.f6235o, this.f6236p, this.f6237q, this.f6238r, this.f6239s, this.f6242v, this.f6240t, this.f6243w, this.f6244x);
    }

    /* JADX INFO: renamed from: d */
    public C1519f m7130d() {
        return this.f6235o ? this : new C1519f(this.f6224d, this.f6339a, this.f6340b, this.f6225e, this.f6227g, this.f6228h, this.f6229i, this.f6230j, this.f6231k, this.f6232l, this.f6233m, this.f6234n, this.f6341c, true, this.f6236p, this.f6237q, this.f6238r, this.f6239s, this.f6242v, this.f6240t, this.f6243w, this.f6244x);
    }

    /* JADX INFO: renamed from: e */
    public long m7131e() {
        return this.f6228h + this.f6241u;
    }

    /* JADX INFO: renamed from: f */
    public boolean m7132f(C1519f c1519f) {
        if (c1519f != null) {
            long j8 = this.f6231k;
            long j9 = c1519f.f6231k;
            if (j8 <= j9) {
                if (j8 < j9) {
                    return false;
                }
                int size = this.f6238r.size() - c1519f.f6238r.size();
                if (size != 0) {
                    return size > 0;
                }
                int size2 = this.f6239s.size();
                int size3 = c1519f.f6239s.size();
                if (size2 <= size3 && (size2 != size3 || !this.f6235o || c1519f.f6235o)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: L0.f$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class f extends g {

        /* JADX INFO: renamed from: y */
        public final String f6294y;

        /* JADX INFO: renamed from: z */
        public final List f6295z;

        public f(String str, long j8, long j9, String str2, String str3) {
            this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j8, j9, false, AbstractC1451w.m6715B());
        }

        /* JADX INFO: renamed from: f */
        public f m7157f(long j8, int i8) {
            ArrayList arrayList = new ArrayList();
            long j9 = j8;
            for (int i9 = 0; i9 < this.f6295z.size(); i9++) {
                d dVar = (d) this.f6295z.get(i9);
                arrayList.add(dVar.m7156f(j9, i8));
                j9 += dVar.f6298p;
            }
            return new f(this.f6296n, this.f6297o, this.f6294y, this.f6298p, i8, j8, this.f6301s, this.f6302t, this.f6303u, this.f6304v, this.f6305w, this.f6306x, arrayList);
        }

        public f(String str, f fVar, String str2, long j8, int i8, long j9, C7884s c7884s, String str3, String str4, long j10, long j11, boolean z8, List list) {
            super(str, fVar, j8, i8, j9, c7884s, str3, str4, j10, j11, z8);
            this.f6294y = str2;
            this.f6295z = AbstractC1451w.m6729x(list);
        }
    }

    /* JADX INFO: renamed from: L0.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final String f6245a;

        /* JADX INFO: renamed from: b */
        public final int f6246b;

        /* JADX INFO: renamed from: c */
        private final double f6247c;

        /* JADX INFO: renamed from: d */
        private final String f6248d;

        public b(String str, double d9) {
            this.f6245a = str;
            this.f6246b = 2;
            this.f6247c = d9;
            this.f6248d = null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f6246b == bVar.f6246b && Double.compare(this.f6247c, bVar.f6247c) == 0 && Objects.equals(this.f6245a, bVar.f6245a) && Objects.equals(this.f6248d, bVar.f6248d);
        }

        public int hashCode() {
            return Objects.hash(this.f6245a, Integer.valueOf(this.f6246b), Double.valueOf(this.f6247c), this.f6248d);
        }

        public b(String str, String str2, int i8) {
            boolean z8 = true;
            if (i8 == 1 && !str2.startsWith("0x") && !str2.startsWith("0X")) {
                z8 = false;
            }
            AbstractC1315o.m5667u(z8);
            this.f6245a = str;
            this.f6246b = i8;
            this.f6248d = str2;
            this.f6247c = 0.0d;
        }
    }

    @Override // p136P0.InterfaceC1938a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1519f mo7127a(List list) {
        return this;
    }
}
