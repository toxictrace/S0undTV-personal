package p396q5;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import p377o5.C6791b;
import p377o5.InterfaceC6790a;
import p377o5.InterfaceC6793d;
import p377o5.InterfaceC6794e;
import p377o5.InterfaceC6795f;
import p377o5.InterfaceC6796g;
import p387p5.InterfaceC6910a;
import p387p5.InterfaceC6911b;

/* JADX INFO: renamed from: q5.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6964d implements InterfaceC6911b {

    /* JADX INFO: renamed from: e */
    private static final InterfaceC6793d f30615e = new InterfaceC6793d() { // from class: q5.a
        @Override // p377o5.InterfaceC6793d
        /* JADX INFO: renamed from: a */
        public final void mo1886a(Object obj, Object obj2) {
            C6964d.m32969c(obj, (InterfaceC6794e) obj2);
        }
    };

    /* JADX INFO: renamed from: f */
    private static final InterfaceC6795f f30616f = new InterfaceC6795f() { // from class: q5.b
        @Override // p377o5.InterfaceC6795f
        /* JADX INFO: renamed from: a */
        public final void mo32493a(Object obj, Object obj2) {
            ((InterfaceC6796g) obj2).mo32494b((String) obj);
        }
    };

    /* JADX INFO: renamed from: g */
    private static final InterfaceC6795f f30617g = new InterfaceC6795f() { // from class: q5.c
        @Override // p377o5.InterfaceC6795f
        /* JADX INFO: renamed from: a */
        public final void mo32493a(Object obj, Object obj2) {
            ((InterfaceC6796g) obj2).mo32495c(((Boolean) obj).booleanValue());
        }
    };

    /* JADX INFO: renamed from: h */
    private static final b f30618h = new b(null);

    /* JADX INFO: renamed from: a */
    private final Map f30619a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Map f30620b = new HashMap();

    /* JADX INFO: renamed from: c */
    private InterfaceC6793d f30621c = f30615e;

    /* JADX INFO: renamed from: d */
    private boolean f30622d = false;

    /* JADX INFO: renamed from: q5.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC6790a {
        a() {
        }

        @Override // p377o5.InterfaceC6790a
        /* JADX INFO: renamed from: a */
        public void mo32480a(Object obj, Writer writer) {
            C6965e c6965e = new C6965e(writer, C6964d.this.f30619a, C6964d.this.f30620b, C6964d.this.f30621c, C6964d.this.f30622d);
            c6965e.m32988k(obj, false);
            c6965e.m32997u();
        }

        @Override // p377o5.InterfaceC6790a
        /* JADX INFO: renamed from: b */
        public String mo32481b(Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                mo32480a(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    /* JADX INFO: renamed from: q5.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements InterfaceC6795f {

        /* JADX INFO: renamed from: a */
        private static final DateFormat f30624a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f30624a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        @Override // p377o5.InterfaceC6795f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo32493a(Date date, InterfaceC6796g interfaceC6796g) {
            interfaceC6796g.mo32494b(f30624a.format(date));
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public C6964d() {
        m32979m(String.class, f30616f);
        m32979m(Boolean.class, f30617g);
        m32979m(Date.class, f30618h);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m32969c(Object obj, InterfaceC6794e interfaceC6794e) {
        throw new C6791b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC6790a m32975i() {
        return new a();
    }

    /* JADX INFO: renamed from: j */
    public C6964d m32976j(InterfaceC6910a interfaceC6910a) {
        interfaceC6910a.mo1885a(this);
        return this;
    }

    /* JADX INFO: renamed from: k */
    public C6964d m32977k(boolean z8) {
        this.f30622d = z8;
        return this;
    }

    @Override // p387p5.InterfaceC6911b
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public C6964d mo32807a(Class cls, InterfaceC6793d interfaceC6793d) {
        this.f30619a.put(cls, interfaceC6793d);
        this.f30620b.remove(cls);
        return this;
    }

    /* JADX INFO: renamed from: m */
    public C6964d m32979m(Class cls, InterfaceC6795f interfaceC6795f) {
        this.f30620b.put(cls, interfaceC6795f);
        this.f30619a.remove(cls);
        return this;
    }
}
