package com.google.gson.internal.bind;

import com.google.gson.AbstractC5655g;
import com.google.gson.AbstractC5685t;
import com.google.gson.C5653e;
import com.google.gson.C5654f;
import com.google.gson.C5656h;
import com.google.gson.C5657i;
import com.google.gson.C5675j;
import com.google.gson.C5678m;
import com.google.gson.C5679n;
import com.google.gson.InterfaceC5686u;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import p096K5.InterfaceC1457c;
import p105L5.AbstractC1558i;
import p105L5.AbstractC1564o;
import p105L5.C1556g;
import p132O5.C1803a;
import p132O5.C1805c;
import p132O5.EnumC1804b;

/* JADX INFO: renamed from: com.google.gson.internal.bind.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5670m {

    /* JADX INFO: renamed from: A */
    public static final AbstractC5685t f24626A;

    /* JADX INFO: renamed from: B */
    public static final AbstractC5685t f24627B;

    /* JADX INFO: renamed from: C */
    public static final InterfaceC5686u f24628C;

    /* JADX INFO: renamed from: D */
    public static final AbstractC5685t f24629D;

    /* JADX INFO: renamed from: E */
    public static final InterfaceC5686u f24630E;

    /* JADX INFO: renamed from: F */
    public static final AbstractC5685t f24631F;

    /* JADX INFO: renamed from: G */
    public static final InterfaceC5686u f24632G;

    /* JADX INFO: renamed from: H */
    public static final AbstractC5685t f24633H;

    /* JADX INFO: renamed from: I */
    public static final InterfaceC5686u f24634I;

    /* JADX INFO: renamed from: J */
    public static final AbstractC5685t f24635J;

    /* JADX INFO: renamed from: K */
    public static final InterfaceC5686u f24636K;

    /* JADX INFO: renamed from: L */
    public static final AbstractC5685t f24637L;

    /* JADX INFO: renamed from: M */
    public static final InterfaceC5686u f24638M;

    /* JADX INFO: renamed from: N */
    public static final AbstractC5685t f24639N;

    /* JADX INFO: renamed from: O */
    public static final InterfaceC5686u f24640O;

    /* JADX INFO: renamed from: P */
    public static final AbstractC5685t f24641P;

    /* JADX INFO: renamed from: Q */
    public static final InterfaceC5686u f24642Q;

    /* JADX INFO: renamed from: R */
    public static final AbstractC5685t f24643R;

    /* JADX INFO: renamed from: S */
    public static final InterfaceC5686u f24644S;

    /* JADX INFO: renamed from: T */
    public static final AbstractC5685t f24645T;

    /* JADX INFO: renamed from: U */
    public static final InterfaceC5686u f24646U;

    /* JADX INFO: renamed from: V */
    public static final AbstractC5685t f24647V;

    /* JADX INFO: renamed from: W */
    public static final InterfaceC5686u f24648W;

    /* JADX INFO: renamed from: X */
    public static final InterfaceC5686u f24649X;

    /* JADX INFO: renamed from: a */
    public static final AbstractC5685t f24650a;

    /* JADX INFO: renamed from: b */
    public static final InterfaceC5686u f24651b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC5685t f24652c;

    /* JADX INFO: renamed from: d */
    public static final InterfaceC5686u f24653d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC5685t f24654e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC5685t f24655f;

    /* JADX INFO: renamed from: g */
    public static final InterfaceC5686u f24656g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC5685t f24657h;

    /* JADX INFO: renamed from: i */
    public static final InterfaceC5686u f24658i;

    /* JADX INFO: renamed from: j */
    public static final AbstractC5685t f24659j;

    /* JADX INFO: renamed from: k */
    public static final InterfaceC5686u f24660k;

    /* JADX INFO: renamed from: l */
    public static final AbstractC5685t f24661l;

    /* JADX INFO: renamed from: m */
    public static final InterfaceC5686u f24662m;

    /* JADX INFO: renamed from: n */
    public static final AbstractC5685t f24663n;

    /* JADX INFO: renamed from: o */
    public static final InterfaceC5686u f24664o;

    /* JADX INFO: renamed from: p */
    public static final AbstractC5685t f24665p;

    /* JADX INFO: renamed from: q */
    public static final InterfaceC5686u f24666q;

    /* JADX INFO: renamed from: r */
    public static final AbstractC5685t f24667r;

    /* JADX INFO: renamed from: s */
    public static final InterfaceC5686u f24668s;

    /* JADX INFO: renamed from: t */
    public static final AbstractC5685t f24669t;

    /* JADX INFO: renamed from: u */
    public static final AbstractC5685t f24670u;

    /* JADX INFO: renamed from: v */
    public static final AbstractC5685t f24671v;

    /* JADX INFO: renamed from: w */
    public static final AbstractC5685t f24672w;

    /* JADX INFO: renamed from: x */
    public static final InterfaceC5686u f24673x;

    /* JADX INFO: renamed from: y */
    public static final AbstractC5685t f24674y;

    /* JADX INFO: renamed from: z */
    public static final AbstractC5685t f24675z;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$A */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class A extends AbstractC5685t {
        A() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean mo7334b(C1803a c1803a) throws IOException {
            EnumC1804b enumC1804bMo8611S0 = c1803a.mo8611S0();
            if (enumC1804bMo8611S0 != EnumC1804b.NULL) {
                return enumC1804bMo8611S0 == EnumC1804b.STRING ? Boolean.valueOf(Boolean.parseBoolean(c1803a.mo8610M0())) : Boolean.valueOf(c1803a.mo8621k0());
            }
            c1803a.mo8609H0();
            return null;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, Boolean bool) throws IOException {
            c1805c.mo8641H0(bool);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$B */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class B {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f24676a;

        static {
            int[] iArr = new int[EnumC1804b.values().length];
            f24676a = iArr;
            try {
                iArr[EnumC1804b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24676a[EnumC1804b.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24676a[EnumC1804b.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24676a[EnumC1804b.BEGIN_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24676a[EnumC1804b.BEGIN_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24676a[EnumC1804b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$C */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C extends AbstractC5685t {
        C() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() != EnumC1804b.NULL) {
                return Boolean.valueOf(c1803a.mo8610M0());
            }
            c1803a.mo8609H0();
            return null;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, Boolean bool) throws IOException {
            c1805c.mo8644M0(bool == null ? "null" : bool.toString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$D */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class D extends AbstractC5685t {
        D() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() == EnumC1804b.NULL) {
                c1803a.mo8609H0();
                return null;
            }
            try {
                int iMo8627y0 = c1803a.mo8627y0();
                if (iMo8627y0 <= 255 && iMo8627y0 >= -128) {
                    return Byte.valueOf((byte) iMo8627y0);
                }
                throw new C5679n("Lossy conversion from " + iMo8627y0 + " to byte; at path " + c1803a.mo8612V());
            } catch (NumberFormatException e9) {
                throw new C5679n(e9);
            }
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, Number number) throws IOException {
            if (number == null) {
                c1805c.mo8647Y();
            } else {
                c1805c.mo8640F0(number.byteValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$E */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class E extends AbstractC5685t {
        E() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() == EnumC1804b.NULL) {
                c1803a.mo8609H0();
                return null;
            }
            try {
                int iMo8627y0 = c1803a.mo8627y0();
                if (iMo8627y0 <= 65535 && iMo8627y0 >= -32768) {
                    return Short.valueOf((short) iMo8627y0);
                }
                throw new C5679n("Lossy conversion from " + iMo8627y0 + " to short; at path " + c1803a.mo8612V());
            } catch (NumberFormatException e9) {
                throw new C5679n(e9);
            }
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, Number number) throws IOException {
            if (number == null) {
                c1805c.mo8647Y();
            } else {
                c1805c.mo8640F0(number.shortValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$F */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class F extends AbstractC5685t {
        F() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() == EnumC1804b.NULL) {
                c1803a.mo8609H0();
                return null;
            }
            try {
                return Integer.valueOf(c1803a.mo8627y0());
            } catch (NumberFormatException e9) {
                throw new C5679n(e9);
            }
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, Number number) throws IOException {
            if (number == null) {
                c1805c.mo8647Y();
            } else {
                c1805c.mo8640F0(number.intValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$G */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class G extends AbstractC5685t {
        G() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicInteger mo7334b(C1803a c1803a) {
            try {
                return new AtomicInteger(c1803a.mo8627y0());
            } catch (NumberFormatException e9) {
                throw new C5679n(e9);
            }
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, AtomicInteger atomicInteger) throws IOException {
            c1805c.mo8640F0(atomicInteger.get());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$H */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class H extends AbstractC5685t {
        H() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean mo7334b(C1803a c1803a) {
            return new AtomicBoolean(c1803a.mo8621k0());
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, AtomicBoolean atomicBoolean) throws IOException {
            c1805c.mo8645P0(atomicBoolean.get());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$I */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class I extends AbstractC5685t {

        /* JADX INFO: renamed from: a */
        private final Map f24677a = new HashMap();

        /* JADX INFO: renamed from: b */
        private final Map f24678b = new HashMap();

        /* JADX INFO: renamed from: c */
        private final Map f24679c = new HashMap();

        /* JADX INFO: renamed from: com.google.gson.internal.bind.m$I$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements PrivilegedAction {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Class f24680a;

            a(Class cls) {
                this.f24680a = cls;
            }

            @Override // java.security.PrivilegedAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Field[] run() {
                Field[] declaredFields = this.f24680a.getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.isEnumConstant()) {
                        arrayList.add(field);
                    }
                }
                Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                AccessibleObject.setAccessible(fieldArr, true);
                return fieldArr;
            }
        }

        public I(Class cls) {
            try {
                for (Field field : (Field[]) AccessController.doPrivileged(new a(cls))) {
                    Enum r8 = (Enum) field.get(null);
                    String strName = r8.name();
                    String string = r8.toString();
                    InterfaceC1457c interfaceC1457c = (InterfaceC1457c) field.getAnnotation(InterfaceC1457c.class);
                    if (interfaceC1457c != null) {
                        strName = interfaceC1457c.value();
                        for (String str : interfaceC1457c.alternate()) {
                            this.f24677a.put(str, r8);
                        }
                    }
                    this.f24677a.put(strName, r8);
                    this.f24678b.put(string, r8);
                    this.f24679c.put(r8, strName);
                }
            } catch (IllegalAccessException e9) {
                throw new AssertionError(e9);
            }
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Enum mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() == EnumC1804b.NULL) {
                c1803a.mo8609H0();
                return null;
            }
            String strMo8610M0 = c1803a.mo8610M0();
            Enum r8 = (Enum) this.f24677a.get(strMo8610M0);
            return r8 == null ? (Enum) this.f24678b.get(strMo8610M0) : r8;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, Enum r8) throws IOException {
            c1805c.mo8644M0(r8 == null ? null : (String) this.f24679c.get(r8));
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C8178a extends AbstractC5685t {
        C8178a() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray mo7334b(C1803a c1803a) throws IOException {
            ArrayList arrayList = new ArrayList();
            c1803a.mo8616b();
            while (c1803a.mo8614Y()) {
                try {
                    arrayList.add(Integer.valueOf(c1803a.mo8627y0()));
                } catch (NumberFormatException e9) {
                    throw new C5679n(e9);
                }
            }
            c1803a.mo8625r();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i8 = 0; i8 < size; i8++) {
                atomicIntegerArray.set(i8, ((Integer) arrayList.get(i8)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, AtomicIntegerArray atomicIntegerArray) throws IOException {
            c1805c.mo8648c();
            int length = atomicIntegerArray.length();
            for (int i8 = 0; i8 < length; i8++) {
                c1805c.mo8640F0(atomicIntegerArray.get(i8));
            }
            c1805c.mo8650n();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C8179b extends AbstractC5685t {
        C8179b() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() == EnumC1804b.NULL) {
                c1803a.mo8609H0();
                return null;
            }
            try {
                return Long.valueOf(c1803a.mo8607A0());
            } catch (NumberFormatException e9) {
                throw new C5679n(e9);
            }
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, Number number) throws IOException {
            if (number == null) {
                c1805c.mo8647Y();
            } else {
                c1805c.mo8640F0(number.longValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C8180c extends AbstractC5685t {
        C8180c() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() != EnumC1804b.NULL) {
                return Float.valueOf((float) c1803a.mo8624n0());
            }
            c1803a.mo8609H0();
            return null;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, Number number) throws IOException {
            if (number == null) {
                c1805c.mo8647Y();
                return;
            }
            if (!(number instanceof Float)) {
                number = Float.valueOf(number.floatValue());
            }
            c1805c.mo8643L0(number);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C8181d extends AbstractC5685t {
        C8181d() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() != EnumC1804b.NULL) {
                return Double.valueOf(c1803a.mo8624n0());
            }
            c1803a.mo8609H0();
            return null;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, Number number) throws IOException {
            if (number == null) {
                c1805c.mo8647Y();
            } else {
                c1805c.mo8639D0(number.doubleValue());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C8182e extends AbstractC5685t {
        C8182e() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Character mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() == EnumC1804b.NULL) {
                c1803a.mo8609H0();
                return null;
            }
            String strMo8610M0 = c1803a.mo8610M0();
            if (strMo8610M0.length() == 1) {
                return Character.valueOf(strMo8610M0.charAt(0));
            }
            throw new C5679n("Expecting character, got: " + strMo8610M0 + "; at " + c1803a.mo8612V());
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, Character ch) throws IOException {
            c1805c.mo8644M0(ch == null ? null : String.valueOf(ch));
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C8183f extends AbstractC5685t {
        C8183f() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String mo7334b(C1803a c1803a) throws IOException {
            EnumC1804b enumC1804bMo8611S0 = c1803a.mo8611S0();
            if (enumC1804bMo8611S0 != EnumC1804b.NULL) {
                return enumC1804bMo8611S0 == EnumC1804b.BOOLEAN ? Boolean.toString(c1803a.mo8621k0()) : c1803a.mo8610M0();
            }
            c1803a.mo8609H0();
            return null;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, String str) throws IOException {
            c1805c.mo8644M0(str);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C8184g extends AbstractC5685t {
        C8184g() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigDecimal mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() == EnumC1804b.NULL) {
                c1803a.mo8609H0();
                return null;
            }
            String strMo8610M0 = c1803a.mo8610M0();
            try {
                return AbstractC1558i.m7359b(strMo8610M0);
            } catch (NumberFormatException e9) {
                throw new C5679n("Failed parsing '" + strMo8610M0 + "' as BigDecimal; at path " + c1803a.mo8612V(), e9);
            }
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, BigDecimal bigDecimal) throws IOException {
            c1805c.mo8643L0(bigDecimal);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C8185h extends AbstractC5685t {
        C8185h() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigInteger mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() == EnumC1804b.NULL) {
                c1803a.mo8609H0();
                return null;
            }
            String strMo8610M0 = c1803a.mo8610M0();
            try {
                return AbstractC1558i.m7360c(strMo8610M0);
            } catch (NumberFormatException e9) {
                throw new C5679n("Failed parsing '" + strMo8610M0 + "' as BigInteger; at path " + c1803a.mo8612V(), e9);
            }
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, BigInteger bigInteger) throws IOException {
            c1805c.mo8643L0(bigInteger);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C8186i extends AbstractC5685t {
        C8186i() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C1556g mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() != EnumC1804b.NULL) {
                return new C1556g(c1803a.mo8610M0());
            }
            c1803a.mo8609H0();
            return null;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, C1556g c1556g) throws IOException {
            c1805c.mo8643L0(c1556g);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class j extends AbstractC5685t {
        j() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuilder mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() != EnumC1804b.NULL) {
                return new StringBuilder(c1803a.mo8610M0());
            }
            c1803a.mo8609H0();
            return null;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, StringBuilder sb) throws IOException {
            c1805c.mo8644M0(sb == null ? null : sb.toString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class k extends AbstractC5685t {
        k() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Class mo7334b(C1803a c1803a) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?\nSee " + AbstractC1564o.m7371a("java-lang-class-unsupported"));
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, Class cls) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?\nSee " + AbstractC1564o.m7371a("java-lang-class-unsupported"));
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class l extends AbstractC5685t {
        l() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuffer mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() != EnumC1804b.NULL) {
                return new StringBuffer(c1803a.mo8610M0());
            }
            c1803a.mo8609H0();
            return null;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, StringBuffer stringBuffer) throws IOException {
            c1805c.mo8644M0(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$m */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class m extends AbstractC5685t {
        m() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public URL mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() == EnumC1804b.NULL) {
                c1803a.mo8609H0();
                return null;
            }
            String strMo8610M0 = c1803a.mo8610M0();
            if (strMo8610M0.equals("null")) {
                return null;
            }
            return new URL(strMo8610M0);
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, URL url) throws IOException {
            c1805c.mo8644M0(url == null ? null : url.toExternalForm());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$n */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class n extends AbstractC5685t {
        n() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public URI mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() == EnumC1804b.NULL) {
                c1803a.mo8609H0();
                return null;
            }
            try {
                String strMo8610M0 = c1803a.mo8610M0();
                if (strMo8610M0.equals("null")) {
                    return null;
                }
                return new URI(strMo8610M0);
            } catch (URISyntaxException e9) {
                throw new C5656h(e9);
            }
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, URI uri) throws IOException {
            c1805c.mo8644M0(uri == null ? null : uri.toASCIIString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$o */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class o extends AbstractC5685t {
        o() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public InetAddress mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() != EnumC1804b.NULL) {
                return InetAddress.getByName(c1803a.mo8610M0());
            }
            c1803a.mo8609H0();
            return null;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, InetAddress inetAddress) throws IOException {
            c1805c.mo8644M0(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$p */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class p extends AbstractC5685t {
        p() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public UUID mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() == EnumC1804b.NULL) {
                c1803a.mo8609H0();
                return null;
            }
            String strMo8610M0 = c1803a.mo8610M0();
            try {
                return UUID.fromString(strMo8610M0);
            } catch (IllegalArgumentException e9) {
                throw new C5679n("Failed parsing '" + strMo8610M0 + "' as UUID; at path " + c1803a.mo8612V(), e9);
            }
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, UUID uuid) throws IOException {
            c1805c.mo8644M0(uuid == null ? null : uuid.toString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$q */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class q extends AbstractC5685t {
        q() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Currency mo7334b(C1803a c1803a) throws IOException {
            String strMo8610M0 = c1803a.mo8610M0();
            try {
                return Currency.getInstance(strMo8610M0);
            } catch (IllegalArgumentException e9) {
                throw new C5679n("Failed parsing '" + strMo8610M0 + "' as Currency; at path " + c1803a.mo8612V(), e9);
            }
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, Currency currency) throws IOException {
            c1805c.mo8644M0(currency.getCurrencyCode());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$r */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class r extends AbstractC5685t {
        r() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Calendar mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() == EnumC1804b.NULL) {
                c1803a.mo8609H0();
                return null;
            }
            c1803a.mo8617c();
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (c1803a.mo8611S0() != EnumC1804b.END_OBJECT) {
                String strMo8608D0 = c1803a.mo8608D0();
                int iMo8627y0 = c1803a.mo8627y0();
                strMo8608D0.getClass();
                switch (strMo8608D0) {
                    case "dayOfMonth":
                        i10 = iMo8627y0;
                        break;
                    case "minute":
                        i12 = iMo8627y0;
                        break;
                    case "second":
                        i13 = iMo8627y0;
                        break;
                    case "year":
                        i8 = iMo8627y0;
                        break;
                    case "month":
                        i9 = iMo8627y0;
                        break;
                    case "hourOfDay":
                        i11 = iMo8627y0;
                        break;
                }
            }
            c1803a.mo8626v();
            return new GregorianCalendar(i8, i9, i10, i11, i12, i13);
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, Calendar calendar) throws IOException {
            if (calendar == null) {
                c1805c.mo8647Y();
                return;
            }
            c1805c.mo8649k();
            c1805c.mo8646V("year");
            c1805c.mo8640F0(calendar.get(1));
            c1805c.mo8646V("month");
            c1805c.mo8640F0(calendar.get(2));
            c1805c.mo8646V("dayOfMonth");
            c1805c.mo8640F0(calendar.get(5));
            c1805c.mo8646V("hourOfDay");
            c1805c.mo8640F0(calendar.get(11));
            c1805c.mo8646V("minute");
            c1805c.mo8640F0(calendar.get(12));
            c1805c.mo8646V("second");
            c1805c.mo8640F0(calendar.get(13));
            c1805c.mo8652r();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$s */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class s extends AbstractC5685t {
        s() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Locale mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() == EnumC1804b.NULL) {
                c1803a.mo8609H0();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(c1803a.mo8610M0(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            if (strNextToken2 == null && strNextToken3 == null) {
                return new Locale(strNextToken);
            }
            return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, Locale locale) throws IOException {
            c1805c.mo8644M0(locale == null ? null : locale.toString());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$t */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class t extends AbstractC5685t {
        t() {
        }

        /* JADX INFO: renamed from: f */
        private AbstractC5655g m28302f(C1803a c1803a, EnumC1804b enumC1804b) throws IOException {
            int i8 = B.f24676a[enumC1804b.ordinal()];
            if (i8 == 1) {
                return new C5678m(new C1556g(c1803a.mo8610M0()));
            }
            if (i8 == 2) {
                return new C5678m(c1803a.mo8610M0());
            }
            if (i8 == 3) {
                return new C5678m(Boolean.valueOf(c1803a.mo8621k0()));
            }
            if (i8 == 6) {
                c1803a.mo8609H0();
                return C5657i.f24555n;
            }
            throw new IllegalStateException("Unexpected token: " + enumC1804b);
        }

        /* JADX INFO: renamed from: g */
        private AbstractC5655g m28303g(C1803a c1803a, EnumC1804b enumC1804b) throws IOException {
            int i8 = B.f24676a[enumC1804b.ordinal()];
            if (i8 == 4) {
                c1803a.mo8616b();
                return new C5654f();
            }
            if (i8 != 5) {
                return null;
            }
            c1803a.mo8617c();
            return new C5675j();
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AbstractC5655g mo7334b(C1803a c1803a) throws IOException {
            if (c1803a instanceof C5662e) {
                return ((C5662e) c1803a).m28207p1();
            }
            EnumC1804b enumC1804bMo8611S0 = c1803a.mo8611S0();
            AbstractC5655g abstractC5655gM28303g = m28303g(c1803a, enumC1804bMo8611S0);
            if (abstractC5655gM28303g == null) {
                return m28302f(c1803a, enumC1804bMo8611S0);
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                if (c1803a.mo8614Y()) {
                    String strMo8608D0 = abstractC5655gM28303g instanceof C5675j ? c1803a.mo8608D0() : null;
                    EnumC1804b enumC1804bMo8611S1 = c1803a.mo8611S0();
                    AbstractC5655g abstractC5655gM28303g2 = m28303g(c1803a, enumC1804bMo8611S1);
                    boolean z8 = abstractC5655gM28303g2 != null;
                    if (abstractC5655gM28303g2 == null) {
                        abstractC5655gM28303g2 = m28302f(c1803a, enumC1804bMo8611S1);
                    }
                    if (abstractC5655gM28303g instanceof C5654f) {
                        ((C5654f) abstractC5655gM28303g).m28180y(abstractC5655gM28303g2);
                    } else {
                        ((C5675j) abstractC5655gM28303g).m28322y(strMo8608D0, abstractC5655gM28303g2);
                    }
                    if (z8) {
                        arrayDeque.addLast(abstractC5655gM28303g);
                        abstractC5655gM28303g = abstractC5655gM28303g2;
                    }
                } else {
                    if (abstractC5655gM28303g instanceof C5654f) {
                        c1803a.mo8625r();
                    } else {
                        c1803a.mo8626v();
                    }
                    if (arrayDeque.isEmpty()) {
                        return abstractC5655gM28303g;
                    }
                    abstractC5655gM28303g = (AbstractC5655g) arrayDeque.removeLast();
                }
            }
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, AbstractC5655g abstractC5655g) throws IOException {
            if (abstractC5655g == null || abstractC5655g.m28186v()) {
                c1805c.mo8647Y();
                return;
            }
            if (abstractC5655g.m28188x()) {
                C5678m c5678mM28184n = abstractC5655g.m28184n();
                if (c5678mM28184n.m28331D()) {
                    c1805c.mo8643L0(c5678mM28184n.m28329A());
                    return;
                } else if (c5678mM28184n.m28330B()) {
                    c1805c.mo8645P0(c5678mM28184n.mo28174b());
                    return;
                } else {
                    c1805c.mo8644M0(c5678mM28184n.mo28179r());
                    return;
                }
            }
            if (abstractC5655g.m28185u()) {
                c1805c.mo8648c();
                Iterator it = abstractC5655g.m28182l().iterator();
                while (it.hasNext()) {
                    mo7335d(c1805c, (AbstractC5655g) it.next());
                }
                c1805c.mo8650n();
                return;
            }
            if (!abstractC5655g.m28187w()) {
                throw new IllegalArgumentException("Couldn't write " + abstractC5655g.getClass());
            }
            c1805c.mo8649k();
            for (Map.Entry entry : abstractC5655g.m28183m().entrySet()) {
                c1805c.mo8646V((String) entry.getKey());
                mo7335d(c1805c, (AbstractC5655g) entry.getValue());
            }
            c1805c.mo8652r();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$u */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class u implements InterfaceC5686u {
        u() {
        }

        @Override // com.google.gson.InterfaceC5686u
        /* JADX INFO: renamed from: a */
        public AbstractC5685t mo7329a(C5653e c5653e, TypeToken typeToken) {
            Class rawType = typeToken.getRawType();
            if (!Enum.class.isAssignableFrom(rawType) || rawType == Enum.class) {
                return null;
            }
            if (!rawType.isEnum()) {
                rawType = rawType.getSuperclass();
            }
            return new I(rawType);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$v */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class v extends AbstractC5685t {
        v() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public BitSet mo7334b(C1803a c1803a) throws IOException {
            BitSet bitSet = new BitSet();
            c1803a.mo8616b();
            EnumC1804b enumC1804bMo8611S0 = c1803a.mo8611S0();
            int i8 = 0;
            while (enumC1804bMo8611S0 != EnumC1804b.END_ARRAY) {
                int i9 = B.f24676a[enumC1804bMo8611S0.ordinal()];
                boolean zMo8621k0 = true;
                if (i9 == 1 || i9 == 2) {
                    int iMo8627y0 = c1803a.mo8627y0();
                    if (iMo8627y0 == 0) {
                        zMo8621k0 = false;
                    } else if (iMo8627y0 != 1) {
                        throw new C5679n("Invalid bitset value " + iMo8627y0 + ", expected 0 or 1; at path " + c1803a.mo8612V());
                    }
                } else {
                    if (i9 != 3) {
                        throw new C5679n("Invalid bitset value type: " + enumC1804bMo8611S0 + "; at path " + c1803a.mo8620i());
                    }
                    zMo8621k0 = c1803a.mo8621k0();
                }
                if (zMo8621k0) {
                    bitSet.set(i8);
                }
                i8++;
                enumC1804bMo8611S0 = c1803a.mo8611S0();
            }
            c1803a.mo8625r();
            return bitSet;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, BitSet bitSet) throws IOException {
            c1805c.mo8648c();
            int length = bitSet.length();
            for (int i8 = 0; i8 < length; i8++) {
                c1805c.mo8640F0(bitSet.get(i8) ? 1L : 0L);
            }
            c1805c.mo8650n();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$w */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class w implements InterfaceC5686u {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Class f24682n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ AbstractC5685t f24683o;

        w(Class cls, AbstractC5685t abstractC5685t) {
            this.f24682n = cls;
            this.f24683o = abstractC5685t;
        }

        @Override // com.google.gson.InterfaceC5686u
        /* JADX INFO: renamed from: a */
        public AbstractC5685t mo7329a(C5653e c5653e, TypeToken typeToken) {
            if (typeToken.getRawType() == this.f24682n) {
                return this.f24683o;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f24682n.getName() + ",adapter=" + this.f24683o + "]";
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$x */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class x implements InterfaceC5686u {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Class f24684n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Class f24685o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ AbstractC5685t f24686p;

        x(Class cls, Class cls2, AbstractC5685t abstractC5685t) {
            this.f24684n = cls;
            this.f24685o = cls2;
            this.f24686p = abstractC5685t;
        }

        @Override // com.google.gson.InterfaceC5686u
        /* JADX INFO: renamed from: a */
        public AbstractC5685t mo7329a(C5653e c5653e, TypeToken typeToken) {
            Class rawType = typeToken.getRawType();
            if (rawType == this.f24684n || rawType == this.f24685o) {
                return this.f24686p;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f24685o.getName() + "+" + this.f24684n.getName() + ",adapter=" + this.f24686p + "]";
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$y */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class y implements InterfaceC5686u {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Class f24687n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Class f24688o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ AbstractC5685t f24689p;

        y(Class cls, Class cls2, AbstractC5685t abstractC5685t) {
            this.f24687n = cls;
            this.f24688o = cls2;
            this.f24689p = abstractC5685t;
        }

        @Override // com.google.gson.InterfaceC5686u
        /* JADX INFO: renamed from: a */
        public AbstractC5685t mo7329a(C5653e c5653e, TypeToken typeToken) {
            Class rawType = typeToken.getRawType();
            if (rawType == this.f24687n || rawType == this.f24688o) {
                return this.f24689p;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f24687n.getName() + "+" + this.f24688o.getName() + ",adapter=" + this.f24689p + "]";
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.m$z */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class z implements InterfaceC5686u {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Class f24690n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ AbstractC5685t f24691o;

        /* JADX INFO: renamed from: com.google.gson.internal.bind.m$z$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends AbstractC5685t {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Class f24692a;

            a(Class cls) {
                this.f24692a = cls;
            }

            @Override // com.google.gson.AbstractC5685t
            /* JADX INFO: renamed from: b */
            public Object mo7334b(C1803a c1803a) {
                Object objMo7334b = z.this.f24691o.mo7334b(c1803a);
                if (objMo7334b == null || this.f24692a.isInstance(objMo7334b)) {
                    return objMo7334b;
                }
                throw new C5679n("Expected a " + this.f24692a.getName() + " but was " + objMo7334b.getClass().getName() + "; at path " + c1803a.mo8612V());
            }

            @Override // com.google.gson.AbstractC5685t
            /* JADX INFO: renamed from: d */
            public void mo7335d(C1805c c1805c, Object obj) {
                z.this.f24691o.mo7335d(c1805c, obj);
            }
        }

        z(Class cls, AbstractC5685t abstractC5685t) {
            this.f24690n = cls;
            this.f24691o = abstractC5685t;
        }

        @Override // com.google.gson.InterfaceC5686u
        /* JADX INFO: renamed from: a */
        public AbstractC5685t mo7329a(C5653e c5653e, TypeToken typeToken) {
            Class<?> rawType = typeToken.getRawType();
            if (this.f24690n.isAssignableFrom(rawType)) {
                return new a(rawType);
            }
            return null;
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.f24690n.getName() + ",adapter=" + this.f24691o + "]";
        }
    }

    static {
        AbstractC5685t abstractC5685tM28339a = new k().m28339a();
        f24650a = abstractC5685tM28339a;
        f24651b = m28243a(Class.class, abstractC5685tM28339a);
        AbstractC5685t abstractC5685tM28339a2 = new v().m28339a();
        f24652c = abstractC5685tM28339a2;
        f24653d = m28243a(BitSet.class, abstractC5685tM28339a2);
        A a9 = new A();
        f24654e = a9;
        f24655f = new C();
        f24656g = m28244b(Boolean.TYPE, Boolean.class, a9);
        D d9 = new D();
        f24657h = d9;
        f24658i = m28244b(Byte.TYPE, Byte.class, d9);
        E e9 = new E();
        f24659j = e9;
        f24660k = m28244b(Short.TYPE, Short.class, e9);
        F f9 = new F();
        f24661l = f9;
        f24662m = m28244b(Integer.TYPE, Integer.class, f9);
        AbstractC5685t abstractC5685tM28339a3 = new G().m28339a();
        f24663n = abstractC5685tM28339a3;
        f24664o = m28243a(AtomicInteger.class, abstractC5685tM28339a3);
        AbstractC5685t abstractC5685tM28339a4 = new H().m28339a();
        f24665p = abstractC5685tM28339a4;
        f24666q = m28243a(AtomicBoolean.class, abstractC5685tM28339a4);
        AbstractC5685t abstractC5685tM28339a5 = new C8178a().m28339a();
        f24667r = abstractC5685tM28339a5;
        f24668s = m28243a(AtomicIntegerArray.class, abstractC5685tM28339a5);
        f24669t = new C8179b();
        f24670u = new C8180c();
        f24671v = new C8181d();
        C8182e c8182e = new C8182e();
        f24672w = c8182e;
        f24673x = m28244b(Character.TYPE, Character.class, c8182e);
        C8183f c8183f = new C8183f();
        f24674y = c8183f;
        f24675z = new C8184g();
        f24626A = new C8185h();
        f24627B = new C8186i();
        f24628C = m28243a(String.class, c8183f);
        j jVar = new j();
        f24629D = jVar;
        f24630E = m28243a(StringBuilder.class, jVar);
        l lVar = new l();
        f24631F = lVar;
        f24632G = m28243a(StringBuffer.class, lVar);
        m mVar = new m();
        f24633H = mVar;
        f24634I = m28243a(URL.class, mVar);
        n nVar = new n();
        f24635J = nVar;
        f24636K = m28243a(URI.class, nVar);
        o oVar = new o();
        f24637L = oVar;
        f24638M = m28246d(InetAddress.class, oVar);
        p pVar = new p();
        f24639N = pVar;
        f24640O = m28243a(UUID.class, pVar);
        AbstractC5685t abstractC5685tM28339a6 = new q().m28339a();
        f24641P = abstractC5685tM28339a6;
        f24642Q = m28243a(Currency.class, abstractC5685tM28339a6);
        r rVar = new r();
        f24643R = rVar;
        f24644S = m28245c(Calendar.class, GregorianCalendar.class, rVar);
        s sVar = new s();
        f24645T = sVar;
        f24646U = m28243a(Locale.class, sVar);
        t tVar = new t();
        f24647V = tVar;
        f24648W = m28246d(AbstractC5655g.class, tVar);
        f24649X = new u();
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC5686u m28243a(Class cls, AbstractC5685t abstractC5685t) {
        return new w(cls, abstractC5685t);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC5686u m28244b(Class cls, Class cls2, AbstractC5685t abstractC5685t) {
        return new x(cls, cls2, abstractC5685t);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC5686u m28245c(Class cls, Class cls2, AbstractC5685t abstractC5685t) {
        return new y(cls, cls2, abstractC5685t);
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC5686u m28246d(Class cls, AbstractC5685t abstractC5685t) {
        return new z(cls, abstractC5685t);
    }
}
