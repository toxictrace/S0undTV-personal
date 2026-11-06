package p305g7;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: g7.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6225g {

    /* JADX INFO: renamed from: a */
    private static final Object[] f27873a = new Object[0];

    /* JADX INFO: renamed from: a */
    public static final Object[] m30994a(Collection collection) {
        AbstractC6232n.m31003e(collection, "collection");
        int size = collection.size();
        if (size == 0) {
            return f27873a;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return f27873a;
        }
        Object[] objArrCopyOf = new Object[size];
        int i8 = 0;
        while (true) {
            int i9 = i8 + 1;
            objArrCopyOf[i8] = it.next();
            if (i9 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i10 = ((i9 * 3) + 1) >>> 1;
                if (i10 <= i9) {
                    i10 = 2147483645;
                    if (i9 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i10);
                AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
            } else if (!it.hasNext()) {
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i9);
                AbstractC6232n.m31002d(objArrCopyOf2, "copyOf(...)");
                return objArrCopyOf2;
            }
            i8 = i9;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Object[] m30995b(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        AbstractC6232n.m31003e(collection, "collection");
        objArr.getClass();
        int size = collection.size();
        int i8 = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArrCopyOf = objArr;
                } else {
                    Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    AbstractC6232n.m31001c(objNewInstance, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                    objArrCopyOf = (Object[]) objNewInstance;
                }
                while (true) {
                    int i9 = i8 + 1;
                    objArrCopyOf[i8] = it.next();
                    if (i9 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i10 = ((i9 * 3) + 1) >>> 1;
                        if (i10 <= i9) {
                            i10 = 2147483645;
                            if (i9 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i10);
                        AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
                    } else if (!it.hasNext()) {
                        if (objArrCopyOf == objArr) {
                            objArr[i9] = null;
                            return objArr;
                        }
                        Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, i9);
                        AbstractC6232n.m31002d(objArrCopyOf2, "copyOf(...)");
                        return objArrCopyOf2;
                    }
                    i8 = i9;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }
}
