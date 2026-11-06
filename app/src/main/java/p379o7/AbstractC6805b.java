package p379o7;

import p352l7.C6583c;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: o7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6805b {
    /* JADX INFO: renamed from: a */
    public static int m32564a(int i8) {
        if (2 <= i8 && i8 < 37) {
            return i8;
        }
        throw new IllegalArgumentException("radix " + i8 + " was not in valid range " + new C6583c(2, 36));
    }

    /* JADX INFO: renamed from: b */
    public static final int m32565b(char c9, int i8) {
        return Character.digit((int) c9, i8);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m32566c(char c9) {
        return Character.isWhitespace(c9) || Character.isSpaceChar(c9);
    }
}
