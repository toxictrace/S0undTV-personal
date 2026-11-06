package p257c0;

import androidx.datastore.preferences.protobuf.AbstractC3514a;
import androidx.datastore.preferences.protobuf.AbstractC3545t;
import androidx.datastore.preferences.protobuf.AbstractC3546u;
import androidx.datastore.preferences.protobuf.InterfaceC3499K;
import androidx.datastore.preferences.protobuf.InterfaceC3506S;
import java.util.List;

/* JADX INFO: renamed from: c0.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4322g extends AbstractC3545t implements InterfaceC3499K {
    private static final C4322g DEFAULT_INSTANCE;
    private static volatile InterfaceC3506S PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private AbstractC3546u.b strings_ = AbstractC3545t.m16763t();

    /* JADX INFO: renamed from: c0.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC3545t.a implements InterfaceC3499K {
        /* synthetic */ a(AbstractC4320e abstractC4320e) {
            this();
        }

        /* JADX INFO: renamed from: u */
        public a m22669u(Iterable iterable) {
            m16791o();
            ((C4322g) this.f15403o).m22664Q(iterable);
            return this;
        }

        private a() {
            super(C4322g.DEFAULT_INSTANCE);
        }
    }

    static {
        C4322g c4322g = new C4322g();
        DEFAULT_INSTANCE = c4322g;
        AbstractC3545t.m16760L(C4322g.class, c4322g);
    }

    private C4322g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public void m22664Q(Iterable iterable) {
        m22665R();
        AbstractC3514a.m16192e(iterable, this.strings_);
    }

    /* JADX INFO: renamed from: R */
    private void m22665R() {
        AbstractC3546u.b bVar = this.strings_;
        if (bVar.mo16283t()) {
            return;
        }
        this.strings_ = AbstractC3545t.m16756F(bVar);
    }

    /* JADX INFO: renamed from: S */
    public static C4322g m22666S() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: U */
    public static a m22667U() {
        return (a) DEFAULT_INSTANCE.m16778o();
    }

    /* JADX INFO: renamed from: T */
    public List m22668T() {
        return this.strings_;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3545t
    /* JADX INFO: renamed from: s */
    protected final Object mo16781s(AbstractC3545t.d dVar, Object obj, Object obj2) {
        InterfaceC3506S bVar;
        AbstractC4320e abstractC4320e = null;
        switch (AbstractC4320e.f20178a[dVar.ordinal()]) {
            case 1:
                return new C4322g();
            case 2:
                return new a(abstractC4320e);
            case 3:
                return AbstractC3545t.m16757H(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3506S interfaceC3506S = PARSER;
                if (interfaceC3506S != null) {
                    return interfaceC3506S;
                }
                synchronized (C4322g.class) {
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
