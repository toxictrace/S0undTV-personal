package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Build;
import android.text.format.DateUtils;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import p395q4.AbstractC6958h;

/* JADX INFO: renamed from: com.google.android.material.datepicker.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5433f {
    /* JADX INFO: renamed from: a */
    static String m26880a(Context context, long j8, boolean z8, boolean z9, boolean z10) {
        String strM26883d = m26883d(j8);
        if (z8) {
            strM26883d = String.format(context.getString(AbstractC6958h.f30248v), strM26883d);
        }
        if (z9) {
            return String.format(context.getString(AbstractC6958h.f30247u), strM26883d);
        }
        return z10 ? String.format(context.getString(AbstractC6958h.f30240n), strM26883d) : strM26883d;
    }

    /* JADX INFO: renamed from: b */
    static String m26881b(long j8) {
        return m26882c(j8, Locale.getDefault());
    }

    /* JADX INFO: renamed from: c */
    static String m26882c(long j8, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? AbstractC5425B.m26835f(locale).format(new Date(j8)) : AbstractC5425B.m26834e(locale).format(new Date(j8));
    }

    /* JADX INFO: renamed from: d */
    static String m26883d(long j8) {
        return m26888i(j8) ? m26881b(j8) : m26886g(j8);
    }

    /* JADX INFO: renamed from: e */
    static String m26884e(Context context, int i8) {
        return AbstractC5425B.m26838i().get(1) == i8 ? String.format(context.getString(AbstractC6958h.f30241o), Integer.valueOf(i8)) : String.format(context.getString(AbstractC6958h.f30242p), Integer.valueOf(i8));
    }

    /* JADX INFO: renamed from: f */
    static String m26885f(long j8) {
        return Build.VERSION.SDK_INT >= 24 ? AbstractC5425B.m26842m(Locale.getDefault()).format(new Date(j8)) : DateUtils.formatDateTime(null, j8, 8228);
    }

    /* JADX INFO: renamed from: g */
    static String m26886g(long j8) {
        return m26887h(j8, Locale.getDefault());
    }

    /* JADX INFO: renamed from: h */
    static String m26887h(long j8, Locale locale) {
        return Build.VERSION.SDK_INT >= 24 ? AbstractC5425B.m26843n(locale).format(new Date(j8)) : AbstractC5425B.m26834e(locale).format(new Date(j8));
    }

    /* JADX INFO: renamed from: i */
    private static boolean m26888i(long j8) {
        Calendar calendarM26838i = AbstractC5425B.m26838i();
        Calendar calendarM26840k = AbstractC5425B.m26840k();
        calendarM26840k.setTimeInMillis(j8);
        return calendarM26838i.get(1) == calendarM26840k.get(1);
    }
}
