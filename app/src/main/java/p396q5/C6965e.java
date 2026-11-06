package p396q5;

import android.util.Base64;
import android.util.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import p377o5.C6791b;
import p377o5.C6792c;
import p377o5.InterfaceC6793d;
import p377o5.InterfaceC6794e;
import p377o5.InterfaceC6795f;
import p377o5.InterfaceC6796g;

/* JADX INFO: renamed from: q5.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6965e implements InterfaceC6794e, InterfaceC6796g {

    /* JADX INFO: renamed from: a */
    private C6965e f30625a = null;

    /* JADX INFO: renamed from: b */
    private boolean f30626b = true;

    /* JADX INFO: renamed from: c */
    private final JsonWriter f30627c;

    /* JADX INFO: renamed from: d */
    private final Map f30628d;

    /* JADX INFO: renamed from: e */
    private final Map f30629e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC6793d f30630f;

    /* JADX INFO: renamed from: g */
    private final boolean f30631g;

    C6965e(Writer writer, Map map, Map map2, InterfaceC6793d interfaceC6793d, boolean z8) {
        this.f30627c = new JsonWriter(writer);
        this.f30628d = map;
        this.f30629e = map2;
        this.f30630f = interfaceC6793d;
        this.f30631g = z8;
    }

    /* JADX INFO: renamed from: t */
    private boolean m32981t(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    /* JADX INFO: renamed from: w */
    private C6965e m32982w(String str, Object obj) throws IOException {
        m32984y();
        this.f30627c.name(str);
        if (obj != null) {
            return m32988k(obj, false);
        }
        this.f30627c.nullValue();
        return this;
    }

    /* JADX INFO: renamed from: x */
    private C6965e m32983x(String str, Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        m32984y();
        this.f30627c.name(str);
        return m32988k(obj, false);
    }

    /* JADX INFO: renamed from: y */
    private void m32984y() throws IOException {
        if (!this.f30626b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        C6965e c6965e = this.f30625a;
        if (c6965e != null) {
            c6965e.m32984y();
            this.f30625a.f30626b = false;
            this.f30625a = null;
            this.f30627c.endObject();
        }
    }

    @Override // p377o5.InterfaceC6794e
    /* JADX INFO: renamed from: a */
    public InterfaceC6794e mo32488a(C6792c c6792c, Object obj) {
        return m32993p(c6792c.m32484b(), obj);
    }

    @Override // p377o5.InterfaceC6794e
    /* JADX INFO: renamed from: d */
    public InterfaceC6794e mo32489d(C6792c c6792c, boolean z8) {
        return m32994q(c6792c.m32484b(), z8);
    }

    @Override // p377o5.InterfaceC6794e
    /* JADX INFO: renamed from: e */
    public InterfaceC6794e mo32490e(C6792c c6792c, long j8) {
        return m32992o(c6792c.m32484b(), j8);
    }

    @Override // p377o5.InterfaceC6794e
    /* JADX INFO: renamed from: f */
    public InterfaceC6794e mo32491f(C6792c c6792c, int i8) {
        return m32991n(c6792c.m32484b(), i8);
    }

    @Override // p377o5.InterfaceC6794e
    /* JADX INFO: renamed from: g */
    public InterfaceC6794e mo32492g(C6792c c6792c, double d9) {
        return m32990m(c6792c.m32484b(), d9);
    }

    /* JADX INFO: renamed from: h */
    public C6965e m32985h(double d9) throws IOException {
        m32984y();
        this.f30627c.value(d9);
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C6965e m32986i(int i8) throws IOException {
        m32984y();
        this.f30627c.value(i8);
        return this;
    }

    /* JADX INFO: renamed from: j */
    public C6965e m32987j(long j8) throws IOException {
        m32984y();
        this.f30627c.value(j8);
        return this;
    }

    /* JADX INFO: renamed from: k */
    C6965e m32988k(Object obj, boolean z8) {
        int i8 = 0;
        if (z8 && m32981t(obj)) {
            throw new C6791b(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.f30627c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.f30627c.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.f30627c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m32988k(it.next(), false);
                }
                this.f30627c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.f30627c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m32993p((String) key, entry.getValue());
                    } catch (ClassCastException e9) {
                        throw new C6791b(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e9);
                    }
                }
                this.f30627c.endObject();
                return this;
            }
            InterfaceC6793d interfaceC6793d = (InterfaceC6793d) this.f30628d.get(obj.getClass());
            if (interfaceC6793d != null) {
                return m32998v(interfaceC6793d, obj, z8);
            }
            InterfaceC6795f interfaceC6795f = (InterfaceC6795f) this.f30629e.get(obj.getClass());
            if (interfaceC6795f != null) {
                interfaceC6795f.mo32493a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return m32998v(this.f30630f, obj, z8);
            }
            if (obj instanceof InterfaceC6966f) {
                m32986i(((InterfaceC6966f) obj).mo2589e());
                return this;
            }
            mo32494b(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return m32996s((byte[]) obj);
        }
        this.f30627c.beginArray();
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i8 < length) {
                this.f30627c.value(iArr[i8]);
                i8++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i8 < length2) {
                m32987j(jArr[i8]);
                i8++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i8 < length3) {
                this.f30627c.value(dArr[i8]);
                i8++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i8 < length4) {
                this.f30627c.value(zArr[i8]);
                i8++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                m32988k(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                m32988k(obj2, false);
            }
        }
        this.f30627c.endArray();
        return this;
    }

    @Override // p377o5.InterfaceC6796g
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public C6965e mo32494b(String str) throws IOException {
        m32984y();
        this.f30627c.value(str);
        return this;
    }

    /* JADX INFO: renamed from: m */
    public C6965e m32990m(String str, double d9) throws IOException {
        m32984y();
        this.f30627c.name(str);
        return m32985h(d9);
    }

    /* JADX INFO: renamed from: n */
    public C6965e m32991n(String str, int i8) throws IOException {
        m32984y();
        this.f30627c.name(str);
        return m32986i(i8);
    }

    /* JADX INFO: renamed from: o */
    public C6965e m32992o(String str, long j8) throws IOException {
        m32984y();
        this.f30627c.name(str);
        return m32987j(j8);
    }

    /* JADX INFO: renamed from: p */
    public C6965e m32993p(String str, Object obj) {
        return this.f30631g ? m32983x(str, obj) : m32982w(str, obj);
    }

    /* JADX INFO: renamed from: q */
    public C6965e m32994q(String str, boolean z8) throws IOException {
        m32984y();
        this.f30627c.name(str);
        return mo32495c(z8);
    }

    @Override // p377o5.InterfaceC6796g
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C6965e mo32495c(boolean z8) throws IOException {
        m32984y();
        this.f30627c.value(z8);
        return this;
    }

    /* JADX INFO: renamed from: s */
    public C6965e m32996s(byte[] bArr) throws IOException {
        m32984y();
        if (bArr == null) {
            this.f30627c.nullValue();
            return this;
        }
        this.f30627c.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    /* JADX INFO: renamed from: u */
    void m32997u() {
        m32984y();
        this.f30627c.flush();
    }

    /* JADX INFO: renamed from: v */
    C6965e m32998v(InterfaceC6793d interfaceC6793d, Object obj, boolean z8) throws IOException {
        if (!z8) {
            this.f30627c.beginObject();
        }
        interfaceC6793d.mo1886a(obj, this);
        if (!z8) {
            this.f30627c.endObject();
        }
        return this;
    }
}
