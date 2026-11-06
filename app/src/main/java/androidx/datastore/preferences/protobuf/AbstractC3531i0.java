package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3531i0 {

    /* JADX INFO: renamed from: a */
    private static final Unsafe f15254a = m16556A();

    /* JADX INFO: renamed from: b */
    private static final Class f15255b = AbstractC3520d.m16285b();

    /* JADX INFO: renamed from: c */
    private static final boolean f15256c = m16585m(Long.TYPE);

    /* JADX INFO: renamed from: d */
    private static final boolean f15257d = m16585m(Integer.TYPE);

    /* JADX INFO: renamed from: e */
    private static final e f15258e = m16597y();

    /* JADX INFO: renamed from: f */
    private static final boolean f15259f = m16572Q();

    /* JADX INFO: renamed from: g */
    private static final boolean f15260g = m16571P();

    /* JADX INFO: renamed from: h */
    static final long f15261h;

    /* JADX INFO: renamed from: i */
    private static final long f15262i;

    /* JADX INFO: renamed from: j */
    private static final long f15263j;

    /* JADX INFO: renamed from: k */
    private static final long f15264k;

    /* JADX INFO: renamed from: l */
    private static final long f15265l;

    /* JADX INFO: renamed from: m */
    private static final long f15266m;

    /* JADX INFO: renamed from: n */
    private static final long f15267n;

    /* JADX INFO: renamed from: o */
    private static final long f15268o;

    /* JADX INFO: renamed from: p */
    private static final long f15269p;

    /* JADX INFO: renamed from: q */
    private static final long f15270q;

    /* JADX INFO: renamed from: r */
    private static final long f15271r;

    /* JADX INFO: renamed from: s */
    private static final long f15272s;

    /* JADX INFO: renamed from: t */
    private static final long f15273t;

    /* JADX INFO: renamed from: u */
    private static final long f15274u;

    /* JADX INFO: renamed from: v */
    private static final int f15275v;

    /* JADX INFO: renamed from: w */
    static final boolean f15276w;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements PrivilegedExceptionAction {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws IllegalAccessException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b extends e {
        b(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: c */
        public boolean mo16600c(Object obj, long j8) {
            return AbstractC3531i0.f15276w ? AbstractC3531i0.m16589q(obj, j8) : AbstractC3531i0.m16590r(obj, j8);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: d */
        public double mo16601d(Object obj, long j8) {
            return Double.longBitsToDouble(m16612g(obj, j8));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: e */
        public float mo16602e(Object obj, long j8) {
            return Float.intBitsToFloat(m16611f(obj, j8));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: j */
        public void mo16603j(Object obj, long j8, boolean z8) {
            if (AbstractC3531i0.f15276w) {
                AbstractC3531i0.m16561F(obj, j8, z8);
            } else {
                AbstractC3531i0.m16562G(obj, j8, z8);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: k */
        public void mo16604k(Object obj, long j8, byte b9) {
            if (AbstractC3531i0.f15276w) {
                AbstractC3531i0.m16564I(obj, j8, b9);
            } else {
                AbstractC3531i0.m16565J(obj, j8, b9);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: l */
        public void mo16605l(Object obj, long j8, double d9) {
            m16616o(obj, j8, Double.doubleToLongBits(d9));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: m */
        public void mo16606m(Object obj, long j8, float f9) {
            m16615n(obj, j8, Float.floatToIntBits(f9));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: r */
        public boolean mo16607r() {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: c */
        public boolean mo16600c(Object obj, long j8) {
            return AbstractC3531i0.f15276w ? AbstractC3531i0.m16589q(obj, j8) : AbstractC3531i0.m16590r(obj, j8);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: d */
        public double mo16601d(Object obj, long j8) {
            return Double.longBitsToDouble(m16612g(obj, j8));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: e */
        public float mo16602e(Object obj, long j8) {
            return Float.intBitsToFloat(m16611f(obj, j8));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: j */
        public void mo16603j(Object obj, long j8, boolean z8) {
            if (AbstractC3531i0.f15276w) {
                AbstractC3531i0.m16561F(obj, j8, z8);
            } else {
                AbstractC3531i0.m16562G(obj, j8, z8);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: k */
        public void mo16604k(Object obj, long j8, byte b9) {
            if (AbstractC3531i0.f15276w) {
                AbstractC3531i0.m16564I(obj, j8, b9);
            } else {
                AbstractC3531i0.m16565J(obj, j8, b9);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: l */
        public void mo16605l(Object obj, long j8, double d9) {
            m16616o(obj, j8, Double.doubleToLongBits(d9));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: m */
        public void mo16606m(Object obj, long j8, float f9) {
            m16615n(obj, j8, Float.floatToIntBits(f9));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: r */
        public boolean mo16607r() {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: c */
        public boolean mo16600c(Object obj, long j8) {
            return this.f15277a.getBoolean(obj, j8);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: d */
        public double mo16601d(Object obj, long j8) {
            return this.f15277a.getDouble(obj, j8);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: e */
        public float mo16602e(Object obj, long j8) {
            return this.f15277a.getFloat(obj, j8);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: j */
        public void mo16603j(Object obj, long j8, boolean z8) {
            this.f15277a.putBoolean(obj, j8, z8);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: k */
        public void mo16604k(Object obj, long j8, byte b9) {
            this.f15277a.putByte(obj, j8, b9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: l */
        public void mo16605l(Object obj, long j8, double d9) {
            this.f15277a.putDouble(obj, j8, d9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: m */
        public void mo16606m(Object obj, long j8, float f9) {
            this.f15277a.putFloat(obj, j8, f9);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: q */
        public boolean mo16608q() {
            if (!super.mo16608q()) {
                return false;
            }
            try {
                Class<?> cls = this.f15277a.getClass();
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th) {
                AbstractC3531i0.m16559D(th);
                return false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3531i0.e
        /* JADX INFO: renamed from: r */
        public boolean mo16607r() {
            if (!super.mo16607r()) {
                return false;
            }
            try {
                Class<?> cls = this.f15277a.getClass();
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                return true;
            } catch (Throwable th) {
                AbstractC3531i0.m16559D(th);
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i0$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class e {

        /* JADX INFO: renamed from: a */
        Unsafe f15277a;

        e(Unsafe unsafe) {
            this.f15277a = unsafe;
        }

        /* JADX INFO: renamed from: a */
        public final int m16609a(Class cls) {
            return this.f15277a.arrayBaseOffset(cls);
        }

        /* JADX INFO: renamed from: b */
        public final int m16610b(Class cls) {
            return this.f15277a.arrayIndexScale(cls);
        }

        /* JADX INFO: renamed from: c */
        public abstract boolean mo16600c(Object obj, long j8);

        /* JADX INFO: renamed from: d */
        public abstract double mo16601d(Object obj, long j8);

        /* JADX INFO: renamed from: e */
        public abstract float mo16602e(Object obj, long j8);

        /* JADX INFO: renamed from: f */
        public final int m16611f(Object obj, long j8) {
            return this.f15277a.getInt(obj, j8);
        }

        /* JADX INFO: renamed from: g */
        public final long m16612g(Object obj, long j8) {
            return this.f15277a.getLong(obj, j8);
        }

        /* JADX INFO: renamed from: h */
        public final Object m16613h(Object obj, long j8) {
            return this.f15277a.getObject(obj, j8);
        }

        /* JADX INFO: renamed from: i */
        public final long m16614i(Field field) {
            return this.f15277a.objectFieldOffset(field);
        }

        /* JADX INFO: renamed from: j */
        public abstract void mo16603j(Object obj, long j8, boolean z8);

        /* JADX INFO: renamed from: k */
        public abstract void mo16604k(Object obj, long j8, byte b9);

        /* JADX INFO: renamed from: l */
        public abstract void mo16605l(Object obj, long j8, double d9);

        /* JADX INFO: renamed from: m */
        public abstract void mo16606m(Object obj, long j8, float f9);

        /* JADX INFO: renamed from: n */
        public final void m16615n(Object obj, long j8, int i8) {
            this.f15277a.putInt(obj, j8, i8);
        }

        /* JADX INFO: renamed from: o */
        public final void m16616o(Object obj, long j8, long j9) {
            this.f15277a.putLong(obj, j8, j9);
        }

        /* JADX INFO: renamed from: p */
        public final void m16617p(Object obj, long j8, Object obj2) {
            this.f15277a.putObject(obj, j8, obj2);
        }

        /* JADX INFO: renamed from: q */
        public boolean mo16608q() {
            Unsafe unsafe = this.f15277a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th) {
                AbstractC3531i0.m16559D(th);
                return false;
            }
        }

        /* JADX INFO: renamed from: r */
        public boolean mo16607r() {
            Unsafe unsafe = this.f15277a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return AbstractC3531i0.m16584l() != null;
            } catch (Throwable th) {
                AbstractC3531i0.m16559D(th);
                return false;
            }
        }
    }

    static {
        long jM16582j = m16582j(byte[].class);
        f15261h = jM16582j;
        f15262i = m16582j(boolean[].class);
        f15263j = m16583k(boolean[].class);
        f15264k = m16582j(int[].class);
        f15265l = m16583k(int[].class);
        f15266m = m16582j(long[].class);
        f15267n = m16583k(long[].class);
        f15268o = m16582j(float[].class);
        f15269p = m16583k(float[].class);
        f15270q = m16582j(double[].class);
        f15271r = m16583k(double[].class);
        f15272s = m16582j(Object[].class);
        f15273t = m16583k(Object[].class);
        f15274u = m16587o(m16584l());
        f15275v = (int) (jM16582j & 7);
        f15276w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: A */
    static Unsafe m16556A() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: B */
    static boolean m16557B() {
        return f15260g;
    }

    /* JADX INFO: renamed from: C */
    static boolean m16558C() {
        return f15259f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public static void m16559D(Throwable th) {
        Logger.getLogger(AbstractC3531i0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* JADX INFO: renamed from: E */
    static void m16560E(Object obj, long j8, boolean z8) {
        f15258e.mo16603j(obj, j8, z8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static void m16561F(Object obj, long j8, boolean z8) {
        m16564I(obj, j8, z8 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static void m16562G(Object obj, long j8, boolean z8) {
        m16565J(obj, j8, z8 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: H */
    static void m16563H(byte[] bArr, long j8, byte b9) {
        f15258e.mo16604k(bArr, f15261h + j8, b9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static void m16564I(Object obj, long j8, byte b9) {
        long j9 = (-4) & j8;
        int iM16595w = m16595w(obj, j9);
        int i8 = ((~((int) j8)) & 3) << 3;
        m16568M(obj, j9, ((255 & b9) << i8) | (iM16595w & (~(255 << i8))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static void m16565J(Object obj, long j8, byte b9) {
        long j9 = (-4) & j8;
        int i8 = (((int) j8) & 3) << 3;
        m16568M(obj, j9, ((255 & b9) << i8) | (m16595w(obj, j9) & (~(255 << i8))));
    }

    /* JADX INFO: renamed from: K */
    static void m16566K(Object obj, long j8, double d9) {
        f15258e.mo16605l(obj, j8, d9);
    }

    /* JADX INFO: renamed from: L */
    static void m16567L(Object obj, long j8, float f9) {
        f15258e.mo16606m(obj, j8, f9);
    }

    /* JADX INFO: renamed from: M */
    static void m16568M(Object obj, long j8, int i8) {
        f15258e.m16615n(obj, j8, i8);
    }

    /* JADX INFO: renamed from: N */
    static void m16569N(Object obj, long j8, long j9) {
        f15258e.m16616o(obj, j8, j9);
    }

    /* JADX INFO: renamed from: O */
    static void m16570O(Object obj, long j8, Object obj2) {
        f15258e.m16617p(obj, j8, obj2);
    }

    /* JADX INFO: renamed from: P */
    private static boolean m16571P() {
        e eVar = f15258e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo16608q();
    }

    /* JADX INFO: renamed from: Q */
    private static boolean m16572Q() {
        e eVar = f15258e;
        if (eVar == null) {
            return false;
        }
        return eVar.mo16607r();
    }

    /* JADX INFO: renamed from: i */
    static Object m16581i(Class cls) {
        try {
            return f15254a.allocateInstance(cls);
        } catch (InstantiationException e9) {
            throw new IllegalStateException(e9);
        }
    }

    /* JADX INFO: renamed from: j */
    private static int m16582j(Class cls) {
        if (f15260g) {
            return f15258e.m16609a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: k */
    private static int m16583k(Class cls) {
        if (f15260g) {
            return f15258e.m16610b(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static Field m16584l() {
        Field fieldM16586n;
        if (AbstractC3520d.m16286c() && (fieldM16586n = m16586n(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldM16586n;
        }
        Field fieldM16586n2 = m16586n(Buffer.class, "address");
        if (fieldM16586n2 == null || fieldM16586n2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM16586n2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    static boolean m16585m(Class cls) {
        if (!AbstractC3520d.m16286c()) {
            return false;
        }
        try {
            Class cls2 = f15255b;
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

    /* JADX INFO: renamed from: n */
    private static Field m16586n(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    private static long m16587o(Field field) {
        e eVar;
        if (field == null || (eVar = f15258e) == null) {
            return -1L;
        }
        return eVar.m16614i(field);
    }

    /* JADX INFO: renamed from: p */
    static boolean m16588p(Object obj, long j8) {
        return f15258e.mo16600c(obj, j8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static boolean m16589q(Object obj, long j8) {
        return m16591s(obj, j8) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static boolean m16590r(Object obj, long j8) {
        return m16592t(obj, j8) != 0;
    }

    /* JADX INFO: renamed from: s */
    private static byte m16591s(Object obj, long j8) {
        return (byte) ((m16595w(obj, (-4) & j8) >>> ((int) (((~j8) & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: t */
    private static byte m16592t(Object obj, long j8) {
        return (byte) ((m16595w(obj, (-4) & j8) >>> ((int) ((j8 & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: u */
    static double m16593u(Object obj, long j8) {
        return f15258e.mo16601d(obj, j8);
    }

    /* JADX INFO: renamed from: v */
    static float m16594v(Object obj, long j8) {
        return f15258e.mo16602e(obj, j8);
    }

    /* JADX INFO: renamed from: w */
    static int m16595w(Object obj, long j8) {
        return f15258e.m16611f(obj, j8);
    }

    /* JADX INFO: renamed from: x */
    static long m16596x(Object obj, long j8) {
        return f15258e.m16612g(obj, j8);
    }

    /* JADX INFO: renamed from: y */
    private static e m16597y() {
        Unsafe unsafe = f15254a;
        if (unsafe == null) {
            return null;
        }
        if (!AbstractC3520d.m16286c()) {
            return new d(unsafe);
        }
        if (f15256c) {
            return new c(unsafe);
        }
        if (f15257d) {
            return new b(unsafe);
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    static Object m16598z(Object obj, long j8) {
        return f15258e.m16613h(obj, j8);
    }
}
