package androidx.leanback.widget.picker;

import android.content.res.Resources;
import java.text.DateFormatSymbols;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: renamed from: androidx.leanback.widget.picker.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3755c {

    /* JADX INFO: renamed from: androidx.leanback.widget.picker.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Locale f17033a;

        /* JADX INFO: renamed from: b */
        public final String[] f17034b;

        /* JADX INFO: renamed from: c */
        public final String[] f17035c;

        a(Locale locale, Resources resources) {
            this.f17033a = locale;
            this.f17034b = DateFormatSymbols.getInstance(locale).getShortMonths();
            Calendar calendar = Calendar.getInstance(locale);
            this.f17035c = AbstractC3755c.m18709a(calendar.getMinimum(5), calendar.getMaximum(5), "%02d");
        }
    }

    /* JADX INFO: renamed from: a */
    public static String[] m18709a(int i8, int i9, String str) {
        String[] strArr = new String[(i9 - i8) + 1];
        for (int i10 = i8; i10 <= i9; i10++) {
            if (str != null) {
                strArr[i10 - i8] = String.format(str, Integer.valueOf(i10));
            } else {
                strArr[i10 - i8] = String.valueOf(i10);
            }
        }
        return strArr;
    }

    /* JADX INFO: renamed from: b */
    public static Calendar m18710b(Calendar calendar, Locale locale) {
        if (calendar == null) {
            return Calendar.getInstance(locale);
        }
        long timeInMillis = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance(locale);
        calendar2.setTimeInMillis(timeInMillis);
        return calendar2;
    }

    /* JADX INFO: renamed from: c */
    public static a m18711c(Locale locale, Resources resources) {
        return new a(locale, resources);
    }
}
