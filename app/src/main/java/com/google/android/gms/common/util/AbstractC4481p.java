package com.google.android.gms.common.util;

import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.android.gms.common.util.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4481p {

    /* JADX INFO: renamed from: a */
    private static final Pattern f20890a = Pattern.compile("\\$\\{(.*?)\\}");

    /* JADX INFO: renamed from: a */
    public static boolean m23471a(String str) {
        return str == null || str.trim().isEmpty();
    }
}
