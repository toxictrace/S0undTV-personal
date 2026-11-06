package p055G0;

import java.util.Objects;
import p095K4.AbstractC1397C;

/* JADX INFO: renamed from: G0.W */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0622W {

    /* JADX INFO: renamed from: j */
    public static final C0622W f2490j = new b().m2843i();

    /* JADX INFO: renamed from: a */
    public final AbstractC1397C f2491a;

    /* JADX INFO: renamed from: b */
    public final Double f2492b;

    /* JADX INFO: renamed from: c */
    public final Double f2493c;

    /* JADX INFO: renamed from: d */
    public final boolean f2494d;

    /* JADX INFO: renamed from: e */
    public final boolean f2495e;

    /* JADX INFO: renamed from: f */
    public final boolean f2496f;

    /* JADX INFO: renamed from: g */
    public final boolean f2497g;

    /* JADX INFO: renamed from: h */
    public final boolean f2498h;

    /* JADX INFO: renamed from: i */
    public final boolean f2499i;

    /* JADX INFO: renamed from: G0.W$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: b */
        private Double f2501b;

        /* JADX INFO: renamed from: c */
        private Double f2502c;

        /* JADX INFO: renamed from: a */
        private AbstractC1397C f2500a = AbstractC1397C.m6363D(1, 5);

        /* JADX INFO: renamed from: d */
        private boolean f2503d = true;

        /* JADX INFO: renamed from: e */
        private boolean f2504e = true;

        /* JADX INFO: renamed from: f */
        private boolean f2505f = true;

        /* JADX INFO: renamed from: g */
        private boolean f2506g = true;

        /* JADX INFO: renamed from: h */
        private boolean f2507h = true;

        /* JADX INFO: renamed from: i */
        public C0622W m2843i() {
            return new C0622W(this);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0622W)) {
            return false;
        }
        C0622W c0622w = (C0622W) obj;
        return this.f2491a.equals(c0622w.f2491a) && this.f2496f == c0622w.f2496f && this.f2499i == c0622w.f2499i && Objects.equals(this.f2492b, c0622w.f2492b) && Objects.equals(this.f2493c, c0622w.f2493c) && this.f2494d == c0622w.f2494d && this.f2497g == c0622w.f2497g && this.f2498h == c0622w.f2498h;
    }

    public int hashCode() {
        return Objects.hash(this.f2491a, this.f2492b, this.f2493c, Boolean.valueOf(this.f2494d), Boolean.valueOf(this.f2496f), Boolean.valueOf(this.f2499i), Boolean.valueOf(this.f2497g), Boolean.valueOf(this.f2498h));
    }

    private C0622W(b bVar) {
        this.f2491a = bVar.f2500a;
        this.f2492b = bVar.f2501b;
        this.f2493c = bVar.f2502c;
        this.f2494d = bVar.f2503d;
        this.f2495e = !bVar.f2504e;
        this.f2496f = bVar.f2504e;
        this.f2499i = bVar.f2505f;
        this.f2497g = bVar.f2506g;
        this.f2498h = bVar.f2507h;
    }
}
