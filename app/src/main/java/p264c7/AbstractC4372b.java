package p264c7;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: c7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4372b {
    /* JADX INFO: renamed from: a */
    public static final long m22934a(InputStream inputStream, OutputStream outputStream, int i8) throws IOException {
        AbstractC6232n.m31003e(inputStream, "<this>");
        AbstractC6232n.m31003e(outputStream, "out");
        byte[] bArr = new byte[i8];
        int i9 = inputStream.read(bArr);
        long j8 = 0;
        while (i9 >= 0) {
            outputStream.write(bArr, 0, i9);
            j8 += (long) i9;
            i9 = inputStream.read(bArr);
        }
        return j8;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m22935b(InputStream inputStream, OutputStream outputStream, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i8 = 8192;
        }
        return m22934a(inputStream, outputStream, i8);
    }

    /* JADX INFO: renamed from: c */
    public static final byte[] m22936c(InputStream inputStream) {
        AbstractC6232n.m31003e(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        m22935b(inputStream, byteArrayOutputStream, 0, 2, null);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        AbstractC6232n.m31002d(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
