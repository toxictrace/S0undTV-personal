package p408s;

import p305g7.AbstractC6232n;
import p417t.AbstractC7295a;

/* JADX INFO: renamed from: s.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7178r {

    /* JADX INFO: renamed from: a */
    private static final Object f31243a = new Object();

    /* JADX INFO: renamed from: c */
    public static final Object m33891c(C7177q c7177q, int i8) {
        Object obj;
        AbstractC6232n.m31003e(c7177q, "<this>");
        int iM34299a = AbstractC7295a.m34299a(c7177q.f31240o, c7177q.f31242q, i8);
        if (iM34299a < 0 || (obj = c7177q.f31241p[iM34299a]) == f31243a) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: d */
    public static final Object m33892d(C7177q c7177q, int i8, Object obj) {
        Object obj2;
        AbstractC6232n.m31003e(c7177q, "<this>");
        int iM34299a = AbstractC7295a.m34299a(c7177q.f31240o, c7177q.f31242q, i8);
        return (iM34299a < 0 || (obj2 = c7177q.f31241p[iM34299a]) == f31243a) ? obj : obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m33893e(C7177q c7177q) {
        int i8 = c7177q.f31242q;
        int[] iArr = c7177q.f31240o;
        Object[] objArr = c7177q.f31241p;
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            Object obj = objArr[i10];
            if (obj != f31243a) {
                if (i10 != i9) {
                    iArr[i9] = iArr[i10];
                    objArr[i9] = obj;
                    objArr[i10] = null;
                }
                i9++;
            }
        }
        c7177q.f31239n = false;
        c7177q.f31242q = i9;
    }
}
