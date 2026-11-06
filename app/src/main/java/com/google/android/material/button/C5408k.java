package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.internal.AbstractC5483n;
import p032D4.AbstractC0342c;
import p041E4.AbstractC0408a;
import p059G4.C0718h;
import p059G4.C0723m;
import p059G4.C0728r;
import p059G4.InterfaceC0722l;
import p059G4.InterfaceC0726p;
import p278e0.C5964l;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6960j;
import p458x4.AbstractC7778a;

/* JADX INFO: renamed from: com.google.android.material.button.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5408k {

    /* JADX INFO: renamed from: a */
    private final MaterialButton f23230a;

    /* JADX INFO: renamed from: b */
    private InterfaceC0722l f23231b;

    /* JADX INFO: renamed from: c */
    private C5964l f23232c;

    /* JADX INFO: renamed from: d */
    private C0718h.d f23233d;

    /* JADX INFO: renamed from: e */
    private int f23234e;

    /* JADX INFO: renamed from: f */
    private int f23235f;

    /* JADX INFO: renamed from: g */
    private int f23236g;

    /* JADX INFO: renamed from: h */
    private int f23237h;

    /* JADX INFO: renamed from: i */
    private int f23238i;

    /* JADX INFO: renamed from: j */
    private int f23239j;

    /* JADX INFO: renamed from: k */
    private PorterDuff.Mode f23240k;

    /* JADX INFO: renamed from: l */
    private ColorStateList f23241l;

    /* JADX INFO: renamed from: m */
    private ColorStateList f23242m;

    /* JADX INFO: renamed from: n */
    private ColorStateList f23243n;

    /* JADX INFO: renamed from: o */
    private Drawable f23244o;

    /* JADX INFO: renamed from: s */
    private boolean f23248s;

    /* JADX INFO: renamed from: u */
    private RippleDrawable f23250u;

    /* JADX INFO: renamed from: v */
    private int f23251v;

    /* JADX INFO: renamed from: p */
    private boolean f23245p = false;

    /* JADX INFO: renamed from: q */
    private boolean f23246q = false;

    /* JADX INFO: renamed from: r */
    private boolean f23247r = false;

    /* JADX INFO: renamed from: t */
    private boolean f23249t = true;

    C5408k(MaterialButton materialButton, InterfaceC0722l interfaceC0722l) {
        this.f23230a = materialButton;
        this.f23231b = interfaceC0722l;
    }

    /* JADX INFO: renamed from: G */
    private void m26457G(int i8, int i9, int i10, int i11) {
        int paddingStart = this.f23230a.getPaddingStart();
        int paddingTop = this.f23230a.getPaddingTop();
        int paddingEnd = this.f23230a.getPaddingEnd();
        int paddingBottom = this.f23230a.getPaddingBottom();
        int i12 = this.f23234e;
        int i13 = this.f23236g;
        int i14 = this.f23235f;
        int i15 = this.f23237h;
        this.f23234e = i8;
        this.f23236g = i9;
        this.f23235f = i10;
        this.f23237h = i11;
        if (!this.f23246q) {
            m26458P();
        }
        this.f23230a.setPaddingRelative((paddingStart + i8) - i12, (paddingTop + i9) - i13, (paddingEnd + i10) - i14, (paddingBottom + i11) - i15);
    }

    /* JADX INFO: renamed from: P */
    private void m26458P() {
        this.f23230a.setInternalBackground(m26462a());
        C0718h c0718hM26486i = m26486i();
        if (c0718hM26486i != null) {
            c0718hM26486i.m3240c0(this.f23251v);
            c0718hM26486i.setState(this.f23230a.getDrawableState());
        }
        FocusRingDrawable focusRingDrawableM27045m = FocusRingDrawable.m27045m(this.f23230a.getBackground());
        if (focusRingDrawableM27045m != null) {
            focusRingDrawableM27045m.m27060z(c0718hM26486i);
        }
    }

    /* JADX INFO: renamed from: Q */
    private void m26459Q() {
        C0718h c0718hM26486i = m26486i();
        if (c0718hM26486i != null) {
            c0718hM26486i.m3246i0(this.f23231b);
            C5964l c5964l = this.f23232c;
            if (c5964l != null) {
                c0718hM26486i.m3239b0(c5964l);
            }
        }
        C0718h c0718hM26464r = m26464r();
        if (c0718hM26464r != null) {
            c0718hM26464r.m3246i0(this.f23231b);
            C5964l c5964l2 = this.f23232c;
            if (c5964l2 != null) {
                c0718hM26464r.m3239b0(c5964l2);
            }
        }
        InterfaceC0726p interfaceC0726pM26485h = m26485h();
        if (interfaceC0726pM26485h != null) {
            if (!(interfaceC0726pM26485h instanceof C0718h)) {
                interfaceC0726pM26485h.setShapeAppearanceModel(this.f23231b.mo3276d());
                return;
            }
            C0718h c0718h = (C0718h) interfaceC0726pM26485h;
            c0718h.m3246i0(this.f23231b);
            C5964l c5964l3 = this.f23232c;
            if (c5964l3 != null) {
                c0718h.m3239b0(c5964l3);
            }
        }
    }

    /* JADX INFO: renamed from: R */
    private void m26460R() {
        C0718h c0718hM26486i = m26486i();
        C0718h c0718hM26464r = m26464r();
        if (c0718hM26486i != null) {
            c0718hM26486i.m3249l0(this.f23239j, this.f23242m);
            if (c0718hM26464r != null) {
                c0718hM26464r.m3247k0(this.f23239j, this.f23245p ? AbstractC7778a.m36084d(this.f23230a, AbstractC6951a.f30074e) : 0);
            }
        }
    }

    /* JADX INFO: renamed from: S */
    private InsetDrawable m26461S(Drawable drawable) {
        return new InsetDrawable(drawable, this.f23234e, this.f23236g, this.f23235f, this.f23237h);
    }

    /* JADX INFO: renamed from: a */
    private Drawable m26462a() {
        C0718h c0718h = new C0718h(this.f23231b);
        C5964l c5964l = this.f23232c;
        if (c5964l != null) {
            c0718h.m3239b0(c5964l);
        }
        C0718h.d dVar = this.f23233d;
        if (dVar != null) {
            c0718h.m3243f0(dVar);
        }
        Context context = this.f23230a.getContext();
        c0718h.m3234R(context);
        c0718h.setTintList(this.f23241l);
        PorterDuff.Mode mode = this.f23240k;
        if (mode != null) {
            c0718h.setTintMode(mode);
        }
        c0718h.m3249l0(this.f23239j, this.f23242m);
        C0718h c0718h2 = new C0718h(this.f23231b);
        C5964l c5964l2 = this.f23232c;
        if (c5964l2 != null) {
            c0718h2.m3239b0(c5964l2);
        }
        c0718h2.setTint(0);
        c0718h2.m3247k0(this.f23239j, this.f23245p ? AbstractC7778a.m36084d(this.f23230a, AbstractC6951a.f30074e) : 0);
        C0718h c0718h3 = new C0718h(this.f23231b);
        this.f23244o = c0718h3;
        C5964l c5964l3 = this.f23232c;
        if (c5964l3 != null) {
            c0718h3.m3239b0(c5964l3);
        }
        this.f23244o.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(AbstractC0408a.m1883a(this.f23243n), m26461S(new LayerDrawable(new Drawable[]{c0718h2, c0718h})), this.f23244o);
        this.f23250u = rippleDrawable;
        FocusRingDrawable.m27053u(context, rippleDrawable);
        return this.f23250u;
    }

    /* JADX INFO: renamed from: j */
    private C0718h m26463j(boolean z8) {
        RippleDrawable rippleDrawable = this.f23250u;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (C0718h) ((LayerDrawable) ((InsetDrawable) this.f23250u.getDrawable(0)).getDrawable()).getDrawable(!z8 ? 1 : 0);
    }

    /* JADX INFO: renamed from: r */
    private C0718h m26464r() {
        return m26463j(true);
    }

    /* JADX INFO: renamed from: A */
    void m26465A(C0718h.d dVar) {
        this.f23233d = dVar;
        C0718h c0718hM26486i = m26486i();
        if (c0718hM26486i != null) {
            c0718hM26486i.m3243f0(dVar);
        }
    }

    /* JADX INFO: renamed from: B */
    void m26466B(C5964l c5964l) {
        this.f23232c = c5964l;
        if (this.f23231b instanceof C0728r) {
            m26459Q();
        }
    }

    /* JADX INFO: renamed from: C */
    public void m26467C(int i8) {
        m26457G(this.f23234e, this.f23236g, this.f23235f, i8);
    }

    /* JADX INFO: renamed from: D */
    public void m26468D(int i8) {
        m26457G(i8, this.f23236g, this.f23235f, this.f23237h);
    }

    /* JADX INFO: renamed from: E */
    public void m26469E(int i8) {
        m26457G(this.f23234e, this.f23236g, i8, this.f23237h);
    }

    /* JADX INFO: renamed from: F */
    public void m26470F(int i8) {
        m26457G(this.f23234e, i8, this.f23235f, this.f23237h);
    }

    /* JADX INFO: renamed from: H */
    void m26471H(ColorStateList colorStateList) {
        if (this.f23243n != colorStateList) {
            this.f23243n = colorStateList;
            if (this.f23230a.getBackground() instanceof RippleDrawable) {
                ((RippleDrawable) this.f23230a.getBackground()).setColor(AbstractC0408a.m1883a(colorStateList));
            }
        }
    }

    /* JADX INFO: renamed from: I */
    void m26472I(InterfaceC0722l interfaceC0722l) {
        this.f23231b = interfaceC0722l;
        m26459Q();
    }

    /* JADX INFO: renamed from: J */
    void m26473J(boolean z8) {
        this.f23245p = z8;
        m26460R();
    }

    /* JADX INFO: renamed from: K */
    void m26474K(ColorStateList colorStateList) {
        if (this.f23242m != colorStateList) {
            this.f23242m = colorStateList;
            m26460R();
        }
    }

    /* JADX INFO: renamed from: L */
    void m26475L(int i8) {
        if (this.f23239j != i8) {
            this.f23239j = i8;
            m26460R();
        }
    }

    /* JADX INFO: renamed from: M */
    void m26476M(ColorStateList colorStateList) {
        if (this.f23241l != colorStateList) {
            this.f23241l = colorStateList;
            if (m26486i() != null) {
                m26486i().setTintList(this.f23241l);
            }
        }
    }

    /* JADX INFO: renamed from: N */
    void m26477N(PorterDuff.Mode mode) {
        if (this.f23240k != mode) {
            this.f23240k = mode;
            if (m26486i() == null || this.f23240k == null) {
                return;
            }
            m26486i().setTintMode(this.f23240k);
        }
    }

    /* JADX INFO: renamed from: O */
    void m26478O(boolean z8) {
        this.f23249t = z8;
    }

    /* JADX INFO: renamed from: b */
    int m26479b() {
        return this.f23238i;
    }

    /* JADX INFO: renamed from: c */
    C5964l m26480c() {
        return this.f23232c;
    }

    /* JADX INFO: renamed from: d */
    public int m26481d() {
        return this.f23237h;
    }

    /* JADX INFO: renamed from: e */
    public int m26482e() {
        return this.f23234e;
    }

    /* JADX INFO: renamed from: f */
    public int m26483f() {
        return this.f23235f;
    }

    /* JADX INFO: renamed from: g */
    public int m26484g() {
        return this.f23236g;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC0726p m26485h() {
        RippleDrawable rippleDrawable = this.f23250u;
        if (rippleDrawable == null) {
            return null;
        }
        Object objFindDrawableByLayerId = rippleDrawable.findDrawableByLayerId(R.id.mask);
        if (objFindDrawableByLayerId instanceof InterfaceC0726p) {
            return (InterfaceC0726p) objFindDrawableByLayerId;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    C0718h m26486i() {
        return m26463j(false);
    }

    /* JADX INFO: renamed from: k */
    ColorStateList m26487k() {
        return this.f23243n;
    }

    /* JADX INFO: renamed from: l */
    InterfaceC0722l m26488l() {
        return this.f23231b;
    }

    /* JADX INFO: renamed from: m */
    C0723m m26489m() {
        return this.f23231b.mo3276d();
    }

    /* JADX INFO: renamed from: n */
    ColorStateList m26490n() {
        return this.f23242m;
    }

    /* JADX INFO: renamed from: o */
    int m26491o() {
        return this.f23239j;
    }

    /* JADX INFO: renamed from: p */
    ColorStateList m26492p() {
        return this.f23241l;
    }

    /* JADX INFO: renamed from: q */
    PorterDuff.Mode m26493q() {
        return this.f23240k;
    }

    /* JADX INFO: renamed from: s */
    boolean m26494s() {
        return this.f23246q;
    }

    /* JADX INFO: renamed from: t */
    boolean m26495t() {
        return this.f23248s;
    }

    /* JADX INFO: renamed from: u */
    boolean m26496u() {
        return this.f23249t;
    }

    /* JADX INFO: renamed from: v */
    void m26497v(TypedArray typedArray) {
        this.f23234e = typedArray.getDimensionPixelOffset(AbstractC6960j.f30589w1, 0);
        this.f23235f = typedArray.getDimensionPixelOffset(AbstractC6960j.f30596x1, 0);
        this.f23236g = typedArray.getDimensionPixelOffset(AbstractC6960j.f30603y1, 0);
        this.f23237h = typedArray.getDimensionPixelOffset(AbstractC6960j.f30610z1, 0);
        if (typedArray.hasValue(AbstractC6960j.f30290D1)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(AbstractC6960j.f30290D1, -1);
            this.f23238i = dimensionPixelSize;
            m26472I(this.f23231b.mo3273a(dimensionPixelSize));
            this.f23247r = true;
        }
        this.f23239j = typedArray.getDimensionPixelSize(AbstractC6960j.f30393T1, 0);
        this.f23240k = AbstractC5483n.m27248h(typedArray.getInt(AbstractC6960j.f30283C1, -1), PorterDuff.Mode.SRC_IN);
        this.f23241l = AbstractC0342c.m1399a(this.f23230a.getContext(), typedArray, AbstractC6960j.f30276B1);
        this.f23242m = AbstractC0342c.m1399a(this.f23230a.getContext(), typedArray, AbstractC6960j.f30387S1);
        this.f23243n = AbstractC0342c.m1399a(this.f23230a.getContext(), typedArray, AbstractC6960j.f30351M1);
        this.f23248s = typedArray.getBoolean(AbstractC6960j.f30269A1, false);
        this.f23251v = typedArray.getDimensionPixelSize(AbstractC6960j.f30297E1, 0);
        this.f23249t = typedArray.getBoolean(AbstractC6960j.f30399U1, true);
        int paddingStart = this.f23230a.getPaddingStart();
        int paddingTop = this.f23230a.getPaddingTop();
        int paddingEnd = this.f23230a.getPaddingEnd();
        int paddingBottom = this.f23230a.getPaddingBottom();
        if (typedArray.hasValue(AbstractC6960j.f30575u1)) {
            m26499x();
        } else {
            m26458P();
        }
        this.f23230a.setPaddingRelative(paddingStart + this.f23234e, paddingTop + this.f23236g, paddingEnd + this.f23235f, paddingBottom + this.f23237h);
    }

    /* JADX INFO: renamed from: w */
    void m26498w(int i8) {
        if (m26486i() != null) {
            m26486i().setTint(i8);
        }
    }

    /* JADX INFO: renamed from: x */
    void m26499x() {
        this.f23246q = true;
        this.f23230a.setSupportBackgroundTintList(this.f23241l);
        this.f23230a.setSupportBackgroundTintMode(this.f23240k);
    }

    /* JADX INFO: renamed from: y */
    void m26500y(boolean z8) {
        this.f23248s = z8;
    }

    /* JADX INFO: renamed from: z */
    void m26501z(int i8) {
        if (this.f23247r && this.f23238i == i8) {
            return;
        }
        this.f23238i = i8;
        this.f23247r = true;
        m26472I(this.f23231b.mo3273a(i8));
    }
}
