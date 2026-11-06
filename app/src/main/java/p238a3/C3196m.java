package p238a3;

import android.graphics.Bitmap;
import java.security.MessageDigest;
import p156R2.InterfaceC2253f;
import p183U2.InterfaceC2531d;

/* JADX INFO: renamed from: a3.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3196m extends AbstractC3189h {

    /* JADX INFO: renamed from: b */
    private static final byte[] f13034b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(InterfaceC2253f.f9565a);

    @Override // p156R2.InterfaceC2253f
    /* JADX INFO: renamed from: b */
    public void mo9456b(MessageDigest messageDigest) {
        messageDigest.update(f13034b);
    }

    @Override // p238a3.AbstractC3189h
    /* JADX INFO: renamed from: c */
    protected Bitmap mo14393c(InterfaceC2531d interfaceC2531d, Bitmap bitmap, int i8, int i9) {
        return AbstractC3182d0.m14369c(interfaceC2531d, bitmap, i8, i9);
    }

    @Override // p156R2.InterfaceC2253f
    public boolean equals(Object obj) {
        return obj instanceof C3196m;
    }

    @Override // p156R2.InterfaceC2253f
    public int hashCode() {
        return -670243078;
    }
}
