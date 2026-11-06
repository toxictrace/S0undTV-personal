package androidx.datastore.preferences.protobuf;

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
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3548w {

    /* JADX INFO: renamed from: A */
    private static final /* synthetic */ EnumC3548w[] f15421A;

    /* JADX INFO: renamed from: q */
    public static final EnumC3548w f15422q;

    /* JADX INFO: renamed from: r */
    public static final EnumC3548w f15423r;

    /* JADX INFO: renamed from: s */
    public static final EnumC3548w f15424s;

    /* JADX INFO: renamed from: t */
    public static final EnumC3548w f15425t;

    /* JADX INFO: renamed from: u */
    public static final EnumC3548w f15426u;

    /* JADX INFO: renamed from: v */
    public static final EnumC3548w f15427v;

    /* JADX INFO: renamed from: w */
    public static final EnumC3548w f15428w;

    /* JADX INFO: renamed from: x */
    public static final EnumC3548w f15429x;

    /* JADX INFO: renamed from: y */
    public static final EnumC3548w f15430y;

    /* JADX INFO: renamed from: z */
    public static final EnumC3548w f15431z;

    /* JADX INFO: renamed from: n */
    private final Class f15432n;

    /* JADX INFO: renamed from: o */
    private final Class f15433o;

    /* JADX INFO: renamed from: p */
    private final Object f15434p;

    static {
        EnumC3548w enumC3548w = new EnumC3548w("VOID", 0, Void.class, Void.class, null);
        f15422q = enumC3548w;
        Class cls = Integer.TYPE;
        EnumC3548w enumC3548w2 = new EnumC3548w("INT", 1, cls, Integer.class, 0);
        f15423r = enumC3548w2;
        EnumC3548w enumC3548w3 = new EnumC3548w("LONG", 2, Long.TYPE, Long.class, 0L);
        f15424s = enumC3548w3;
        EnumC3548w enumC3548w4 = new EnumC3548w("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f15425t = enumC3548w4;
        EnumC3548w enumC3548w5 = new EnumC3548w("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f15426u = enumC3548w5;
        EnumC3548w enumC3548w6 = new EnumC3548w("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f15427v = enumC3548w6;
        EnumC3548w enumC3548w7 = new EnumC3548w("STRING", 6, String.class, String.class, "");
        f15428w = enumC3548w7;
        EnumC3548w enumC3548w8 = new EnumC3548w("BYTE_STRING", 7, AbstractC3524f.class, AbstractC3524f.class, AbstractC3524f.f15200o);
        f15429x = enumC3548w8;
        EnumC3548w enumC3548w9 = new EnumC3548w("ENUM", 8, cls, Integer.class, null);
        f15430y = enumC3548w9;
        EnumC3548w enumC3548w10 = new EnumC3548w("MESSAGE", 9, Object.class, Object.class, null);
        f15431z = enumC3548w10;
        f15421A = new EnumC3548w[]{enumC3548w, enumC3548w2, enumC3548w3, enumC3548w4, enumC3548w5, enumC3548w6, enumC3548w7, enumC3548w8, enumC3548w9, enumC3548w10};
    }

    private EnumC3548w(String str, int i8, Class cls, Class cls2, Object obj) {
        super(str, i8);
        this.f15432n = cls;
        this.f15433o = cls2;
        this.f15434p = obj;
    }

    public static EnumC3548w valueOf(String str) {
        return (EnumC3548w) Enum.valueOf(EnumC3548w.class, str);
    }

    public static EnumC3548w[] values() {
        return (EnumC3548w[]) f15421A.clone();
    }

    /* JADX INFO: renamed from: b */
    public Class m16815b() {
        return this.f15433o;
    }
}
