package p294f6;

import java.util.Collection;
import java.util.Collections;
import p141P5.C1981h;
import p141P5.EnumC1974a;

/* JADX INFO: renamed from: f6.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6095j extends AbstractC6111z {
    @Override // p294f6.AbstractC6104s
    /* JADX INFO: renamed from: d */
    public boolean[] mo30636d(String str) {
        int length = str.length();
        if (length == 12) {
            try {
                str = str + AbstractC6110y.m30713r(str);
            } catch (C1981h e9) {
                throw new IllegalArgumentException(e9);
            }
        } else {
            if (length != 13) {
                throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got " + length);
            }
            try {
                if (!AbstractC6110y.m30708i(str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (C1981h unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        }
        AbstractC6104s.m30693c(str);
        int i8 = C6094i.f27254j[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int iM30692b = AbstractC6104s.m30692b(zArr, 0, AbstractC6110y.f27282d, true);
        for (int i9 = 1; i9 <= 6; i9++) {
            int iDigit = Character.digit(str.charAt(i9), 10);
            if (((i8 >> (6 - i9)) & 1) == 1) {
                iDigit += 10;
            }
            iM30692b += AbstractC6104s.m30692b(zArr, iM30692b, AbstractC6110y.f27286h[iDigit], false);
        }
        int iM30692b2 = iM30692b + AbstractC6104s.m30692b(zArr, iM30692b, AbstractC6110y.f27283e, false);
        for (int i10 = 7; i10 <= 12; i10++) {
            iM30692b2 += AbstractC6104s.m30692b(zArr, iM30692b2, AbstractC6110y.f27285g[Character.digit(str.charAt(i10), 10)], true);
        }
        AbstractC6104s.m30692b(zArr, iM30692b2, AbstractC6110y.f27282d, true);
        return zArr;
    }

    @Override // p294f6.AbstractC6104s
    /* JADX INFO: renamed from: g */
    protected Collection mo30637g() {
        return Collections.singleton(EnumC1974a.EAN_13);
    }
}
