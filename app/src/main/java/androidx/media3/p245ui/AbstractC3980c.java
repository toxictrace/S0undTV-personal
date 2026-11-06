package androidx.media3.p245ui;

import android.graphics.Color;
import p010B0.AbstractC0144e0;

/* JADX INFO: renamed from: androidx.media3.ui.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3980c {
    /* JADX INFO: renamed from: a */
    public static String m20245a(String str) {
        return "." + str + ",." + str + " *";
    }

    /* JADX INFO: renamed from: b */
    public static String m20246b(int i8) {
        return AbstractC0144e0.m332G("rgba(%d,%d,%d,%.3f)", Integer.valueOf(Color.red(i8)), Integer.valueOf(Color.green(i8)), Integer.valueOf(Color.blue(i8)), Double.valueOf(((double) Color.alpha(i8)) / 255.0d));
    }
}
