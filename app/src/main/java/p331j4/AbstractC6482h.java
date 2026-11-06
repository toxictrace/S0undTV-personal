package p331j4;

/* JADX INFO: renamed from: j4.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6482h {
    /* JADX INFO: renamed from: a */
    public static Object m31774a(Class cls, String str, AbstractC6481g... abstractC6481gArr) {
        return m31775b(cls, "isIsolated", null, false, abstractC6481gArr);
    }

    /* JADX INFO: renamed from: b */
    private static Object m31775b(Class cls, String str, Object obj, boolean z8, AbstractC6481g... abstractC6481gArr) {
        int length = abstractC6481gArr.length;
        Class<?>[] clsArr = new Class[length];
        Object[] objArr = new Object[length];
        Object obj2 = null;
        if (abstractC6481gArr.length <= 0) {
            return cls.getDeclaredMethod(str, clsArr).invoke(null, objArr);
        }
        AbstractC6481g abstractC6481g = abstractC6481gArr[0];
        obj2.getClass();
        throw null;
    }
}
