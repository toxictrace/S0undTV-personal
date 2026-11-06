package org.joda.time.chrono;

import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeUtils;
import org.joda.time.DurationField;
import org.joda.time.ReadablePartial;
import org.joda.time.field.FieldUtils;
import org.joda.time.field.ImpreciseDateTimeField;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
class BasicMonthOfYearDateTimeField extends ImpreciseDateTimeField {
    private static final int MIN = 1;
    private static final long serialVersionUID = -8258715387168736L;
    private final BasicChronology iChronology;
    private final int iLeapMonth;
    private final int iMax;

    BasicMonthOfYearDateTimeField(BasicChronology basicChronology, int i8) {
        super(DateTimeFieldType.monthOfYear(), basicChronology.getAverageMillisPerMonth());
        this.iChronology = basicChronology;
        this.iMax = basicChronology.getMaxMonth();
        this.iLeapMonth = i8;
    }

    private Object readResolve() {
        return this.iChronology.monthOfYear();
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public long add(long j8, int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        if (i8 == 0) {
            return j8;
        }
        long millisOfDay = this.iChronology.getMillisOfDay(j8);
        int year = this.iChronology.getYear(j8);
        int monthOfYear = this.iChronology.getMonthOfYear(j8, year);
        int i14 = monthOfYear - 1;
        int i15 = i14 + i8;
        if (monthOfYear <= 0 || i15 >= 0) {
            i9 = year;
        } else {
            if (Math.signum(this.iMax + i8) == Math.signum(i8)) {
                i12 = year - 1;
                i13 = i8 + this.iMax;
            } else {
                i12 = year + 1;
                i13 = i8 - this.iMax;
            }
            int i16 = i12;
            i15 = i13 + i14;
            i9 = i16;
        }
        if (i15 >= 0) {
            int i17 = this.iMax;
            i10 = i9 + (i15 / i17);
            i11 = (i15 % i17) + 1;
        } else {
            i10 = i9 + (i15 / this.iMax);
            int i18 = i10 - 1;
            int iAbs = Math.abs(i15);
            int i19 = this.iMax;
            int i20 = iAbs % i19;
            if (i20 == 0) {
                i20 = i19;
            }
            i11 = (i19 - i20) + 1;
            if (i11 != 1) {
                i10 = i18;
            }
        }
        int dayOfMonth = this.iChronology.getDayOfMonth(j8, year, monthOfYear);
        int daysInYearMonth = this.iChronology.getDaysInYearMonth(i10, i11);
        if (dayOfMonth > daysInYearMonth) {
            dayOfMonth = daysInYearMonth;
        }
        return this.iChronology.getYearMonthDayMillis(i10, i11, dayOfMonth) + millisOfDay;
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public long addWrapField(long j8, int i8) {
        return set(j8, FieldUtils.getWrappedValue(get(j8), i8, 1, this.iMax));
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public int get(long j8) {
        return this.iChronology.getMonthOfYear(j8);
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public long getDifferenceAsLong(long j8, long j9) {
        if (j8 < j9) {
            return -getDifference(j9, j8);
        }
        int year = this.iChronology.getYear(j8);
        int monthOfYear = this.iChronology.getMonthOfYear(j8, year);
        int year2 = this.iChronology.getYear(j9);
        int monthOfYear2 = this.iChronology.getMonthOfYear(j9, year2);
        long j10 = ((((long) (year - year2)) * ((long) this.iMax)) + ((long) monthOfYear)) - ((long) monthOfYear2);
        int dayOfMonth = this.iChronology.getDayOfMonth(j8, year, monthOfYear);
        if (dayOfMonth == this.iChronology.getDaysInYearMonth(year, monthOfYear) && this.iChronology.getDayOfMonth(j9, year2, monthOfYear2) > dayOfMonth) {
            j9 = this.iChronology.dayOfMonth().set(j9, dayOfMonth);
        }
        return j8 - this.iChronology.getYearMonthMillis(year, monthOfYear) < j9 - this.iChronology.getYearMonthMillis(year2, monthOfYear2) ? j10 - 1 : j10;
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public int getLeapAmount(long j8) {
        return isLeap(j8) ? 1 : 0;
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public DurationField getLeapDurationField() {
        return this.iChronology.days();
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public int getMaximumValue() {
        return this.iMax;
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public int getMinimumValue() {
        return 1;
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public DurationField getRangeDurationField() {
        return this.iChronology.years();
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public boolean isLeap(long j8) {
        int year = this.iChronology.getYear(j8);
        return this.iChronology.isLeapYear(year) && this.iChronology.getMonthOfYear(j8, year) == this.iLeapMonth;
    }

    @Override // org.joda.time.DateTimeField
    public boolean isLenient() {
        return false;
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public long remainder(long j8) {
        return j8 - roundFloor(j8);
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public long roundFloor(long j8) {
        int year = this.iChronology.getYear(j8);
        return this.iChronology.getYearMonthMillis(year, this.iChronology.getMonthOfYear(j8, year));
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public long set(long j8, int i8) {
        FieldUtils.verifyValueBounds(this, i8, 1, this.iMax);
        int year = this.iChronology.getYear(j8);
        int dayOfMonth = this.iChronology.getDayOfMonth(j8, year);
        int daysInYearMonth = this.iChronology.getDaysInYearMonth(year, i8);
        if (dayOfMonth > daysInYearMonth) {
            dayOfMonth = daysInYearMonth;
        }
        return this.iChronology.getYearMonthDayMillis(year, i8, dayOfMonth) + ((long) this.iChronology.getMillisOfDay(j8));
    }

    @Override // org.joda.time.field.ImpreciseDateTimeField, org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public long add(long j8, long j9) {
        long j10;
        long j11;
        long j12;
        int i8 = (int) j9;
        if (i8 == j9) {
            return add(j8, i8);
        }
        long millisOfDay = this.iChronology.getMillisOfDay(j8);
        int year = this.iChronology.getYear(j8);
        int monthOfYear = this.iChronology.getMonthOfYear(j8, year);
        long j13 = ((long) (monthOfYear - 1)) + j9;
        if (j13 >= 0) {
            int i9 = this.iMax;
            j10 = ((long) year) + (j13 / ((long) i9));
            j12 = (j13 % ((long) i9)) + 1;
            j11 = millisOfDay;
        } else {
            long j14 = ((long) year) + (j13 / ((long) this.iMax));
            j10 = j14 - 1;
            long jAbs = Math.abs(j13);
            int i10 = this.iMax;
            j11 = millisOfDay;
            int i11 = (int) (jAbs % ((long) i10));
            if (i11 == 0) {
                i11 = i10;
            }
            j12 = (i10 - i11) + 1;
            if (j12 == 1) {
                j10 = j14;
            }
        }
        if (j10 >= this.iChronology.getMinYear() && j10 <= this.iChronology.getMaxYear()) {
            int i12 = (int) j10;
            int i13 = (int) j12;
            int dayOfMonth = this.iChronology.getDayOfMonth(j8, year, monthOfYear);
            int daysInYearMonth = this.iChronology.getDaysInYearMonth(i12, i13);
            if (dayOfMonth > daysInYearMonth) {
                dayOfMonth = daysInYearMonth;
            }
            return this.iChronology.getYearMonthDayMillis(i12, i13, dayOfMonth) + j11;
        }
        throw new IllegalArgumentException("Magnitude of add amount is too large: " + j9);
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public int[] add(ReadablePartial readablePartial, int i8, int[] iArr, int i9) {
        if (i9 == 0) {
            return iArr;
        }
        if (readablePartial.size() > 0 && readablePartial.getFieldType(0).equals(DateTimeFieldType.monthOfYear()) && i8 == 0) {
            return set(readablePartial, 0, iArr, ((((iArr[0] - 1) + (i9 % 12)) + 12) % 12) + 1);
        }
        if (DateTimeUtils.isContiguous(readablePartial)) {
            int size = readablePartial.size();
            long j8 = 0;
            for (int i10 = 0; i10 < size; i10++) {
                j8 = readablePartial.getFieldType(i10).getField(this.iChronology).set(j8, iArr[i10]);
            }
            return this.iChronology.get(readablePartial, add(j8, i9));
        }
        return super.add(readablePartial, i8, iArr, i9);
    }
}
