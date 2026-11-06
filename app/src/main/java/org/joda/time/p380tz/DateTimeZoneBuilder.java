package org.joda.time.p380tz;

import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.DateFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.joda.time.Chronology;
import org.joda.time.DateTime;
import org.joda.time.DateTimeUtils;
import org.joda.time.DateTimeZone;
import org.joda.time.Period;
import org.joda.time.PeriodType;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class DateTimeZoneBuilder {
    private final ArrayList<RuleSet> iRuleSets = new ArrayList<>(10);

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class DSTZone extends DateTimeZone {
        private static final long serialVersionUID = 6941492635554961361L;
        final Recurrence iEndRecurrence;
        final int iStandardOffset;
        final Recurrence iStartRecurrence;

        DSTZone(String str, int i8, Recurrence recurrence, Recurrence recurrence2) {
            super(str);
            this.iStandardOffset = i8;
            this.iStartRecurrence = recurrence;
            this.iEndRecurrence = recurrence2;
        }

        private Recurrence findMatchingRecurrence(long j8) {
            long next;
            int i8 = this.iStandardOffset;
            Recurrence recurrence = this.iStartRecurrence;
            Recurrence recurrence2 = this.iEndRecurrence;
            try {
                next = recurrence.next(j8, i8, recurrence2.getSaveMillis());
            } catch (ArithmeticException | IllegalArgumentException unused) {
                next = j8;
            }
            try {
                j8 = recurrence2.next(j8, i8, recurrence.getSaveMillis());
            } catch (ArithmeticException | IllegalArgumentException unused2) {
            }
            return next > j8 ? recurrence : recurrence2;
        }

        static DSTZone readFrom(DataInput dataInput, String str) {
            return new DSTZone(str, (int) DateTimeZoneBuilder.readMillis(dataInput), Recurrence.readFrom(dataInput), Recurrence.readFrom(dataInput));
        }

        @Override // org.joda.time.DateTimeZone
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof DSTZone) {
                DSTZone dSTZone = (DSTZone) obj;
                if (getID().equals(dSTZone.getID()) && this.iStandardOffset == dSTZone.iStandardOffset && this.iStartRecurrence.equals(dSTZone.iStartRecurrence) && this.iEndRecurrence.equals(dSTZone.iEndRecurrence)) {
                    return true;
                }
            }
            return false;
        }

        @Override // org.joda.time.DateTimeZone
        public String getNameKey(long j8) {
            return findMatchingRecurrence(j8).getNameKey();
        }

        @Override // org.joda.time.DateTimeZone
        public int getOffset(long j8) {
            return this.iStandardOffset + findMatchingRecurrence(j8).getSaveMillis();
        }

        @Override // org.joda.time.DateTimeZone
        public int getStandardOffset(long j8) {
            return this.iStandardOffset;
        }

        @Override // org.joda.time.DateTimeZone
        public int hashCode() {
            return Arrays.hashCode(new Object[]{Integer.valueOf(this.iStandardOffset), this.iStartRecurrence, this.iEndRecurrence});
        }

        @Override // org.joda.time.DateTimeZone
        public boolean isFixed() {
            return false;
        }

        @Override // org.joda.time.DateTimeZone
        public long nextTransition(long j8) {
            long next;
            int i8 = this.iStandardOffset;
            Recurrence recurrence = this.iStartRecurrence;
            Recurrence recurrence2 = this.iEndRecurrence;
            try {
                next = recurrence.next(j8, i8, recurrence2.getSaveMillis());
                if (j8 > 0 && next < 0) {
                    next = j8;
                }
            } catch (ArithmeticException | IllegalArgumentException unused) {
            }
            try {
                long next2 = recurrence2.next(j8, i8, recurrence.getSaveMillis());
                if (j8 <= 0 || next2 >= 0) {
                    j8 = next2;
                }
            } catch (ArithmeticException | IllegalArgumentException unused2) {
            }
            return next > j8 ? j8 : next;
        }

        @Override // org.joda.time.DateTimeZone
        public long previousTransition(long j8) {
            long jPrevious;
            long j9 = j8 + 1;
            int i8 = this.iStandardOffset;
            Recurrence recurrence = this.iStartRecurrence;
            Recurrence recurrence2 = this.iEndRecurrence;
            try {
                jPrevious = recurrence.previous(j9, i8, recurrence2.getSaveMillis());
                if (j9 < 0 && jPrevious > 0) {
                    jPrevious = j9;
                }
            } catch (ArithmeticException | IllegalArgumentException unused) {
            }
            try {
                long jPrevious2 = recurrence2.previous(j9, i8, recurrence.getSaveMillis());
                if (j9 >= 0 || jPrevious2 <= 0) {
                    j9 = jPrevious2;
                }
            } catch (ArithmeticException | IllegalArgumentException unused2) {
            }
            if (jPrevious <= j9) {
                jPrevious = j9;
            }
            return jPrevious - 1;
        }

        public void writeTo(DataOutput dataOutput) throws IOException {
            DateTimeZoneBuilder.writeMillis(dataOutput, this.iStandardOffset);
            this.iStartRecurrence.writeTo(dataOutput);
            this.iEndRecurrence.writeTo(dataOutput);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class OfYear {
        final boolean iAdvance;
        final int iDayOfMonth;
        final int iDayOfWeek;
        final int iMillisOfDay;
        final char iMode;
        final int iMonthOfYear;

        OfYear(char c9, int i8, int i9, int i10, boolean z8, int i11) {
            if (c9 != 'u' && c9 != 'w' && c9 != 's') {
                throw new IllegalArgumentException("Unknown mode: " + c9);
            }
            this.iMode = c9;
            this.iMonthOfYear = i8;
            this.iDayOfMonth = i9;
            this.iDayOfWeek = i10;
            this.iAdvance = z8;
            this.iMillisOfDay = i11;
        }

        static OfYear readFrom(DataInput dataInput) {
            return new OfYear((char) dataInput.readUnsignedByte(), dataInput.readUnsignedByte(), dataInput.readByte(), dataInput.readUnsignedByte(), dataInput.readBoolean(), (int) DateTimeZoneBuilder.readMillis(dataInput));
        }

        private long setDayOfMonth(Chronology chronology, long j8) {
            if (this.iDayOfMonth >= 0) {
                return chronology.dayOfMonth().set(j8, this.iDayOfMonth);
            }
            return chronology.dayOfMonth().add(chronology.monthOfYear().add(chronology.dayOfMonth().set(j8, 1), 1), this.iDayOfMonth);
        }

        private long setDayOfMonthNext(Chronology chronology, long j8) {
            try {
                return setDayOfMonth(chronology, j8);
            } catch (IllegalArgumentException e9) {
                if (this.iMonthOfYear != 2 || this.iDayOfMonth != 29) {
                    throw e9;
                }
                while (!chronology.year().isLeap(j8)) {
                    j8 = chronology.year().add(j8, 1);
                }
                return setDayOfMonth(chronology, j8);
            }
        }

        private long setDayOfMonthPrevious(Chronology chronology, long j8) {
            try {
                return setDayOfMonth(chronology, j8);
            } catch (IllegalArgumentException e9) {
                if (this.iMonthOfYear != 2 || this.iDayOfMonth != 29) {
                    throw e9;
                }
                while (!chronology.year().isLeap(j8)) {
                    j8 = chronology.year().add(j8, -1);
                }
                return setDayOfMonth(chronology, j8);
            }
        }

        private long setDayOfWeek(Chronology chronology, long j8) {
            int i8 = this.iDayOfWeek - chronology.dayOfWeek().get(j8);
            if (i8 == 0) {
                return j8;
            }
            if (this.iAdvance) {
                if (i8 < 0) {
                    i8 += 7;
                }
            } else if (i8 > 0) {
                i8 -= 7;
            }
            return chronology.dayOfWeek().add(j8, i8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof OfYear) {
                OfYear ofYear = (OfYear) obj;
                if (this.iMode == ofYear.iMode && this.iMonthOfYear == ofYear.iMonthOfYear && this.iDayOfMonth == ofYear.iDayOfMonth && this.iDayOfWeek == ofYear.iDayOfWeek && this.iAdvance == ofYear.iAdvance && this.iMillisOfDay == ofYear.iMillisOfDay) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{Character.valueOf(this.iMode), Integer.valueOf(this.iMonthOfYear), Integer.valueOf(this.iDayOfMonth), Integer.valueOf(this.iDayOfWeek), Boolean.valueOf(this.iAdvance), Integer.valueOf(this.iMillisOfDay)});
        }

        public long next(long j8, int i8, int i9) {
            char c9 = this.iMode;
            if (c9 == 'w') {
                i8 += i9;
            } else if (c9 != 's') {
                i8 = 0;
            }
            long j9 = i8;
            long j10 = j8 + j9;
            ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
            long dayOfMonthNext = setDayOfMonthNext(instanceUTC, instanceUTC.millisOfDay().add(instanceUTC.millisOfDay().set(instanceUTC.monthOfYear().set(j10, this.iMonthOfYear), 0), Math.min(this.iMillisOfDay, 86399999)));
            if (this.iDayOfWeek != 0) {
                dayOfMonthNext = setDayOfWeek(instanceUTC, dayOfMonthNext);
                if (dayOfMonthNext <= j10) {
                    dayOfMonthNext = setDayOfWeek(instanceUTC, setDayOfMonthNext(instanceUTC, instanceUTC.monthOfYear().set(instanceUTC.year().add(dayOfMonthNext, 1), this.iMonthOfYear)));
                }
            } else if (dayOfMonthNext <= j10) {
                dayOfMonthNext = setDayOfMonthNext(instanceUTC, instanceUTC.year().add(dayOfMonthNext, 1));
            }
            return instanceUTC.millisOfDay().add(instanceUTC.millisOfDay().set(dayOfMonthNext, 0), this.iMillisOfDay) - j9;
        }

        public long previous(long j8, int i8, int i9) {
            char c9 = this.iMode;
            if (c9 == 'w') {
                i8 += i9;
            } else if (c9 != 's') {
                i8 = 0;
            }
            long j9 = i8;
            long j10 = j8 + j9;
            ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
            long dayOfMonthPrevious = setDayOfMonthPrevious(instanceUTC, instanceUTC.millisOfDay().add(instanceUTC.millisOfDay().set(instanceUTC.monthOfYear().set(j10, this.iMonthOfYear), 0), this.iMillisOfDay));
            if (this.iDayOfWeek != 0) {
                dayOfMonthPrevious = setDayOfWeek(instanceUTC, dayOfMonthPrevious);
                if (dayOfMonthPrevious >= j10) {
                    dayOfMonthPrevious = setDayOfWeek(instanceUTC, setDayOfMonthPrevious(instanceUTC, instanceUTC.monthOfYear().set(instanceUTC.year().add(dayOfMonthPrevious, -1), this.iMonthOfYear)));
                }
            } else if (dayOfMonthPrevious >= j10) {
                dayOfMonthPrevious = setDayOfMonthPrevious(instanceUTC, instanceUTC.year().add(dayOfMonthPrevious, -1));
            }
            return instanceUTC.millisOfDay().add(instanceUTC.millisOfDay().set(dayOfMonthPrevious, 0), this.iMillisOfDay) - j9;
        }

        public long setInstant(int i8, int i9, int i10) {
            char c9 = this.iMode;
            if (c9 == 'w') {
                i9 += i10;
            } else if (c9 != 's') {
                i9 = 0;
            }
            ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
            long dayOfMonth = setDayOfMonth(instanceUTC, instanceUTC.millisOfDay().set(instanceUTC.monthOfYear().set(instanceUTC.year().set(0L, i8), this.iMonthOfYear), this.iMillisOfDay));
            if (this.iDayOfWeek != 0) {
                dayOfMonth = setDayOfWeek(instanceUTC, dayOfMonth);
            }
            return dayOfMonth - ((long) i9);
        }

        public String toString() {
            return "[OfYear]\nMode: " + this.iMode + "\nMonthOfYear: " + this.iMonthOfYear + "\nDayOfMonth: " + this.iDayOfMonth + "\nDayOfWeek: " + this.iDayOfWeek + "\nAdvanceDayOfWeek: " + this.iAdvance + "\nMillisOfDay: " + this.iMillisOfDay + '\n';
        }

        public void writeTo(DataOutput dataOutput) throws IOException {
            dataOutput.writeByte(this.iMode);
            dataOutput.writeByte(this.iMonthOfYear);
            dataOutput.writeByte(this.iDayOfMonth);
            dataOutput.writeByte(this.iDayOfWeek);
            dataOutput.writeBoolean(this.iAdvance);
            DateTimeZoneBuilder.writeMillis(dataOutput, this.iMillisOfDay);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class PrecalculatedZone extends DateTimeZone {
        private static final long serialVersionUID = 7811976468055766265L;
        private final String[] iNameKeys;
        private final int[] iStandardOffsets;
        private final DSTZone iTailZone;
        private final long[] iTransitions;
        private final int[] iWallOffsets;

        private PrecalculatedZone(String str, long[] jArr, int[] iArr, int[] iArr2, String[] strArr, DSTZone dSTZone) {
            super(str);
            this.iTransitions = jArr;
            this.iWallOffsets = iArr;
            this.iStandardOffsets = iArr2;
            this.iNameKeys = strArr;
            this.iTailZone = dSTZone;
        }

        static PrecalculatedZone create(String str, boolean z8, ArrayList<Transition> arrayList, DSTZone dSTZone) {
            DSTZone dSTZone2;
            int i8;
            int size = arrayList.size();
            if (size == 0) {
                throw new IllegalArgumentException();
            }
            long[] jArr = new long[size];
            int[] iArr = new int[size];
            int[] iArr2 = new int[size];
            String[] strArr = new String[size];
            int i9 = 0;
            Transition transition = null;
            int i10 = 0;
            while (i10 < size) {
                Transition transition2 = arrayList.get(i10);
                if (!transition2.isTransitionFrom(transition)) {
                    throw new IllegalArgumentException(str);
                }
                jArr[i10] = transition2.getMillis();
                iArr[i10] = transition2.getWallOffset();
                iArr2[i10] = transition2.getStandardOffset();
                strArr[i10] = transition2.getNameKey();
                i10++;
                transition = transition2;
            }
            String[] strArr2 = new String[5];
            for (String[] strArr3 : new DateFormatSymbols(Locale.ENGLISH).getZoneStrings()) {
                if (strArr3 != null && strArr3.length == 5 && str.equals(strArr3[0])) {
                    strArr2 = strArr3;
                }
            }
            ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
            while (i9 < size - 1) {
                String str2 = strArr[i9];
                int i11 = i9 + 1;
                String str3 = strArr[i11];
                long j8 = iArr[i9];
                int i12 = size;
                int i13 = i9;
                long j9 = iArr[i11];
                long j10 = iArr2[i13];
                long j11 = iArr2[i11];
                Period period = new Period(jArr[i13], jArr[i11], PeriodType.yearMonthDay(), instanceUTC);
                ISOChronology iSOChronology = instanceUTC;
                if (j8 != j9 && j10 == j11 && str2.equals(str3) && period.getYears() == 0 && period.getMonths() > 4 && period.getMonths() < 8 && str2.equals(strArr2[2]) && str2.equals(strArr2[4])) {
                    if (ZoneInfoLogger.verbose()) {
                        System.out.println("Fixing duplicate name key - " + str3);
                        System.out.println("     - " + new DateTime(jArr[i13], iSOChronology) + " - " + new DateTime(jArr[i11], iSOChronology));
                    }
                    if (j8 > j9) {
                        strArr[i13] = (str2 + "-Summer").intern();
                    } else {
                        strArr[i11] = (str3 + "-Summer").intern();
                        i8 = i11;
                    }
                    i9 = i8 + 1;
                    instanceUTC = iSOChronology;
                    strArr = strArr;
                    iArr = iArr;
                    iArr2 = iArr2;
                    size = i12;
                } else {
                    iArr = iArr;
                    iArr2 = iArr2;
                    strArr = strArr;
                }
                i8 = i13;
                i9 = i8 + 1;
                instanceUTC = iSOChronology;
                strArr = strArr;
                iArr = iArr;
                iArr2 = iArr2;
                size = i12;
            }
            int[] iArr3 = iArr;
            int[] iArr4 = iArr2;
            String[] strArr4 = strArr;
            if (dSTZone == null || !dSTZone.iStartRecurrence.getNameKey().equals(dSTZone.iEndRecurrence.getNameKey())) {
                dSTZone2 = dSTZone;
            } else {
                if (ZoneInfoLogger.verbose()) {
                    System.out.println("Fixing duplicate recurrent name key - " + dSTZone.iStartRecurrence.getNameKey());
                }
                dSTZone2 = dSTZone.iStartRecurrence.getSaveMillis() > 0 ? new DSTZone(dSTZone.getID(), dSTZone.iStandardOffset, dSTZone.iStartRecurrence.renameAppend("-Summer"), dSTZone.iEndRecurrence) : new DSTZone(dSTZone.getID(), dSTZone.iStandardOffset, dSTZone.iStartRecurrence, dSTZone.iEndRecurrence.renameAppend("-Summer"));
            }
            return new PrecalculatedZone(z8 ? str : "", jArr, iArr3, iArr4, strArr4, dSTZone2);
        }

        static PrecalculatedZone readFrom(DataInput dataInput, String str) throws IOException {
            int unsignedByte;
            int unsignedShort = dataInput.readUnsignedShort();
            String[] strArr = new String[unsignedShort];
            for (int i8 = 0; i8 < unsignedShort; i8++) {
                strArr[i8] = dataInput.readUTF();
            }
            int i9 = dataInput.readInt();
            long[] jArr = new long[i9];
            int[] iArr = new int[i9];
            int[] iArr2 = new int[i9];
            String[] strArr2 = new String[i9];
            for (int i10 = 0; i10 < i9; i10++) {
                jArr[i10] = DateTimeZoneBuilder.readMillis(dataInput);
                iArr[i10] = (int) DateTimeZoneBuilder.readMillis(dataInput);
                iArr2[i10] = (int) DateTimeZoneBuilder.readMillis(dataInput);
                if (unsignedShort < 256) {
                    try {
                        unsignedByte = dataInput.readUnsignedByte();
                    } catch (ArrayIndexOutOfBoundsException unused) {
                        throw new IOException("Invalid encoding");
                    }
                } else {
                    unsignedByte = dataInput.readUnsignedShort();
                }
                strArr2[i10] = strArr[unsignedByte];
            }
            return new PrecalculatedZone(str, jArr, iArr, iArr2, strArr2, dataInput.readBoolean() ? DSTZone.readFrom(dataInput, str) : null);
        }

        @Override // org.joda.time.DateTimeZone
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PrecalculatedZone) {
                PrecalculatedZone precalculatedZone = (PrecalculatedZone) obj;
                if (getID().equals(precalculatedZone.getID()) && Arrays.equals(this.iTransitions, precalculatedZone.iTransitions) && Arrays.equals(this.iNameKeys, precalculatedZone.iNameKeys) && Arrays.equals(this.iWallOffsets, precalculatedZone.iWallOffsets) && Arrays.equals(this.iStandardOffsets, precalculatedZone.iStandardOffsets)) {
                    DSTZone dSTZone = this.iTailZone;
                    DSTZone dSTZone2 = precalculatedZone.iTailZone;
                    if (dSTZone != null ? dSTZone.equals(dSTZone2) : dSTZone2 == null) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // org.joda.time.DateTimeZone
        public String getNameKey(long j8) {
            long[] jArr = this.iTransitions;
            int iBinarySearch = Arrays.binarySearch(jArr, j8);
            if (iBinarySearch >= 0) {
                return this.iNameKeys[iBinarySearch];
            }
            int i8 = ~iBinarySearch;
            if (i8 < jArr.length) {
                return i8 > 0 ? this.iNameKeys[i8 - 1] : "UTC";
            }
            DSTZone dSTZone = this.iTailZone;
            return dSTZone == null ? this.iNameKeys[i8 - 1] : dSTZone.getNameKey(j8);
        }

        @Override // org.joda.time.DateTimeZone
        public int getOffset(long j8) {
            long[] jArr = this.iTransitions;
            int iBinarySearch = Arrays.binarySearch(jArr, j8);
            if (iBinarySearch >= 0) {
                return this.iWallOffsets[iBinarySearch];
            }
            int i8 = ~iBinarySearch;
            if (i8 >= jArr.length) {
                DSTZone dSTZone = this.iTailZone;
                return dSTZone == null ? this.iWallOffsets[i8 - 1] : dSTZone.getOffset(j8);
            }
            if (i8 > 0) {
                return this.iWallOffsets[i8 - 1];
            }
            return 0;
        }

        @Override // org.joda.time.DateTimeZone
        public int getStandardOffset(long j8) {
            long[] jArr = this.iTransitions;
            int iBinarySearch = Arrays.binarySearch(jArr, j8);
            if (iBinarySearch >= 0) {
                return this.iStandardOffsets[iBinarySearch];
            }
            int i8 = ~iBinarySearch;
            if (i8 >= jArr.length) {
                DSTZone dSTZone = this.iTailZone;
                return dSTZone == null ? this.iStandardOffsets[i8 - 1] : dSTZone.getStandardOffset(j8);
            }
            if (i8 > 0) {
                return this.iStandardOffsets[i8 - 1];
            }
            return 0;
        }

        @Override // org.joda.time.DateTimeZone
        public int hashCode() {
            return getID().hashCode();
        }

        public boolean isCachable() {
            if (this.iTailZone != null) {
                return true;
            }
            long[] jArr = this.iTransitions;
            if (jArr.length <= 1) {
                return false;
            }
            double d9 = 0.0d;
            int i8 = 0;
            for (int i9 = 1; i9 < jArr.length; i9++) {
                long j8 = jArr[i9] - jArr[i9 - 1];
                if (j8 < 63158400000L) {
                    d9 += j8;
                    i8++;
                }
            }
            return i8 > 0 && (d9 / ((double) i8)) / 8.64E7d >= 25.0d;
        }

        @Override // org.joda.time.DateTimeZone
        public boolean isFixed() {
            return false;
        }

        @Override // org.joda.time.DateTimeZone
        public long nextTransition(long j8) {
            long[] jArr = this.iTransitions;
            int iBinarySearch = Arrays.binarySearch(jArr, j8);
            int i8 = iBinarySearch >= 0 ? iBinarySearch + 1 : ~iBinarySearch;
            if (i8 < jArr.length) {
                return jArr[i8];
            }
            DSTZone dSTZone = this.iTailZone;
            if (dSTZone == null) {
                return j8;
            }
            long j9 = jArr[jArr.length - 1];
            if (j8 < j9) {
                j8 = j9;
            }
            return dSTZone.nextTransition(j8);
        }

        @Override // org.joda.time.DateTimeZone
        public long previousTransition(long j8) {
            long[] jArr = this.iTransitions;
            int iBinarySearch = Arrays.binarySearch(jArr, j8);
            if (iBinarySearch < 0) {
                int i8 = ~iBinarySearch;
                if (i8 >= jArr.length) {
                    DSTZone dSTZone = this.iTailZone;
                    if (dSTZone != null) {
                        long jPreviousTransition = dSTZone.previousTransition(j8);
                        if (jPreviousTransition < j8) {
                            return jPreviousTransition;
                        }
                    }
                    long j9 = jArr[i8 - 1];
                    if (j9 > Long.MIN_VALUE) {
                        return j9 - 1;
                    }
                } else if (i8 > 0) {
                    long j10 = jArr[i8 - 1];
                    if (j10 > Long.MIN_VALUE) {
                        return j10 - 1;
                    }
                }
            } else if (j8 > Long.MIN_VALUE) {
                return j8 - 1;
            }
            return j8;
        }

        public void writeTo(DataOutput dataOutput) throws IOException {
            int length = this.iTransitions.length;
            HashSet hashSet = new HashSet();
            for (int i8 = 0; i8 < length; i8++) {
                hashSet.add(this.iNameKeys[i8]);
            }
            int size = hashSet.size();
            if (size > 65535) {
                throw new UnsupportedOperationException("String pool is too large");
            }
            String[] strArr = new String[size];
            Iterator it = hashSet.iterator();
            int i9 = 0;
            while (it.hasNext()) {
                strArr[i9] = (String) it.next();
                i9++;
            }
            dataOutput.writeShort(size);
            for (int i10 = 0; i10 < size; i10++) {
                dataOutput.writeUTF(strArr[i10]);
            }
            dataOutput.writeInt(length);
            for (int i11 = 0; i11 < length; i11++) {
                DateTimeZoneBuilder.writeMillis(dataOutput, this.iTransitions[i11]);
                DateTimeZoneBuilder.writeMillis(dataOutput, this.iWallOffsets[i11]);
                DateTimeZoneBuilder.writeMillis(dataOutput, this.iStandardOffsets[i11]);
                String str = this.iNameKeys[i11];
                for (int i12 = 0; i12 < size; i12++) {
                    if (strArr[i12].equals(str)) {
                        if (size < 256) {
                            dataOutput.writeByte(i12);
                            break;
                        } else {
                            dataOutput.writeShort(i12);
                            break;
                        }
                    }
                }
            }
            dataOutput.writeBoolean(this.iTailZone != null);
            DSTZone dSTZone = this.iTailZone;
            if (dSTZone != null) {
                dSTZone.writeTo(dataOutput);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class Recurrence {
        final String iNameKey;
        final OfYear iOfYear;
        final int iSaveMillis;

        Recurrence(OfYear ofYear, String str, int i8) {
            this.iOfYear = ofYear;
            this.iNameKey = str;
            this.iSaveMillis = i8;
        }

        static Recurrence readFrom(DataInput dataInput) {
            return new Recurrence(OfYear.readFrom(dataInput), dataInput.readUTF(), (int) DateTimeZoneBuilder.readMillis(dataInput));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Recurrence) {
                Recurrence recurrence = (Recurrence) obj;
                if (this.iSaveMillis == recurrence.iSaveMillis && this.iNameKey.equals(recurrence.iNameKey) && this.iOfYear.equals(recurrence.iOfYear)) {
                    return true;
                }
            }
            return false;
        }

        public String getNameKey() {
            return this.iNameKey;
        }

        public OfYear getOfYear() {
            return this.iOfYear;
        }

        public int getSaveMillis() {
            return this.iSaveMillis;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{Integer.valueOf(this.iSaveMillis), this.iNameKey, this.iOfYear});
        }

        public long next(long j8, int i8, int i9) {
            return this.iOfYear.next(j8, i8, i9);
        }

        public long previous(long j8, int i8, int i9) {
            return this.iOfYear.previous(j8, i8, i9);
        }

        Recurrence rename(String str) {
            return new Recurrence(this.iOfYear, str, this.iSaveMillis);
        }

        Recurrence renameAppend(String str) {
            return rename((this.iNameKey + str).intern());
        }

        public String toString() {
            return this.iOfYear + " named " + this.iNameKey + " at " + this.iSaveMillis;
        }

        public void writeTo(DataOutput dataOutput) throws IOException {
            this.iOfYear.writeTo(dataOutput);
            dataOutput.writeUTF(this.iNameKey);
            DateTimeZoneBuilder.writeMillis(dataOutput, this.iSaveMillis);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class Rule {
        final int iFromYear;
        final Recurrence iRecurrence;
        final int iToYear;

        Rule(Recurrence recurrence, int i8, int i9) {
            this.iRecurrence = recurrence;
            this.iFromYear = i8;
            this.iToYear = i9;
        }

        public int getFromYear() {
            return this.iFromYear;
        }

        public String getNameKey() {
            return this.iRecurrence.getNameKey();
        }

        public OfYear getOfYear() {
            return this.iRecurrence.getOfYear();
        }

        public int getSaveMillis() {
            return this.iRecurrence.getSaveMillis();
        }

        public int getToYear() {
            return this.iToYear;
        }

        public long next(long j8, int i8, int i9) {
            ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
            int i10 = i8 + i9;
            long next = this.iRecurrence.next(((j8 > Long.MIN_VALUE ? 1 : (j8 == Long.MIN_VALUE ? 0 : -1)) == 0 ? Integer.MIN_VALUE : instanceUTC.year().get(((long) i10) + j8)) < this.iFromYear ? (instanceUTC.year().set(0L, this.iFromYear) - ((long) i10)) - 1 : j8, i8, i9);
            return (next <= j8 || instanceUTC.year().get(((long) i10) + next) <= this.iToYear) ? next : j8;
        }

        public String toString() {
            return this.iFromYear + " to " + this.iToYear + " using " + this.iRecurrence;
        }
    }

    private boolean addTransition(ArrayList<Transition> arrayList, Transition transition) {
        int size = arrayList.size();
        if (size == 0) {
            arrayList.add(transition);
            return true;
        }
        int i8 = size - 1;
        Transition transition2 = arrayList.get(i8);
        if (!transition.isTransitionFrom(transition2)) {
            return false;
        }
        if (transition.getMillis() + ((long) transition2.getWallOffset()) == transition2.getMillis() + ((long) (size >= 2 ? arrayList.get(size - 2).getWallOffset() : 0))) {
            return addTransition(arrayList, transition.withMillis(arrayList.remove(i8).getMillis()));
        }
        arrayList.add(transition);
        return true;
    }

    private static DateTimeZone buildFixedZone(String str, String str2, int i8, int i9) {
        return ("UTC".equals(str) && str.equals(str2) && i8 == 0 && i9 == 0) ? DateTimeZone.UTC : new FixedDateTimeZone(str, str2, i8, i9);
    }

    private RuleSet getLastRuleSet() {
        DateTimeZoneBuilder dateTimeZoneBuilder;
        if (this.iRuleSets.size() == 0) {
            dateTimeZoneBuilder = this;
            dateTimeZoneBuilder.addCutover(Integer.MIN_VALUE, 'w', 1, 1, 0, false, 0);
        } else {
            dateTimeZoneBuilder = this;
        }
        ArrayList<RuleSet> arrayList = dateTimeZoneBuilder.iRuleSets;
        return arrayList.get(arrayList.size() - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static DateTimeZone readFrom(InputStream inputStream, String str) {
        return inputStream instanceof DataInput ? readFrom((DataInput) inputStream, str) : readFrom((DataInput) new DataInputStream(inputStream), str);
    }

    static long readMillis(DataInput dataInput) throws IOException {
        long unsignedByte;
        long j8;
        int unsignedByte2 = dataInput.readUnsignedByte();
        int i8 = unsignedByte2 >> 6;
        if (i8 == 1) {
            unsignedByte = dataInput.readUnsignedByte() | ((unsignedByte2 << 26) >> 2) | (dataInput.readUnsignedByte() << 16) | (dataInput.readUnsignedByte() << 8);
            j8 = 60000;
        } else if (i8 == 2) {
            unsignedByte = ((((long) unsignedByte2) << 58) >> 26) | ((long) (dataInput.readUnsignedByte() << 24)) | ((long) (dataInput.readUnsignedByte() << 16)) | ((long) (dataInput.readUnsignedByte() << 8)) | ((long) dataInput.readUnsignedByte());
            j8 = 1000;
        } else {
            if (i8 == 3) {
                return dataInput.readLong();
            }
            unsignedByte = (unsignedByte2 << 26) >> 26;
            j8 = 1800000;
        }
        return unsignedByte * j8;
    }

    static void writeMillis(DataOutput dataOutput, long j8) throws IOException {
        if (j8 % 1800000 == 0) {
            long j9 = j8 / 1800000;
            if (((j9 << 58) >> 58) == j9) {
                dataOutput.writeByte((int) (j9 & 63));
                return;
            }
        }
        if (j8 % 60000 == 0) {
            long j10 = j8 / 60000;
            if (((j10 << 34) >> 34) == j10) {
                dataOutput.writeInt(((int) (1073741823 & j10)) | 1073741824);
                return;
            }
        }
        if (j8 % 1000 == 0) {
            long j11 = j8 / 1000;
            if (((j11 << 26) >> 26) == j11) {
                dataOutput.writeByte(((int) ((j11 >> 32) & 63)) | 128);
                dataOutput.writeInt((int) j11);
                return;
            }
        }
        dataOutput.writeByte(j8 < 0 ? 255 : 192);
        dataOutput.writeLong(j8);
    }

    public DateTimeZoneBuilder addCutover(int i8, char c9, int i9, int i10, int i11, boolean z8, int i12) {
        if (this.iRuleSets.size() > 0) {
            OfYear ofYear = new OfYear(c9, i9, i10, i11, z8, i12);
            ArrayList<RuleSet> arrayList = this.iRuleSets;
            arrayList.get(arrayList.size() - 1).setUpperLimit(i8, ofYear);
        }
        this.iRuleSets.add(new RuleSet());
        return this;
    }

    public DateTimeZoneBuilder addRecurringSavings(String str, int i8, int i9, int i10, char c9, int i11, int i12, int i13, boolean z8, int i14) {
        if (i9 <= i10) {
            getLastRuleSet().addRule(new Rule(new Recurrence(new OfYear(c9, i11, i12, i13, z8, i14), str, i8), i9, i10));
        }
        return this;
    }

    public DateTimeZoneBuilder setFixedSavings(String str, int i8) {
        getLastRuleSet().setFixedSavings(str, i8);
        return this;
    }

    public DateTimeZoneBuilder setStandardOffset(int i8) {
        getLastRuleSet().setStandardOffset(i8);
        return this;
    }

    public DateTimeZone toDateTimeZone(String str, boolean z8) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        ArrayList<Transition> arrayList = new ArrayList<>();
        int size = this.iRuleSets.size();
        DSTZone dSTZoneBuildTailZone = null;
        long upperLimit = Long.MIN_VALUE;
        for (int i8 = 0; i8 < size; i8++) {
            RuleSet ruleSet = this.iRuleSets.get(i8);
            Transition transitionFirstTransition = ruleSet.firstTransition(upperLimit);
            if (transitionFirstTransition != null) {
                addTransition(arrayList, transitionFirstTransition);
                long millis = transitionFirstTransition.getMillis();
                int saveMillis = transitionFirstTransition.getSaveMillis();
                RuleSet ruleSet2 = new RuleSet(ruleSet);
                while (true) {
                    Transition transitionNextTransition = ruleSet2.nextTransition(millis, saveMillis);
                    if (transitionNextTransition == null || (addTransition(arrayList, transitionNextTransition) && dSTZoneBuildTailZone != null)) {
                        break;
                    }
                    long millis2 = transitionNextTransition.getMillis();
                    int saveMillis2 = transitionNextTransition.getSaveMillis();
                    if (dSTZoneBuildTailZone == null && i8 == size - 1) {
                        dSTZoneBuildTailZone = ruleSet2.buildTailZone(str);
                    }
                    saveMillis = saveMillis2;
                    millis = millis2;
                }
                upperLimit = ruleSet2.getUpperLimit(saveMillis);
            }
        }
        if (arrayList.size() == 0) {
            return dSTZoneBuildTailZone != null ? dSTZoneBuildTailZone : buildFixedZone(str, "UTC", 0, 0);
        }
        if (arrayList.size() == 1 && dSTZoneBuildTailZone == null) {
            Transition transition = arrayList.get(0);
            return buildFixedZone(str, transition.getNameKey(), transition.getWallOffset(), transition.getStandardOffset());
        }
        PrecalculatedZone precalculatedZoneCreate = PrecalculatedZone.create(str, z8, arrayList, dSTZoneBuildTailZone);
        return precalculatedZoneCreate.isCachable() ? CachedDateTimeZone.forZone(precalculatedZoneCreate) : precalculatedZoneCreate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void writeTo(String str, OutputStream outputStream) throws IOException {
        if (outputStream instanceof DataOutput) {
            writeTo(str, (DataOutput) outputStream);
            return;
        }
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        writeTo(str, (DataOutput) dataOutputStream);
        dataOutputStream.flush();
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class RuleSet {
        private static final int YEAR_LIMIT = ISOChronology.getInstanceUTC().year().get(DateTimeUtils.currentTimeMillis()) + 100;
        private String iInitialNameKey;
        private int iInitialSaveMillis;
        private ArrayList<Rule> iRules;
        private int iStandardOffset;
        private OfYear iUpperOfYear;
        private int iUpperYear;

        RuleSet() {
            this.iRules = new ArrayList<>(10);
            this.iUpperYear = Integer.MAX_VALUE;
        }

        public void addRule(Rule rule) {
            if (this.iRules.contains(rule)) {
                return;
            }
            this.iRules.add(rule);
        }

        public DSTZone buildTailZone(String str) {
            if (this.iRules.size() != 2) {
                return null;
            }
            Rule rule = this.iRules.get(0);
            Rule rule2 = this.iRules.get(1);
            if (rule.getToYear() == Integer.MAX_VALUE && rule2.getToYear() == Integer.MAX_VALUE) {
                return new DSTZone(str, this.iStandardOffset, rule.iRecurrence, rule2.iRecurrence);
            }
            return null;
        }

        public Transition firstTransition(long j8) {
            String str = this.iInitialNameKey;
            if (str != null) {
                int i8 = this.iStandardOffset;
                return new Transition(j8, str, i8 + this.iInitialSaveMillis, i8);
            }
            ArrayList<Rule> arrayList = new ArrayList<>(this.iRules);
            int i9 = 0;
            long j9 = Long.MIN_VALUE;
            Transition transition = null;
            int saveMillis = 0;
            while (true) {
                Transition transitionNextTransition = nextTransition(j9, saveMillis);
                if (transitionNextTransition == null) {
                    break;
                }
                long millis = transitionNextTransition.getMillis();
                if (millis == j8) {
                    transition = new Transition(j8, transitionNextTransition);
                    break;
                }
                if (millis > j8) {
                    if (transition == null) {
                        int size = arrayList.size();
                        while (i9 < size) {
                            Rule rule = arrayList.get(i9);
                            i9++;
                            Rule rule2 = rule;
                            if (rule2.getSaveMillis() == 0) {
                                transition = new Transition(j8, rule2, this.iStandardOffset);
                                break;
                            }
                        }
                    }
                    if (transition != null) {
                        break;
                    }
                    String nameKey = transitionNextTransition.getNameKey();
                    int i10 = this.iStandardOffset;
                    transition = new Transition(j8, nameKey, i10, i10);
                    break;
                }
                transition = new Transition(j8, transitionNextTransition);
                saveMillis = transitionNextTransition.getSaveMillis();
                j9 = millis;
            }
            this.iRules = arrayList;
            return transition;
        }

        public int getStandardOffset() {
            return this.iStandardOffset;
        }

        public long getUpperLimit(int i8) {
            int i9 = this.iUpperYear;
            if (i9 == Integer.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            return this.iUpperOfYear.setInstant(i9, this.iStandardOffset, i8);
        }

        public Transition nextTransition(long j8, int i8) {
            ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
            Iterator<Rule> it = this.iRules.iterator();
            long j9 = Long.MAX_VALUE;
            Rule rule = null;
            while (it.hasNext()) {
                Rule next = it.next();
                long next2 = next.next(j8, this.iStandardOffset, i8);
                if (next2 <= j8) {
                    it.remove();
                } else if (next2 <= j9) {
                    rule = next;
                    j9 = next2;
                }
            }
            if (rule == null || instanceUTC.year().get(j9) >= YEAR_LIMIT) {
                return null;
            }
            int i9 = this.iUpperYear;
            if (i9 >= Integer.MAX_VALUE || j9 < this.iUpperOfYear.setInstant(i9, this.iStandardOffset, i8)) {
                return new Transition(j9, rule, this.iStandardOffset);
            }
            return null;
        }

        public void setFixedSavings(String str, int i8) {
            this.iInitialNameKey = str;
            this.iInitialSaveMillis = i8;
        }

        public void setStandardOffset(int i8) {
            this.iStandardOffset = i8;
        }

        public void setUpperLimit(int i8, OfYear ofYear) {
            this.iUpperYear = i8;
            this.iUpperOfYear = ofYear;
        }

        public String toString() {
            return this.iInitialNameKey + " initial: " + this.iInitialSaveMillis + " std: " + this.iStandardOffset + " upper: " + this.iUpperYear + " " + this.iUpperOfYear + " " + this.iRules;
        }

        RuleSet(RuleSet ruleSet) {
            this.iStandardOffset = ruleSet.iStandardOffset;
            this.iRules = new ArrayList<>(ruleSet.iRules);
            this.iInitialNameKey = ruleSet.iInitialNameKey;
            this.iInitialSaveMillis = ruleSet.iInitialSaveMillis;
            this.iUpperYear = ruleSet.iUpperYear;
            this.iUpperOfYear = ruleSet.iUpperOfYear;
        }
    }

    public static DateTimeZone readFrom(DataInput dataInput, String str) throws IOException {
        int unsignedByte = dataInput.readUnsignedByte();
        if (unsignedByte == 67) {
            return CachedDateTimeZone.forZone(PrecalculatedZone.readFrom(dataInput, str));
        }
        if (unsignedByte != 70) {
            if (unsignedByte == 80) {
                return PrecalculatedZone.readFrom(dataInput, str);
            }
            throw new IOException("Invalid encoding");
        }
        FixedDateTimeZone fixedDateTimeZone = new FixedDateTimeZone(str, dataInput.readUTF(), (int) readMillis(dataInput), (int) readMillis(dataInput));
        DateTimeZone dateTimeZone = DateTimeZone.UTC;
        return fixedDateTimeZone.equals(dateTimeZone) ? dateTimeZone : fixedDateTimeZone;
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class Transition {
        private final long iMillis;
        private final String iNameKey;
        private final int iStandardOffset;
        private final int iWallOffset;

        Transition(long j8, Transition transition) {
            this.iMillis = j8;
            this.iNameKey = transition.iNameKey;
            this.iWallOffset = transition.iWallOffset;
            this.iStandardOffset = transition.iStandardOffset;
        }

        public long getMillis() {
            return this.iMillis;
        }

        public String getNameKey() {
            return this.iNameKey;
        }

        public int getSaveMillis() {
            return this.iWallOffset - this.iStandardOffset;
        }

        public int getStandardOffset() {
            return this.iStandardOffset;
        }

        public int getWallOffset() {
            return this.iWallOffset;
        }

        public boolean isTransitionFrom(Transition transition) {
            if (transition == null) {
                return true;
            }
            if (this.iMillis > transition.iMillis) {
                return (this.iWallOffset == transition.iWallOffset && this.iStandardOffset == transition.iStandardOffset && this.iNameKey.equals(transition.iNameKey)) ? false : true;
            }
            return false;
        }

        public String toString() {
            return new DateTime(this.iMillis, DateTimeZone.UTC) + " " + this.iStandardOffset + " " + this.iWallOffset;
        }

        public Transition withMillis(long j8) {
            return new Transition(j8, this.iNameKey, this.iWallOffset, this.iStandardOffset);
        }

        Transition(long j8, Rule rule, int i8) {
            this.iMillis = j8;
            this.iNameKey = rule.getNameKey();
            this.iWallOffset = rule.getSaveMillis() + i8;
            this.iStandardOffset = i8;
        }

        Transition(long j8, String str, int i8, int i9) {
            this.iMillis = j8;
            this.iNameKey = str;
            this.iWallOffset = i8;
            this.iStandardOffset = i9;
        }
    }

    public void writeTo(String str, DataOutput dataOutput) throws IOException {
        DateTimeZone dateTimeZone = toDateTimeZone(str, false);
        if (dateTimeZone instanceof FixedDateTimeZone) {
            dataOutput.writeByte(70);
            dataOutput.writeUTF(dateTimeZone.getNameKey(0L));
            writeMillis(dataOutput, dateTimeZone.getOffset(0L));
            writeMillis(dataOutput, dateTimeZone.getStandardOffset(0L));
            return;
        }
        if (dateTimeZone instanceof CachedDateTimeZone) {
            dataOutput.writeByte(67);
            dateTimeZone = ((CachedDateTimeZone) dateTimeZone).getUncachedZone();
        } else {
            dataOutput.writeByte(80);
        }
        ((PrecalculatedZone) dateTimeZone).writeTo(dataOutput);
    }
}
