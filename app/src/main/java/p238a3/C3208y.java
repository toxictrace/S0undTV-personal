package p238a3;

import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p183U2.InterfaceC2529b;
import p308h0.C6250a;
import p366n3.AbstractC6715a;

/* JADX INFO: renamed from: a3.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3208y implements ImageHeaderParser {
    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: a */
    public ImageHeaderParser.ImageType mo14438a(ByteBuffer byteBuffer) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: b */
    public boolean mo14439b(ByteBuffer byteBuffer, InterfaceC2529b interfaceC2529b) {
        return false;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: c */
    public int mo14440c(InputStream inputStream, InterfaceC2529b interfaceC2529b) {
        int iM31067g = new C6250a(inputStream).m31067g("Orientation", 1);
        if (iM31067g == 0) {
            return -1;
        }
        return iM31067g;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: d */
    public int mo14441d(ByteBuffer byteBuffer, InterfaceC2529b interfaceC2529b) {
        return mo14440c(AbstractC6715a.m32272i(byteBuffer), interfaceC2529b);
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: e */
    public ImageHeaderParser.ImageType mo14442e(InputStream inputStream) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* JADX INFO: renamed from: f */
    public boolean mo14443f(InputStream inputStream, InterfaceC2529b interfaceC2529b) {
        return false;
    }
}
