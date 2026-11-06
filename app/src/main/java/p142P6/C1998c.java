package p142P6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.security.MessageDigest;
import org.joda.time.DateTimeConstants;
import p156R2.InterfaceC2253f;
import p183U2.InterfaceC2531d;

/* JADX INFO: renamed from: P6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C1998c extends AbstractC1996a {

    /* JADX INFO: renamed from: b */
    private int f8507b;

    /* JADX INFO: renamed from: c */
    private int f8508c;

    /* JADX INFO: renamed from: d */
    private b f8509d;

    /* JADX INFO: renamed from: P6.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f8510a;

        static {
            int[] iArr = new int[b.values().length];
            f8510a = iArr;
            try {
                iArr[b.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8510a[b.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8510a[b.BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: P6.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum b {
        TOP,
        CENTER,
        BOTTOM
    }

    public C1998c(int i8, int i9, b bVar) {
        b bVar2 = b.TOP;
        this.f8507b = i8;
        this.f8508c = i9;
        this.f8509d = bVar;
    }

    /* JADX INFO: renamed from: e */
    private float m9457e(float f9) {
        int i8 = a.f8510a[this.f8509d.ordinal()];
        if (i8 == 2) {
            return (this.f8508c - f9) / 2.0f;
        }
        if (i8 != 3) {
            return 0.0f;
        }
        return this.f8508c - f9;
    }

    @Override // p156R2.InterfaceC2253f
    /* JADX INFO: renamed from: b */
    public void mo9456b(MessageDigest messageDigest) {
        messageDigest.update(("jp.wasabeef.glide.transformations.CropTransformation.1" + this.f8507b + this.f8508c + this.f8509d).getBytes(InterfaceC2253f.f9565a));
    }

    @Override // p142P6.AbstractC1996a
    /* JADX INFO: renamed from: d */
    protected Bitmap mo9455d(Context context, InterfaceC2531d interfaceC2531d, Bitmap bitmap, int i8, int i9) {
        int width = this.f8507b;
        if (width == 0) {
            width = bitmap.getWidth();
        }
        this.f8507b = width;
        int height = this.f8508c;
        if (height == 0) {
            height = bitmap.getHeight();
        }
        this.f8508c = height;
        Bitmap bitmapMo12063e = interfaceC2531d.mo12063e(this.f8507b, this.f8508c, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        bitmapMo12063e.setHasAlpha(true);
        float fMax = Math.max(this.f8507b / bitmap.getWidth(), this.f8508c / bitmap.getHeight());
        float width2 = bitmap.getWidth() * fMax;
        float height2 = fMax * bitmap.getHeight();
        float f9 = (this.f8507b - width2) / 2.0f;
        float fM9457e = m9457e(height2);
        RectF rectF = new RectF(f9, fM9457e, width2 + f9, height2 + fM9457e);
        m9454c(bitmap, bitmapMo12063e);
        new Canvas(bitmapMo12063e).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
        return bitmapMo12063e;
    }

    @Override // p156R2.InterfaceC2253f
    public boolean equals(Object obj) {
        if (!(obj instanceof C1998c)) {
            return false;
        }
        C1998c c1998c = (C1998c) obj;
        return c1998c.f8507b == this.f8507b && c1998c.f8508c == this.f8508c && c1998c.f8509d == this.f8509d;
    }

    @Override // p156R2.InterfaceC2253f
    public int hashCode() {
        return (-1462327117) + (this.f8507b * 100000) + (this.f8508c * DateTimeConstants.MILLIS_PER_SECOND) + (this.f8509d.ordinal() * 10);
    }

    public String toString() {
        return "CropTransformation(width=" + this.f8507b + ", height=" + this.f8508c + ", cropType=" + this.f8509d + ")";
    }
}
