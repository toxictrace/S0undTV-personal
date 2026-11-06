package p238a3;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.IOException;
import p156R2.C2256i;
import p156R2.InterfaceC2258k;
import p174T2.InterfaceC2453x;
import p183U2.C2532e;
import p183U2.InterfaceC2531d;
import p228Z2.C3056l;

/* JADX INFO: renamed from: a3.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3185f implements InterfaceC2258k {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2531d f13015a = new C2532e();

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo10066a(Object obj, C2256i c2256i) {
        return m14387d(AbstractC3181d.m14366a(obj), c2256i);
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ InterfaceC2453x mo10067b(Object obj, int i8, int i9, C2256i c2256i) {
        return m14386c(AbstractC3181d.m14366a(obj), i8, i9, c2256i);
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC2453x m14386c(ImageDecoder.Source source, int i8, int i9, C2256i c2256i) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new C3056l(i8, i9, c2256i));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i8 + "x" + i9 + "]");
        }
        return new C3187g(bitmapDecodeBitmap, this.f13015a);
    }

    /* JADX INFO: renamed from: d */
    public boolean m14387d(ImageDecoder.Source source, C2256i c2256i) {
        return true;
    }
}
