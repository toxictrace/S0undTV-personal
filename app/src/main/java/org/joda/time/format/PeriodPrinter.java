package org.joda.time.format;

import java.io.Writer;
import java.util.Locale;
import org.joda.time.ReadablePeriod;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface PeriodPrinter {
    int calculatePrintedLength(ReadablePeriod readablePeriod, Locale locale);

    int countFieldsToPrint(ReadablePeriod readablePeriod, int i8, Locale locale);

    void printTo(Writer writer, ReadablePeriod readablePeriod, Locale locale);

    void printTo(StringBuffer stringBuffer, ReadablePeriod readablePeriod, Locale locale);
}
