package p071H7;

/* JADX INFO: renamed from: H7.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0982C {

    /* JADX INFO: renamed from: a */
    private static final String[] f3906a;

    /* JADX INFO: renamed from: b */
    private static final byte[] f3907b;

    static {
        String[] strArr = new String[93];
        for (int i8 = 0; i8 < 32; i8++) {
            strArr[i8] = "\\u" + m4266c(i8 >> 12) + m4266c(i8 >> 8) + m4266c(i8 >> 4) + m4266c(i8);
        }
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        f3906a = strArr;
        byte[] bArr = new byte[93];
        for (int i9 = 0; i9 < 32; i9++) {
            bArr[i9] = 1;
        }
        bArr[34] = 34;
        bArr[92] = 92;
        bArr[9] = 116;
        bArr[8] = 98;
        bArr[10] = 110;
        bArr[13] = 114;
        bArr[12] = 102;
        f3907b = bArr;
    }

    /* JADX INFO: renamed from: a */
    public static final byte[] m4264a() {
        return f3907b;
    }

    /* JADX INFO: renamed from: b */
    public static final String[] m4265b() {
        return f3906a;
    }

    /* JADX INFO: renamed from: c */
    private static final char m4266c(int i8) {
        int i9 = i8 & 15;
        return (char) (i9 < 10 ? i9 + 48 : i9 + 87);
    }
}
