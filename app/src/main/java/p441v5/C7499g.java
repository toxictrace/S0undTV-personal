package p441v5;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.UUID;

/* JADX INFO: renamed from: v5.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7499g {

    /* JADX INFO: renamed from: a */
    private static final byte f32628a = Byte.parseByte("01110000", 2);

    /* JADX INFO: renamed from: b */
    private static final byte f32629b = Byte.parseByte("00001111", 2);

    /* JADX INFO: renamed from: b */
    private static String m35170b(byte[] bArr) {
        return new String(Base64.encode(bArr, 11), Charset.defaultCharset()).substring(0, 22);
    }

    /* JADX INFO: renamed from: c */
    private static byte[] m35171c(UUID uuid, byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.putLong(uuid.getMostSignificantBits());
        byteBufferWrap.putLong(uuid.getLeastSignificantBits());
        return byteBufferWrap.array();
    }

    /* JADX INFO: renamed from: a */
    public String m35172a() {
        byte[] bArrM35171c = m35171c(UUID.randomUUID(), new byte[17]);
        byte b9 = bArrM35171c[0];
        bArrM35171c[16] = b9;
        bArrM35171c[0] = (byte) ((b9 & f32629b) | f32628a);
        return m35170b(bArrM35171c);
    }
}
