package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import p285e7.AbstractC6023a;
import p305g7.AbstractC6215C;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p361m7.InterfaceC6677b;
import p379o7.AbstractC6804a;
import p445w0.AbstractC7657a;
import p454x0.C7752c;
import p454x0.C7755f;

/* JADX INFO: renamed from: androidx.lifecycle.V */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3796V {

    /* JADX INFO: renamed from: b */
    public static final b f17257b = new b(null);

    /* JADX INFO: renamed from: c */
    public static final AbstractC7657a.c f17258c;

    /* JADX INFO: renamed from: a */
    private final C7755f f17259a;

    /* JADX INFO: renamed from: androidx.lifecycle.V$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ C3796V m18967b(b bVar, InterfaceC3799Y interfaceC3799Y, c cVar, AbstractC7657a abstractC7657a, int i8, Object obj) {
            if ((i8 & 2) != 0) {
                cVar = AbstractC3800Z.m18980b(interfaceC3799Y);
            }
            if ((i8 & 4) != 0) {
                abstractC7657a = AbstractC3800Z.m18979a(interfaceC3799Y);
            }
            return bVar.m18968a(interfaceC3799Y, cVar, abstractC7657a);
        }

        /* JADX INFO: renamed from: a */
        public final C3796V m18968a(InterfaceC3799Y interfaceC3799Y, c cVar, AbstractC7657a abstractC7657a) {
            AbstractC6232n.m31003e(interfaceC3799Y, "owner");
            AbstractC6232n.m31003e(cVar, "factory");
            AbstractC6232n.m31003e(abstractC7657a, "extras");
            return new C3796V(interfaceC3799Y.mo14806k(), cVar, abstractC7657a);
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.V$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: a */
        AbstractC3795U mo17463a(Class cls);

        /* JADX INFO: renamed from: b */
        AbstractC3795U mo17464b(Class cls, AbstractC7657a abstractC7657a);

        /* JADX INFO: renamed from: c */
        AbstractC3795U mo17465c(InterfaceC6677b interfaceC6677b, AbstractC7657a abstractC7657a);
    }

    /* JADX INFO: renamed from: androidx.lifecycle.V$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class d implements c {

        /* JADX INFO: renamed from: b */
        private static d f17265b;

        /* JADX INFO: renamed from: a */
        public static final a f17264a = new a(null);

        /* JADX INFO: renamed from: c */
        public static final AbstractC7657a.c f17266c = C3796V.f17258c;

        /* JADX INFO: renamed from: androidx.lifecycle.V$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {
            public /* synthetic */ a(AbstractC6226h abstractC6226h) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final d m18971a() {
                if (d.f17265b == null) {
                    d.f17265b = new d();
                }
                d dVar = d.f17265b;
                AbstractC6232n.m31000b(dVar);
                return dVar;
            }

            private a() {
            }
        }

        @Override // androidx.lifecycle.C3796V.c
        /* JADX INFO: renamed from: a */
        public AbstractC3795U mo17463a(Class cls) {
            AbstractC6232n.m31003e(cls, "modelClass");
            return C7752c.f33550a.m35920a(cls);
        }

        @Override // androidx.lifecycle.C3796V.c
        /* JADX INFO: renamed from: b */
        public AbstractC3795U mo17464b(Class cls, AbstractC7657a abstractC7657a) {
            AbstractC6232n.m31003e(cls, "modelClass");
            AbstractC6232n.m31003e(abstractC7657a, "extras");
            return mo17463a(cls);
        }

        @Override // androidx.lifecycle.C3796V.c
        /* JADX INFO: renamed from: c */
        public AbstractC3795U mo17465c(InterfaceC6677b interfaceC6677b, AbstractC7657a abstractC7657a) {
            AbstractC6232n.m31003e(interfaceC6677b, "modelClass");
            AbstractC6232n.m31003e(abstractC7657a, "extras");
            return mo17464b(AbstractC6023a.m30409a(interfaceC6677b), abstractC7657a);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.V$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class e {
        /* JADX INFO: renamed from: d */
        public abstract void mo18944d(AbstractC3795U abstractC3795U);
    }

    /* JADX INFO: renamed from: androidx.lifecycle.V$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class f implements AbstractC7657a.c {
        public String toString() {
            String string = Integer.toString(hashCode(), AbstractC6804a.m32564a(16));
            AbstractC6232n.m31002d(string, "toString(...)");
            return "CreationExtras.Key@" + string + "<" + AbstractC6215C.m30953b(String.class).mo30987b() + ">";
        }
    }

    static {
        AbstractC7657a.a aVar = AbstractC7657a.f32930b;
        f17258c = new f();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3796V(C3798X c3798x, c cVar) {
        this(c3798x, cVar, null, 4, null);
        AbstractC6232n.m31003e(c3798x, "store");
        AbstractC6232n.m31003e(cVar, "factory");
    }

    /* JADX INFO: renamed from: a */
    public AbstractC3795U m18960a(Class cls) {
        AbstractC6232n.m31003e(cls, "modelClass");
        return m18962c(AbstractC6023a.m30411c(cls));
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC3795U m18961b(String str, InterfaceC6677b interfaceC6677b) {
        AbstractC6232n.m31003e(str, "key");
        AbstractC6232n.m31003e(interfaceC6677b, "modelClass");
        return this.f17259a.m35932d(interfaceC6677b, str);
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC3795U m18962c(InterfaceC6677b interfaceC6677b) {
        AbstractC6232n.m31003e(interfaceC6677b, "modelClass");
        return C7755f.m35931e(this.f17259a, interfaceC6677b, null, 2, null);
    }

    /* JADX INFO: renamed from: androidx.lifecycle.V$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a extends d {

        /* JADX INFO: renamed from: e */
        public static final C8095a f17260e = new C8095a(null);

        /* JADX INFO: renamed from: f */
        private static a f17261f;

        /* JADX INFO: renamed from: g */
        public static final AbstractC7657a.c f17262g;

        /* JADX INFO: renamed from: d */
        private final Application f17263d;

        /* JADX INFO: renamed from: androidx.lifecycle.V$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8095a {
            public /* synthetic */ C8095a(AbstractC6226h abstractC6226h) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final a m18966a(Application application) {
                AbstractC6232n.m31003e(application, "application");
                if (a.f17261f == null) {
                    a.f17261f = new a(application);
                }
                a aVar = a.f17261f;
                AbstractC6232n.m31000b(aVar);
                return aVar;
            }

            private C8095a() {
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.V$a$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class b implements AbstractC7657a.c {
            public String toString() {
                String string = Integer.toString(hashCode(), AbstractC6804a.m32564a(16));
                AbstractC6232n.m31002d(string, "toString(...)");
                return "CreationExtras.Key@" + string + "<" + AbstractC6215C.m30953b(Application.class).mo30987b() + ">";
            }
        }

        static {
            AbstractC7657a.a aVar = AbstractC7657a.f32930b;
            f17262g = new b();
        }

        private a(Application application, int i8) {
            this.f17263d = application;
        }

        /* JADX INFO: renamed from: h */
        private final AbstractC3795U m18965h(Class cls, Application application) {
            if (!AbstractC3801a.class.isAssignableFrom(cls)) {
                return super.mo17463a(cls);
            }
            try {
                AbstractC3795U abstractC3795U = (AbstractC3795U) cls.getConstructor(Application.class).newInstance(application);
                AbstractC6232n.m31000b(abstractC3795U);
                return abstractC3795U;
            } catch (IllegalAccessException e9) {
                throw new RuntimeException("Cannot create an instance of " + cls, e9);
            } catch (InstantiationException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (NoSuchMethodException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (InvocationTargetException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            }
        }

        @Override // androidx.lifecycle.C3796V.d, androidx.lifecycle.C3796V.c
        /* JADX INFO: renamed from: a */
        public AbstractC3795U mo17463a(Class cls) {
            AbstractC6232n.m31003e(cls, "modelClass");
            Application application = this.f17263d;
            if (application != null) {
                return m18965h(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @Override // androidx.lifecycle.C3796V.d, androidx.lifecycle.C3796V.c
        /* JADX INFO: renamed from: b */
        public AbstractC3795U mo17464b(Class cls, AbstractC7657a abstractC7657a) {
            AbstractC6232n.m31003e(cls, "modelClass");
            AbstractC6232n.m31003e(abstractC7657a, "extras");
            if (this.f17263d != null) {
                return mo17463a(cls);
            }
            Application application = (Application) abstractC7657a.mo35325a(f17262g);
            if (application != null) {
                return m18965h(cls, application);
            }
            if (AbstractC3801a.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return super.mo17463a(cls);
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Application application) {
            this(application, 0);
            AbstractC6232n.m31003e(application, "application");
        }
    }

    private C3796V(C7755f c7755f) {
        this.f17259a = c7755f;
    }

    public /* synthetic */ C3796V(C3798X c3798x, c cVar, AbstractC7657a abstractC7657a, int i8, AbstractC6226h abstractC6226h) {
        this(c3798x, cVar, (i8 & 4) != 0 ? AbstractC7657a.b.f32932c : abstractC7657a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3796V(C3798X c3798x, c cVar, AbstractC7657a abstractC7657a) {
        this(new C7755f(c3798x, cVar, abstractC7657a));
        AbstractC6232n.m31003e(c3798x, "store");
        AbstractC6232n.m31003e(cVar, "factory");
        AbstractC6232n.m31003e(abstractC7657a, "defaultCreationExtras");
    }
}
