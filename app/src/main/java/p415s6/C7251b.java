package p415s6;

import android.graphics.Bitmap;
import p204W5.C2698b;

/* JADX INFO: renamed from: s6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7251b {
    /* JADX INFO: renamed from: a */
    public Bitmap m34040a(C2698b c2698b) {
        int iM12706p = c2698b.m12706p();
        int iM12703j = c2698b.m12703j();
        int[] iArr = new int[iM12706p * iM12703j];
        for (int i8 = 0; i8 < iM12703j; i8++) {
            int i9 = i8 * iM12706p;
            for (int i10 = 0; i10 < iM12706p; i10++) {
                iArr[i9 + i10] = c2698b.m12700g(i10, i8) ? -16777216 : -1;
            }
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM12706p, iM12703j, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.setPixels(iArr, 0, iM12706p, 0, 0, iM12706p, iM12703j);
        return bitmapCreateBitmap;
    }
}
