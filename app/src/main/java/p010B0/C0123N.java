package p010B0;

/* JADX INFO: renamed from: B0.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0123N extends IllegalStateException {

    /* JADX INFO: renamed from: n */
    public final int f440n;

    /* JADX INFO: renamed from: o */
    public final int f441o;

    public C0123N(int i8, int i9) {
        super(m242a(i8, i9));
        this.f440n = i8;
        this.f441o = i9;
    }

    /* JADX INFO: renamed from: a */
    private static String m242a(int i8, int i9) {
        if (i8 == 0) {
            return "Player stuck buffering and not loading for " + i9 + " ms";
        }
        if (i8 == 1) {
            return "Player stuck buffering with no progress for " + i9 + " ms";
        }
        if (i8 == 2) {
            return "Player stuck playing with no progress for " + i9 + " ms";
        }
        if (i8 == 3) {
            return "Player stuck playing without ending for " + i9 + " ms";
        }
        if (i8 != 4) {
            throw new IllegalStateException();
        }
        return "Player stuck suppressed for " + i9 + " ms";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0123N.class == obj.getClass()) {
            C0123N c0123n = (C0123N) obj;
            if (this.f440n == c0123n.f440n && this.f441o == c0123n.f441o) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f440n) * 31) + this.f441o;
    }
}
