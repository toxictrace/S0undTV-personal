package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AbstractC3409h;
import com.google.android.material.chip.Chip;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.internal.AbstractC5480k;
import com.google.android.material.internal.InterfaceC5475f;
import java.util.List;
import p032D4.AbstractC0341b;
import p032D4.AbstractC0346g;
import p032D4.C0344e;
import p041E4.AbstractC0408a;
import p059G4.AbstractC0719i;
import p059G4.C0723m;
import p059G4.InterfaceC0726p;
import p077I4.AbstractC1137a;
import p135P.AbstractC1883a0;
import p144Q.C2031y;
import p198W.AbstractC2649a;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6958h;
import p395q4.AbstractC6959i;
import p395q4.AbstractC6960j;
import p404r4.C7135c;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class Chip extends AbstractC3409h implements C5423a.a, InterfaceC0726p, Checkable {

    /* JADX INFO: renamed from: J */
    private static final int f23326J = AbstractC6959i.f30261i;

    /* JADX INFO: renamed from: K */
    private static final Rect f23327K = new Rect();

    /* JADX INFO: renamed from: L */
    private static final int[] f23328L = {R.attr.state_selected};

    /* JADX INFO: renamed from: M */
    private static final int[] f23329M = {R.attr.state_checkable};

    /* JADX INFO: renamed from: A */
    private boolean f23330A;

    /* JADX INFO: renamed from: B */
    private int f23331B;

    /* JADX INFO: renamed from: C */
    private int f23332C;

    /* JADX INFO: renamed from: D */
    private CharSequence f23333D;

    /* JADX INFO: renamed from: E */
    private final C5422c f23334E;

    /* JADX INFO: renamed from: F */
    private boolean f23335F;

    /* JADX INFO: renamed from: G */
    private final Rect f23336G;

    /* JADX INFO: renamed from: H */
    private final RectF f23337H;

    /* JADX INFO: renamed from: I */
    private final AbstractC0346g f23338I;

    /* JADX INFO: renamed from: r */
    private C5423a f23339r;

    /* JADX INFO: renamed from: s */
    private InsetDrawable f23340s;

    /* JADX INFO: renamed from: t */
    private RippleDrawable f23341t;

    /* JADX INFO: renamed from: u */
    private View.OnClickListener f23342u;

    /* JADX INFO: renamed from: v */
    private CompoundButton.OnCheckedChangeListener f23343v;

    /* JADX INFO: renamed from: w */
    private boolean f23344w;

    /* JADX INFO: renamed from: x */
    private boolean f23345x;

    /* JADX INFO: renamed from: y */
    private boolean f23346y;

    /* JADX INFO: renamed from: z */
    private boolean f23347z;

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5421b extends ViewOutlineProvider {
        C5421b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (Chip.this.f23339r != null) {
                Chip.this.f23339r.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class C5422c extends AbstractC2649a {
        C5422c(Chip chip) {
            super(chip);
        }

        @Override // p198W.AbstractC2649a
        /* JADX INFO: renamed from: B */
        protected int mo12451B(float f9, float f10) {
            return (Chip.this.m26671n() && Chip.this.getCloseIconTouchBounds().contains(f9, f10)) ? 1 : 0;
        }

        @Override // p198W.AbstractC2649a
        /* JADX INFO: renamed from: C */
        protected void mo12452C(List list) {
            list.add(0);
            if (Chip.this.m26671n() && Chip.this.m26683s() && Chip.this.f23342u != null) {
                list.add(1);
            }
        }

        @Override // p198W.AbstractC2649a
        /* JADX INFO: renamed from: J */
        protected boolean mo12455J(int i8, int i9, Bundle bundle) {
            if (i9 != 16) {
                return false;
            }
            if (i8 == 0) {
                return Chip.this.performClick();
            }
            if (i8 == 1) {
                return Chip.this.m26684t();
            }
            return false;
        }

        @Override // p198W.AbstractC2649a
        /* JADX INFO: renamed from: M */
        protected void mo12458M(C2031y c2031y) {
            c2031y.m9572o0(Chip.this.m26682r());
            c2031y.m9577r0(Chip.this.isClickable());
            c2031y.m9575q0(Chip.this.getAccessibilityClassName());
            c2031y.m9538O0(Chip.this.getText());
        }

        @Override // p198W.AbstractC2649a
        /* JADX INFO: renamed from: N */
        protected void mo12459N(int i8, C2031y c2031y) {
            if (i8 != 1) {
                c2031y.m9582u0("");
                c2031y.m9568m0(Chip.f23327K);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                c2031y.m9582u0(closeIconContentDescription);
            } else {
                CharSequence text = Chip.this.getText();
                c2031y.m9582u0(Chip.this.getContext().getString(AbstractC6958h.f30238l, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            c2031y.m9568m0(Chip.this.getCloseIconTouchBoundsInt());
            c2031y.m9555b(C2031y.a.f8561i);
            c2031y.m9584v0(Chip.this.isEnabled());
            c2031y.m9575q0(Button.class.getName());
        }

        @Override // p198W.AbstractC2649a
        /* JADX INFO: renamed from: O */
        protected void mo12460O(int i8, boolean z8) {
            if (i8 == 1) {
                Chip.this.f23347z = z8;
            }
            if (Chip.this.f23339r.m26735J1(Chip.this.f23347z)) {
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6951a.f30071b);
    }

    /* JADX INFO: renamed from: A */
    private void m26657A() {
        C5423a c5423a;
        if (TextUtils.isEmpty(getText()) || (c5423a = this.f23339r) == null) {
            return;
        }
        int iM26761U0 = (int) (c5423a.m26761U0() + this.f23339r.m26820v1() + this.f23339r.m26722B0());
        int iM26776Z0 = (int) (this.f23339r.m26776Z0() + this.f23339r.m26822w1() + this.f23339r.m26824x0());
        if (this.f23340s != null) {
            Rect rect = new Rect();
            this.f23340s.getPadding(rect);
            iM26776Z0 += rect.left;
            iM26761U0 += rect.right;
        }
        setPaddingRelative(iM26776Z0, getPaddingTop(), iM26761U0, getPaddingBottom());
    }

    /* JADX INFO: renamed from: B */
    private void m26658B() {
        TextPaint paint = getPaint();
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            paint.drawableState = c5423a.getState();
        }
        C0344e textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.m1424r(getContext(), paint, this.f23338I);
        }
    }

    /* JADX INFO: renamed from: C */
    private void m26659C(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m26660b(Chip chip, CompoundButton compoundButton, boolean z8) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f23343v;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.f23337H.setEmpty();
        if (m26671n() && this.f23342u != null) {
            this.f23339r.m26799j1(this.f23337H);
        }
        return this.f23337H;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f23336G.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f23336G;
    }

    private C0344e getTextAppearance() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26818u1();
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    private void m26669k(C5423a c5423a) {
        c5423a.m26726C2(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    /* JADX INFO: renamed from: l */
    private int[] m26670l() {
        int IsEnabled = isEnabled() ? 1 : 0;
        int i8 = IsEnabled;
        if (this.f23347z) {
            i8 = IsEnabled + 1;
        }
        int i9 = i8;
        if (this.f23346y) {
            i9 = i8 + 1;
        }
        int i10 = i9;
        if (this.f23345x) {
            i10 = i9 + 1;
        }
        int i11 = i10;
        if (isChecked()) {
            i11 = i10 + 1;
        }
        int[] iArr = new int[i11];
        int i12 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i12 = 1;
        }
        if (this.f23347z) {
            iArr[i12] = 16842908;
            i12++;
        }
        if (this.f23346y) {
            iArr[i12] = 16843623;
            i12++;
        }
        if (this.f23345x) {
            iArr[i12] = 16842919;
            i12++;
        }
        if (isChecked()) {
            iArr[i12] = 16842913;
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public boolean m26671n() {
        C5423a c5423a = this.f23339r;
        return (c5423a == null || c5423a.m26785c1() == null) ? false : true;
    }

    /* JADX INFO: renamed from: o */
    private void m26672o(Context context, AttributeSet attributeSet, int i8) {
        TypedArray typedArrayM27233h = AbstractC5480k.m27233h(context, attributeSet, AbstractC6960j.f30337K, i8, f23326J, new int[0]);
        this.f23330A = typedArrayM27233h.getBoolean(AbstractC6960j.f30553r0, false);
        this.f23332C = (int) Math.ceil(typedArrayM27233h.getDimension(AbstractC6960j.f30469f0, AbstractC0341b.m1394i(context)));
        typedArrayM27233h.recycle();
    }

    /* JADX INFO: renamed from: p */
    private void m26673p() {
        setOutlineProvider(new C5421b());
    }

    /* JADX INFO: renamed from: q */
    private void m26674q(int i8, int i9, int i10, int i11) {
        this.f23340s = new InsetDrawable((Drawable) this.f23339r, i8, i9, i10, i11);
    }

    private void setCloseIconHovered(boolean z8) {
        if (this.f23346y != z8) {
            this.f23346y = z8;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z8) {
        if (this.f23345x != z8) {
            this.f23345x = z8;
            refreshDrawableState();
        }
    }

    /* JADX INFO: renamed from: u */
    private void m26675u() {
        if (this.f23340s != null) {
            this.f23340s = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            m26678y();
        }
    }

    /* JADX INFO: renamed from: w */
    private void m26676w(C5423a c5423a) {
        if (c5423a != null) {
            c5423a.m26726C2(null);
        }
    }

    /* JADX INFO: renamed from: x */
    private void m26677x() {
        if (m26671n() && m26683s() && this.f23342u != null) {
            AbstractC1883a0.m8991d0(this, this.f23334E);
            this.f23335F = true;
        } else {
            AbstractC1883a0.m8991d0(this, null);
            this.f23335F = false;
        }
    }

    /* JADX INFO: renamed from: y */
    private void m26678y() {
        m26679z();
    }

    /* JADX INFO: renamed from: z */
    private void m26679z() {
        RippleDrawable rippleDrawable = new RippleDrawable(AbstractC0408a.m1883a(this.f23339r.m26812r1()), getBackgroundDrawable(), null);
        FocusRingDrawable.m27054v(getContext(), rippleDrawable, this.f23339r);
        this.f23341t = rippleDrawable;
        this.f23339r.m26778Z2(false);
        setBackground(this.f23341t);
        m26657A();
    }

    @Override // com.google.android.material.chip.C5423a.a
    /* JADX INFO: renamed from: a */
    public void mo26680a() {
        m26681m(this.f23332C);
        requestLayout();
        invalidateOutline();
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.f23335F) {
            return this.f23334E.m12466v(motionEvent) || super.dispatchHoverEvent(motionEvent);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f23335F) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.f23334E.m12467w(keyEvent) || this.f23334E.m12450A() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AbstractC3409h, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C5423a c5423a = this.f23339r;
        if ((c5423a == null || !c5423a.m26723B1()) ? false : this.f23339r.m26827y2(m26670l())) {
            invalidate();
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f23333D)) {
            return this.f23333D;
        }
        if (!m26682r()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f23340s;
        return insetDrawable == null ? this.f23339r : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26749Q0();
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26752R0();
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26755S0();
        }
        return null;
    }

    public float getChipCornerRadius() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return Math.max(0.0f, c5423a.m26758T0());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f23339r;
    }

    public float getChipEndPadding() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26761U0();
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26764V0();
        }
        return null;
    }

    public float getChipIconSize() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26767W0();
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26770X0();
        }
        return null;
    }

    public float getChipMinHeight() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26773Y0();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26776Z0();
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26780a1();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26783b1();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26785c1();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26787d1();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26789e1();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26791f1();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26793g1();
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26797i1();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26803m1();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.f23335F && (this.f23334E.m12450A() == 1 || this.f23334E.m12468x() == 1)) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    @Override // android.widget.TextView
    public String getFontVariationSettings() {
        C5423a c5423a = this.f23339r;
        return c5423a != null ? c5423a.m26805n1() : super.getFontVariationSettings();
    }

    public C7135c getHideMotionSpec() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26807o1();
        }
        return null;
    }

    public float getIconEndPadding() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26808p1();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26810q1();
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26812r1();
        }
        return null;
    }

    public C0723m getShapeAppearanceModel() {
        return this.f23339r.m3229I();
    }

    public C7135c getShowMotionSpec() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26814s1();
        }
        return null;
    }

    public float getTextEndPadding() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26820v1();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            return c5423a.m26822w1();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: m */
    public boolean m26681m(int i8) {
        this.f23332C = i8;
        if (!m26685v()) {
            if (this.f23340s != null) {
                m26675u();
            } else {
                m26678y();
            }
            return false;
        }
        int iMax = Math.max(0, i8 - this.f23339r.getIntrinsicHeight());
        int iMax2 = Math.max(0, i8 - this.f23339r.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.f23340s != null) {
                m26675u();
            } else {
                m26678y();
            }
            return false;
        }
        int i9 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i10 = iMax > 0 ? iMax / 2 : 0;
        if (this.f23340s != null) {
            Rect rect = new Rect();
            this.f23340s.getPadding(rect);
            if (rect.top == i10 && rect.bottom == i10 && rect.left == i9 && rect.right == i9) {
                m26678y();
                return true;
            }
        }
        if (getMinHeight() != i8) {
            setMinHeight(i8);
        }
        if (getMinWidth() != i8) {
            setMinWidth(i8);
        }
        m26674q(i9, i10, i9, i10);
        m26678y();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC0719i.m3270f(this, this.f23339r);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i8) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i8 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f23328L);
        }
        if (m26682r()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f23329M);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z8, int i8, Rect rect) {
        super.onFocusChanged(z8, i8, rect);
        if (this.f23335F) {
            this.f23334E.m12454I(z8, i8, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(m26682r());
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i8) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i8);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRtlPropertiesChanged(int i8) {
        super.onRtlPropertiesChanged(i8);
        if (this.f23331B != i8) {
            this.f23331B = i8;
            m26657A();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z8;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.f23345x) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z8 = true;
                }
                z8 = false;
            } else {
                if (this.f23345x) {
                    m26684t();
                    z8 = true;
                }
                setCloseIconPressed(false);
            }
            z8 = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z8 = true;
        } else {
            z8 = false;
        }
        return z8 || super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: r */
    public boolean m26682r() {
        C5423a c5423a = this.f23339r;
        return c5423a != null && c5423a.m26720A1();
    }

    /* JADX INFO: renamed from: s */
    public boolean m26683s() {
        C5423a c5423a = this.f23339r;
        return c5423a != null && c5423a.m26725C1();
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f23333D = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f23341t) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i8) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AbstractC3409h, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f23341t) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AbstractC3409h, android.view.View
    public void setBackgroundResource(int i8) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26737K1(z8);
        }
    }

    public void setCheckableResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26739L1(i8);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z8) {
        C5423a c5423a = this.f23339r;
        if (c5423a == null) {
            this.f23344w = z8;
        } else if (c5423a.m26720A1()) {
            super.setChecked(z8);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26741M1(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z8) {
        setCheckedIconVisible(z8);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i8) {
        setCheckedIconVisible(i8);
    }

    public void setCheckedIconResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26743N1(i8);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26745O1(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26747P1(i8);
        }
    }

    public void setCheckedIconVisible(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26750Q1(i8);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26756S1(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26759T1(i8);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f9) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26762U1(f9);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26765V1(i8);
        }
    }

    public void setChipDrawable(C5423a c5423a) {
        C5423a c5423a2 = this.f23339r;
        if (c5423a2 != c5423a) {
            m26676w(c5423a2);
            this.f23339r = c5423a;
            c5423a.m26746O2(false);
            m26669k(this.f23339r);
            m26681m(this.f23332C);
        }
    }

    public void setChipEndPadding(float f9) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26768W1(f9);
        }
    }

    public void setChipEndPaddingResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26771X1(i8);
        }
    }

    public void setChipIcon(Drawable drawable) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26774Y1(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z8) {
        setChipIconVisible(z8);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i8) {
        setChipIconVisible(i8);
    }

    public void setChipIconResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26777Z1(i8);
        }
    }

    public void setChipIconSize(float f9) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26781a2(f9);
        }
    }

    public void setChipIconSizeResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26784b2(i8);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26786c2(colorStateList);
        }
    }

    public void setChipIconTintResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26788d2(i8);
        }
    }

    public void setChipIconVisible(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26790e2(i8);
        }
    }

    public void setChipMinHeight(float f9) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26794g2(f9);
        }
    }

    public void setChipMinHeightResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26796h2(i8);
        }
    }

    public void setChipStartPadding(float f9) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26798i2(f9);
        }
    }

    public void setChipStartPaddingResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26800j2(i8);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26801k2(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26802l2(i8);
        }
    }

    public void setChipStrokeWidth(float f9) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26804m2(f9);
        }
    }

    public void setChipStrokeWidthResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26806n2(i8);
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i8) {
        setText(getResources().getString(i8));
    }

    public void setCloseIcon(Drawable drawable) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26809p2(drawable);
        }
        m26677x();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26811q2(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z8) {
        setCloseIconVisible(z8);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i8) {
        setCloseIconVisible(i8);
    }

    public void setCloseIconEndPadding(float f9) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26813r2(f9);
        }
    }

    public void setCloseIconEndPaddingResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26815s2(i8);
        }
    }

    public void setCloseIconResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26817t2(i8);
        }
        m26677x();
    }

    public void setCloseIconSize(float f9) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26819u2(f9);
        }
    }

    public void setCloseIconSizeResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26821v2(i8);
        }
    }

    public void setCloseIconStartPadding(float f9) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26823w2(f9);
        }
    }

    public void setCloseIconStartPaddingResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26825x2(i8);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26828z2(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26721A2(i8);
        }
    }

    public void setCloseIconVisible(int i8) {
        setCloseIconVisible(getResources().getBoolean(i8));
    }

    @Override // androidx.appcompat.widget.AbstractC3409h, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AbstractC3409h, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i8, int i9, int i10, int i11) {
        if (i8 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i8, i9, i10, i11);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i8, int i9, int i10, int i11) {
        if (i8 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i8, i9, i10, i11);
    }

    @Override // android.view.View
    public void setElevation(float f9) {
        super.setElevation(f9);
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m3240c0(f9);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f23339r == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26727D2(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z8) {
        this.f23330A = z8;
        m26681m(this.f23332C);
    }

    @Override // android.widget.TextView
    public boolean setFontVariationSettings(String str) {
        super.setFontVariationSettings(str);
        C5423a c5423a = this.f23339r;
        if (c5423a == null) {
            return false;
        }
        c5423a.m26729E2(str);
        m26658B();
        return true;
    }

    @Override // android.widget.TextView
    public void setGravity(int i8) {
        if (i8 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i8);
        }
    }

    public void setHideMotionSpec(C7135c c7135c) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26730F2(c7135c);
        }
    }

    public void setHideMotionSpecResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26731G2(i8);
        }
    }

    public void setIconEndPadding(float f9) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26733H2(f9);
        }
    }

    public void setIconEndPaddingResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26734I2(i8);
        }
    }

    public void setIconStartPadding(float f9) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26736J2(f9);
        }
    }

    public void setIconStartPaddingResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26738K2(i8);
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i8) {
        if (this.f23339r == null) {
            return;
        }
        super.setLayoutDirection(i8);
    }

    @Override // android.widget.TextView
    public void setLines(int i8) {
        if (i8 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i8);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i8) {
        if (i8 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i8);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i8) {
        super.setMaxWidth(i8);
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26740L2(i8);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i8) {
        if (i8 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i8);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f23343v = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f23342u = onClickListener;
        m26677x();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26742M2(colorStateList);
        }
        if (this.f23339r.m26826y1()) {
            return;
        }
        m26679z();
    }

    public void setRippleColorResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26744N2(i8);
            if (this.f23339r.m26826y1()) {
                return;
            }
            m26679z();
        }
    }

    @Override // p059G4.InterfaceC0726p
    public void setShapeAppearanceModel(C0723m c0723m) {
        this.f23339r.setShapeAppearanceModel(c0723m);
    }

    public void setShowMotionSpec(C7135c c7135c) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26748P2(c7135c);
        }
    }

    public void setShowMotionSpecResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26751Q2(i8);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z8) {
        if (!z8) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z8);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        C5423a c5423a = this.f23339r;
        if (c5423a == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(c5423a.m26782a3() ? null : charSequence, bufferType);
        C5423a c5423a2 = this.f23339r;
        if (c5423a2 != null) {
            c5423a2.m26754R2(charSequence);
        }
    }

    public void setTextAppearance(C0344e c0344e) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26757S2(c0344e);
        }
        m26658B();
    }

    public void setTextAppearanceResource(int i8) {
        setTextAppearance(getContext(), i8);
    }

    public void setTextEndPadding(float f9) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26763U2(f9);
        }
    }

    public void setTextEndPaddingResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26766V2(i8);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i8, float f9) {
        super.setTextSize(i8, f9);
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26769W2(TypedValue.applyDimension(i8, f9, getResources().getDisplayMetrics()));
        }
        m26658B();
    }

    public void setTextStartPadding(float f9) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26772X2(f9);
        }
    }

    public void setTextStartPaddingResource(int i8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26775Y2(i8);
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m26684t() {
        boolean z8 = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f23342u;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z8 = true;
        }
        if (this.f23335F) {
            this.f23334E.m12463U(1, 1);
        }
        return z8;
    }

    /* JADX INFO: renamed from: v */
    public boolean m26685v() {
        return this.f23330A;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i8) {
        int i9 = f23326J;
        super(AbstractC1137a.m5083d(context, attributeSet, i8, i9), attributeSet, i8);
        this.f23336G = new Rect();
        this.f23337H = new RectF();
        this.f23338I = new C5420a();
        Context context2 = getContext();
        m26659C(attributeSet);
        C5423a c5423aM26693G0 = C5423a.m26693G0(context2, attributeSet, i8, i9);
        m26672o(context2, attributeSet, i8);
        setChipDrawable(c5423aM26693G0);
        c5423aM26693G0.m3240c0(getElevation());
        TypedArray typedArrayM27233h = AbstractC5480k.m27233h(context2, attributeSet, AbstractC6960j.f30337K, i8, i9, new int[0]);
        boolean zHasValue = typedArrayM27233h.hasValue(AbstractC6960j.f30595x0);
        typedArrayM27233h.recycle();
        this.f23334E = new C5422c(this);
        m26677x();
        if (!zHasValue) {
            m26673p();
        }
        setChecked(this.f23344w);
        setText(c5423aM26693G0.m26816t1());
        setEllipsize(c5423aM26693G0.m26803m1());
        m26658B();
        if (!this.f23339r.m26782a3()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        m26657A();
        if (m26685v()) {
            setMinHeight(this.f23332C);
        }
        this.f23331B = getLayoutDirection();
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: w4.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z8) {
                Chip.m26660b(this.f33279a, compoundButton, z8);
            }
        });
    }

    public void setCloseIconVisible(boolean z8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26724B2(z8);
        }
        m26677x();
    }

    public void setCheckedIconVisible(boolean z8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26753R1(z8);
        }
    }

    public void setChipIconVisible(boolean z8) {
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26792f2(z8);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i8) {
        super.setTextAppearance(context, i8);
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26760T2(i8);
        }
        m26658B();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i8) {
        super.setTextAppearance(i8);
        C5423a c5423a = this.f23339r;
        if (c5423a != null) {
            c5423a.m26760T2(i8);
        }
        m26658B();
    }

    /* JADX INFO: renamed from: com.google.android.material.chip.Chip$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5420a extends AbstractC0346g {
        C5420a() {
        }

        @Override // p032D4.AbstractC0346g
        /* JADX INFO: renamed from: b */
        public void mo1383b(Typeface typeface, boolean z8) {
            Chip chip = Chip.this;
            chip.setText(chip.f23339r.m26782a3() ? Chip.this.f23339r.m26816t1() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }

        @Override // p032D4.AbstractC0346g
        /* JADX INFO: renamed from: a */
        public void mo1382a(int i8) {
        }
    }

    public void setInternalOnCheckedChangeListener(InterfaceC5475f interfaceC5475f) {
    }
}
