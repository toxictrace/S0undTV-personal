package p443v7;

import p379o7.AbstractC6817n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: v7.H */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC7618H {
    /* JADX INFO: renamed from: a */
    public static final int m35193a(String str, int i8, int i9, int i10) {
        return (int) AbstractC7616F.m35185c(str, i8, i9, i10);
    }

    /* JADX INFO: renamed from: b */
    public static final long m35194b(String str, long j8, long j9, long j10) {
        String strM35186d = AbstractC7616F.m35186d(str);
        if (strM35186d == null) {
            return j8;
        }
        Long lU = AbstractC6817n.m32618u(strM35186d);
        if (lU == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + strM35186d + '\'').toString());
        }
        long jLongValue = lU.longValue();
        if (j9 <= jLongValue && jLongValue <= j10) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j9 + ".." + j10 + ", but is '" + jLongValue + '\'').toString());
    }

    /* JADX INFO: renamed from: c */
    public static final String m35195c(String str, String str2) {
        String strM35186d = AbstractC7616F.m35186d(str);
        return strM35186d == null ? str2 : strM35186d;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m35196d(String str, boolean z8) {
        String strM35186d = AbstractC7616F.m35186d(str);
        return strM35186d != null ? Boolean.parseBoolean(strM35186d) : z8;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m35197e(String str, int i8, int i9, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i9 = 1;
        }
        if ((i11 & 8) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        return AbstractC7616F.m35184b(str, i8, i9, i10);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ long m35198f(String str, long j8, long j9, long j10, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            j9 = 1;
        }
        long j11 = j9;
        if ((i8 & 8) != 0) {
            j10 = Long.MAX_VALUE;
        }
        return AbstractC7616F.m35185c(str, j8, j11, j10);
    }
}
