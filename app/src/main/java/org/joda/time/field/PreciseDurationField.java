package org.joda.time.field;

import org.joda.time.DurationFieldType;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class PreciseDurationField extends BaseDurationField {
    private static final long serialVersionUID = -8346152187724495365L;
    private final long iUnitMillis;

    public PreciseDurationField(DurationFieldType durationFieldType, long j8) {
        super(durationFieldType);
        this.iUnitMillis = j8;
    }

    @Override // org.joda.time.DurationField
    public long add(long j8, int i8) {
        return FieldUtils.safeAdd(j8, ((long) i8) * this.iUnitMillis);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreciseDurationField) {
            PreciseDurationField preciseDurationField = (PreciseDurationField) obj;
            if (getType() == preciseDurationField.getType() && this.iUnitMillis == preciseDurationField.iUnitMillis) {
                return true;
            }
        }
        return false;
    }

    @Override // org.joda.time.DurationField
    public long getDifferenceAsLong(long j8, long j9) {
        return FieldUtils.safeSubtract(j8, j9) / this.iUnitMillis;
    }

    @Override // org.joda.time.DurationField
    public long getMillis(int i8, long j8) {
        return ((long) i8) * this.iUnitMillis;
    }

    @Override // org.joda.time.DurationField
    public final long getUnitMillis() {
        return this.iUnitMillis;
    }

    @Override // org.joda.time.DurationField
    public long getValueAsLong(long j8, long j9) {
        return j8 / this.iUnitMillis;
    }

    public int hashCode() {
        long j8 = this.iUnitMillis;
        return ((int) (j8 ^ (j8 >>> 32))) + getType().hashCode();
    }

    @Override // org.joda.time.DurationField
    public final boolean isPrecise() {
        return true;
    }

    @Override // org.joda.time.DurationField
    public long getMillis(long j8, long j9) {
        return FieldUtils.safeMultiply(j8, this.iUnitMillis);
    }

    @Override // org.joda.time.DurationField
    public long add(long j8, long j9) {
        return FieldUtils.safeAdd(j8, FieldUtils.safeMultiply(j9, this.iUnitMillis));
    }
}
