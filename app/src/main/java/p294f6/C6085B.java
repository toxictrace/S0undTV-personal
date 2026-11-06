package p294f6;

import java.util.Collection;
import java.util.Collections;
import p141P5.C1981h;
import p141P5.EnumC1974a;

/* JADX INFO: renamed from: f6.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6085B extends AbstractC6111z {
    @Override // p294f6.AbstractC6104s
    /* JADX INFO: renamed from: d */
    public boolean[] mo30636d(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + AbstractC6110y.m30713r(C6084A.m30630s(str));
            } catch (C1981h e9) {
                throw new IllegalArgumentException(e9);
            }
        } else {
            if (length != 8) {
                throw new IllegalArgumentException("Requested contents should be 7 or 8 digits long, but got " + length);
            }
            try {
                if (!AbstractC6110y.m30708i(C6084A.m30630s(str))) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (C1981h unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        }
        AbstractC6104s.m30693c(str);
        int iDigit = Character.digit(str.charAt(0), 10);
        if (iDigit != 0 && iDigit != 1) {
            throw new IllegalArgumentException("Number system must be 0 or 1");
        }
        int i8 = C6084A.f27213k[iDigit][Character.digit(str.charAt(7), 10)];
        boolean[] zArr = new boolean[51];
        int iM30692b = AbstractC6104s.m30692b(zArr, 0, AbstractC6110y.f27282d, true);
        for (int i9 = 1; i9 <= 6; i9++) {
            int iDigit2 = Character.digit(str.charAt(i9), 10);
            if (((i8 >> (6 - i9)) & 1) == 1) {
                iDigit2 += 10;
            }
            iM30692b += AbstractC6104s.m30692b(zArr, iM30692b, AbstractC6110y.f27286h[iDigit2], false);
        }
        AbstractC6104s.m30692b(zArr, iM30692b, AbstractC6110y.f27284f, false);
        return zArr;
    }

    @Override // p294f6.AbstractC6104s
    /* JADX INFO: renamed from: g */
    protected Collection mo30637g() {
        return Collections.singleton(EnumC1974a.UPC_E);
    }
}
