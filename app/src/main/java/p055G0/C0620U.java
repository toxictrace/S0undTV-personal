package p055G0;

/* JADX INFO: renamed from: G0.U */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0620U {

    /* JADX INFO: renamed from: c */
    public static final C0620U f2487c = new C0620U(0, false);

    /* JADX INFO: renamed from: a */
    public final int f2488a;

    /* JADX INFO: renamed from: b */
    public final boolean f2489b;

    public C0620U(int i8, boolean z8) {
        this.f2488a = i8;
        this.f2489b = z8;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0620U.class == obj.getClass()) {
            C0620U c0620u = (C0620U) obj;
            if (this.f2488a == c0620u.f2488a && this.f2489b == c0620u.f2489b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f2488a << 1) + (this.f2489b ? 1 : 0);
    }
}
