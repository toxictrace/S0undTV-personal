package androidx.lifecycle;

import p160R6.C2280l;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.lifecycle.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3810g implements InterfaceC3818o {

    /* JADX INFO: renamed from: n */
    private final InterfaceC3809f f17278n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC3818o f17279o;

    /* JADX INFO: renamed from: androidx.lifecycle.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17280a;

        static {
            int[] iArr = new int[AbstractC3816m.a.values().length];
            try {
                iArr[AbstractC3816m.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC3816m.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC3816m.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC3816m.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractC3816m.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AbstractC3816m.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AbstractC3816m.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f17280a = iArr;
        }
    }

    public C3810g(InterfaceC3809f interfaceC3809f, InterfaceC3818o interfaceC3818o) {
        AbstractC6232n.m31003e(interfaceC3809f, "defaultLifecycleObserver");
        this.f17278n = interfaceC3809f;
        this.f17279o = interfaceC3818o;
    }

    @Override // androidx.lifecycle.InterfaceC3818o
    /* JADX INFO: renamed from: c */
    public void mo13172c(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar) {
        AbstractC6232n.m31003e(interfaceC3820q, "source");
        AbstractC6232n.m31003e(aVar, "event");
        switch (a.f17280a[aVar.ordinal()]) {
            case 1:
                this.f17278n.mo16827b(interfaceC3820q);
                break;
            case 2:
                this.f17278n.onStart(interfaceC3820q);
                break;
            case 3:
                this.f17278n.mo16826a(interfaceC3820q);
                break;
            case 4:
                this.f17278n.mo16828k(interfaceC3820q);
                break;
            case 5:
                this.f17278n.onStop(interfaceC3820q);
                break;
            case 6:
                this.f17278n.onDestroy(interfaceC3820q);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
            default:
                throw new C2280l();
        }
        InterfaceC3818o interfaceC3818o = this.f17279o;
        if (interfaceC3818o != null) {
            interfaceC3818o.mo13172c(interfaceC3820q, aVar);
        }
    }
}
