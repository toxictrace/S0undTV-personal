package p286e8;

import p276d8.C5915b0;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: e8.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6031g {
    /* JADX INFO: renamed from: a */
    public static final int m30453a(int[] iArr, int i8, int i9, int i10) {
        AbstractC6232n.m31003e(iArr, "<this>");
        int i11 = i10 - 1;
        while (i9 <= i11) {
            int i12 = (i9 + i11) >>> 1;
            int i13 = iArr[i12];
            if (i13 < i8) {
                i9 = i12 + 1;
            } else {
                if (i13 <= i8) {
                    return i12;
                }
                i11 = i12 - 1;
            }
        }
        return (-i9) - 1;
    }

    /* JADX INFO: renamed from: b */
    public static final int m30454b(C5915b0 c5915b0, int i8) {
        AbstractC6232n.m31003e(c5915b0, "<this>");
        int iM30453a = m30453a(c5915b0.m29685Q(), i8 + 1, 0, c5915b0.m29686R().length);
        return iM30453a >= 0 ? iM30453a : ~iM30453a;
    }
}
