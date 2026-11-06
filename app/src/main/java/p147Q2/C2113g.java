package p147Q2;

import com.bumptech.glide.integration.webp.AbstractC4428c;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p156R2.C2255h;
import p156R2.C2256i;
import p156R2.InterfaceC2258k;
import p174T2.InterfaceC2453x;
import p183U2.InterfaceC2529b;

/* JADX INFO: renamed from: Q2.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2113g implements InterfaceC2258k {

    /* JADX INFO: renamed from: c */
    public static final C2255h f9083c = C2255h.m10635f("com.bumptech.glide.integration.webp.decoder.StreamWebpDecoder.DisableAnimation", Boolean.FALSE);

    /* JADX INFO: renamed from: a */
    private final InterfaceC2258k f9084a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2529b f9085b;

    public C2113g(InterfaceC2258k interfaceC2258k, InterfaceC2529b interfaceC2529b) {
        this.f9084a = interfaceC2258k;
        this.f9085b = interfaceC2529b;
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2453x mo10067b(InputStream inputStream, int i8, int i9, C2256i c2256i) {
        byte[] bArrM10081b = AbstractC2114h.m10081b(inputStream);
        if (bArrM10081b == null) {
            return null;
        }
        return this.f9084a.mo10067b(ByteBuffer.wrap(bArrM10081b), i8, i9, c2256i);
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo10066a(InputStream inputStream, C2256i c2256i) {
        if (((Boolean) c2256i.m10640c(f9083c)).booleanValue()) {
            return false;
        }
        return AbstractC4428c.m23227e(AbstractC4428c.m23224b(inputStream, this.f9085b));
    }
}
