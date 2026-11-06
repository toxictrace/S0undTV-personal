package p147Q2;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.integration.webp.AbstractC4428c;
import com.bumptech.glide.integration.webp.WebpImage;
import java.nio.ByteBuffer;
import p156R2.C2255h;
import p156R2.C2256i;
import p156R2.InterfaceC2258k;
import p174T2.InterfaceC2453x;
import p183U2.InterfaceC2529b;
import p183U2.InterfaceC2531d;
import p228Z2.C3058n;
import p281e3.C5973b;

/* JADX INFO: renamed from: Q2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2110d implements InterfaceC2258k {

    /* JADX INFO: renamed from: d */
    public static final C2255h f9076d = C2255h.m10635f("com.bumptech.glide.integration.webp.decoder.ByteBufferWebpDecoder.DisableAnimation", Boolean.FALSE);

    /* JADX INFO: renamed from: a */
    private final Context f9077a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2531d f9078b;

    /* JADX INFO: renamed from: c */
    private final C5973b f9079c;

    public C2110d(Context context, InterfaceC2529b interfaceC2529b, InterfaceC2531d interfaceC2531d) {
        this.f9077a = context.getApplicationContext();
        this.f9078b = interfaceC2531d;
        this.f9079c = new C5973b(interfaceC2531d, interfaceC2529b);
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2453x mo10067b(ByteBuffer byteBuffer, int i8, int i9, C2256i c2256i) {
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.get(bArr, 0, iRemaining);
        WebpImage webpImageCreate = WebpImage.create(bArr);
        C2116j c2116j = new C2116j(this.f9079c, webpImageCreate, byteBuffer, AbstractC2114h.m10080a(webpImageCreate.getWidth(), webpImageCreate.getHeight(), i8, i9), (C2122p) c2256i.m10640c(C2123q.f9133s));
        c2116j.mo8467b();
        Bitmap bitmapMo8466a = c2116j.mo8466a();
        if (bitmapMo8466a == null) {
            return null;
        }
        return new C2121o(new C2119m(this.f9077a, c2116j, this.f9078b, C3058n.m14041c(), i8, i9, bitmapMo8466a));
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo10066a(ByteBuffer byteBuffer, C2256i c2256i) {
        if (((Boolean) c2256i.m10640c(f9076d)).booleanValue()) {
            return false;
        }
        return AbstractC4428c.m23227e(AbstractC4428c.m23225c(byteBuffer));
    }
}
