package org.joda.time.format;

import java.io.Writer;
import java.util.Locale;
import org.joda.time.Chronology;
import org.joda.time.DateTimeZone;
import org.joda.time.ReadablePartial;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface DateTimePrinter {
    int estimatePrintedLength();

    void printTo(Writer writer, long j8, Chronology chronology, int i8, DateTimeZone dateTimeZone, Locale locale);

    void printTo(Writer writer, ReadablePartial readablePartial, Locale locale);

    void printTo(StringBuffer stringBuffer, long j8, Chronology chronology, int i8, DateTimeZone dateTimeZone, Locale locale);

    void printTo(StringBuffer stringBuffer, ReadablePartial readablePartial, Locale locale);
}
