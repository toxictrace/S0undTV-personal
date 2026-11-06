package androidx.work;

import android.os.Build;
import java.util.concurrent.Executor;
import p126O.InterfaceC1763a;
import p205W6.InterfaceC2721i;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6313S;
import p320i2.AbstractC6321c;
import p320i2.AbstractC6332n;
import p320i2.C6305J;
import p320i2.C6325g;
import p320i2.C6342x;
import p320i2.InterfaceC6304I;
import p320i2.InterfaceC6306K;
import p320i2.InterfaceC6320b;
import p329j2.C6442e;
import p398q7.AbstractC7073u0;
import p398q7.C7040f0;

/* JADX INFO: renamed from: androidx.work.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4192a {

    /* JADX INFO: renamed from: u */
    public static final b f19641u = new b(null);

    /* JADX INFO: renamed from: a */
    private final Executor f19642a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2721i f19643b;

    /* JADX INFO: renamed from: c */
    private final Executor f19644c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC6320b f19645d;

    /* JADX INFO: renamed from: e */
    private final AbstractC6313S f19646e;

    /* JADX INFO: renamed from: f */
    private final AbstractC6332n f19647f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC6304I f19648g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC1763a f19649h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC1763a f19650i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC1763a f19651j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC1763a f19652k;

    /* JADX INFO: renamed from: l */
    private final String f19653l;

    /* JADX INFO: renamed from: m */
    private final int f19654m;

    /* JADX INFO: renamed from: n */
    private final int f19655n;

    /* JADX INFO: renamed from: o */
    private final int f19656o;

    /* JADX INFO: renamed from: p */
    private final int f19657p;

    /* JADX INFO: renamed from: q */
    private final int f19658q;

    /* JADX INFO: renamed from: r */
    private final boolean f19659r;

    /* JADX INFO: renamed from: s */
    private final boolean f19660s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC6306K f19661t;

    /* JADX INFO: renamed from: androidx.work.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private Executor f19662a;

        /* JADX INFO: renamed from: b */
        private InterfaceC2721i f19663b;

        /* JADX INFO: renamed from: c */
        private AbstractC6313S f19664c;

        /* JADX INFO: renamed from: d */
        private AbstractC6332n f19665d;

        /* JADX INFO: renamed from: e */
        private Executor f19666e;

        /* JADX INFO: renamed from: f */
        private InterfaceC6320b f19667f;

        /* JADX INFO: renamed from: g */
        private InterfaceC6304I f19668g;

        /* JADX INFO: renamed from: h */
        private InterfaceC1763a f19669h;

        /* JADX INFO: renamed from: i */
        private InterfaceC1763a f19670i;

        /* JADX INFO: renamed from: j */
        private InterfaceC1763a f19671j;

        /* JADX INFO: renamed from: k */
        private InterfaceC1763a f19672k;

        /* JADX INFO: renamed from: l */
        private String f19673l;

        /* JADX INFO: renamed from: n */
        private int f19675n;

        /* JADX INFO: renamed from: s */
        private InterfaceC6306K f19680s;

        /* JADX INFO: renamed from: m */
        private int f19674m = 4;

        /* JADX INFO: renamed from: o */
        private int f19676o = Integer.MAX_VALUE;

        /* JADX INFO: renamed from: p */
        private int f19677p = 20;

        /* JADX INFO: renamed from: q */
        private int f19678q = 8;

        /* JADX INFO: renamed from: r */
        private boolean f19679r = true;

        /* JADX INFO: renamed from: a */
        public final C4192a m22026a() {
            return new C4192a(this);
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC6320b m22027b() {
            return this.f19667f;
        }

        /* JADX INFO: renamed from: c */
        public final int m22028c() {
            return this.f19678q;
        }

        /* JADX INFO: renamed from: d */
        public final String m22029d() {
            return this.f19673l;
        }

        /* JADX INFO: renamed from: e */
        public final Executor m22030e() {
            return this.f19662a;
        }

        /* JADX INFO: renamed from: f */
        public final InterfaceC1763a m22031f() {
            return this.f19669h;
        }

        /* JADX INFO: renamed from: g */
        public final AbstractC6332n m22032g() {
            return this.f19665d;
        }

        /* JADX INFO: renamed from: h */
        public final int m22033h() {
            return this.f19674m;
        }

        /* JADX INFO: renamed from: i */
        public final boolean m22034i() {
            return this.f19679r;
        }

        /* JADX INFO: renamed from: j */
        public final int m22035j() {
            return this.f19676o;
        }

        /* JADX INFO: renamed from: k */
        public final int m22036k() {
            return this.f19677p;
        }

        /* JADX INFO: renamed from: l */
        public final int m22037l() {
            return this.f19675n;
        }

        /* JADX INFO: renamed from: m */
        public final InterfaceC6304I m22038m() {
            return this.f19668g;
        }

        /* JADX INFO: renamed from: n */
        public final InterfaceC1763a m22039n() {
            return this.f19670i;
        }

        /* JADX INFO: renamed from: o */
        public final Executor m22040o() {
            return this.f19666e;
        }

        /* JADX INFO: renamed from: p */
        public final InterfaceC6306K m22041p() {
            return this.f19680s;
        }

        /* JADX INFO: renamed from: q */
        public final InterfaceC2721i m22042q() {
            return this.f19663b;
        }

        /* JADX INFO: renamed from: r */
        public final InterfaceC1763a m22043r() {
            return this.f19672k;
        }

        /* JADX INFO: renamed from: s */
        public final AbstractC6313S m22044s() {
            return this.f19664c;
        }

        /* JADX INFO: renamed from: t */
        public final InterfaceC1763a m22045t() {
            return this.f19671j;
        }
    }

    /* JADX INFO: renamed from: androidx.work.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        private b() {
        }
    }

    public C4192a(a aVar) {
        AbstractC6232n.m31003e(aVar, "builder");
        InterfaceC2721i interfaceC2721iM22042q = aVar.m22042q();
        Executor executorM22030e = aVar.m22030e();
        if (executorM22030e == null) {
            executorM22030e = interfaceC2721iM22042q != null ? AbstractC6321c.m31275d(interfaceC2721iM22042q) : null;
            if (executorM22030e == null) {
                executorM22030e = AbstractC6321c.m31276e(false);
            }
        }
        this.f19642a = executorM22030e;
        if (interfaceC2721iM22042q == null) {
            interfaceC2721iM22042q = aVar.m22030e() != null ? AbstractC7073u0.m33390b(executorM22030e) : C7040f0.m33277a();
        }
        this.f19643b = interfaceC2721iM22042q;
        this.f19659r = aVar.m22040o() == null;
        Executor executorM22040o = aVar.m22040o();
        this.f19644c = executorM22040o == null ? AbstractC6321c.m31276e(true) : executorM22040o;
        InterfaceC6320b interfaceC6320bM22027b = aVar.m22027b();
        this.f19645d = interfaceC6320bM22027b == null ? new C6305J() : interfaceC6320bM22027b;
        AbstractC6313S abstractC6313SM22044s = aVar.m22044s();
        this.f19646e = abstractC6313SM22044s == null ? C6325g.f28139a : abstractC6313SM22044s;
        AbstractC6332n abstractC6332nM22032g = aVar.m22032g();
        this.f19647f = abstractC6332nM22032g == null ? C6342x.f28182a : abstractC6332nM22032g;
        InterfaceC6304I interfaceC6304IM22038m = aVar.m22038m();
        this.f19648g = interfaceC6304IM22038m == null ? new C6442e() : interfaceC6304IM22038m;
        this.f19654m = aVar.m22033h();
        this.f19655n = aVar.m22037l();
        this.f19656o = aVar.m22035j();
        this.f19658q = Build.VERSION.SDK_INT == 23 ? aVar.m22036k() / 2 : aVar.m22036k();
        this.f19649h = aVar.m22031f();
        this.f19650i = aVar.m22039n();
        this.f19651j = aVar.m22045t();
        this.f19652k = aVar.m22043r();
        this.f19653l = aVar.m22029d();
        this.f19657p = aVar.m22028c();
        this.f19660s = aVar.m22034i();
        InterfaceC6306K interfaceC6306KM22041p = aVar.m22041p();
        this.f19661t = interfaceC6306KM22041p == null ? AbstractC6321c.m31277f() : interfaceC6306KM22041p;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC6320b m22007a() {
        return this.f19645d;
    }

    /* JADX INFO: renamed from: b */
    public final int m22008b() {
        return this.f19657p;
    }

    /* JADX INFO: renamed from: c */
    public final String m22009c() {
        return this.f19653l;
    }

    /* JADX INFO: renamed from: d */
    public final Executor m22010d() {
        return this.f19642a;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC1763a m22011e() {
        return this.f19649h;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC6332n m22012f() {
        return this.f19647f;
    }

    /* JADX INFO: renamed from: g */
    public final int m22013g() {
        return this.f19656o;
    }

    /* JADX INFO: renamed from: h */
    public final int m22014h() {
        return this.f19658q;
    }

    /* JADX INFO: renamed from: i */
    public final int m22015i() {
        return this.f19655n;
    }

    /* JADX INFO: renamed from: j */
    public final int m22016j() {
        return this.f19654m;
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceC6304I m22017k() {
        return this.f19648g;
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC1763a m22018l() {
        return this.f19650i;
    }

    /* JADX INFO: renamed from: m */
    public final Executor m22019m() {
        return this.f19644c;
    }

    /* JADX INFO: renamed from: n */
    public final InterfaceC6306K m22020n() {
        return this.f19661t;
    }

    /* JADX INFO: renamed from: o */
    public final InterfaceC2721i m22021o() {
        return this.f19643b;
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC1763a m22022p() {
        return this.f19652k;
    }

    /* JADX INFO: renamed from: q */
    public final AbstractC6313S m22023q() {
        return this.f19646e;
    }

    /* JADX INFO: renamed from: r */
    public final InterfaceC1763a m22024r() {
        return this.f19651j;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m22025s() {
        return this.f19660s;
    }
}
