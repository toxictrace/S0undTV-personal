package p388p6;

/* JADX INFO: renamed from: p6.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC6919h {
    TERMINATOR(new int[]{0, 0, 0}, 0),
    NUMERIC(new int[]{10, 12, 14}, 1),
    ALPHANUMERIC(new int[]{9, 11, 13}, 2),
    STRUCTURED_APPEND(new int[]{0, 0, 0}, 3),
    BYTE(new int[]{8, 16, 16}, 4),
    ECI(new int[]{0, 0, 0}, 7),
    KANJI(new int[]{8, 10, 12}, 8),
    FNC1_FIRST_POSITION(new int[]{0, 0, 0}, 5),
    FNC1_SECOND_POSITION(new int[]{0, 0, 0}, 9),
    HANZI(new int[]{8, 10, 12}, 13);


    /* JADX INFO: renamed from: n */
    private final int[] f29939n;

    /* JADX INFO: renamed from: o */
    private final int f29940o;

    EnumC6919h(int[] iArr, int i8) {
        this.f29939n = iArr;
        this.f29940o = i8;
    }

    /* JADX INFO: renamed from: f */
    public static EnumC6919h m32841f(int i8) {
        if (i8 == 0) {
            return TERMINATOR;
        }
        if (i8 == 1) {
            return NUMERIC;
        }
        if (i8 == 2) {
            return ALPHANUMERIC;
        }
        if (i8 == 3) {
            return STRUCTURED_APPEND;
        }
        if (i8 == 4) {
            return BYTE;
        }
        if (i8 == 5) {
            return FNC1_FIRST_POSITION;
        }
        if (i8 == 7) {
            return ECI;
        }
        if (i8 == 8) {
            return KANJI;
        }
        if (i8 == 9) {
            return FNC1_SECOND_POSITION;
        }
        if (i8 == 13) {
            return HANZI;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: i */
    public int m32842i() {
        return this.f29940o;
    }

    /* JADX INFO: renamed from: j */
    public int m32843j(C6921j c6921j) {
        char c9;
        int iM32854j = c6921j.m32854j();
        if (iM32854j <= 9) {
            c9 = 0;
        } else {
            c9 = iM32854j <= 26 ? (char) 1 : (char) 2;
        }
        return this.f29939n[c9];
    }
}
