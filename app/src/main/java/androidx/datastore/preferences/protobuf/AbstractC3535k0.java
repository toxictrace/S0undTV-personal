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
    public static class b {

        /* JADX INFO: renamed from: A */
        public static final b f15285A;

        /* JADX INFO: renamed from: B */
        public static final b f15286B;

        /* JADX INFO: renamed from: C */
        public static final b f15287C;

        /* JADX INFO: renamed from: D */
        public static final b f15288D;

        /* JADX INFO: renamed from: E */
        public static final b f15289E;

        /* JADX INFO: renamed from: F */
        public static final b f15290F;

        /* JADX INFO: renamed from: G */
        public static final b f15291G;

        /* JADX INFO: renamed from: H */
        private static final /* synthetic */ b[] f15292H;

        /* JADX INFO: renamed from: p */
        public static final b f15293p;

        /* JADX INFO: renamed from: q */
        public static final b f15294q;

        /* JADX INFO: renamed from: r */
        public static final b f15295r;

        /* JADX INFO: renamed from: s */
        public static final b f15296s;

        /* JADX INFO: renamed from: t */
        public static final b f15297t;

        /* JADX INFO: renamed from: u */
        public static final b f15298u;

        /* JADX INFO: renamed from: v */
        public static final b f15299v;

        /* JADX INFO: renamed from: w */
        public static final b f15300w;

        /* JADX INFO: renamed from: x */
        public static final b f15301x;

        /* JADX INFO: renamed from: y */
        public static final b f15302y;

        /* JADX INFO: renamed from: z */
        public static final b f15303z;

        /* JADX INFO: renamed from: n */
        private final c f15304n;

        /* JADX INFO: renamed from: o */
        private final int f15305o;

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k0$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        final enum a extends b {
            a(String str, int i8, c cVar, int i9) {
                super(str, i8, cVar, i9);
            }
        }

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        final enum C8087b extends b {
            C8087b(String str, int i8, c cVar, int i9) {
                super(str, i8, cVar, i9);
            }
        }

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k0$b$c */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        final enum c extends b {
            c(String str, int i8, c cVar, int i9) {
                super(str, i8, cVar, i9);
            }
        }

        /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k0$b$d */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        final enum d extends b {
            d(String str, int i8, c cVar, int i9) {
                super(str, i8, cVar, i9);
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            f15293p = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            f15294q = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            f15295r = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            f15296s = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            f15297t = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            f15298u = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            f15299v = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            f15300w = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            f15301x = aVar;
            c cVar3 = c.MESSAGE;
            C8087b c8087b = new C8087b("GROUP", 9, cVar3, 3);
            f15302y = c8087b;
            c cVar4 = new c("MESSAGE", 10, cVar3, 2);
            f15303z = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            f15285A = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            f15286B = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            f15287C = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            f15288D = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            f15289E = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            f15290F = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            f15291G = bVar14;
            f15292H = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c8087b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f15292H.clone();
        }

        /* JADX INFO: renamed from: b */
        public c m16707b() {
            return this.f15304n;
        }

        /* JADX INFO: renamed from: f */
        public int m16708f() {
            return this.f15305o;
        }

        private b(String str, int i8, c cVar, int i9) {
            super(str, i8);
            this.f15304n = cVar;
            this.f15305o = i9;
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
