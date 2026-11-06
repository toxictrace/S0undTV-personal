package org.joda.time.chrono;

import org.joda.time.Chronology;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract class BasicGJChronology extends BasicChronology {
    private static final long FEB_29 = 5097600000L;
    private static final long serialVersionUID = 538276888268L;
    private static final int[] MIN_DAYS_PER_MONTH_ARRAY = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    private static final int[] MAX_DAYS_PER_MONTH_ARRAY = {31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    private static final long[] MIN_TOTAL_MILLIS_BY_MONTH_ARRAY = new long[12];
    private static final long[] MAX_TOTAL_MILLIS_BY_MONTH_ARRAY = new long[12];

    static {
        long j8 = 0;
        int i8 = 0;
        long j9 = 0;
        while (i8 < 11) {
            j8 += ((long) MIN_DAYS_PER_MONTH_ARRAY[i8]) * 86400000;
            int i9 = i8 + 1;
            MIN_TOTAL_MILLIS_BY_MONTH_ARRAY[i9] = j8;
            j9 += ((long) MAX_DAYS_PER_MONTH_ARRAY[i8]) * 86400000;
            MAX_TOTAL_MILLIS_BY_MONTH_ARRAY[i9] = j9;
            i8 = i9;
        }
    }

    BasicGJChronology(Chronology chronology, Object obj, int i8) {
        super(chronology, obj, i8);
    }

    @Override // org.joda.time.chrono.BasicChronology
    int getDaysInMonthMax(int i8) {
        return MAX_DAYS_PER_MONTH_ARRAY[i8 - 1];
    }

    @Override // org.joda.time.chrono.BasicChronology
    int getDaysInMonthMaxForSet(long j8, int i8) {
        if (i8 > 28 || i8 < 1) {
            return getDaysInMonthMax(j8);
        }
        return 28;
    }

    @Override // org.joda.time.chrono.BasicChronology
    int getDaysInYearMonth(int i8, int i9) {
        return isLeapYear(i8) ? MAX_DAYS_PER_MONTH_ARRAY[i9 - 1] : MIN_DAYS_PER_MONTH_ARRAY[i9 - 1];
    }

    @Override // org.joda.time.chrono.BasicChronology
    int getMonthOfYear(long j8, int i8) {
        int yearMillis = (int) ((j8 - getYearMillis(i8)) >> 10);
        if (isLeapYear(i8)) {
            if (yearMillis < 15356250) {
                if (yearMillis < 7678125) {
                    if (yearMillis < 2615625) {
                        return 1;
                    }
                    return yearMillis < 5062500 ? 2 : 3;
                }
                if (yearMillis < 10209375) {
                    return 4;
                }
                return yearMillis < 12825000 ? 5 : 6;
            }
            if (yearMillis < 23118750) {
                if (yearMillis < 17971875) {
                    return 7;
                }
                return yearMillis < 20587500 ? 8 : 9;
            }
            if (yearMillis < 25734375) {
                return 10;
            }
            return yearMillis < 28265625 ? 11 : 12;
        }
        if (yearMillis < 15271875) {
            if (yearMillis < 7593750) {
                if (yearMillis < 2615625) {
                    return 1;
                }
                return yearMillis < 4978125 ? 2 : 3;
            }
            if (yearMillis < 10125000) {
                return 4;
            }
            return yearMillis < 12740625 ? 5 : 6;
        }
        if (yearMillis < 23034375) {
            if (yearMillis < 17887500) {
                return 7;
            }
            return yearMillis < 20503125 ? 8 : 9;
        }
        if (yearMillis < 25650000) {
            return 10;
        }
        return yearMillis < 28181250 ? 11 : 12;
    }

    @Override // org.joda.time.chrono.BasicChronology
    long getTotalMillisByYearMonth(int i8, int i9) {
        return isLeapYear(i8) ? MAX_TOTAL_MILLIS_BY_MONTH_ARRAY[i9 - 1] : MIN_TOTAL_MILLIS_BY_MONTH_ARRAY[i9 - 1];
    }

    @Override // org.joda.time.chrono.BasicChronology
    long getYearDifference(long j8, long j9) {
        int year = getYear(j8);
        int year2 = getYear(j9);
        long yearMillis = j8 - getYearMillis(year);
        long yearMillis2 = j9 - getYearMillis(year2);
        if (yearMillis2 >= FEB_29) {
            if (isLeapYear(year2)) {
                if (!isLeapYear(year)) {
                    yearMillis2 -= 86400000;
                }
            } else if (yearMillis >= FEB_29 && isLeapYear(year)) {
                yearMillis -= 86400000;
            }
        }
        int i8 = year - year2;
        if (yearMillis < yearMillis2) {
            i8--;
        }
        return i8;
    }

    @Override // org.joda.time.chrono.BasicChronology
    boolean isLeapDay(long j8) {
        return dayOfMonth().get(j8) == 29 && monthOfYear().isLeap(j8);
    }

    @Override // org.joda.time.chrono.BasicChronology
    long setYear(long j8, int i8) {
        int year = getYear(j8);
        int dayOfYear = getDayOfYear(j8, year);
        int millisOfDay = getMillisOfDay(j8);
        if (dayOfYear > 59) {
            if (isLeapYear(year)) {
                if (!isLeapYear(i8)) {
                    dayOfYear--;
                }
            } else if (isLeapYear(i8)) {
                dayOfYear++;
            }
        }
        return getYearMonthDayMillis(i8, 1, dayOfYear) + ((long) millisOfDay);
    }
}
