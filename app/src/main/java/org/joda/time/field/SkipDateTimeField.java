package org.joda.time.field;

import org.joda.time.Chronology;
import org.joda.time.DateTimeField;
import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class SkipDateTimeField extends DelegatedDateTimeField {
    private static final long serialVersionUID = -8869148464118507846L;
    private final Chronology iChronology;
    private transient int iMinValue;
    private final int iSkip;

    public SkipDateTimeField(Chronology chronology, DateTimeField dateTimeField) {
        this(chronology, dateTimeField, 0);
    }

    private Object readResolve() {
        return getType().getField(this.iChronology);
    }

    @Override // org.joda.time.field.DelegatedDateTimeField, org.joda.time.DateTimeField
    public int get(long j8) {
        int i8 = super.get(j8);
        return i8 <= this.iSkip ? i8 - 1 : i8;
    }

    @Override // org.joda.time.field.DelegatedDateTimeField, org.joda.time.DateTimeField
    public int getMinimumValue() {
        return this.iMinValue;
    }

    @Override // org.joda.time.field.DelegatedDateTimeField, org.joda.time.DateTimeField
    public long set(long j8, int i8) {
        FieldUtils.verifyValueBounds(this, i8, this.iMinValue, getMaximumValue());
        int i9 = this.iSkip;
        if (i8 <= i9) {
            if (i8 == i9) {
                throw new IllegalFieldValueException(DateTimeFieldType.year(), Integer.valueOf(i8), (Number) null, (Number) null);
            }
            i8++;
        }
        return super.set(j8, i8);
    }

    public SkipDateTimeField(Chronology chronology, DateTimeField dateTimeField, int i8) {
        super(dateTimeField);
        this.iChronology = chronology;
        int minimumValue = super.getMinimumValue();
        if (minimumValue < i8) {
            this.iMinValue = minimumValue - 1;
        } else if (minimumValue == i8) {
            this.iMinValue = i8 + 1;
        } else {
            this.iMinValue = minimumValue;
        }
        this.iSkip = i8;
    }
}
