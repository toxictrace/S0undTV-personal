package com.google.android.gms.common.util;

import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: com.google.android.gms.common.util.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4483r {
    /* JADX INFO: renamed from: a */
    public static int m23474a(int i8) {
        if (i8 == -1) {
            return -1;
        }
        return i8 / DateTimeConstants.MILLIS_PER_SECOND;
    }
}
