package org.joda.time;

import java.io.Serializable;
import org.joda.convert.FromString;
import org.joda.time.base.BasePeriod;
import org.joda.time.field.FieldUtils;
import org.joda.time.format.ISOPeriodFormat;
import org.joda.time.format.PeriodFormatter;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class MutablePeriod extends BasePeriod implements ReadWritablePeriod, Cloneable, Serializable {
    private static final long serialVersionUID = 3436451121567212165L;

    public MutablePeriod() {
        super(0L, (PeriodType) null, (Chronology) null);
    }

    @FromString
    public static MutablePeriod parse(String str) {
        return parse(str, ISOPeriodFormat.standard());
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void add(DurationFieldType durationFieldType, int i8) {
        super.addField(durationFieldType, i8);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void addDays(int i8) {
        super.addField(DurationFieldType.days(), i8);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void addHours(int i8) {
        super.addField(DurationFieldType.hours(), i8);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void addMillis(int i8) {
        super.addField(DurationFieldType.millis(), i8);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void addMinutes(int i8) {
        super.addField(DurationFieldType.minutes(), i8);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void addMonths(int i8) {
        super.addField(DurationFieldType.months(), i8);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void addSeconds(int i8) {
        super.addField(DurationFieldType.seconds(), i8);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void addWeeks(int i8) {
        super.addField(DurationFieldType.weeks(), i8);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void addYears(int i8) {
        super.addField(DurationFieldType.years(), i8);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void clear() {
        super.setValues(new int[size()]);
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError("Clone error");
        }
    }

    public MutablePeriod copy() {
        return (MutablePeriod) clone();
    }

    public int getDays() {
        return getPeriodType().getIndexedField(this, PeriodType.DAY_INDEX);
    }

    public int getHours() {
        return getPeriodType().getIndexedField(this, PeriodType.HOUR_INDEX);
    }

    public int getMillis() {
        return getPeriodType().getIndexedField(this, PeriodType.MILLI_INDEX);
    }

    public int getMinutes() {
        return getPeriodType().getIndexedField(this, PeriodType.MINUTE_INDEX);
    }

    public int getMonths() {
        return getPeriodType().getIndexedField(this, PeriodType.MONTH_INDEX);
    }

    public int getSeconds() {
        return getPeriodType().getIndexedField(this, PeriodType.SECOND_INDEX);
    }

    public int getWeeks() {
        return getPeriodType().getIndexedField(this, PeriodType.WEEK_INDEX);
    }

    public int getYears() {
        return getPeriodType().getIndexedField(this, PeriodType.YEAR_INDEX);
    }

    @Override // org.joda.time.base.BasePeriod
    public void mergePeriod(ReadablePeriod readablePeriod) {
        super.mergePeriod(readablePeriod);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void set(DurationFieldType durationFieldType, int i8) {
        super.setField(durationFieldType, i8);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void setDays(int i8) {
        super.setField(DurationFieldType.days(), i8);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void setHours(int i8) {
        super.setField(DurationFieldType.hours(), i8);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void setMillis(int i8) {
        super.setField(DurationFieldType.millis(), i8);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void setMinutes(int i8) {
        super.setField(DurationFieldType.minutes(), i8);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void setMonths(int i8) {
        super.setField(DurationFieldType.months(), i8);
    }

    @Override // org.joda.time.base.BasePeriod, org.joda.time.ReadWritablePeriod
    public void setPeriod(ReadablePeriod readablePeriod) {
        super.setPeriod(readablePeriod);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void setSeconds(int i8) {
        super.setField(DurationFieldType.seconds(), i8);
    }

    @Override // org.joda.time.base.BasePeriod, org.joda.time.ReadWritablePeriod
    public void setValue(int i8, int i9) {
        super.setValue(i8, i9);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void setWeeks(int i8) {
        super.setField(DurationFieldType.weeks(), i8);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void setYears(int i8) {
        super.setField(DurationFieldType.years(), i8);
    }

    public MutablePeriod(PeriodType periodType) {
        super(0L, periodType, (Chronology) null);
    }

    public static MutablePeriod parse(String str, PeriodFormatter periodFormatter) {
        return periodFormatter.parsePeriod(str).toMutablePeriod();
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void add(ReadablePeriod readablePeriod) {
        super.addPeriod(readablePeriod);
    }

    @Override // org.joda.time.base.BasePeriod, org.joda.time.ReadWritablePeriod
    public void setPeriod(int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        super.setPeriod(i8, i9, i10, i11, i12, i13, i14, i15);
    }

    public MutablePeriod(int i8, int i9, int i10, int i11) {
        super(0, 0, 0, 0, i8, i9, i10, i11, PeriodType.standard());
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void add(int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        setPeriod(FieldUtils.safeAdd(getYears(), i8), FieldUtils.safeAdd(getMonths(), i9), FieldUtils.safeAdd(getWeeks(), i10), FieldUtils.safeAdd(getDays(), i11), FieldUtils.safeAdd(getHours(), i12), FieldUtils.safeAdd(getMinutes(), i13), FieldUtils.safeAdd(getSeconds(), i14), FieldUtils.safeAdd(getMillis(), i15));
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void setPeriod(ReadableInterval readableInterval) {
        if (readableInterval == null) {
            setPeriod(0L);
        } else {
            setPeriod(readableInterval.getStartMillis(), readableInterval.getEndMillis(), DateTimeUtils.getChronology(readableInterval.getChronology()));
        }
    }

    public MutablePeriod(int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        super(i8, i9, i10, i11, i12, i13, i14, i15, PeriodType.standard());
    }

    public MutablePeriod(int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, PeriodType periodType) {
        super(i8, i9, i10, i11, i12, i13, i14, i15, periodType);
    }

    public MutablePeriod(long j8) {
        super(j8);
    }

    public void setPeriod(ReadableInstant readableInstant, ReadableInstant readableInstant2) {
        if (readableInstant == readableInstant2) {
            setPeriod(0L);
        } else {
            setPeriod(DateTimeUtils.getInstantMillis(readableInstant), DateTimeUtils.getInstantMillis(readableInstant2), DateTimeUtils.getIntervalChronology(readableInstant, readableInstant2));
        }
    }

    public MutablePeriod(long j8, PeriodType periodType) {
        super(j8, periodType, (Chronology) null);
    }

    public MutablePeriod(long j8, Chronology chronology) {
        super(j8, (PeriodType) null, chronology);
    }

    public MutablePeriod(long j8, PeriodType periodType, Chronology chronology) {
        super(j8, periodType, chronology);
    }

    public MutablePeriod(long j8, long j9) {
        super(j8, j9, null, null);
    }

    public MutablePeriod(long j8, long j9, PeriodType periodType) {
        super(j8, j9, periodType, null);
    }

    public void setPeriod(long j8, long j9) {
        setPeriod(j8, j9, null);
    }

    public MutablePeriod(long j8, long j9, Chronology chronology) {
        super(j8, j9, null, chronology);
    }

    @Override // org.joda.time.ReadWritablePeriod
    public void add(ReadableInterval readableInterval) {
        if (readableInterval != null) {
            add(readableInterval.toPeriod(getPeriodType()));
        }
    }

    public void setPeriod(long j8, long j9, Chronology chronology) {
        setValues(DateTimeUtils.getChronology(chronology).get(this, j8, j9));
    }

    public MutablePeriod(long j8, long j9, PeriodType periodType, Chronology chronology) {
        super(j8, j9, periodType, chronology);
    }

    public void add(ReadableDuration readableDuration) {
        if (readableDuration != null) {
            add(new Period(readableDuration.getMillis(), getPeriodType()));
        }
    }

    public MutablePeriod(ReadableInstant readableInstant, ReadableInstant readableInstant2) {
        super(readableInstant, readableInstant2, (PeriodType) null);
    }

    public void add(long j8) {
        add(new Period(j8, getPeriodType()));
    }

    public void setPeriod(ReadableDuration readableDuration) {
        setPeriod(readableDuration, (Chronology) null);
    }

    public MutablePeriod(ReadableInstant readableInstant, ReadableInstant readableInstant2, PeriodType periodType) {
        super(readableInstant, readableInstant2, periodType);
    }

    public void add(long j8, Chronology chronology) {
        add(new Period(j8, getPeriodType(), chronology));
    }

    public void setPeriod(ReadableDuration readableDuration, Chronology chronology) {
        setPeriod(DateTimeUtils.getDurationMillis(readableDuration), chronology);
    }

    public MutablePeriod(ReadableInstant readableInstant, ReadableDuration readableDuration) {
        super(readableInstant, readableDuration, (PeriodType) null);
    }

    public MutablePeriod(ReadableInstant readableInstant, ReadableDuration readableDuration, PeriodType periodType) {
        super(readableInstant, readableDuration, periodType);
    }

    public void setPeriod(long j8) {
        setPeriod(j8, (Chronology) null);
    }

    public MutablePeriod(ReadableDuration readableDuration, ReadableInstant readableInstant) {
        super(readableDuration, readableInstant, (PeriodType) null);
    }

    public void setPeriod(long j8, Chronology chronology) {
        setValues(DateTimeUtils.getChronology(chronology).get(this, j8));
    }

    public MutablePeriod(ReadableDuration readableDuration, ReadableInstant readableInstant, PeriodType periodType) {
        super(readableDuration, readableInstant, periodType);
    }

    public MutablePeriod(Object obj) {
        super(obj, (PeriodType) null, (Chronology) null);
    }

    public MutablePeriod(Object obj, PeriodType periodType) {
        super(obj, periodType, (Chronology) null);
    }

    public MutablePeriod(Object obj, Chronology chronology) {
        super(obj, (PeriodType) null, chronology);
    }

    public MutablePeriod(Object obj, PeriodType periodType, Chronology chronology) {
        super(obj, periodType, chronology);
    }
}
