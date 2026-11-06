package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Build;
import android.view.Window;
import p054G.AbstractC0577c;
import p135P.AbstractC1905j0;
import p458x4.AbstractC7778a;

/* JADX INFO: renamed from: com.google.android.material.internal.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5472c {
    /* JADX INFO: renamed from: a */
    public static void m27193a(Window window, boolean z8, Integer num, Integer num2) {
        boolean z9 = num == null || num.intValue() == 0;
        boolean z10 = num2 == null || num2.intValue() == 0;
        if (z9 || z10) {
            int iM36082b = AbstractC7778a.m36082b(window.getContext(), R.attr.colorBackground, -16777216);
            if (z9) {
                num = Integer.valueOf(iM36082b);
            }
            if (z10) {
                num2 = Integer.valueOf(iM36082b);
            }
        }
        AbstractC1905j0.m9161b(window, !z8);
        int iM27195c = m27195c(window.getContext(), z8);
        int iM27194b = m27194b(window.getContext(), z8);
        m27200h(window, iM27195c);
        m27199g(window, iM27194b);
        m27198f(window, m27196d(iM27195c, AbstractC7778a.m36088h(num.intValue())));
        m27197e(window, m27196d(iM27194b, AbstractC7778a.m36088h(num2.intValue())));
    }

    /* JADX INFO: renamed from: b */
    private static int m27194b(Context context, boolean z8) {
        if (z8 && Build.VERSION.SDK_INT < 27) {
            return AbstractC0577c.m2717p(AbstractC7778a.m36082b(context, R.attr.navigationBarColor, -16777216), 128);
        }
        if (z8) {
            return 0;
        }
        return AbstractC7778a.m36082b(context, R.attr.navigationBarColor, -16777216);
    }

    /* JADX INFO: renamed from: c */
    private static int m27195c(Context context, boolean z8) {
        if (z8) {
            return 0;
        }
        return AbstractC7778a.m36082b(context, R.attr.statusBarColor, -16777216);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m27196d(int i8, boolean z8) {
        if (AbstractC7778a.m36088h(i8)) {
            return true;
        }
        return i8 == 0 && z8;
    }

    /* JADX INFO: renamed from: e */
    public static void m27197e(Window window, boolean z8) {
        AbstractC1905j0.m9160a(window, window.getDecorView()).m9085a(z8);
    }

    /* JADX INFO: renamed from: f */
    public static void m27198f(Window window, boolean z8) {
        AbstractC1905j0.m9160a(window, window.getDecorView()).m9086b(z8);
    }

    /* JADX INFO: renamed from: g */
    public static void m27199g(Window window, int i8) {
        if (Build.VERSION.SDK_INT < 35) {
            window.setNavigationBarColor(i8);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m27200h(Window window, int i8) {
        if (Build.VERSION.SDK_INT < 35) {
            window.setStatusBarColor(i8);
        }
    }
}
