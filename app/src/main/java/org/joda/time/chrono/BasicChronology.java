package org.joda.time.chrono;

import java.util.Locale;
import org.joda.time.Chronology;
import org.joda.time.DateTimeConstants;
import org.joda.time.DateTimeField;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.DurationField;
import org.joda.time.DurationFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.field.DividedDateTimeField;
import org.joda.time.field.FieldUtils;
import org.joda.time.field.MillisDurationField;
import org.joda.time.field.OffsetDateTimeField;
import org.joda.time.field.PreciseDateTimeField;
import org.joda.time.field.PreciseDurationField;
import org.joda.time.field.RemainderDateTimeField;
import org.joda.time.field.ZeroIsMaxDateTimeField;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract class BasicChronology extends AssembledChronology {
    private static final int CACHE_MASK = 1023;
    private static final int CACHE_SIZE = 1024;
    private static final DateTimeField cClockhourOfDayField;
    private static final DateTimeField cClockhourOfHalfdayField;
    private static final DurationField cDaysField;
    private static final DateTimeField cHalfdayOfDayField;
    private static final DurationField cHalfdaysField;
    private static final DateTimeField cHourOfDayField;
    private static final DateTimeField cHourOfHalfdayField;
    private static final DurationField cHoursField;
    private static final DurationField cMillisField;
    private static final DateTimeField cMillisOfDayField;
    private static final DateTimeField cMillisOfSecondField;
    private static final DateTimeField cMinuteOfDayField;
    private static final DateTimeField cMinuteOfHourField;
    private static final DurationField cMinutesField;
    private static final DateTimeField cSecondOfDayField;
    private static final DateTimeField cSecondOfMinuteField;
    private static final DurationField cSecondsField;
    private static final DurationField cWeeksField;
    private static final long serialVersionUID = 8283225332206808863L;
    private final int iMinDaysInFirstWeek;
    private final transient YearInfo[] iYearInfoCache;

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class HalfdayField extends PreciseDateTimeField {
        private static final long serialVersionUID = 581601443656929254L;

        HalfdayField() {
            super(DateTimeFieldType.halfdayOfDay(), BasicChronology.cHalfdaysField, BasicChronology.cDaysField);
        }

        @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
        public String getAsText(int i8, Locale locale) {
            return GJLocaleSymbols.forLocale(locale).halfdayValueToText(i8);
        }

        @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
        public int getMaximumTextLength(Locale locale) {
            return GJLocaleSymbols.forLocale(locale).getHalfdayMaxTextLength();
        }

        @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
        public long set(long j8, String str, Locale locale) {
            return set(j8, GJLocaleSymbols.forLocale(locale).halfdayTextToValue(str));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class YearInfo {
        public final long iFirstDayMillis;
        public final int iYear;

        YearInfo(int i8, long j8) {
            this.iYear = i8;
            this.iFirstDayMillis = j8;
        }
    }

    static {
        DurationField durationField = MillisDurationField.INSTANCE;
        cMillisField = durationField;
        PreciseDurationField preciseDurationField = new PreciseDurationField(DurationFieldType.seconds(), 1000L);
        cSecondsField = preciseDurationField;
        PreciseDurationField preciseDurationField2 = new PreciseDurationField(DurationFieldType.minutes(), 60000L);
        cMinutesField = preciseDurationField2;
        PreciseDurationField preciseDurationField3 = new PreciseDurationField(DurationFieldType.hours(), 3600000L);
        cHoursField = preciseDurationField3;
        PreciseDurationField preciseDurationField4 = new PreciseDurationField(DurationFieldType.halfdays(), 43200000L);
        cHalfdaysField = preciseDurationField4;
        PreciseDurationField preciseDurationField5 = new PreciseDurationField(DurationFieldType.days(), 86400000L);
        cDaysField = preciseDurationField5;
        cWeeksField = new PreciseDurationField(DurationFieldType.weeks(), 604800000L);
        cMillisOfSecondField = new PreciseDateTimeField(DateTimeFieldType.millisOfSecond(), durationField, preciseDurationField);
        cMillisOfDayField = new PreciseDateTimeField(DateTimeFieldType.millisOfDay(), durationField, preciseDurationField5);
        cSecondOfMinuteField = new PreciseDateTimeField(DateTimeFieldType.secondOfMinute(), preciseDurationField, preciseDurationField2);
        cSecondOfDayField = new PreciseDateTimeField(DateTimeFieldType.secondOfDay(), preciseDurationField, preciseDurationField5);
        cMinuteOfHourField = new PreciseDateTimeField(DateTimeFieldType.minuteOfHour(), preciseDurationField2, preciseDurationField3);
        cMinuteOfDayField = new PreciseDateTimeField(DateTimeFieldType.minuteOfDay(), preciseDurationField2, preciseDurationField5);
        PreciseDateTimeField preciseDateTimeField = new PreciseDateTimeField(DateTimeFieldType.hourOfDay(), preciseDurationField3, preciseDurationField5);
        cHourOfDayField = preciseDateTimeField;
        PreciseDateTimeField preciseDateTimeField2 = new PreciseDateTimeField(DateTimeFieldType.hourOfHalfday(), preciseDurationField3, preciseDurationField4);
        cHourOfHalfdayField = preciseDateTimeField2;
        cClockhourOfDayField = new ZeroIsMaxDateTimeField(preciseDateTimeField, DateTimeFieldType.clockhourOfDay());
        cClockhourOfHalfdayField = new ZeroIsMaxDateTimeField(preciseDateTimeField2, DateTimeFieldType.clockhourOfHalfday());
        cHalfdayOfDayField = new HalfdayField();
    }

    BasicChronology(Chronology chronology, Object obj, int i8) {
        super(chronology, obj);
        this.iYearInfoCache = new YearInfo[CACHE_SIZE];
        if (i8 >= 1 && i8 <= 7) {
            this.iMinDaysInFirstWeek = i8;
            return;
        }
        throw new IllegalArgumentException("Invalid min days in first week: " + i8);
    }

    private long getDateTimeMillis0(int i8, int i9, int i10, int i11) {
        long dateMidnightMillis = getDateMidnightMillis(i8, i9, i10);
        if (dateMidnightMillis == Long.MIN_VALUE) {
            dateMidnightMillis = getDateMidnightMillis(i8, i9, i10 + 1);
            i11 -= DateTimeConstants.MILLIS_PER_DAY;
        }
        long j8 = ((long) i11) + dateMidnightMillis;
        if (j8 < 0 && dateMidnightMillis > 0) {
            return Long.MAX_VALUE;
        }
        if (j8 <= 0 || dateMidnightMillis >= 0) {
            return j8;
        }
        return Long.MIN_VALUE;
    }

    private YearInfo getYearInfo(int i8) {
        YearInfo[] yearInfoArr = this.iYearInfoCache;
        int i9 = i8 & CACHE_MASK;
        YearInfo yearInfo = yearInfoArr[i9];
        if (yearInfo != null && yearInfo.iYear == i8) {
            return yearInfo;
        }
        YearInfo yearInfo2 = new YearInfo(i8, calculateFirstDayOfYearMillis(i8));
        this.iYearInfoCache[i9] = yearInfo2;
        return yearInfo2;
    }

    @Override // org.joda.time.chrono.AssembledChronology
    protected void assemble(AssembledChronology.Fields fields) {
        fields.millis = cMillisField;
        fields.seconds = cSecondsField;
        fields.minutes = cMinutesField;
        fields.hours = cHoursField;
        fields.halfdays = cHalfdaysField;
        fields.days = cDaysField;
        fields.weeks = cWeeksField;
        fields.millisOfSecond = cMillisOfSecondField;
        fields.millisOfDay = cMillisOfDayField;
        fields.secondOfMinute = cSecondOfMinuteField;
        fields.secondOfDay = cSecondOfDayField;
        fields.minuteOfHour = cMinuteOfHourField;
        fields.minuteOfDay = cMinuteOfDayField;
        fields.hourOfDay = cHourOfDayField;
        fields.hourOfHalfday = cHourOfHalfdayField;
        fields.clockhourOfDay = cClockhourOfDayField;
        fields.clockhourOfHalfday = cClockhourOfHalfdayField;
        fields.halfdayOfDay = cHalfdayOfDayField;
        BasicYearDateTimeField basicYearDateTimeField = new BasicYearDateTimeField(this);
        fields.year = basicYearDateTimeField;
        GJYearOfEraDateTimeField gJYearOfEraDateTimeField = new GJYearOfEraDateTimeField(basicYearDateTimeField, this);
        fields.yearOfEra = gJYearOfEraDateTimeField;
        DividedDateTimeField dividedDateTimeField = new DividedDateTimeField(new OffsetDateTimeField(gJYearOfEraDateTimeField, 99), DateTimeFieldType.centuryOfEra(), 100);
        fields.centuryOfEra = dividedDateTimeField;
        fields.centuries = dividedDateTimeField.getDurationField();
        fields.yearOfCentury = new OffsetDateTimeField(new RemainderDateTimeField((DividedDateTimeField) fields.centuryOfEra), DateTimeFieldType.yearOfCentury(), 1);
        fields.era = new GJEraDateTimeField(this);
        fields.dayOfWeek = new GJDayOfWeekDateTimeField(this, fields.days);
        fields.dayOfMonth = new BasicDayOfMonthDateTimeField(this, fields.days);
        fields.dayOfYear = new BasicDayOfYearDateTimeField(this, fields.days);
        fields.monthOfYear = new GJMonthOfYearDateTimeField(this);
        fields.weekyear = new BasicWeekyearDateTimeField(this);
        fields.weekOfWeekyear = new BasicWeekOfWeekyearDateTimeField(this, fields.weeks);
        fields.weekyearOfCentury = new OffsetDateTimeField(new RemainderDateTimeField(fields.weekyear, fields.centuries, DateTimeFieldType.weekyearOfCentury(), 100), DateTimeFieldType.weekyearOfCentury(), 1);
        fields.years = fields.year.getDurationField();
        fields.months = fields.monthOfYear.getDurationField();
        fields.weekyears = fields.weekyear.getDurationField();
    }

    abstract long calculateFirstDayOfYearMillis(int i8);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            BasicChronology basicChronology = (BasicChronology) obj;
            if (getMinimumDaysInFirstWeek() == basicChronology.getMinimumDaysInFirstWeek() && getZone().equals(basicChronology.getZone())) {
                return true;
            }
        }
        return false;
    }

    abstract long getApproxMillisAtEpochDividedByTwo();

    abstract long getAverageMillisPerMonth();

    abstract long getAverageMillisPerYear();

    abstract long getAverageMillisPerYearDividedByTwo();

    long getDateMidnightMillis(int i8, int i9, int i10) {
        FieldUtils.verifyValueBounds(DateTimeFieldType.year(), i8, getMinYear() - 1, getMaxYear() + 1);
        FieldUtils.verifyValueBounds(DateTimeFieldType.monthOfYear(), i9, 1, getMaxMonth(i8));
        int daysInYearMonth = getDaysInYearMonth(i8, i9);
        if (i10 >= 1 && i10 <= daysInYearMonth) {
            long yearMonthDayMillis = getYearMonthDayMillis(i8, i9, i10);
            if (yearMonthDayMillis < 0 && i8 == getMaxYear() + 1) {
                return Long.MAX_VALUE;
            }
            if (yearMonthDayMillis <= 0 || i8 != getMinYear() - 1) {
                return yearMonthDayMillis;
            }
            return Long.MIN_VALUE;
        }
        throw new IllegalFieldValueException(DateTimeFieldType.dayOfMonth(), Integer.valueOf(i10), 1, Integer.valueOf(daysInYearMonth), "year: " + i8 + " month: " + i9);
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.Chronology
    public long getDateTimeMillis(int i8, int i9, int i10, int i11) {
        Chronology base = getBase();
        if (base != null) {
            return base.getDateTimeMillis(i8, i9, i10, i11);
        }
        FieldUtils.verifyValueBounds(DateTimeFieldType.millisOfDay(), i11, 0, 86399999);
        return getDateTimeMillis0(i8, i9, i10, i11);
    }

    int getDayOfMonth(long j8) {
        int year = getYear(j8);
        return getDayOfMonth(j8, year, getMonthOfYear(j8, year));
    }

    int getDayOfWeek(long j8) {
        long j9;
        if (j8 >= 0) {
            j9 = j8 / 86400000;
        } else {
            j9 = (j8 - 86399999) / 86400000;
            if (j9 < -3) {
                return ((int) ((j9 + 4) % 7)) + 7;
            }
        }
        return ((int) ((j9 + 3) % 7)) + 1;
    }

    int getDayOfYear(long j8) {
        return getDayOfYear(j8, getYear(j8));
    }

    int getDaysInMonthMax() {
        return 31;
    }

    abstract int getDaysInMonthMax(int i8);

    int getDaysInMonthMaxForSet(long j8, int i8) {
        return getDaysInMonthMax(j8);
    }

    int getDaysInYear(int i8) {
        return isLeapYear(i8) ? 366 : 365;
    }

    int getDaysInYearMax() {
        return 366;
    }

    abstract int getDaysInYearMonth(int i8, int i9);

    long getFirstWeekOfYearMillis(int i8) {
        long yearMillis = getYearMillis(i8);
        int dayOfWeek = getDayOfWeek(yearMillis);
        return dayOfWeek > 8 - this.iMinDaysInFirstWeek ? yearMillis + (((long) (8 - dayOfWeek)) * 86400000) : yearMillis - (((long) (dayOfWeek - 1)) * 86400000);
    }

    int getMaxMonth() {
        return 12;
    }

    abstract int getMaxYear();

    int getMillisOfDay(long j8) {
        return j8 >= 0 ? (int) (j8 % 86400000) : ((int) ((j8 + 1) % 86400000)) + 86399999;
    }

    abstract int getMinYear();

    public int getMinimumDaysInFirstWeek() {
        return this.iMinDaysInFirstWeek;
    }

    int getMonthOfYear(long j8) {
        return getMonthOfYear(j8, getYear(j8));
    }

    abstract int getMonthOfYear(long j8, int i8);

    abstract long getTotalMillisByYearMonth(int i8, int i9);

    int getWeekOfWeekyear(long j8) {
        return getWeekOfWeekyear(j8, getYear(j8));
    }

    int getWeeksInYear(int i8) {
        return (int) ((getFirstWeekOfYearMillis(i8 + 1) - getFirstWeekOfYearMillis(i8)) / 604800000);
    }

    int getWeekyear(long j8) {
        int year = getYear(j8);
        int weekOfWeekyear = getWeekOfWeekyear(j8, year);
        if (weekOfWeekyear == 1) {
            return getYear(j8 + 604800000);
        }
        return weekOfWeekyear > 51 ? getYear(j8 - 1209600000) : year;
    }

    int getYear(long j8) {
        long averageMillisPerYearDividedByTwo = getAverageMillisPerYearDividedByTwo();
        long approxMillisAtEpochDividedByTwo = (j8 >> 1) + getApproxMillisAtEpochDividedByTwo();
        if (approxMillisAtEpochDividedByTwo < 0) {
            approxMillisAtEpochDividedByTwo = (approxMillisAtEpochDividedByTwo - averageMillisPerYearDividedByTwo) + 1;
        }
        int i8 = (int) (approxMillisAtEpochDividedByTwo / averageMillisPerYearDividedByTwo);
        long yearMillis = getYearMillis(i8);
        long j9 = j8 - yearMillis;
        if (j9 < 0) {
            return i8 - 1;
        }
        if (j9 >= 31536000000L) {
            return yearMillis + (isLeapYear(i8) ? 31622400000L : 31536000000L) <= j8 ? i8 + 1 : i8;
        }
        return i8;
    }

    abstract long getYearDifference(long j8, long j9);

    long getYearMillis(int i8) {
        return getYearInfo(i8).iFirstDayMillis;
    }

    long getYearMonthDayMillis(int i8, int i9, int i10) {
        return getYearMillis(i8) + getTotalMillisByYearMonth(i8, i9) + (((long) (i10 - 1)) * 86400000);
    }

    long getYearMonthMillis(int i8, int i9) {
        return getYearMillis(i8) + getTotalMillisByYearMonth(i8, i9);
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.Chronology
    public DateTimeZone getZone() {
        Chronology base = getBase();
        return base != null ? base.getZone() : DateTimeZone.UTC;
    }

    public int hashCode() {
        return (getClass().getName().hashCode() * 11) + getZone().hashCode() + getMinimumDaysInFirstWeek();
    }

    boolean isLeapDay(long j8) {
        return false;
    }

    abstract boolean isLeapYear(int i8);

    abstract long setYear(long j8, int i8);

    @Override // org.joda.time.chrono.BaseChronology, org.joda.time.Chronology
    public String toString() {
        StringBuilder sb = new StringBuilder(60);
        String name = getClass().getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            name = name.substring(iLastIndexOf + 1);
        }
        sb.append(name);
        sb.append('[');
        DateTimeZone zone = getZone();
        if (zone != null) {
            sb.append(zone.getID());
        }
        if (getMinimumDaysInFirstWeek() != 4) {
            sb.append(",mdfw=");
            sb.append(getMinimumDaysInFirstWeek());
        }
        sb.append(']');
        return sb.toString();
    }

    int getDayOfYear(long j8, int i8) {
        return ((int) ((j8 - getYearMillis(i8)) / 86400000)) + 1;
    }

    int getDaysInMonthMax(long j8) {
        int year = getYear(j8);
        return getDaysInYearMonth(year, getMonthOfYear(j8, year));
    }

    int getMaxMonth(int i8) {
        return getMaxMonth();
    }

    int getWeekOfWeekyear(long j8, int i8) {
        long firstWeekOfYearMillis = getFirstWeekOfYearMillis(i8);
        if (j8 < firstWeekOfYearMillis) {
            return getWeeksInYear(i8 - 1);
        }
        if (j8 >= getFirstWeekOfYearMillis(i8 + 1)) {
            return 1;
        }
        return ((int) ((j8 - firstWeekOfYearMillis) / 604800000)) + 1;
    }

    int getDayOfMonth(long j8, int i8) {
        return getDayOfMonth(j8, i8, getMonthOfYear(j8, i8));
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, org.joda.time.Chronology
    public long getDateTimeMillis(int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        Chronology base = getBase();
        if (base != null) {
            return base.getDateTimeMillis(i8, i9, i10, i11, i12, i13, i14);
        }
        FieldUtils.verifyValueBounds(DateTimeFieldType.hourOfDay(), i11, 0, 23);
        FieldUtils.verifyValueBounds(DateTimeFieldType.minuteOfHour(), i12, 0, 59);
        FieldUtils.verifyValueBounds(DateTimeFieldType.secondOfMinute(), i13, 0, 59);
        FieldUtils.verifyValueBounds(DateTimeFieldType.millisOfSecond(), i14, 0, 999);
        return getDateTimeMillis0(i8, i9, i10, (int) ((((long) i11) * 3600000) + (((long) i12) * 60000) + (((long) i13) * 1000) + ((long) i14)));
    }

    int getDayOfMonth(long j8, int i8, int i9) {
        return ((int) ((j8 - (getYearMillis(i8) + getTotalMillisByYearMonth(i8, i9))) / 86400000)) + 1;
    }
}
