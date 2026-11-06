package androidx.lifecycle;

import p160R6.C2280l;
import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.lifecycle.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3816m {

    /* JADX INFO: renamed from: a */
    private C3803b f17292a = new C3803b(null);

    /* JADX INFO: renamed from: androidx.lifecycle.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        ON_CREATE,
        ON_START,
        ON_RESUME,
        ON_PAUSE,
        ON_STOP,
        ON_DESTROY,
        ON_ANY;

        private static final /* synthetic */ InterfaceC2980a $ENTRIES = AbstractC2981b.m13799a(m19020b());
        public static final C8096a Companion = new C8096a(null);

        /* JADX INFO: renamed from: androidx.lifecycle.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8096a {

            /* JADX INFO: renamed from: androidx.lifecycle.m$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            public static final /* synthetic */ class C8097a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f17293a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.CREATED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.STARTED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.RESUMED.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.DESTROYED.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[b.INITIALIZED.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    f17293a = iArr;
                }
            }

            public /* synthetic */ C8096a(AbstractC6226h abstractC6226h) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final a m19022a(b bVar) {
                AbstractC6232n.m31003e(bVar, "state");
                int i8 = C8097a.f17293a[bVar.ordinal()];
                if (i8 == 1) {
                    return a.ON_DESTROY;
                }
                if (i8 == 2) {
                    return a.ON_STOP;
                }
                if (i8 != 3) {
                    return null;
                }
                return a.ON_PAUSE;
            }

            /* JADX INFO: renamed from: b */
            public final a m19023b(b bVar) {
                AbstractC6232n.m31003e(bVar, "state");
                int i8 = C8097a.f17293a[bVar.ordinal()];
                if (i8 == 1) {
                    return a.ON_START;
                }
                if (i8 == 2) {
                    return a.ON_RESUME;
                }
                if (i8 != 5) {
                    return null;
                }
                return a.ON_CREATE;
            }

            private C8096a() {
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.m$a$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final /* synthetic */ class b {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f17294a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.ON_STOP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.ON_START.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[a.ON_PAUSE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[a.ON_RESUME.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[a.ON_DESTROY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[a.ON_ANY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f17294a = iArr;
            }
        }

        /* JADX INFO: renamed from: f */
        public final b m19021f() {
            switch (b.f17294a[ordinal()]) {
                case 1:
                case 2:
                    return b.CREATED;
                case 3:
                case 4:
                    return b.STARTED;
                case 5:
                    return b.RESUMED;
                case 6:
                    return b.DESTROYED;
                case 7:
                    throw new IllegalArgumentException(this + " has no target state");
                default:
                    throw new C2280l();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum b {
        DESTROYED,
        INITIALIZED,
        CREATED,
        STARTED,
        RESUMED;


        /* JADX INFO: renamed from: t */
        private static final /* synthetic */ InterfaceC2980a f17301t = AbstractC2981b.m13799a(m19024b());

        /* JADX INFO: renamed from: f */
        public final boolean m19025f(b bVar) {
            AbstractC6232n.m31003e(bVar, "state");
            return compareTo(bVar) >= 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo19017a(InterfaceC3819p interfaceC3819p);

    /* JADX INFO: renamed from: b */
    public abstract b mo19018b();

    /* JADX INFO: renamed from: c */
    public abstract void mo19019c(InterfaceC3819p interfaceC3819p);
}
