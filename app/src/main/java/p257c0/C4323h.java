package p257c0;

import androidx.datastore.preferences.protobuf.AbstractC3524f;
import androidx.datastore.preferences.protobuf.AbstractC3545t;
import androidx.datastore.preferences.protobuf.InterfaceC3499K;
import androidx.datastore.preferences.protobuf.InterfaceC3506S;

/* JADX INFO: renamed from: c0.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4323h extends AbstractC3545t implements InterfaceC3499K {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final C4323h DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile InterfaceC3506S PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    /* JADX INFO: renamed from: c0.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC3545t.a implements InterfaceC3499K {
        /* synthetic */ a(AbstractC4320e abstractC4320e) {
            this();
        }

        /* JADX INFO: renamed from: A */
        public a m22698A(long j8) {
            m16791o();
            ((C4323h) this.f15403o).m22686n0(j8);
            return this;
        }

        /* JADX INFO: renamed from: B */
        public a m22699B(String str) {
            m16791o();
            ((C4323h) this.f15403o).m22687o0(str);
            return this;
        }

        /* JADX INFO: renamed from: C */
        public a m22700C(C4322g.a aVar) {
            m16791o();
            ((C4323h) this.f15403o).m22688p0((C4322g) aVar.m16788i());
            return this;
        }

        /* JADX INFO: renamed from: u */
        public a m22701u(boolean z8) {
            m16791o();
            ((C4323h) this.f15403o).m22681i0(z8);
            return this;
        }

        /* JADX INFO: renamed from: w */
        public a m22702w(AbstractC3524f abstractC3524f) {
            m16791o();
            ((C4323h) this.f15403o).m22682j0(abstractC3524f);
            return this;
        }

        /* JADX INFO: renamed from: x */
        public a m22703x(double d9) {
            m16791o();
            ((C4323h) this.f15403o).m22683k0(d9);
            return this;
        }

        /* JADX INFO: renamed from: y */
        public a m22704y(float f9) {
            m16791o();
            ((C4323h) this.f15403o).m22684l0(f9);
            return this;
        }

        /* JADX INFO: renamed from: z */
        public a m22705z(int i8) {
            m16791o();
            ((C4323h) this.f15403o).m22685m0(i8);
            return this;
        }

        private a() {
            super(C4323h.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: c0.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum b {
        BOOLEAN(1),
        FLOAT(2),
        INTEGER(3),
        LONG(4),
        STRING(5),
        STRING_SET(6),
        DOUBLE(7),
        BYTES(8),
        VALUE_NOT_SET(0);


        /* JADX INFO: renamed from: n */
        private final int f20190n;

        b(int i8) {
            this.f20190n = i8;
        }

        /* JADX INFO: renamed from: f */
        public static b m22707f(int i8) {
            switch (i8) {
                case 0:
                    return VALUE_NOT_SET;
                case 1:
                    return BOOLEAN;
                case 2:
                    return FLOAT;
                case 3:
                    return INTEGER;
                case 4:
                    return LONG;
                case 5:
                    return STRING;
                case 6:
                    return STRING_SET;
                case 7:
                    return DOUBLE;
                case 8:
                    return BYTES;
                default:
                    return null;
            }
        }
    }

    static {
        C4323h c4323h = new C4323h();
        DEFAULT_INSTANCE = c4323h;
        AbstractC3545t.m16760L(C4323h.class, c4323h);
    }

    private C4323h() {
    }

    /* JADX INFO: renamed from: Z */
    public static C4323h m22679Z() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: h0 */
    public static a m22680h0() {
        return (a) DEFAULT_INSTANCE.m16778o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public void m22681i0(boolean z8) {
        this.valueCase_ = 1;
        this.value_ = Boolean.valueOf(z8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public void m22682j0(AbstractC3524f abstractC3524f) {
        abstractC3524f.getClass();
        this.valueCase_ = 8;
        this.value_ = abstractC3524f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public void m22683k0(double d9) {
        this.valueCase_ = 7;
        this.value_ = Double.valueOf(d9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public void m22684l0(float f9) {
        this.valueCase_ = 2;
        this.value_ = Float.valueOf(f9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public void m22685m0(int i8) {
        this.valueCase_ = 3;
        this.value_ = Integer.valueOf(i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public void m22686n0(long j8) {
        this.valueCase_ = 4;
        this.value_ = Long.valueOf(j8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public void m22687o0(String str) {
        str.getClass();
        this.valueCase_ = 5;
        this.value_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public void m22688p0(C4322g c4322g) {
        c4322g.getClass();
        this.value_ = c4322g;
        this.valueCase_ = 6;
    }

    /* JADX INFO: renamed from: X */
    public boolean m22689X() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: Y */
    public AbstractC3524f m22690Y() {
        return this.valueCase_ == 8 ? (AbstractC3524f) this.value_ : AbstractC3524f.f15200o;
    }

    /* JADX INFO: renamed from: a0 */
    public double m22691a0() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: b0 */
    public float m22692b0() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: c0 */
    public int m22693c0() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: d0 */
    public long m22694d0() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: e0 */
    public String m22695e0() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    /* JADX INFO: renamed from: f0 */
    public C4322g m22696f0() {
        return this.valueCase_ == 6 ? (C4322g) this.value_ : C4322g.m22666S();
    }

    /* JADX INFO: renamed from: g0 */
    public b m22697g0() {
        return b.m22707f(this.valueCase_);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3545t
    /* JADX INFO: renamed from: s */
    protected final Object mo16781s(AbstractC3545t.d dVar, Object obj, Object obj2) {
        InterfaceC3506S bVar;
        AbstractC4320e abstractC4320e = null;
        switch (AbstractC4320e.f20178a[dVar.ordinal()]) {
            case 1:
                return new C4323h();
            case 2:
                return new a(abstractC4320e);
            case 3:
                return AbstractC3545t.m16757H(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", C4322g.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3506S interfaceC3506S = PARSER;
                if (interfaceC3506S != null) {
                    return interfaceC3506S;
                }
                synchronized (C4323h.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC3545t.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
