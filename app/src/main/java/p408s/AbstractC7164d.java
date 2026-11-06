package p408s;

import java.util.ConcurrentModificationException;
import p305g7.AbstractC6232n;
import p417t.AbstractC7295a;

/* JADX INFO: renamed from: s.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7164d {
    /* JADX INFO: renamed from: a */
    public static final void m33808a(C7162b c7162b, int i8) {
        AbstractC6232n.m31003e(c7162b, "<this>");
        c7162b.m33804o(new int[i8]);
        c7162b.m33803n(new Object[i8]);
    }

    /* JADX INFO: renamed from: b */
    public static final int m33809b(C7162b c7162b, int i8) {
        AbstractC6232n.m31003e(c7162b, "<this>");
        try {
            return AbstractC7295a.m34299a(c7162b.m33799e(), c7162b.m33801l(), i8);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m33810c(C7162b c7162b, Object obj, int i8) {
        AbstractC6232n.m31003e(c7162b, "<this>");
        int iM33801l = c7162b.m33801l();
        if (iM33801l == 0) {
            return -1;
        }
        int iM33809b = m33809b(c7162b, i8);
        if (iM33809b < 0 || AbstractC6232n.m30999a(obj, c7162b.m33798d()[iM33809b])) {
            return iM33809b;
        }
        int i9 = iM33809b + 1;
        while (i9 < iM33801l && c7162b.m33799e()[i9] == i8) {
            if (AbstractC6232n.m30999a(obj, c7162b.m33798d()[i9])) {
                return i9;
            }
            i9++;
        }
        for (int i10 = iM33809b - 1; i10 >= 0 && c7162b.m33799e()[i10] == i8; i10--) {
            if (AbstractC6232n.m30999a(obj, c7162b.m33798d()[i10])) {
                return i10;
            }
        }
        return ~i9;
    }

    /* JADX INFO: renamed from: d */
    public static final int m33811d(C7162b c7162b) {
        AbstractC6232n.m31003e(c7162b, "<this>");
        return m33810c(c7162b, null, 0);
    }
}
