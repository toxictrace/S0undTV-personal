package com.google.android.gms.internal.measurement;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4808i5 {

    /* JADX INFO: renamed from: a */
    static final Charset f21380a;

    /* JADX INFO: renamed from: b */
    public static final byte[] f21381b;

    static {
        Charset.forName("US-ASCII");
        f21380a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f21381b = bArr;
        ByteBuffer.wrap(bArr);
        int i8 = AbstractC4581I4.f20985a;
        try {
            new C4572H4(bArr, 0, 0, false, null).m23682c(0);
        } catch (C4826k5 e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    /* JADX INFO: renamed from: a */
    static Object m24642a(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("messageType");
    }

    /* JADX INFO: renamed from: b */
    public static int m24643b(boolean z8) {
        return z8 ? 1231 : 1237;
    }

    /* JADX INFO: renamed from: c */
    static int m24644c(int i8, byte[] bArr, int i9, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            i8 = (i8 * 31) + bArr[i11];
        }
        return i8;
    }

    /* JADX INFO: renamed from: d */
    static boolean m24645d(InterfaceC4519B5 interfaceC4519B5) {
        return false;
    }
}
