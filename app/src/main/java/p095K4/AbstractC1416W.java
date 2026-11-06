package p095K4;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: K4.W */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1416W {
    /* JADX INFO: renamed from: a */
    static Object[] m6531a(Object[] objArr, int i8, int i9, Object[] objArr2) {
        return Arrays.copyOfRange(objArr, i8, i9, objArr2.getClass());
    }

    /* JADX INFO: renamed from: b */
    static Object[] m6532b(Object[] objArr, int i8) {
        if (objArr.length != 0) {
            objArr = Arrays.copyOf(objArr, 0);
        }
        return Arrays.copyOf(objArr, i8);
    }

    /* JADX INFO: renamed from: c */
    static Map m6533c(int i8) {
        return C1439k.m6653w(i8);
    }

    /* JADX INFO: renamed from: d */
    static Map m6534d() {
        return C1439k.m6652r();
    }
}
