package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4773e6 {

    /* JADX INFO: renamed from: a */
    private static final Unsafe f21327a;

    /* JADX INFO: renamed from: b */
    private static final Class f21328b;

    /* JADX INFO: renamed from: c */
    private static final boolean f21329c;

    /* JADX INFO: renamed from: d */
    private static final AbstractC4764d6 f21330d;

    /* JADX INFO: renamed from: e */
    private static final boolean f21331e;

    /* JADX INFO: renamed from: f */
    private static final boolean f21332f;

    /* JADX INFO: renamed from: g */
    static final long f21333g;

    /* JADX INFO: renamed from: h */
    static final boolean f21334h;

    /* JADX WARN: Code duplicated, block: B:11:0x003e  */
    static {
        boolean z8;
        boolean z9;
        AbstractC4764d6 abstractC4764d6;
        Unsafe unsafeM24525v = m24525v();
        f21327a = unsafeM24525v;
        int i8 = AbstractC4915u4.f21595a;
        f21328b = Memory.class;
        Class<?> cls = Long.TYPE;
        boolean zM24526w = m24526w(cls);
        f21329c = zM24526w;
        Class<?> cls2 = Integer.TYPE;
        boolean zM24526w2 = m24526w(cls2);
        AbstractC4764d6 c4746b6 = null;
        if (unsafeM24525v != null) {
            if (zM24526w) {
                c4746b6 = new C4755c6(unsafeM24525v);
            } else if (zM24526w2) {
                c4746b6 = new C4746b6(unsafeM24525v);
            }
        }
        f21330d = c4746b6;
        if (c4746b6 == null) {
            z8 = false;
        } else {
            try {
                Class<?> cls3 = c4746b6.f21319a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (m24505b() == null) {
                    z8 = false;
                } else {
                    z8 = true;
                }
            } catch (Throwable th) {
                m24502D(th);
            }
        }
        f21331e = z8;
        AbstractC4764d6 abstractC4764d7 = f21330d;
        if (abstractC4764d7 == null) {
            z9 = false;
        } else {
            try {
                Class<?> cls4 = abstractC4764d7.f21319a.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z9 = true;
            } catch (Throwable th2) {
                m24502D(th2);
                z9 = false;
            }
        }
        f21332f = z9;
        f21333g = m24503E(byte[].class);
        m24503E(boolean[].class);
        m24504a(boolean[].class);
        m24503E(int[].class);
        m24504a(int[].class);
        m24503E(long[].class);
        m24504a(long[].class);
        m24503E(float[].class);
        m24504a(float[].class);
        m24503E(double[].class);
        m24504a(double[].class);
        m24503E(Object[].class);
        m24504a(Object[].class);
        Field fieldM24505b = m24505b();
        if (fieldM24505b != null && (abstractC4764d6 = f21330d) != null) {
            abstractC4764d6.f21319a.objectFieldOffset(fieldM24505b);
        }
        f21334h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: A */
    static /* synthetic */ boolean m24499A(Object obj, long j8) {
        return ((byte) ((f21330d.f21319a.getInt(obj, (-4) & j8) >>> ((int) ((j8 & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: D */
    static /* synthetic */ void m24502D(Throwable th) {
        Logger.getLogger(AbstractC4773e6.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    /* JADX INFO: renamed from: E */
    private static int m24503E(Class cls) {
        if (f21332f) {
            return f21330d.f21319a.arrayBaseOffset(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    private static int m24504a(Class cls) {
        if (f21332f) {
            return f21330d.f21319a.arrayIndexScale(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    private static Field m24505b() {
        int i8 = AbstractC4915u4.f21595a;
        Field fieldM24506c = m24506c(Buffer.class, "effectiveDirectAddress");
        if (fieldM24506c != null) {
            return fieldM24506c;
        }
        Field fieldM24506c2 = m24506c(Buffer.class, "address");
        if (fieldM24506c2 == null || fieldM24506c2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM24506c2;
    }

    /* JADX INFO: renamed from: c */
    private static Field m24506c(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static void m24507d(Object obj, long j8, byte b9) {
        Unsafe unsafe = f21330d.f21319a;
        long j9 = (-4) & j8;
        int i8 = unsafe.getInt(obj, j9);
        int i9 = ((~((int) j8)) & 3) << 3;
        unsafe.putInt(obj, j9, ((255 & b9) << i9) | (i8 & (~(255 << i9))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static void m24508e(Object obj, long j8, byte b9) {
        Unsafe unsafe = f21330d.f21319a;
        long j9 = (-4) & j8;
        int i8 = (((int) j8) & 3) << 3;
        unsafe.putInt(obj, j9, ((255 & b9) << i8) | (unsafe.getInt(obj, j9) & (~(255 << i8))));
    }

    /* JADX INFO: renamed from: f */
    static boolean m24509f() {
        return f21332f;
    }

    /* JADX INFO: renamed from: g */
    static boolean m24510g() {
        return f21331e;
    }

    /* JADX INFO: renamed from: h */
    static Object m24511h(Class cls) {
        try {
            return f21327a.allocateInstance(cls);
        } catch (InstantiationException e9) {
            throw new IllegalStateException(e9);
        }
    }

    /* JADX INFO: renamed from: i */
    static int m24512i(Object obj, long j8) {
        return f21330d.f21319a.getInt(obj, j8);
    }

    /* JADX INFO: renamed from: j */
    static void m24513j(Object obj, long j8, int i8) {
        f21330d.f21319a.putInt(obj, j8, i8);
    }

    /* JADX INFO: renamed from: k */
    static long m24514k(Object obj, long j8) {
        return f21330d.f21319a.getLong(obj, j8);
    }

    /* JADX INFO: renamed from: l */
    static void m24515l(Object obj, long j8, long j9) {
        f21330d.f21319a.putLong(obj, j8, j9);
    }

    /* JADX INFO: renamed from: m */
    static boolean m24516m(Object obj, long j8) {
        return f21330d.mo24414b(obj, j8);
    }

    /* JADX INFO: renamed from: n */
    static void m24517n(Object obj, long j8, boolean z8) {
        f21330d.mo24415c(obj, j8, z8);
    }

    /* JADX INFO: renamed from: o */
    static float m24518o(Object obj, long j8) {
        return f21330d.mo24416d(obj, j8);
    }

    /* JADX INFO: renamed from: p */
    static void m24519p(Object obj, long j8, float f9) {
        f21330d.mo24417e(obj, j8, f9);
    }

    /* JADX INFO: renamed from: q */
    static double m24520q(Object obj, long j8) {
        return f21330d.mo24418f(obj, j8);
    }

    /* JADX INFO: renamed from: r */
    static void m24521r(Object obj, long j8, double d9) {
        f21330d.mo24419g(obj, j8, d9);
    }

    /* JADX INFO: renamed from: s */
    static Object m24522s(Object obj, long j8) {
        return f21330d.f21319a.getObject(obj, j8);
    }

    /* JADX INFO: renamed from: t */
    static void m24523t(Object obj, long j8, Object obj2) {
        f21330d.f21319a.putObject(obj, j8, obj2);
    }

    /* JADX INFO: renamed from: u */
    static void m24524u(byte[] bArr, long j8, byte b9) {
        f21330d.mo24413a(bArr, f21333g + j8, b9);
    }

    /* JADX INFO: renamed from: v */
    static Unsafe m24525v() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C4737a6());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w */
    static boolean m24526w(Class cls) {
        int i8 = AbstractC4915u4.f21595a;
        try {
            Class cls2 = f21328b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: z */
    static /* synthetic */ boolean m24529z(Object obj, long j8) {
        return ((byte) ((f21330d.f21319a.getInt(obj, (-4) & j8) >>> ((int) (((~j8) & 3) << 3))) & 255)) != 0;
    }
}
