package org.joda.time.field;

import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationField;
import org.joda.time.DurationFieldType;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ImpreciseDateTimeField extends BaseDateTimeField {
    private static final long serialVersionUID = 7190739608550251860L;
    private final DurationField iDurationField;
    final long iUnitMillis;

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class LinkedDurationField extends BaseDurationField {
        private static final long serialVersionUID = -203813474600094134L;

        LinkedDurationField(DurationFieldType durationFieldType) {
            super(durationFieldType);
        }

        @Override // org.joda.time.DurationField
        public long add(long j8, int i8) {
            return ImpreciseDateTimeField.this.add(j8, i8);
        }

        @Override // org.joda.time.field.BaseDurationField, org.joda.time.DurationField
        public int getDifference(long j8, long j9) {
            return ImpreciseDateTimeField.this.getDifference(j8, j9);
        }

        @Override // org.joda.time.DurationField
        public long getDifferenceAsLong(long j8, long j9) {
            return ImpreciseDateTimeField.this.getDifferenceAsLong(j8, j9);
        }

        @Override // org.joda.time.DurationField
        public long getMillis(int i8, long j8) {
            return ImpreciseDateTimeField.this.add(j8, i8) - j8;
        }

        @Override // org.joda.time.DurationField
        public long getUnitMillis() {
            return ImpreciseDateTimeField.this.iUnitMillis;
        }

        @Override // org.joda.time.field.BaseDurationField, org.joda.time.DurationField
        public int getValue(long j8, long j9) {
            return ImpreciseDateTimeField.this.getDifference(j8 + j9, j9);
        }

        @Override // org.joda.time.DurationField
        public long getValueAsLong(long j8, long j9) {
            return ImpreciseDateTimeField.this.getDifferenceAsLong(j8 + j9, j9);
        }

        @Override // org.joda.time.DurationField
        public boolean isPrecise() {
            return false;
        }

        @Override // org.joda.time.DurationField
        public long add(long j8, long j9) {
            return ImpreciseDateTimeField.this.add(j8, j9);
        }

        @Override // org.joda.time.DurationField
        public long getMillis(long j8, long j9) {
            return ImpreciseDateTimeField.this.add(j9, j8) - j9;
        }
    }

    public ImpreciseDateTimeField(DateTimeFieldType dateTimeFieldType, long j8) {
        super(dateTimeFieldType);
        this.iUnitMillis = j8;
        this.iDurationField = new LinkedDurationField(dateTimeFieldType.getDurationType());
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public abstract long add(long j8, int i8);

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public abstract long add(long j8, long j9);

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public abstract int get(long j8);

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public int getDifference(long j8, long j9) {
        return FieldUtils.safeToInt(getDifferenceAsLong(j8, j9));
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public long getDifferenceAsLong(long j8, long j9) {
        if (j8 < j9) {
            return -getDifferenceAsLong(j9, j8);
        }
        long j10 = (j8 - j9) / this.iUnitMillis;
        if (add(j9, j10) >= j8) {
            if (add(j9, j10) > j8) {
                do {
                    j10--;
                } while (add(j9, j10) > j8);
            }
            return j10;
        }
        while (true) {
            long j11 = j10 + 1;
            if (add(j9, j11) > j8) {
                return j10;
            }
            j10 = j11;
        }
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public final DurationField getDurationField() {
        return this.iDurationField;
    }

    protected final long getDurationUnitMillis() {
        return this.iUnitMillis;
    }

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public abstract DurationField getRangeDurationField();

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public abstract long roundFloor(long j8);

    @Override // org.joda.time.field.BaseDateTimeField, org.joda.time.DateTimeField
    public abstract long set(long j8, int i8);
}
