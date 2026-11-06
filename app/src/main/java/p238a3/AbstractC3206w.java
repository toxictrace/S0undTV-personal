package p238a3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.concurrent.locks.Lock;
import p174T2.InterfaceC2453x;
import p183U2.C2532e;
import p183U2.InterfaceC2531d;

/* JADX INFO: renamed from: a3.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3206w {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC2531d f13068a = new a();

    /* JADX INFO: renamed from: a */
    static InterfaceC2453x m14487a(InterfaceC2531d interfaceC2531d, Drawable drawable, int i8, int i9) {
        Bitmap bitmapM14488b;
        Drawable current = drawable.getCurrent();
        boolean z8 = false;
        if (current instanceof BitmapDrawable) {
            bitmapM14488b = ((BitmapDrawable) current).getBitmap();
        } else if (current instanceof Animatable) {
            bitmapM14488b = null;
        } else {
            bitmapM14488b = m14488b(interfaceC2531d, current, i8, i9);
            z8 = true;
        }
        if (!z8) {
            interfaceC2531d = f13068a;
        }
        return C3187g.m14389f(bitmapM14488b, interfaceC2531d);
    }

    /* JADX INFO: renamed from: b */
    private static Bitmap m14488b(InterfaceC2531d interfaceC2531d, Drawable drawable, int i8, int i9) {
        if (i8 == Integer.MIN_VALUE && drawable.getIntrinsicWidth() <= 0) {
            if (Log.isLoggable("DrawableToBitmap", 5)) {
                Log.w("DrawableToBitmap", "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width");
            }
            return null;
        }
        if (i9 == Integer.MIN_VALUE && drawable.getIntrinsicHeight() <= 0) {
            if (Log.isLoggable("DrawableToBitmap", 5)) {
                Log.w("DrawableToBitmap", "Unable to draw " + drawable + " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height");
            }
            return null;
        }
        if (drawable.getIntrinsicWidth() > 0) {
            i8 = drawable.getIntrinsicWidth();
        }
        if (drawable.getIntrinsicHeight() > 0) {
            i9 = drawable.getIntrinsicHeight();
        }
        Lock lockM14375i = AbstractC3182d0.m14375i();
        lockM14375i.lock();
        Bitmap bitmapMo12063e = interfaceC2531d.mo12063e(i8, i9, Bitmap.Config.ARGB_8888);
        try {
            Canvas canvas = new Canvas(bitmapMo12063e);
            drawable.setBounds(0, 0, i8, i9);
            drawable.draw(canvas);
            canvas.setBitmap(null);
            return bitmapMo12063e;
        } finally {
            lockM14375i.unlock();
        }
    }

    /* JADX INFO: renamed from: a3.w$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends C2532e {
        a() {
        }

        @Override // p183U2.C2532e, p183U2.InterfaceC2531d
        /* JADX INFO: renamed from: d */
        public void mo12062d(Bitmap bitmap) {
        }
    }
}
