package com.google.android.gms.common.util;

/* JADX INFO: renamed from: com.google.android.gms.common.util.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4475j {

    /* JADX INFO: renamed from: a */
    private static final char[] f20885a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: b */
    private static final char[] f20886b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: a */
    public static String m23456a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length + length];
        int i8 = 0;
        for (byte b9 : bArr) {
            char[] cArr2 = f20886b;
            cArr[i8] = cArr2[(b9 & 255) >>> 4];
            cArr[i8 + 1] = cArr2[b9 & 15];
            i8 += 2;
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: b */
    public static String m23457b(byte[] bArr, boolean z8) {
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length + length);
        for (int i8 = 0; i8 < length && (!z8 || i8 != length - 1 || (bArr[i8] & 255) != 0); i8++) {
            char[] cArr = f20885a;
            sb.append(cArr[(bArr[i8] & 240) >>> 4]);
            sb.append(cArr[bArr[i8] & 15]);
        }
        return sb.toString();
    }
}
