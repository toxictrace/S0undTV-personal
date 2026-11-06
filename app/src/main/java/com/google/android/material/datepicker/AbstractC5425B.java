package com.google.android.material.datepicker;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.material.datepicker.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5425B {

    /* JADX INFO: renamed from: a */
    static AtomicReference f23415a = new AtomicReference();

    /* JADX INFO: renamed from: a */
    static long m26830a(long j8) {
        Calendar calendarM26840k = m26840k();
        calendarM26840k.setTimeInMillis(j8);
        return m26832c(calendarM26840k).getTimeInMillis();
    }

    /* JADX INFO: renamed from: b */
    private static DateFormat m26831b(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(m26839j());
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        return instanceForSkeleton;
    }

    /* JADX INFO: renamed from: c */
    static Calendar m26832c(Calendar calendar) {
        Calendar calendarM26841l = m26841l(calendar);
        Calendar calendarM26840k = m26840k();
        calendarM26840k.set(calendarM26841l.get(1), calendarM26841l.get(2), calendarM26841l.get(5));
        return calendarM26840k;
    }

    /* JADX INFO: renamed from: d */
    private static java.text.DateFormat m26833d(int i8, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(i8, locale);
        dateInstance.setTimeZone(m26837h());
        return dateInstance;
    }

    /* JADX INFO: renamed from: e */
    static java.text.DateFormat m26834e(Locale locale) {
        return m26833d(0, locale);
    }

    /* JADX INFO: renamed from: f */
    static DateFormat m26835f(Locale locale) {
        return m26831b("MMMMEEEEd", locale);
    }

    /* JADX INFO: renamed from: g */
    static C5449v m26836g() {
        C5449v c5449v = (C5449v) f23415a.get();
        return c5449v == null ? C5449v.m26995c() : c5449v;
    }

    /* JADX INFO: renamed from: h */
    private static TimeZone m26837h() {
        return TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: renamed from: i */
    static Calendar m26838i() {
        Calendar calendarM26996a = m26836g().m26996a();
        calendarM26996a.set(11, 0);
        calendarM26996a.set(12, 0);
        calendarM26996a.set(13, 0);
        calendarM26996a.set(14, 0);
        calendarM26996a.setTimeZone(m26837h());
        return calendarM26996a;
    }

    /* JADX INFO: renamed from: j */
    private static android.icu.util.TimeZone m26839j() {
        return android.icu.util.TimeZone.getTimeZone("UTC");
    }

    /* JADX INFO: renamed from: k */
    static Calendar m26840k() {
        return m26841l(null);
    }

    /* JADX INFO: renamed from: l */
    static Calendar m26841l(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(m26837h());
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }

    /* JADX INFO: renamed from: m */
    static DateFormat m26842m(Locale locale) {
        return m26831b("yMMMM", locale);
    }

    /* JADX INFO: renamed from: n */
    static DateFormat m26843n(Locale locale) {
        return m26831b("yMMMMEEEEd", locale);
    }
}
