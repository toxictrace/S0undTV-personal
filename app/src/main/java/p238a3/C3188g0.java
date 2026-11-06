package p238a3;

import android.content.Context;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.util.Log;
import p156R2.C2256i;
import p156R2.InterfaceC2258k;
import p174T2.InterfaceC2453x;

/* JADX INFO: renamed from: a3.g0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3188g0 implements InterfaceC2258k {

    /* JADX INFO: renamed from: a */
    private final Context f13018a;

    /* JADX INFO: renamed from: b */
    private final C3185f f13019b = new C3185f();

    public C3188g0(Context context) {
        this.f13018a = context.getApplicationContext();
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2453x mo10067b(Uri uri, int i8, int i9, C2256i c2256i) {
        ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(this.f13018a.getContentResolver(), uri);
        if (Log.isLoggable("UriBitmapDecoder", 2)) {
            Log.v("UriBitmapDecoder", "decoding " + uri + ", mimeType: " + this.f13018a.getContentResolver().getType(uri) + ", [" + i8 + ", " + i9 + "]");
        }
        return this.f13019b.m14386c(sourceCreateSource, i8, i9, c2256i);
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo10066a(Uri uri, C2256i c2256i) {
        String scheme = uri.getScheme();
        if (!"content".equals(scheme) && !"file".equals(scheme) && !"android.resource".equals(scheme)) {
            return false;
        }
        String type = this.f13018a.getContentResolver().getType(uri);
        return type == null || !type.equals("image/gif");
    }
}
