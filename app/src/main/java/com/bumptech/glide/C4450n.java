package com.bumptech.glide;

import android.content.Context;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import p174T2.AbstractC2441l;
import p330j3.AbstractC6464a;
import p330j3.C6465b;
import p330j3.C6469f;
import p330j3.C6471h;
import p330j3.C6473j;
import p330j3.C6474k;
import p330j3.InterfaceC6467d;
import p330j3.InterfaceC6468e;
import p330j3.InterfaceC6470g;
import p330j3.InterfaceFutureC6466c;
import p339k3.AbstractC6532k;
import p339k3.C6529h;
import p339k3.InterfaceC6531j;
import p366n3.AbstractC6719e;
import p366n3.AbstractC6725k;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: com.bumptech.glide.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4450n extends AbstractC6464a implements Cloneable {

    /* JADX INFO: renamed from: b0 */
    protected static final C6471h f20706b0 = (C6471h) ((C6471h) ((C6471h) new C6471h().mo7794h(AbstractC2441l.f10267c)).mo7790c0(EnumC4429j.LOW)).mo7800k0(true);

    /* JADX INFO: renamed from: N */
    private final Context f20707N;

    /* JADX INFO: renamed from: O */
    private final ComponentCallbacks2C4451o f20708O;

    /* JADX INFO: renamed from: P */
    private final Class f20709P;

    /* JADX INFO: renamed from: Q */
    private final ComponentCallbacks2C4420d f20710Q;

    /* JADX INFO: renamed from: R */
    private final C4422f f20711R;

    /* JADX INFO: renamed from: S */
    private AbstractC4452p f20712S;

    /* JADX INFO: renamed from: T */
    private Object f20713T;

    /* JADX INFO: renamed from: U */
    private List f20714U;

    /* JADX INFO: renamed from: V */
    private C4450n f20715V;

    /* JADX INFO: renamed from: W */
    private C4450n f20716W;

    /* JADX INFO: renamed from: X */
    private Float f20717X;

    /* JADX INFO: renamed from: Y */
    private boolean f20718Y = true;

    /* JADX INFO: renamed from: Z */
    private boolean f20719Z;

    /* JADX INFO: renamed from: a0 */
    private boolean f20720a0;

    /* JADX INFO: renamed from: com.bumptech.glide.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f20721a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f20722b;

        static {
            int[] iArr = new int[EnumC4429j.values().length];
            f20722b = iArr;
            try {
                iArr[EnumC4429j.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20722b[EnumC4429j.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20722b[EnumC4429j.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20722b[EnumC4429j.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f20721a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20721a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20721a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20721a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f20721a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f20721a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f20721a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f20721a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    protected C4450n(ComponentCallbacks2C4420d componentCallbacks2C4420d, ComponentCallbacks2C4451o componentCallbacks2C4451o, Class cls, Context context) {
        this.f20710Q = componentCallbacks2C4420d;
        this.f20708O = componentCallbacks2C4451o;
        this.f20709P = cls;
        this.f20707N = context;
        this.f20712S = componentCallbacks2C4451o.m23335t(cls);
        this.f20711R = componentCallbacks2C4420d.m23180j();
        m23319x0(componentCallbacks2C4451o.m23333r());
        mo7785a(componentCallbacks2C4451o.m23334s());
    }

    /* JADX INFO: renamed from: C0 */
    private boolean m23312C0(AbstractC6464a abstractC6464a, InterfaceC6467d interfaceC6467d) {
        return !abstractC6464a.m31688K() && interfaceC6467d.mo31723i();
    }

    /* JADX INFO: renamed from: G0 */
    private C4450n m23313G0(Object obj) {
        if (m31686I()) {
            return clone().m23313G0(obj);
        }
        this.f20713T = obj;
        this.f20719Z = true;
        return (C4450n) m31696g0();
    }

    /* JADX INFO: renamed from: H0 */
    private InterfaceC6467d m23314H0(Object obj, InterfaceC6531j interfaceC6531j, InterfaceC6470g interfaceC6470g, AbstractC6464a abstractC6464a, InterfaceC6468e interfaceC6468e, AbstractC4452p abstractC4452p, EnumC4429j enumC4429j, int i8, int i9, Executor executor) {
        Context context = this.f20707N;
        C4422f c4422f = this.f20711R;
        return C6473j.m31758y(context, c4422f, obj, this.f20713T, this.f20709P, abstractC6464a, i8, i9, enumC4429j, interfaceC6531j, interfaceC6470g, this.f20714U, interfaceC6468e, c4422f.m23196f(), abstractC4452p.m23343b(), executor);
    }

    /* JADX INFO: renamed from: s0 */
    private InterfaceC6467d m23315s0(InterfaceC6531j interfaceC6531j, InterfaceC6470g interfaceC6470g, AbstractC6464a abstractC6464a, Executor executor) {
        return m23316t0(new Object(), interfaceC6531j, interfaceC6470g, null, this.f20712S, abstractC6464a.m31678A(), abstractC6464a.m31708x(), abstractC6464a.m31707w(), abstractC6464a, executor);
    }

    /* JADX INFO: renamed from: t0 */
    private InterfaceC6467d m23316t0(Object obj, InterfaceC6531j interfaceC6531j, InterfaceC6470g interfaceC6470g, InterfaceC6468e interfaceC6468e, AbstractC4452p abstractC4452p, EnumC4429j enumC4429j, int i8, int i9, AbstractC6464a abstractC6464a, Executor executor) {
        C6465b c6465b;
        InterfaceC6468e interfaceC6468e2;
        if (this.f20716W != null) {
            c6465b = new C6465b(obj, interfaceC6468e);
            interfaceC6468e2 = c6465b;
        } else {
            c6465b = null;
            interfaceC6468e2 = interfaceC6468e;
        }
        InterfaceC6467d interfaceC6467dM23317u0 = m23317u0(obj, interfaceC6531j, interfaceC6470g, interfaceC6468e2, abstractC4452p, enumC4429j, i8, i9, abstractC6464a, executor);
        if (c6465b == null) {
            return interfaceC6467dM23317u0;
        }
        int iM31708x = this.f20716W.m31708x();
        int iM31707w = this.f20716W.m31707w();
        if (AbstractC6726l.m32324u(i8, i9) && !this.f20716W.m31694S()) {
            iM31708x = abstractC6464a.m31708x();
            iM31707w = abstractC6464a.m31707w();
        }
        C4450n c4450n = this.f20716W;
        C6465b c6465b2 = c6465b;
        c6465b2.m31725o(interfaceC6467dM23317u0, c4450n.m23316t0(obj, interfaceC6531j, interfaceC6470g, c6465b2, c4450n.f20712S, c4450n.m31678A(), iM31708x, iM31707w, this.f20716W, executor));
        return c6465b2;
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
    /* JADX INFO: renamed from: u0 */
    private InterfaceC6467d m23317u0(Object obj, InterfaceC6531j interfaceC6531j, InterfaceC6470g interfaceC6470g, InterfaceC6468e interfaceC6468e, AbstractC4452p abstractC4452p, EnumC4429j enumC4429j, int i8, int i9, AbstractC6464a abstractC6464a, Executor executor) {
        C4450n c4450n = this.f20715V;
        if (c4450n == null) {
            if (this.f20717X == null) {
                return m23314H0(obj, interfaceC6531j, interfaceC6470g, abstractC6464a, interfaceC6468e, abstractC4452p, enumC4429j, i8, i9, executor);
            }
            C6474k c6474k = new C6474k(obj, interfaceC6468e);
            c6474k.m31765n(m23314H0(obj, interfaceC6531j, interfaceC6470g, abstractC6464a, c6474k, abstractC4452p, enumC4429j, i8, i9, executor), m23314H0(obj, interfaceC6531j, interfaceC6470g, abstractC6464a.clone().mo7799j0(this.f20717X.floatValue()), c6474k, abstractC4452p, m23318w0(enumC4429j), i8, i9, executor));
            return c6474k;
        }
        if (this.f20720a0) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        AbstractC4452p abstractC4452p2 = c4450n.f20718Y ? abstractC4452p : c4450n.f20712S;
        EnumC4429j enumC4429jM31678A = c4450n.m31689L() ? this.f20715V.m31678A() : m23318w0(enumC4429j);
        int iM31708x = this.f20715V.m31708x();
        int iM31707w = this.f20715V.m31707w();
        if (AbstractC6726l.m32324u(i8, i9) && !this.f20715V.m31694S()) {
            iM31708x = abstractC6464a.m31708x();
            iM31707w = abstractC6464a.m31707w();
        }
        C6474k c6474k2 = new C6474k(obj, interfaceC6468e);
        InterfaceC6467d interfaceC6467dM23314H0 = m23314H0(obj, interfaceC6531j, interfaceC6470g, abstractC6464a, c6474k2, abstractC4452p, enumC4429j, i8, i9, executor);
        this.f20720a0 = true;
        C4450n c4450n2 = this.f20715V;
        InterfaceC6467d interfaceC6467dM23316t0 = c4450n2.m23316t0(obj, interfaceC6531j, interfaceC6470g, c6474k2, abstractC4452p2, enumC4429jM31678A, iM31708x, iM31707w, c4450n2, executor);
        this.f20720a0 = false;
        c6474k2.m31765n(interfaceC6467dM23314H0, interfaceC6467dM23316t0);
        return c6474k2;
    }

    /* JADX INFO: renamed from: w0 */
    private EnumC4429j m23318w0(EnumC4429j enumC4429j) {
        int i8 = a.f20722b[enumC4429j.ordinal()];
        if (i8 == 1) {
            return EnumC4429j.NORMAL;
        }
        if (i8 == 2) {
            return EnumC4429j.HIGH;
        }
        if (i8 == 3 || i8 == 4) {
            return EnumC4429j.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + m31678A());
    }

    /* JADX INFO: renamed from: x0 */
    private void m23319x0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            mo7833q0((InterfaceC6470g) it.next());
        }
    }

    /* JADX INFO: renamed from: z0 */
    private InterfaceC6531j m23320z0(InterfaceC6531j interfaceC6531j, InterfaceC6470g interfaceC6470g, AbstractC6464a abstractC6464a, Executor executor) {
        AbstractC6725k.m32302e(interfaceC6531j);
        if (!this.f20719Z) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        InterfaceC6467d interfaceC6467dM23315s0 = m23315s0(interfaceC6531j, interfaceC6470g, abstractC6464a, executor);
        InterfaceC6467d interfaceC6467dMo23209a = interfaceC6531j.mo23209a();
        if (interfaceC6467dM23315s0.mo31718d(interfaceC6467dMo23209a) && !m23312C0(abstractC6464a, interfaceC6467dMo23209a)) {
            if (!((InterfaceC6467d) AbstractC6725k.m32302e(interfaceC6467dMo23209a)).isRunning()) {
                interfaceC6467dMo23209a.mo31722h();
            }
            return interfaceC6531j;
        }
        this.f20708O.m23332p(interfaceC6531j);
        interfaceC6531j.mo23212d(interfaceC6467dM23315s0);
        this.f20708O.m23329A(interfaceC6531j, interfaceC6467dM23315s0);
        return interfaceC6531j;
    }

    /* JADX INFO: renamed from: A0 */
    public InterfaceC6531j m23321A0(InterfaceC6531j interfaceC6531j, InterfaceC6470g interfaceC6470g, Executor executor) {
        return m23320z0(interfaceC6531j, interfaceC6470g, this, executor);
    }

    /* JADX INFO: renamed from: B0 */
    public AbstractC6532k m23322B0(ImageView imageView) {
        AbstractC6464a abstractC6464aMo7781U;
        AbstractC6726l.m32305b();
        AbstractC6725k.m32302e(imageView);
        if (!m31693R() && m31691P() && imageView.getScaleType() != null) {
            switch (a.f20721a[imageView.getScaleType().ordinal()]) {
                case 1:
                    abstractC6464aMo7781U = clone().mo7781U();
                    break;
                case 2:
                    abstractC6464aMo7781U = clone().mo7782V();
                    break;
                case 3:
                case 4:
                case 5:
                    abstractC6464aMo7781U = clone().mo7783W();
                    break;
                case 6:
                    abstractC6464aMo7781U = clone().mo7782V();
                    break;
                default:
                    abstractC6464aMo7781U = this;
                    break;
            }
        } else {
            abstractC6464aMo7781U = this;
        }
        return (AbstractC6532k) m23320z0(this.f20711R.m23191a(imageView, this.f20709P), null, abstractC6464aMo7781U, AbstractC6719e.m32283b());
    }

    /* JADX INFO: renamed from: D0 */
    public C4450n mo7806D0(InterfaceC6470g interfaceC6470g) {
        if (m31686I()) {
            return clone().mo7806D0(interfaceC6470g);
        }
        this.f20714U = null;
        return mo7833q0(interfaceC6470g);
    }

    /* JADX INFO: renamed from: E0 */
    public C4450n mo7807E0(Object obj) {
        return m23313G0(obj);
    }

    /* JADX INFO: renamed from: F0 */
    public C4450n mo7808F0(String str) {
        return m23313G0(str);
    }

    /* JADX INFO: renamed from: I0 */
    public InterfaceC6531j m23323I0(int i8, int i9) {
        return m23326y0(C6529h.m31903l(this.f20708O, i8, i9));
    }

    /* JADX INFO: renamed from: J0 */
    public InterfaceFutureC6466c m23324J0() {
        return m23325K0(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: K0 */
    public InterfaceFutureC6466c m23325K0(int i8, int i9) {
        C6469f c6469f = new C6469f(i8, i9);
        return (InterfaceFutureC6466c) m23321A0(c6469f, c6469f, AbstractC6719e.m32282a());
    }

    @Override // p330j3.AbstractC6464a
    public boolean equals(Object obj) {
        if (obj instanceof C4450n) {
            C4450n c4450n = (C4450n) obj;
            if (super.equals(c4450n) && Objects.equals(this.f20709P, c4450n.f20709P) && this.f20712S.equals(c4450n.f20712S) && Objects.equals(this.f20713T, c4450n.f20713T) && Objects.equals(this.f20714U, c4450n.f20714U) && Objects.equals(this.f20715V, c4450n.f20715V) && Objects.equals(this.f20716W, c4450n.f20716W) && Objects.equals(this.f20717X, c4450n.f20717X) && this.f20718Y == c4450n.f20718Y && this.f20719Z == c4450n.f20719Z) {
                return true;
            }
        }
        return false;
    }

    @Override // p330j3.AbstractC6464a
    public int hashCode() {
        return AbstractC6726l.m32320q(this.f20719Z, AbstractC6726l.m32320q(this.f20718Y, AbstractC6726l.m32319p(this.f20717X, AbstractC6726l.m32319p(this.f20716W, AbstractC6726l.m32319p(this.f20715V, AbstractC6726l.m32319p(this.f20714U, AbstractC6726l.m32319p(this.f20713T, AbstractC6726l.m32319p(this.f20712S, AbstractC6726l.m32319p(this.f20709P, super.hashCode())))))))));
    }

    /* JADX INFO: renamed from: q0 */
    public C4450n mo7833q0(InterfaceC6470g interfaceC6470g) {
        if (m31686I()) {
            return clone().mo7833q0(interfaceC6470g);
        }
        if (interfaceC6470g != null) {
            if (this.f20714U == null) {
                this.f20714U = new ArrayList();
            }
            this.f20714U.add(interfaceC6470g);
        }
        return (C4450n) m31696g0();
    }

    @Override // p330j3.AbstractC6464a
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public C4450n mo7785a(AbstractC6464a abstractC6464a) {
        AbstractC6725k.m32302e(abstractC6464a);
        return (C4450n) super.mo7785a(abstractC6464a);
    }

    @Override // p330j3.AbstractC6464a
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public C4450n clone() {
        C4450n c4450n = (C4450n) super.clone();
        c4450n.f20712S = c4450n.f20712S.clone();
        if (c4450n.f20714U != null) {
            c4450n.f20714U = new ArrayList(c4450n.f20714U);
        }
        C4450n c4450n2 = c4450n.f20715V;
        if (c4450n2 != null) {
            c4450n.f20715V = c4450n2.clone();
        }
        C4450n c4450n3 = c4450n.f20716W;
        if (c4450n3 != null) {
            c4450n.f20716W = c4450n3.clone();
        }
        return c4450n;
    }

    /* JADX INFO: renamed from: y0 */
    public InterfaceC6531j m23326y0(InterfaceC6531j interfaceC6531j) {
        return m23321A0(interfaceC6531j, null, AbstractC6719e.m32283b());
    }
}
