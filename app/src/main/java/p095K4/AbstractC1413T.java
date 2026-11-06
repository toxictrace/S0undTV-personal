package p095K4;

/* JADX INFO: renamed from: K4.T */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1413T {
    /* JADX INFO: renamed from: a */
    static Object m6497a(Object obj, int i8) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i8);
    }

    /* JADX INFO: renamed from: b */
    static Object[] m6498b(Object... objArr) {
        m6499c(objArr, objArr.length);
        return objArr;
    }

    /* JADX INFO: renamed from: c */
    static Object[] m6499c(Object[] objArr, int i8) {
        for (int i9 = 0; i9 < i8; i9++) {
            m6497a(objArr[i9], i9);
        }
        return objArr;
    }

    /* JADX INFO: renamed from: d */
    public static Object[] m6500d(Object[] objArr, int i8) {
        return AbstractC1416W.m6532b(objArr, i8);
    }
}
