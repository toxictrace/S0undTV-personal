package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.drawable.AbstractC5457d;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.internal.AbstractC5480k;
import com.google.android.material.internal.AbstractC5483n;
import com.google.android.material.internal.C5478i;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p032D4.AbstractC0342c;
import p032D4.C0344e;
import p041E4.AbstractC0408a;
import p054G.AbstractC0577c;
import p059G4.C0718h;
import p063H.AbstractC0746a;
import p117N.C1672a;
import p317i.AbstractC6285a;
import p395q4.AbstractC6960j;
import p404r4.C7135c;
import p431u4.AbstractC7431a;
import p458x4.AbstractC7778a;

/* JADX INFO: renamed from: com.google.android.material.chip.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5423a extends C0718h implements Drawable.Callback, C5478i.b {

    /* JADX INFO: renamed from: g1 */
    private static final int[] f23351g1 = {R.attr.state_enabled};

    /* JADX INFO: renamed from: h1 */
    private static final ShapeDrawable f23352h1 = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: A0 */
    private float f23353A0;

    /* JADX INFO: renamed from: B0 */
    private float f23354B0;

    /* JADX INFO: renamed from: C0 */
    private float f23355C0;

    /* JADX INFO: renamed from: D0 */
    private final Context f23356D0;

    /* JADX INFO: renamed from: E0 */
    private final Paint f23357E0;

    /* JADX INFO: renamed from: F0 */
    private final Paint f23358F0;

    /* JADX INFO: renamed from: G0 */
    private final Paint.FontMetrics f23359G0;

    /* JADX INFO: renamed from: H0 */
    private final RectF f23360H0;

    /* JADX INFO: renamed from: I0 */
    private final PointF f23361I0;

    /* JADX INFO: renamed from: J0 */
    private final Path f23362J0;

    /* JADX INFO: renamed from: K0 */
    private final C5478i f23363K0;

    /* JADX INFO: renamed from: L0 */
    private int f23364L0;

    /* JADX INFO: renamed from: M0 */
    private int f23365M0;

    /* JADX INFO: renamed from: N0 */
    private int f23366N0;

    /* JADX INFO: renamed from: O0 */
    private int f23367O0;

    /* JADX INFO: renamed from: P0 */
    private int f23368P0;

    /* JADX INFO: renamed from: Q0 */
    private int f23369Q0;

    /* JADX INFO: renamed from: R0 */
    private boolean f23370R0;

    /* JADX INFO: renamed from: S0 */
    private int f23371S0;

    /* JADX INFO: renamed from: T0 */
    private int f23372T0;

    /* JADX INFO: renamed from: U0 */
    private ColorFilter f23373U0;

    /* JADX INFO: renamed from: V0 */
    private PorterDuffColorFilter f23374V0;

    /* JADX INFO: renamed from: W */
    private ColorStateList f23375W;

    /* JADX INFO: renamed from: W0 */
    private ColorStateList f23376W0;

    /* JADX INFO: renamed from: X */
    private ColorStateList f23377X;

    /* JADX INFO: renamed from: X0 */
    private PorterDuff.Mode f23378X0;

    /* JADX INFO: renamed from: Y */
    private float f23379Y;

    /* JADX INFO: renamed from: Y0 */
    private int[] f23380Y0;

    /* JADX INFO: renamed from: Z */
    private float f23381Z;

    /* JADX INFO: renamed from: Z0 */
    private boolean f23382Z0;

    /* JADX INFO: renamed from: a0 */
    private ColorStateList f23383a0;

    /* JADX INFO: renamed from: a1 */
    private ColorStateList f23384a1;

    /* JADX INFO: renamed from: b0 */
    private float f23385b0;

    /* JADX INFO: renamed from: b1 */
    private WeakReference f23386b1;

    /* JADX INFO: renamed from: c0 */
    private ColorStateList f23387c0;

    /* JADX INFO: renamed from: c1 */
    private TextUtils.TruncateAt f23388c1;

    /* JADX INFO: renamed from: d0 */
    private CharSequence f23389d0;

    /* JADX INFO: renamed from: d1 */
    private boolean f23390d1;

    /* JADX INFO: renamed from: e0 */
    private boolean f23391e0;

    /* JADX INFO: renamed from: e1 */
    private int f23392e1;

    /* JADX INFO: renamed from: f0 */
    private Drawable f23393f0;

    /* JADX INFO: renamed from: f1 */
    private boolean f23394f1;

    /* JADX INFO: renamed from: g0 */
    private ColorStateList f23395g0;

    /* JADX INFO: renamed from: h0 */
    private float f23396h0;

    /* JADX INFO: renamed from: i0 */
    private boolean f23397i0;

    /* JADX INFO: renamed from: j0 */
    private boolean f23398j0;

    /* JADX INFO: renamed from: k0 */
    private Drawable f23399k0;

    /* JADX INFO: renamed from: l0 */
    private Drawable f23400l0;

    /* JADX INFO: renamed from: m0 */
    private ColorStateList f23401m0;

    /* JADX INFO: renamed from: n0 */
    private float f23402n0;

    /* JADX INFO: renamed from: o0 */
    private CharSequence f23403o0;

    /* JADX INFO: renamed from: p0 */
    private boolean f23404p0;

    /* JADX INFO: renamed from: q0 */
    private boolean f23405q0;

    /* JADX INFO: renamed from: r0 */
    private Drawable f23406r0;

    /* JADX INFO: renamed from: s0 */
    private ColorStateList f23407s0;

    /* JADX INFO: renamed from: t0 */
    private C7135c f23408t0;

    /* JADX INFO: renamed from: u0 */
    private C7135c f23409u0;

    /* JADX INFO: renamed from: v0 */
    private float f23410v0;

    /* JADX INFO: renamed from: w0 */
    private float f23411w0;

    /* JADX INFO: renamed from: x0 */
    private float f23412x0;

    /* JADX INFO: renamed from: y0 */
    private float f23413y0;

    /* JADX INFO: renamed from: z0 */
    private float f23414z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo26680a();
    }

    private C5423a(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        this.f23381Z = -1.0f;
        this.f23357E0 = new Paint(1);
        this.f23359G0 = new Paint.FontMetrics();
        this.f23360H0 = new RectF();
        this.f23361I0 = new PointF();
        this.f23362J0 = new Path();
        this.f23372T0 = 255;
        this.f23378X0 = PorterDuff.Mode.SRC_IN;
        this.f23386b1 = new WeakReference(null);
        m3234R(context);
        this.f23356D0 = context;
        C5478i c5478i = new C5478i(this);
        this.f23363K0 = c5478i;
        this.f23389d0 = "";
        c5478i.m27220f().density = context.getResources().getDisplayMetrics().density;
        this.f23358F0 = null;
        int[] iArr = f23351g1;
        setState(iArr);
        m26827y2(iArr);
        this.f23390d1 = true;
        f23352h1.setTint(-1);
    }

    /* JADX INFO: renamed from: A0 */
    private void m26686A0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m26707d3()) {
            float f9 = this.f23355C0 + this.f23354B0 + this.f23402n0 + this.f23353A0 + this.f23414z0;
            if (AbstractC0746a.m3514f(this) == 0) {
                float f10 = rect.right;
                rectF.right = f10;
                rectF.left = f10 - f9;
            } else {
                int i8 = rect.left;
                rectF.left = i8;
                rectF.right = i8 + f9;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* JADX INFO: renamed from: C0 */
    private void m26687C0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.f23389d0 != null) {
            float fM26824x0 = this.f23410v0 + m26824x0() + this.f23413y0;
            float fM26722B0 = this.f23355C0 + m26722B0() + this.f23414z0;
            if (AbstractC0746a.m3514f(this) == 0) {
                rectF.left = rect.left + fM26824x0;
                rectF.right = rect.right - fM26722B0;
            } else {
                rectF.left = rect.left + fM26722B0;
                rectF.right = rect.right - fM26824x0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* JADX INFO: renamed from: D0 */
    private float m26688D0() {
        this.f23363K0.m27220f().getFontMetrics(this.f23359G0);
        Paint.FontMetrics fontMetrics = this.f23359G0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* JADX INFO: renamed from: D1 */
    private static boolean m26689D1(C0344e c0344e) {
        return (c0344e == null || c0344e.m1419k() == null || !c0344e.m1419k().isStateful()) ? false : true;
    }

    /* JADX INFO: renamed from: E1 */
    private static boolean m26690E1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: F0 */
    private boolean m26691F0() {
        return this.f23405q0 && this.f23406r0 != null && this.f23404p0;
    }

    /* JADX INFO: renamed from: F1 */
    private static boolean m26692F1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* JADX INFO: renamed from: G0 */
    public static C5423a m26693G0(Context context, AttributeSet attributeSet, int i8, int i9) {
        C5423a c5423a = new C5423a(context, attributeSet, i8, i9);
        c5423a.m26694G1(attributeSet, i8, i9);
        return c5423a;
    }

    /* JADX INFO: renamed from: G1 */
    private void m26694G1(AttributeSet attributeSet, int i8, int i9) {
        TypedArray typedArrayM27233h = AbstractC5480k.m27233h(this.f23356D0, attributeSet, AbstractC6960j.f30337K, i8, i9, new int[0]);
        this.f23394f1 = typedArrayM27233h.hasValue(AbstractC6960j.f30595x0);
        m26713o2(AbstractC0342c.m1399a(this.f23356D0, typedArrayM27233h, AbstractC6960j.f30497j0));
        m26756S1(AbstractC0342c.m1399a(this.f23356D0, typedArrayM27233h, AbstractC6960j.f30409W));
        m26794g2(typedArrayM27233h.getDimension(AbstractC6960j.f30462e0, 0.0f));
        if (typedArrayM27233h.hasValue(AbstractC6960j.f30415X)) {
            m26762U1(typedArrayM27233h.getDimension(AbstractC6960j.f30415X, 0.0f));
        }
        m26801k2(AbstractC0342c.m1399a(this.f23356D0, typedArrayM27233h, AbstractC6960j.f30483h0));
        m26804m2(typedArrayM27233h.getDimension(AbstractC6960j.f30490i0, 0.0f));
        m26742M2(AbstractC0342c.m1399a(this.f23356D0, typedArrayM27233h, AbstractC6960j.f30588w0));
        m26754R2(typedArrayM27233h.getText(AbstractC6960j.f30367P));
        C0344e c0344eM1403e = AbstractC0342c.m1403e(this.f23356D0, typedArrayM27233h, AbstractC6960j.f30343L);
        c0344eM1403e.m1423q(typedArrayM27233h.getDimension(AbstractC6960j.f30349M, c0344eM1403e.m1420l()));
        if (Build.VERSION.SDK_INT >= 26) {
            int iM1402d = AbstractC0342c.m1402d(typedArrayM27233h, AbstractC6960j.f30560s0, AbstractC6960j.f30379R);
            if (typedArrayM27233h.hasValue(iM1402d)) {
                c0344eM1403e.m1421o(typedArrayM27233h.getString(iM1402d));
            }
        }
        m26757S2(c0344eM1403e);
        int i10 = typedArrayM27233h.getInt(AbstractC6960j.f30355N, 0);
        if (i10 == 1) {
            m26727D2(TextUtils.TruncateAt.START);
        } else if (i10 == 2) {
            m26727D2(TextUtils.TruncateAt.MIDDLE);
        } else if (i10 == 3) {
            m26727D2(TextUtils.TruncateAt.END);
        }
        m26792f2(typedArrayM27233h.getBoolean(AbstractC6960j.f30455d0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            m26792f2(typedArrayM27233h.getBoolean(AbstractC6960j.f30434a0, false));
        }
        m26774Y1(AbstractC0342c.m1401c(this.f23356D0, typedArrayM27233h, AbstractC6960j.f30427Z));
        if (typedArrayM27233h.hasValue(AbstractC6960j.f30448c0)) {
            m26786c2(AbstractC0342c.m1399a(this.f23356D0, typedArrayM27233h, AbstractC6960j.f30448c0));
        }
        m26781a2(typedArrayM27233h.getDimension(AbstractC6960j.f30441b0, -1.0f));
        m26724B2(typedArrayM27233h.getBoolean(AbstractC6960j.f30546q0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            m26724B2(typedArrayM27233h.getBoolean(AbstractC6960j.f30511l0, false));
        }
        m26809p2(AbstractC0342c.m1401c(this.f23356D0, typedArrayM27233h, AbstractC6960j.f30504k0));
        m26828z2(AbstractC0342c.m1399a(this.f23356D0, typedArrayM27233h, AbstractC6960j.f30539p0));
        m26819u2(typedArrayM27233h.getDimension(AbstractC6960j.f30525n0, 0.0f));
        m26737K1(typedArrayM27233h.getBoolean(AbstractC6960j.f30373Q, false));
        m26753R1(typedArrayM27233h.getBoolean(AbstractC6960j.f30403V, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            m26753R1(typedArrayM27233h.getBoolean(AbstractC6960j.f30391T, false));
        }
        m26741M1(AbstractC0342c.m1401c(this.f23356D0, typedArrayM27233h, AbstractC6960j.f30385S));
        if (typedArrayM27233h.hasValue(AbstractC6960j.f30397U)) {
            m26745O1(AbstractC0342c.m1399a(this.f23356D0, typedArrayM27233h, AbstractC6960j.f30397U));
        }
        m26748P2(C7135c.m33634b(this.f23356D0, typedArrayM27233h, AbstractC6960j.f30602y0));
        m26730F2(C7135c.m33634b(this.f23356D0, typedArrayM27233h, AbstractC6960j.f30567t0));
        m26798i2(typedArrayM27233h.getDimension(AbstractC6960j.f30476g0, 0.0f));
        m26736J2(typedArrayM27233h.getDimension(AbstractC6960j.f30581v0, 0.0f));
        m26733H2(typedArrayM27233h.getDimension(AbstractC6960j.f30574u0, 0.0f));
        m26772X2(typedArrayM27233h.getDimension(AbstractC6960j.f30268A0, 0.0f));
        m26763U2(typedArrayM27233h.getDimension(AbstractC6960j.f30609z0, 0.0f));
        m26823w2(typedArrayM27233h.getDimension(AbstractC6960j.f30532o0, 0.0f));
        m26813r2(typedArrayM27233h.getDimension(AbstractC6960j.f30518m0, 0.0f));
        m26768W1(typedArrayM27233h.getDimension(AbstractC6960j.f30421Y, 0.0f));
        m26740L2(typedArrayM27233h.getDimensionPixelSize(AbstractC6960j.f30361O, Integer.MAX_VALUE));
        typedArrayM27233h.recycle();
    }

    /* JADX INFO: renamed from: H0 */
    private void m26695H0(Canvas canvas, Rect rect) {
        if (m26705b3()) {
            m26715w0(rect, this.f23360H0);
            RectF rectF = this.f23360H0;
            float f9 = rectF.left;
            float f10 = rectF.top;
            canvas.translate(f9, f10);
            this.f23406r0.setBounds(0, 0, (int) this.f23360H0.width(), (int) this.f23360H0.height());
            this.f23406r0.draw(canvas);
            canvas.translate(-f9, -f10);
        }
    }

    /* JADX INFO: renamed from: I0 */
    private void m26696I0(Canvas canvas, Rect rect) {
        if (this.f23394f1) {
            return;
        }
        this.f23357E0.setColor(this.f23365M0);
        this.f23357E0.setStyle(Paint.Style.FILL);
        this.f23357E0.setColorFilter(m26716x1());
        this.f23360H0.set(rect);
        canvas.drawRoundRect(this.f23360H0, m26758T0(), m26758T0(), this.f23357E0);
    }

    /* JADX INFO: renamed from: I1 */
    private boolean m26697I1(int[] iArr, int[] iArr2) {
        boolean z8;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f23375W;
        int iM3253r = m3253r(colorStateList != null ? colorStateList.getColorForState(iArr, this.f23364L0) : 0);
        boolean state = true;
        if (this.f23364L0 != iM3253r) {
            this.f23364L0 = iM3253r;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.f23377X;
        int iM3253r2 = m3253r(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f23365M0) : 0);
        if (this.f23365M0 != iM3253r2) {
            this.f23365M0 = iM3253r2;
            zOnStateChange = true;
        }
        int iM36089i = AbstractC7778a.m36089i(iM3253r, iM3253r2);
        if ((this.f23366N0 != iM36089i) | (m3223C() == null)) {
            this.f23366N0 = iM36089i;
            m3241d0(ColorStateList.valueOf(iM36089i));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f23383a0;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f23367O0) : 0;
        if (this.f23367O0 != colorForState) {
            this.f23367O0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.f23384a1 == null || !AbstractC0408a.m1884b(iArr)) ? 0 : this.f23384a1.getColorForState(iArr, this.f23368P0);
        if (this.f23368P0 != colorForState2) {
            this.f23368P0 = colorForState2;
            if (this.f23382Z0) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.f23363K0.m27219e() == null || this.f23363K0.m27219e().m1419k() == null) ? 0 : this.f23363K0.m27219e().m1419k().getColorForState(iArr, this.f23369Q0);
        if (this.f23369Q0 != colorForState3) {
            this.f23369Q0 = colorForState3;
            zOnStateChange = true;
        }
        boolean z9 = m26719z1(getState(), R.attr.state_checked) && this.f23404p0;
        if (this.f23370R0 == z9 || this.f23406r0 == null) {
            z8 = false;
        } else {
            float fM26824x0 = m26824x0();
            this.f23370R0 = z9;
            if (fM26824x0 != m26824x0()) {
                zOnStateChange = true;
                z8 = true;
            } else {
                z8 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.f23376W0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f23371S0) : 0;
        if (this.f23371S0 != colorForState4) {
            this.f23371S0 = colorForState4;
            this.f23374V0 = AbstractC5457d.m27007c(this, this.f23376W0, this.f23378X0);
        } else {
            state = zOnStateChange;
        }
        if (m26692F1(this.f23393f0)) {
            state |= this.f23393f0.setState(iArr);
        }
        if (m26692F1(this.f23406r0)) {
            state |= this.f23406r0.setState(iArr);
        }
        if (m26692F1(this.f23399k0)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f23399k0.setState(iArr3);
        }
        if (m26692F1(this.f23400l0)) {
            state |= this.f23400l0.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z8) {
            m26732H1();
        }
        return state;
    }

    /* JADX INFO: renamed from: J0 */
    private void m26698J0(Canvas canvas, Rect rect) {
        if (m26706c3()) {
            m26715w0(rect, this.f23360H0);
            RectF rectF = this.f23360H0;
            float f9 = rectF.left;
            float f10 = rectF.top;
            canvas.translate(f9, f10);
            this.f23393f0.setBounds(0, 0, (int) this.f23360H0.width(), (int) this.f23360H0.height());
            this.f23393f0.draw(canvas);
            canvas.translate(-f9, -f10);
        }
    }

    /* JADX INFO: renamed from: K0 */
    private void m26699K0(Canvas canvas, Rect rect) {
        if (this.f23385b0 <= 0.0f || this.f23394f1) {
            return;
        }
        this.f23357E0.setColor(this.f23367O0);
        this.f23357E0.setStyle(Paint.Style.STROKE);
        if (!this.f23394f1) {
            this.f23357E0.setColorFilter(m26716x1());
        }
        RectF rectF = this.f23360H0;
        float f9 = rect.left;
        float f10 = this.f23385b0;
        rectF.set(f9 + (f10 / 2.0f), rect.top + (f10 / 2.0f), rect.right - (f10 / 2.0f), rect.bottom - (f10 / 2.0f));
        float f11 = this.f23381Z - (this.f23385b0 / 2.0f);
        canvas.drawRoundRect(this.f23360H0, f11, f11, this.f23357E0);
    }

    /* JADX INFO: renamed from: L0 */
    private void m26700L0(Canvas canvas, Rect rect) {
        if (this.f23394f1) {
            return;
        }
        this.f23357E0.setColor(this.f23364L0);
        this.f23357E0.setStyle(Paint.Style.FILL);
        this.f23360H0.set(rect);
        canvas.drawRoundRect(this.f23360H0, m26758T0(), m26758T0(), this.f23357E0);
    }

    /* JADX INFO: renamed from: M0 */
    private void m26701M0(Canvas canvas, Rect rect) {
        if (m26707d3()) {
            m26718z0(rect, this.f23360H0);
            RectF rectF = this.f23360H0;
            float f9 = rectF.left;
            float f10 = rectF.top;
            canvas.translate(f9, f10);
            this.f23399k0.setBounds(0, 0, (int) this.f23360H0.width(), (int) this.f23360H0.height());
            this.f23400l0.setBounds(this.f23399k0.getBounds());
            this.f23400l0.jumpToCurrentState();
            this.f23400l0.draw(canvas);
            canvas.translate(-f9, -f10);
        }
    }

    /* JADX INFO: renamed from: N0 */
    private void m26702N0(Canvas canvas, Rect rect) {
        this.f23357E0.setColor(this.f23368P0);
        this.f23357E0.setStyle(Paint.Style.FILL);
        this.f23360H0.set(rect);
        if (!this.f23394f1) {
            canvas.drawRoundRect(this.f23360H0, m26758T0(), m26758T0(), this.f23357E0);
        } else {
            m3248l(new RectF(rect), this.f23362J0);
            super.m3254w(canvas, this.f23357E0, this.f23362J0, m3256y());
        }
    }

    /* JADX INFO: renamed from: O0 */
    private void m26703O0(Canvas canvas, Rect rect) {
        Canvas canvas2;
        Paint paint = this.f23358F0;
        if (paint != null) {
            paint.setColor(AbstractC0577c.m2717p(-16777216, 127));
            canvas.drawRect(rect, this.f23358F0);
            if (m26706c3() || m26705b3()) {
                m26715w0(rect, this.f23360H0);
                canvas.drawRect(this.f23360H0, this.f23358F0);
            }
            if (this.f23389d0 != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f23358F0);
            } else {
                canvas2 = canvas;
            }
            if (m26707d3()) {
                m26718z0(rect, this.f23360H0);
                canvas2.drawRect(this.f23360H0, this.f23358F0);
            }
            this.f23358F0.setColor(AbstractC0577c.m2717p(-65536, 127));
            m26717y0(rect, this.f23360H0);
            canvas2.drawRect(this.f23360H0, this.f23358F0);
            this.f23358F0.setColor(AbstractC0577c.m2717p(-16711936, 127));
            m26686A0(rect, this.f23360H0);
            canvas2.drawRect(this.f23360H0, this.f23358F0);
        }
    }

    /* JADX INFO: renamed from: P0 */
    private void m26704P0(Canvas canvas, Rect rect) {
        if (this.f23389d0 != null) {
            Paint.Align alignM26728E0 = m26728E0(rect, this.f23361I0);
            m26687C0(rect, this.f23360H0);
            if (this.f23363K0.m27219e() != null) {
                this.f23363K0.m27220f().drawableState = getState();
                this.f23363K0.m27225l(this.f23356D0);
            }
            this.f23363K0.m27220f().setTextAlign(alignM26728E0);
            int iSave = 0;
            boolean z8 = Math.round(this.f23363K0.m27221g(m26816t1().toString())) > Math.round(this.f23360H0.width());
            if (z8) {
                iSave = canvas.save();
                canvas.clipRect(this.f23360H0);
            }
            CharSequence charSequenceEllipsize = this.f23389d0;
            if (z8 && this.f23388c1 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f23363K0.m27220f(), this.f23360H0.width(), this.f23388c1);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.f23361I0;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.f23363K0.m27220f());
            if (z8) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* JADX INFO: renamed from: b3 */
    private boolean m26705b3() {
        return this.f23405q0 && this.f23406r0 != null && this.f23370R0;
    }

    /* JADX INFO: renamed from: c3 */
    private boolean m26706c3() {
        return this.f23391e0 && this.f23393f0 != null;
    }

    /* JADX INFO: renamed from: d3 */
    private boolean m26707d3() {
        return this.f23398j0 && this.f23399k0 != null;
    }

    /* JADX INFO: renamed from: e3 */
    private void m26708e3(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* JADX INFO: renamed from: f3 */
    private void m26709f3() {
        this.f23384a1 = this.f23382Z0 ? AbstractC0408a.m1883a(this.f23387c0) : null;
    }

    /* JADX INFO: renamed from: g3 */
    private void m26710g3() {
        RippleDrawable rippleDrawable = new RippleDrawable(AbstractC0408a.m1883a(m26812r1()), this.f23399k0, f23352h1);
        FocusRingDrawable.m27053u(this.f23356D0, rippleDrawable);
        this.f23400l0 = rippleDrawable;
    }

    /* JADX INFO: renamed from: k1 */
    private float m26711k1() {
        Drawable drawable = this.f23370R0 ? this.f23406r0 : this.f23393f0;
        float fCeil = this.f23396h0;
        if (fCeil <= 0.0f && drawable != null) {
            fCeil = (float) Math.ceil(AbstractC5483n.m27243c(this.f23356D0, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    /* JADX INFO: renamed from: l1 */
    private float m26712l1() {
        Drawable drawable = this.f23370R0 ? this.f23406r0 : this.f23393f0;
        float f9 = this.f23396h0;
        return (f9 > 0.0f || drawable == null) ? f9 : drawable.getIntrinsicWidth();
    }

    /* JADX INFO: renamed from: o2 */
    private void m26713o2(ColorStateList colorStateList) {
        if (this.f23375W != colorStateList) {
            this.f23375W = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: v0 */
    private void m26714v0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        AbstractC0746a.m3521m(drawable, AbstractC0746a.m3514f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f23399k0) {
            drawable.setTintList(this.f23401m0);
            if (drawable.isStateful()) {
                drawable.setState(m26795h1());
                return;
            }
            return;
        }
        Drawable drawable2 = this.f23393f0;
        if (drawable == drawable2 && this.f23397i0) {
            drawable2.setTintList(this.f23395g0);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    /* JADX INFO: renamed from: w0 */
    private void m26715w0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m26706c3() || m26705b3()) {
            float f9 = this.f23410v0 + this.f23411w0;
            float fM26712l1 = m26712l1();
            if (AbstractC0746a.m3514f(this) == 0) {
                float f10 = rect.left + f9;
                rectF.left = f10;
                rectF.right = f10 + fM26712l1;
            } else {
                float f11 = rect.right - f9;
                rectF.right = f11;
                rectF.left = f11 - fM26712l1;
            }
            float fM26711k1 = m26711k1();
            float fExactCenterY = rect.exactCenterY() - (fM26711k1 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fM26711k1;
        }
    }

    /* JADX INFO: renamed from: x1 */
    private ColorFilter m26716x1() {
        ColorFilter colorFilter = this.f23373U0;
        return colorFilter != null ? colorFilter : this.f23374V0;
    }

    /* JADX INFO: renamed from: y0 */
    private void m26717y0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (m26707d3()) {
            float f9 = this.f23355C0 + this.f23354B0 + this.f23402n0 + this.f23353A0 + this.f23414z0;
            if (AbstractC0746a.m3514f(this) == 0) {
                rectF.right = rect.right - f9;
            } else {
                rectF.left = rect.left + f9;
            }
        }
    }

    /* JADX INFO: renamed from: z0 */
    private void m26718z0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (m26707d3()) {
            float f9 = this.f23355C0 + this.f23354B0;
            if (AbstractC0746a.m3514f(this) == 0) {
                float f10 = rect.right - f9;
                rectF.right = f10;
                rectF.left = f10 - this.f23402n0;
            } else {
                float f11 = rect.left + f9;
                rectF.left = f11;
                rectF.right = f11 + this.f23402n0;
            }
            float fExactCenterY = rect.exactCenterY();
            float f12 = this.f23402n0;
            float f13 = fExactCenterY - (f12 / 2.0f);
            rectF.top = f13;
            rectF.bottom = f13 + f12;
        }
    }

    /* JADX INFO: renamed from: z1 */
    private static boolean m26719z1(int[] iArr, int i8) {
        if (iArr == null) {
            return false;
        }
        for (int i9 : iArr) {
            if (i9 == i8) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: A1 */
    public boolean m26720A1() {
        return this.f23404p0;
    }

    /* JADX INFO: renamed from: A2 */
    public void m26721A2(int i8) {
        m26828z2(AbstractC6285a.m31209a(this.f23356D0, i8));
    }

    /* JADX INFO: renamed from: B0 */
    float m26722B0() {
        if (m26707d3()) {
            return this.f23353A0 + this.f23402n0 + this.f23354B0;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: B1 */
    public boolean m26723B1() {
        return m26692F1(this.f23399k0);
    }

    /* JADX INFO: renamed from: B2 */
    public void m26724B2(boolean z8) {
        if (this.f23398j0 != z8) {
            boolean zM26707d3 = m26707d3();
            this.f23398j0 = z8;
            boolean zM26707d4 = m26707d3();
            if (zM26707d3 != zM26707d4) {
                if (zM26707d4) {
                    m26714v0(this.f23399k0);
                } else {
                    m26708e3(this.f23399k0);
                }
                invalidateSelf();
                m26732H1();
            }
        }
    }

    /* JADX INFO: renamed from: C1 */
    public boolean m26725C1() {
        return this.f23398j0;
    }

    /* JADX INFO: renamed from: C2 */
    public void m26726C2(a aVar) {
        this.f23386b1 = new WeakReference(aVar);
    }

    /* JADX INFO: renamed from: D2 */
    public void m26727D2(TextUtils.TruncateAt truncateAt) {
        this.f23388c1 = truncateAt;
    }

    /* JADX INFO: renamed from: E0 */
    Paint.Align m26728E0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f23389d0 != null) {
            float fM26824x0 = this.f23410v0 + m26824x0() + this.f23413y0;
            if (AbstractC0746a.m3514f(this) == 0) {
                pointF.x = rect.left + fM26824x0;
            } else {
                pointF.x = rect.right - fM26824x0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - m26688D0();
        }
        return align;
    }

    /* JADX INFO: renamed from: E2 */
    public void m26729E2(String str) {
        C0344e c0344eM26818u1 = m26818u1();
        if (c0344eM26818u1 == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        c0344eM26818u1.m1421o(str);
    }

    /* JADX INFO: renamed from: F2 */
    public void m26730F2(C7135c c7135c) {
        this.f23409u0 = c7135c;
    }

    /* JADX INFO: renamed from: G2 */
    public void m26731G2(int i8) {
        m26730F2(C7135c.m33635c(this.f23356D0, i8));
    }

    /* JADX INFO: renamed from: H1 */
    protected void m26732H1() {
        a aVar = (a) this.f23386b1.get();
        if (aVar != null) {
            aVar.mo26680a();
        }
    }

    /* JADX INFO: renamed from: H2 */
    public void m26733H2(float f9) {
        if (this.f23412x0 != f9) {
            float fM26824x0 = m26824x0();
            this.f23412x0 = f9;
            float fM26824x1 = m26824x0();
            invalidateSelf();
            if (fM26824x0 != fM26824x1) {
                m26732H1();
            }
        }
    }

    /* JADX INFO: renamed from: I2 */
    public void m26734I2(int i8) {
        m26733H2(this.f23356D0.getResources().getDimension(i8));
    }

    /* JADX INFO: renamed from: J1 */
    boolean m26735J1(boolean z8) {
        if (this.f23399k0 != null) {
            return m26827y2(z8 ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : f23351g1);
        }
        return false;
    }

    /* JADX INFO: renamed from: J2 */
    public void m26736J2(float f9) {
        if (this.f23411w0 != f9) {
            float fM26824x0 = m26824x0();
            this.f23411w0 = f9;
            float fM26824x1 = m26824x0();
            invalidateSelf();
            if (fM26824x0 != fM26824x1) {
                m26732H1();
            }
        }
    }

    /* JADX INFO: renamed from: K1 */
    public void m26737K1(boolean z8) {
        if (this.f23404p0 != z8) {
            this.f23404p0 = z8;
            float fM26824x0 = m26824x0();
            if (!z8 && this.f23370R0) {
                this.f23370R0 = false;
            }
            float fM26824x1 = m26824x0();
            invalidateSelf();
            if (fM26824x0 != fM26824x1) {
                m26732H1();
            }
        }
    }

    /* JADX INFO: renamed from: K2 */
    public void m26738K2(int i8) {
        m26736J2(this.f23356D0.getResources().getDimension(i8));
    }

    /* JADX INFO: renamed from: L1 */
    public void m26739L1(int i8) {
        m26737K1(this.f23356D0.getResources().getBoolean(i8));
    }

    /* JADX INFO: renamed from: L2 */
    public void m26740L2(int i8) {
        this.f23392e1 = i8;
    }

    /* JADX INFO: renamed from: M1 */
    public void m26741M1(Drawable drawable) {
        if (this.f23406r0 != drawable) {
            float fM26824x0 = m26824x0();
            this.f23406r0 = drawable;
            float fM26824x1 = m26824x0();
            m26708e3(this.f23406r0);
            m26714v0(this.f23406r0);
            invalidateSelf();
            if (fM26824x0 != fM26824x1) {
                m26732H1();
            }
        }
    }

    /* JADX INFO: renamed from: M2 */
    public void m26742M2(ColorStateList colorStateList) {
        if (this.f23387c0 != colorStateList) {
            this.f23387c0 = colorStateList;
            m26709f3();
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: N1 */
    public void m26743N1(int i8) {
        m26741M1(AbstractC6285a.m31210b(this.f23356D0, i8));
    }

    /* JADX INFO: renamed from: N2 */
    public void m26744N2(int i8) {
        m26742M2(AbstractC6285a.m31209a(this.f23356D0, i8));
    }

    /* JADX INFO: renamed from: O1 */
    public void m26745O1(ColorStateList colorStateList) {
        if (this.f23407s0 != colorStateList) {
            this.f23407s0 = colorStateList;
            if (m26691F0()) {
                this.f23406r0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: O2 */
    void m26746O2(boolean z8) {
        this.f23390d1 = z8;
    }

    /* JADX INFO: renamed from: P1 */
    public void m26747P1(int i8) {
        m26745O1(AbstractC6285a.m31209a(this.f23356D0, i8));
    }

    /* JADX INFO: renamed from: P2 */
    public void m26748P2(C7135c c7135c) {
        this.f23408t0 = c7135c;
    }

    /* JADX INFO: renamed from: Q0 */
    public Drawable m26749Q0() {
        return this.f23406r0;
    }

    /* JADX INFO: renamed from: Q1 */
    public void m26750Q1(int i8) {
        m26753R1(this.f23356D0.getResources().getBoolean(i8));
    }

    /* JADX INFO: renamed from: Q2 */
    public void m26751Q2(int i8) {
        m26748P2(C7135c.m33635c(this.f23356D0, i8));
    }

    /* JADX INFO: renamed from: R0 */
    public ColorStateList m26752R0() {
        return this.f23407s0;
    }

    /* JADX INFO: renamed from: R1 */
    public void m26753R1(boolean z8) {
        if (this.f23405q0 != z8) {
            boolean zM26705b3 = m26705b3();
            this.f23405q0 = z8;
            boolean zM26705b4 = m26705b3();
            if (zM26705b3 != zM26705b4) {
                if (zM26705b4) {
                    m26714v0(this.f23406r0);
                } else {
                    m26708e3(this.f23406r0);
                }
                invalidateSelf();
                m26732H1();
            }
        }
    }

    /* JADX INFO: renamed from: R2 */
    public void m26754R2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.f23389d0, charSequence)) {
            return;
        }
        this.f23389d0 = charSequence;
        this.f23363K0.m27224k(true);
        invalidateSelf();
        m26732H1();
    }

    /* JADX INFO: renamed from: S0 */
    public ColorStateList m26755S0() {
        return this.f23377X;
    }

    /* JADX INFO: renamed from: S1 */
    public void m26756S1(ColorStateList colorStateList) {
        if (this.f23377X != colorStateList) {
            this.f23377X = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: S2 */
    public void m26757S2(C0344e c0344e) {
        this.f23363K0.m27223j(c0344e, this.f23356D0);
    }

    /* JADX INFO: renamed from: T0 */
    public float m26758T0() {
        return this.f23394f1 ? m3230K() : this.f23381Z;
    }

    /* JADX INFO: renamed from: T1 */
    public void m26759T1(int i8) {
        m26756S1(AbstractC6285a.m31209a(this.f23356D0, i8));
    }

    /* JADX INFO: renamed from: T2 */
    public void m26760T2(int i8) {
        m26757S2(new C0344e(this.f23356D0, i8));
    }

    /* JADX INFO: renamed from: U0 */
    public float m26761U0() {
        return this.f23355C0;
    }

    /* JADX INFO: renamed from: U1 */
    public void m26762U1(float f9) {
        if (this.f23381Z != f9) {
            this.f23381Z = f9;
            setShapeAppearanceModel(m3229I().mo3273a(f9));
        }
    }

    /* JADX INFO: renamed from: U2 */
    public void m26763U2(float f9) {
        if (this.f23414z0 != f9) {
            this.f23414z0 = f9;
            invalidateSelf();
            m26732H1();
        }
    }

    /* JADX INFO: renamed from: V0 */
    public Drawable m26764V0() {
        Drawable drawable = this.f23393f0;
        if (drawable != null) {
            return AbstractC0746a.m3525q(drawable);
        }
        return null;
    }

    /* JADX INFO: renamed from: V1 */
    public void m26765V1(int i8) {
        m26762U1(this.f23356D0.getResources().getDimension(i8));
    }

    /* JADX INFO: renamed from: V2 */
    public void m26766V2(int i8) {
        m26763U2(this.f23356D0.getResources().getDimension(i8));
    }

    /* JADX INFO: renamed from: W0 */
    public float m26767W0() {
        return this.f23396h0;
    }

    /* JADX INFO: renamed from: W1 */
    public void m26768W1(float f9) {
        if (this.f23355C0 != f9) {
            this.f23355C0 = f9;
            invalidateSelf();
            m26732H1();
        }
    }

    /* JADX INFO: renamed from: W2 */
    public void m26769W2(float f9) {
        C0344e c0344eM26818u1 = m26818u1();
        if (c0344eM26818u1 != null) {
            c0344eM26818u1.m1423q(f9);
            this.f23363K0.m27220f().setTextSize(f9);
            mo26779a();
        }
    }

    /* JADX INFO: renamed from: X0 */
    public ColorStateList m26770X0() {
        return this.f23395g0;
    }

    /* JADX INFO: renamed from: X1 */
    public void m26771X1(int i8) {
        m26768W1(this.f23356D0.getResources().getDimension(i8));
    }

    /* JADX INFO: renamed from: X2 */
    public void m26772X2(float f9) {
        if (this.f23413y0 != f9) {
            this.f23413y0 = f9;
            invalidateSelf();
            m26732H1();
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public float m26773Y0() {
        return this.f23379Y;
    }

    /* JADX INFO: renamed from: Y1 */
    public void m26774Y1(Drawable drawable) {
        Drawable drawableM26764V0 = m26764V0();
        if (drawableM26764V0 != drawable) {
            float fM26824x0 = m26824x0();
            this.f23393f0 = drawable != null ? AbstractC0746a.m3526r(drawable).mutate() : null;
            float fM26824x1 = m26824x0();
            m26708e3(drawableM26764V0);
            if (m26706c3()) {
                m26714v0(this.f23393f0);
            }
            invalidateSelf();
            if (fM26824x0 != fM26824x1) {
                m26732H1();
            }
        }
    }

    /* JADX INFO: renamed from: Y2 */
    public void m26775Y2(int i8) {
        m26772X2(this.f23356D0.getResources().getDimension(i8));
    }

    /* JADX INFO: renamed from: Z0 */
    public float m26776Z0() {
        return this.f23410v0;
    }

    /* JADX INFO: renamed from: Z1 */
    public void m26777Z1(int i8) {
        m26774Y1(AbstractC6285a.m31210b(this.f23356D0, i8));
    }

    /* JADX INFO: renamed from: Z2 */
    public void m26778Z2(boolean z8) {
        if (this.f23382Z0 != z8) {
            this.f23382Z0 = z8;
            m26709f3();
            onStateChange(getState());
        }
    }

    @Override // com.google.android.material.internal.C5478i.b
    /* JADX INFO: renamed from: a */
    public void mo26779a() {
        m26732H1();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: a1 */
    public ColorStateList m26780a1() {
        return this.f23383a0;
    }

    /* JADX INFO: renamed from: a2 */
    public void m26781a2(float f9) {
        if (this.f23396h0 != f9) {
            float fM26824x0 = m26824x0();
            this.f23396h0 = f9;
            float fM26824x1 = m26824x0();
            invalidateSelf();
            if (fM26824x0 != fM26824x1) {
                m26732H1();
            }
        }
    }

    /* JADX INFO: renamed from: a3 */
    boolean m26782a3() {
        return this.f23390d1;
    }

    /* JADX INFO: renamed from: b1 */
    public float m26783b1() {
        return this.f23385b0;
    }

    /* JADX INFO: renamed from: b2 */
    public void m26784b2(int i8) {
        m26781a2(this.f23356D0.getResources().getDimension(i8));
    }

    /* JADX INFO: renamed from: c1 */
    public Drawable m26785c1() {
        Drawable drawable = this.f23399k0;
        if (drawable != null) {
            return AbstractC0746a.m3525q(drawable);
        }
        return null;
    }

    /* JADX INFO: renamed from: c2 */
    public void m26786c2(ColorStateList colorStateList) {
        this.f23397i0 = true;
        if (this.f23395g0 != colorStateList) {
            this.f23395g0 = colorStateList;
            if (m26706c3()) {
                this.f23393f0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: d1 */
    public CharSequence m26787d1() {
        return this.f23403o0;
    }

    /* JADX INFO: renamed from: d2 */
    public void m26788d2(int i8) {
        m26786c2(AbstractC6285a.m31209a(this.f23356D0, i8));
    }

    @Override // p059G4.C0718h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        int iM35028a;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i8 = this.f23372T0;
        if (i8 < 255) {
            canvas2 = canvas;
            iM35028a = AbstractC7431a.m35028a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i8);
        } else {
            canvas2 = canvas;
            iM35028a = 0;
        }
        m26700L0(canvas2, bounds);
        m26696I0(canvas2, bounds);
        if (this.f23394f1) {
            super.draw(canvas2);
        }
        m26699K0(canvas2, bounds);
        m26702N0(canvas2, bounds);
        m26698J0(canvas2, bounds);
        m26695H0(canvas2, bounds);
        if (this.f23390d1) {
            m26704P0(canvas2, bounds);
        }
        m26701M0(canvas2, bounds);
        m26703O0(canvas2, bounds);
        if (this.f23372T0 < 255) {
            canvas2.restoreToCount(iM35028a);
        }
    }

    /* JADX INFO: renamed from: e1 */
    public float m26789e1() {
        return this.f23354B0;
    }

    /* JADX INFO: renamed from: e2 */
    public void m26790e2(int i8) {
        m26792f2(this.f23356D0.getResources().getBoolean(i8));
    }

    /* JADX INFO: renamed from: f1 */
    public float m26791f1() {
        return this.f23402n0;
    }

    /* JADX INFO: renamed from: f2 */
    public void m26792f2(boolean z8) {
        if (this.f23391e0 != z8) {
            boolean zM26706c3 = m26706c3();
            this.f23391e0 = z8;
            boolean zM26706c4 = m26706c3();
            if (zM26706c3 != zM26706c4) {
                if (zM26706c4) {
                    m26714v0(this.f23393f0);
                } else {
                    m26708e3(this.f23393f0);
                }
                invalidateSelf();
                m26732H1();
            }
        }
    }

    /* JADX INFO: renamed from: g1 */
    public float m26793g1() {
        return this.f23353A0;
    }

    /* JADX INFO: renamed from: g2 */
    public void m26794g2(float f9) {
        if (this.f23379Y != f9) {
            this.f23379Y = f9;
            invalidateSelf();
            m26732H1();
        }
    }

    @Override // p059G4.C0718h, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f23372T0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f23373U0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f23379Y;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f23410v0 + m26824x0() + this.f23413y0 + this.f23363K0.m27221g(m26816t1().toString()) + this.f23414z0 + m26722B0() + this.f23355C0), this.f23392e1);
    }

    @Override // p059G4.C0718h, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // p059G4.C0718h, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Outline outline2;
        if (this.f23394f1) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f23381Z);
        } else {
            outline.setRoundRect(bounds, this.f23381Z);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    /* JADX INFO: renamed from: h1 */
    public int[] m26795h1() {
        return this.f23380Y0;
    }

    /* JADX INFO: renamed from: h2 */
    public void m26796h2(int i8) {
        m26794g2(this.f23356D0.getResources().getDimension(i8));
    }

    /* JADX INFO: renamed from: i1 */
    public ColorStateList m26797i1() {
        return this.f23401m0;
    }

    /* JADX INFO: renamed from: i2 */
    public void m26798i2(float f9) {
        if (this.f23410v0 != f9) {
            this.f23410v0 = f9;
            invalidateSelf();
            m26732H1();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // p059G4.C0718h, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (m26690E1(this.f23375W) || m26690E1(this.f23377X) || m26690E1(this.f23383a0)) {
            return true;
        }
        return (this.f23382Z0 && m26690E1(this.f23384a1)) || m26689D1(this.f23363K0.m27219e()) || m26691F0() || m26692F1(this.f23393f0) || m26692F1(this.f23406r0) || m26690E1(this.f23376W0);
    }

    /* JADX INFO: renamed from: j1 */
    public void m26799j1(RectF rectF) {
        m26686A0(getBounds(), rectF);
    }

    /* JADX INFO: renamed from: j2 */
    public void m26800j2(int i8) {
        m26798i2(this.f23356D0.getResources().getDimension(i8));
    }

    /* JADX INFO: renamed from: k2 */
    public void m26801k2(ColorStateList colorStateList) {
        if (this.f23383a0 != colorStateList) {
            this.f23383a0 = colorStateList;
            if (this.f23394f1) {
                m3251m0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: l2 */
    public void m26802l2(int i8) {
        m26801k2(AbstractC6285a.m31209a(this.f23356D0, i8));
    }

    /* JADX INFO: renamed from: m1 */
    public TextUtils.TruncateAt m26803m1() {
        return this.f23388c1;
    }

    /* JADX INFO: renamed from: m2 */
    public void m26804m2(float f9) {
        if (this.f23385b0 != f9) {
            this.f23385b0 = f9;
            this.f23357E0.setStrokeWidth(f9);
            if (this.f23394f1) {
                super.m3252n0(f9);
            }
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: n1 */
    public String m26805n1() {
        C0344e c0344eM26818u1 = m26818u1();
        if (c0344eM26818u1 == null || Build.VERSION.SDK_INT < 26) {
            return null;
        }
        return c0344eM26818u1.m1418i();
    }

    /* JADX INFO: renamed from: n2 */
    public void m26806n2(int i8) {
        m26804m2(this.f23356D0.getResources().getDimension(i8));
    }

    /* JADX INFO: renamed from: o1 */
    public C7135c m26807o1() {
        return this.f23409u0;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i8) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i8);
        if (m26706c3()) {
            zOnLayoutDirectionChanged |= AbstractC0746a.m3521m(this.f23393f0, i8);
        }
        if (m26705b3()) {
            zOnLayoutDirectionChanged |= AbstractC0746a.m3521m(this.f23406r0, i8);
        }
        if (m26707d3()) {
            zOnLayoutDirectionChanged |= AbstractC0746a.m3521m(this.f23399k0, i8);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i8) {
        boolean zOnLevelChange = super.onLevelChange(i8);
        if (m26706c3()) {
            zOnLevelChange |= this.f23393f0.setLevel(i8);
        }
        if (m26705b3()) {
            zOnLevelChange |= this.f23406r0.setLevel(i8);
        }
        if (m26707d3()) {
            zOnLevelChange |= this.f23399k0.setLevel(i8);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // p059G4.C0718h, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        if (this.f23394f1) {
            super.onStateChange(iArr);
        }
        return m26697I1(iArr, m26795h1());
    }

    /* JADX INFO: renamed from: p1 */
    public float m26808p1() {
        return this.f23412x0;
    }

    /* JADX INFO: renamed from: p2 */
    public void m26809p2(Drawable drawable) {
        Drawable drawableM26785c1 = m26785c1();
        if (drawableM26785c1 != drawable) {
            float fM26722B0 = m26722B0();
            this.f23399k0 = drawable != null ? AbstractC0746a.m3526r(drawable).mutate() : null;
            m26710g3();
            float fM26722B1 = m26722B0();
            m26708e3(drawableM26785c1);
            if (m26707d3()) {
                m26714v0(this.f23399k0);
            }
            invalidateSelf();
            if (fM26722B0 != fM26722B1) {
                m26732H1();
            }
        }
    }

    /* JADX INFO: renamed from: q1 */
    public float m26810q1() {
        return this.f23411w0;
    }

    /* JADX INFO: renamed from: q2 */
    public void m26811q2(CharSequence charSequence) {
        if (this.f23403o0 != charSequence) {
            this.f23403o0 = C1672a.m7946c().m7951h(charSequence);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: r1 */
    public ColorStateList m26812r1() {
        return this.f23387c0;
    }

    /* JADX INFO: renamed from: r2 */
    public void m26813r2(float f9) {
        if (this.f23354B0 != f9) {
            this.f23354B0 = f9;
            invalidateSelf();
            if (m26707d3()) {
                m26732H1();
            }
        }
    }

    /* JADX INFO: renamed from: s1 */
    public C7135c m26814s1() {
        return this.f23408t0;
    }

    /* JADX INFO: renamed from: s2 */
    public void m26815s2(int i8) {
        m26813r2(this.f23356D0.getResources().getDimension(i8));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j8) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j8);
        }
    }

    @Override // p059G4.C0718h, android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        if (this.f23372T0 != i8) {
            this.f23372T0 = i8;
            invalidateSelf();
        }
    }

    @Override // p059G4.C0718h, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f23373U0 != colorFilter) {
            this.f23373U0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // p059G4.C0718h, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f23376W0 != colorStateList) {
            this.f23376W0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // p059G4.C0718h, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f23378X0 != mode) {
            this.f23378X0 = mode;
            this.f23374V0 = AbstractC5457d.m27007c(this, this.f23376W0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z8, boolean z9) {
        boolean visible = super.setVisible(z8, z9);
        if (m26706c3()) {
            visible |= this.f23393f0.setVisible(z8, z9);
        }
        if (m26705b3()) {
            visible |= this.f23406r0.setVisible(z8, z9);
        }
        if (m26707d3()) {
            visible |= this.f23399k0.setVisible(z8, z9);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    /* JADX INFO: renamed from: t1 */
    public CharSequence m26816t1() {
        return this.f23389d0;
    }

    /* JADX INFO: renamed from: t2 */
    public void m26817t2(int i8) {
        m26809p2(AbstractC6285a.m31210b(this.f23356D0, i8));
    }

    /* JADX INFO: renamed from: u1 */
    public C0344e m26818u1() {
        return this.f23363K0.m27219e();
    }

    /* JADX INFO: renamed from: u2 */
    public void m26819u2(float f9) {
        if (this.f23402n0 != f9) {
            this.f23402n0 = f9;
            invalidateSelf();
            if (m26707d3()) {
                m26732H1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* JADX INFO: renamed from: v1 */
    public float m26820v1() {
        return this.f23414z0;
    }

    /* JADX INFO: renamed from: v2 */
    public void m26821v2(int i8) {
        m26819u2(this.f23356D0.getResources().getDimension(i8));
    }

    /* JADX INFO: renamed from: w1 */
    public float m26822w1() {
        return this.f23413y0;
    }

    /* JADX INFO: renamed from: w2 */
    public void m26823w2(float f9) {
        if (this.f23353A0 != f9) {
            this.f23353A0 = f9;
            invalidateSelf();
            if (m26707d3()) {
                m26732H1();
            }
        }
    }

    /* JADX INFO: renamed from: x0 */
    float m26824x0() {
        if (m26706c3() || m26705b3()) {
            return this.f23411w0 + m26712l1() + this.f23412x0;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: x2 */
    public void m26825x2(int i8) {
        m26823w2(this.f23356D0.getResources().getDimension(i8));
    }

    /* JADX INFO: renamed from: y1 */
    public boolean m26826y1() {
        return this.f23382Z0;
    }

    /* JADX INFO: renamed from: y2 */
    public boolean m26827y2(int[] iArr) {
        if (Arrays.equals(this.f23380Y0, iArr)) {
            return false;
        }
        this.f23380Y0 = iArr;
        if (m26707d3()) {
            return m26697I1(getState(), iArr);
        }
        return false;
    }

    /* JADX INFO: renamed from: z2 */
    public void m26828z2(ColorStateList colorStateList) {
        if (this.f23401m0 != colorStateList) {
            this.f23401m0 = colorStateList;
            if (m26707d3()) {
                this.f23399k0.setTintList(colorStateList);
            }
            onStateChange(getState());
        }
    }
}
