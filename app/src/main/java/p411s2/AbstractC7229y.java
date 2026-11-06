package p411s2;

import android.net.NetworkRequest;
import android.os.Build;
import java.util.ArrayList;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: s2.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7229y {

    /* JADX INFO: renamed from: a */
    private static final int[] f31378a = {13, 15, 14};

    /* JADX INFO: renamed from: b */
    public static final int[] m34023b(NetworkRequest networkRequest) {
        AbstractC6232n.m31003e(networkRequest, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            return C7227w.f31374a.m34017a(networkRequest);
        }
        int[] iArr = {17, 5, 2, 10, 29, 19, 3, 32, 7, 4, 12, 36, 23, 0, 33, 20, 11, 13, 18, 21, 15, 35, 34, 8, 1, 25, 14, 16, 6, 9};
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < 30; i8++) {
            int i9 = iArr[i8];
            if (C7224t.f31373a.m34013c(networkRequest, i9)) {
                arrayList.add(Integer.valueOf(i9));
            }
        }
        return AbstractC2370p.m11088j0(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public static final int[] m34024c(NetworkRequest networkRequest) {
        AbstractC6232n.m31003e(networkRequest, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            return C7227w.f31374a.m34018b(networkRequest);
        }
        int[] iArr = {2, 0, 3, 6, 10, 9, 8, 4, 1, 5};
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < 10; i8++) {
            int i9 = iArr[i8];
            if (C7224t.f31373a.m34014d(networkRequest, i9)) {
                arrayList.add(Integer.valueOf(i9));
            }
        }
        return AbstractC2370p.m11088j0(arrayList);
    }
}
