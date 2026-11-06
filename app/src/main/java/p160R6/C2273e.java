package p160R6;

import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R6.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2273e implements Comparable {

    /* JADX INFO: renamed from: r */
    public static final a f9607r = new a(null);

    /* JADX INFO: renamed from: s */
    public static final C2273e f9608s = C2274f.m10685a();

    /* JADX INFO: renamed from: n */
    private final int f9609n;

    /* JADX INFO: renamed from: o */
    private final int f9610o;

    /* JADX INFO: renamed from: p */
    private final int f9611p;

    /* JADX INFO: renamed from: q */
    private final int f9612q;

    /* JADX INFO: renamed from: R6.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C2273e(int i8, int i9, int i10) {
        this.f9609n = i8;
        this.f9610o = i9;
        this.f9611p = i10;
        this.f9612q = m10683f(i8, i9, i10);
    }

    /* JADX INFO: renamed from: f */
    private final int m10683f(int i8, int i9, int i10) {
        if (i8 >= 0 && i8 < 256 && i9 >= 0 && i9 < 256 && i10 >= 0 && i10 < 256) {
            return (i8 << 16) + (i9 << 8) + i10;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i8 + '.' + i9 + '.' + i10).toString());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(C2273e c2273e) {
        AbstractC6232n.m31003e(c2273e, "other");
        return this.f9612q - c2273e.f9612q;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C2273e c2273e = obj instanceof C2273e ? (C2273e) obj : null;
        return c2273e != null && this.f9612q == c2273e.f9612q;
    }

    public int hashCode() {
        return this.f9612q;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9609n);
        sb.append('.');
        sb.append(this.f9610o);
        sb.append('.');
        sb.append(this.f9611p);
        return sb.toString();
    }
}
