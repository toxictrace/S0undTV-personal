package p238a3;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C4420d;
import p156R2.InterfaceC2260m;
import p174T2.InterfaceC2453x;
import p183U2.InterfaceC2531d;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: a3.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3189h implements InterfaceC2260m {
    @Override // p156R2.InterfaceC2260m
    /* JADX INFO: renamed from: a */
    public final InterfaceC2453x mo9453a(Context context, InterfaceC2453x interfaceC2453x, int i8, int i9) {
        if (!AbstractC6726l.m32324u(i8, i9)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i8 + " or height: " + i9 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        InterfaceC2531d interfaceC2531dM23177g = ComponentCallbacks2C4420d.m23165d(context).m23177g();
        Bitmap bitmap = (Bitmap) interfaceC2453x.get();
        if (i8 == Integer.MIN_VALUE) {
            i8 = bitmap.getWidth();
        }
        if (i9 == Integer.MIN_VALUE) {
            i9 = bitmap.getHeight();
        }
        Bitmap bitmapMo14393c = mo14393c(interfaceC2531dM23177g, bitmap, i8, i9);
        return bitmap.equals(bitmapMo14393c) ? interfaceC2453x : C3187g.m14389f(bitmapMo14393c, interfaceC2531dM23177g);
    }

    /* JADX INFO: renamed from: c */
    protected abstract Bitmap mo14393c(InterfaceC2531d interfaceC2531d, Bitmap bitmap, int i8, int i9);
}
