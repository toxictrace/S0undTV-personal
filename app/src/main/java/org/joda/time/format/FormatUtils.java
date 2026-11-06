package org.joda.time.format;

import java.io.IOException;
import java.io.Writer;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class FormatUtils {
    private static final double LOG_10 = Math.log(10.0d);

    private FormatUtils() {
    }

    public static void appendPaddedInteger(StringBuffer stringBuffer, int i8, int i9) {
        try {
            appendPaddedInteger((Appendable) stringBuffer, i8, i9);
        } catch (IOException unused) {
        }
    }

    public static void appendUnpaddedInteger(StringBuffer stringBuffer, int i8) {
        try {
            appendUnpaddedInteger((Appendable) stringBuffer, i8);
        } catch (IOException unused) {
        }
    }

    public static int calculateDigitCount(long j8) {
        int iLog;
        if (j8 < 0) {
            if (j8 == Long.MIN_VALUE) {
                return 20;
            }
            iLog = calculateDigitCount(-j8);
        } else {
            if (j8 < 10) {
                return 1;
            }
            if (j8 < 100) {
                return 2;
            }
            if (j8 < 1000) {
                return 3;
            }
            if (j8 < 10000) {
                return 4;
            }
            iLog = (int) (Math.log(j8) / LOG_10);
        }
        return iLog + 1;
    }

    static String createErrorMessage(String str, int i8) {
        String strConcat = str.length() <= i8 + 35 ? str : str.substring(0, i8 + 32).concat("...");
        if (i8 <= 0) {
            return "Invalid format: \"" + strConcat + '\"';
        }
        if (i8 >= str.length()) {
            return "Invalid format: \"" + strConcat + "\" is too short";
        }
        return "Invalid format: \"" + strConcat + "\" is malformed at \"" + strConcat.substring(i8) + '\"';
    }

    static int parseTwoDigits(CharSequence charSequence, int i8) {
        int iCharAt = charSequence.charAt(i8) - '0';
        return (((iCharAt << 3) + (iCharAt << 1)) + charSequence.charAt(i8 + 1)) - 48;
    }

    public static void writePaddedInteger(Writer writer, int i8, int i9) throws IOException {
        int iLog;
        if (i8 < 0) {
            writer.write(45);
            if (i8 == Integer.MIN_VALUE) {
                while (i9 > 10) {
                    writer.write(48);
                    i9--;
                }
                writer.write("2147483648");
                return;
            }
            i8 = -i8;
        }
        if (i8 < 10) {
            while (i9 > 1) {
                writer.write(48);
                i9--;
            }
            writer.write(i8 + 48);
            return;
        }
        if (i8 < 100) {
            while (i9 > 2) {
                writer.write(48);
                i9--;
            }
            int i10 = ((i8 + 1) * 13421772) >> 27;
            writer.write(i10 + 48);
            writer.write(((i8 - (i10 << 3)) - (i10 << 1)) + 48);
            return;
        }
        if (i8 < 1000) {
            iLog = 3;
        } else {
            iLog = i8 < 10000 ? 4 : ((int) (Math.log(i8) / LOG_10)) + 1;
        }
        while (i9 > iLog) {
            writer.write(48);
            i9--;
        }
        writer.write(Integer.toString(i8));
    }

    public static void writeUnpaddedInteger(Writer writer, int i8) throws IOException {
        if (i8 < 0) {
            writer.write(45);
            if (i8 == Integer.MIN_VALUE) {
                writer.write("2147483648");
                return;
            }
            i8 = -i8;
        }
        if (i8 < 10) {
            writer.write(i8 + 48);
        } else {
            if (i8 >= 100) {
                writer.write(Integer.toString(i8));
                return;
            }
            int i9 = ((i8 + 1) * 13421772) >> 27;
            writer.write(i9 + 48);
            writer.write(((i8 - (i9 << 3)) - (i9 << 1)) + 48);
        }
    }

    public static void appendPaddedInteger(Appendable appendable, int i8, int i9) throws IOException {
        int iLog;
        if (i8 < 0) {
            appendable.append('-');
            if (i8 == Integer.MIN_VALUE) {
                while (i9 > 10) {
                    appendable.append('0');
                    i9--;
                }
                appendable.append("2147483648");
                return;
            }
            i8 = -i8;
        }
        if (i8 < 10) {
            while (i9 > 1) {
                appendable.append('0');
                i9--;
            }
            appendable.append((char) (i8 + 48));
            return;
        }
        if (i8 < 100) {
            while (i9 > 2) {
                appendable.append('0');
                i9--;
            }
            int i10 = ((i8 + 1) * 13421772) >> 27;
            appendable.append((char) (i10 + 48));
            appendable.append((char) (((i8 - (i10 << 3)) - (i10 << 1)) + 48));
            return;
        }
        if (i8 < 1000) {
            iLog = 3;
        } else {
            iLog = i8 < 10000 ? 4 : ((int) (Math.log(i8) / LOG_10)) + 1;
        }
        while (i9 > iLog) {
            appendable.append('0');
            i9--;
        }
        appendable.append(Integer.toString(i8));
    }

    public static void appendUnpaddedInteger(Appendable appendable, int i8) throws IOException {
        if (i8 < 0) {
            appendable.append('-');
            if (i8 == Integer.MIN_VALUE) {
                appendable.append("2147483648");
                return;
            }
            i8 = -i8;
        }
        if (i8 < 10) {
            appendable.append((char) (i8 + 48));
        } else {
            if (i8 >= 100) {
                appendable.append(Integer.toString(i8));
                return;
            }
            int i9 = ((i8 + 1) * 13421772) >> 27;
            appendable.append((char) (i9 + 48));
            appendable.append((char) (((i8 - (i9 << 3)) - (i9 << 1)) + 48));
        }
    }

    public static void writeUnpaddedInteger(Writer writer, long j8) throws IOException {
        int i8 = (int) j8;
        if (i8 == j8) {
            writeUnpaddedInteger(writer, i8);
        } else {
            writer.write(Long.toString(j8));
        }
    }

    public static void appendUnpaddedInteger(StringBuffer stringBuffer, long j8) {
        try {
            appendUnpaddedInteger((Appendable) stringBuffer, j8);
        } catch (IOException unused) {
        }
    }

    public static void appendUnpaddedInteger(Appendable appendable, long j8) throws IOException {
        int i8 = (int) j8;
        if (i8 == j8) {
            appendUnpaddedInteger(appendable, i8);
        } else {
            appendable.append(Long.toString(j8));
        }
    }

    public static void writePaddedInteger(Writer writer, long j8, int i8) throws IOException {
        int i9 = (int) j8;
        if (i9 == j8) {
            writePaddedInteger(writer, i9, i8);
            return;
        }
        if (i8 <= 19) {
            writer.write(Long.toString(j8));
            return;
        }
        if (j8 < 0) {
            writer.write(45);
            if (j8 == Long.MIN_VALUE) {
                while (i8 > 19) {
                    writer.write(48);
                    i8--;
                }
                writer.write("9223372036854775808");
                return;
            }
            j8 = -j8;
        }
        int iLog = ((int) (Math.log(j8) / LOG_10)) + 1;
        while (i8 > iLog) {
            writer.write(48);
            i8--;
        }
        writer.write(Long.toString(j8));
    }

    public static void appendPaddedInteger(StringBuffer stringBuffer, long j8, int i8) {
        try {
            appendPaddedInteger((Appendable) stringBuffer, j8, i8);
        } catch (IOException unused) {
        }
    }

    public static void appendPaddedInteger(Appendable appendable, long j8, int i8) throws IOException {
        int i9 = (int) j8;
        if (i9 == j8) {
            appendPaddedInteger(appendable, i9, i8);
            return;
        }
        if (i8 <= 19) {
            appendable.append(Long.toString(j8));
            return;
        }
        if (j8 < 0) {
            appendable.append('-');
            if (j8 == Long.MIN_VALUE) {
                while (i8 > 19) {
                    appendable.append('0');
                    i8--;
                }
                appendable.append("9223372036854775808");
                return;
            }
            j8 = -j8;
        }
        int iLog = ((int) (Math.log(j8) / LOG_10)) + 1;
        while (i8 > iLog) {
            appendable.append('0');
            i8--;
        }
        appendable.append(Long.toString(j8));
    }
}
