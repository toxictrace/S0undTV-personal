package p281e3;

import android.util.Log;
import com.bumptech.glide.load.AbstractC4433a;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p156R2.C2256i;
import p156R2.InterfaceC2258k;
import p174T2.InterfaceC2453x;
import p183U2.InterfaceC2529b;

/* JADX INFO: renamed from: e3.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5981j implements InterfaceC2258k {

    /* JADX INFO: renamed from: a */
    private final List f26654a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2258k f26655b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC2529b f26656c;

    public C5981j(List list, InterfaceC2258k interfaceC2258k, InterfaceC2529b interfaceC2529b) {
        this.f26654a = list;
        this.f26655b = interfaceC2258k;
        this.f26656c = interfaceC2529b;
    }

    /* JADX INFO: renamed from: e */
    private static byte[] m30026e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i8 = inputStream.read(bArr);
                if (i8 == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i8);
            }
        } catch (IOException e9) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            Log.w("StreamGifDecoder", "Error reading data from stream", e9);
            return null;
        }
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2453x mo10067b(InputStream inputStream, int i8, int i9, C2256i c2256i) {
        byte[] bArrM30026e = m30026e(inputStream);
        if (bArrM30026e == null) {
            return null;
        }
        return this.f26655b.mo10067b(ByteBuffer.wrap(bArrM30026e), i8, i9, c2256i);
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo10066a(InputStream inputStream, C2256i c2256i) {
        return !((Boolean) c2256i.m10640c(AbstractC5980i.f26653b)).booleanValue() && AbstractC4433a.m23261f(this.f26654a, inputStream, this.f26656c) == ImageHeaderParser.ImageType.GIF;
    }
}
