package com.google.android.gms.common.util;

import p239a4.AbstractC3259m;

/* JADX INFO: renamed from: com.google.android.gms.common.util.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4467b {
    /* JADX INFO: renamed from: a */
    public static boolean m23439a(int[] iArr, int i8) {
        if (iArr != null) {
            for (int i9 : iArr) {
                if (i9 == i8) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m23440b(Object[] objArr, Object obj) {
        int length = objArr != null ? objArr.length : 0;
        for (int i8 = 0; i8 < length; i8++) {
            if (AbstractC3259m.m14630a(objArr[i8], obj)) {
                if (i8 >= 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
