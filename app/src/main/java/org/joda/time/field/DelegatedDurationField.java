package org.joda.time.field;

import java.io.Serializable;
import org.joda.time.DurationField;
import org.joda.time.DurationFieldType;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class DelegatedDurationField extends DurationField implements Serializable {
    private static final long serialVersionUID = -5576443481242007829L;
    private final DurationField iField;
    private final DurationFieldType iType;

    protected DelegatedDurationField(DurationField durationField) {
        this(durationField, null);
    }

    @Override // org.joda.time.DurationField
    public long add(long j8, int i8) {
        return this.iField.add(j8, i8);
    }

    public boolean equals(Object obj) {
        if (obj instanceof DelegatedDurationField) {
            DelegatedDurationField delegatedDurationField = (DelegatedDurationField) obj;
            if (this.iField.equals(delegatedDurationField.iField)) {
                DurationFieldType durationFieldType = this.iType;
                DurationFieldType durationFieldType2 = delegatedDurationField.iType;
                if (durationFieldType == null) {
                    if (durationFieldType2 == null) {
                        return true;
                    }
                } else if (durationFieldType.equals(durationFieldType2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // org.joda.time.DurationField
    public int getDifference(long j8, long j9) {
        return this.iField.getDifference(j8, j9);
    }

    @Override // org.joda.time.DurationField
    public long getDifferenceAsLong(long j8, long j9) {
        return this.iField.getDifferenceAsLong(j8, j9);
    }

    @Override // org.joda.time.DurationField
    public long getMillis(int i8) {
        return this.iField.getMillis(i8);
    }

    @Override // org.joda.time.DurationField
    public String getName() {
        return this.iType.getName();
    }

    @Override // org.joda.time.DurationField
    public DurationFieldType getType() {
        return this.iType;
    }

    @Override // org.joda.time.DurationField
    public long getUnitMillis() {
        return this.iField.getUnitMillis();
    }

    @Override // org.joda.time.DurationField
    public int getValue(long j8) {
        return this.iField.getValue(j8);
    }

    @Override // org.joda.time.DurationField
    public long getValueAsLong(long j8) {
        return this.iField.getValueAsLong(j8);
    }

    public final DurationField getWrappedField() {
        return this.iField;
    }

    public int hashCode() {
        int iHashCode = this.iField.hashCode();
        DurationFieldType durationFieldType = this.iType;
        return iHashCode ^ (durationFieldType == null ? 0 : durationFieldType.hashCode());
    }

    @Override // org.joda.time.DurationField
    public boolean isPrecise() {
        return this.iField.isPrecise();
    }

    @Override // org.joda.time.DurationField
    public boolean isSupported() {
        return this.iField.isSupported();
    }

    @Override // org.joda.time.DurationField
    public String toString() {
        if (this.iType == null) {
            return this.iField.toString();
        }
        return "DurationField[" + this.iType + ']';
    }

    protected DelegatedDurationField(DurationField durationField, DurationFieldType durationFieldType) {
        if (durationField == null) {
            throw new IllegalArgumentException("The field must not be null");
        }
        this.iField = durationField;
        this.iType = durationFieldType == null ? durationField.getType() : durationFieldType;
    }

    @Override // org.joda.time.DurationField
    public long add(long j8, long j9) {
        return this.iField.add(j8, j9);
    }

    @Override // java.lang.Comparable
    public int compareTo(DurationField durationField) {
        return this.iField.compareTo(durationField);
    }

    @Override // org.joda.time.DurationField
    public long getMillis(long j8) {
        return this.iField.getMillis(j8);
    }

    @Override // org.joda.time.DurationField
    public int getValue(long j8, long j9) {
        return this.iField.getValue(j8, j9);
    }

    @Override // org.joda.time.DurationField
    public long getValueAsLong(long j8, long j9) {
        return this.iField.getValueAsLong(j8, j9);
    }

    @Override // org.joda.time.DurationField
    public long getMillis(int i8, long j8) {
        return this.iField.getMillis(i8, j8);
    }

    @Override // org.joda.time.DurationField
    public long getMillis(long j8, long j9) {
        return this.iField.getMillis(j8, j9);
    }
}
