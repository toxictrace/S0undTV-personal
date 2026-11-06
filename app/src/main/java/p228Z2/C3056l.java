package p228Z2;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import p156R2.C2255h;
import p156R2.C2256i;
import p156R2.EnumC2249b;
import p156R2.EnumC2257j;
import p238a3.AbstractC3199p;
import p238a3.C3170V;
import p238a3.C3205v;

/* JADX INFO: renamed from: Z2.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3056l implements ImageDecoder$OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a */
    private final C3170V f12709a = C3170V.m14335b();

    /* JADX INFO: renamed from: b */
    private final int f12710b;

    /* JADX INFO: renamed from: c */
    private final int f12711c;

    /* JADX INFO: renamed from: d */
    private final EnumC2249b f12712d;

    /* JADX INFO: renamed from: e */
    private final AbstractC3199p f12713e;

    /* JADX INFO: renamed from: f */
    private final boolean f12714f;

    /* JADX INFO: renamed from: g */
    private final EnumC2257j f12715g;

    /* JADX INFO: renamed from: Z2.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements ImageDecoder$OnPartialImageListener {
        a() {
        }

        public boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public C3056l(int i8, int i9, C2256i c2256i) {
        this.f12710b = i8;
        this.f12711c = i9;
        this.f12712d = (EnumC2249b) c2256i.m10640c(C3205v.f13054f);
        this.f12713e = (AbstractC3199p) c2256i.m10640c(AbstractC3199p.f13049h);
        C2255h c2255h = C3205v.f13058j;
        this.f12714f = c2256i.m10640c(c2255h) != null && ((Boolean) c2256i.m10640c(c2255h)).booleanValue();
        this.f12715g = (EnumC2257j) c2256i.m10640c(C3205v.f13055g);
    }

    public void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        if (this.f12709a.m14339f(this.f12710b, this.f12711c, this.f12714f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f12712d == EnumC2249b.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new a());
        Size size = imageInfo.getSize();
        int width = this.f12710b;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.f12711c;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fMo14453b = this.f12713e.mo14453b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fMo14453b);
        int iRound2 = Math.round(size.getHeight() * fMo14453b);
        if (Log.isLoggable("ImageDecoder", 2)) {
            Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + iRound + "x" + iRound2 + "] scaleFactor: " + fMo14453b);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        EnumC2257j enumC2257j = this.f12715g;
        if (enumC2257j != null) {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((enumC2257j == EnumC2257j.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else if (i8 >= 26) {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }
}
