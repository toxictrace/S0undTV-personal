package p419t1;

import p010B0.C0118I;
import p373o1.C6764c;
import p463y0.C7847E;

/* JADX INFO: renamed from: t1.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7323v {
    /* JADX INFO: renamed from: a */
    private static int m34514a(int i8, C0118I c0118i, int i9) {
        if (i8 == 12) {
            return 240;
        }
        if (i8 == 13) {
            return 120;
        }
        if (i8 == 21 && c0118i.m167b() >= 8 && c0118i.m177h() + 8 <= i9) {
            int iM142C = c0118i.m142C();
            int iM142C2 = c0118i.m142C();
            if (iM142C >= 12 && iM142C2 == 1936877170) {
                return c0118i.m160U();
            }
        }
        return -2147483647;
    }

    /* JADX INFO: renamed from: b */
    public static C7847E m34515b(C0118I c0118i, int i8) {
        c0118i.m180j0(12);
        while (c0118i.m177h() < i8) {
            int iM177h = c0118i.m177h();
            int iM142C = c0118i.m142C();
            if (c0118i.m142C() == 1935766900) {
                if (iM142C < 16) {
                    return null;
                }
                c0118i.m180j0(4);
                int i9 = -1;
                int i10 = 0;
                for (int i11 = 0; i11 < 2; i11++) {
                    int iM159T = c0118i.m159T();
                    int iM159T2 = c0118i.m159T();
                    if (iM159T == 0) {
                        i9 = iM159T2;
                    } else if (iM159T == 1) {
                        i10 = iM159T2;
                    }
                }
                int iM34514a = m34514a(i9, c0118i, i8);
                if (iM34514a == -2147483647) {
                    return null;
                }
                return new C7847E(new C6764c(iM34514a, i10));
            }
            c0118i.m179i0(iM177h + iM142C);
        }
        return null;
    }
}
