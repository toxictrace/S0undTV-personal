package p408s;

import java.lang.reflect.Array;

/* JADX INFO: renamed from: s.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC7163c {
    /* JADX INFO: renamed from: a */
    static Object[] m33807a(Object[] objArr, int i8) {
        if (objArr.length < i8) {
            return (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i8);
        }
        if (objArr.length > i8) {
            objArr[i8] = null;
        }
        return objArr;
    }
}
