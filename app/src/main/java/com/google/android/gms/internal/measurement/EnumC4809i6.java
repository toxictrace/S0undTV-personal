package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'r' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4809i6 {

    /* JADX INFO: renamed from: A */
    public static final EnumC4809i6 f21382A;

    /* JADX INFO: renamed from: B */
    public static final EnumC4809i6 f21383B;

    /* JADX INFO: renamed from: C */
    public static final EnumC4809i6 f21384C;

    /* JADX INFO: renamed from: D */
    public static final EnumC4809i6 f21385D;

    /* JADX INFO: renamed from: E */
    public static final EnumC4809i6 f21386E;

    /* JADX INFO: renamed from: F */
    public static final EnumC4809i6 f21387F;

    /* JADX INFO: renamed from: G */
    public static final EnumC4809i6 f21388G;

    /* JADX INFO: renamed from: H */
    private static final /* synthetic */ EnumC4809i6[] f21389H;

    /* JADX INFO: renamed from: p */
    public static final EnumC4809i6 f21390p;

    /* JADX INFO: renamed from: q */
    public static final EnumC4809i6 f21391q;

    /* JADX INFO: renamed from: r */
    public static final EnumC4809i6 f21392r;

    /* JADX INFO: renamed from: s */
    public static final EnumC4809i6 f21393s;

    /* JADX INFO: renamed from: t */
    public static final EnumC4809i6 f21394t;

    /* JADX INFO: renamed from: u */
    public static final EnumC4809i6 f21395u;

    /* JADX INFO: renamed from: v */
    public static final EnumC4809i6 f21396v;

    /* JADX INFO: renamed from: w */
    public static final EnumC4809i6 f21397w;

    /* JADX INFO: renamed from: x */
    public static final EnumC4809i6 f21398x;

    /* JADX INFO: renamed from: y */
    public static final EnumC4809i6 f21399y;

    /* JADX INFO: renamed from: z */
    public static final EnumC4809i6 f21400z;

    /* JADX INFO: renamed from: n */
    private final EnumC4818j6 f21401n;

    /* JADX INFO: renamed from: o */
    private final int f21402o;

    static {
        EnumC4809i6 enumC4809i6 = new EnumC4809i6("DOUBLE", 0, EnumC4818j6.DOUBLE, 1);
        f21390p = enumC4809i6;
        EnumC4809i6 enumC4809i7 = new EnumC4809i6("FLOAT", 1, EnumC4818j6.FLOAT, 5);
        f21391q = enumC4809i7;
        EnumC4818j6 enumC4818j6 = EnumC4818j6.LONG;
        EnumC4809i6 enumC4809i8 = new EnumC4809i6("INT64", 2, enumC4818j6, 0);
        f21392r = enumC4809i8;
        EnumC4809i6 enumC4809i9 = new EnumC4809i6("UINT64", 3, enumC4818j6, 0);
        f21393s = enumC4809i9;
        EnumC4818j6 enumC4818j7 = EnumC4818j6.INT;
        EnumC4809i6 enumC4809i10 = new EnumC4809i6("INT32", 4, enumC4818j7, 0);
        f21394t = enumC4809i10;
        EnumC4809i6 enumC4809i11 = new EnumC4809i6("FIXED64", 5, enumC4818j6, 1);
        f21395u = enumC4809i11;
        EnumC4809i6 enumC4809i12 = new EnumC4809i6("FIXED32", 6, enumC4818j7, 5);
        f21396v = enumC4809i12;
        EnumC4809i6 enumC4809i13 = new EnumC4809i6("BOOL", 7, EnumC4818j6.BOOLEAN, 0);
        f21397w = enumC4809i13;
        EnumC4809i6 enumC4809i14 = new EnumC4809i6("STRING", 8, EnumC4818j6.STRING, 2);
        f21398x = enumC4809i14;
        EnumC4818j6 enumC4818j8 = EnumC4818j6.MESSAGE;
        EnumC4809i6 enumC4809i15 = new EnumC4809i6("GROUP", 9, enumC4818j8, 3);
        f21399y = enumC4809i15;
        EnumC4809i6 enumC4809i16 = new EnumC4809i6("MESSAGE", 10, enumC4818j8, 2);
        f21400z = enumC4809i16;
        EnumC4809i6 enumC4809i17 = new EnumC4809i6("BYTES", 11, EnumC4818j6.BYTE_STRING, 2);
        f21382A = enumC4809i17;
        EnumC4809i6 enumC4809i18 = new EnumC4809i6("UINT32", 12, enumC4818j7, 0);
        f21383B = enumC4809i18;
        EnumC4809i6 enumC4809i19 = new EnumC4809i6("ENUM", 13, EnumC4818j6.ENUM, 0);
        f21384C = enumC4809i19;
        EnumC4809i6 enumC4809i20 = new EnumC4809i6("SFIXED32", 14, enumC4818j7, 5);
        f21385D = enumC4809i20;
        EnumC4809i6 enumC4809i21 = new EnumC4809i6("SFIXED64", 15, enumC4818j6, 1);
        f21386E = enumC4809i21;
        EnumC4809i6 enumC4809i22 = new EnumC4809i6("SINT32", 16, enumC4818j7, 0);
        f21387F = enumC4809i22;
        EnumC4809i6 enumC4809i23 = new EnumC4809i6("SINT64", 17, enumC4818j6, 0);
        f21388G = enumC4809i23;
        f21389H = new EnumC4809i6[]{enumC4809i6, enumC4809i7, enumC4809i8, enumC4809i9, enumC4809i10, enumC4809i11, enumC4809i12, enumC4809i13, enumC4809i14, enumC4809i15, enumC4809i16, enumC4809i17, enumC4809i18, enumC4809i19, enumC4809i20, enumC4809i21, enumC4809i22, enumC4809i23};
    }

    private EnumC4809i6(String str, int i8, EnumC4818j6 enumC4818j6, int i9) {
        super(str, i8);
        this.f21401n = enumC4818j6;
        this.f21402o = i9;
    }

    public static EnumC4809i6[] values() {
        return (EnumC4809i6[]) f21389H.clone();
    }

    /* JADX INFO: renamed from: b */
    public final EnumC4818j6 m24646b() {
        return this.f21401n;
    }

    /* JADX INFO: renamed from: f */
    public final int m24647f() {
        return this.f21402o;
    }
}
