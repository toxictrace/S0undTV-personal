package p204W5;

import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import p141P5.C1981h;

/* JADX INFO: renamed from: W5.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC2700d {
    Cp437(new int[]{0, 2}, new String[0]),
    ISO8859_1(new int[]{1, 3}, "ISO-8859-1"),
    ISO8859_2(4, "ISO-8859-2"),
    ISO8859_3(5, "ISO-8859-3"),
    ISO8859_4(6, "ISO-8859-4"),
    ISO8859_5(7, "ISO-8859-5"),
    ISO8859_6(8, "ISO-8859-6"),
    ISO8859_7(9, "ISO-8859-7"),
    ISO8859_8(10, "ISO-8859-8"),
    ISO8859_9(11, "ISO-8859-9"),
    ISO8859_10(12, "ISO-8859-10"),
    ISO8859_11(13, "ISO-8859-11"),
    ISO8859_13(15, "ISO-8859-13"),
    ISO8859_14(16, "ISO-8859-14"),
    ISO8859_15(17, "ISO-8859-15"),
    ISO8859_16(18, "ISO-8859-16"),
    SJIS(20, "Shift_JIS"),
    Cp1250(21, "windows-1250"),
    Cp1251(22, "windows-1251"),
    Cp1252(23, "windows-1252"),
    Cp1256(24, "windows-1256"),
    UnicodeBigUnmarked(25, "UTF-16BE", "UnicodeBig"),
    UTF8(26, "UTF-8"),
    ASCII(new int[]{27, 170}, "US-ASCII"),
    Big5(28),
    GB18030(29, "GB2312", "EUC_CN", "GBK"),
    EUC_KR(30, "EUC-KR");


    /* JADX INFO: renamed from: Q */
    private static final Map f11354Q = new HashMap();

    /* JADX INFO: renamed from: R */
    private static final Map f11355R = new HashMap();

    /* JADX INFO: renamed from: n */
    private final int[] f11368n;

    /* JADX INFO: renamed from: o */
    private final String[] f11369o;

    static {
        for (EnumC2700d enumC2700d : values()) {
            if (Charset.isSupported(enumC2700d.name())) {
                for (int i8 : enumC2700d.f11368n) {
                    f11354Q.put(Integer.valueOf(i8), enumC2700d);
                }
                f11355R.put(enumC2700d.name(), enumC2700d);
                for (String str : enumC2700d.f11369o) {
                    f11355R.put(str, enumC2700d);
                }
            }
        }
    }

    EnumC2700d(int i8) {
        this(new int[]{i8}, new String[0]);
    }

    /* JADX INFO: renamed from: f */
    public static EnumC2700d m12719f(Charset charset) {
        return (EnumC2700d) f11355R.get(charset.name());
    }

    /* JADX INFO: renamed from: i */
    public static EnumC2700d m12720i(String str) {
        return (EnumC2700d) f11355R.get(str);
    }

    /* JADX INFO: renamed from: j */
    public static EnumC2700d m12721j(int i8) throws C1981h {
        if (i8 < 0 || i8 >= 900) {
            throw C1981h.m9421a();
        }
        return (EnumC2700d) f11354Q.get(Integer.valueOf(i8));
    }

    /* JADX INFO: renamed from: k */
    public Charset m12722k() {
        return Charset.forName(name());
    }

    /* JADX INFO: renamed from: m */
    public int m12723m() {
        return this.f11368n[0];
    }

    EnumC2700d(int i8, String... strArr) {
        this.f11368n = new int[]{i8};
        this.f11369o = strArr;
    }

    EnumC2700d(int[] iArr, String... strArr) {
        this.f11368n = iArr;
        this.f11369o = strArr;
    }
}
