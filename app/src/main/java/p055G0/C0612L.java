package p055G0;

/* JADX INFO: renamed from: G0.L */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0612L extends RuntimeException {

    /* JADX INFO: renamed from: n */
    public final int f2480n;

    public C0612L(int i8) {
        super(m2804a(i8));
        this.f2480n = i8;
    }

    /* JADX INFO: renamed from: a */
    private static String m2804a(int i8) {
        if (i8 == 1) {
            return "Player release timed out.";
        }
        if (i8 != 2) {
            return i8 != 3 ? "Undefined timeout." : "Detaching surface timed out.";
        }
        return "Setting foreground mode timed out.";
    }
}
