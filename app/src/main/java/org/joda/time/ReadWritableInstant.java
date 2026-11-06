package org.joda.time;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface ReadWritableInstant extends ReadableInstant {
    void add(long j8);

    void add(DurationFieldType durationFieldType, int i8);

    void add(ReadableDuration readableDuration);

    void add(ReadableDuration readableDuration, int i8);

    void add(ReadablePeriod readablePeriod);

    void add(ReadablePeriod readablePeriod, int i8);

    void set(DateTimeFieldType dateTimeFieldType, int i8);

    void setChronology(Chronology chronology);

    void setMillis(long j8);

    void setMillis(ReadableInstant readableInstant);

    void setZone(DateTimeZone dateTimeZone);

    void setZoneRetainFields(DateTimeZone dateTimeZone);
}
