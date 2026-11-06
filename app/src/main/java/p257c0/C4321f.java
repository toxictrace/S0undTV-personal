package p257c0;

import androidx.datastore.preferences.protobuf.AbstractC3535k0;
import androidx.datastore.preferences.protobuf.AbstractC3545t;
import androidx.datastore.preferences.protobuf.C3491C;
import androidx.datastore.preferences.protobuf.C3492D;
import androidx.datastore.preferences.protobuf.InterfaceC3499K;
import androidx.datastore.preferences.protobuf.InterfaceC3506S;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: c0.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4321f extends AbstractC3545t implements InterfaceC3499K {
    private static final C4321f DEFAULT_INSTANCE;
    private static volatile InterfaceC3506S PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private C3492D preferences_ = C3492D.m16028d();

    /* JADX INFO: renamed from: c0.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC3545t.a implements InterfaceC3499K {
        /* synthetic */ a(AbstractC4320e abstractC4320e) {
            this();
        }

        /* JADX INFO: renamed from: u */
        public a m22661u(String str, C4323h c4323h) {
            str.getClass();
            c4323h.getClass();
            m16791o();
            ((C4321f) this.f15403o).m22655Q().put(str, c4323h);
            return this;
        }

        private a() {
            super(C4321f.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: c0.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        static final C3491C f20179a = C3491C.m16021d(AbstractC3535k0.b.f15301x, "", AbstractC3535k0.b.f15303z, C4323h.m22679Z());
    }

    static {
        C4321f c4321f = new C4321f();
        DEFAULT_INSTANCE = c4321f;
        AbstractC3545t.m16760L(C4321f.class, c4321f);
    }

    private C4321f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public Map m22655Q() {
        return m22656S();
    }

    /* JADX INFO: renamed from: S */
    private C3492D m22656S() {
        if (!this.preferences_.m16032i()) {
            this.preferences_ = this.preferences_.m16035o();
        }
        return this.preferences_;
    }

    /* JADX INFO: renamed from: T */
    private C3492D m22657T() {
        return this.preferences_;
    }

    /* JADX INFO: renamed from: U */
    public static a m22658U() {
        return (a) DEFAULT_INSTANCE.m16778o();
    }

    /* JADX INFO: renamed from: V */
    public static C4321f m22659V(InputStream inputStream) {
        return (C4321f) AbstractC3545t.m16758J(DEFAULT_INSTANCE, inputStream);
    }

    /* JADX INFO: renamed from: R */
    public Map m22660R() {
        return Collections.unmodifiableMap(m22657T());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3545t
    /* JADX INFO: renamed from: s */
    protected final Object mo16781s(AbstractC3545t.d dVar, Object obj, Object obj2) {
        InterfaceC3506S bVar;
        AbstractC4320e abstractC4320e = null;
        switch (AbstractC4320e.f20178a[dVar.ordinal()]) {
            case 1:
                return new C4321f();
            case 2:
                return new a(abstractC4320e);
            case 3:
                return AbstractC3545t.m16757H(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", b.f20179a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3506S interfaceC3506S = PARSER;
                if (interfaceC3506S != null) {
                    return interfaceC3506S;
                }
                synchronized (C4321f.class) {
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
