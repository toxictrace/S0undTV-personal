package org.joda.time.format;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Pattern;
import org.joda.time.DateTimeConstants;
import org.joda.time.DurationFieldType;
import org.joda.time.PeriodType;
import org.joda.time.ReadWritablePeriod;
import org.joda.time.ReadablePeriod;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class PeriodFormatterBuilder {
    private static final int DAYS = 3;
    private static final int HOURS = 4;
    private static final int MAX_FIELD = 9;
    private static final int MILLIS = 7;
    private static final int MINUTES = 5;
    private static final int MONTHS = 1;
    private static final ConcurrentMap<String, Pattern> PATTERNS = new ConcurrentHashMap();
    private static final int PRINT_ZERO_ALWAYS = 4;
    private static final int PRINT_ZERO_IF_SUPPORTED = 3;
    private static final int PRINT_ZERO_NEVER = 5;
    private static final int PRINT_ZERO_RARELY_FIRST = 1;
    private static final int PRINT_ZERO_RARELY_LAST = 2;
    private static final int SECONDS = 6;
    private static final int SECONDS_MILLIS = 8;
    private static final int SECONDS_OPTIONAL_MILLIS = 9;
    private static final int WEEKS = 2;
    private static final int YEARS = 0;
    private List<Object> iElementPairs;
    private FieldFormatter[] iFieldFormatters;
    private int iMaxParsedDigits;
    private int iMinPrintedDigits;
    private boolean iNotParser;
    private boolean iNotPrinter;
    private PeriodFieldAffix iPrefix;
    private int iPrintZeroSetting;
    private boolean iRejectSignedValues;

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class IgnorableAffix implements PeriodFieldAffix {
        private volatile String[] iOtherAffixes;

        IgnorableAffix() {
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public void finish(Set<PeriodFieldAffix> set) {
            if (this.iOtherAffixes == null) {
                int length = Integer.MAX_VALUE;
                String str = null;
                for (String str2 : getAffixes()) {
                    if (str2.length() < length) {
                        length = str2.length();
                        str = str2;
                    }
                }
                HashSet hashSet = new HashSet();
                for (PeriodFieldAffix periodFieldAffix : set) {
                    if (periodFieldAffix != null) {
                        for (String str3 : periodFieldAffix.getAffixes()) {
                            if (str3.length() > length || (str3.equalsIgnoreCase(str) && !str3.equals(str))) {
                                hashSet.add(str3);
                            }
                        }
                    }
                }
                this.iOtherAffixes = (String[]) hashSet.toArray(new String[hashSet.size()]);
            }
        }

        protected boolean matchesOtherAffix(int i8, String str, int i9) {
            String str2;
            int i10;
            if (this.iOtherAffixes != null) {
                String[] strArr = this.iOtherAffixes;
                int length = strArr.length;
                int i11 = 0;
                while (i11 < length) {
                    String str3 = strArr[i11];
                    int length2 = str3.length();
                    if (i8 < length2) {
                        str2 = str;
                        i10 = i9;
                        if (str2.regionMatches(true, i10, str3, 0, length2)) {
                            return true;
                        }
                    } else {
                        str2 = str;
                        i10 = i9;
                    }
                    if (i8 == length2 && str2.regionMatches(false, i10, str3, 0, length2)) {
                        return true;
                    }
                    i11++;
                    str = str2;
                    i9 = i10;
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class Literal implements PeriodPrinter, PeriodParser {
        static final Literal EMPTY = new Literal("");
        private final String iText;

        Literal(String str) {
            this.iText = str;
        }

        @Override // org.joda.time.format.PeriodPrinter
        public int calculatePrintedLength(ReadablePeriod readablePeriod, Locale locale) {
            return this.iText.length();
        }

        @Override // org.joda.time.format.PeriodPrinter
        public int countFieldsToPrint(ReadablePeriod readablePeriod, int i8, Locale locale) {
            return 0;
        }

        @Override // org.joda.time.format.PeriodParser
        public int parseInto(ReadWritablePeriod readWritablePeriod, String str, int i8, Locale locale) {
            String str2 = this.iText;
            return str.regionMatches(true, i8, str2, 0, str2.length()) ? i8 + this.iText.length() : ~i8;
        }

        @Override // org.joda.time.format.PeriodPrinter
        public void printTo(StringBuffer stringBuffer, ReadablePeriod readablePeriod, Locale locale) {
            stringBuffer.append(this.iText);
        }

        @Override // org.joda.time.format.PeriodPrinter
        public void printTo(Writer writer, ReadablePeriod readablePeriod, Locale locale) throws IOException {
            writer.write(this.iText);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface PeriodFieldAffix {
        int calculatePrintedLength(int i8);

        void finish(Set<PeriodFieldAffix> set);

        String[] getAffixes();

        int parse(String str, int i8);

        void printTo(Writer writer, int i8);

        void printTo(StringBuffer stringBuffer, int i8);

        int scan(String str, int i8);
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class PluralAffix extends IgnorableAffix {
        private final String iPluralText;
        private final String iSingularText;

        PluralAffix(String str, String str2) {
            this.iSingularText = str;
            this.iPluralText = str2;
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int calculatePrintedLength(int i8) {
            return (i8 == 1 ? this.iSingularText : this.iPluralText).length();
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public String[] getAffixes() {
            return new String[]{this.iSingularText, this.iPluralText};
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int parse(String str, int i8) {
            String str2;
            String str3;
            int length;
            String str4 = this.iPluralText;
            String str5 = this.iSingularText;
            if (str4.length() < str5.length()) {
                str3 = str4;
                str2 = str5;
            } else {
                str2 = str4;
                str3 = str5;
            }
            if (str.regionMatches(true, i8, str2, 0, str2.length()) && !matchesOtherAffix(str2.length(), str, i8)) {
                length = str2.length();
            } else {
                if (!str.regionMatches(true, i8, str3, 0, str3.length()) || matchesOtherAffix(str3.length(), str, i8)) {
                    return ~i8;
                }
                length = str3.length();
            }
            return i8 + length;
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public void printTo(StringBuffer stringBuffer, int i8) {
            stringBuffer.append(i8 == 1 ? this.iSingularText : this.iPluralText);
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int scan(String str, int i8) {
            String str2;
            String str3;
            String str4 = this.iPluralText;
            String str5 = this.iSingularText;
            if (str4.length() < str5.length()) {
                str3 = str4;
                str2 = str5;
            } else {
                str2 = str4;
                str3 = str5;
            }
            int length = str2.length();
            int length2 = str3.length();
            int length3 = str.length();
            int i9 = i8;
            while (i9 < length3) {
                String str6 = str;
                if (!str6.regionMatches(true, i9, str2, 0, length) || matchesOtherAffix(str2.length(), str6, i9)) {
                    int i10 = length2;
                    if (!str6.regionMatches(true, i9, str3, 0, i10) || matchesOtherAffix(str3.length(), str6, i9)) {
                        i9++;
                        str = str6;
                        length2 = i10;
                    }
                }
                return i9;
            }
            return ~i8;
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public void printTo(Writer writer, int i8) throws IOException {
            writer.write(i8 == 1 ? this.iSingularText : this.iPluralText);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class RegExAffix extends IgnorableAffix {
        private static final Comparator<String> LENGTH_DESC_COMPARATOR = new Comparator<String>() { // from class: org.joda.time.format.PeriodFormatterBuilder.RegExAffix.1
            @Override // java.util.Comparator
            public int compare(String str, String str2) {
                return str2.length() - str.length();
            }
        };
        private final Pattern[] iPatterns;
        private final String[] iSuffixes;
        private final String[] iSuffixesSortedDescByLength;

        RegExAffix(String[] strArr, String[] strArr2) {
            this.iSuffixes = (String[]) strArr2.clone();
            this.iPatterns = new Pattern[strArr.length];
            for (int i8 = 0; i8 < strArr.length; i8++) {
                Pattern patternCompile = (Pattern) PeriodFormatterBuilder.PATTERNS.get(strArr[i8]);
                if (patternCompile == null) {
                    patternCompile = Pattern.compile(strArr[i8]);
                    PeriodFormatterBuilder.PATTERNS.putIfAbsent(strArr[i8], patternCompile);
                }
                this.iPatterns[i8] = patternCompile;
            }
            String[] strArr3 = (String[]) this.iSuffixes.clone();
            this.iSuffixesSortedDescByLength = strArr3;
            Arrays.sort(strArr3, LENGTH_DESC_COMPARATOR);
        }

        private int selectSuffixIndex(int i8) {
            String strValueOf = String.valueOf(i8);
            int i9 = 0;
            while (true) {
                Pattern[] patternArr = this.iPatterns;
                if (i9 >= patternArr.length) {
                    return patternArr.length - 1;
                }
                if (patternArr[i9].matcher(strValueOf).matches()) {
                    return i9;
                }
                i9++;
            }
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int calculatePrintedLength(int i8) {
            return this.iSuffixes[selectSuffixIndex(i8)].length();
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public String[] getAffixes() {
            return (String[]) this.iSuffixes.clone();
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int parse(String str, int i8) {
            String[] strArr = this.iSuffixesSortedDescByLength;
            int length = strArr.length;
            int i9 = 0;
            while (i9 < length) {
                String str2 = strArr[i9];
                String str3 = str;
                int i10 = i8;
                if (str3.regionMatches(true, i10, str2, 0, str2.length()) && !matchesOtherAffix(str2.length(), str3, i10)) {
                    return i10 + str2.length();
                }
                i9++;
                str = str3;
                i8 = i10;
            }
            return ~i8;
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public void printTo(StringBuffer stringBuffer, int i8) {
            stringBuffer.append(this.iSuffixes[selectSuffixIndex(i8)]);
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int scan(String str, int i8) {
            int length = str.length();
            for (int i9 = i8; i9 < length; i9++) {
                String[] strArr = this.iSuffixesSortedDescByLength;
                int length2 = strArr.length;
                int i10 = 0;
                while (i10 < length2) {
                    String str2 = strArr[i10];
                    String str3 = str;
                    if (str3.regionMatches(true, i9, str2, 0, str2.length()) && !matchesOtherAffix(str2.length(), str3, i9)) {
                        return i9;
                    }
                    i10++;
                    str = str3;
                }
            }
            return ~i8;
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public void printTo(Writer writer, int i8) throws IOException {
            writer.write(this.iSuffixes[selectSuffixIndex(i8)]);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class SimpleAffix extends IgnorableAffix {
        private final String iText;

        SimpleAffix(String str) {
            this.iText = str;
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int calculatePrintedLength(int i8) {
            return this.iText.length();
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public String[] getAffixes() {
            return new String[]{this.iText};
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int parse(String str, int i8) {
            String str2 = this.iText;
            int length = str2.length();
            return (!str.regionMatches(true, i8, str2, 0, length) || matchesOtherAffix(length, str, i8)) ? ~i8 : i8 + length;
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public void printTo(StringBuffer stringBuffer, int i8) {
            stringBuffer.append(this.iText);
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int scan(String str, int i8) {
            String str2 = this.iText;
            int length = str2.length();
            int length2 = str.length();
            int i9 = i8;
            while (i9 < length2) {
                String str3 = str;
                if (str3.regionMatches(true, i9, str2, 0, length) && !matchesOtherAffix(length, str3, i9)) {
                    return i9;
                }
                switch (str3.charAt(i9)) {
                    case '+':
                    case ',':
                    case '-':
                    case '.':
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case '9':
                        i9++;
                        str = str3;
                        break;
                }
                return ~i8;
            }
            return ~i8;
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public void printTo(Writer writer, int i8) throws IOException {
            writer.write(this.iText);
        }
    }

    public PeriodFormatterBuilder() {
        clear();
    }

    private PeriodFormatterBuilder append0(PeriodPrinter periodPrinter, PeriodParser periodParser) {
        this.iElementPairs.add(periodPrinter);
        this.iElementPairs.add(periodParser);
        this.iNotPrinter = (periodPrinter == null) | this.iNotPrinter;
        this.iNotParser |= periodParser == null;
        return this;
    }

    private void appendField(int i8) {
        appendField(i8, this.iMinPrintedDigits);
    }

    private void clearPrefix() {
        if (this.iPrefix != null) {
            throw new IllegalStateException("Prefix not followed by field");
        }
        this.iPrefix = null;
    }

    private static Object[] createComposite(List<Object> list) {
        int size = list.size();
        if (size == 0) {
            Literal literal = Literal.EMPTY;
            return new Object[]{literal, literal};
        }
        if (size == 1) {
            return new Object[]{list.get(0), list.get(1)};
        }
        Composite composite = new Composite(list);
        return new Object[]{composite, composite};
    }

    public PeriodFormatterBuilder append(PeriodFormatter periodFormatter) {
        if (periodFormatter == null) {
            throw new IllegalArgumentException("No formatter supplied");
        }
        clearPrefix();
        append0(periodFormatter.getPrinter(), periodFormatter.getParser());
        return this;
    }

    public PeriodFormatterBuilder appendDays() {
        appendField(3);
        return this;
    }

    public PeriodFormatterBuilder appendHours() {
        appendField(4);
        return this;
    }

    public PeriodFormatterBuilder appendLiteral(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Literal must not be null");
        }
        clearPrefix();
        Literal literal = new Literal(str);
        append0(literal, literal);
        return this;
    }

    public PeriodFormatterBuilder appendMillis() {
        appendField(7);
        return this;
    }

    public PeriodFormatterBuilder appendMillis3Digit() {
        appendField(7, 3);
        return this;
    }

    public PeriodFormatterBuilder appendMinutes() {
        appendField(5);
        return this;
    }

    public PeriodFormatterBuilder appendMonths() {
        appendField(1);
        return this;
    }

    public PeriodFormatterBuilder appendPrefix(String str) {
        if (str != null) {
            return appendPrefix(new SimpleAffix(str));
        }
        throw new IllegalArgumentException();
    }

    public PeriodFormatterBuilder appendSeconds() {
        appendField(6);
        return this;
    }

    public PeriodFormatterBuilder appendSecondsWithMillis() {
        appendField(8);
        return this;
    }

    public PeriodFormatterBuilder appendSecondsWithOptionalMillis() {
        appendField(9);
        return this;
    }

    public PeriodFormatterBuilder appendSeparator(String str) {
        return appendSeparator(str, str, null, true, true);
    }

    public PeriodFormatterBuilder appendSeparatorIfFieldsAfter(String str) {
        return appendSeparator(str, str, null, false, true);
    }

    public PeriodFormatterBuilder appendSeparatorIfFieldsBefore(String str) {
        return appendSeparator(str, str, null, true, false);
    }

    public PeriodFormatterBuilder appendSuffix(String str) {
        if (str != null) {
            return appendSuffix(new SimpleAffix(str));
        }
        throw new IllegalArgumentException();
    }

    public PeriodFormatterBuilder appendWeeks() {
        appendField(2);
        return this;
    }

    public PeriodFormatterBuilder appendYears() {
        appendField(0);
        return this;
    }

    public void clear() {
        this.iMinPrintedDigits = 1;
        this.iPrintZeroSetting = 2;
        this.iMaxParsedDigits = 10;
        this.iRejectSignedValues = false;
        this.iPrefix = null;
        List<Object> list = this.iElementPairs;
        if (list == null) {
            this.iElementPairs = new ArrayList();
        } else {
            list.clear();
        }
        this.iNotPrinter = false;
        this.iNotParser = false;
        this.iFieldFormatters = new FieldFormatter[10];
    }

    public PeriodFormatterBuilder maximumParsedDigits(int i8) {
        this.iMaxParsedDigits = i8;
        return this;
    }

    public PeriodFormatterBuilder minimumPrintedDigits(int i8) {
        this.iMinPrintedDigits = i8;
        return this;
    }

    public PeriodFormatterBuilder printZeroAlways() {
        this.iPrintZeroSetting = 4;
        return this;
    }

    public PeriodFormatterBuilder printZeroIfSupported() {
        this.iPrintZeroSetting = 3;
        return this;
    }

    public PeriodFormatterBuilder printZeroNever() {
        this.iPrintZeroSetting = 5;
        return this;
    }

    public PeriodFormatterBuilder printZeroRarelyFirst() {
        this.iPrintZeroSetting = 1;
        return this;
    }

    public PeriodFormatterBuilder printZeroRarelyLast() {
        this.iPrintZeroSetting = 2;
        return this;
    }

    public PeriodFormatterBuilder rejectSignedValues(boolean z8) {
        this.iRejectSignedValues = z8;
        return this;
    }

    public PeriodFormatter toFormatter() {
        PeriodFormatter formatter = toFormatter(this.iElementPairs, this.iNotPrinter, this.iNotParser);
        for (FieldFormatter fieldFormatter : this.iFieldFormatters) {
            if (fieldFormatter != null) {
                fieldFormatter.finish(this.iFieldFormatters);
            }
        }
        this.iFieldFormatters = (FieldFormatter[]) this.iFieldFormatters.clone();
        return formatter;
    }

    public PeriodParser toParser() {
        if (this.iNotParser) {
            return null;
        }
        return toFormatter().getParser();
    }

    public PeriodPrinter toPrinter() {
        if (this.iNotPrinter) {
            return null;
        }
        return toFormatter().getPrinter();
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class CompositeAffix extends IgnorableAffix {
        private final PeriodFieldAffix iLeft;
        private final String[] iLeftRightCombinations;
        private final PeriodFieldAffix iRight;

        CompositeAffix(PeriodFieldAffix periodFieldAffix, PeriodFieldAffix periodFieldAffix2) {
            this.iLeft = periodFieldAffix;
            this.iRight = periodFieldAffix2;
            HashSet hashSet = new HashSet();
            for (String str : periodFieldAffix.getAffixes()) {
                for (String str2 : this.iRight.getAffixes()) {
                    hashSet.add(str + str2);
                }
            }
            this.iLeftRightCombinations = (String[]) hashSet.toArray(new String[hashSet.size()]);
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int calculatePrintedLength(int i8) {
            return this.iLeft.calculatePrintedLength(i8) + this.iRight.calculatePrintedLength(i8);
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public String[] getAffixes() {
            return (String[]) this.iLeftRightCombinations.clone();
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int parse(String str, int i8) {
            int i9 = this.iLeft.parse(str, i8);
            return (i9 < 0 || (i9 = this.iRight.parse(str, i9)) < 0 || !matchesOtherAffix(parse(str, i9) - i9, str, i8)) ? i9 : ~i8;
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public void printTo(StringBuffer stringBuffer, int i8) {
            this.iLeft.printTo(stringBuffer, i8);
            this.iRight.printTo(stringBuffer, i8);
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public int scan(String str, int i8) {
            int iScan;
            int iScan2 = this.iLeft.scan(str, i8);
            if (iScan2 < 0 || ((iScan = this.iRight.scan(str, this.iLeft.parse(str, iScan2))) >= 0 && matchesOtherAffix(this.iRight.parse(str, iScan) - iScan2, str, i8))) {
                return ~i8;
            }
            return iScan2 > 0 ? iScan2 : iScan;
        }

        @Override // org.joda.time.format.PeriodFormatterBuilder.PeriodFieldAffix
        public void printTo(Writer writer, int i8) {
            this.iLeft.printTo(writer, i8);
            this.iRight.printTo(writer, i8);
        }
    }

    private void appendField(int i8, int i9) {
        FieldFormatter fieldFormatter = new FieldFormatter(i9, this.iPrintZeroSetting, this.iMaxParsedDigits, this.iRejectSignedValues, i8, this.iFieldFormatters, this.iPrefix, null);
        append0(fieldFormatter, fieldFormatter);
        this.iFieldFormatters[i8] = fieldFormatter;
        this.iPrefix = null;
    }

    public PeriodFormatterBuilder appendSeparator(String str, String str2) {
        return appendSeparator(str, str2, null, true, true);
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class Composite implements PeriodPrinter, PeriodParser {
        private final PeriodParser[] iParsers;
        private final PeriodPrinter[] iPrinters;

        Composite(List<Object> list) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            decompose(list, arrayList, arrayList2);
            if (arrayList.size() <= 0) {
                this.iPrinters = null;
            } else {
                this.iPrinters = (PeriodPrinter[]) arrayList.toArray(new PeriodPrinter[arrayList.size()]);
            }
            if (arrayList2.size() <= 0) {
                this.iParsers = null;
            } else {
                this.iParsers = (PeriodParser[]) arrayList2.toArray(new PeriodParser[arrayList2.size()]);
            }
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
                if (obj instanceof PeriodPrinter) {
                    if (obj instanceof Composite) {
                        addArrayToList(list2, ((Composite) obj).iPrinters);
                    } else {
                        list2.add(obj);
                    }
                }
                Object obj2 = list.get(i8 + 1);
                if (obj2 instanceof PeriodParser) {
                    if (obj2 instanceof Composite) {
                        addArrayToList(list3, ((Composite) obj2).iParsers);
                    } else {
                        list3.add(obj2);
                    }
                }
            }
        }

        @Override // org.joda.time.format.PeriodPrinter
        public int calculatePrintedLength(ReadablePeriod readablePeriod, Locale locale) {
            PeriodPrinter[] periodPrinterArr = this.iPrinters;
            int length = periodPrinterArr.length;
            int iCalculatePrintedLength = 0;
            while (true) {
                length--;
                if (length < 0) {
                    return iCalculatePrintedLength;
                }
                iCalculatePrintedLength += periodPrinterArr[length].calculatePrintedLength(readablePeriod, locale);
            }
        }

        @Override // org.joda.time.format.PeriodPrinter
        public int countFieldsToPrint(ReadablePeriod readablePeriod, int i8, Locale locale) {
            PeriodPrinter[] periodPrinterArr = this.iPrinters;
            int length = periodPrinterArr.length;
            int iCountFieldsToPrint = 0;
            while (iCountFieldsToPrint < i8) {
                length--;
                if (length < 0) {
                    break;
                }
                iCountFieldsToPrint += periodPrinterArr[length].countFieldsToPrint(readablePeriod, Integer.MAX_VALUE, locale);
            }
            return iCountFieldsToPrint;
        }

        @Override // org.joda.time.format.PeriodParser
        public int parseInto(ReadWritablePeriod readWritablePeriod, String str, int i8, Locale locale) {
            PeriodParser[] periodParserArr = this.iParsers;
            if (periodParserArr == null) {
                throw new UnsupportedOperationException();
            }
            int length = periodParserArr.length;
            for (int i9 = 0; i9 < length && i8 >= 0; i9++) {
                i8 = periodParserArr[i9].parseInto(readWritablePeriod, str, i8, locale);
            }
            return i8;
        }

        @Override // org.joda.time.format.PeriodPrinter
        public void printTo(StringBuffer stringBuffer, ReadablePeriod readablePeriod, Locale locale) {
            for (PeriodPrinter periodPrinter : this.iPrinters) {
                periodPrinter.printTo(stringBuffer, readablePeriod, locale);
            }
        }

        @Override // org.joda.time.format.PeriodPrinter
        public void printTo(Writer writer, ReadablePeriod readablePeriod, Locale locale) {
            for (PeriodPrinter periodPrinter : this.iPrinters) {
                periodPrinter.printTo(writer, readablePeriod, locale);
            }
        }
    }

    public PeriodFormatterBuilder appendPrefix(String str, String str2) {
        if (str != null && str2 != null) {
            return appendPrefix(new PluralAffix(str, str2));
        }
        throw new IllegalArgumentException();
    }

    public PeriodFormatterBuilder appendSeparator(String str, String str2, String[] strArr) {
        return appendSeparator(str, str2, strArr, true, true);
    }

    public PeriodFormatterBuilder appendSuffix(String str, String str2) {
        if (str != null && str2 != null) {
            return appendSuffix(new PluralAffix(str, str2));
        }
        throw new IllegalArgumentException();
    }

    private PeriodFormatterBuilder appendSeparator(String str, String str2, String[] strArr, boolean z8, boolean z9) {
        Separator separator;
        if (str != null && str2 != null) {
            clearPrefix();
            List<Object> listSubList = this.iElementPairs;
            if (listSubList.size() == 0) {
                if (z9 && !z8) {
                    Literal literal = Literal.EMPTY;
                    Separator separator2 = new Separator(str, str2, strArr, literal, literal, z8, z9);
                    append0(separator2, separator2);
                }
                return this;
            }
            int size = listSubList.size();
            while (true) {
                int i8 = size - 1;
                if (i8 < 0) {
                    separator = null;
                    break;
                }
                if (listSubList.get(i8) instanceof Separator) {
                    separator = (Separator) listSubList.get(i8);
                    listSubList = listSubList.subList(size, listSubList.size());
                    break;
                }
                size -= 2;
            }
            if (separator != null && listSubList.size() == 0) {
                throw new IllegalStateException("Cannot have two adjacent separators");
            }
            Object[] objArrCreateComposite = createComposite(listSubList);
            listSubList.clear();
            Separator separator3 = new Separator(str, str2, strArr, (PeriodPrinter) objArrCreateComposite[0], (PeriodParser) objArrCreateComposite[1], z8, z9);
            listSubList.add(separator3);
            listSubList.add(separator3);
            return this;
        }
        throw new IllegalArgumentException();
    }

    public PeriodFormatterBuilder append(PeriodPrinter periodPrinter, PeriodParser periodParser) {
        if (periodPrinter == null && periodParser == null) {
            throw new IllegalArgumentException("No printer or parser supplied");
        }
        clearPrefix();
        append0(periodPrinter, periodParser);
        return this;
    }

    private static PeriodFormatter toFormatter(List<Object> list, boolean z8, boolean z9) {
        if (z8 && z9) {
            throw new IllegalStateException("Builder has created neither a printer nor a parser");
        }
        int size = list.size();
        if (size >= 2 && (list.get(0) instanceof Separator)) {
            Separator separator = (Separator) list.get(0);
            if (separator.iAfterParser == null && separator.iAfterPrinter == null) {
                PeriodFormatter formatter = toFormatter(list.subList(2, size), z8, z9);
                Separator separatorFinish = separator.finish(formatter.getPrinter(), formatter.getParser());
                return new PeriodFormatter(separatorFinish, separatorFinish);
            }
        }
        Object[] objArrCreateComposite = createComposite(list);
        if (z8) {
            return new PeriodFormatter(null, (PeriodParser) objArrCreateComposite[1]);
        }
        if (z9) {
            return new PeriodFormatter((PeriodPrinter) objArrCreateComposite[0], null);
        }
        return new PeriodFormatter((PeriodPrinter) objArrCreateComposite[0], (PeriodParser) objArrCreateComposite[1]);
    }

    public PeriodFormatterBuilder appendPrefix(String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length >= 1 && strArr.length == strArr2.length) {
            return appendPrefix(new RegExAffix(strArr, strArr2));
        }
        throw new IllegalArgumentException();
    }

    public PeriodFormatterBuilder appendSuffix(String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length >= 1 && strArr.length == strArr2.length) {
            return appendSuffix(new RegExAffix(strArr, strArr2));
        }
        throw new IllegalArgumentException();
    }

    private PeriodFormatterBuilder appendPrefix(PeriodFieldAffix periodFieldAffix) {
        if (periodFieldAffix != null) {
            PeriodFieldAffix periodFieldAffix2 = this.iPrefix;
            if (periodFieldAffix2 != null) {
                periodFieldAffix = new CompositeAffix(periodFieldAffix2, periodFieldAffix);
            }
            this.iPrefix = periodFieldAffix;
            return this;
        }
        throw new IllegalArgumentException();
    }

    private PeriodFormatterBuilder appendSuffix(PeriodFieldAffix periodFieldAffix) {
        Object obj;
        Object obj2;
        if (this.iElementPairs.size() > 0) {
            List<Object> list = this.iElementPairs;
            obj = list.get(list.size() - 2);
            List<Object> list2 = this.iElementPairs;
            obj2 = list2.get(list2.size() - 1);
        } else {
            obj = null;
            obj2 = null;
        }
        if (obj != null && obj2 != null && obj == obj2 && (obj instanceof FieldFormatter)) {
            clearPrefix();
            FieldFormatter fieldFormatter = new FieldFormatter((FieldFormatter) obj, periodFieldAffix);
            List<Object> list3 = this.iElementPairs;
            list3.set(list3.size() - 2, fieldFormatter);
            List<Object> list4 = this.iElementPairs;
            list4.set(list4.size() - 1, fieldFormatter);
            this.iFieldFormatters[fieldFormatter.getFieldType()] = fieldFormatter;
            return this;
        }
        throw new IllegalStateException("No field to apply suffix to");
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class FieldFormatter implements PeriodPrinter, PeriodParser {
        private final FieldFormatter[] iFieldFormatters;
        private final int iFieldType;
        private final int iMaxParsedDigits;
        private final int iMinPrintedDigits;
        private final PeriodFieldAffix iPrefix;
        private final int iPrintZeroSetting;
        private final boolean iRejectSignedValues;
        private final PeriodFieldAffix iSuffix;

        FieldFormatter(int i8, int i9, int i10, boolean z8, int i11, FieldFormatter[] fieldFormatterArr, PeriodFieldAffix periodFieldAffix, PeriodFieldAffix periodFieldAffix2) {
            this.iMinPrintedDigits = i8;
            this.iPrintZeroSetting = i9;
            this.iMaxParsedDigits = i10;
            this.iRejectSignedValues = z8;
            this.iFieldType = i11;
            this.iFieldFormatters = fieldFormatterArr;
            this.iPrefix = periodFieldAffix;
            this.iSuffix = periodFieldAffix2;
        }

        private int parseInt(String str, int i8, int i9) {
            if (i9 >= 10) {
                return Integer.parseInt(str.substring(i8, i9 + i8));
            }
            boolean z8 = false;
            if (i9 <= 0) {
                return 0;
            }
            int i10 = i8 + 1;
            char cCharAt = str.charAt(i8);
            int i11 = i9 - 1;
            if (cCharAt == '-') {
                i11 = i9 - 2;
                if (i11 < 0) {
                    return 0;
                }
                cCharAt = str.charAt(i10);
                z8 = true;
                i10 = i8 + 2;
            }
            int i12 = cCharAt - '0';
            while (true) {
                int i13 = i11 - 1;
                if (i11 <= 0) {
                    break;
                }
                int iCharAt = (((i12 << 3) + (i12 << 1)) + str.charAt(i10)) - 48;
                i11 = i13;
                i10++;
                i12 = iCharAt;
            }
            return z8 ? -i12 : i12;
        }

        @Override // org.joda.time.format.PeriodPrinter
        public int calculatePrintedLength(ReadablePeriod readablePeriod, Locale locale) {
            long fieldValue = getFieldValue(readablePeriod);
            if (fieldValue == Long.MAX_VALUE) {
                return 0;
            }
            int iMax = Math.max(FormatUtils.calculateDigitCount(fieldValue), this.iMinPrintedDigits);
            if (this.iFieldType >= 8) {
                int iMax2 = Math.max(iMax, fieldValue < 0 ? 5 : 4);
                iMax = (this.iFieldType == 9 && Math.abs(fieldValue) % 1000 == 0) ? iMax2 - 3 : iMax2 + 1;
                fieldValue /= 1000;
            }
            int i8 = (int) fieldValue;
            PeriodFieldAffix periodFieldAffix = this.iPrefix;
            if (periodFieldAffix != null) {
                iMax += periodFieldAffix.calculatePrintedLength(i8);
            }
            PeriodFieldAffix periodFieldAffix2 = this.iSuffix;
            return periodFieldAffix2 != null ? iMax + periodFieldAffix2.calculatePrintedLength(i8) : iMax;
        }

        @Override // org.joda.time.format.PeriodPrinter
        public int countFieldsToPrint(ReadablePeriod readablePeriod, int i8, Locale locale) {
            if (i8 <= 0) {
                return 0;
            }
            return (this.iPrintZeroSetting == 4 || getFieldValue(readablePeriod) != Long.MAX_VALUE) ? 1 : 0;
        }

        public void finish(FieldFormatter[] fieldFormatterArr) {
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            for (FieldFormatter fieldFormatter : fieldFormatterArr) {
                if (fieldFormatter != null && !equals(fieldFormatter)) {
                    hashSet.add(fieldFormatter.iPrefix);
                    hashSet2.add(fieldFormatter.iSuffix);
                }
            }
            PeriodFieldAffix periodFieldAffix = this.iPrefix;
            if (periodFieldAffix != null) {
                periodFieldAffix.finish(hashSet);
            }
            PeriodFieldAffix periodFieldAffix2 = this.iSuffix;
            if (periodFieldAffix2 != null) {
                periodFieldAffix2.finish(hashSet2);
            }
        }

        int getFieldType() {
            return this.iFieldType;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0087  */
        /* JADX WARN: Code duplicated, block: B:28:0x008c  */
        /* JADX WARN: Code duplicated, block: B:30:0x008f  */
        /* JADX WARN: Code duplicated, block: B:33:0x0093 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x0094  */
        /* JADX WARN: Code duplicated, block: B:36:0x009a  */
        /* JADX WARN: Code duplicated, block: B:38:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:43:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:48:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:50:0x00be  */
        /* JADX WARN: Code duplicated, block: B:52:0x00c6  */
        /* JADX WARN: Code duplicated, block: B:55:0x00d0  */
        /* JADX WARN: Code duplicated, block: B:63:0x00b4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:65:0x00dd A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:66:0x00d6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:69:0x00cc A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        long getFieldValue(ReadablePeriod readablePeriod) {
            int i8;
            long j8;
            int i9;
            FieldFormatter[] fieldFormatterArr;
            int i10;
            int iMin;
            FieldFormatter[] fieldFormatterArr2;
            int i11;
            int i12;
            PeriodType periodType = this.iPrintZeroSetting == 4 ? null : readablePeriod.getPeriodType();
            if (periodType != null && !isSupported(periodType, this.iFieldType)) {
                return Long.MAX_VALUE;
            }
            switch (this.iFieldType) {
                case 0:
                    i8 = readablePeriod.get(DurationFieldType.years());
                    j8 = i8;
                    if (j8 == 0) {
                        i9 = this.iPrintZeroSetting;
                        if (i9 == 1) {
                            if (isZero(readablePeriod)) {
                                fieldFormatterArr = this.iFieldFormatters;
                                i10 = this.iFieldType;
                                if (fieldFormatterArr[i10] == this) {
                                    iMin = Math.min(i10, 8);
                                    while (true) {
                                        iMin--;
                                        if (iMin >= 0) {
                                            if (isSupported(periodType, iMin) || this.iFieldFormatters[iMin] == null) {
                                            }
                                        }
                                    }
                                }
                            }
                            return Long.MAX_VALUE;
                        }
                        if (i9 == 2) {
                            if (isZero(readablePeriod)) {
                                fieldFormatterArr2 = this.iFieldFormatters;
                                i11 = this.iFieldType;
                                if (fieldFormatterArr2[i11] == this) {
                                    for (i12 = i11 + 1; i12 <= 9; i12++) {
                                        if (!isSupported(periodType, i12) && this.iFieldFormatters[i12] != null) {
                                            return Long.MAX_VALUE;
                                        }
                                    }
                                }
                            }
                            return Long.MAX_VALUE;
                        }
                        if (i9 == 5) {
                            return Long.MAX_VALUE;
                        }
                    }
                    return j8;
                case 1:
                    i8 = readablePeriod.get(DurationFieldType.months());
                    j8 = i8;
                    if (j8 == 0) {
                        i9 = this.iPrintZeroSetting;
                        if (i9 == 1) {
                            if (isZero(readablePeriod)) {
                                fieldFormatterArr = this.iFieldFormatters;
                                i10 = this.iFieldType;
                                if (fieldFormatterArr[i10] == this) {
                                    iMin = Math.min(i10, 8);
                                    while (true) {
                                        iMin--;
                                        if (iMin >= 0) {
                                            if (isSupported(periodType, iMin)) {
                                            }
                                        }
                                    }
                                }
                            }
                            return Long.MAX_VALUE;
                        }
                        if (i9 == 2) {
                            if (isZero(readablePeriod)) {
                                fieldFormatterArr2 = this.iFieldFormatters;
                                i11 = this.iFieldType;
                                if (fieldFormatterArr2[i11] == this) {
                                    while (i12 <= 9) {
                                        if (!isSupported(periodType, i12)) {
                                        }
                                    }
                                }
                            }
                            return Long.MAX_VALUE;
                        }
                        if (i9 == 5) {
                            return Long.MAX_VALUE;
                        }
                    }
                    return j8;
                case 2:
                    i8 = readablePeriod.get(DurationFieldType.weeks());
                    j8 = i8;
                    if (j8 == 0) {
                        i9 = this.iPrintZeroSetting;
                        if (i9 == 1) {
                            if (isZero(readablePeriod)) {
                                fieldFormatterArr = this.iFieldFormatters;
                                i10 = this.iFieldType;
                                if (fieldFormatterArr[i10] == this) {
                                    iMin = Math.min(i10, 8);
                                    while (true) {
                                        iMin--;
                                        if (iMin >= 0) {
                                            if (isSupported(periodType, iMin)) {
                                            }
                                        }
                                    }
                                }
                            }
                            return Long.MAX_VALUE;
                        }
                        if (i9 == 2) {
                            if (isZero(readablePeriod)) {
                                fieldFormatterArr2 = this.iFieldFormatters;
                                i11 = this.iFieldType;
                                if (fieldFormatterArr2[i11] == this) {
                                    while (i12 <= 9) {
                                        if (!isSupported(periodType, i12)) {
                                        }
                                    }
                                }
                            }
                            return Long.MAX_VALUE;
                        }
                        if (i9 == 5) {
                            return Long.MAX_VALUE;
                        }
                    }
                    return j8;
                case 3:
                    i8 = readablePeriod.get(DurationFieldType.days());
                    j8 = i8;
                    if (j8 == 0) {
                        i9 = this.iPrintZeroSetting;
                        if (i9 == 1) {
                            if (isZero(readablePeriod)) {
                                fieldFormatterArr = this.iFieldFormatters;
                                i10 = this.iFieldType;
                                if (fieldFormatterArr[i10] == this) {
                                    iMin = Math.min(i10, 8);
                                    while (true) {
                                        iMin--;
                                        if (iMin >= 0) {
                                            if (isSupported(periodType, iMin)) {
                                            }
                                        }
                                    }
                                }
                            }
                            return Long.MAX_VALUE;
                        }
                        if (i9 == 2) {
                            if (isZero(readablePeriod)) {
                                fieldFormatterArr2 = this.iFieldFormatters;
                                i11 = this.iFieldType;
                                if (fieldFormatterArr2[i11] == this) {
                                    while (i12 <= 9) {
                                        if (!isSupported(periodType, i12)) {
                                        }
                                    }
                                }
                            }
                            return Long.MAX_VALUE;
                        }
                        if (i9 == 5) {
                            return Long.MAX_VALUE;
                        }
                    }
                    return j8;
                case 4:
                    i8 = readablePeriod.get(DurationFieldType.hours());
                    j8 = i8;
                    if (j8 == 0) {
                        i9 = this.iPrintZeroSetting;
                        if (i9 == 1) {
                            if (isZero(readablePeriod)) {
                                fieldFormatterArr = this.iFieldFormatters;
                                i10 = this.iFieldType;
                                if (fieldFormatterArr[i10] == this) {
                                    iMin = Math.min(i10, 8);
                                    while (true) {
                                        iMin--;
                                        if (iMin >= 0) {
                                            if (isSupported(periodType, iMin)) {
                                            }
                                        }
                                    }
                                }
                            }
                            return Long.MAX_VALUE;
                        }
                        if (i9 == 2) {
                            if (isZero(readablePeriod)) {
                                fieldFormatterArr2 = this.iFieldFormatters;
                                i11 = this.iFieldType;
                                if (fieldFormatterArr2[i11] == this) {
                                    while (i12 <= 9) {
                                        if (!isSupported(periodType, i12)) {
                                        }
                                    }
                                }
                            }
                            return Long.MAX_VALUE;
                        }
                        if (i9 == 5) {
                            return Long.MAX_VALUE;
                        }
                    }
                    return j8;
                case 5:
                    i8 = readablePeriod.get(DurationFieldType.minutes());
                    j8 = i8;
                    if (j8 == 0) {
                        i9 = this.iPrintZeroSetting;
                        if (i9 == 1) {
                            if (isZero(readablePeriod)) {
                                fieldFormatterArr = this.iFieldFormatters;
                                i10 = this.iFieldType;
                                if (fieldFormatterArr[i10] == this) {
                                    iMin = Math.min(i10, 8);
                                    while (true) {
                                        iMin--;
                                        if (iMin >= 0) {
                                            if (isSupported(periodType, iMin)) {
                                            }
                                        }
                                    }
                                }
                            }
                            return Long.MAX_VALUE;
                        }
                        if (i9 == 2) {
                            if (isZero(readablePeriod)) {
                                fieldFormatterArr2 = this.iFieldFormatters;
                                i11 = this.iFieldType;
                                if (fieldFormatterArr2[i11] == this) {
                                    while (i12 <= 9) {
                                        if (!isSupported(periodType, i12)) {
                                        }
                                    }
                                }
                            }
                            return Long.MAX_VALUE;
                        }
                        if (i9 == 5) {
                            return Long.MAX_VALUE;
                        }
                    }
                    return j8;
                case 6:
                    i8 = readablePeriod.get(DurationFieldType.seconds());
                    j8 = i8;
                    if (j8 == 0) {
                        i9 = this.iPrintZeroSetting;
                        if (i9 == 1) {
                            if (isZero(readablePeriod)) {
                                fieldFormatterArr = this.iFieldFormatters;
                                i10 = this.iFieldType;
                                if (fieldFormatterArr[i10] == this) {
                                    iMin = Math.min(i10, 8);
                                    while (true) {
                                        iMin--;
                                        if (iMin >= 0) {
                                            if (isSupported(periodType, iMin)) {
                                            }
                                        }
                                    }
                                }
                            }
                            return Long.MAX_VALUE;
                        }
                        if (i9 == 2) {
                            if (isZero(readablePeriod)) {
                                fieldFormatterArr2 = this.iFieldFormatters;
                                i11 = this.iFieldType;
                                if (fieldFormatterArr2[i11] == this) {
                                    while (i12 <= 9) {
                                        if (!isSupported(periodType, i12)) {
                                        }
                                    }
                                }
                            }
                            return Long.MAX_VALUE;
                        }
                        if (i9 == 5) {
                            return Long.MAX_VALUE;
                        }
                    }
                    return j8;
                case 7:
                    i8 = readablePeriod.get(DurationFieldType.millis());
                    j8 = i8;
                    if (j8 == 0) {
                        i9 = this.iPrintZeroSetting;
                        if (i9 == 1) {
                            if (isZero(readablePeriod)) {
                                fieldFormatterArr = this.iFieldFormatters;
                                i10 = this.iFieldType;
                                if (fieldFormatterArr[i10] == this) {
                                    iMin = Math.min(i10, 8);
                                    while (true) {
                                        iMin--;
                                        if (iMin >= 0) {
                                            if (isSupported(periodType, iMin)) {
                                            }
                                        }
                                    }
                                }
                            }
                            return Long.MAX_VALUE;
                        }
                        if (i9 == 2) {
                            if (isZero(readablePeriod)) {
                                fieldFormatterArr2 = this.iFieldFormatters;
                                i11 = this.iFieldType;
                                if (fieldFormatterArr2[i11] == this) {
                                    while (i12 <= 9) {
                                        if (!isSupported(periodType, i12)) {
                                        }
                                    }
                                }
                            }
                            return Long.MAX_VALUE;
                        }
                        if (i9 == 5) {
                            return Long.MAX_VALUE;
                        }
                    }
                    return j8;
                case 8:
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    j8 = (((long) readablePeriod.get(DurationFieldType.seconds())) * 1000) + ((long) readablePeriod.get(DurationFieldType.millis()));
                    if (j8 == 0) {
                        i9 = this.iPrintZeroSetting;
                        if (i9 == 1) {
                            if (isZero(readablePeriod)) {
                                fieldFormatterArr = this.iFieldFormatters;
                                i10 = this.iFieldType;
                                if (fieldFormatterArr[i10] == this) {
                                    iMin = Math.min(i10, 8);
                                    while (true) {
                                        iMin--;
                                        if (iMin >= 0) {
                                            if (isSupported(periodType, iMin)) {
                                            }
                                        }
                                    }
                                }
                            }
                            return Long.MAX_VALUE;
                        }
                        if (i9 == 2) {
                            if (isZero(readablePeriod)) {
                                fieldFormatterArr2 = this.iFieldFormatters;
                                i11 = this.iFieldType;
                                if (fieldFormatterArr2[i11] == this) {
                                    while (i12 <= 9) {
                                        if (!isSupported(periodType, i12)) {
                                        }
                                    }
                                }
                            }
                            return Long.MAX_VALUE;
                        }
                        if (i9 == 5) {
                            return Long.MAX_VALUE;
                        }
                    }
                    return j8;
                default:
                    return Long.MAX_VALUE;
            }
        }

        boolean isSupported(PeriodType periodType, int i8) {
            switch (i8) {
                case 0:
                    return periodType.isSupported(DurationFieldType.years());
                case 1:
                    return periodType.isSupported(DurationFieldType.months());
                case 2:
                    return periodType.isSupported(DurationFieldType.weeks());
                case 3:
                    return periodType.isSupported(DurationFieldType.days());
                case 4:
                    return periodType.isSupported(DurationFieldType.hours());
                case 5:
                    return periodType.isSupported(DurationFieldType.minutes());
                case 6:
                    return periodType.isSupported(DurationFieldType.seconds());
                case 7:
                    return periodType.isSupported(DurationFieldType.millis());
                case 8:
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    return periodType.isSupported(DurationFieldType.seconds()) || periodType.isSupported(DurationFieldType.millis());
                default:
                    return false;
            }
        }

        boolean isZero(ReadablePeriod readablePeriod) {
            int size = readablePeriod.size();
            for (int i8 = 0; i8 < size; i8++) {
                if (readablePeriod.getValue(i8) != 0) {
                    return false;
                }
            }
            return true;
        }

        @Override // org.joda.time.format.PeriodParser
        public int parseInto(ReadWritablePeriod readWritablePeriod, String str, int i8, Locale locale) {
            int iScan;
            int i9;
            PeriodFieldAffix periodFieldAffix;
            int i10;
            char cCharAt;
            int i11 = i8;
            boolean z8 = this.iPrintZeroSetting == 4;
            if (i11 >= str.length()) {
                return z8 ? ~i11 : i11;
            }
            PeriodFieldAffix periodFieldAffix2 = this.iPrefix;
            if (periodFieldAffix2 != null) {
                i11 = periodFieldAffix2.parse(str, i11);
                if (i11 < 0) {
                    return !z8 ? ~i11 : i11;
                }
                z8 = true;
            }
            PeriodFieldAffix periodFieldAffix3 = this.iSuffix;
            int i12 = -1;
            if (periodFieldAffix3 == null || z8) {
                iScan = -1;
            } else {
                iScan = periodFieldAffix3.scan(str, i11);
                if (iScan < 0) {
                    return !z8 ? ~iScan : iScan;
                }
                z8 = true;
            }
            if (!z8 && !isSupported(readWritablePeriod.getPeriodType(), this.iFieldType)) {
                return i11;
            }
            int iMin = iScan > 0 ? Math.min(this.iMaxParsedDigits, iScan - i11) : Math.min(this.iMaxParsedDigits, str.length() - i11);
            int i13 = 0;
            boolean z9 = false;
            boolean z10 = false;
            while (true) {
                if (i13 >= iMin) {
                    i9 = 1;
                    break;
                }
                int i14 = i11 + i13;
                char cCharAt2 = str.charAt(i14);
                i9 = 1;
                if (i13 != 0 || (!(cCharAt2 == '-' || cCharAt2 == '+') || this.iRejectSignedValues)) {
                    if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                        z9 = true;
                    } else {
                        if ((cCharAt2 != '.' && cCharAt2 != ',') || (((i10 = this.iFieldType) != 8 && i10 != 9) || i12 >= 0)) {
                            break;
                        }
                        iMin = Math.min(iMin + 1, str.length() - i11);
                        i12 = i14 + 1;
                    }
                    i13++;
                } else {
                    z10 = cCharAt2 == '-';
                    int i15 = i13 + 1;
                    if (i15 >= iMin || (cCharAt = str.charAt(i14 + 1)) < '0' || cCharAt > '9') {
                        break;
                    }
                    if (z10) {
                        i13 = i15;
                    } else {
                        i11++;
                    }
                    iMin = Math.min(iMin + 1, str.length() - i11);
                }
            }
            if (!z9) {
                return ~i11;
            }
            if (iScan >= 0 && i11 + i13 != iScan) {
                return i11;
            }
            int i16 = this.iFieldType;
            if (i16 != 8 && i16 != 9) {
                setFieldValue(readWritablePeriod, i16, parseInt(str, i11, i13));
            } else if (i12 < 0) {
                setFieldValue(readWritablePeriod, 6, parseInt(str, i11, i13));
                setFieldValue(readWritablePeriod, 7, 0);
            } else {
                int i17 = 0;
                int i18 = parseInt(str, i11, (i12 - i11) - 1);
                setFieldValue(readWritablePeriod, 6, i18);
                int i19 = (i11 + i13) - i12;
                if (i19 > 0) {
                    if (i19 >= 3) {
                        i17 = parseInt(str, i12, 3);
                    } else {
                        int i20 = parseInt(str, i12, i19);
                        i17 = i19 == i9 ? i20 * 100 : i20 * 10;
                    }
                    if (z10 || i18 < 0) {
                        i17 = -i17;
                    }
                }
                setFieldValue(readWritablePeriod, 7, i17);
            }
            int i21 = i11 + i13;
            return (i21 < 0 || (periodFieldAffix = this.iSuffix) == null) ? i21 : periodFieldAffix.parse(str, i21);
        }

        @Override // org.joda.time.format.PeriodPrinter
        public void printTo(StringBuffer stringBuffer, ReadablePeriod readablePeriod, Locale locale) {
            long fieldValue = getFieldValue(readablePeriod);
            if (fieldValue == Long.MAX_VALUE) {
                return;
            }
            int i8 = (int) fieldValue;
            if (this.iFieldType >= 8) {
                i8 = (int) (fieldValue / 1000);
            }
            PeriodFieldAffix periodFieldAffix = this.iPrefix;
            if (periodFieldAffix != null) {
                periodFieldAffix.printTo(stringBuffer, i8);
            }
            int length = stringBuffer.length();
            int i9 = this.iMinPrintedDigits;
            if (i9 <= 1) {
                FormatUtils.appendUnpaddedInteger(stringBuffer, i8);
            } else {
                FormatUtils.appendPaddedInteger(stringBuffer, i8, i9);
            }
            if (this.iFieldType >= 8) {
                int iAbs = (int) (Math.abs(fieldValue) % 1000);
                if (this.iFieldType == 8 || iAbs > 0) {
                    if (fieldValue < 0 && fieldValue > -1000) {
                        stringBuffer.insert(length, '-');
                    }
                    stringBuffer.append('.');
                    FormatUtils.appendPaddedInteger(stringBuffer, iAbs, 3);
                }
            }
            PeriodFieldAffix periodFieldAffix2 = this.iSuffix;
            if (periodFieldAffix2 != null) {
                periodFieldAffix2.printTo(stringBuffer, i8);
            }
        }

        void setFieldValue(ReadWritablePeriod readWritablePeriod, int i8, int i9) {
            switch (i8) {
                case 0:
                    readWritablePeriod.setYears(i9);
                    break;
                case 1:
                    readWritablePeriod.setMonths(i9);
                    break;
                case 2:
                    readWritablePeriod.setWeeks(i9);
                    break;
                case 3:
                    readWritablePeriod.setDays(i9);
                    break;
                case 4:
                    readWritablePeriod.setHours(i9);
                    break;
                case 5:
                    readWritablePeriod.setMinutes(i9);
                    break;
                case 6:
                    readWritablePeriod.setSeconds(i9);
                    break;
                case 7:
                    readWritablePeriod.setMillis(i9);
                    break;
            }
        }

        FieldFormatter(FieldFormatter fieldFormatter, PeriodFieldAffix periodFieldAffix) {
            this.iMinPrintedDigits = fieldFormatter.iMinPrintedDigits;
            this.iPrintZeroSetting = fieldFormatter.iPrintZeroSetting;
            this.iMaxParsedDigits = fieldFormatter.iMaxParsedDigits;
            this.iRejectSignedValues = fieldFormatter.iRejectSignedValues;
            this.iFieldType = fieldFormatter.iFieldType;
            this.iFieldFormatters = fieldFormatter.iFieldFormatters;
            this.iPrefix = fieldFormatter.iPrefix;
            PeriodFieldAffix periodFieldAffix2 = fieldFormatter.iSuffix;
            this.iSuffix = periodFieldAffix2 != null ? new CompositeAffix(periodFieldAffix2, periodFieldAffix) : periodFieldAffix;
        }

        @Override // org.joda.time.format.PeriodPrinter
        public void printTo(Writer writer, ReadablePeriod readablePeriod, Locale locale) throws IOException {
            long fieldValue = getFieldValue(readablePeriod);
            if (fieldValue == Long.MAX_VALUE) {
                return;
            }
            int i8 = (int) fieldValue;
            if (this.iFieldType >= 8) {
                i8 = (int) (fieldValue / 1000);
            }
            PeriodFieldAffix periodFieldAffix = this.iPrefix;
            if (periodFieldAffix != null) {
                periodFieldAffix.printTo(writer, i8);
            }
            int i9 = this.iMinPrintedDigits;
            if (i9 <= 1) {
                FormatUtils.writeUnpaddedInteger(writer, i8);
            } else {
                FormatUtils.writePaddedInteger(writer, i8, i9);
            }
            if (this.iFieldType >= 8) {
                int iAbs = (int) (Math.abs(fieldValue) % 1000);
                if (this.iFieldType == 8 || iAbs > 0) {
                    writer.write(46);
                    FormatUtils.writePaddedInteger(writer, iAbs, 3);
                }
            }
            PeriodFieldAffix periodFieldAffix2 = this.iSuffix;
            if (periodFieldAffix2 != null) {
                periodFieldAffix2.printTo(writer, i8);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class Separator implements PeriodPrinter, PeriodParser {
        private volatile PeriodParser iAfterParser;
        private volatile PeriodPrinter iAfterPrinter;
        private final PeriodParser iBeforeParser;
        private final PeriodPrinter iBeforePrinter;
        private final String iFinalText;
        private final String[] iParsedForms;
        private final String iText;
        private final boolean iUseAfter;
        private final boolean iUseBefore;

        Separator(String str, String str2, String[] strArr, PeriodPrinter periodPrinter, PeriodParser periodParser, boolean z8, boolean z9) {
            this.iText = str;
            this.iFinalText = str2;
            if ((str2 == null || str.equals(str2)) && (strArr == null || strArr.length == 0)) {
                this.iParsedForms = new String[]{str};
            } else {
                TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                treeSet.add(str);
                treeSet.add(str2);
                if (strArr != null) {
                    int length = strArr.length;
                    while (true) {
                        length--;
                        if (length < 0) {
                            break;
                        } else {
                            treeSet.add(strArr[length]);
                        }
                    }
                }
                ArrayList arrayList = new ArrayList(treeSet);
                Collections.reverse(arrayList);
                this.iParsedForms = (String[]) arrayList.toArray(new String[arrayList.size()]);
            }
            this.iBeforePrinter = periodPrinter;
            this.iBeforeParser = periodParser;
            this.iUseBefore = z8;
            this.iUseAfter = z9;
        }

        @Override // org.joda.time.format.PeriodPrinter
        public int calculatePrintedLength(ReadablePeriod readablePeriod, Locale locale) {
            int length;
            PeriodPrinter periodPrinter = this.iBeforePrinter;
            PeriodPrinter periodPrinter2 = this.iAfterPrinter;
            int iCalculatePrintedLength = periodPrinter.calculatePrintedLength(readablePeriod, locale) + periodPrinter2.calculatePrintedLength(readablePeriod, locale);
            if (!this.iUseBefore) {
                if (this.iUseAfter && periodPrinter2.countFieldsToPrint(readablePeriod, 1, locale) > 0) {
                    length = this.iText.length();
                    return iCalculatePrintedLength + length;
                }
                return iCalculatePrintedLength;
            }
            if (periodPrinter.countFieldsToPrint(readablePeriod, 1, locale) > 0) {
                if (this.iUseAfter) {
                    int iCountFieldsToPrint = periodPrinter2.countFieldsToPrint(readablePeriod, 2, locale);
                    if (iCountFieldsToPrint > 0) {
                        length = (iCountFieldsToPrint > 1 ? this.iText : this.iFinalText).length();
                    }
                } else {
                    length = this.iText.length();
                }
                return iCalculatePrintedLength + length;
            }
            return iCalculatePrintedLength;
        }

        @Override // org.joda.time.format.PeriodPrinter
        public int countFieldsToPrint(ReadablePeriod readablePeriod, int i8, Locale locale) {
            int iCountFieldsToPrint = this.iBeforePrinter.countFieldsToPrint(readablePeriod, i8, locale);
            return iCountFieldsToPrint < i8 ? iCountFieldsToPrint + this.iAfterPrinter.countFieldsToPrint(readablePeriod, i8, locale) : iCountFieldsToPrint;
        }

        Separator finish(PeriodPrinter periodPrinter, PeriodParser periodParser) {
            this.iAfterPrinter = periodPrinter;
            this.iAfterParser = periodParser;
            return this;
        }

        @Override // org.joda.time.format.PeriodParser
        public int parseInto(ReadWritablePeriod readWritablePeriod, String str, int i8, Locale locale) {
            String str2;
            int i9;
            int into = this.iBeforeParser.parseInto(readWritablePeriod, str, i8, locale);
            if (into < 0) {
                return into;
            }
            int length = 0;
            if (into > i8) {
                String[] strArr = this.iParsedForms;
                int length2 = strArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length2) {
                        str2 = str;
                        i9 = -1;
                    } else {
                        String str3 = strArr[i10];
                        if (str3 == null || str3.length() == 0) {
                            str2 = str;
                        } else {
                            str2 = str;
                            if (!str2.regionMatches(true, into, str3, 0, str3.length())) {
                                i10++;
                                str = str2;
                            }
                        }
                        length = str3 != null ? str3.length() : 0;
                        into += length;
                        int i11 = length;
                        length = 1;
                        i9 = i11;
                    }
                }
            } else {
                str2 = str;
                i9 = -1;
            }
            int into2 = this.iAfterParser.parseInto(readWritablePeriod, str2, into, locale);
            if (into2 < 0) {
                return into2;
            }
            if (length == 0 || into2 != into || i9 <= 0) {
                return (into2 <= into || length != 0 || this.iUseBefore) ? into2 : ~into;
            }
            return ~into;
        }

        @Override // org.joda.time.format.PeriodPrinter
        public void printTo(StringBuffer stringBuffer, ReadablePeriod readablePeriod, Locale locale) {
            PeriodPrinter periodPrinter = this.iBeforePrinter;
            PeriodPrinter periodPrinter2 = this.iAfterPrinter;
            periodPrinter.printTo(stringBuffer, readablePeriod, locale);
            if (this.iUseBefore) {
                if (periodPrinter.countFieldsToPrint(readablePeriod, 1, locale) > 0) {
                    if (this.iUseAfter) {
                        int iCountFieldsToPrint = periodPrinter2.countFieldsToPrint(readablePeriod, 2, locale);
                        if (iCountFieldsToPrint > 0) {
                            stringBuffer.append(iCountFieldsToPrint > 1 ? this.iText : this.iFinalText);
                        }
                    } else {
                        stringBuffer.append(this.iText);
                    }
                }
            } else if (this.iUseAfter && periodPrinter2.countFieldsToPrint(readablePeriod, 1, locale) > 0) {
                stringBuffer.append(this.iText);
            }
            periodPrinter2.printTo(stringBuffer, readablePeriod, locale);
        }

        @Override // org.joda.time.format.PeriodPrinter
        public void printTo(Writer writer, ReadablePeriod readablePeriod, Locale locale) throws IOException {
            PeriodPrinter periodPrinter = this.iBeforePrinter;
            PeriodPrinter periodPrinter2 = this.iAfterPrinter;
            periodPrinter.printTo(writer, readablePeriod, locale);
            if (this.iUseBefore) {
                if (periodPrinter.countFieldsToPrint(readablePeriod, 1, locale) > 0) {
                    if (this.iUseAfter) {
                        int iCountFieldsToPrint = periodPrinter2.countFieldsToPrint(readablePeriod, 2, locale);
                        if (iCountFieldsToPrint > 0) {
                            writer.write(iCountFieldsToPrint > 1 ? this.iText : this.iFinalText);
                        }
                    } else {
                        writer.write(this.iText);
                    }
                }
            } else if (this.iUseAfter && periodPrinter2.countFieldsToPrint(readablePeriod, 1, locale) > 0) {
                writer.write(this.iText);
            }
            periodPrinter2.printTo(writer, readablePeriod, locale);
        }
    }
}
