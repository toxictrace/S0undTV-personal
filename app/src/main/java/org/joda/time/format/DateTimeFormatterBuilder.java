package org.joda.time.format;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.Chronology;
import org.joda.time.DateTimeConstants;
import org.joda.time.DateTimeField;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeUtils;
import org.joda.time.DateTimeZone;
import org.joda.time.MutableDateTime;
import org.joda.time.ReadablePartial;
import org.joda.time.field.MillisDurationField;
import org.joda.time.field.PreciseDateTimeField;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class DateTimeFormatterBuilder {
    private ArrayList<Object> iElementPairs = new ArrayList<>();
    private Object iFormatter;

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class CharacterLiteral implements InternalPrinter, InternalParser {
        private final char iValue;

        CharacterLiteral(char c9) {
            this.iValue = c9;
        }

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return 1;
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return 1;
        }

        @Override // org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i8) {
            char upperCase;
            char upperCase2;
            if (i8 >= charSequence.length()) {
                return ~i8;
            }
            char cCharAt = charSequence.charAt(i8);
            char c9 = this.iValue;
            return (cCharAt == c9 || (upperCase = Character.toUpperCase(cCharAt)) == (upperCase2 = Character.toUpperCase(c9)) || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)) ? i8 + 1 : ~i8;
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j8, Chronology chronology, int i8, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            appendable.append(this.iValue);
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) throws IOException {
            appendable.append(this.iValue);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class FixedNumber extends PaddedNumber {
        protected FixedNumber(DateTimeFieldType dateTimeFieldType, int i8, boolean z8) {
            super(dateTimeFieldType, i8, z8, i8);
        }

        @Override // org.joda.time.format.DateTimeFormatterBuilder.NumberFormatter, org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i8) {
            int i9;
            char cCharAt;
            int into = super.parseInto(dateTimeParserBucket, charSequence, i8);
            if (into < 0 || into == (i9 = this.iMaxParsedDigits + i8)) {
                return into;
            }
            if (this.iSigned && ((cCharAt = charSequence.charAt(i8)) == '-' || cCharAt == '+')) {
                i9++;
            }
            if (into > i9) {
                return ~(i9 + 1);
            }
            return into < i9 ? ~into : into;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class Fraction implements InternalPrinter, InternalParser {
        private final DateTimeFieldType iFieldType;
        protected int iMaxDigits;
        protected int iMinDigits;

        protected Fraction(DateTimeFieldType dateTimeFieldType, int i8, int i9) {
            this.iFieldType = dateTimeFieldType;
            i9 = i9 > 18 ? 18 : i9;
            this.iMinDigits = i8;
            this.iMaxDigits = i9;
        }

        private long[] getFractionData(long j8, DateTimeField dateTimeField) {
            long j9;
            long unitMillis = dateTimeField.getDurationField().getUnitMillis();
            int i8 = this.iMaxDigits;
            while (true) {
                switch (i8) {
                    case 1:
                        j9 = 10;
                        break;
                    case 2:
                        j9 = 100;
                        break;
                    case 3:
                        j9 = 1000;
                        break;
                    case 4:
                        j9 = 10000;
                        break;
                    case 5:
                        j9 = 100000;
                        break;
                    case 6:
                        j9 = 1000000;
                        break;
                    case 7:
                        j9 = 10000000;
                        break;
                    case 8:
                        j9 = 100000000;
                        break;
                    case DateTimeConstants.SEPTEMBER /* 9 */:
                        j9 = 1000000000;
                        break;
                    case DateTimeConstants.OCTOBER /* 10 */:
                        j9 = 10000000000L;
                        break;
                    case DateTimeConstants.NOVEMBER /* 11 */:
                        j9 = 100000000000L;
                        break;
                    case DateTimeConstants.DECEMBER /* 12 */:
                        j9 = 1000000000000L;
                        break;
                    case 13:
                        j9 = 10000000000000L;
                        break;
                    case 14:
                        j9 = 100000000000000L;
                        break;
                    case 15:
                        j9 = 1000000000000000L;
                        break;
                    case 16:
                        j9 = 10000000000000000L;
                        break;
                    case 17:
                        j9 = 100000000000000000L;
                        break;
                    case 18:
                        j9 = 1000000000000000000L;
                        break;
                    default:
                        j9 = 1;
                        break;
                }
                if ((unitMillis * j9) / j9 == unitMillis) {
                    return new long[]{(j8 * j9) / unitMillis, i8};
                }
                i8--;
            }
        }

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return this.iMaxDigits;
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return this.iMaxDigits;
        }

        @Override // org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i8) {
            DateTimeField field = this.iFieldType.getField(dateTimeParserBucket.getChronology());
            int iMin = Math.min(this.iMaxDigits, charSequence.length() - i8);
            long unitMillis = field.getDurationField().getUnitMillis() * 10;
            long j8 = 0;
            int i9 = 0;
            while (i9 < iMin) {
                char cCharAt = charSequence.charAt(i8 + i9);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                i9++;
                unitMillis /= 10;
                j8 += ((long) (cCharAt - '0')) * unitMillis;
            }
            long j9 = j8 / 10;
            if (i9 == 0) {
                return ~i8;
            }
            if (j9 > 2147483647L) {
                return ~i8;
            }
            dateTimeParserBucket.saveField(new PreciseDateTimeField(DateTimeFieldType.millisOfSecond(), MillisDurationField.INSTANCE, field.getDurationField()), (int) j9);
            return i8 + i9;
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j8, Chronology chronology, int i8, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            printTo(appendable, j8, chronology);
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) throws IOException {
            printTo(appendable, readablePartial.getChronology().set(readablePartial, 0L), readablePartial.getChronology());
        }

        protected void printTo(Appendable appendable, long j8, Chronology chronology) throws IOException {
            String string;
            DateTimeField field = this.iFieldType.getField(chronology);
            int i8 = this.iMinDigits;
            try {
                long jRemainder = field.remainder(j8);
                if (jRemainder != 0) {
                    long[] fractionData = getFractionData(jRemainder, field);
                    long j9 = fractionData[0];
                    int i9 = (int) fractionData[1];
                    if ((2147483647L & j9) == j9) {
                        string = Integer.toString((int) j9);
                    } else {
                        string = Long.toString(j9);
                    }
                    int length = string.length();
                    while (length < i9) {
                        appendable.append('0');
                        i8--;
                        i9--;
                    }
                    if (i8 < i9) {
                        while (i8 < i9 && length > 1 && string.charAt(length - 1) == '0') {
                            i9--;
                            length--;
                        }
                        if (length < string.length()) {
                            for (int i10 = 0; i10 < length; i10++) {
                                appendable.append(string.charAt(i10));
                            }
                            return;
                        }
                    }
                    appendable.append(string);
                    return;
                }
                while (true) {
                    i8--;
                    if (i8 < 0) {
                        return;
                    } else {
                        appendable.append('0');
                    }
                }
            } catch (RuntimeException unused) {
                DateTimeFormatterBuilder.appendUnknownString(appendable, i8);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class MatchingParser implements InternalParser {
        private final int iParsedLengthEstimate;
        private final InternalParser[] iParsers;

        MatchingParser(InternalParser[] internalParserArr) {
            int iEstimateParsedLength;
            this.iParsers = internalParserArr;
            int length = internalParserArr.length;
            int i8 = 0;
            while (true) {
                length--;
                if (length < 0) {
                    this.iParsedLengthEstimate = i8;
                    return;
                }
                InternalParser internalParser = internalParserArr[length];
                if (internalParser != null && (iEstimateParsedLength = internalParser.estimateParsedLength()) > i8) {
                    i8 = iEstimateParsedLength;
                }
            }
        }

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return this.iParsedLengthEstimate;
        }

        @Override // org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i8) {
            int i9;
            int i10;
            InternalParser[] internalParserArr = this.iParsers;
            int length = internalParserArr.length;
            Object objSaveState = dateTimeParserBucket.saveState();
            boolean z8 = false;
            Object objSaveState2 = null;
            int i11 = i8;
            int i12 = i11;
            for (int i13 = 0; i13 < length; i13++) {
                InternalParser internalParser = internalParserArr[i13];
                if (internalParser == null) {
                    if (i11 > i8) {
                        z8 = true;
                        break;
                    }
                    return i8;
                }
                int into = internalParser.parseInto(dateTimeParserBucket, charSequence, i8);
                if (into >= i8) {
                    if (into <= i11) {
                        continue;
                    } else {
                        if (into >= charSequence.length() || (i10 = i13 + 1) >= length || internalParserArr[i10] == null) {
                            return into;
                        }
                        objSaveState2 = dateTimeParserBucket.saveState();
                        i11 = into;
                    }
                } else if (into < 0 && (i9 = ~into) > i12) {
                    i12 = i9;
                }
                dateTimeParserBucket.restoreState(objSaveState);
            }
            if (i11 <= i8 && (i11 != i8 || !z8)) {
                return ~i12;
            }
            if (objSaveState2 != null) {
                dateTimeParserBucket.restoreState(objSaveState2);
            }
            return i11;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class NumberFormatter implements InternalPrinter, InternalParser {
        protected final DateTimeFieldType iFieldType;
        protected final int iMaxParsedDigits;
        protected final boolean iSigned;

        NumberFormatter(DateTimeFieldType dateTimeFieldType, int i8, boolean z8) {
            this.iFieldType = dateTimeFieldType;
            this.iMaxParsedDigits = i8;
            this.iSigned = z8;
        }

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return this.iMaxParsedDigits;
        }

        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i8) {
            int i9;
            int i10;
            char cCharAt;
            int iMin = Math.min(this.iMaxParsedDigits, charSequence.length() - i8);
            int i11 = 0;
            boolean z8 = false;
            boolean z9 = false;
            while (i11 < iMin) {
                int i12 = i8 + i11;
                char cCharAt2 = charSequence.charAt(i12);
                if (i11 == 0 && ((cCharAt2 == '-' || cCharAt2 == '+') && this.iSigned)) {
                    boolean z10 = cCharAt2 == '-';
                    boolean z11 = cCharAt2 == '+';
                    int i13 = i11 + 1;
                    if (i13 >= iMin || (cCharAt = charSequence.charAt(i12 + 1)) < '0' || cCharAt > '9') {
                        boolean z12 = z10;
                        z9 = z11;
                        z8 = z12;
                        break;
                    }
                    iMin = Math.min(iMin + 1, charSequence.length() - i8);
                    boolean z13 = z10;
                    z9 = z11;
                    z8 = z13;
                    i11 = i13;
                } else {
                    if (cCharAt2 < '0' || cCharAt2 > '9') {
                        break;
                    }
                    i11++;
                }
            }
            if (i11 == 0) {
                return ~i8;
            }
            if (i11 < 9) {
                int i14 = (z8 || z9) ? i8 + 1 : i8;
                int i15 = i14 + 1;
                try {
                    int iCharAt = charSequence.charAt(i14) - '0';
                    i9 = i8 + i11;
                    while (i15 < i9) {
                        int i16 = (iCharAt << 3) + (iCharAt << 1);
                        int i17 = i15 + 1;
                        int iCharAt2 = (i16 + charSequence.charAt(i15)) - 48;
                        i15 = i17;
                        iCharAt = iCharAt2;
                    }
                    i10 = z8 ? -iCharAt : iCharAt;
                } catch (StringIndexOutOfBoundsException unused) {
                    return ~i8;
                }
            } else if (z9) {
                i9 = i8 + i11;
                i10 = Integer.parseInt(charSequence.subSequence(i8 + 1, i9).toString());
            } else {
                int i18 = i8 + i11;
                i10 = Integer.parseInt(charSequence.subSequence(i8, i18).toString());
                i9 = i18;
            }
            dateTimeParserBucket.saveField(this.iFieldType, i10);
            return i9;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class StringLiteral implements InternalPrinter, InternalParser {
        private final String iValue;

        StringLiteral(String str) {
            this.iValue = str;
        }

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return this.iValue.length();
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return this.iValue.length();
        }

        @Override // org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i8) {
            return DateTimeFormatterBuilder.csStartsWithIgnoreCase(charSequence, i8, this.iValue) ? i8 + this.iValue.length() : ~i8;
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j8, Chronology chronology, int i8, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            appendable.append(this.iValue);
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) throws IOException {
            appendable.append(this.iValue);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    enum TimeZoneId implements InternalPrinter, InternalParser {
        INSTANCE;

        private static final List<String> ALL_IDS;
        private static final List<String> BASE_GROUPED_IDS = new ArrayList();
        private static final Map<String, List<String>> GROUPED_IDS;
        static final int MAX_LENGTH;
        static final int MAX_PREFIX_LENGTH;

        static {
            ArrayList arrayList = new ArrayList(DateTimeZone.getAvailableIDs());
            ALL_IDS = arrayList;
            Collections.sort(arrayList);
            GROUPED_IDS = new HashMap();
            int size = arrayList.size();
            int iMax = 0;
            int iMax2 = 0;
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                String str = (String) obj;
                int iIndexOf = str.indexOf(47);
                if (iIndexOf >= 0) {
                    iIndexOf = iIndexOf < str.length() ? iIndexOf + 1 : iIndexOf;
                    iMax2 = Math.max(iMax2, iIndexOf);
                    String strSubstring = str.substring(0, iIndexOf + 1);
                    String strSubstring2 = str.substring(iIndexOf);
                    Map<String, List<String>> map = GROUPED_IDS;
                    if (!map.containsKey(strSubstring)) {
                        map.put(strSubstring, new ArrayList());
                    }
                    map.get(strSubstring).add(strSubstring2);
                } else {
                    BASE_GROUPED_IDS.add(str);
                }
                iMax = Math.max(iMax, str.length());
            }
            MAX_LENGTH = iMax;
            MAX_PREFIX_LENGTH = iMax2;
        }

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return MAX_LENGTH;
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return MAX_LENGTH;
        }

        @Override // org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i8) {
            String string;
            int length;
            List<String> list = BASE_GROUPED_IDS;
            int length2 = charSequence.length();
            int iMin = Math.min(length2, MAX_PREFIX_LENGTH + i8);
            int i9 = i8;
            while (true) {
                if (i9 >= iMin) {
                    string = "";
                    length = i8;
                    break;
                }
                if (charSequence.charAt(i9) == '/') {
                    int i10 = i9 + 1;
                    string = charSequence.subSequence(i8, i10).toString();
                    length = string.length() + i8;
                    list = GROUPED_IDS.get(i9 < length2 - 1 ? string + charSequence.charAt(i10) : string);
                    if (list != null) {
                        break;
                    }
                    return ~i8;
                }
                i9++;
            }
            String str = null;
            for (int i11 = 0; i11 < list.size(); i11++) {
                String str2 = list.get(i11);
                if (DateTimeFormatterBuilder.csStartsWith(charSequence, length, str2) && (str == null || str2.length() > str.length())) {
                    str = str2;
                }
            }
            if (str == null) {
                return ~i8;
            }
            dateTimeParserBucket.setZone(DateTimeZone.forID(string + str));
            return length + str.length();
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) {
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j8, Chronology chronology, int i8, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            appendable.append(dateTimeZone != null ? dateTimeZone.getID() : "");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class TimeZoneName implements InternalPrinter, InternalParser {
        static final int LONG_NAME = 0;
        static final int SHORT_NAME = 1;
        private final Map<String, DateTimeZone> iParseLookup;
        private final int iType;

        TimeZoneName(int i8, Map<String, DateTimeZone> map) {
            this.iType = i8;
            this.iParseLookup = map;
        }

        private String print(long j8, DateTimeZone dateTimeZone, Locale locale) {
            if (dateTimeZone == null) {
                return "";
            }
            int i8 = this.iType;
            if (i8 != 0) {
                return i8 != 1 ? "" : dateTimeZone.getShortName(j8, locale);
            }
            return dateTimeZone.getName(j8, locale);
        }

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return this.iType == 1 ? 4 : 20;
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return this.iType == 1 ? 4 : 20;
        }

        @Override // org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i8) {
            Map<String, DateTimeZone> defaultTimeZoneNames = this.iParseLookup;
            if (defaultTimeZoneNames == null) {
                defaultTimeZoneNames = DateTimeUtils.getDefaultTimeZoneNames();
            }
            String str = null;
            for (String str2 : defaultTimeZoneNames.keySet()) {
                if (DateTimeFormatterBuilder.csStartsWith(charSequence, i8, str2) && (str == null || str2.length() > str.length())) {
                    str = str2;
                }
            }
            if (str == null) {
                return ~i8;
            }
            dateTimeParserBucket.setZone(defaultTimeZoneNames.get(str));
            return i8 + str.length();
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) {
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j8, Chronology chronology, int i8, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            appendable.append(print(j8 - ((long) i8), dateTimeZone, locale));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class TimeZoneOffset implements InternalPrinter, InternalParser {
        private final int iMaxFields;
        private final int iMinFields;
        private final boolean iShowSeparators;
        private final String iZeroOffsetParseText;
        private final String iZeroOffsetPrintText;

        TimeZoneOffset(String str, String str2, boolean z8, int i8, int i9) {
            this.iZeroOffsetPrintText = str;
            this.iZeroOffsetParseText = str2;
            this.iShowSeparators = z8;
            if (i8 <= 0 || i9 < i8) {
                throw new IllegalArgumentException();
            }
            if (i8 > 4) {
                i8 = 4;
                i9 = 4;
            }
            this.iMinFields = i8;
            this.iMaxFields = i9;
        }

        private int digitCount(CharSequence charSequence, int i8, int i9) {
            int i10 = 0;
            for (int iMin = Math.min(charSequence.length() - i8, i9); iMin > 0; iMin--) {
                char cCharAt = charSequence.charAt(i8 + i10);
                if (cCharAt < '0' || cCharAt > '9') {
                    break;
                }
                i10++;
            }
            return i10;
        }

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return estimatePrintedLength();
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            int i8 = this.iMinFields;
            int i9 = (i8 + 1) << 1;
            if (this.iShowSeparators) {
                i9 += i8 - 1;
            }
            String str = this.iZeroOffsetPrintText;
            return (str == null || str.length() <= i9) ? i9 : this.iZeroOffsetPrintText.length();
        }

        /* JADX WARN: Code duplicated, block: B:60:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:82:0x00e8  */
        @Override // org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i8) {
            boolean z8;
            char cCharAt;
            boolean z9 = false;
            int length = charSequence.length() - i8;
            String str = this.iZeroOffsetParseText;
            if (str != null) {
                if (str.length() == 0) {
                    if (length <= 0 || ((cCharAt = charSequence.charAt(i8)) != '-' && cCharAt != '+')) {
                        dateTimeParserBucket.setOffset((Integer) 0);
                        return i8;
                    }
                } else if (DateTimeFormatterBuilder.csStartsWithIgnoreCase(charSequence, i8, this.iZeroOffsetParseText)) {
                    dateTimeParserBucket.setOffset((Integer) 0);
                    return i8 + this.iZeroOffsetParseText.length();
                }
            }
            if (length <= 1) {
                return ~i8;
            }
            char cCharAt2 = charSequence.charAt(i8);
            if (cCharAt2 == '-') {
                z8 = true;
            } else {
                if (cCharAt2 != '+') {
                    return ~i8;
                }
                z8 = false;
            }
            int i9 = i8 + 1;
            if (digitCount(charSequence, i9, 2) < 2) {
                return ~i9;
            }
            int twoDigits = FormatUtils.parseTwoDigits(charSequence, i9);
            if (twoDigits > 23) {
                return ~i9;
            }
            int iCharAt = twoDigits * DateTimeConstants.MILLIS_PER_HOUR;
            int i10 = length - 3;
            int i11 = i8 + 3;
            if (i10 > 0) {
                char cCharAt3 = charSequence.charAt(i11);
                if (cCharAt3 == ':') {
                    i10 = length - 4;
                    i11 = i8 + 4;
                    z9 = true;
                } else if (cCharAt3 >= '0' && cCharAt3 <= '9') {
                }
                int iDigitCount = digitCount(charSequence, i11, 2);
                if (iDigitCount != 0 || z9) {
                    if (iDigitCount < 2) {
                        return ~i11;
                    }
                    int twoDigits2 = FormatUtils.parseTwoDigits(charSequence, i11);
                    if (twoDigits2 > 59) {
                        return ~i11;
                    }
                    iCharAt += twoDigits2 * DateTimeConstants.MILLIS_PER_MINUTE;
                    int i12 = i10 - 2;
                    int i13 = i11 + 2;
                    if (i12 > 0) {
                        if (!z9) {
                            i11 = i13;
                        } else if (charSequence.charAt(i13) != ':') {
                            i11 = i13;
                        } else {
                            i12 = i10 - 3;
                            i11 += 3;
                        }
                        int iDigitCount2 = digitCount(charSequence, i11, 2);
                        if (iDigitCount2 != 0 || z9) {
                            if (iDigitCount2 < 2) {
                                return ~i11;
                            }
                            int twoDigits3 = FormatUtils.parseTwoDigits(charSequence, i11);
                            if (twoDigits3 > 59) {
                                return ~i11;
                            }
                            iCharAt += twoDigits3 * DateTimeConstants.MILLIS_PER_SECOND;
                            int i14 = i11 + 2;
                            if (i12 - 2 > 0) {
                                if (!z9) {
                                    i11 = i14;
                                } else if (charSequence.charAt(i14) == '.' || charSequence.charAt(i14) == ',') {
                                    i11 += 3;
                                } else {
                                    i11 = i14;
                                }
                                int iDigitCount3 = digitCount(charSequence, i11, 3);
                                if (iDigitCount3 != 0 || z9) {
                                    if (iDigitCount3 < 1) {
                                        return ~i11;
                                    }
                                    int i15 = i11 + 1;
                                    iCharAt += (charSequence.charAt(i11) - '0') * 100;
                                    if (iDigitCount3 > 1) {
                                        int i16 = i11 + 2;
                                        iCharAt += (charSequence.charAt(i15) - '0') * 10;
                                        if (iDigitCount3 > 2) {
                                            i11 += 3;
                                            iCharAt += charSequence.charAt(i16) - '0';
                                        } else {
                                            i11 = i16;
                                        }
                                    } else {
                                        i11 = i15;
                                    }
                                }
                            } else {
                                i11 = i14;
                            }
                        }
                    } else {
                        i11 = i13;
                    }
                }
            }
            if (z8) {
                iCharAt = -iCharAt;
            }
            dateTimeParserBucket.setOffset(Integer.valueOf(iCharAt));
            return i11;
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) {
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j8, Chronology chronology, int i8, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            String str;
            if (dateTimeZone == null) {
                return;
            }
            if (i8 == 0 && (str = this.iZeroOffsetPrintText) != null) {
                appendable.append(str);
                return;
            }
            if (i8 >= 0) {
                appendable.append('+');
            } else {
                appendable.append('-');
                i8 = -i8;
            }
            int i9 = i8 / DateTimeConstants.MILLIS_PER_HOUR;
            FormatUtils.appendPaddedInteger(appendable, i9, 2);
            if (this.iMaxFields == 1) {
                return;
            }
            int i10 = i8 - (i9 * DateTimeConstants.MILLIS_PER_HOUR);
            if (i10 != 0 || this.iMinFields > 1) {
                int i11 = i10 / DateTimeConstants.MILLIS_PER_MINUTE;
                if (this.iShowSeparators) {
                    appendable.append(':');
                }
                FormatUtils.appendPaddedInteger(appendable, i11, 2);
                if (this.iMaxFields == 2) {
                    return;
                }
                int i12 = i10 - (i11 * DateTimeConstants.MILLIS_PER_MINUTE);
                if (i12 != 0 || this.iMinFields > 2) {
                    int i13 = i12 / DateTimeConstants.MILLIS_PER_SECOND;
                    if (this.iShowSeparators) {
                        appendable.append(':');
                    }
                    FormatUtils.appendPaddedInteger(appendable, i13, 2);
                    if (this.iMaxFields == 3) {
                        return;
                    }
                    int i14 = i12 - (i13 * DateTimeConstants.MILLIS_PER_SECOND);
                    if (i14 != 0 || this.iMinFields > 3) {
                        if (this.iShowSeparators) {
                            appendable.append('.');
                        }
                        FormatUtils.appendPaddedInteger(appendable, i14, 3);
                    }
                }
            }
        }
    }

    private DateTimeFormatterBuilder append0(Object obj) {
        this.iFormatter = null;
        this.iElementPairs.add(obj);
        this.iElementPairs.add(obj);
        return this;
    }

    static void appendUnknownString(Appendable appendable, int i8) throws IOException {
        while (true) {
            i8--;
            if (i8 < 0) {
                return;
            } else {
                appendable.append((char) 65533);
            }
        }
    }

    private void checkParser(DateTimeParser dateTimeParser) {
        if (dateTimeParser == null) {
            throw new IllegalArgumentException("No parser supplied");
        }
    }

    private void checkPrinter(DateTimePrinter dateTimePrinter) {
        if (dateTimePrinter == null) {
            throw new IllegalArgumentException("No printer supplied");
        }
    }

    static boolean csStartsWith(CharSequence charSequence, int i8, String str) {
        int length = str.length();
        if (charSequence.length() - i8 < length) {
            return false;
        }
        for (int i9 = 0; i9 < length; i9++) {
            if (charSequence.charAt(i8 + i9) != str.charAt(i9)) {
                return false;
            }
        }
        return true;
    }

    static boolean csStartsWithIgnoreCase(CharSequence charSequence, int i8, String str) {
        char upperCase;
        char upperCase2;
        int length = str.length();
        if (charSequence.length() - i8 < length) {
            return false;
        }
        for (int i9 = 0; i9 < length; i9++) {
            char cCharAt = charSequence.charAt(i8 + i9);
            char cCharAt2 = str.charAt(i9);
            if (cCharAt != cCharAt2 && (upperCase = Character.toUpperCase(cCharAt)) != (upperCase2 = Character.toUpperCase(cCharAt2)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)) {
                return false;
            }
        }
        return true;
    }

    private Object getFormatter() {
        Object composite = this.iFormatter;
        if (composite == null) {
            if (this.iElementPairs.size() == 2) {
                Object obj = this.iElementPairs.get(0);
                Object obj2 = this.iElementPairs.get(1);
                if (obj == null) {
                    composite = obj2;
                } else if (obj == obj2 || obj2 == null) {
                    composite = obj;
                }
            }
            if (composite == null) {
                composite = new Composite(this.iElementPairs);
            }
            this.iFormatter = composite;
        }
        return composite;
    }

    private boolean isFormatter(Object obj) {
        return isPrinter(obj) || isParser(obj);
    }

    private boolean isParser(Object obj) {
        if (!(obj instanceof InternalParser)) {
            return false;
        }
        if (obj instanceof Composite) {
            return ((Composite) obj).isParser();
        }
        return true;
    }

    private boolean isPrinter(Object obj) {
        if (!(obj instanceof InternalPrinter)) {
            return false;
        }
        if (obj instanceof Composite) {
            return ((Composite) obj).isPrinter();
        }
        return true;
    }

    public DateTimeFormatterBuilder append(DateTimeFormatter dateTimeFormatter) {
        if (dateTimeFormatter != null) {
            return append0(dateTimeFormatter.getPrinter0(), dateTimeFormatter.getParser0());
        }
        throw new IllegalArgumentException("No formatter supplied");
    }

    public DateTimeFormatterBuilder appendCenturyOfEra(int i8, int i9) {
        return appendSignedDecimal(DateTimeFieldType.centuryOfEra(), i8, i9);
    }

    public DateTimeFormatterBuilder appendClockhourOfDay(int i8) {
        return appendDecimal(DateTimeFieldType.clockhourOfDay(), i8, 2);
    }

    public DateTimeFormatterBuilder appendClockhourOfHalfday(int i8) {
        return appendDecimal(DateTimeFieldType.clockhourOfHalfday(), i8, 2);
    }

    public DateTimeFormatterBuilder appendDayOfMonth(int i8) {
        return appendDecimal(DateTimeFieldType.dayOfMonth(), i8, 2);
    }

    public DateTimeFormatterBuilder appendDayOfWeek(int i8) {
        return appendDecimal(DateTimeFieldType.dayOfWeek(), i8, 1);
    }

    public DateTimeFormatterBuilder appendDayOfWeekShortText() {
        return appendShortText(DateTimeFieldType.dayOfWeek());
    }

    public DateTimeFormatterBuilder appendDayOfWeekText() {
        return appendText(DateTimeFieldType.dayOfWeek());
    }

    public DateTimeFormatterBuilder appendDayOfYear(int i8) {
        return appendDecimal(DateTimeFieldType.dayOfYear(), i8, 3);
    }

    public DateTimeFormatterBuilder appendDecimal(DateTimeFieldType dateTimeFieldType, int i8, int i9) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i9 < i8) {
            i9 = i8;
        }
        if (i8 < 0 || i9 <= 0) {
            throw new IllegalArgumentException();
        }
        return i8 <= 1 ? append0(new UnpaddedNumber(dateTimeFieldType, i9, false)) : append0(new PaddedNumber(dateTimeFieldType, i9, false, i8));
    }

    public DateTimeFormatterBuilder appendEraText() {
        return appendText(DateTimeFieldType.era());
    }

    public DateTimeFormatterBuilder appendFixedDecimal(DateTimeFieldType dateTimeFieldType, int i8) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i8 > 0) {
            return append0(new FixedNumber(dateTimeFieldType, i8, false));
        }
        throw new IllegalArgumentException("Illegal number of digits: " + i8);
    }

    public DateTimeFormatterBuilder appendFixedSignedDecimal(DateTimeFieldType dateTimeFieldType, int i8) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i8 > 0) {
            return append0(new FixedNumber(dateTimeFieldType, i8, true));
        }
        throw new IllegalArgumentException("Illegal number of digits: " + i8);
    }

    public DateTimeFormatterBuilder appendFraction(DateTimeFieldType dateTimeFieldType, int i8, int i9) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i9 < i8) {
            i9 = i8;
        }
        if (i8 < 0 || i9 <= 0) {
            throw new IllegalArgumentException();
        }
        return append0(new Fraction(dateTimeFieldType, i8, i9));
    }

    public DateTimeFormatterBuilder appendFractionOfDay(int i8, int i9) {
        return appendFraction(DateTimeFieldType.dayOfYear(), i8, i9);
    }

    public DateTimeFormatterBuilder appendFractionOfHour(int i8, int i9) {
        return appendFraction(DateTimeFieldType.hourOfDay(), i8, i9);
    }

    public DateTimeFormatterBuilder appendFractionOfMinute(int i8, int i9) {
        return appendFraction(DateTimeFieldType.minuteOfDay(), i8, i9);
    }

    public DateTimeFormatterBuilder appendFractionOfSecond(int i8, int i9) {
        return appendFraction(DateTimeFieldType.secondOfDay(), i8, i9);
    }

    public DateTimeFormatterBuilder appendHalfdayOfDayText() {
        return appendText(DateTimeFieldType.halfdayOfDay());
    }

    public DateTimeFormatterBuilder appendHourOfDay(int i8) {
        return appendDecimal(DateTimeFieldType.hourOfDay(), i8, 2);
    }

    public DateTimeFormatterBuilder appendHourOfHalfday(int i8) {
        return appendDecimal(DateTimeFieldType.hourOfHalfday(), i8, 2);
    }

    public DateTimeFormatterBuilder appendLiteral(char c9) {
        return append0(new CharacterLiteral(c9));
    }

    public DateTimeFormatterBuilder appendMillisOfDay(int i8) {
        return appendDecimal(DateTimeFieldType.millisOfDay(), i8, 8);
    }

    public DateTimeFormatterBuilder appendMillisOfSecond(int i8) {
        return appendDecimal(DateTimeFieldType.millisOfSecond(), i8, 3);
    }

    public DateTimeFormatterBuilder appendMinuteOfDay(int i8) {
        return appendDecimal(DateTimeFieldType.minuteOfDay(), i8, 4);
    }

    public DateTimeFormatterBuilder appendMinuteOfHour(int i8) {
        return appendDecimal(DateTimeFieldType.minuteOfHour(), i8, 2);
    }

    public DateTimeFormatterBuilder appendMonthOfYear(int i8) {
        return appendDecimal(DateTimeFieldType.monthOfYear(), i8, 2);
    }

    public DateTimeFormatterBuilder appendMonthOfYearShortText() {
        return appendShortText(DateTimeFieldType.monthOfYear());
    }

    public DateTimeFormatterBuilder appendMonthOfYearText() {
        return appendText(DateTimeFieldType.monthOfYear());
    }

    public DateTimeFormatterBuilder appendOptional(DateTimeParser dateTimeParser) {
        checkParser(dateTimeParser);
        return append0(null, new MatchingParser(new InternalParser[]{DateTimeParserInternalParser.m32675of(dateTimeParser), null}));
    }

    public DateTimeFormatterBuilder appendPattern(String str) {
        DateTimeFormat.appendPatternTo(this, str);
        return this;
    }

    public DateTimeFormatterBuilder appendSecondOfDay(int i8) {
        return appendDecimal(DateTimeFieldType.secondOfDay(), i8, 5);
    }

    public DateTimeFormatterBuilder appendSecondOfMinute(int i8) {
        return appendDecimal(DateTimeFieldType.secondOfMinute(), i8, 2);
    }

    public DateTimeFormatterBuilder appendShortText(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType != null) {
            return append0(new TextField(dateTimeFieldType, true));
        }
        throw new IllegalArgumentException("Field type must not be null");
    }

    public DateTimeFormatterBuilder appendSignedDecimal(DateTimeFieldType dateTimeFieldType, int i8, int i9) {
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("Field type must not be null");
        }
        if (i9 < i8) {
            i9 = i8;
        }
        if (i8 < 0 || i9 <= 0) {
            throw new IllegalArgumentException();
        }
        return i8 <= 1 ? append0(new UnpaddedNumber(dateTimeFieldType, i9, true)) : append0(new PaddedNumber(dateTimeFieldType, i9, true, i8));
    }

    public DateTimeFormatterBuilder appendText(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType != null) {
            return append0(new TextField(dateTimeFieldType, false));
        }
        throw new IllegalArgumentException("Field type must not be null");
    }

    public DateTimeFormatterBuilder appendTimeZoneId() {
        TimeZoneId timeZoneId = TimeZoneId.INSTANCE;
        return append0(timeZoneId, timeZoneId);
    }

    public DateTimeFormatterBuilder appendTimeZoneName() {
        return append0(new TimeZoneName(0, null), null);
    }

    public DateTimeFormatterBuilder appendTimeZoneOffset(String str, boolean z8, int i8, int i9) {
        return append0(new TimeZoneOffset(str, str, z8, i8, i9));
    }

    public DateTimeFormatterBuilder appendTimeZoneShortName() {
        return append0(new TimeZoneName(1, null), null);
    }

    public DateTimeFormatterBuilder appendTwoDigitWeekyear(int i8) {
        return appendTwoDigitWeekyear(i8, false);
    }

    public DateTimeFormatterBuilder appendTwoDigitYear(int i8) {
        return appendTwoDigitYear(i8, false);
    }

    public DateTimeFormatterBuilder appendWeekOfWeekyear(int i8) {
        return appendDecimal(DateTimeFieldType.weekOfWeekyear(), i8, 2);
    }

    public DateTimeFormatterBuilder appendWeekyear(int i8, int i9) {
        return appendSignedDecimal(DateTimeFieldType.weekyear(), i8, i9);
    }

    public DateTimeFormatterBuilder appendYear(int i8, int i9) {
        return appendSignedDecimal(DateTimeFieldType.year(), i8, i9);
    }

    public DateTimeFormatterBuilder appendYearOfCentury(int i8, int i9) {
        return appendDecimal(DateTimeFieldType.yearOfCentury(), i8, i9);
    }

    public DateTimeFormatterBuilder appendYearOfEra(int i8, int i9) {
        return appendDecimal(DateTimeFieldType.yearOfEra(), i8, i9);
    }

    public boolean canBuildFormatter() {
        return isFormatter(getFormatter());
    }

    public boolean canBuildParser() {
        return isParser(getFormatter());
    }

    public boolean canBuildPrinter() {
        return isPrinter(getFormatter());
    }

    public void clear() {
        this.iFormatter = null;
        this.iElementPairs.clear();
    }

    public DateTimeFormatter toFormatter() {
        Object formatter = getFormatter();
        InternalPrinter internalPrinter = isPrinter(formatter) ? (InternalPrinter) formatter : null;
        InternalParser internalParser = isParser(formatter) ? (InternalParser) formatter : null;
        if (internalPrinter == null && internalParser == null) {
            throw new UnsupportedOperationException("Both printing and parsing not supported");
        }
        return new DateTimeFormatter(internalPrinter, internalParser);
    }

    public DateTimeParser toParser() {
        Object formatter = getFormatter();
        if (isParser(formatter)) {
            return InternalParserDateTimeParser.m32677of((InternalParser) formatter);
        }
        throw new UnsupportedOperationException("Parsing is not supported");
    }

    public DateTimePrinter toPrinter() {
        Object formatter = getFormatter();
        if (isPrinter(formatter)) {
            return InternalPrinterDateTimePrinter.m32678of((InternalPrinter) formatter);
        }
        throw new UnsupportedOperationException("Printing is not supported");
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class TextField implements InternalPrinter, InternalParser {
        private static Map<Locale, Map<DateTimeFieldType, Object[]>> cParseCache = new ConcurrentHashMap();
        private final DateTimeFieldType iFieldType;
        private final boolean iShort;

        TextField(DateTimeFieldType dateTimeFieldType, boolean z8) {
            this.iFieldType = dateTimeFieldType;
            this.iShort = z8;
        }

        private String print(long j8, Chronology chronology, Locale locale) {
            DateTimeField field = this.iFieldType.getField(chronology);
            return this.iShort ? field.getAsShortText(j8, locale) : field.getAsText(j8, locale);
        }

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return estimatePrintedLength();
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return this.iShort ? 6 : 20;
        }

        @Override // org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i8) {
            int iIntValue;
            Map concurrentHashMap;
            Locale locale = dateTimeParserBucket.getLocale();
            Map<DateTimeFieldType, Object[]> concurrentHashMap2 = cParseCache.get(locale);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap<>();
                cParseCache.put(locale, concurrentHashMap2);
            }
            Object[] objArr = concurrentHashMap2.get(this.iFieldType);
            if (objArr == null) {
                concurrentHashMap = new ConcurrentHashMap(32);
                MutableDateTime.Property property = new MutableDateTime(0L, DateTimeZone.UTC).property(this.iFieldType);
                int minimumValueOverall = property.getMinimumValueOverall();
                int maximumValueOverall = property.getMaximumValueOverall();
                if (maximumValueOverall - minimumValueOverall > 32) {
                    return ~i8;
                }
                iIntValue = property.getMaximumTextLength(locale);
                while (minimumValueOverall <= maximumValueOverall) {
                    property.set(minimumValueOverall);
                    String asShortText = property.getAsShortText(locale);
                    Boolean bool = Boolean.TRUE;
                    concurrentHashMap.put(asShortText, bool);
                    concurrentHashMap.put(property.getAsShortText(locale).toLowerCase(locale), bool);
                    concurrentHashMap.put(property.getAsShortText(locale).toUpperCase(locale), bool);
                    concurrentHashMap.put(property.getAsText(locale), bool);
                    concurrentHashMap.put(property.getAsText(locale).toLowerCase(locale), bool);
                    concurrentHashMap.put(property.getAsText(locale).toUpperCase(locale), bool);
                    minimumValueOverall++;
                }
                if ("en".equals(locale.getLanguage()) && this.iFieldType == DateTimeFieldType.era()) {
                    Boolean bool2 = Boolean.TRUE;
                    concurrentHashMap.put("BCE", bool2);
                    concurrentHashMap.put("bce", bool2);
                    concurrentHashMap.put("CE", bool2);
                    concurrentHashMap.put("ce", bool2);
                    iIntValue = 3;
                }
                concurrentHashMap2.put(this.iFieldType, new Object[]{concurrentHashMap, Integer.valueOf(iIntValue)});
            } else {
                Map map = (Map) objArr[0];
                iIntValue = ((Integer) objArr[1]).intValue();
                concurrentHashMap = map;
            }
            for (int iMin = Math.min(charSequence.length(), iIntValue + i8); iMin > i8; iMin--) {
                String string = charSequence.subSequence(i8, iMin).toString();
                if (concurrentHashMap.containsKey(string)) {
                    dateTimeParserBucket.saveField(this.iFieldType, string, locale);
                    return iMin;
                }
            }
            return ~i8;
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j8, Chronology chronology, int i8, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            try {
                appendable.append(print(j8, chronology, locale));
            } catch (RuntimeException unused) {
                appendable.append((char) 65533);
            }
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) throws IOException {
            try {
                appendable.append(print(readablePartial, locale));
            } catch (RuntimeException unused) {
                appendable.append((char) 65533);
            }
        }

        private String print(ReadablePartial readablePartial, Locale locale) {
            if (readablePartial.isSupported(this.iFieldType)) {
                DateTimeField field = this.iFieldType.getField(readablePartial.getChronology());
                if (this.iShort) {
                    return field.getAsShortText(readablePartial, locale);
                }
                return field.getAsText(readablePartial, locale);
            }
            return "�";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class TwoDigitYear implements InternalPrinter, InternalParser {
        private final boolean iLenientParse;
        private final int iPivot;
        private final DateTimeFieldType iType;

        TwoDigitYear(DateTimeFieldType dateTimeFieldType, int i8, boolean z8) {
            this.iType = dateTimeFieldType;
            this.iPivot = i8;
            this.iLenientParse = z8;
        }

        private int getTwoDigitYear(long j8, Chronology chronology) {
            try {
                int i8 = this.iType.getField(chronology).get(j8);
                if (i8 < 0) {
                    i8 = -i8;
                }
                return i8 % 100;
            } catch (RuntimeException unused) {
                return -1;
            }
        }

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return this.iLenientParse ? 4 : 2;
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return 2;
        }

        @Override // org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i8) {
            int i9;
            int i10;
            int length = charSequence.length() - i8;
            if (this.iLenientParse) {
                int i11 = 0;
                boolean z8 = false;
                boolean z9 = false;
                while (i11 < length) {
                    char cCharAt = charSequence.charAt(i8 + i11);
                    if (i11 == 0 && (cCharAt == '-' || cCharAt == '+')) {
                        z9 = cCharAt == '-';
                        if (z9) {
                            i11++;
                        } else {
                            i8++;
                            length--;
                        }
                        z8 = true;
                    } else {
                        if (cCharAt < '0' || cCharAt > '9') {
                            break;
                        }
                        i11++;
                    }
                }
                if (i11 == 0) {
                    return ~i8;
                }
                if (z8 || i11 != 2) {
                    if (i11 >= 9) {
                        i9 = i11 + i8;
                        i10 = Integer.parseInt(charSequence.subSequence(i8, i9).toString());
                    } else {
                        int i12 = z9 ? i8 + 1 : i8;
                        int i13 = i12 + 1;
                        try {
                            int iCharAt = charSequence.charAt(i12) - '0';
                            i9 = i11 + i8;
                            while (i13 < i9) {
                                int iCharAt2 = (((iCharAt << 3) + (iCharAt << 1)) + charSequence.charAt(i13)) - 48;
                                i13++;
                                iCharAt = iCharAt2;
                            }
                            i10 = z9 ? -iCharAt : iCharAt;
                        } catch (StringIndexOutOfBoundsException unused) {
                            return ~i8;
                        }
                    }
                    dateTimeParserBucket.saveField(this.iType, i10);
                    return i9;
                }
            } else if (Math.min(2, length) < 2) {
                return ~i8;
            }
            char cCharAt2 = charSequence.charAt(i8);
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                return ~i8;
            }
            int i14 = cCharAt2 - '0';
            char cCharAt3 = charSequence.charAt(i8 + 1);
            if (cCharAt3 < '0' || cCharAt3 > '9') {
                return ~i8;
            }
            int i15 = (((i14 << 3) + (i14 << 1)) + cCharAt3) - 48;
            int iIntValue = this.iPivot;
            if (dateTimeParserBucket.getPivotYear() != null) {
                iIntValue = dateTimeParserBucket.getPivotYear().intValue();
            }
            int i16 = iIntValue - 50;
            int i17 = i16 >= 0 ? i16 % 100 : ((iIntValue - 49) % 100) + 99;
            dateTimeParserBucket.saveField(this.iType, i15 + ((i16 + (i15 < i17 ? 100 : 0)) - i17));
            return i8 + 2;
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j8, Chronology chronology, int i8, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            int twoDigitYear = getTwoDigitYear(j8, chronology);
            if (twoDigitYear >= 0) {
                FormatUtils.appendPaddedInteger(appendable, twoDigitYear, 2);
            } else {
                appendable.append((char) 65533);
                appendable.append((char) 65533);
            }
        }

        private int getTwoDigitYear(ReadablePartial readablePartial) {
            if (!readablePartial.isSupported(this.iType)) {
                return -1;
            }
            try {
                int i8 = readablePartial.get(this.iType);
                if (i8 < 0) {
                    i8 = -i8;
                }
                return i8 % 100;
            } catch (RuntimeException unused) {
                return -1;
            }
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) throws IOException {
            int twoDigitYear = getTwoDigitYear(readablePartial);
            if (twoDigitYear < 0) {
                appendable.append((char) 65533);
                appendable.append((char) 65533);
            } else {
                FormatUtils.appendPaddedInteger(appendable, twoDigitYear, 2);
            }
        }
    }

    public DateTimeFormatterBuilder appendLiteral(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Literal must not be null");
        }
        int length = str.length();
        if (length != 0) {
            return length != 1 ? append0(new StringLiteral(str)) : append0(new CharacterLiteral(str.charAt(0)));
        }
        return this;
    }

    public DateTimeFormatterBuilder appendTimeZoneName(Map<String, DateTimeZone> map) {
        TimeZoneName timeZoneName = new TimeZoneName(0, map);
        return append0(timeZoneName, timeZoneName);
    }

    public DateTimeFormatterBuilder appendTimeZoneOffset(String str, String str2, boolean z8, int i8, int i9) {
        return append0(new TimeZoneOffset(str, str2, z8, i8, i9));
    }

    public DateTimeFormatterBuilder appendTimeZoneShortName(Map<String, DateTimeZone> map) {
        TimeZoneName timeZoneName = new TimeZoneName(1, map);
        return append0(timeZoneName, timeZoneName);
    }

    public DateTimeFormatterBuilder appendTwoDigitWeekyear(int i8, boolean z8) {
        return append0(new TwoDigitYear(DateTimeFieldType.weekyear(), i8, z8));
    }

    public DateTimeFormatterBuilder appendTwoDigitYear(int i8, boolean z8) {
        return append0(new TwoDigitYear(DateTimeFieldType.year(), i8, z8));
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class PaddedNumber extends NumberFormatter {
        protected final int iMinPrintedDigits;

        protected PaddedNumber(DateTimeFieldType dateTimeFieldType, int i8, boolean z8, int i9) {
            super(dateTimeFieldType, i8, z8);
            this.iMinPrintedDigits = i9;
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return this.iMaxParsedDigits;
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j8, Chronology chronology, int i8, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            try {
                FormatUtils.appendPaddedInteger(appendable, this.iFieldType.getField(chronology).get(j8), this.iMinPrintedDigits);
            } catch (RuntimeException unused) {
                DateTimeFormatterBuilder.appendUnknownString(appendable, this.iMinPrintedDigits);
            }
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) throws IOException {
            if (readablePartial.isSupported(this.iFieldType)) {
                try {
                    FormatUtils.appendPaddedInteger(appendable, readablePartial.get(this.iFieldType), this.iMinPrintedDigits);
                    return;
                } catch (RuntimeException unused) {
                    DateTimeFormatterBuilder.appendUnknownString(appendable, this.iMinPrintedDigits);
                    return;
                }
            }
            DateTimeFormatterBuilder.appendUnknownString(appendable, this.iMinPrintedDigits);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class UnpaddedNumber extends NumberFormatter {
        protected UnpaddedNumber(DateTimeFieldType dateTimeFieldType, int i8, boolean z8) {
            super(dateTimeFieldType, i8, z8);
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return this.iMaxParsedDigits;
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j8, Chronology chronology, int i8, DateTimeZone dateTimeZone, Locale locale) throws IOException {
            try {
                FormatUtils.appendUnpaddedInteger(appendable, this.iFieldType.getField(chronology).get(j8));
            } catch (RuntimeException unused) {
                appendable.append((char) 65533);
            }
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) throws IOException {
            if (readablePartial.isSupported(this.iFieldType)) {
                try {
                    FormatUtils.appendUnpaddedInteger(appendable, readablePartial.get(this.iFieldType));
                    return;
                } catch (RuntimeException unused) {
                    appendable.append((char) 65533);
                    return;
                }
            }
            appendable.append((char) 65533);
        }
    }

    public DateTimeFormatterBuilder append(DateTimePrinter dateTimePrinter) {
        checkPrinter(dateTimePrinter);
        return append0(DateTimePrinterInternalPrinter.m32676of(dateTimePrinter), null);
    }

    private DateTimeFormatterBuilder append0(InternalPrinter internalPrinter, InternalParser internalParser) {
        this.iFormatter = null;
        this.iElementPairs.add(internalPrinter);
        this.iElementPairs.add(internalParser);
        return this;
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class Composite implements InternalPrinter, InternalParser {
        private final int iParsedLengthEstimate;
        private final InternalParser[] iParsers;
        private final int iPrintedLengthEstimate;
        private final InternalPrinter[] iPrinters;

        Composite(List<Object> list) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            decompose(list, arrayList, arrayList2);
            if (arrayList.contains(null) || arrayList.isEmpty()) {
                this.iPrinters = null;
                this.iPrintedLengthEstimate = 0;
            } else {
                int size = arrayList.size();
                this.iPrinters = new InternalPrinter[size];
                int iEstimatePrintedLength = 0;
                for (int i8 = 0; i8 < size; i8++) {
                    InternalPrinter internalPrinter = (InternalPrinter) arrayList.get(i8);
                    iEstimatePrintedLength += internalPrinter.estimatePrintedLength();
                    this.iPrinters[i8] = internalPrinter;
                }
                this.iPrintedLengthEstimate = iEstimatePrintedLength;
            }
            if (arrayList2.contains(null) || arrayList2.isEmpty()) {
                this.iParsers = null;
                this.iParsedLengthEstimate = 0;
                return;
            }
            int size2 = arrayList2.size();
            this.iParsers = new InternalParser[size2];
            int iEstimateParsedLength = 0;
            for (int i9 = 0; i9 < size2; i9++) {
                InternalParser internalParser = (InternalParser) arrayList2.get(i9);
                iEstimateParsedLength += internalParser.estimateParsedLength();
                this.iParsers[i9] = internalParser;
            }
            this.iParsedLengthEstimate = iEstimateParsedLength;
        }

        private void addArrayToList(List<Object> list, Object[] objArr) {
            if (objArr != null) {
                for (Object obj : objArr) {
                    list.add(obj);
                }
            }
        }

        private void decompose(List<Object> list, List<Object> list2, List<Object> list3) {
            int size = list.size();
            for (int i8 = 0; i8 < size; i8 += 2) {
                Object obj = list.get(i8);
                if (obj instanceof Composite) {
                    addArrayToList(list2, ((Composite) obj).iPrinters);
                } else {
                    list2.add(obj);
                }
                Object obj2 = list.get(i8 + 1);
                if (obj2 instanceof Composite) {
                    addArrayToList(list3, ((Composite) obj2).iParsers);
                } else {
                    list3.add(obj2);
                }
            }
        }

        @Override // org.joda.time.format.InternalParser
        public int estimateParsedLength() {
            return this.iParsedLengthEstimate;
        }

        @Override // org.joda.time.format.InternalPrinter
        public int estimatePrintedLength() {
            return this.iPrintedLengthEstimate;
        }

        boolean isParser() {
            return this.iParsers != null;
        }

        boolean isPrinter() {
            return this.iPrinters != null;
        }

        @Override // org.joda.time.format.InternalParser
        public int parseInto(DateTimeParserBucket dateTimeParserBucket, CharSequence charSequence, int i8) {
            InternalParser[] internalParserArr = this.iParsers;
            if (internalParserArr == null) {
                throw new UnsupportedOperationException();
            }
            int length = internalParserArr.length;
            for (int i9 = 0; i9 < length && i8 >= 0; i9++) {
                i8 = internalParserArr[i9].parseInto(dateTimeParserBucket, charSequence, i8);
            }
            return i8;
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, long j8, Chronology chronology, int i8, DateTimeZone dateTimeZone, Locale locale) {
            InternalPrinter[] internalPrinterArr = this.iPrinters;
            if (internalPrinterArr == null) {
                throw new UnsupportedOperationException();
            }
            Locale locale2 = locale == null ? Locale.getDefault() : locale;
            for (InternalPrinter internalPrinter : internalPrinterArr) {
                internalPrinter.printTo(appendable, j8, chronology, i8, dateTimeZone, locale2);
            }
        }

        @Override // org.joda.time.format.InternalPrinter
        public void printTo(Appendable appendable, ReadablePartial readablePartial, Locale locale) {
            InternalPrinter[] internalPrinterArr = this.iPrinters;
            if (internalPrinterArr != null) {
                if (locale == null) {
                    locale = Locale.getDefault();
                }
                for (InternalPrinter internalPrinter : internalPrinterArr) {
                    internalPrinter.printTo(appendable, readablePartial, locale);
                }
                return;
            }
            throw new UnsupportedOperationException();
        }
    }

    public DateTimeFormatterBuilder append(DateTimeParser dateTimeParser) {
        checkParser(dateTimeParser);
        return append0(null, DateTimeParserInternalParser.m32675of(dateTimeParser));
    }

    public DateTimeFormatterBuilder append(DateTimePrinter dateTimePrinter, DateTimeParser dateTimeParser) {
        checkPrinter(dateTimePrinter);
        checkParser(dateTimeParser);
        return append0(DateTimePrinterInternalPrinter.m32676of(dateTimePrinter), DateTimeParserInternalParser.m32675of(dateTimeParser));
    }

    public DateTimeFormatterBuilder append(DateTimePrinter dateTimePrinter, DateTimeParser[] dateTimeParserArr) {
        if (dateTimePrinter != null) {
            checkPrinter(dateTimePrinter);
        }
        if (dateTimeParserArr != null) {
            int length = dateTimeParserArr.length;
            int i8 = 0;
            if (length == 1) {
                if (dateTimeParserArr[0] != null) {
                    return append0(DateTimePrinterInternalPrinter.m32676of(dateTimePrinter), DateTimeParserInternalParser.m32675of(dateTimeParserArr[0]));
                }
                throw new IllegalArgumentException("No parser supplied");
            }
            InternalParser[] internalParserArr = new InternalParser[length];
            while (i8 < length - 1) {
                InternalParser internalParserM32675of = DateTimeParserInternalParser.m32675of(dateTimeParserArr[i8]);
                internalParserArr[i8] = internalParserM32675of;
                if (internalParserM32675of == null) {
                    throw new IllegalArgumentException("Incomplete parser array");
                }
                i8++;
            }
            internalParserArr[i8] = DateTimeParserInternalParser.m32675of(dateTimeParserArr[i8]);
            return append0(DateTimePrinterInternalPrinter.m32676of(dateTimePrinter), new MatchingParser(internalParserArr));
        }
        throw new IllegalArgumentException("No parsers supplied");
    }
}
