package androidx.profileinstaller;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: androidx.profileinstaller.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4055d {
    /* JADX INFO: renamed from: a */
    static int m20622a(int i8) {
        return ((i8 + 7) & (-8)) / 8;
    }

    /* JADX INFO: renamed from: b */
    static byte[] m20623b(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: c */
    static RuntimeException m20624c(String str) {
        return new IllegalStateException(str);
    }

    /* JADX INFO: renamed from: d */
    static byte[] m20625d(InputStream inputStream, int i8) throws IOException {
        byte[] bArr = new byte[i8];
        int i9 = 0;
        while (i9 < i8) {
            int i10 = inputStream.read(bArr, i9, i8 - i9);
            if (i10 < 0) {
                throw m20624c("Not enough bytes to read: " + i8);
            }
            i9 += i10;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: e */
    static byte[] m20626e(InputStream inputStream, int i8, int i9) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i9];
            byte[] bArr2 = new byte[2048];
            int i10 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i10 < i8) {
                int i11 = inputStream.read(bArr2);
                if (i11 < 0) {
                    throw m20624c("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i8 + " bytes");
                }
                inflater.setInput(bArr2, 0, i11);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i9 - iInflate);
                    i10 += i11;
                } catch (DataFormatException e9) {
                    throw m20624c(e9.getMessage());
                }
            }
            if (i10 == i8) {
                if (!inflater.finished()) {
                    throw m20624c("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw m20624c("Didn't read enough bytes during decompression. expected=" + i8 + " actual=" + i10);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    static String m20627f(InputStream inputStream, int i8) {
        return new String(m20625d(inputStream, i8), StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: g */
    static long m20628g(InputStream inputStream, int i8) throws IOException {
        byte[] bArrM20625d = m20625d(inputStream, i8);
        long j8 = 0;
        for (int i9 = 0; i9 < i8; i9++) {
            j8 += ((long) (bArrM20625d[i9] & 255)) << (i9 * 8);
        }
        return j8;
    }

    /* JADX INFO: renamed from: h */
    static int m20629h(InputStream inputStream) {
        return (int) m20628g(inputStream, 2);
    }

    /* JADX INFO: renamed from: i */
    static long m20630i(InputStream inputStream) {
        return m20628g(inputStream, 4);
    }

    /* JADX INFO: renamed from: j */
    static int m20631j(InputStream inputStream) {
        return (int) m20628g(inputStream, 1);
    }

    /* JADX INFO: renamed from: k */
    static int m20632k(String str) {
        return str.getBytes(StandardCharsets.UTF_8).length;
    }

    /* JADX INFO: renamed from: l */
    static void m20633l(InputStream inputStream, OutputStream outputStream, FileLock fileLock) throws IOException {
        if (fileLock == null || !fileLock.isValid()) {
            throw new IOException("Unable to acquire a lock on the underlying file channel.");
        }
        byte[] bArr = new byte[512];
        while (true) {
            int i8 = inputStream.read(bArr);
            if (i8 <= 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i8);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    static void m20634m(OutputStream outputStream, byte[] bArr) throws IOException {
        m20638q(outputStream, bArr.length);
        byte[] bArrM20623b = m20623b(bArr);
        m20638q(outputStream, bArrM20623b.length);
        outputStream.write(bArrM20623b);
    }

    /* JADX INFO: renamed from: n */
    static void m20635n(OutputStream outputStream, String str) throws IOException {
        outputStream.write(str.getBytes(StandardCharsets.UTF_8));
    }

    /* JADX INFO: renamed from: o */
    static void m20636o(OutputStream outputStream, long j8, int i8) throws IOException {
        byte[] bArr = new byte[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            bArr[i9] = (byte) ((j8 >> (i9 * 8)) & 255);
        }
        outputStream.write(bArr);
    }

    /* JADX INFO: renamed from: p */
    static void m20637p(OutputStream outputStream, int i8) throws IOException {
        m20636o(outputStream, i8, 2);
    }

    /* JADX INFO: renamed from: q */
    static void m20638q(OutputStream outputStream, long j8) throws IOException {
        m20636o(outputStream, j8, 4);
    }

    /* JADX INFO: renamed from: r */
    static void m20639r(OutputStream outputStream, int i8) throws IOException {
        m20636o(outputStream, i8, 1);
    }
}
