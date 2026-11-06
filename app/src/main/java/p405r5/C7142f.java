package p405r5;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import p377o5.C6791b;
import p377o5.C6792c;
import p377o5.InterfaceC6793d;
import p377o5.InterfaceC6794e;
import p377o5.InterfaceC6795f;

/* JADX INFO: renamed from: r5.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7142f implements InterfaceC6794e {

    /* JADX INFO: renamed from: f */
    private static final Charset f31112f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g */
    private static final C6792c f31113g = C6792c.m32482a("key").m32487b(C7137a.m33645b().m33647c(1).m33646a()).m32486a();

    /* JADX INFO: renamed from: h */
    private static final C6792c f31114h = C6792c.m32482a("value").m32487b(C7137a.m33645b().m33647c(2).m33646a()).m32486a();

    /* JADX INFO: renamed from: i */
    private static final InterfaceC6793d f31115i = new InterfaceC6793d() { // from class: r5.e
        @Override // p377o5.InterfaceC6793d
        /* JADX INFO: renamed from: a */
        public final void mo1886a(Object obj, Object obj2) {
            C7142f.m33649b((Map.Entry) obj, (InterfaceC6794e) obj2);
        }
    };

    /* JADX INFO: renamed from: a */
    private OutputStream f31116a;

    /* JADX INFO: renamed from: b */
    private final Map f31117b;

    /* JADX INFO: renamed from: c */
    private final Map f31118c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC6793d f31119d;

    /* JADX INFO: renamed from: e */
    private final C7145i f31120e = new C7145i(this);

    /* JADX INFO: renamed from: r5.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f31121a;

        static {
            int[] iArr = new int[InterfaceC7140d.a.values().length];
            f31121a = iArr;
            try {
                iArr[InterfaceC7140d.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31121a[InterfaceC7140d.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31121a[InterfaceC7140d.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    C7142f(OutputStream outputStream, Map map, Map map2, InterfaceC6793d interfaceC6793d) {
        this.f31116a = outputStream;
        this.f31117b = map;
        this.f31118c = map2;
        this.f31119d = interfaceC6793d;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m33649b(Map.Entry entry, InterfaceC6794e interfaceC6794e) {
        interfaceC6794e.mo32488a(f31113g, entry.getKey());
        interfaceC6794e.mo32488a(f31114h, entry.getValue());
    }

    /* JADX INFO: renamed from: p */
    private static ByteBuffer m33650p(int i8) {
        return ByteBuffer.allocate(i8).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX INFO: renamed from: q */
    private long m33651q(InterfaceC6793d interfaceC6793d, Object obj) throws IOException {
        C7138b c7138b = new C7138b();
        try {
            OutputStream outputStream = this.f31116a;
            this.f31116a = c7138b;
            try {
                interfaceC6793d.mo1886a(obj, this);
                this.f31116a = outputStream;
                long jM33648a = c7138b.m33648a();
                c7138b.close();
                return jM33648a;
            } catch (Throwable th) {
                this.f31116a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                c7138b.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: r */
    private C7142f m33652r(InterfaceC6793d interfaceC6793d, C6792c c6792c, Object obj, boolean z8) throws IOException {
        long jM33651q = m33651q(interfaceC6793d, obj);
        if (z8 && jM33651q == 0) {
            return this;
        }
        m33656w((m33655v(c6792c) << 3) | 2);
        m33657x(jM33651q);
        interfaceC6793d.mo1886a(obj, this);
        return this;
    }

    /* JADX INFO: renamed from: s */
    private C7142f m33653s(InterfaceC6795f interfaceC6795f, C6792c c6792c, Object obj, boolean z8) {
        this.f31120e.m33676d(c6792c, z8);
        interfaceC6795f.mo32493a(obj, this.f31120e);
        return this;
    }

    /* JADX INFO: renamed from: u */
    private static InterfaceC7140d m33654u(C6792c c6792c) {
        InterfaceC7140d interfaceC7140d = (InterfaceC7140d) c6792c.m32485c(InterfaceC7140d.class);
        if (interfaceC7140d != null) {
            return interfaceC7140d;
        }
        throw new C6791b("Field has no @Protobuf config");
    }

    /* JADX INFO: renamed from: v */
    private static int m33655v(C6792c c6792c) {
        InterfaceC7140d interfaceC7140d = (InterfaceC7140d) c6792c.m32485c(InterfaceC7140d.class);
        if (interfaceC7140d != null) {
            return interfaceC7140d.tag();
        }
        throw new C6791b("Field has no @Protobuf config");
    }

    /* JADX INFO: renamed from: w */
    private void m33656w(int i8) throws IOException {
        while ((i8 & (-128)) != 0) {
            this.f31116a.write((i8 & 127) | 128);
            i8 >>>= 7;
        }
        this.f31116a.write(i8 & 127);
    }

    /* JADX INFO: renamed from: x */
    private void m33657x(long j8) throws IOException {
        while (((-128) & j8) != 0) {
            this.f31116a.write((((int) j8) & 127) | 128);
            j8 >>>= 7;
        }
        this.f31116a.write(((int) j8) & 127);
    }

    @Override // p377o5.InterfaceC6794e
    /* JADX INFO: renamed from: a */
    public InterfaceC6794e mo32488a(C6792c c6792c, Object obj) {
        return m33660i(c6792c, obj, true);
    }

    /* JADX INFO: renamed from: c */
    InterfaceC6794e m33658c(C6792c c6792c, double d9, boolean z8) throws IOException {
        if (z8 && d9 == 0.0d) {
            return this;
        }
        m33656w((m33655v(c6792c) << 3) | 1);
        this.f31116a.write(m33650p(8).putDouble(d9).array());
        return this;
    }

    @Override // p377o5.InterfaceC6794e
    /* JADX INFO: renamed from: g */
    public InterfaceC6794e mo32492g(C6792c c6792c, double d9) {
        return m33658c(c6792c, d9, true);
    }

    /* JADX INFO: renamed from: h */
    InterfaceC6794e m33659h(C6792c c6792c, float f9, boolean z8) throws IOException {
        if (z8 && f9 == 0.0f) {
            return this;
        }
        m33656w((m33655v(c6792c) << 3) | 5);
        this.f31116a.write(m33650p(4).putFloat(f9).array());
        return this;
    }

    /* JADX INFO: renamed from: i */
    InterfaceC6794e m33660i(C6792c c6792c, Object obj, boolean z8) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z8 || charSequence.length() != 0) {
                    m33656w((m33655v(c6792c) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f31112f);
                    m33656w(bytes.length);
                    this.f31116a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m33660i(c6792c, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it2 = ((Map) obj).entrySet().iterator();
                while (it2.hasNext()) {
                    m33652r(f31115i, c6792c, (Map.Entry) it2.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return m33658c(c6792c, ((Double) obj).doubleValue(), z8);
                }
                if (obj instanceof Float) {
                    return m33659h(c6792c, ((Float) obj).floatValue(), z8);
                }
                if (obj instanceof Number) {
                    return m33664m(c6792c, ((Number) obj).longValue(), z8);
                }
                if (obj instanceof Boolean) {
                    return m33666o(c6792c, ((Boolean) obj).booleanValue(), z8);
                }
                if (!(obj instanceof byte[])) {
                    InterfaceC6793d interfaceC6793d = (InterfaceC6793d) this.f31117b.get(obj.getClass());
                    if (interfaceC6793d != null) {
                        return m33652r(interfaceC6793d, c6792c, obj, z8);
                    }
                    InterfaceC6795f interfaceC6795f = (InterfaceC6795f) this.f31118c.get(obj.getClass());
                    if (interfaceC6795f != null) {
                        return m33653s(interfaceC6795f, c6792c, obj, z8);
                    }
                    if (obj instanceof InterfaceC7139c) {
                        return mo32491f(c6792c, ((InterfaceC7139c) obj).mo7258e());
                    }
                    return obj instanceof Enum ? mo32491f(c6792c, ((Enum) obj).ordinal()) : m33652r(this.f31119d, c6792c, obj, z8);
                }
                byte[] bArr = (byte[]) obj;
                if (!z8 || bArr.length != 0) {
                    m33656w((m33655v(c6792c) << 3) | 2);
                    m33656w(bArr.length);
                    this.f31116a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    @Override // p377o5.InterfaceC6794e
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public C7142f mo32491f(C6792c c6792c, int i8) {
        return m33662k(c6792c, i8, true);
    }

    /* JADX INFO: renamed from: k */
    C7142f m33662k(C6792c c6792c, int i8, boolean z8) throws IOException {
        if (!z8 || i8 != 0) {
            InterfaceC7140d interfaceC7140dM33654u = m33654u(c6792c);
            int i9 = a.f31121a[interfaceC7140dM33654u.intEncoding().ordinal()];
            if (i9 == 1) {
                m33656w(interfaceC7140dM33654u.tag() << 3);
                m33656w(i8);
                return this;
            }
            if (i9 == 2) {
                m33656w(interfaceC7140dM33654u.tag() << 3);
                m33656w((i8 << 1) ^ (i8 >> 31));
                return this;
            }
            if (i9 == 3) {
                m33656w((interfaceC7140dM33654u.tag() << 3) | 5);
                this.f31116a.write(m33650p(4).putInt(i8).array());
                return this;
            }
        }
        return this;
    }

    @Override // p377o5.InterfaceC6794e
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public C7142f mo32490e(C6792c c6792c, long j8) {
        return m33664m(c6792c, j8, true);
    }

    /* JADX INFO: renamed from: m */
    C7142f m33664m(C6792c c6792c, long j8, boolean z8) throws IOException {
        if (!z8 || j8 != 0) {
            InterfaceC7140d interfaceC7140dM33654u = m33654u(c6792c);
            int i8 = a.f31121a[interfaceC7140dM33654u.intEncoding().ordinal()];
            if (i8 == 1) {
                m33656w(interfaceC7140dM33654u.tag() << 3);
                m33657x(j8);
                return this;
            }
            if (i8 == 2) {
                m33656w(interfaceC7140dM33654u.tag() << 3);
                m33657x((j8 >> 63) ^ (j8 << 1));
                return this;
            }
            if (i8 == 3) {
                m33656w((interfaceC7140dM33654u.tag() << 3) | 1);
                this.f31116a.write(m33650p(8).putLong(j8).array());
                return this;
            }
        }
        return this;
    }

    @Override // p377o5.InterfaceC6794e
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C7142f mo32489d(C6792c c6792c, boolean z8) {
        return m33666o(c6792c, z8, true);
    }

    /* JADX INFO: renamed from: o */
    C7142f m33666o(C6792c c6792c, boolean z8, boolean z9) {
        return m33662k(c6792c, z8 ? 1 : 0, z9);
    }

    /* JADX INFO: renamed from: t */
    C7142f m33667t(Object obj) {
        if (obj == null) {
            return this;
        }
        InterfaceC6793d interfaceC6793d = (InterfaceC6793d) this.f31117b.get(obj.getClass());
        if (interfaceC6793d != null) {
            interfaceC6793d.mo1886a(obj, this);
            return this;
        }
        throw new C6791b("No encoder for " + obj.getClass());
    }
}
