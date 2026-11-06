package p379o7;

import java.util.NoSuchElementException;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: o7.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6803E extends AbstractC6802D {
    /* JADX INFO: renamed from: Y0 */
    public static String m32561Y0(String str, int i8) {
        AbstractC6232n.m31003e(str, "<this>");
        if (i8 >= 0) {
            String strSubstring = str.substring(AbstractC6584d.m32090d(i8, str.length()));
            AbstractC6232n.m31002d(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i8 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: Z0 */
    public static char m32562Z0(CharSequence charSequence) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(AbstractC6801C.m32534Z(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* JADX INFO: renamed from: a1 */
    public static String m32563a1(String str, int i8) {
        AbstractC6232n.m31003e(str, "<this>");
        if (i8 >= 0) {
            String strSubstring = str.substring(0, AbstractC6584d.m32090d(i8, str.length()));
            AbstractC6232n.m31002d(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i8 + " is less than zero.").toString());
    }
}
