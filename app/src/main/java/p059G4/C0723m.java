package p059G4;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import p395q4.AbstractC6960j;

/* JADX INFO: renamed from: G4.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0723m implements InterfaceC0722l {

    /* JADX INFO: renamed from: m */
    public static final InterfaceC0714d f3070m = new C0720j(0.5f);

    /* JADX INFO: renamed from: a */
    AbstractC0715e f3071a;

    /* JADX INFO: renamed from: b */
    AbstractC0715e f3072b;

    /* JADX INFO: renamed from: c */
    AbstractC0715e f3073c;

    /* JADX INFO: renamed from: d */
    AbstractC0715e f3074d;

    /* JADX INFO: renamed from: e */
    InterfaceC0714d f3075e;

    /* JADX INFO: renamed from: f */
    InterfaceC0714d f3076f;

    /* JADX INFO: renamed from: g */
    InterfaceC0714d f3077g;

    /* JADX INFO: renamed from: h */
    InterfaceC0714d f3078h;

    /* JADX INFO: renamed from: i */
    C0717g f3079i;

    /* JADX INFO: renamed from: j */
    C0717g f3080j;

    /* JADX INFO: renamed from: k */
    C0717g f3081k;

    /* JADX INFO: renamed from: l */
    C0717g f3082l;

    /* JADX INFO: renamed from: G4.m$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: a */
        InterfaceC0714d mo3257a(InterfaceC0714d interfaceC0714d);
    }

    /* JADX INFO: renamed from: f */
    public static b m3278f() {
        return new b();
    }

    /* JADX INFO: renamed from: g */
    public static b m3279g(Context context, int i8, int i9) {
        return m3280h(context, i8, i9, 0);
    }

    /* JADX INFO: renamed from: h */
    private static b m3280h(Context context, int i8, int i9, int i10) {
        return m3281i(context, i8, i9, new C0711a(i10));
    }

    /* JADX INFO: renamed from: i */
    private static b m3281i(Context context, int i8, int i9, InterfaceC0714d interfaceC0714d) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i8);
        if (i9 != 0) {
            contextThemeWrapper.getTheme().applyStyle(i9, true);
        }
        return m3286n(contextThemeWrapper.obtainStyledAttributes(AbstractC6960j.f30598x3), interfaceC0714d);
    }

    /* JADX INFO: renamed from: j */
    public static b m3282j(Context context, AttributeSet attributeSet, int i8, int i9) {
        return m3283k(context, attributeSet, i8, i9, 0);
    }

    /* JADX INFO: renamed from: k */
    public static b m3283k(Context context, AttributeSet attributeSet, int i8, int i9, int i10) {
        return m3284l(context, attributeSet, i8, i9, new C0711a(i10));
    }

    /* JADX INFO: renamed from: l */
    public static b m3284l(Context context, AttributeSet attributeSet, int i8, int i9, InterfaceC0714d interfaceC0714d) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6960j.f30376Q2, i8, i9);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC6960j.f30382R2, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(AbstractC6960j.f30388S2, 0);
        typedArrayObtainStyledAttributes.recycle();
        return m3281i(context, resourceId, resourceId2, interfaceC0714d);
    }

    /* JADX INFO: renamed from: m */
    public static b m3285m(Resources.Theme theme, int i8) {
        return m3286n(theme.obtainStyledAttributes(i8, AbstractC6960j.f30598x3), new C0711a(0.0f));
    }

    /* JADX INFO: renamed from: n */
    private static b m3286n(TypedArray typedArray, InterfaceC0714d interfaceC0714d) {
        try {
            int i8 = typedArray.getInt(AbstractC6960j.f30605y3, 0);
            int i9 = typedArray.getInt(AbstractC6960j.f30278B3, i8);
            int i10 = typedArray.getInt(AbstractC6960j.f30285C3, i8);
            int i11 = typedArray.getInt(AbstractC6960j.f30271A3, i8);
            int i12 = typedArray.getInt(AbstractC6960j.f30612z3, i8);
            InterfaceC0714d interfaceC0714dM3288u = m3288u(typedArray, AbstractC6960j.f30292D3, interfaceC0714d);
            InterfaceC0714d interfaceC0714dM3288u2 = m3288u(typedArray, AbstractC6960j.f30313G3, interfaceC0714dM3288u);
            InterfaceC0714d interfaceC0714dM3288u3 = m3288u(typedArray, AbstractC6960j.f30320H3, interfaceC0714dM3288u);
            InterfaceC0714d interfaceC0714dM3288u4 = m3288u(typedArray, AbstractC6960j.f30306F3, interfaceC0714dM3288u);
            return new b().m3318A(i9, interfaceC0714dM3288u2).m3322E(i10, interfaceC0714dM3288u3).m3335w(i11, interfaceC0714dM3288u4).m3331s(i12, m3288u(typedArray, AbstractC6960j.f30299E3, interfaceC0714dM3288u));
        } finally {
            typedArray.recycle();
        }
    }

    /* JADX INFO: renamed from: o */
    static boolean m3287o(int i8, int i9) {
        return (i9 | i8) == i8;
    }

    /* JADX INFO: renamed from: u */
    public static InterfaceC0714d m3288u(TypedArray typedArray, int i8, InterfaceC0714d interfaceC0714d) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i8);
        if (typedValuePeekValue != null) {
            int i9 = typedValuePeekValue.type;
            if (i9 == 5) {
                return new C0711a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i9 == 6) {
                return new C0720j(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return interfaceC0714d;
    }

    /* JADX INFO: renamed from: A */
    public AbstractC0715e m3289A() {
        return this.f3072b;
    }

    /* JADX INFO: renamed from: B */
    public InterfaceC0714d m3290B() {
        return this.f3076f;
    }

    /* JADX INFO: renamed from: C */
    public boolean m3291C() {
        return (this.f3072b instanceof C0721k) && (this.f3071a instanceof C0721k) && (this.f3073c instanceof C0721k) && (this.f3074d instanceof C0721k);
    }

    /* JADX INFO: renamed from: D */
    public boolean m3292D(RectF rectF) {
        boolean z8 = this.f3082l.getClass().equals(C0717g.class) && this.f3080j.getClass().equals(C0717g.class) && this.f3079i.getClass().equals(C0717g.class) && this.f3081k.getClass().equals(C0717g.class);
        float fMo3178a = this.f3075e.mo3178a(rectF);
        return z8 && ((this.f3076f.mo3178a(rectF) > fMo3178a ? 1 : (this.f3076f.mo3178a(rectF) == fMo3178a ? 0 : -1)) == 0 && (this.f3078h.mo3178a(rectF) > fMo3178a ? 1 : (this.f3078h.mo3178a(rectF) == fMo3178a ? 0 : -1)) == 0 && (this.f3077g.mo3178a(rectF) > fMo3178a ? 1 : (this.f3077g.mo3178a(rectF) == fMo3178a ? 0 : -1)) == 0) && m3291C();
    }

    /* JADX INFO: renamed from: E */
    public b m3293E() {
        return new b(this);
    }

    /* JADX INFO: renamed from: F */
    public C0723m m3294F(c cVar) {
        return m3293E().m3321D(cVar.mo3257a(m3304z())).m3325H(cVar.mo3257a(m3290B())).m3334v(cVar.mo3257a(m3297r())).m3338z(cVar.mo3257a(m3299t())).m3326m();
    }

    @Override // p059G4.InterfaceC0722l
    /* JADX INFO: renamed from: a */
    public C0723m mo3273a(float f9) {
        return m3293E().m3327o(f9).m3326m();
    }

    @Override // p059G4.InterfaceC0722l
    /* JADX INFO: renamed from: c */
    public C0723m mo3275c(InterfaceC0714d interfaceC0714d) {
        return m3293E().m3328p(interfaceC0714d).m3326m();
    }

    @Override // p059G4.InterfaceC0722l
    /* JADX INFO: renamed from: e */
    public boolean mo3277e() {
        return false;
    }

    /* JADX INFO: renamed from: p */
    public C0717g m3295p() {
        return this.f3081k;
    }

    /* JADX INFO: renamed from: q */
    public AbstractC0715e m3296q() {
        return this.f3074d;
    }

    /* JADX INFO: renamed from: r */
    public InterfaceC0714d m3297r() {
        return this.f3078h;
    }

    /* JADX INFO: renamed from: s */
    public AbstractC0715e m3298s() {
        return this.f3073c;
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC0714d m3299t() {
        return this.f3077g;
    }

    public String toString() {
        return "[" + m3304z() + ", " + m3290B() + ", " + m3299t() + ", " + m3297r() + "]";
    }

    /* JADX INFO: renamed from: v */
    public C0717g m3300v() {
        return this.f3082l;
    }

    /* JADX INFO: renamed from: w */
    public C0717g m3301w() {
        return this.f3080j;
    }

    /* JADX INFO: renamed from: x */
    public C0717g m3302x() {
        return this.f3079i;
    }

    /* JADX INFO: renamed from: y */
    public AbstractC0715e m3303y() {
        return this.f3071a;
    }

    /* JADX INFO: renamed from: z */
    public InterfaceC0714d m3304z() {
        return this.f3075e;
    }

    private C0723m(b bVar) {
        this.f3071a = bVar.f3083a;
        this.f3072b = bVar.f3084b;
        this.f3073c = bVar.f3085c;
        this.f3074d = bVar.f3086d;
        this.f3075e = bVar.f3087e;
        this.f3076f = bVar.f3088f;
        this.f3077g = bVar.f3089g;
        this.f3078h = bVar.f3090h;
        this.f3079i = bVar.f3091i;
        this.f3080j = bVar.f3092j;
        this.f3081k = bVar.f3093k;
        this.f3082l = bVar.f3094l;
    }

    /* JADX INFO: renamed from: G4.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private AbstractC0715e f3083a;

        /* JADX INFO: renamed from: b */
        private AbstractC0715e f3084b;

        /* JADX INFO: renamed from: c */
        private AbstractC0715e f3085c;

        /* JADX INFO: renamed from: d */
        private AbstractC0715e f3086d;

        /* JADX INFO: renamed from: e */
        private InterfaceC0714d f3087e;

        /* JADX INFO: renamed from: f */
        private InterfaceC0714d f3088f;

        /* JADX INFO: renamed from: g */
        private InterfaceC0714d f3089g;

        /* JADX INFO: renamed from: h */
        private InterfaceC0714d f3090h;

        /* JADX INFO: renamed from: i */
        private C0717g f3091i;

        /* JADX INFO: renamed from: j */
        private C0717g f3092j;

        /* JADX INFO: renamed from: k */
        private C0717g f3093k;

        /* JADX INFO: renamed from: l */
        private C0717g f3094l;

        public b() {
            this.f3083a = AbstractC0719i.m3266b();
            this.f3084b = AbstractC0719i.m3266b();
            this.f3085c = AbstractC0719i.m3266b();
            this.f3086d = AbstractC0719i.m3266b();
            this.f3087e = new C0711a(0.0f);
            this.f3088f = new C0711a(0.0f);
            this.f3089g = new C0711a(0.0f);
            this.f3090h = new C0711a(0.0f);
            this.f3091i = AbstractC0719i.m3267c();
            this.f3092j = AbstractC0719i.m3267c();
            this.f3093k = AbstractC0719i.m3267c();
            this.f3094l = AbstractC0719i.m3267c();
        }

        /* JADX INFO: renamed from: n */
        private static float m3317n(AbstractC0715e abstractC0715e) {
            if (abstractC0715e instanceof C0721k) {
                return ((C0721k) abstractC0715e).f3069a;
            }
            if (abstractC0715e instanceof C0716f) {
                return ((C0716f) abstractC0715e).f3007a;
            }
            return -1.0f;
        }

        /* JADX INFO: renamed from: A */
        public b m3318A(int i8, InterfaceC0714d interfaceC0714d) {
            return m3319B(AbstractC0719i.m3265a(i8)).m3321D(interfaceC0714d);
        }

        /* JADX INFO: renamed from: B */
        public b m3319B(AbstractC0715e abstractC0715e) {
            this.f3083a = abstractC0715e;
            float fM3317n = m3317n(abstractC0715e);
            if (fM3317n != -1.0f) {
                m3320C(fM3317n);
            }
            return this;
        }

        /* JADX INFO: renamed from: C */
        public b m3320C(float f9) {
            this.f3087e = new C0711a(f9);
            return this;
        }

        /* JADX INFO: renamed from: D */
        public b m3321D(InterfaceC0714d interfaceC0714d) {
            this.f3087e = interfaceC0714d;
            return this;
        }

        /* JADX INFO: renamed from: E */
        public b m3322E(int i8, InterfaceC0714d interfaceC0714d) {
            return m3323F(AbstractC0719i.m3265a(i8)).m3325H(interfaceC0714d);
        }

        /* JADX INFO: renamed from: F */
        public b m3323F(AbstractC0715e abstractC0715e) {
            this.f3084b = abstractC0715e;
            float fM3317n = m3317n(abstractC0715e);
            if (fM3317n != -1.0f) {
                m3324G(fM3317n);
            }
            return this;
        }

        /* JADX INFO: renamed from: G */
        public b m3324G(float f9) {
            this.f3088f = new C0711a(f9);
            return this;
        }

        /* JADX INFO: renamed from: H */
        public b m3325H(InterfaceC0714d interfaceC0714d) {
            this.f3088f = interfaceC0714d;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public C0723m m3326m() {
            return new C0723m(this);
        }

        /* JADX INFO: renamed from: o */
        public b m3327o(float f9) {
            return m3320C(f9).m3324G(f9).m3337y(f9).m3333u(f9);
        }

        /* JADX INFO: renamed from: p */
        public b m3328p(InterfaceC0714d interfaceC0714d) {
            return m3321D(interfaceC0714d).m3325H(interfaceC0714d).m3338z(interfaceC0714d).m3334v(interfaceC0714d);
        }

        /* JADX INFO: renamed from: q */
        public b m3329q(int i8, float f9) {
            return m3330r(AbstractC0719i.m3265a(i8)).m3327o(f9);
        }

        /* JADX INFO: renamed from: r */
        public b m3330r(AbstractC0715e abstractC0715e) {
            return m3319B(abstractC0715e).m3323F(abstractC0715e).m3336x(abstractC0715e).m3332t(abstractC0715e);
        }

        /* JADX INFO: renamed from: s */
        public b m3331s(int i8, InterfaceC0714d interfaceC0714d) {
            return m3332t(AbstractC0719i.m3265a(i8)).m3334v(interfaceC0714d);
        }

        /* JADX INFO: renamed from: t */
        public b m3332t(AbstractC0715e abstractC0715e) {
            this.f3086d = abstractC0715e;
            float fM3317n = m3317n(abstractC0715e);
            if (fM3317n != -1.0f) {
                m3333u(fM3317n);
            }
            return this;
        }

        /* JADX INFO: renamed from: u */
        public b m3333u(float f9) {
            this.f3090h = new C0711a(f9);
            return this;
        }

        /* JADX INFO: renamed from: v */
        public b m3334v(InterfaceC0714d interfaceC0714d) {
            this.f3090h = interfaceC0714d;
            return this;
        }

        /* JADX INFO: renamed from: w */
        public b m3335w(int i8, InterfaceC0714d interfaceC0714d) {
            return m3336x(AbstractC0719i.m3265a(i8)).m3338z(interfaceC0714d);
        }

        /* JADX INFO: renamed from: x */
        public b m3336x(AbstractC0715e abstractC0715e) {
            this.f3085c = abstractC0715e;
            float fM3317n = m3317n(abstractC0715e);
            if (fM3317n != -1.0f) {
                m3337y(fM3317n);
            }
            return this;
        }

        /* JADX INFO: renamed from: y */
        public b m3337y(float f9) {
            this.f3089g = new C0711a(f9);
            return this;
        }

        /* JADX INFO: renamed from: z */
        public b m3338z(InterfaceC0714d interfaceC0714d) {
            this.f3089g = interfaceC0714d;
            return this;
        }

        public b(C0723m c0723m) {
            this.f3083a = AbstractC0719i.m3266b();
            this.f3084b = AbstractC0719i.m3266b();
            this.f3085c = AbstractC0719i.m3266b();
            this.f3086d = AbstractC0719i.m3266b();
            this.f3087e = new C0711a(0.0f);
            this.f3088f = new C0711a(0.0f);
            this.f3089g = new C0711a(0.0f);
            this.f3090h = new C0711a(0.0f);
            this.f3091i = AbstractC0719i.m3267c();
            this.f3092j = AbstractC0719i.m3267c();
            this.f3093k = AbstractC0719i.m3267c();
            this.f3094l = AbstractC0719i.m3267c();
            this.f3083a = c0723m.f3071a;
            this.f3084b = c0723m.f3072b;
            this.f3085c = c0723m.f3073c;
            this.f3086d = c0723m.f3074d;
            this.f3087e = c0723m.f3075e;
            this.f3088f = c0723m.f3076f;
            this.f3089g = c0723m.f3077g;
            this.f3090h = c0723m.f3078h;
            this.f3091i = c0723m.f3079i;
            this.f3092j = c0723m.f3080j;
            this.f3093k = c0723m.f3081k;
            this.f3094l = c0723m.f3082l;
        }
    }

    public C0723m() {
        this.f3071a = AbstractC0719i.m3266b();
        this.f3072b = AbstractC0719i.m3266b();
        this.f3073c = AbstractC0719i.m3266b();
        this.f3074d = AbstractC0719i.m3266b();
        this.f3075e = new C0711a(0.0f);
        this.f3076f = new C0711a(0.0f);
        this.f3077g = new C0711a(0.0f);
        this.f3078h = new C0711a(0.0f);
        this.f3079i = AbstractC0719i.m3267c();
        this.f3080j = AbstractC0719i.m3267c();
        this.f3081k = AbstractC0719i.m3267c();
        this.f3082l = AbstractC0719i.m3267c();
    }

    @Override // p059G4.InterfaceC0722l
    /* JADX INFO: renamed from: d */
    public C0723m mo3276d() {
        return this;
    }

    @Override // p059G4.InterfaceC0722l
    /* JADX INFO: renamed from: b */
    public C0723m mo3274b(int[] iArr) {
        return this;
    }
}
