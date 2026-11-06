package com.google.android.material.datepicker;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.google.android.material.datepicker.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5449v {

    /* JADX INFO: renamed from: c */
    private static final C5449v f23567c = new C5449v(null, null);

    /* JADX INFO: renamed from: a */
    private final Long f23568a;

    /* JADX INFO: renamed from: b */
    private final TimeZone f23569b;

    private C5449v(Long l8, TimeZone timeZone) {
        this.f23568a = l8;
        this.f23569b = timeZone;
    }

    /* JADX INFO: renamed from: c */
    static C5449v m26995c() {
        return f23567c;
    }

    /* JADX INFO: renamed from: a */
    Calendar m26996a() {
        return m26997b(this.f23569b);
    }

    /* JADX INFO: renamed from: b */
    Calendar m26997b(TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l8 = this.f23568a;
        if (l8 != null) {
            calendar.setTimeInMillis(l8.longValue());
        }
        return calendar;
    }
}
