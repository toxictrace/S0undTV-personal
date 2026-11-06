package com.google.gson.internal.bind;

import com.google.gson.AbstractC5655g;
import com.google.gson.C5654f;
import com.google.gson.C5657i;
import com.google.gson.C5675j;
import com.google.gson.C5678m;
import java.io.Reader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import p132O5.C1803a;
import p132O5.C1806d;
import p132O5.EnumC1804b;

/* JADX INFO: renamed from: com.google.gson.internal.bind.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5662e extends C1803a {

    /* JADX INFO: renamed from: G */
    private static final Reader f24571G = new a();

    /* JADX INFO: renamed from: H */
    private static final Object f24572H = new Object();

    /* JADX INFO: renamed from: C */
    private Object[] f24573C;

    /* JADX INFO: renamed from: D */
    private int f24574D;

    /* JADX INFO: renamed from: E */
    private String[] f24575E;

    /* JADX INFO: renamed from: F */
    private int[] f24576F;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends Reader {
        a() {
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i8, int i9) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f24577a;

        static {
            int[] iArr = new int[EnumC1804b.values().length];
            f24577a = iArr;
            try {
                iArr[EnumC1804b.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24577a[EnumC1804b.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24577a[EnumC1804b.END_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24577a[EnumC1804b.END_DOCUMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C5662e(AbstractC5655g abstractC5655g) {
        super(f24571G);
        this.f24573C = new Object[32];
        this.f24574D = 0;
        this.f24575E = new String[32];
        this.f24576F = new int[32];
        m28206u1(abstractC5655g);
    }

    /* JADX INFO: renamed from: O */
    private String m28200O(boolean z8) {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i8 = 0;
        while (true) {
            int i9 = this.f24574D;
            if (i8 >= i9) {
                return sb.toString();
            }
            Object[] objArr = this.f24573C;
            Object obj = objArr[i8];
            if (obj instanceof C5654f) {
                i8++;
                if (i8 < i9 && (objArr[i8] instanceof Iterator)) {
                    int i10 = this.f24576F[i8];
                    if (z8 && i10 > 0 && (i8 == i9 - 1 || i8 == i9 - 2)) {
                        i10--;
                    }
                    sb.append('[');
                    sb.append(i10);
                    sb.append(']');
                }
            } else if ((obj instanceof C5675j) && (i8 = i8 + 1) < i9 && (objArr[i8] instanceof Iterator)) {
                sb.append('.');
                String str = this.f24575E[i8];
                if (str != null) {
                    sb.append(str);
                }
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: d0 */
    private String m28201d0() {
        return " at path " + mo8620i();
    }

    /* JADX INFO: renamed from: o1 */
    private void m28202o1(EnumC1804b enumC1804b) {
        if (mo8611S0() == enumC1804b) {
            return;
        }
        throw new IllegalStateException("Expected " + enumC1804b + " but was " + mo8611S0() + m28201d0());
    }

    /* JADX INFO: renamed from: q1 */
    private String m28203q1(boolean z8) {
        m28202o1(EnumC1804b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m28204r1()).next();
        String str = (String) entry.getKey();
        this.f24575E[this.f24574D - 1] = z8 ? "<skipped>" : str;
        m28206u1(entry.getValue());
        return str;
    }

    /* JADX INFO: renamed from: r1 */
    private Object m28204r1() {
        return this.f24573C[this.f24574D - 1];
    }

    /* JADX INFO: renamed from: s1 */
    private Object m28205s1() {
        Object[] objArr = this.f24573C;
        int i8 = this.f24574D - 1;
        this.f24574D = i8;
        Object obj = objArr[i8];
        objArr[i8] = null;
        return obj;
    }

    /* JADX INFO: renamed from: u1 */
    private void m28206u1(Object obj) {
        int i8 = this.f24574D;
        Object[] objArr = this.f24573C;
        if (i8 == objArr.length) {
            int i9 = i8 * 2;
            this.f24573C = Arrays.copyOf(objArr, i9);
            this.f24576F = Arrays.copyOf(this.f24576F, i9);
            this.f24575E = (String[]) Arrays.copyOf(this.f24575E, i9);
        }
        Object[] objArr2 = this.f24573C;
        int i10 = this.f24574D;
        this.f24574D = i10 + 1;
        objArr2[i10] = obj;
    }

    @Override // p132O5.C1803a
    /* JADX INFO: renamed from: A0 */
    public long mo8607A0() throws C1806d {
        EnumC1804b enumC1804bMo8611S0 = mo8611S0();
        EnumC1804b enumC1804b = EnumC1804b.NUMBER;
        if (enumC1804bMo8611S0 != enumC1804b && enumC1804bMo8611S0 != EnumC1804b.STRING) {
            throw new IllegalStateException("Expected " + enumC1804b + " but was " + enumC1804bMo8611S0 + m28201d0());
        }
        long jMo28178o = ((C5678m) m28204r1()).mo28178o();
        m28205s1();
        int i8 = this.f24574D;
        if (i8 > 0) {
            int[] iArr = this.f24576F;
            int i9 = i8 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
        return jMo28178o;
    }

    @Override // p132O5.C1803a
    /* JADX INFO: renamed from: D0 */
    public String mo8608D0() {
        return m28203q1(false);
    }

    @Override // p132O5.C1803a
    /* JADX INFO: renamed from: H0 */
    public void mo8609H0() {
        m28202o1(EnumC1804b.NULL);
        m28205s1();
        int i8 = this.f24574D;
        if (i8 > 0) {
            int[] iArr = this.f24576F;
            int i9 = i8 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
    }

    @Override // p132O5.C1803a
    /* JADX INFO: renamed from: M0 */
    public String mo8610M0() throws C1806d {
        EnumC1804b enumC1804bMo8611S0 = mo8611S0();
        EnumC1804b enumC1804b = EnumC1804b.STRING;
        if (enumC1804bMo8611S0 == enumC1804b || enumC1804bMo8611S0 == EnumC1804b.NUMBER) {
            String strMo28179r = ((C5678m) m28205s1()).mo28179r();
            int i8 = this.f24574D;
            if (i8 > 0) {
                int[] iArr = this.f24576F;
                int i9 = i8 - 1;
                iArr[i9] = iArr[i9] + 1;
            }
            return strMo28179r;
        }
        throw new IllegalStateException("Expected " + enumC1804b + " but was " + enumC1804bMo8611S0 + m28201d0());
    }

    @Override // p132O5.C1803a
    /* JADX INFO: renamed from: S0 */
    public EnumC1804b mo8611S0() throws C1806d {
        if (this.f24574D == 0) {
            return EnumC1804b.END_DOCUMENT;
        }
        Object objM28204r1 = m28204r1();
        if (objM28204r1 instanceof Iterator) {
            boolean z8 = this.f24573C[this.f24574D - 2] instanceof C5675j;
            Iterator it = (Iterator) objM28204r1;
            if (!it.hasNext()) {
                return z8 ? EnumC1804b.END_OBJECT : EnumC1804b.END_ARRAY;
            }
            if (z8) {
                return EnumC1804b.NAME;
            }
            m28206u1(it.next());
            return mo8611S0();
        }
        if (objM28204r1 instanceof C5675j) {
            return EnumC1804b.BEGIN_OBJECT;
        }
        if (objM28204r1 instanceof C5654f) {
            return EnumC1804b.BEGIN_ARRAY;
        }
        if (objM28204r1 instanceof C5678m) {
            C5678m c5678m = (C5678m) objM28204r1;
            if (c5678m.m28332E()) {
                return EnumC1804b.STRING;
            }
            if (c5678m.m28330B()) {
                return EnumC1804b.BOOLEAN;
            }
            if (c5678m.m28331D()) {
                return EnumC1804b.NUMBER;
            }
            throw new AssertionError();
        }
        if (objM28204r1 instanceof C5657i) {
            return EnumC1804b.NULL;
        }
        if (objM28204r1 == f24572H) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw new C1806d("Custom JsonElement subclass " + objM28204r1.getClass().getName() + " is not supported");
    }

    @Override // p132O5.C1803a
    /* JADX INFO: renamed from: V */
    public String mo8612V() {
        return m28200O(true);
    }

    @Override // p132O5.C1803a
    /* JADX INFO: renamed from: Y */
    public boolean mo8614Y() throws C1806d {
        EnumC1804b enumC1804bMo8611S0 = mo8611S0();
        return (enumC1804bMo8611S0 == EnumC1804b.END_OBJECT || enumC1804bMo8611S0 == EnumC1804b.END_ARRAY || enumC1804bMo8611S0 == EnumC1804b.END_DOCUMENT) ? false : true;
    }

    @Override // p132O5.C1803a
    /* JADX INFO: renamed from: b */
    public void mo8616b() {
        m28202o1(EnumC1804b.BEGIN_ARRAY);
        m28206u1(((C5654f) m28204r1()).iterator());
        this.f24576F[this.f24574D - 1] = 0;
    }

    @Override // p132O5.C1803a
    /* JADX INFO: renamed from: c */
    public void mo8617c() {
        m28202o1(EnumC1804b.BEGIN_OBJECT);
        m28206u1(((C5675j) m28204r1()).entrySet().iterator());
    }

    @Override // p132O5.C1803a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f24573C = new Object[]{f24572H};
        this.f24574D = 1;
    }

    @Override // p132O5.C1803a
    /* JADX INFO: renamed from: i */
    public String mo8620i() {
        return m28200O(false);
    }

    @Override // p132O5.C1803a
    /* JADX INFO: renamed from: k0 */
    public boolean mo8621k0() {
        m28202o1(EnumC1804b.BOOLEAN);
        boolean zMo28174b = ((C5678m) m28205s1()).mo28174b();
        int i8 = this.f24574D;
        if (i8 > 0) {
            int[] iArr = this.f24576F;
            int i9 = i8 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
        return zMo28174b;
    }

    @Override // p132O5.C1803a
    /* JADX INFO: renamed from: l1 */
    public void mo8622l1() throws C1806d {
        int i8 = b.f24577a[mo8611S0().ordinal()];
        if (i8 == 1) {
            m28203q1(true);
            return;
        }
        if (i8 == 2) {
            mo8625r();
            return;
        }
        if (i8 == 3) {
            mo8626v();
            return;
        }
        if (i8 != 4) {
            m28205s1();
            int i9 = this.f24574D;
            if (i9 > 0) {
                int[] iArr = this.f24576F;
                int i10 = i9 - 1;
                iArr[i10] = iArr[i10] + 1;
            }
        }
    }

    @Override // p132O5.C1803a
    /* JADX INFO: renamed from: n0 */
    public double mo8624n0() throws C1806d {
        EnumC1804b enumC1804bMo8611S0 = mo8611S0();
        EnumC1804b enumC1804b = EnumC1804b.NUMBER;
        if (enumC1804bMo8611S0 != enumC1804b && enumC1804bMo8611S0 != EnumC1804b.STRING) {
            throw new IllegalStateException("Expected " + enumC1804b + " but was " + enumC1804bMo8611S0 + m28201d0());
        }
        double dMo28175d = ((C5678m) m28204r1()).mo28175d();
        if (!m8615Z() && (Double.isNaN(dMo28175d) || Double.isInfinite(dMo28175d))) {
            throw new C1806d("JSON forbids NaN and infinities: " + dMo28175d);
        }
        m28205s1();
        int i8 = this.f24574D;
        if (i8 > 0) {
            int[] iArr = this.f24576F;
            int i9 = i8 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
        return dMo28175d;
    }

    /* JADX INFO: renamed from: p1 */
    AbstractC5655g m28207p1() throws C1806d {
        EnumC1804b enumC1804bMo8611S0 = mo8611S0();
        if (enumC1804bMo8611S0 != EnumC1804b.NAME && enumC1804bMo8611S0 != EnumC1804b.END_ARRAY && enumC1804bMo8611S0 != EnumC1804b.END_OBJECT && enumC1804bMo8611S0 != EnumC1804b.END_DOCUMENT) {
            AbstractC5655g abstractC5655g = (AbstractC5655g) m28204r1();
            mo8622l1();
            return abstractC5655g;
        }
        throw new IllegalStateException("Unexpected " + enumC1804bMo8611S0 + " when reading a JsonElement.");
    }

    @Override // p132O5.C1803a
    /* JADX INFO: renamed from: r */
    public void mo8625r() {
        m28202o1(EnumC1804b.END_ARRAY);
        m28205s1();
        m28205s1();
        int i8 = this.f24574D;
        if (i8 > 0) {
            int[] iArr = this.f24576F;
            int i9 = i8 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
    }

    /* JADX INFO: renamed from: t1 */
    public void m28208t1() {
        m28202o1(EnumC1804b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m28204r1()).next();
        m28206u1(entry.getValue());
        m28206u1(new C5678m((String) entry.getKey()));
    }

    @Override // p132O5.C1803a
    public String toString() {
        return C5662e.class.getSimpleName() + m28201d0();
    }

    @Override // p132O5.C1803a
    /* JADX INFO: renamed from: v */
    public void mo8626v() {
        m28202o1(EnumC1804b.END_OBJECT);
        this.f24575E[this.f24574D - 1] = null;
        m28205s1();
        m28205s1();
        int i8 = this.f24574D;
        if (i8 > 0) {
            int[] iArr = this.f24576F;
            int i9 = i8 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
    }

    @Override // p132O5.C1803a
    /* JADX INFO: renamed from: y0 */
    public int mo8627y0() throws C1806d {
        EnumC1804b enumC1804bMo8611S0 = mo8611S0();
        EnumC1804b enumC1804b = EnumC1804b.NUMBER;
        if (enumC1804bMo8611S0 != enumC1804b && enumC1804bMo8611S0 != EnumC1804b.STRING) {
            throw new IllegalStateException("Expected " + enumC1804b + " but was " + enumC1804bMo8611S0 + m28201d0());
        }
        int iMo28177f = ((C5678m) m28204r1()).mo28177f();
        m28205s1();
        int i8 = this.f24574D;
        if (i8 > 0) {
            int[] iArr = this.f24576F;
            int i9 = i8 - 1;
            iArr[i9] = iArr[i9] + 1;
        }
        return iMo28177f;
    }
}
