package p379o7;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: o7.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6806c extends AbstractC6805b {
    /* JADX INFO: renamed from: d */
    public static final boolean m32567d(char c9, char c10, boolean z8) {
        if (c9 == c10) {
            return true;
        }
        if (!z8) {
            return false;
        }
        char upperCase = Character.toUpperCase(c9);
        char upperCase2 = Character.toUpperCase(c10);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m32568e(char c9) {
        return 55296 <= c9 && c9 < 57344;
    }
}
