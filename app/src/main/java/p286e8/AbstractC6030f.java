package p286e8;

import p276d8.AbstractC5914b;
import p276d8.C5910Y;
import p276d8.C5920e;
import p276d8.C5926h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: e8.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6030f {
    /* JADX INFO: renamed from: a */
    public static final long m30450a(C5910Y c5910y, C5926h c5926h, int i8, int i9, long j8, long j9) {
        AbstractC6232n.m31003e(c5910y, "<this>");
        C5926h c5926h2 = c5926h;
        AbstractC6232n.m31003e(c5926h2, "bytes");
        int i10 = i8;
        long j10 = i9;
        AbstractC5914b.m29671b(c5926h2.size(), i10, j10);
        if (c5910y.f26391p) {
            throw new IllegalStateException("closed");
        }
        long jMax = j8;
        while (true) {
            long jM30413b = AbstractC6025a.m30413b(c5910y.f26390o, c5926h2, jMax, j9, i10, i9);
            if (jM30413b != -1) {
                return jM30413b;
            }
            long size = (c5910y.f26390o.size() - j10) + 1;
            if (size >= j9) {
                return -1L;
            }
            long j11 = jMax;
            if (!m30452c(c5910y.f26390o, c5926h, i8, i9, j11, j9) || c5910y.f26389n.mo6870p(c5910y.f26390o, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(j11, size);
            c5926h2 = c5926h;
            i10 = i8;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m30451b(C5910Y c5910y, C5926h c5926h, int i8, int i9, long j8, long j9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i8 = 0;
        }
        int i11 = i8;
        if ((i10 & 4) != 0) {
            i9 = c5926h.size();
        }
        return m30450a(c5910y, c5926h, i11, i9, j8, (i10 & 16) != 0 ? Long.MAX_VALUE : j9);
    }

    /* JADX INFO: renamed from: c */
    private static final boolean m30452c(C5920e c5920e, C5926h c5926h, int i8, int i9, long j8, long j9) {
        if (c5920e.size() < j9) {
            return true;
        }
        int iMax = (int) Math.max(1L, (c5920e.size() - j9) + 1);
        int iMin = ((int) Math.min(i9, (c5920e.size() - j8) + 1)) - 1;
        if (iMax > iMin) {
            return false;
        }
        int i10 = iMin;
        while (true) {
            C5920e c5920e2 = c5920e;
            C5926h c5926h2 = c5926h;
            int i11 = i8;
            if (c5920e2.m29751n0(c5920e.size() - ((long) i10), c5926h2, i11, i10)) {
                return true;
            }
            if (i10 == iMax) {
                return false;
            }
            i10--;
            c5920e = c5920e2;
            c5926h = c5926h2;
            i8 = i11;
        }
    }
}
