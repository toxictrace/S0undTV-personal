package p238a3;

import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.data.C4437c;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p156R2.C2255h;
import p156R2.C2256i;
import p156R2.EnumC2250c;
import p156R2.InterfaceC2259l;
import p174T2.InterfaceC2453x;
import p183U2.InterfaceC2529b;
import p366n3.AbstractC6721g;
import p366n3.AbstractC6726l;
import p375o3.AbstractC6775b;

/* JADX INFO: renamed from: a3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3179c implements InterfaceC2259l {

    /* JADX INFO: renamed from: b */
    public static final C2255h f13002b = C2255h.m10635f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* JADX INFO: renamed from: c */
    public static final C2255h f13003c = C2255h.m10634e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* JADX INFO: renamed from: a */
    private final InterfaceC2529b f13004a;

    public C3179c(InterfaceC2529b interfaceC2529b) {
        this.f13004a = interfaceC2529b;
    }

    /* JADX INFO: renamed from: d */
    private Bitmap.CompressFormat m14362d(Bitmap bitmap, C2256i c2256i) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) c2256i.m10640c(f13003c);
        if (compressFormat != null) {
            return compressFormat;
        }
        return bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // p156R2.InterfaceC2259l
    /* JADX INFO: renamed from: b */
    public EnumC2250c mo10136b(C2256i c2256i) {
        return EnumC2250c.TRANSFORMED;
    }

    @Override // p156R2.InterfaceC2251d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo10135a(InterfaceC2453x interfaceC2453x, File file, C2256i c2256i) {
        boolean z8;
        Bitmap bitmap = (Bitmap) interfaceC2453x.get();
        Bitmap.CompressFormat compressFormatM14362d = m14362d(bitmap, c2256i);
        AbstractC6775b.m32470d("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), compressFormatM14362d);
        try {
            long jM32286b = AbstractC6721g.m32286b();
            int iIntValue = ((Integer) c2256i.m10640c(f13002b)).intValue();
            OutputStream c4437c = null;
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        c4437c = this.f13004a != null ? new C4437c(fileOutputStream, this.f13004a) : fileOutputStream;
                        bitmap.compress(compressFormatM14362d, iIntValue, c4437c);
                        c4437c.close();
                        try {
                            c4437c.close();
                        } catch (IOException unused) {
                        }
                        z8 = true;
                    } catch (IOException e9) {
                        e = e9;
                        c4437c = fileOutputStream;
                        if (Log.isLoggable("BitmapEncoder", 3)) {
                            Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                        }
                        if (c4437c != null) {
                            try {
                                c4437c.close();
                            } catch (IOException unused2) {
                            }
                        }
                        z8 = false;
                    } catch (Throwable th) {
                        th = th;
                        c4437c = fileOutputStream;
                        if (c4437c != null) {
                            try {
                                c4437c.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e10) {
                e = e10;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Log.v("BitmapEncoder", "Compressed with type: " + compressFormatM14362d + " of size " + AbstractC6726l.m32312i(bitmap) + " in " + AbstractC6721g.m32285a(jM32286b) + ", options format: " + c2256i.m10640c(f13003c) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            AbstractC6775b.m32471e();
            return z8;
        } catch (Throwable th3) {
            AbstractC6775b.m32471e();
            throw th3;
        }
    }
}
