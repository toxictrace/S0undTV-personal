package p019C0;

import p010B0.C0118I;

/* JADX INFO: renamed from: C0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0228a {

    /* JADX INFO: renamed from: a */
    public final int f742a;

    /* JADX INFO: renamed from: b */
    public final int f743b;

    /* JADX INFO: renamed from: c */
    public final String f744c;

    private C0228a(int i8, int i9, String str) {
        this.f742a = i8;
        this.f743b = i9;
        this.f744c = str;
    }

    /* JADX INFO: renamed from: a */
    public static C0228a m859a(C0118I c0118i) {
        String str;
        c0118i.m180j0(2);
        int iM159T = c0118i.m159T();
        int i8 = iM159T >> 1;
        int iM159T2 = ((c0118i.m159T() >> 3) & 31) | ((iM159T & 1) << 5);
        if (i8 == 4 || i8 == 5 || i8 == 7 || i8 == 8) {
            str = "dvhe";
        } else if (i8 == 9) {
            str = "dvav";
        } else {
            if (i8 != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i8 < 10 ? ".0" : ".");
        sb.append(i8);
        sb.append(iM159T2 < 10 ? ".0" : ".");
        sb.append(iM159T2);
        return new C0228a(i8, iM159T2, sb.toString());
    }
}
