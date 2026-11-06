package org.joda.time.chrono;

import org.joda.time.Chronology;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract class BasicFixedMonthChronology extends BasicChronology {
    static final long MILLIS_PER_MONTH = 2592000000L;
    static final long MILLIS_PER_YEAR = 31557600000L;
    static final int MONTH_LENGTH = 30;
    private static final long serialVersionUID = 261387371998L;

    BasicFixedMonthChronology(Chronology chronology, Object obj, int i8) {
        super(chronology, obj, i8);
    }

    @Override // org.joda.time.chrono.BasicChronology
    long getAverageMillisPerMonth() {
        return MILLIS_PER_MONTH;
    }

    @Override // org.joda.time.chrono.BasicChronology
    long getAverageMillisPerYear() {
        return MILLIS_PER_YEAR;
    }

    @Override // org.joda.time.chrono.BasicChronology
    long getAverageMillisPerYearDividedByTwo() {
        return 15778800000L;
    }

    @Override // org.joda.time.chrono.BasicChronology
    int getDayOfMonth(long j8) {
        return ((getDayOfYear(j8) - 1) % MONTH_LENGTH) + 1;
    }

    @Override // org.joda.time.chrono.BasicChronology
    int getDaysInMonthMax() {
        return MONTH_LENGTH;
    }

    @Override // org.joda.time.chrono.BasicChronology
    int getDaysInYearMonth(int i8, int i9) {
        if (i9 != 13) {
            return MONTH_LENGTH;
        }
        return isLeapYear(i8) ? 6 : 5;
    }

    @Override // org.joda.time.chrono.BasicChronology
    int getMaxMonth() {
        return 13;
    }

    @Override // org.joda.time.chrono.BasicChronology
    int getMonthOfYear(long j8) {
        return ((getDayOfYear(j8) - 1) / MONTH_LENGTH) + 1;
    }

    @Override // org.joda.time.chrono.BasicChronology
    long getTotalMillisByYearMonth(int i8, int i9) {
        return ((long) (i9 - 1)) * MILLIS_PER_MONTH;
    }

    @Override // org.joda.time.chrono.BasicChronology
    long getYearDifference(long j8, long j9) {
        int year = getYear(j8);
        int year2 = getYear(j9);
        long yearMillis = j8 - getYearMillis(year);
        int i8 = year - year2;
        if (yearMillis < j9 - getYearMillis(year2)) {
            i8--;
        }
        return i8;
    }

    @Override // org.joda.time.chrono.BasicChronology
    boolean isLeapYear(int i8) {
        return (i8 & 3) == 3;
    }

    @Override // org.joda.time.chrono.BasicChronology
    long setYear(long j8, int i8) {
        int dayOfYear = getDayOfYear(j8, getYear(j8));
        int millisOfDay = getMillisOfDay(j8);
        if (dayOfYear > 365 && !isLeapYear(i8)) {
            dayOfYear--;
        }
        return getYearMonthDayMillis(i8, 1, dayOfYear) + ((long) millisOfDay);
    }

    @Override // org.joda.time.chrono.BasicChronology
    int getDaysInMonthMax(int i8) {
        if (i8 != 13) {
            return MONTH_LENGTH;
        }
        return 6;
    }

    @Override // org.joda.time.chrono.BasicChronology
    int getMonthOfYear(long j8, int i8) {
        return ((int) ((j8 - getYearMillis(i8)) / MILLIS_PER_MONTH)) + 1;
    }
}
