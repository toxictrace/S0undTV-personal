package p121N3;

/* JADX INFO: renamed from: N3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1749b {
    /* JADX INFO: renamed from: a */
    public static Object m8352a(int i8, Object obj, InterfaceC1748a interfaceC1748a, InterfaceC1750c interfaceC1750c) {
        Object objApply;
        if (i8 < 1) {
            return interfaceC1748a.apply(obj);
        }
        do {
            objApply = interfaceC1748a.apply(obj);
            obj = interfaceC1750c.mo8353a(obj, objApply);
            if (obj == null) {
                break;
            }
            i8--;
        } while (i8 >= 1);
        return objApply;
    }
}
