package p294f6;

import java.util.Collection;
import java.util.Collections;
import p141P5.EnumC1974a;

/* JADX INFO: renamed from: f6.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6100o extends AbstractC6104s {

    /* JADX INFO: renamed from: b */
    private static final int[] f27264b = {1, 1, 1, 1};

    /* JADX INFO: renamed from: c */
    private static final int[] f27265c = {3, 1, 1};

    /* JADX INFO: renamed from: d */
    private static final int[][] f27266d = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    @Override // p294f6.AbstractC6104s
    /* JADX INFO: renamed from: d */
    public boolean[] mo30636d(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("The length of the input should be even");
        }
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length);
        }
        AbstractC6104s.m30693c(str);
        boolean[] zArr = new boolean[(length * 9) + 9];
        int iM30692b = AbstractC6104s.m30692b(zArr, 0, f27264b, true);
        for (int i8 = 0; i8 < length; i8 += 2) {
            int iDigit = Character.digit(str.charAt(i8), 10);
            int iDigit2 = Character.digit(str.charAt(i8 + 1), 10);
            int[] iArr = new int[10];
            for (int i9 = 0; i9 < 5; i9++) {
                int i10 = i9 * 2;
                int[][] iArr2 = f27266d;
                iArr[i10] = iArr2[iDigit][i9];
                iArr[i10 + 1] = iArr2[iDigit2][i9];
            }
            iM30692b += AbstractC6104s.m30692b(zArr, iM30692b, iArr, true);
        }
        AbstractC6104s.m30692b(zArr, iM30692b, f27265c, true);
        return zArr;
    }

    @Override // p294f6.AbstractC6104s
    /* JADX INFO: renamed from: g */
    protected Collection mo30637g() {
        return Collections.singleton(EnumC1974a.ITF);
    }
}
