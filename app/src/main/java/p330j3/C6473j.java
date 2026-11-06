package p330j3;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.C4421e;
import com.bumptech.glide.C4422f;
import com.bumptech.glide.EnumC4429j;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import p156R2.C2256i;
import p156R2.EnumC2248a;
import p156R2.InterfaceC2253f;
import p174T2.AbstractC2441l;
import p174T2.C2442m;
import p174T2.C2448s;
import p174T2.InterfaceC2453x;
import p260c3.AbstractC4337i;
import p339k3.InterfaceC6530i;
import p339k3.InterfaceC6531j;
import p348l3.InterfaceC6573c;
import p366n3.AbstractC6721g;
import p366n3.AbstractC6726l;
import p375o3.AbstractC6775b;
import p375o3.AbstractC6776c;

/* JADX INFO: renamed from: j3.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6473j implements InterfaceC6467d, InterfaceC6530i, InterfaceC6472i {

    /* JADX INFO: renamed from: E */
    private static final boolean f28573E = Log.isLoggable("GlideRequest", 2);

    /* JADX INFO: renamed from: A */
    private int f28574A;

    /* JADX INFO: renamed from: B */
    private int f28575B;

    /* JADX INFO: renamed from: C */
    private boolean f28576C;

    /* JADX INFO: renamed from: D */
    private RuntimeException f28577D;

    /* JADX INFO: renamed from: a */
    private int f28578a;

    /* JADX INFO: renamed from: b */
    private final String f28579b;

    /* JADX INFO: renamed from: c */
    private final AbstractC6776c f28580c;

    /* JADX INFO: renamed from: d */
    private final Object f28581d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC6470g f28582e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC6468e f28583f;

    /* JADX INFO: renamed from: g */
    private final Context f28584g;

    /* JADX INFO: renamed from: h */
    private final C4422f f28585h;

    /* JADX INFO: renamed from: i */
    private final Object f28586i;

    /* JADX INFO: renamed from: j */
    private final Class f28587j;

    /* JADX INFO: renamed from: k */
    private final AbstractC6464a f28588k;

    /* JADX INFO: renamed from: l */
    private final int f28589l;

    /* JADX INFO: renamed from: m */
    private final int f28590m;

    /* JADX INFO: renamed from: n */
    private final EnumC4429j f28591n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC6531j f28592o;

    /* JADX INFO: renamed from: p */
    private final List f28593p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC6573c f28594q;

    /* JADX INFO: renamed from: r */
    private final Executor f28595r;

    /* JADX INFO: renamed from: s */
    private InterfaceC2453x f28596s;

    /* JADX INFO: renamed from: t */
    private C2442m.d f28597t;

    /* JADX INFO: renamed from: u */
    private long f28598u;

    /* JADX INFO: renamed from: v */
    private volatile C2442m f28599v;

    /* JADX INFO: renamed from: w */
    private a f28600w;

    /* JADX INFO: renamed from: x */
    private Drawable f28601x;

    /* JADX INFO: renamed from: y */
    private Drawable f28602y;

    /* JADX INFO: renamed from: z */
    private Drawable f28603z;

    /* JADX INFO: renamed from: j3.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private C6473j(Context context, C4422f c4422f, Object obj, Object obj2, Class cls, AbstractC6464a abstractC6464a, int i8, int i9, EnumC4429j enumC4429j, InterfaceC6531j interfaceC6531j, InterfaceC6470g interfaceC6470g, List list, InterfaceC6468e interfaceC6468e, C2442m c2442m, InterfaceC6573c interfaceC6573c, Executor executor) {
        this.f28579b = f28573E ? String.valueOf(System.identityHashCode(this)) : null;
        this.f28580c = AbstractC6776c.m32473a();
        this.f28581d = obj;
        this.f28584g = context;
        this.f28585h = c4422f;
        this.f28586i = obj2;
        this.f28587j = cls;
        this.f28588k = abstractC6464a;
        this.f28589l = i8;
        this.f28590m = i9;
        this.f28591n = enumC4429j;
        this.f28592o = interfaceC6531j;
        this.f28582e = interfaceC6470g;
        this.f28593p = list;
        this.f28583f = interfaceC6468e;
        this.f28599v = c2442m;
        this.f28594q = interfaceC6573c;
        this.f28595r = executor;
        this.f28600w = a.PENDING;
        if (this.f28577D == null && c4422f.m23197g().m23201b(C4421e.d.class)) {
            this.f28577D = new RuntimeException("Glide request origin trace");
        }
    }

    /* JADX INFO: renamed from: A */
    private void m31741A(InterfaceC2453x interfaceC2453x, Object obj, EnumC2248a enumC2248a, boolean z8) {
        boolean zMo4208l;
        boolean zM31752s = m31752s();
        this.f28600w = a.COMPLETE;
        this.f28596s = interfaceC2453x;
        if (this.f28585h.m23198h() <= 3) {
            Log.d("Glide", "Finished loading " + obj.getClass().getSimpleName() + " from " + enumC2248a + " for " + this.f28586i + " with size [" + this.f28574A + "x" + this.f28575B + "] in " + AbstractC6721g.m32285a(this.f28598u) + " ms");
        }
        m31757x();
        boolean z9 = true;
        this.f28576C = true;
        try {
            List list = this.f28593p;
            if (list != null) {
                Iterator it = list.iterator();
                zMo4208l = false;
                while (it.hasNext()) {
                    Object obj2 = obj;
                    EnumC2248a enumC2248a2 = enumC2248a;
                    zMo4208l |= ((InterfaceC6470g) it.next()).mo4208l(obj2, this.f28586i, this.f28592o, enumC2248a2, zM31752s);
                    obj = obj2;
                    enumC2248a = enumC2248a2;
                }
            } else {
                zMo4208l = false;
            }
            Object obj3 = obj;
            EnumC2248a enumC2248a3 = enumC2248a;
            InterfaceC6470g interfaceC6470g = this.f28582e;
            if (interfaceC6470g == null || !interfaceC6470g.mo4208l(obj3, this.f28586i, this.f28592o, enumC2248a3, zM31752s)) {
                z9 = false;
            }
            if (!(z9 | zMo4208l)) {
                this.f28592o.mo4256j(obj3, this.f28594q.mo32037a(enumC2248a3, zM31752s));
            }
            this.f28576C = false;
            AbstractC6775b.m32472f("GlideRequest", this.f28578a);
        } catch (Throwable th) {
            this.f28576C = false;
            throw th;
        }
    }

    /* JADX INFO: renamed from: B */
    private void m31742B() {
        if (m31745l()) {
            Drawable drawableM31750q = this.f28586i == null ? m31750q() : null;
            if (drawableM31750q == null) {
                drawableM31750q = m31749p();
            }
            if (drawableM31750q == null) {
                drawableM31750q = m31751r();
            }
            this.f28592o.mo23215h(drawableM31750q);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m31743j() {
        if (this.f28576C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    /* JADX INFO: renamed from: k */
    private boolean m31744k() {
        InterfaceC6468e interfaceC6468e = this.f28583f;
        return interfaceC6468e == null || interfaceC6468e.mo31719e(this);
    }

    /* JADX INFO: renamed from: l */
    private boolean m31745l() {
        InterfaceC6468e interfaceC6468e = this.f28583f;
        return interfaceC6468e == null || interfaceC6468e.mo31717c(this);
    }

    /* JADX INFO: renamed from: m */
    private boolean m31746m() {
        InterfaceC6468e interfaceC6468e = this.f28583f;
        return interfaceC6468e == null || interfaceC6468e.mo31721g(this);
    }

    /* JADX INFO: renamed from: n */
    private void m31747n() {
        m31743j();
        this.f28580c.mo32475c();
        this.f28592o.mo23214g(this);
        C2442m.d dVar = this.f28597t;
        if (dVar != null) {
            dVar.m11498a();
            this.f28597t = null;
        }
    }

    /* JADX INFO: renamed from: o */
    private void m31748o(Object obj) {
        List<InterfaceC6470g> list = this.f28593p;
        if (list == null) {
            return;
        }
        for (InterfaceC6470g interfaceC6470g : list) {
        }
    }

    /* JADX INFO: renamed from: p */
    private Drawable m31749p() {
        if (this.f28601x == null) {
            Drawable drawableM31702p = this.f28588k.m31702p();
            this.f28601x = drawableM31702p;
            if (drawableM31702p == null && this.f28588k.m31700o() > 0) {
                this.f28601x = m31753t(this.f28588k.m31700o());
            }
        }
        return this.f28601x;
    }

    /* JADX INFO: renamed from: q */
    private Drawable m31750q() {
        if (this.f28603z == null) {
            Drawable drawableM31703q = this.f28588k.m31703q();
            this.f28603z = drawableM31703q;
            if (drawableM31703q == null && this.f28588k.m31704s() > 0) {
                this.f28603z = m31753t(this.f28588k.m31704s());
            }
        }
        return this.f28603z;
    }

    /* JADX INFO: renamed from: r */
    private Drawable m31751r() {
        if (this.f28602y == null) {
            Drawable drawableM31709y = this.f28588k.m31709y();
            this.f28602y = drawableM31709y;
            if (drawableM31709y == null && this.f28588k.m31710z() > 0) {
                this.f28602y = m31753t(this.f28588k.m31710z());
            }
        }
        return this.f28602y;
    }

    /* JADX INFO: renamed from: s */
    private boolean m31752s() {
        InterfaceC6468e interfaceC6468e = this.f28583f;
        return interfaceC6468e == null || !interfaceC6468e.getRoot().mo31715a();
    }

    /* JADX INFO: renamed from: t */
    private Drawable m31753t(int i8) {
        return AbstractC4337i.m22756a(this.f28584g, i8, this.f28588k.m31682E() != null ? this.f28588k.m31682E() : this.f28584g.getTheme());
    }

    /* JADX INFO: renamed from: u */
    private void m31754u(String str) {
        Log.v("GlideRequest", str + " this: " + this.f28579b);
    }

    /* JADX INFO: renamed from: v */
    private static int m31755v(int i8, float f9) {
        return i8 == Integer.MIN_VALUE ? i8 : Math.round(f9 * i8);
    }

    /* JADX INFO: renamed from: w */
    private void m31756w() {
        InterfaceC6468e interfaceC6468e = this.f28583f;
        if (interfaceC6468e != null) {
            interfaceC6468e.mo31716b(this);
        }
    }

    /* JADX INFO: renamed from: x */
    private void m31757x() {
        InterfaceC6468e interfaceC6468e = this.f28583f;
        if (interfaceC6468e != null) {
            interfaceC6468e.mo31724j(this);
        }
    }

    /* JADX INFO: renamed from: y */
    public static C6473j m31758y(Context context, C4422f c4422f, Object obj, Object obj2, Class cls, AbstractC6464a abstractC6464a, int i8, int i9, EnumC4429j enumC4429j, InterfaceC6531j interfaceC6531j, InterfaceC6470g interfaceC6470g, List list, InterfaceC6468e interfaceC6468e, C2442m c2442m, InterfaceC6573c interfaceC6573c, Executor executor) {
        return new C6473j(context, c4422f, obj, obj2, cls, abstractC6464a, i8, i9, enumC4429j, interfaceC6531j, interfaceC6470g, list, interfaceC6468e, c2442m, interfaceC6573c, executor);
    }

    /* JADX INFO: renamed from: z */
    private void m31759z(C2448s c2448s, int i8) {
        boolean zMo4209m;
        this.f28580c.mo32475c();
        synchronized (this.f28581d) {
            try {
                c2448s.m11535k(this.f28577D);
                int iM23198h = this.f28585h.m23198h();
                if (iM23198h <= i8) {
                    Log.w("Glide", "Load failed for [" + this.f28586i + "] with dimensions [" + this.f28574A + "x" + this.f28575B + "]", c2448s);
                    if (iM23198h <= 4) {
                        c2448s.m11532g("Glide");
                    }
                }
                this.f28597t = null;
                this.f28600w = a.FAILED;
                m31756w();
                boolean z8 = true;
                this.f28576C = true;
                try {
                    List list = this.f28593p;
                    if (list != null) {
                        Iterator it = list.iterator();
                        zMo4209m = false;
                        while (it.hasNext()) {
                            zMo4209m |= ((InterfaceC6470g) it.next()).mo4209m(c2448s, this.f28586i, this.f28592o, m31752s());
                        }
                    } else {
                        zMo4209m = false;
                    }
                    InterfaceC6470g interfaceC6470g = this.f28582e;
                    if (interfaceC6470g == null || !interfaceC6470g.mo4209m(c2448s, this.f28586i, this.f28592o, m31752s())) {
                        z8 = false;
                    }
                    if (!(zMo4209m | z8)) {
                        m31742B();
                    }
                    this.f28576C = false;
                    AbstractC6775b.m32472f("GlideRequest", this.f28578a);
                } catch (Throwable th) {
                    this.f28576C = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p330j3.InterfaceC6467d
    /* JADX INFO: renamed from: a */
    public boolean mo31715a() {
        boolean z8;
        synchronized (this.f28581d) {
            z8 = this.f28600w == a.COMPLETE;
        }
        return z8;
    }

    @Override // p330j3.InterfaceC6472i
    /* JADX INFO: renamed from: b */
    public void mo31738b(InterfaceC2453x interfaceC2453x, EnumC2248a enumC2248a, boolean z8) {
        this.f28580c.mo32475c();
        InterfaceC2453x interfaceC2453x2 = null;
        try {
            synchronized (this.f28581d) {
                try {
                    this.f28597t = null;
                    if (interfaceC2453x == null) {
                        mo31739c(new C2448s("Expected to receive a Resource<R> with an object of " + this.f28587j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = interfaceC2453x.get();
                    try {
                        if (obj == null || !this.f28587j.isAssignableFrom(obj.getClass())) {
                            this.f28596s = null;
                            StringBuilder sb = new StringBuilder();
                            sb.append("Expected to receive an object of ");
                            sb.append(this.f28587j);
                            sb.append(" but instead got ");
                            sb.append(obj != null ? obj.getClass() : "");
                            sb.append("{");
                            sb.append(obj);
                            sb.append("} inside Resource{");
                            sb.append(interfaceC2453x);
                            sb.append("}.");
                            sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            mo31739c(new C2448s(sb.toString()));
                        } else if (m31746m()) {
                            m31741A(interfaceC2453x, obj, enumC2248a, z8);
                            return;
                        } else {
                            this.f28596s = null;
                            this.f28600w = a.COMPLETE;
                            AbstractC6775b.m32472f("GlideRequest", this.f28578a);
                        }
                        this.f28599v.m11492l(interfaceC2453x);
                    } catch (Throwable th) {
                        interfaceC2453x2 = interfaceC2453x;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (interfaceC2453x2 != null) {
                this.f28599v.m11492l(interfaceC2453x2);
            }
            throw th3;
        }
    }

    @Override // p330j3.InterfaceC6472i
    /* JADX INFO: renamed from: c */
    public void mo31739c(C2448s c2448s) {
        m31759z(c2448s, 5);
    }

    @Override // p330j3.InterfaceC6467d
    public void clear() {
        synchronized (this.f28581d) {
            try {
                m31743j();
                this.f28580c.mo32475c();
                a aVar = this.f28600w;
                a aVar2 = a.CLEARED;
                if (aVar == aVar2) {
                    return;
                }
                m31747n();
                InterfaceC2453x interfaceC2453x = this.f28596s;
                if (interfaceC2453x != null) {
                    this.f28596s = null;
                } else {
                    interfaceC2453x = null;
                }
                if (m31744k()) {
                    this.f28592o.mo4257n(m31751r());
                }
                AbstractC6775b.m32472f("GlideRequest", this.f28578a);
                this.f28600w = aVar2;
                if (interfaceC2453x != null) {
                    this.f28599v.m11492l(interfaceC2453x);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p330j3.InterfaceC6467d
    /* JADX INFO: renamed from: d */
    public boolean mo31718d(InterfaceC6467d interfaceC6467d) {
        int i8;
        int i9;
        Object obj;
        Class cls;
        AbstractC6464a abstractC6464a;
        EnumC4429j enumC4429j;
        int size;
        int i10;
        int i11;
        Object obj2;
        Class cls2;
        AbstractC6464a abstractC6464a2;
        EnumC4429j enumC4429j2;
        int size2;
        if (!(interfaceC6467d instanceof C6473j)) {
            return false;
        }
        synchronized (this.f28581d) {
            try {
                i8 = this.f28589l;
                i9 = this.f28590m;
                obj = this.f28586i;
                cls = this.f28587j;
                abstractC6464a = this.f28588k;
                enumC4429j = this.f28591n;
                List list = this.f28593p;
                size = list != null ? list.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        C6473j c6473j = (C6473j) interfaceC6467d;
        synchronized (c6473j.f28581d) {
            try {
                i10 = c6473j.f28589l;
                i11 = c6473j.f28590m;
                obj2 = c6473j.f28586i;
                cls2 = c6473j.f28587j;
                abstractC6464a2 = c6473j.f28588k;
                enumC4429j2 = c6473j.f28591n;
                List list2 = c6473j.f28593p;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i8 == i10 && i9 == i11 && AbstractC6726l.m32307d(obj, obj2) && cls.equals(cls2) && AbstractC6726l.m32306c(abstractC6464a, abstractC6464a2) && enumC4429j == enumC4429j2 && size == size2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p339k3.InterfaceC6530i
    /* JADX INFO: renamed from: e */
    public void mo31760e(int i8, int i9) throws Throwable {
        Object obj;
        C6473j c6473j = this;
        c6473j.f28580c.mo32475c();
        Object obj2 = c6473j.f28581d;
        synchronized (obj2) {
            try {
                try {
                    boolean z8 = f28573E;
                    if (z8) {
                        c6473j.m31754u("Got onSizeReady in " + AbstractC6721g.m32285a(c6473j.f28598u));
                    }
                    if (c6473j.f28600w == a.WAITING_FOR_SIZE) {
                        a aVar = a.RUNNING;
                        c6473j.f28600w = aVar;
                        float fM31681D = c6473j.f28588k.m31681D();
                        c6473j.f28574A = m31755v(i8, fM31681D);
                        c6473j.f28575B = m31755v(i9, fM31681D);
                        if (z8) {
                            c6473j.m31754u("finished setup for calling load in " + AbstractC6721g.m32285a(c6473j.f28598u));
                        }
                        try {
                            C2442m c2442m = c6473j.f28599v;
                            C4422f c4422f = c6473j.f28585h;
                            try {
                                Object obj3 = c6473j.f28586i;
                                InterfaceC2253f interfaceC2253fM31680C = c6473j.f28588k.m31680C();
                                try {
                                    int i10 = c6473j.f28574A;
                                    int i11 = c6473j.f28575B;
                                    Class clsM31679B = c6473j.f28588k.m31679B();
                                    Class cls = c6473j.f28587j;
                                    try {
                                        EnumC4429j enumC4429j = c6473j.f28591n;
                                        AbstractC2441l abstractC2441lM31697l = c6473j.f28588k.m31697l();
                                        Map mapM31683F = c6473j.f28588k.m31683F();
                                        boolean zM31692Q = c6473j.f28588k.m31692Q();
                                        boolean zM31690M = c6473j.f28588k.m31690M();
                                        C2256i c2256iM31706u = c6473j.f28588k.m31706u();
                                        boolean zM31688K = c6473j.f28588k.m31688K();
                                        boolean zM31685H = c6473j.f28588k.m31685H();
                                        boolean zM31684G = c6473j.f28588k.m31684G();
                                        boolean zM31705t = c6473j.f28588k.m31705t();
                                        Executor executor = c6473j.f28595r;
                                        Object obj4 = obj2;
                                        try {
                                            c6473j.f28597t = c2442m.m11491f(c4422f, obj3, interfaceC2253fM31680C, i10, i11, clsM31679B, cls, enumC4429j, abstractC2441lM31697l, mapM31683F, zM31692Q, zM31690M, c2256iM31706u, zM31688K, zM31685H, zM31684G, zM31705t, c6473j, executor);
                                            if (c6473j.f28600w != aVar) {
                                                c6473j.f28597t = null;
                                            }
                                            if (z8) {
                                                c6473j.m31754u("finished onSizeReady in " + AbstractC6721g.m32285a(c6473j.f28598u));
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            obj = obj4;
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj = obj2;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj = obj2;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                obj = obj2;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            obj = obj2;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    obj = obj2;
                }
            } catch (Throwable th7) {
                th = th7;
                obj = c6473j;
            }
        }
    }

    @Override // p330j3.InterfaceC6467d
    /* JADX INFO: renamed from: f */
    public boolean mo31720f() {
        boolean z8;
        synchronized (this.f28581d) {
            z8 = this.f28600w == a.CLEARED;
        }
        return z8;
    }

    @Override // p330j3.InterfaceC6472i
    /* JADX INFO: renamed from: g */
    public Object mo31740g() {
        this.f28580c.mo32475c();
        return this.f28581d;
    }

    @Override // p330j3.InterfaceC6467d
    /* JADX INFO: renamed from: h */
    public void mo31722h() {
        synchronized (this.f28581d) {
            try {
                m31743j();
                this.f28580c.mo32475c();
                this.f28598u = AbstractC6721g.m32286b();
                Object obj = this.f28586i;
                if (obj == null) {
                    if (AbstractC6726l.m32324u(this.f28589l, this.f28590m)) {
                        this.f28574A = this.f28589l;
                        this.f28575B = this.f28590m;
                    }
                    m31759z(new C2448s("Received null model"), m31750q() == null ? 5 : 3);
                    return;
                }
                a aVar = this.f28600w;
                a aVar2 = a.RUNNING;
                if (aVar == aVar2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (aVar == a.COMPLETE) {
                    mo31738b(this.f28596s, EnumC2248a.MEMORY_CACHE, false);
                    return;
                }
                m31748o(obj);
                this.f28578a = AbstractC6775b.m32468b("GlideRequest");
                a aVar3 = a.WAITING_FOR_SIZE;
                this.f28600w = aVar3;
                if (AbstractC6726l.m32324u(this.f28589l, this.f28590m)) {
                    mo31760e(this.f28589l, this.f28590m);
                } else {
                    this.f28592o.mo23211c(this);
                }
                a aVar4 = this.f28600w;
                if ((aVar4 == aVar2 || aVar4 == aVar3) && m31745l()) {
                    this.f28592o.mo23217k(m31751r());
                }
                if (f28573E) {
                    m31754u("finished run method in " + AbstractC6721g.m32285a(this.f28598u));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p330j3.InterfaceC6467d
    /* JADX INFO: renamed from: i */
    public boolean mo31723i() {
        boolean z8;
        synchronized (this.f28581d) {
            z8 = this.f28600w == a.COMPLETE;
        }
        return z8;
    }

    @Override // p330j3.InterfaceC6467d
    public boolean isRunning() {
        boolean z8;
        synchronized (this.f28581d) {
            try {
                a aVar = this.f28600w;
                z8 = aVar == a.RUNNING || aVar == a.WAITING_FOR_SIZE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z8;
    }

    @Override // p330j3.InterfaceC6467d
    public void pause() {
        synchronized (this.f28581d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        Object obj;
        Class cls;
        synchronized (this.f28581d) {
            obj = this.f28586i;
            cls = this.f28587j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
