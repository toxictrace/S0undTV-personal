package p147Q2;

import com.bumptech.glide.integration.webp.AbstractC4428c;
import com.bumptech.glide.integration.webp.WebpImage;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p156R2.C2255h;
import p156R2.C2256i;
import p174T2.InterfaceC2453x;
import p183U2.InterfaceC2529b;
import p183U2.InterfaceC2531d;
import p238a3.C3187g;
import p281e3.C5973b;

/* JADX INFO: renamed from: Q2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2107a {

    /* JADX INFO: renamed from: d */
    public static final C2255h f9070d = C2255h.m10635f("com.bumptech.glide.integration.webp.decoder.AnimatedWebpBitmapDecoder.DisableBitmap", Boolean.FALSE);

    /* JADX INFO: renamed from: a */
    private final InterfaceC2529b f9071a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2531d f9072b;

    /* JADX INFO: renamed from: c */
    private final C5973b f9073c;

    public C2107a(InterfaceC2529b interfaceC2529b, InterfaceC2531d interfaceC2531d) {
        this.f9071a = interfaceC2529b;
        this.f9072b = interfaceC2531d;
        this.f9073c = new C5973b(interfaceC2531d, interfaceC2529b);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC2453x m10062a(InputStream inputStream, int i8, int i9, C2256i c2256i) {
        byte[] bArrM10081b = AbstractC2114h.m10081b(inputStream);
        if (bArrM10081b == null) {
            return null;
        }
        return m10063b(ByteBuffer.wrap(bArrM10081b), i8, i9, c2256i);
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC2453x m10063b(ByteBuffer byteBuffer, int i8, int i9, C2256i c2256i) {
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.get(bArr, 0, iRemaining);
        WebpImage webpImageCreate = WebpImage.create(bArr);
        C2116j c2116j = new C2116j(this.f9073c, webpImageCreate, byteBuffer, AbstractC2114h.m10080a(webpImageCreate.getWidth(), webpImageCreate.getHeight(), i8, i9));
        try {
            c2116j.mo8467b();
            return C3187g.m14389f(c2116j.mo8466a(), this.f9072b);
        } finally {
            c2116j.clear();
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m10064c(InputStream inputStream, C2256i c2256i) {
        if (((Boolean) c2256i.m10640c(f9070d)).booleanValue()) {
            return false;
        }
        return AbstractC4428c.m23227e(AbstractC4428c.m23224b(inputStream, this.f9071a));
    }

    /* JADX INFO: renamed from: d */
    public boolean m10065d(ByteBuffer byteBuffer, C2256i c2256i) {
        if (((Boolean) c2256i.m10640c(f9070d)).booleanValue()) {
            return false;
        }
        return AbstractC4428c.m23227e(AbstractC4428c.m23225c(byteBuffer));
    }
}
