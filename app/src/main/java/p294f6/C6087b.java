package p294f6;

import java.util.Collection;
import java.util.Collections;
import p141P5.EnumC1974a;

/* JADX INFO: renamed from: f6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6087b extends AbstractC6104s {

    /* JADX INFO: renamed from: b */
    private static final char[] f27221b;

    /* JADX INFO: renamed from: c */
    private static final char[] f27222c = {'T', 'N', '*', 'E'};

    /* JADX INFO: renamed from: d */
    private static final char[] f27223d = {'/', ':', '+', '.'};

    /* JADX INFO: renamed from: e */
    private static final char f27224e;

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        f27221b = cArr;
        f27224e = cArr[0];
    }

    @Override // p294f6.AbstractC6104s
    /* JADX INFO: renamed from: d */
    public boolean[] mo30636d(String str) {
        int i8;
        if (str.length() < 2) {
            StringBuilder sb = new StringBuilder();
            char c9 = f27224e;
            sb.append(c9);
            sb.append(str);
            sb.append(c9);
            str = sb.toString();
        } else {
            char upperCase = Character.toUpperCase(str.charAt(0));
            char upperCase2 = Character.toUpperCase(str.charAt(str.length() - 1));
            char[] cArr = f27221b;
            boolean zM30638h = C6086a.m30638h(cArr, upperCase);
            boolean zM30638h2 = C6086a.m30638h(cArr, upperCase2);
            char[] cArr2 = f27222c;
            boolean zM30638h3 = C6086a.m30638h(cArr2, upperCase);
            boolean zM30638h4 = C6086a.m30638h(cArr2, upperCase2);
            if (zM30638h) {
                if (!zM30638h2) {
                    throw new IllegalArgumentException("Invalid start/end guards: " + str);
                }
            } else if (!zM30638h3) {
                if (zM30638h2 || zM30638h4) {
                    throw new IllegalArgumentException("Invalid start/end guards: " + str);
                }
                StringBuilder sb2 = new StringBuilder();
                char c10 = f27224e;
                sb2.append(c10);
                sb2.append(str);
                sb2.append(c10);
                str = sb2.toString();
            } else if (!zM30638h4) {
                throw new IllegalArgumentException("Invalid start/end guards: " + str);
            }
        }
        int i9 = 20;
        for (int i10 = 1; i10 < str.length() - 1; i10++) {
            if (Character.isDigit(str.charAt(i10)) || str.charAt(i10) == '-' || str.charAt(i10) == '$') {
                i9 += 9;
            } else {
                if (!C6086a.m30638h(f27223d, str.charAt(i10))) {
                    throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i10) + '\'');
                }
                i9 += 10;
            }
        }
        boolean[] zArr = new boolean[i9 + (str.length() - 1)];
        int i11 = 0;
        for (int i12 = 0; i12 < str.length(); i12++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i12));
            if (i12 == 0 || i12 == str.length() - 1) {
                if (upperCase3 == '*') {
                    upperCase3 = 'C';
                } else if (upperCase3 == 'E') {
                    upperCase3 = 'D';
                } else if (upperCase3 == 'N') {
                    upperCase3 = 'B';
                } else if (upperCase3 == 'T') {
                    upperCase3 = 'A';
                }
            }
            int i13 = 0;
            while (true) {
                char[] cArr3 = C6086a.f27215d;
                if (i13 >= cArr3.length) {
                    i8 = 0;
                    break;
                }
                if (upperCase3 == cArr3[i13]) {
                    i8 = C6086a.f27216e[i13];
                    break;
                }
                i13++;
            }
            int i14 = 0;
            int i15 = 0;
            boolean z8 = true;
            while (i14 < 7) {
                zArr[i11] = z8;
                i11++;
                if (((i8 >> (6 - i14)) & 1) == 0 || i15 == 1) {
                    z8 = !z8;
                    i14++;
                    i15 = 0;
                } else {
                    i15++;
                }
            }
            if (i12 < str.length() - 1) {
                zArr[i11] = false;
                i11++;
            }
        }
        return zArr;
    }

    @Override // p294f6.AbstractC6104s
    /* JADX INFO: renamed from: g */
    protected Collection mo30637g() {
        return Collections.singleton(EnumC1974a.CODABAR);
    }
}
