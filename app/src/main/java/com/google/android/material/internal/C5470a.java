package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import p032D4.AbstractC0349j;
import p032D4.C0340a;
import p032D4.C0344e;
import p081J.AbstractC1182a;
import p117N.AbstractC1686o;
import p126O.AbstractC1770h;
import p404r4.AbstractC7133a;
import p458x4.AbstractC7778a;

/* JADX INFO: renamed from: com.google.android.material.internal.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5470a {

    /* JADX INFO: renamed from: A */
    private Typeface f23648A;

    /* JADX INFO: renamed from: B */
    private Typeface f23649B;

    /* JADX INFO: renamed from: C */
    private Typeface f23650C;

    /* JADX INFO: renamed from: D */
    private Typeface f23651D;

    /* JADX INFO: renamed from: E */
    private C0340a f23652E;

    /* JADX INFO: renamed from: F */
    private C0340a f23653F;

    /* JADX INFO: renamed from: H */
    private CharSequence f23655H;

    /* JADX INFO: renamed from: I */
    private CharSequence f23656I;

    /* JADX INFO: renamed from: J */
    private boolean f23657J;

    /* JADX INFO: renamed from: L */
    private float f23659L;

    /* JADX INFO: renamed from: M */
    private float f23660M;

    /* JADX INFO: renamed from: N */
    private float f23661N;

    /* JADX INFO: renamed from: O */
    private float f23662O;

    /* JADX INFO: renamed from: P */
    private float f23663P;

    /* JADX INFO: renamed from: Q */
    private int f23664Q;

    /* JADX INFO: renamed from: R */
    private int f23665R;

    /* JADX INFO: renamed from: S */
    private int[] f23666S;

    /* JADX INFO: renamed from: T */
    private boolean f23667T;

    /* JADX INFO: renamed from: U */
    private final TextPaint f23668U;

    /* JADX INFO: renamed from: V */
    private final TextPaint f23669V;

    /* JADX INFO: renamed from: W */
    private TimeInterpolator f23670W;

    /* JADX INFO: renamed from: X */
    private TimeInterpolator f23671X;

    /* JADX INFO: renamed from: Y */
    private float f23672Y;

    /* JADX INFO: renamed from: Z */
    private float f23673Z;

    /* JADX INFO: renamed from: a */
    private final View f23674a;

    /* JADX INFO: renamed from: a0 */
    private float f23675a0;

    /* JADX INFO: renamed from: b */
    private float f23676b;

    /* JADX INFO: renamed from: b0 */
    private ColorStateList f23677b0;

    /* JADX INFO: renamed from: c */
    private boolean f23678c;

    /* JADX INFO: renamed from: c0 */
    private float f23679c0;

    /* JADX INFO: renamed from: d */
    private float f23680d;

    /* JADX INFO: renamed from: d0 */
    private float f23681d0;

    /* JADX INFO: renamed from: e */
    private float f23682e;

    /* JADX INFO: renamed from: e0 */
    private float f23683e0;

    /* JADX INFO: renamed from: f */
    private int f23684f;

    /* JADX INFO: renamed from: f0 */
    private ColorStateList f23685f0;

    /* JADX INFO: renamed from: g */
    private final Rect f23686g;

    /* JADX INFO: renamed from: g0 */
    private float f23687g0;

    /* JADX INFO: renamed from: h */
    private final Rect f23688h;

    /* JADX INFO: renamed from: h0 */
    private float f23689h0;

    /* JADX INFO: renamed from: i */
    private Rect f23690i;

    /* JADX INFO: renamed from: i0 */
    private float f23691i0;

    /* JADX INFO: renamed from: j */
    private final RectF f23692j;

    /* JADX INFO: renamed from: j0 */
    private StaticLayout f23693j0;

    /* JADX INFO: renamed from: k0 */
    private float f23695k0;

    /* JADX INFO: renamed from: l0 */
    private float f23697l0;

    /* JADX INFO: renamed from: m0 */
    private float f23699m0;

    /* JADX INFO: renamed from: n0 */
    private CharSequence f23701n0;

    /* JADX INFO: renamed from: o */
    private ColorStateList f23702o;

    /* JADX INFO: renamed from: p */
    private ColorStateList f23704p;

    /* JADX INFO: renamed from: q */
    private int f23706q;

    /* JADX INFO: renamed from: r */
    private float f23708r;

    /* JADX INFO: renamed from: s */
    private float f23710s;

    /* JADX INFO: renamed from: t */
    private float f23712t;

    /* JADX INFO: renamed from: t0 */
    private InterfaceC5477h f23713t0;

    /* JADX INFO: renamed from: u */
    private float f23714u;

    /* JADX INFO: renamed from: v */
    private float f23716v;

    /* JADX INFO: renamed from: w */
    private float f23718w;

    /* JADX INFO: renamed from: w0 */
    private boolean f23719w0;

    /* JADX INFO: renamed from: x */
    private Typeface f23720x;

    /* JADX INFO: renamed from: y */
    private Typeface f23721y;

    /* JADX INFO: renamed from: z */
    private Typeface f23722z;

    /* JADX INFO: renamed from: k */
    private int f23694k = 16;

    /* JADX INFO: renamed from: l */
    private int f23696l = 16;

    /* JADX INFO: renamed from: m */
    private float f23698m = 15.0f;

    /* JADX INFO: renamed from: n */
    private float f23700n = 15.0f;

    /* JADX INFO: renamed from: G */
    private TextUtils.TruncateAt f23654G = TextUtils.TruncateAt.END;

    /* JADX INFO: renamed from: K */
    private boolean f23658K = true;

    /* JADX INFO: renamed from: o0 */
    private int f23703o0 = 1;

    /* JADX INFO: renamed from: p0 */
    private int f23705p0 = 1;

    /* JADX INFO: renamed from: q0 */
    private float f23707q0 = 0.0f;

    /* JADX INFO: renamed from: r0 */
    private float f23709r0 = 1.0f;

    /* JADX INFO: renamed from: s0 */
    private int f23711s0 = C5476g.f23732o;

    /* JADX INFO: renamed from: u0 */
    private int f23715u0 = -1;

    /* JADX INFO: renamed from: v0 */
    private int f23717v0 = -1;

    /* JADX INFO: renamed from: com.google.android.material.internal.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements C0340a.a {
        a() {
        }

        @Override // p032D4.C0340a.a
        /* JADX INFO: renamed from: a */
        public void mo1385a(Typeface typeface) {
            C5470a.this.m27164Y(typeface);
        }
    }

    public C5470a(View view) {
        this.f23674a = view;
        TextPaint textPaint = new TextPaint(129);
        this.f23668U = textPaint;
        this.f23669V = new TextPaint(textPaint);
        this.f23688h = new Rect();
        this.f23686g = new Rect();
        this.f23692j = new RectF();
        this.f23682e = m27135e();
        m27154L(view.getContext().getResources().getConfiguration());
    }

    /* JADX INFO: renamed from: C */
    private Layout.Alignment m27119C() {
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f23694k, this.f23657J ? 1 : 0) & 7;
        if (absoluteGravity == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (absoluteGravity != 5) {
            return this.f23657J ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return this.f23657J ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
    }

    /* JADX INFO: renamed from: D */
    private void m27120D(TextPaint textPaint) {
        textPaint.setTextSize(this.f23700n);
        textPaint.setTypeface(this.f23720x);
        textPaint.setLetterSpacing(this.f23687g0);
    }

    /* JADX INFO: renamed from: E */
    private void m27121E(TextPaint textPaint) {
        textPaint.setTextSize(this.f23698m);
        textPaint.setTypeface(this.f23648A);
        textPaint.setLetterSpacing(this.f23689h0);
    }

    /* JADX INFO: renamed from: F */
    private void m27122F(float f9) {
        if (this.f23678c) {
            this.f23692j.set(f9 < this.f23682e ? this.f23686g : this.f23688h);
            return;
        }
        this.f23692j.left = m27126K(this.f23686g.left, this.f23688h.left, f9, this.f23670W);
        this.f23692j.top = m27126K(this.f23708r, this.f23710s, f9, this.f23670W);
        this.f23692j.right = m27126K(this.f23686g.right, this.f23688h.right, f9, this.f23670W);
        this.f23692j.bottom = m27126K(this.f23686g.bottom, this.f23688h.bottom, f9, this.f23670W);
    }

    /* JADX INFO: renamed from: G */
    private static boolean m27123G(float f9, float f10) {
        return Math.abs(f9 - f10) < 1.0E-5f;
    }

    /* JADX INFO: renamed from: H */
    private boolean m27124H() {
        return this.f23674a.getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: J */
    private boolean m27125J(CharSequence charSequence, boolean z8) {
        return (z8 ? AbstractC1686o.f7384d : AbstractC1686o.f7383c).isRtl(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: K */
    private static float m27126K(float f9, float f10, float f11, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f11 = timeInterpolator.getInterpolation(f11);
        }
        return AbstractC7133a.m33629a(f9, f10, f11);
    }

    /* JADX INFO: renamed from: M */
    private float m27127M(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: P */
    private static boolean m27128P(Rect rect, int i8, int i9, int i10, int i11) {
        return rect.left == i8 && rect.top == i9 && rect.right == i10 && rect.bottom == i11;
    }

    /* JADX INFO: renamed from: V */
    private void m27129V(float f9) {
        this.f23697l0 = f9;
        this.f23674a.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: Z */
    private boolean m27130Z(Typeface typeface) {
        C0340a c0340a = this.f23653F;
        if (c0340a != null) {
            c0340a.m1384c();
        }
        if (this.f23722z == typeface) {
            return false;
        }
        this.f23722z = typeface;
        Typeface typefaceM1433b = AbstractC0349j.m1433b(this.f23674a.getContext().getResources().getConfiguration(), typeface);
        this.f23721y = typefaceM1433b;
        if (typefaceM1433b == null) {
            typefaceM1433b = this.f23722z;
        }
        this.f23720x = typefaceM1433b;
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static int m27131a(int i8, int i9, float f9) {
        float f10 = 1.0f - f9;
        return Color.argb(Math.round((Color.alpha(i8) * f10) + (Color.alpha(i9) * f9)), Math.round((Color.red(i8) * f10) + (Color.red(i9) * f9)), Math.round((Color.green(i8) * f10) + (Color.green(i9) * f9)), Math.round((Color.blue(i8) * f10) + (Color.blue(i9) * f9)));
    }

    /* JADX INFO: renamed from: b */
    private void m27132b(boolean z8) {
        float fM27127M;
        m27140i(1.0f, z8);
        if (this.f23656I != null && this.f23693j0 != null) {
            this.f23701n0 = m27147r0() ? TextUtils.ellipsize(this.f23656I, this.f23668U, this.f23693j0.getWidth(), this.f23654G) : this.f23656I;
        }
        CharSequence charSequence = this.f23701n0;
        if (charSequence != null) {
            this.f23695k0 = m27127M(this.f23668U, charSequence);
        } else {
            this.f23695k0 = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f23696l, this.f23657J ? 1 : 0);
        Rect rect = this.f23690i;
        if (rect == null) {
            rect = this.f23688h;
        }
        int i8 = absoluteGravity & 112;
        if (i8 == 48) {
            this.f23710s = rect.top;
        } else if (i8 != 80) {
            this.f23710s = rect.centerY() - ((this.f23668U.descent() - this.f23668U.ascent()) / 2.0f);
        } else {
            this.f23710s = rect.bottom + this.f23668U.ascent();
        }
        int i9 = absoluteGravity & 8388615;
        if (i9 == 1) {
            this.f23714u = rect.centerX() - (this.f23695k0 / 2.0f);
        } else if (i9 != 5) {
            this.f23714u = rect.left;
        } else {
            this.f23714u = rect.right - this.f23695k0;
        }
        if (this.f23695k0 <= this.f23688h.width()) {
            float f9 = this.f23714u;
            float fMax = f9 + Math.max(0.0f, this.f23688h.left - f9);
            this.f23714u = fMax;
            this.f23714u = fMax + Math.min(0.0f, this.f23688h.right - (this.f23695k0 + fMax));
        }
        if (m27175m() <= this.f23688h.height()) {
            float f10 = this.f23710s;
            float fMax2 = f10 + Math.max(0.0f, this.f23688h.top - f10);
            this.f23710s = fMax2;
            this.f23710s = fMax2 + Math.min(0.0f, this.f23688h.bottom - (m27183q() + fMax2));
        }
        m27140i(0.0f, z8);
        StaticLayout staticLayout = this.f23693j0;
        float height = staticLayout != null ? staticLayout.getHeight() : 0.0f;
        StaticLayout staticLayout2 = this.f23693j0;
        if (staticLayout2 == null || this.f23703o0 <= 1) {
            CharSequence charSequence2 = this.f23656I;
            fM27127M = charSequence2 != null ? m27127M(this.f23668U, charSequence2) : 0.0f;
        } else {
            fM27127M = staticLayout2.getWidth();
        }
        StaticLayout staticLayout3 = this.f23693j0;
        this.f23706q = staticLayout3 != null ? staticLayout3.getLineCount() : 0;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f23694k, this.f23657J ? 1 : 0);
        int i10 = absoluteGravity2 & 112;
        if (i10 == 48) {
            this.f23708r = this.f23686g.top;
        } else if (i10 != 80) {
            this.f23708r = this.f23686g.centerY() - (height / 2.0f);
        } else {
            this.f23708r = (this.f23686g.bottom - height) + (this.f23719w0 ? this.f23668U.descent() : 0.0f);
        }
        int i11 = absoluteGravity2 & 8388615;
        if (i11 == 1) {
            this.f23712t = this.f23686g.centerX() - (fM27127M / 2.0f);
        } else if (i11 != 5) {
            this.f23712t = this.f23686g.left;
        } else {
            this.f23712t = this.f23686g.right - fM27127M;
        }
        m27143k0(this.f23676b);
    }

    /* JADX INFO: renamed from: c */
    private void m27133c() {
        m27138g(this.f23676b);
    }

    /* JADX INFO: renamed from: d */
    private float m27134d(float f9) {
        float f10 = this.f23682e;
        return f9 <= f10 ? AbstractC7133a.m33630b(1.0f, 0.0f, this.f23680d, f10, f9) : AbstractC7133a.m33630b(0.0f, 1.0f, f10, 1.0f, f9);
    }

    /* JADX INFO: renamed from: e */
    private float m27135e() {
        float f9 = this.f23680d;
        return f9 + ((1.0f - f9) * 0.5f);
    }

    /* JADX INFO: renamed from: f */
    private boolean m27136f(CharSequence charSequence) {
        boolean zM27124H = m27124H();
        return this.f23658K ? m27125J(charSequence, zM27124H) : zM27124H;
    }

    /* JADX INFO: renamed from: f0 */
    private void m27137f0(float f9) {
        this.f23699m0 = f9;
        this.f23674a.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: g */
    private void m27138g(float f9) {
        float f10;
        m27122F(f9);
        if (!this.f23678c) {
            this.f23716v = m27126K(this.f23712t, this.f23714u, f9, this.f23670W);
            this.f23718w = m27126K(this.f23708r, this.f23710s, f9, this.f23670W);
            m27143k0(f9);
            float f11 = this.f23687g0;
            float f12 = this.f23689h0;
            if (f11 != f12) {
                this.f23668U.setLetterSpacing(m27126K(f12, f11, f9, AbstractC7133a.f31092b));
            } else {
                this.f23668U.setLetterSpacing(f11);
            }
            f10 = f9;
        } else if (f9 < this.f23682e) {
            this.f23716v = this.f23712t;
            this.f23718w = this.f23708r;
            m27143k0(0.0f);
            f10 = 0.0f;
        } else {
            this.f23716v = this.f23714u;
            this.f23718w = this.f23710s - Math.max(0, this.f23684f);
            m27143k0(1.0f);
            f10 = 1.0f;
        }
        TimeInterpolator timeInterpolator = AbstractC7133a.f31092b;
        m27129V(1.0f - m27126K(0.0f, 1.0f, 1.0f - f9, timeInterpolator));
        m27137f0(m27126K(1.0f, 0.0f, f9, timeInterpolator));
        if (this.f23704p != this.f23702o) {
            this.f23668U.setColor(m27131a(m27150v(), m27185t(), f10));
        } else {
            this.f23668U.setColor(m27185t());
        }
        this.f23661N = m27126K(this.f23679c0, this.f23672Y, f9, null);
        this.f23662O = m27126K(this.f23681d0, this.f23673Z, f9, null);
        this.f23663P = m27126K(this.f23683e0, this.f23675a0, f9, null);
        int iM27131a = m27131a(m27149u(this.f23685f0), m27149u(this.f23677b0), f9);
        this.f23664Q = iM27131a;
        this.f23668U.setShadowLayer(this.f23661N, this.f23662O, this.f23663P, iM27131a);
        if (this.f23678c) {
            this.f23668U.setAlpha((int) (m27134d(f9) * this.f23668U.getAlpha()));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.f23668U;
                textPaint.setShadowLayer(this.f23661N, this.f23662O, this.f23663P, AbstractC7778a.m36081a(this.f23664Q, textPaint.getAlpha()));
            }
        }
        this.f23674a.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: h */
    private void m27139h(float f9) {
        m27140i(f9, false);
    }

    /* JADX INFO: renamed from: i */
    private void m27140i(float f9, boolean z8) {
        Typeface typeface;
        float f10;
        float f11;
        if (this.f23655H == null) {
            return;
        }
        float fWidth = this.f23688h.width();
        float fWidth2 = this.f23686g.width();
        if (m27123G(f9, 1.0f)) {
            f10 = m27147r0() ? this.f23700n : this.f23698m;
            f11 = m27147r0() ? this.f23687g0 : this.f23689h0;
            this.f23659L = m27147r0() ? 1.0f : m27126K(this.f23698m, this.f23700n, f9, this.f23671X) / this.f23698m;
            if (!m27147r0()) {
                fWidth = fWidth2;
            }
            typeface = this.f23720x;
            fWidth2 = fWidth;
        } else {
            float f12 = this.f23698m;
            float f13 = this.f23689h0;
            typeface = this.f23648A;
            if (m27123G(f9, 0.0f)) {
                this.f23659L = 1.0f;
            } else {
                this.f23659L = m27126K(this.f23698m, this.f23700n, f9, this.f23671X) / this.f23698m;
            }
            float f14 = this.f23700n / this.f23698m;
            float f15 = fWidth2 * f14;
            if (!z8 && !this.f23678c && f15 > fWidth && m27147r0()) {
                fWidth2 = Math.min(fWidth / f14, fWidth2);
            }
            f10 = f12;
            f11 = f13;
        }
        int i8 = f9 < 0.5f ? this.f23703o0 : this.f23705p0;
        boolean z9 = false;
        if (fWidth2 > 0.0f) {
            boolean z10 = this.f23660M != f10;
            boolean z11 = this.f23691i0 != f11;
            boolean z12 = this.f23651D != typeface;
            StaticLayout staticLayout = this.f23693j0;
            boolean z13 = z10 || z11 || (staticLayout != null && (fWidth2 > ((float) staticLayout.getWidth()) ? 1 : (fWidth2 == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z12 || (this.f23665R != i8) || this.f23667T;
            this.f23660M = f10;
            this.f23691i0 = f11;
            this.f23651D = typeface;
            this.f23667T = false;
            this.f23665R = i8;
            this.f23668U.setLinearText(this.f23659L != 1.0f);
            z9 = z13;
        }
        if (this.f23656I == null || z9) {
            this.f23668U.setTextSize(this.f23660M);
            this.f23668U.setTypeface(this.f23651D);
            this.f23668U.setLetterSpacing(this.f23691i0);
            this.f23657J = m27136f(this.f23655H);
            StaticLayout staticLayoutM27142j = m27142j(m27145q0() ? i8 : 1, this.f23668U, this.f23655H, fWidth2 * (m27147r0() ? 1.0f : this.f23659L), this.f23657J);
            this.f23693j0 = staticLayoutM27142j;
            this.f23656I = staticLayoutM27142j.getText();
        }
    }

    /* JADX INFO: renamed from: i0 */
    private boolean m27141i0(Typeface typeface) {
        C0340a c0340a = this.f23652E;
        if (c0340a != null) {
            c0340a.m1384c();
        }
        if (this.f23650C == typeface) {
            return false;
        }
        this.f23650C = typeface;
        Typeface typefaceM1433b = AbstractC0349j.m1433b(this.f23674a.getContext().getResources().getConfiguration(), typeface);
        this.f23649B = typefaceM1433b;
        if (typefaceM1433b == null) {
            typefaceM1433b = this.f23650C;
        }
        this.f23648A = typefaceM1433b;
        return true;
    }

    /* JADX INFO: renamed from: j */
    private StaticLayout m27142j(int i8, TextPaint textPaint, CharSequence charSequence, float f9, boolean z8) {
        return (StaticLayout) AbstractC1770h.m8443g(C5476g.m27203b(charSequence, textPaint, (int) f9).m27206d(this.f23654G).m27209g(z8).m27205c(i8 == 1 ? Layout.Alignment.ALIGN_NORMAL : m27119C()).m27208f(false).m27211i(i8).m27210h(this.f23707q0, this.f23709r0).m27207e(this.f23711s0).m27212j(this.f23713t0).m27204a());
    }

    /* JADX INFO: renamed from: k0 */
    private void m27143k0(float f9) {
        m27139h(f9);
        this.f23674a.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: l */
    private void m27144l(Canvas canvas, float f9, float f10) {
        int alpha = this.f23668U.getAlpha();
        canvas.translate(f9, f10);
        if (!this.f23678c) {
            this.f23668U.setAlpha((int) (this.f23699m0 * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.f23668U;
                textPaint.setShadowLayer(this.f23661N, this.f23662O, this.f23663P, AbstractC7778a.m36081a(this.f23664Q, textPaint.getAlpha()));
            }
            this.f23693j0.draw(canvas);
        }
        if (!this.f23678c) {
            this.f23668U.setAlpha((int) (this.f23697l0 * alpha));
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 31) {
            TextPaint textPaint2 = this.f23668U;
            textPaint2.setShadowLayer(this.f23661N, this.f23662O, this.f23663P, AbstractC7778a.m36081a(this.f23664Q, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f23693j0.getLineBaseline(0);
        CharSequence charSequence = this.f23701n0;
        float f11 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f11, this.f23668U);
        if (i8 >= 31) {
            this.f23668U.setShadowLayer(this.f23661N, this.f23662O, this.f23663P, this.f23664Q);
        }
        if (this.f23678c) {
            return;
        }
        String strTrim = this.f23701n0.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.f23668U.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f23693j0.getLineEnd(0), str.length()), 0.0f, f11, (Paint) this.f23668U);
    }

    /* JADX INFO: renamed from: q0 */
    private boolean m27145q0() {
        if (this.f23703o0 > 1 || this.f23705p0 > 1) {
            return !this.f23657J || this.f23678c;
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    private float m27146r(int i8, int i9) {
        if (i9 == 17 || (i9 & 7) == 1) {
            return (i8 / 2.0f) - (this.f23695k0 / 2.0f);
        }
        if ((i9 & 8388613) == 8388613 || (i9 & 5) == 5) {
            return this.f23657J ? this.f23688h.left : this.f23688h.right - this.f23695k0;
        }
        return this.f23657J ? this.f23688h.right - this.f23695k0 : this.f23688h.left;
    }

    /* JADX INFO: renamed from: r0 */
    private boolean m27147r0() {
        return this.f23705p0 == 1;
    }

    /* JADX INFO: renamed from: s */
    private float m27148s(RectF rectF, int i8, int i9) {
        if (i9 == 17 || (i9 & 7) == 1) {
            return (i8 / 2.0f) + (this.f23695k0 / 2.0f);
        }
        if ((i9 & 8388613) == 8388613 || (i9 & 5) == 5) {
            return this.f23657J ? rectF.left + this.f23695k0 : this.f23688h.right;
        }
        return this.f23657J ? this.f23688h.right : rectF.left + this.f23695k0;
    }

    /* JADX INFO: renamed from: u */
    private int m27149u(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f23666S;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* JADX INFO: renamed from: v */
    private int m27150v() {
        return m27149u(this.f23702o);
    }

    /* JADX INFO: renamed from: A */
    public float m27151A() {
        m27121E(this.f23669V);
        return -this.f23669V.ascent();
    }

    /* JADX INFO: renamed from: B */
    public float m27152B() {
        return this.f23676b;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m27153I() {
        ColorStateList colorStateList = this.f23704p;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f23702o;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    /* JADX INFO: renamed from: L */
    public void m27154L(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f23722z;
            if (typeface != null) {
                this.f23721y = AbstractC0349j.m1433b(configuration, typeface);
            }
            Typeface typeface2 = this.f23650C;
            if (typeface2 != null) {
                this.f23649B = AbstractC0349j.m1433b(configuration, typeface2);
            }
            Typeface typeface3 = this.f23721y;
            if (typeface3 == null) {
                typeface3 = this.f23722z;
            }
            this.f23720x = typeface3;
            Typeface typeface4 = this.f23649B;
            if (typeface4 == null) {
                typeface4 = this.f23650C;
            }
            this.f23648A = typeface4;
            m27156O(true);
        }
    }

    /* JADX INFO: renamed from: N */
    public void m27155N() {
        m27156O(false);
    }

    /* JADX INFO: renamed from: O */
    public void m27156O(boolean z8) {
        if ((this.f23674a.getHeight() <= 0 || this.f23674a.getWidth() <= 0) && !z8) {
            return;
        }
        m27132b(z8);
        m27133c();
    }

    /* JADX INFO: renamed from: Q */
    public void m27157Q(ColorStateList colorStateList) {
        if (this.f23704p == colorStateList && this.f23702o == colorStateList) {
            return;
        }
        this.f23704p = colorStateList;
        this.f23702o = colorStateList;
        m27155N();
    }

    /* JADX INFO: renamed from: R */
    public void m27158R(int i8, int i9, int i10, int i11) {
        if (m27128P(this.f23688h, i8, i9, i10, i11)) {
            return;
        }
        this.f23688h.set(i8, i9, i10, i11);
        this.f23667T = true;
    }

    /* JADX INFO: renamed from: S */
    public void m27159S(Rect rect) {
        m27158R(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: T */
    public void m27160T(int i8) {
        if (i8 != this.f23705p0) {
            this.f23705p0 = i8;
            m27155N();
        }
    }

    /* JADX INFO: renamed from: U */
    public void m27161U(int i8) {
        C0344e c0344e = new C0344e(this.f23674a.getContext(), i8);
        if (c0344e.m1419k() != null) {
            this.f23704p = c0344e.m1419k();
        }
        if (c0344e.m1420l() != 0.0f) {
            this.f23700n = c0344e.m1420l();
        }
        ColorStateList colorStateList = c0344e.f1277c;
        if (colorStateList != null) {
            this.f23677b0 = colorStateList;
        }
        this.f23673Z = c0344e.f1283i;
        this.f23675a0 = c0344e.f1284j;
        this.f23672Y = c0344e.f1285k;
        this.f23687g0 = c0344e.f1287m;
        C0340a c0340a = this.f23653F;
        if (c0340a != null) {
            c0340a.m1384c();
        }
        this.f23653F = new C0340a(new a(), c0344e.m1414e());
        c0344e.m1416g(this.f23674a.getContext(), this.f23653F);
        m27155N();
    }

    /* JADX INFO: renamed from: W */
    public void m27162W(ColorStateList colorStateList) {
        if (this.f23704p != colorStateList) {
            this.f23704p = colorStateList;
            m27155N();
        }
    }

    /* JADX INFO: renamed from: X */
    public void m27163X(int i8) {
        if (this.f23696l != i8) {
            this.f23696l = i8;
            m27155N();
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m27164Y(Typeface typeface) {
        if (m27130Z(typeface)) {
            m27155N();
        }
    }

    /* JADX INFO: renamed from: a0 */
    public void m27165a0(int i8, int i9, int i10, int i11) {
        m27166b0(i8, i9, i10, i11, true);
    }

    /* JADX INFO: renamed from: b0 */
    public void m27166b0(int i8, int i9, int i10, int i11, boolean z8) {
        if (m27128P(this.f23686g, i8, i9, i10, i11) && z8 == this.f23719w0) {
            return;
        }
        this.f23686g.set(i8, i9, i10, i11);
        this.f23667T = true;
        this.f23719w0 = z8;
    }

    /* JADX INFO: renamed from: c0 */
    public void m27167c0(Rect rect) {
        m27165a0(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: d0 */
    public void m27168d0(float f9) {
        if (this.f23689h0 != f9) {
            this.f23689h0 = f9;
            m27155N();
        }
    }

    /* JADX INFO: renamed from: e0 */
    public void m27169e0(int i8) {
        if (i8 != this.f23703o0) {
            this.f23703o0 = i8;
            m27155N();
        }
    }

    /* JADX INFO: renamed from: g0 */
    public void m27170g0(int i8) {
        if (this.f23694k != i8) {
            this.f23694k = i8;
            m27155N();
        }
    }

    /* JADX INFO: renamed from: h0 */
    public void m27171h0(float f9) {
        if (this.f23698m != f9) {
            this.f23698m = f9;
            m27155N();
        }
    }

    /* JADX INFO: renamed from: j0 */
    public void m27172j0(float f9) {
        float fM5228a = AbstractC1182a.m5228a(f9, 0.0f, 1.0f);
        if (fM5228a != this.f23676b) {
            this.f23676b = fM5228a;
            m27133c();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m27173k(Canvas canvas) {
        int iSave = canvas.save();
        if (this.f23656I == null || this.f23692j.width() <= 0.0f || this.f23692j.height() <= 0.0f) {
            return;
        }
        this.f23668U.setTextSize(this.f23660M);
        float f9 = this.f23716v;
        float f10 = this.f23718w;
        float f11 = this.f23659L;
        if (f11 != 1.0f && !this.f23678c) {
            canvas.scale(f11, f11, f9, f10);
        }
        if (m27145q0() && m27147r0() && (!this.f23678c || this.f23676b > this.f23682e)) {
            m27144l(canvas, this.f23716v - this.f23693j0.getLineStart(0), f10);
        } else {
            canvas.translate(f9, f10);
            this.f23693j0.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: l0 */
    public void m27174l0(TimeInterpolator timeInterpolator) {
        this.f23670W = timeInterpolator;
        m27155N();
    }

    /* JADX INFO: renamed from: m */
    public float m27175m() {
        m27120D(this.f23669V);
        return (-this.f23669V.ascent()) + this.f23669V.descent();
    }

    /* JADX INFO: renamed from: m0 */
    public final boolean m27176m0(int[] iArr) {
        this.f23666S = iArr;
        if (!m27153I()) {
            return false;
        }
        m27155N();
        return true;
    }

    /* JADX INFO: renamed from: n */
    public float m27177n() {
        m27120D(this.f23669V);
        return -this.f23669V.ascent();
    }

    /* JADX INFO: renamed from: n0 */
    public void m27178n0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f23655H, charSequence)) {
            this.f23655H = charSequence;
            this.f23656I = null;
            m27155N();
        }
    }

    /* JADX INFO: renamed from: o */
    public void m27179o(RectF rectF, int i8, int i9) {
        this.f23657J = m27136f(this.f23655H);
        rectF.left = Math.max(m27146r(i8, i9), this.f23688h.left);
        rectF.top = this.f23688h.top;
        rectF.right = Math.min(m27148s(rectF, i8, i9), this.f23688h.right);
        rectF.bottom = this.f23688h.top + m27183q();
        if (this.f23693j0 == null || m27147r0()) {
            return;
        }
        StaticLayout staticLayout = this.f23693j0;
        float lineWidth = staticLayout.getLineWidth(staticLayout.getLineCount() - 1) * (this.f23700n / this.f23698m);
        if (this.f23657J) {
            rectF.left = rectF.right - lineWidth;
        } else {
            rectF.right = rectF.left + lineWidth;
        }
    }

    /* JADX INFO: renamed from: o0 */
    public void m27180o0(TimeInterpolator timeInterpolator) {
        this.f23671X = timeInterpolator;
        m27155N();
    }

    /* JADX INFO: renamed from: p */
    public ColorStateList m27181p() {
        return this.f23704p;
    }

    /* JADX INFO: renamed from: p0 */
    public void m27182p0(Typeface typeface) {
        boolean zM27130Z = m27130Z(typeface);
        boolean zM27141i0 = m27141i0(typeface);
        if (zM27130Z || zM27141i0) {
            m27155N();
        }
    }

    /* JADX INFO: renamed from: q */
    public float m27183q() {
        int i8 = this.f23715u0;
        return i8 != -1 ? i8 : m27177n();
    }

    /* JADX INFO: renamed from: s0 */
    public void m27184s0(int i8) {
        m27120D(this.f23669V);
        float f9 = i8;
        this.f23715u0 = m27142j(this.f23705p0, this.f23669V, this.f23655H, f9 * (this.f23700n / this.f23698m), this.f23657J).getHeight();
        m27121E(this.f23669V);
        this.f23717v0 = m27142j(this.f23703o0, this.f23669V, this.f23655H, f9, this.f23657J).getHeight();
    }

    /* JADX INFO: renamed from: t */
    public int m27185t() {
        return m27149u(this.f23704p);
    }

    /* JADX INFO: renamed from: w */
    public int m27186w() {
        return this.f23706q;
    }

    /* JADX INFO: renamed from: x */
    public int m27187x() {
        return this.f23703o0;
    }

    /* JADX INFO: renamed from: y */
    public float m27188y() {
        m27121E(this.f23669V);
        return (-this.f23669V.ascent()) + this.f23669V.descent();
    }

    /* JADX INFO: renamed from: z */
    public float m27189z() {
        int i8 = this.f23717v0;
        return i8 != -1 ? i8 : m27151A();
    }
}
