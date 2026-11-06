package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'p' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC4835l5 {

    /* JADX INFO: renamed from: o */
    public static final EnumC4835l5 f21456o;

    /* JADX INFO: renamed from: p */
    public static final EnumC4835l5 f21457p;

    /* JADX INFO: renamed from: q */
    public static final EnumC4835l5 f21458q;

    /* JADX INFO: renamed from: r */
    public static final EnumC4835l5 f21459r;

    /* JADX INFO: renamed from: s */
    public static final EnumC4835l5 f21460s;

    /* JADX INFO: renamed from: t */
    public static final EnumC4835l5 f21461t;

    /* JADX INFO: renamed from: u */
    public static final EnumC4835l5 f21462u;

    /* JADX INFO: renamed from: v */
    public static final EnumC4835l5 f21463v;

    /* JADX INFO: renamed from: w */
    public static final EnumC4835l5 f21464w;

    /* JADX INFO: renamed from: x */
    public static final EnumC4835l5 f21465x;

    /* JADX INFO: renamed from: y */
    private static final /* synthetic */ EnumC4835l5[] f21466y;

    /* JADX INFO: renamed from: n */
    private final Class f21467n;

    static {
        EnumC4835l5 enumC4835l5 = new EnumC4835l5("VOID", 0, Void.class, Void.class, null);
        f21456o = enumC4835l5;
        Class cls = Integer.TYPE;
        EnumC4835l5 enumC4835l6 = new EnumC4835l5("INT", 1, cls, Integer.class, 0);
        f21457p = enumC4835l6;
        EnumC4835l5 enumC4835l7 = new EnumC4835l5("LONG", 2, Long.TYPE, Long.class, 0L);
        f21458q = enumC4835l7;
        EnumC4835l5 enumC4835l8 = new EnumC4835l5("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f21459r = enumC4835l8;
        EnumC4835l5 enumC4835l9 = new EnumC4835l5("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f21460s = enumC4835l9;
        EnumC4835l5 enumC4835l10 = new EnumC4835l5("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f21461t = enumC4835l10;
        EnumC4835l5 enumC4835l11 = new EnumC4835l5("STRING", 6, String.class, String.class, "");
        f21462u = enumC4835l11;
        EnumC4835l5 enumC4835l12 = new EnumC4835l5("BYTE_STRING", 7, AbstractC4563G4.class, AbstractC4563G4.class, AbstractC4563G4.f20962o);
        f21463v = enumC4835l12;
        EnumC4835l5 enumC4835l13 = new EnumC4835l5("ENUM", 8, cls, Integer.class, null);
        f21464w = enumC4835l13;
        EnumC4835l5 enumC4835l14 = new EnumC4835l5("MESSAGE", 9, Object.class, Object.class, null);
        f21465x = enumC4835l14;
        f21466y = new EnumC4835l5[]{enumC4835l5, enumC4835l6, enumC4835l7, enumC4835l8, enumC4835l9, enumC4835l10, enumC4835l11, enumC4835l12, enumC4835l13, enumC4835l14};
    }

    private EnumC4835l5(String str, int i8, Class cls, Class cls2, Object obj) {
        super(str, i8);
        this.f21467n = cls2;
    }

    public static EnumC4835l5[] values() {
        return (EnumC4835l5[]) f21466y.clone();
    }

    /* JADX INFO: renamed from: b */
    public final Class m24660b() {
        return this.f21467n;
    }
}
