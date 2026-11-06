package org.joda.time.field;

import java.io.Serializable;
import org.joda.time.DurationField;
import org.joda.time.DurationFieldType;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class MillisDurationField extends DurationField implements Serializable {
    public static final DurationField INSTANCE = new MillisDurationField();
    private static final long serialVersionUID = 2656707858124633367L;

    private MillisDurationField() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // org.joda.time.DurationField
    public long add(long j8, int i8) {
        return FieldUtils.safeAdd(j8, i8);
    }

    public boolean equals(Object obj) {
        return (obj instanceof MillisDurationField) && getUnitMillis() == ((MillisDurationField) obj).getUnitMillis();
    }

    @Override // org.joda.time.DurationField
    public int getDifference(long j8, long j9) {
        return FieldUtils.safeToInt(FieldUtils.safeSubtract(j8, j9));
    }

    @Override // org.joda.time.DurationField
    public long getDifferenceAsLong(long j8, long j9) {
        return FieldUtils.safeSubtract(j8, j9);
    }

    @Override // org.joda.time.DurationField
    public long getMillis(int i8) {
        return i8;
    }

    @Override // org.joda.time.DurationField
    public String getName() {
        return "millis";
    }

    @Override // org.joda.time.DurationField
    public DurationFieldType getType() {
        return DurationFieldType.millis();
    }

    @Override // org.joda.time.DurationField
    public final long getUnitMillis() {
        return 1L;
    }

    @Override // org.joda.time.DurationField
    public int getValue(long j8) {
        return FieldUtils.safeToInt(j8);
    }

    @Override // org.joda.time.DurationField
    public long getValueAsLong(long j8) {
        return j8;
    }

    public int hashCode() {
        return (int) getUnitMillis();
    }

    @Override // org.joda.time.DurationField
    public final boolean isPrecise() {
        return true;
    }

    @Override // org.joda.time.DurationField
    public boolean isSupported() {
        return true;
    }

    @Override // org.joda.time.DurationField
    public String toString() {
        return "DurationField[millis]";
    }

    @Override // org.joda.time.DurationField
    public long add(long j8, long j9) {
        return FieldUtils.safeAdd(j8, j9);
    }

    @Override // java.lang.Comparable
    public int compareTo(DurationField durationField) {
        long unitMillis = durationField.getUnitMillis();
        long unitMillis2 = getUnitMillis();
        if (unitMillis2 == unitMillis) {
            return 0;
        }
        return unitMillis2 < unitMillis ? -1 : 1;
    }

    @Override // org.joda.time.DurationField
    public long getMillis(int i8, long j8) {
        return i8;
    }

    @Override // org.joda.time.DurationField
    public int getValue(long j8, long j9) {
        return FieldUtils.safeToInt(j8);
    }

    @Override // org.joda.time.DurationField
    public long getValueAsLong(long j8, long j9) {
        return j8;
    }

    @Override // org.joda.time.DurationField
    public long getMillis(long j8) {
        return j8;
    }

    @Override // org.joda.time.DurationField
    public long getMillis(long j8, long j9) {
        return j8;
    }
}
