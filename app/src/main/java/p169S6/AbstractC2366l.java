package p169S6;

import java.util.Arrays;
import p160R6.AbstractC2288t;
import p160R6.AbstractC2289u;
import p160R6.AbstractC2291w;
import p160R6.AbstractC2293y;
import p187U6.AbstractC2565a;
import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: S6.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2366l extends AbstractC2365k {
    /* JADX INFO: renamed from: d */
    public static boolean m10981d(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        if (objArr == null || objArr2 == null || objArr.length != objArr2.length) {
            return false;
        }
        int length = objArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            Object obj = objArr[i8];
            Object obj2 = objArr2[i8];
            if (obj != obj2) {
                if (obj == null || obj2 == null) {
                    return false;
                }
                if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                    if (!m10981d((Object[]) obj, (Object[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                    if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                    if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                    if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                    if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                    if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                    if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                    if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                    if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof AbstractC2288t) && (obj2 instanceof AbstractC2288t)) {
                    if (!AbstractC2565a.m12157c(((AbstractC2288t) obj).m10705b(), ((AbstractC2288t) obj2).m10705b())) {
                        return false;
                    }
                } else if ((obj instanceof AbstractC2293y) && (obj2 instanceof AbstractC2293y)) {
                    if (!AbstractC2565a.m12155a(((AbstractC2293y) obj).m10709b(), ((AbstractC2293y) obj2).m10709b())) {
                        return false;
                    }
                } else if ((obj instanceof AbstractC2289u) && (obj2 instanceof AbstractC2289u)) {
                    if (!AbstractC2565a.m12156b(((AbstractC2289u) obj).m10706b(), ((AbstractC2289u) obj2).m10706b())) {
                        return false;
                    }
                } else if ((obj instanceof AbstractC2291w) && (obj2 instanceof AbstractC2291w)) {
                    if (!AbstractC2565a.m12158d(((AbstractC2291w) obj).m10708b(), ((AbstractC2291w) obj2).m10708b())) {
                        return false;
                    }
                } else if (!AbstractC6232n.m30999a(obj, obj2)) {
                    return false;
                }
            }
        }
        return true;
    }
}
