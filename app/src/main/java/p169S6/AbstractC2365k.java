package p169S6;

import java.lang.reflect.Array;
import java.util.Arrays;
import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: S6.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2365k {
    /* JADX INFO: renamed from: a */
    public static final Object[] m10978a(Object[] objArr, int i8) {
        AbstractC6232n.m31003e(objArr, "reference");
        Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i8);
        AbstractC6232n.m31001c(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
        return (Object[]) objNewInstance;
    }

    /* JADX INFO: renamed from: b */
    public static int m10979b(Object[] objArr) {
        return Arrays.deepHashCode(objArr);
    }

    /* JADX INFO: renamed from: c */
    public static final void m10980c(int i8, int i9) {
        if (i8 <= i9) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i8 + ") is greater than size (" + i9 + ").");
    }
}
