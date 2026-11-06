package p179T7;

import p098K7.AbstractC1492m;
import p276d8.C5926h;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: T7.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2482f {

    /* JADX INFO: renamed from: a */
    public static final C2482f f10531a = new C2482f();

    /* JADX INFO: renamed from: b */
    public static final C5926h f10532b = C5926h.f26436q.m29798d("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* JADX INFO: renamed from: c */
    private static final String[] f10533c = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* JADX INFO: renamed from: d */
    private static final String[] f10534d = new String[64];

    /* JADX INFO: renamed from: e */
    private static final String[] f10535e;

    static {
        String[] strArr = new String[256];
        for (int i8 = 0; i8 < 256; i8++) {
            String binaryString = Integer.toBinaryString(i8);
            AbstractC6232n.m31002d(binaryString, "toBinaryString(...)");
            strArr[i8] = AbstractC6817n.m32628I(AbstractC1492m.m6955j("%8s", binaryString), ' ', '0', false, 4, null);
        }
        f10535e = strArr;
        String[] strArr2 = f10534d;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i9 = iArr[0];
        strArr2[i9 | 8] = strArr2[i9] + "|PADDED";
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = iArr2[i10];
            int i12 = iArr[0];
            String[] strArr3 = f10534d;
            int i13 = i12 | i11;
            strArr3[i13] = strArr3[i12] + '|' + strArr3[i11];
            strArr3[i13 | 8] = strArr3[i12] + '|' + strArr3[i11] + "|PADDED";
        }
        int length = f10534d.length;
        for (int i14 = 0; i14 < length; i14++) {
            String[] strArr4 = f10534d;
            if (strArr4[i14] == null) {
                strArr4[i14] = f10535e[i14];
            }
        }
    }

    private C2482f() {
    }

    /* JADX INFO: renamed from: a */
    public final String m11748a(int i8, int i9) {
        String str;
        if (i9 == 0) {
            return "";
        }
        if (i8 != 2 && i8 != 3) {
            if (i8 == 4 || i8 == 6) {
                return i9 == 1 ? "ACK" : f10535e[i9];
            }
            if (i8 != 7 && i8 != 8) {
                String[] strArr = f10534d;
                if (i9 < strArr.length) {
                    str = strArr[i9];
                    AbstractC6232n.m31000b(str);
                } else {
                    str = f10535e[i9];
                }
                String str2 = str;
                if (i8 != 5 || (i9 & 4) == 0) {
                    return (i8 != 0 || (i9 & 32) == 0) ? str2 : AbstractC6817n.m32629J(str2, "PRIORITY", "COMPRESSED", false, 4, null);
                }
                return AbstractC6817n.m32629J(str2, "HEADERS", "PUSH_PROMISE", false, 4, null);
            }
        }
        return f10535e[i9];
    }

    /* JADX INFO: renamed from: b */
    public final String m11749b(int i8) {
        String[] strArr = f10533c;
        return i8 < strArr.length ? strArr[i8] : AbstractC1492m.m6955j("0x%02x", Integer.valueOf(i8));
    }

    /* JADX INFO: renamed from: c */
    public final String m11750c(boolean z8, int i8, int i9, int i10, int i11) {
        return AbstractC1492m.m6955j("%s 0x%08x %5d %-13s %s", z8 ? "<<" : ">>", Integer.valueOf(i8), Integer.valueOf(i9), m11749b(i10), m11748a(i10, i11));
    }

    /* JADX INFO: renamed from: d */
    public final String m11751d(boolean z8, int i8, int i9, long j8) {
        return AbstractC1492m.m6955j("%s 0x%08x %5d %-13s %d", z8 ? "<<" : ">>", Integer.valueOf(i8), Integer.valueOf(i9), m11749b(8), Long.valueOf(j8));
    }
}
