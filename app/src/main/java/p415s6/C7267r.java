package p415s6;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import java.io.ByteArrayOutputStream;
import p141P5.C1987n;
import p141P5.C1992s;

/* JADX INFO: renamed from: s6.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7267r {

    /* JADX INFO: renamed from: a */
    private C7263n f31441a;

    /* JADX INFO: renamed from: b */
    private int f31442b;

    /* JADX INFO: renamed from: c */
    private int f31443c;

    /* JADX INFO: renamed from: d */
    private Rect f31444d;

    /* JADX INFO: renamed from: e */
    private int f31445e = 1;

    /* JADX INFO: renamed from: f */
    private boolean f31446f;

    public C7267r(byte[] bArr, int i8, int i9, int i10, int i11) {
        this.f31441a = new C7263n(bArr, i8, i9);
        this.f31443c = i11;
        this.f31442b = i10;
        if (i8 * i9 <= bArr.length) {
            return;
        }
        throw new IllegalArgumentException("Image data does not match the resolution. " + i8 + "x" + i9 + " > " + bArr.length);
    }

    /* JADX INFO: renamed from: a */
    public C1987n m34084a() {
        C7263n c7263nM34069a = this.f31441a.m34073h(this.f31443c).m34069a(this.f31444d, this.f31445e);
        return new C1987n(c7263nM34069a.m34070b(), c7263nM34069a.m34072d(), c7263nM34069a.m34071c(), 0, 0, c7263nM34069a.m34072d(), c7263nM34069a.m34071c(), false);
    }

    /* JADX INFO: renamed from: b */
    public Bitmap m34085b(Rect rect, int i8) {
        if (rect == null) {
            rect = new Rect(0, 0, this.f31441a.m34072d(), this.f31441a.m34071c());
        } else if (m34086c()) {
            rect = new Rect(rect.top, rect.left, rect.bottom, rect.right);
        }
        YuvImage yuvImage = new YuvImage(this.f31441a.m34070b(), this.f31442b, this.f31441a.m34072d(), this.f31441a.m34071c(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(rect, 90, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = i8;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
        if (this.f31443c == 0) {
            return bitmapDecodeByteArray;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(this.f31443c);
        return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
    }

    /* JADX INFO: renamed from: c */
    public boolean m34086c() {
        return this.f31443c % 180 != 0;
    }

    /* JADX INFO: renamed from: d */
    public void m34087d(Rect rect) {
        this.f31444d = rect;
    }

    /* JADX INFO: renamed from: e */
    public void m34088e(boolean z8) {
        this.f31446f = z8;
    }

    /* JADX INFO: renamed from: f */
    public C1992s m34089f(C1992s c1992s) {
        float fM9450c = (c1992s.m9450c() * this.f31445e) + this.f31444d.left;
        float fM9451d = (c1992s.m9451d() * this.f31445e) + this.f31444d.top;
        if (this.f31446f) {
            fM9450c = this.f31441a.m34072d() - fM9450c;
        }
        return new C1992s(fM9450c, fM9451d);
    }
}
