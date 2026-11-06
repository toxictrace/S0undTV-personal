package p226Z0;

import java.io.EOFException;
import org.joda.time.DateTimeConstants;
import p463y0.C7849G;

/* JADX INFO: renamed from: Z0.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3035v {
    /* JADX INFO: renamed from: a */
    public static void m14005a(boolean z8, String str) throws C7849G {
        if (!z8) {
            throw C7849G.m36770a(str, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m14006b(int i8) {
        if (i8 == 20) {
            return 63750;
        }
        if (i8 == 30) {
            return 2250000;
        }
        switch (i8) {
            case 5:
                return 80000;
            case 6:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                return 40000;
            case DateTimeConstants.OCTOBER /* 10 */:
                return 100000;
            case DateTimeConstants.NOVEMBER /* 11 */:
                return 16000;
            case DateTimeConstants.DECEMBER /* 12 */:
                return 7000;
            default:
                switch (i8) {
                    case 14:
                        return 3062500;
                    case 15:
                        return 8000;
                    case 16:
                        return 256000;
                    case 17:
                        return 336000;
                    case 18:
                        return 768000;
                    default:
                        return -2147483647;
                }
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m14007c(InterfaceC3033t interfaceC3033t, byte[] bArr, int i8, int i9, boolean z8) throws EOFException {
        try {
            return interfaceC3033t.mo13829e(bArr, i8, i9, z8);
        } catch (EOFException e9) {
            if (z8) {
                return false;
            }
            throw e9;
        }
    }

    /* JADX INFO: renamed from: d */
    public static int m14008d(InterfaceC3033t interfaceC3033t, byte[] bArr, int i8, int i9) {
        int i10 = 0;
        while (i10 < i9) {
            int iMo13832h = interfaceC3033t.mo13832h(bArr, i8 + i10, i9 - i10);
            if (iMo13832h == -1) {
                break;
            }
            i10 += iMo13832h;
        }
        return i10;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m14009e(InterfaceC3033t interfaceC3033t, byte[] bArr, int i8, int i9) {
        try {
            interfaceC3033t.readFully(bArr, i8, i9);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m14010f(InterfaceC3033t interfaceC3033t, int i8) {
        try {
            interfaceC3033t.mo13834k(i8);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
