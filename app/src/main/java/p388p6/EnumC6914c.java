package p388p6;

import p204W5.C2698b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: p6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract class EnumC6914c {

    /* JADX INFO: renamed from: n */
    public static final EnumC6914c f29906n = new a("DATA_MASK_000", 0);

    /* JADX INFO: renamed from: o */
    public static final EnumC6914c f29907o = new EnumC6914c("DATA_MASK_001", 1) { // from class: p6.c.b
        {
            a aVar = null;
        }

        @Override // p388p6.EnumC6914c
        /* JADX INFO: renamed from: f */
        boolean mo32819f(int i8, int i9) {
            return (i8 & 1) == 0;
        }
    };

    /* JADX INFO: renamed from: p */
    public static final EnumC6914c f29908p = new EnumC6914c("DATA_MASK_010", 2) { // from class: p6.c.c
        {
            a aVar = null;
        }

        @Override // p388p6.EnumC6914c
        /* JADX INFO: renamed from: f */
        boolean mo32819f(int i8, int i9) {
            return i9 % 3 == 0;
        }
    };

    /* JADX INFO: renamed from: q */
    public static final EnumC6914c f29909q = new EnumC6914c("DATA_MASK_011", 3) { // from class: p6.c.d
        {
            a aVar = null;
        }

        @Override // p388p6.EnumC6914c
        /* JADX INFO: renamed from: f */
        boolean mo32819f(int i8, int i9) {
            return (i8 + i9) % 3 == 0;
        }
    };

    /* JADX INFO: renamed from: r */
    public static final EnumC6914c f29910r = new EnumC6914c("DATA_MASK_100", 4) { // from class: p6.c.e
        {
            a aVar = null;
        }

        @Override // p388p6.EnumC6914c
        /* JADX INFO: renamed from: f */
        boolean mo32819f(int i8, int i9) {
            return (((i8 / 2) + (i9 / 3)) & 1) == 0;
        }
    };

    /* JADX INFO: renamed from: s */
    public static final EnumC6914c f29911s = new EnumC6914c("DATA_MASK_101", 5) { // from class: p6.c.f
        {
            a aVar = null;
        }

        @Override // p388p6.EnumC6914c
        /* JADX INFO: renamed from: f */
        boolean mo32819f(int i8, int i9) {
            return (i8 * i9) % 6 == 0;
        }
    };

    /* JADX INFO: renamed from: t */
    public static final EnumC6914c f29912t = new EnumC6914c("DATA_MASK_110", 6) { // from class: p6.c.g
        {
            a aVar = null;
        }

        @Override // p388p6.EnumC6914c
        /* JADX INFO: renamed from: f */
        boolean mo32819f(int i8, int i9) {
            return (i8 * i9) % 6 < 3;
        }
    };

    /* JADX INFO: renamed from: u */
    public static final EnumC6914c f29913u = new EnumC6914c("DATA_MASK_111", 7) { // from class: p6.c.h
        {
            a aVar = null;
        }

        @Override // p388p6.EnumC6914c
        /* JADX INFO: renamed from: f */
        boolean mo32819f(int i8, int i9) {
            return (((i8 + i9) + ((i8 * i9) % 3)) & 1) == 0;
        }
    };

    /* JADX INFO: renamed from: v */
    private static final /* synthetic */ EnumC6914c[] f29914v = m32818b();

    /* JADX INFO: renamed from: p6.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final enum a extends EnumC6914c {
        a(String str, int i8) {
            super(str, i8, null);
        }

        @Override // p388p6.EnumC6914c
        /* JADX INFO: renamed from: f */
        boolean mo32819f(int i8, int i9) {
            return ((i8 + i9) & 1) == 0;
        }
    }

    private EnumC6914c(String str, int i8) {
        super(str, i8);
    }

    /* JADX INFO: renamed from: b */
    private static /* synthetic */ EnumC6914c[] m32818b() {
        return new EnumC6914c[]{f29906n, f29907o, f29908p, f29909q, f29910r, f29911s, f29912t, f29913u};
    }

    public static EnumC6914c valueOf(String str) {
        return (EnumC6914c) Enum.valueOf(EnumC6914c.class, str);
    }

    public static EnumC6914c[] values() {
        return (EnumC6914c[]) f29914v.clone();
    }

    /* JADX INFO: renamed from: f */
    abstract boolean mo32819f(int i8, int i9);

    /* JADX INFO: renamed from: i */
    final void m32820i(C2698b c2698b, int i8) {
        for (int i9 = 0; i9 < i8; i9++) {
            for (int i10 = 0; i10 < i8; i10++) {
                if (mo32819f(i9, i10)) {
                    c2698b.m12699e(i10, i9);
                }
            }
        }
    }

    /* synthetic */ EnumC6914c(String str, int i8, a aVar) {
        this(str, i8);
    }
}
