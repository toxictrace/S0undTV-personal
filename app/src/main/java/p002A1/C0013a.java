package p002A1;

import android.text.TextUtils;
import p086J4.AbstractC1303c;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: A1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0013a {

    /* JADX INFO: renamed from: a */
    public final int f98a;

    /* JADX INFO: renamed from: b */
    public final int f99b;

    /* JADX INFO: renamed from: c */
    public final int f100c;

    /* JADX INFO: renamed from: d */
    public final int f101d;

    /* JADX INFO: renamed from: e */
    public final int f102e;

    /* JADX INFO: renamed from: f */
    public final int f103f;

    private C0013a(int i8, int i9, int i10, int i11, int i12, int i13) {
        this.f98a = i8;
        this.f99b = i9;
        this.f100c = i10;
        this.f101d = i11;
        this.f102e = i12;
        this.f103f = i13;
    }

    /* JADX INFO: renamed from: a */
    public static C0013a m37a(String str) {
        AbstractC1315o.m5650d(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i8 = -1;
        int i9 = -1;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        for (int i13 = 0; i13 < strArrSplit.length; i13++) {
            String strM5596f = AbstractC1303c.m5596f(strArrSplit[i13].trim());
            strM5596f.getClass();
            switch (strM5596f) {
                case "end":
                    i10 = i13;
                    break;
                case "text":
                    i12 = i13;
                    break;
                case "layer":
                    i8 = i13;
                    break;
                case "start":
                    i9 = i13;
                    break;
                case "style":
                    i11 = i13;
                    break;
            }
        }
        if (i9 == -1 || i10 == -1 || i12 == -1) {
            return null;
        }
        return new C0013a(i8, i9, i10, i11, i12, strArrSplit.length);
    }
}
