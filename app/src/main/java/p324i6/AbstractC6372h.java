package p324i6;

import p204W5.C2697a;

/* JADX INFO: renamed from: i6.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC6372h extends AbstractC6374j {
    AbstractC6372h(C2697a c2697a) {
        super(c2697a);
    }

    /* JADX INFO: renamed from: e */
    private static void m31403e(StringBuilder sb, int i8) {
        int i9 = 0;
        for (int i10 = 0; i10 < 13; i10++) {
            int iCharAt = sb.charAt(i10 + i8) - '0';
            if ((i10 & 1) == 0) {
                iCharAt *= 3;
            }
            i9 += iCharAt;
        }
        int i11 = 10 - (i9 % 10);
        sb.append(i11 != 10 ? i11 : 0);
    }

    /* JADX INFO: renamed from: f */
    final void m31404f(StringBuilder sb, int i8) {
        sb.append("(01)");
        int length = sb.length();
        sb.append('9');
        m31405g(sb, i8, length);
    }

    /* JADX INFO: renamed from: g */
    final void m31405g(StringBuilder sb, int i8, int i9) {
        for (int i10 = 0; i10 < 4; i10++) {
            int iM31452f = m31408b().m31452f((i10 * 10) + i8, 10);
            if (iM31452f / 100 == 0) {
                sb.append('0');
            }
            if (iM31452f / 10 == 0) {
                sb.append('0');
            }
            sb.append(iM31452f);
        }
        m31403e(sb, i9);
    }
}
