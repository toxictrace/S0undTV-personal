package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3535k0 {

    /* JADX INFO: renamed from: a */
    static final int f15281a = m16706c(1, 3);

    /* JADX INFO: renamed from: b */
    static final int f15282b = m16706c(1, 4);

    /* JADX INFO: renamed from: c */
    static final int f15283c = m16706c(2, 0);

    /* JADX INFO: renamed from: d */
    static final int f15284d = m16706c(3, 2);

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
    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum b {
        DOUBLE(c.DOUBLE, 1),
        FLOAT(c.FLOAT, 5),
        INT64(c.LONG, 0),
        UINT64(c.LONG, 0),
        INT32(c.INT, 0),
        FIXED64(c.LONG, 1),
        FIXED32(c.INT, 5),
        BOOL(c.BOOLEAN, 0),
        STRING(c.STRING, 2),
        GROUP(c.MESSAGE, 3),
        MESSAGE(c.MESSAGE, 2),
        BYTES(c.BYTE_STRING, 2),
        UINT32(c.INT, 0),
        ENUM(c.ENUM, 0),
        SFIXED32(c.INT, 5),
        SFIXED64(c.LONG, 1),
        SINT32(c.INT, 0),
        SINT64(c.LONG, 0);

        public static final b f15293p = DOUBLE;
        public static final b f15294q = FLOAT;
        public static final b f15295r = INT64;
        public static final b f15296s = UINT64;
        public static final b f15297t = INT32;
        public static final b f15298u = FIXED64;
        public static final b f15299v = FIXED32;
        public static final b f15300w = BOOL;
        public static final b f15301x = STRING;
        public static final b f15302y = GROUP;
        public static final b f15303z = MESSAGE;
        public static final b f15285A = BYTES;
        public static final b f15286B = UINT32;
        public static final b f15287C = ENUM;
        public static final b f15288D = SFIXED32;
        public static final b f15289E = SFIXED64;
        public static final b f15290F = SINT32;
        public static final b f15291G = SINT64;

        private final c f15304n;
        private final int f15305o;

        private b(c javaType, int wireType) {
            this.f15304n = javaType;
            this.f15305o = wireType;
        }

        public c m16707b() {
            return this.f15304n;
        }

        public int m16708f() {
            return this.f15305o;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k0$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(AbstractC3524f.f15200o),
        ENUM(null),
        MESSAGE(null);


        /* JADX INFO: renamed from: n */
        private final Object f15316n;

        c(Object obj) {
            this.f15316n = obj;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m16704a(int i8) {
        return i8 >>> 3;
    }

    /* JADX INFO: renamed from: b */
    public static int m16705b(int i8) {
        return i8 & 7;
    }

    /* JADX INFO: renamed from: c */
    static int m16706c(int i8, int i9) {
        return (i8 << 3) | i9;
    }
}
