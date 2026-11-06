package p142P6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.renderscript.RSRuntimeException;
import java.security.MessageDigest;
import org.joda.time.DateTimeConstants;
import p151Q6.AbstractC2192a;
import p151Q6.AbstractC2193b;
import p156R2.InterfaceC2253f;
import p183U2.InterfaceC2531d;

/* JADX INFO: renamed from: P6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C1997b extends AbstractC1996a {

    /* JADX INFO: renamed from: b */
    private final int f8505b;

    /* JADX INFO: renamed from: c */
    private final int f8506c;

    public C1997b(int i8, int i9) {
        this.f8505b = i8;
        this.f8506c = i9;
    }

    @Override // p156R2.InterfaceC2253f
    /* JADX INFO: renamed from: b */
    public void mo9456b(MessageDigest messageDigest) {
        messageDigest.update(("jp.wasabeef.glide.transformations.BlurTransformation.1" + this.f8505b + this.f8506c).getBytes(InterfaceC2253f.f9565a));
    }

    @Override // p142P6.AbstractC1996a
    /* JADX INFO: renamed from: d */
    protected Bitmap mo9455d(Context context, InterfaceC2531d interfaceC2531d, Bitmap bitmap, int i8, int i9) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i10 = this.f8506c;
        Bitmap bitmapMo12063e = interfaceC2531d.mo12063e(width / i10, height / i10, Bitmap.Config.ARGB_8888);
        m9454c(bitmap, bitmapMo12063e);
        Canvas canvas = new Canvas(bitmapMo12063e);
        int i11 = this.f8506c;
        canvas.scale(1.0f / i11, 1.0f / i11);
        Paint paint = new Paint();
        paint.setFlags(2);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        try {
            return AbstractC2193b.m10335a(context, bitmapMo12063e, this.f8505b);
        } catch (RSRuntimeException unused) {
            return AbstractC2192a.m10334a(bitmapMo12063e, this.f8505b, true);
        }
    }

    @Override // p156R2.InterfaceC2253f
    public boolean equals(Object obj) {
        if (!(obj instanceof C1997b)) {
            return false;
        }
        C1997b c1997b = (C1997b) obj;
        return c1997b.f8505b == this.f8505b && c1997b.f8506c == this.f8506c;
    }

    @Override // p156R2.InterfaceC2253f
    public int hashCode() {
        return 737513610 + (this.f8505b * DateTimeConstants.MILLIS_PER_SECOND) + (this.f8506c * 10);
    }

    public String toString() {
        return "BlurTransformation(radius=" + this.f8505b + ", sampling=" + this.f8506c + ")";
    }
}
