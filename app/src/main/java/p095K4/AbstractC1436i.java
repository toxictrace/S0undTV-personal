package p095K4;

import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: K4.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1436i {
    /* JADX INFO: renamed from: a */
    static void m6616a(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    /* JADX INFO: renamed from: b */
    static int m6617b(int i8, String str) {
        if (i8 >= 0) {
            return i8;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i8);
    }

    /* JADX INFO: renamed from: c */
    static void m6618c(int i8, String str) {
        if (i8 > 0) {
            return;
        }
        throw new IllegalArgumentException(str + " must be positive but was: " + i8);
    }

    /* JADX INFO: renamed from: d */
    static void m6619d(boolean z8) {
        AbstractC1315o.m5668v(z8, "no calls to next() since the last call to remove()");
    }
}
