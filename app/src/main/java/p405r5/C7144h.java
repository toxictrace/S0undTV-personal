package p405r5;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import p377o5.C6791b;
import p377o5.InterfaceC6793d;
import p377o5.InterfaceC6794e;
import p387p5.InterfaceC6910a;
import p387p5.InterfaceC6911b;

/* JADX INFO: renamed from: r5.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7144h {

    /* JADX INFO: renamed from: a */
    private final Map f31122a;

    /* JADX INFO: renamed from: b */
    private final Map f31123b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC6793d f31124c;

    /* JADX INFO: renamed from: r5.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC6911b {

        /* JADX INFO: renamed from: d */
        private static final InterfaceC6793d f31125d = new InterfaceC6793d() { // from class: r5.g
            @Override // p377o5.InterfaceC6793d
            /* JADX INFO: renamed from: a */
            public final void mo1886a(Object obj, Object obj2) {
                C7144h.a.m33671b(obj, (InterfaceC6794e) obj2);
            }
        };

        /* JADX INFO: renamed from: a */
        private final Map f31126a = new HashMap();

        /* JADX INFO: renamed from: b */
        private final Map f31127b = new HashMap();

        /* JADX INFO: renamed from: c */
        private InterfaceC6793d f31128c = f31125d;

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m33671b(Object obj, InterfaceC6794e interfaceC6794e) {
            throw new C6791b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        /* JADX INFO: renamed from: c */
        public C7144h m33672c() {
            return new C7144h(new HashMap(this.f31126a), new HashMap(this.f31127b), this.f31128c);
        }

        /* JADX INFO: renamed from: d */
        public a m33673d(InterfaceC6910a interfaceC6910a) {
            interfaceC6910a.mo1885a(this);
            return this;
        }

        @Override // p387p5.InterfaceC6911b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a mo32807a(Class cls, InterfaceC6793d interfaceC6793d) {
            this.f31126a.put(cls, interfaceC6793d);
            this.f31127b.remove(cls);
            return this;
        }
    }

    C7144h(Map map, Map map2, InterfaceC6793d interfaceC6793d) {
        this.f31122a = map;
        this.f31123b = map2;
        this.f31124c = interfaceC6793d;
    }

    /* JADX INFO: renamed from: a */
    public static a m33668a() {
        return new a();
    }

    /* JADX INFO: renamed from: b */
    public void m33669b(Object obj, OutputStream outputStream) {
        new C7142f(outputStream, this.f31122a, this.f31123b, this.f31124c).m33667t(obj);
    }

    /* JADX INFO: renamed from: c */
    public byte[] m33670c(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m33669b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
