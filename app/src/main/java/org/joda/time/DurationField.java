package org.joda.time;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DurationField implements Comparable<DurationField> {
    public abstract long add(long j8, int i8);

    public abstract long add(long j8, long j9);

    public abstract int getDifference(long j8, long j9);

    public abstract long getDifferenceAsLong(long j8, long j9);

    public abstract long getMillis(int i8);

    public abstract long getMillis(int i8, long j8);

    public abstract long getMillis(long j8);

    public abstract long getMillis(long j8, long j9);

    public abstract String getName();

    public abstract DurationFieldType getType();

    public abstract long getUnitMillis();

    public abstract int getValue(long j8);

    public abstract int getValue(long j8, long j9);

    public abstract long getValueAsLong(long j8);

    public abstract long getValueAsLong(long j8, long j9);

    public abstract boolean isPrecise();

    public abstract boolean isSupported();

    public long subtract(long j8, int i8) {
        return i8 == Integer.MIN_VALUE ? subtract(j8, i8) : add(j8, -i8);
    }

    public abstract String toString();

    public long subtract(long j8, long j9) {
        if (j9 != Long.MIN_VALUE) {
            return add(j8, -j9);
        }
        throw new ArithmeticException("Long.MIN_VALUE cannot be negated");
    }
}
