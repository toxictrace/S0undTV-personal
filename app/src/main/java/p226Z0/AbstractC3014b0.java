package p226Z0;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p010B0.C0118I;
import p095K4.AbstractC1451w;
import p131O4.C1796f;
import p346l1.C6568a;
import p392q1.C6945a;
import p463y0.C7847E;

/* JADX INFO: renamed from: Z0.b0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3014b0 {

    /* JADX INFO: renamed from: a */
    private static final C1796f f12580a = C1796f.m8538h(0, 2, 1);

    /* JADX INFO: renamed from: b */
    private static final C1796f f12581b = C1796f.m8539i(0, 2, 1, 3, 4);

    /* JADX INFO: renamed from: c */
    private static final C1796f f12582c = C1796f.m8540j(0, 2, 1, 5, 3, 4);

    /* JADX INFO: renamed from: d */
    private static final C1796f f12583d = C1796f.m8541k(0, 2, 1, 6, 5, 3, 4);

    /* JADX INFO: renamed from: e */
    private static final C1796f f12584e = C1796f.m8541k(0, 2, 1, 7, 5, 6, 3, 4);

    /* JADX INFO: renamed from: a */
    public static C1796f m13892a(int i8) {
        if (i8 == 3) {
            return f12580a;
        }
        if (i8 == 5) {
            return f12581b;
        }
        if (i8 == 6) {
            return f12582c;
        }
        if (i8 == 7) {
            return f12583d;
        }
        if (i8 != 8) {
            return null;
        }
        return f12584e;
    }

    /* JADX INFO: renamed from: b */
    public static C7847E m13893b(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < list.size(); i8++) {
            String str = (String) list.get(i8);
            String[] strArrM431t1 = AbstractC0144e0.m431t1(str, "=");
            if (strArrM431t1.length != 2) {
                AbstractC0172u.m613h("VorbisUtil", "Failed to parse Vorbis comment: " + str);
            } else if (strArrM431t1[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(C6568a.m32034d(new C0118I(Base64.decode(strArrM431t1[1], 0))));
                } catch (RuntimeException e9) {
                    AbstractC0172u.m614i("VorbisUtil", "Failed to parse vorbis picture", e9);
                }
            } else {
                arrayList.add(new C6945a(strArrM431t1[0], strArrM431t1[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new C7847E(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC1451w m13894c(byte[] bArr) {
        C0118I c0118i = new C0118I(bArr);
        c0118i.m180j0(1);
        int i8 = 0;
        while (c0118i.m167b() > 0 && c0118i.m186t() == 255) {
            i8 += 255;
            c0118i.m180j0(1);
        }
        int iM159T = i8 + c0118i.m159T();
        int i9 = 0;
        while (c0118i.m167b() > 0 && c0118i.m186t() == 255) {
            i9 += 255;
            c0118i.m180j0(1);
        }
        int iM159T2 = i9 + c0118i.m159T();
        byte[] bArr2 = new byte[iM159T];
        int iM177h = c0118i.m177h();
        System.arraycopy(bArr, iM177h, bArr2, 0, iM159T);
        int i10 = iM177h + iM159T + iM159T2;
        int length = bArr.length - i10;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, i10, bArr3, 0, length);
        return AbstractC1451w.m6717D(bArr2, bArr3);
    }
}
