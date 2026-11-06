package p183U2;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: U2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2532e implements InterfaceC2531d {
    @Override // p183U2.InterfaceC2531d
    /* JADX INFO: renamed from: d */
    public void mo12062d(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // p183U2.InterfaceC2531d
    /* JADX INFO: renamed from: e */
    public Bitmap mo12063e(int i8, int i9, Bitmap.Config config) {
        return Bitmap.createBitmap(i8, i9, config);
    }

    @Override // p183U2.InterfaceC2531d
    /* JADX INFO: renamed from: f */
    public Bitmap mo12064f(int i8, int i9, Bitmap.Config config) {
        return mo12063e(i8, i9, config);
    }

    @Override // p183U2.InterfaceC2531d
    /* JADX INFO: renamed from: b */
    public void mo12060b() {
    }

    @Override // p183U2.InterfaceC2531d
    /* JADX INFO: renamed from: a */
    public void mo12059a(int i8) {
    }

    @Override // p183U2.InterfaceC2531d
    /* JADX INFO: renamed from: c */
    public void mo12061c(float f9) {
    }
}
