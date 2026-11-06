package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.core.widget.AbstractC3486g;
import androidx.emoji2.text.C3561f;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import org.joda.time.DateTimeConstants;
import p063H.AbstractC0746a;
import p135P.AbstractC1883a0;
import p297g.AbstractC6152a;
import p297g.AbstractC6158g;
import p297g.AbstractC6160i;
import p317i.AbstractC6285a;
import p344l.C6563a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {

    /* JADX INFO: renamed from: i0 */
    private static final Property f13852i0 = new C3376a(Float.class, "thumbPos");

    /* JADX INFO: renamed from: j0 */
    private static final int[] f13853j0 = {R.attr.state_checked};

    /* JADX INFO: renamed from: A */
    private boolean f13854A;

    /* JADX INFO: renamed from: B */
    private CharSequence f13855B;

    /* JADX INFO: renamed from: C */
    private CharSequence f13856C;

    /* JADX INFO: renamed from: D */
    private CharSequence f13857D;

    /* JADX INFO: renamed from: E */
    private CharSequence f13858E;

    /* JADX INFO: renamed from: F */
    private boolean f13859F;

    /* JADX INFO: renamed from: G */
    private int f13860G;

    /* JADX INFO: renamed from: H */
    private int f13861H;

    /* JADX INFO: renamed from: I */
    private float f13862I;

    /* JADX INFO: renamed from: J */
    private float f13863J;

    /* JADX INFO: renamed from: K */
    private VelocityTracker f13864K;

    /* JADX INFO: renamed from: L */
    private int f13865L;

    /* JADX INFO: renamed from: M */
    float f13866M;

    /* JADX INFO: renamed from: N */
    private int f13867N;

    /* JADX INFO: renamed from: O */
    private int f13868O;

    /* JADX INFO: renamed from: P */
    private int f13869P;

    /* JADX INFO: renamed from: Q */
    private int f13870Q;

    /* JADX INFO: renamed from: R */
    private int f13871R;

    /* JADX INFO: renamed from: S */
    private int f13872S;

    /* JADX INFO: renamed from: T */
    private int f13873T;

    /* JADX INFO: renamed from: U */
    private boolean f13874U;

    /* JADX INFO: renamed from: V */
    private final TextPaint f13875V;

    /* JADX INFO: renamed from: W */
    private ColorStateList f13876W;

    /* JADX INFO: renamed from: a0 */
    private Layout f13877a0;

    /* JADX INFO: renamed from: b0 */
    private Layout f13878b0;

    /* JADX INFO: renamed from: c0 */
    private TransformationMethod f13879c0;

    /* JADX INFO: renamed from: d0 */
    ObjectAnimator f13880d0;

    /* JADX INFO: renamed from: e0 */
    private final C3427x f13881e0;

    /* JADX INFO: renamed from: f0 */
    private C3417n f13882f0;

    /* JADX INFO: renamed from: g0 */
    private C3377b f13883g0;

    /* JADX INFO: renamed from: h0 */
    private final Rect f13884h0;

    /* JADX INFO: renamed from: n */
    private Drawable f13885n;

    /* JADX INFO: renamed from: o */
    private ColorStateList f13886o;

    /* JADX INFO: renamed from: p */
    private PorterDuff.Mode f13887p;

    /* JADX INFO: renamed from: q */
    private boolean f13888q;

    /* JADX INFO: renamed from: r */
    private boolean f13889r;

    /* JADX INFO: renamed from: s */
    private Drawable f13890s;

    /* JADX INFO: renamed from: t */
    private ColorStateList f13891t;

    /* JADX INFO: renamed from: u */
    private PorterDuff.Mode f13892u;

    /* JADX INFO: renamed from: v */
    private boolean f13893v;

    /* JADX INFO: renamed from: w */
    private boolean f13894w;

    /* JADX INFO: renamed from: x */
    private int f13895x;

    /* JADX INFO: renamed from: y */
    private int f13896y;

    /* JADX INFO: renamed from: z */
    private int f13897z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.SwitchCompat$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3376a extends Property {
        C3376a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(SwitchCompat switchCompat) {
            return Float.valueOf(switchCompat.f13866M);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(SwitchCompat switchCompat, Float f9) {
            switchCompat.setThumbPosition(f9.floatValue());
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SwitchCompat$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C3377b extends C3561f.f {

        /* JADX INFO: renamed from: a */
        private final Reference f13898a;

        C3377b(SwitchCompat switchCompat) {
            this.f13898a = new WeakReference(switchCompat);
        }

        @Override // androidx.emoji2.text.C3561f.f
        /* JADX INFO: renamed from: a */
        public void mo15244a(Throwable th) {
            SwitchCompat switchCompat = (SwitchCompat) this.f13898a.get();
            if (switchCompat != null) {
                switchCompat.m15239j();
            }
        }

        @Override // androidx.emoji2.text.C3561f.f
        /* JADX INFO: renamed from: b */
        public void mo15245b() {
            SwitchCompat switchCompat = (SwitchCompat) this.f13898a.get();
            if (switchCompat != null) {
                switchCompat.m15239j();
            }
        }
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6152a.f27393t);
    }

    /* JADX INFO: renamed from: a */
    private void m15225a(boolean z8) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<SwitchCompat, Float>) f13852i0, z8 ? 1.0f : 0.0f);
        this.f13880d0 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.f13880d0.setAutoCancel(true);
        this.f13880d0.start();
    }

    /* JADX INFO: renamed from: b */
    private void m15226b() {
        Drawable drawable = this.f13885n;
        if (drawable != null) {
            if (this.f13888q || this.f13889r) {
                Drawable drawableMutate = AbstractC0746a.m3526r(drawable).mutate();
                this.f13885n = drawableMutate;
                if (this.f13888q) {
                    AbstractC0746a.m3523o(drawableMutate, this.f13886o);
                }
                if (this.f13889r) {
                    AbstractC0746a.m3524p(this.f13885n, this.f13887p);
                }
                if (this.f13885n.isStateful()) {
                    this.f13885n.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m15227c() {
        Drawable drawable = this.f13890s;
        if (drawable != null) {
            if (this.f13893v || this.f13894w) {
                Drawable drawableMutate = AbstractC0746a.m3526r(drawable).mutate();
                this.f13890s = drawableMutate;
                if (this.f13893v) {
                    AbstractC0746a.m3523o(drawableMutate, this.f13891t);
                }
                if (this.f13894w) {
                    AbstractC0746a.m3524p(this.f13890s, this.f13892u);
                }
                if (this.f13890s.isStateful()) {
                    this.f13890s.setState(getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m15228d() {
        ObjectAnimator objectAnimator = this.f13880d0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m15229e(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        super.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    /* JADX INFO: renamed from: f */
    private static float m15230f(float f9, float f10, float f11) {
        if (f9 < f10) {
            return f10;
        }
        return f9 > f11 ? f11 : f9;
    }

    /* JADX INFO: renamed from: g */
    private CharSequence m15231g(CharSequence charSequence) {
        TransformationMethod transformationMethodM15469f = getEmojiTextViewHelper().m15469f(this.f13879c0);
        return transformationMethodM15469f != null ? transformationMethodM15469f.getTransformation(charSequence, this) : charSequence;
    }

    private C3417n getEmojiTextViewHelper() {
        if (this.f13882f0 == null) {
            this.f13882f0 = new C3417n(this);
        }
        return this.f13882f0;
    }

    private boolean getTargetCheckedState() {
        return this.f13866M > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((AbstractC3412i0.m15435a(this) ? 1.0f - this.f13866M : this.f13866M) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f13890s;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.f13884h0;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f13885n;
        Rect rectM15135d = drawable2 != null ? AbstractC3366J.m15135d(drawable2) : AbstractC3366J.f13742c;
        return ((((this.f13867N - this.f13869P) - rect.left) - rect.right) - rectM15135d.left) - rectM15135d.right;
    }

    /* JADX INFO: renamed from: h */
    private boolean m15232h(float f9, float f10) {
        if (this.f13885n == null) {
            return false;
        }
        int thumbOffset = getThumbOffset();
        this.f13885n.getPadding(this.f13884h0);
        int i8 = this.f13871R;
        int i9 = this.f13861H;
        int i10 = i8 - i9;
        int i11 = (this.f13870Q + thumbOffset) - i9;
        int i12 = this.f13869P + i11;
        Rect rect = this.f13884h0;
        return f9 > ((float) i11) && f9 < ((float) (((i12 + rect.left) + rect.right) + i9)) && f10 > ((float) i10) && f10 < ((float) (this.f13873T + i9));
    }

    /* JADX INFO: renamed from: i */
    private Layout m15233i(CharSequence charSequence) {
        TextPaint textPaint = this.f13875V;
        return new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
    }

    /* JADX INFO: renamed from: k */
    private void m15234k() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f13857D;
            if (string == null) {
                string = getResources().getString(AbstractC6158g.f27487b);
            }
            AbstractC1883a0.m9013o0(this, string);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m15235l() {
        if (Build.VERSION.SDK_INT >= 30) {
            CharSequence string = this.f13855B;
            if (string == null) {
                string = getResources().getString(AbstractC6158g.f27488c);
            }
            AbstractC1883a0.m9013o0(this, string);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m15236o(int i8, int i9) {
        Typeface typeface;
        if (i8 == 1) {
            typeface = Typeface.SANS_SERIF;
        } else if (i8 != 2) {
            typeface = i8 != 3 ? null : Typeface.MONOSPACE;
        } else {
            typeface = Typeface.SERIF;
        }
        m15241n(typeface, i9);
    }

    /* JADX INFO: renamed from: p */
    private void m15237p() {
        if (this.f13883g0 == null && this.f13882f0.m15465b() && C3561f.m16859i()) {
            C3561f c3561fM16855c = C3561f.m16855c();
            int iM16863e = c3561fM16855c.m16863e();
            if (iM16863e == 3 || iM16863e == 0) {
                C3377b c3377b = new C3377b(this);
                this.f13883g0 = c3377b;
                c3561fM16855c.m16872t(c3377b);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private void m15238q(MotionEvent motionEvent) {
        this.f13860G = 0;
        boolean targetCheckedState = true;
        boolean z8 = motionEvent.getAction() == 1 && isEnabled();
        boolean zIsChecked = isChecked();
        if (z8) {
            this.f13864K.computeCurrentVelocity(DateTimeConstants.MILLIS_PER_SECOND);
            float xVelocity = this.f13864K.getXVelocity();
            if (Math.abs(xVelocity) <= this.f13865L) {
                targetCheckedState = getTargetCheckedState();
            } else if (!AbstractC3412i0.m15435a(this) ? xVelocity <= 0.0f : xVelocity >= 0.0f) {
                targetCheckedState = false;
            }
        } else {
            targetCheckedState = zIsChecked;
        }
        if (targetCheckedState != zIsChecked) {
            playSoundEffect(0);
        }
        setChecked(targetCheckedState);
        m15229e(motionEvent);
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f13857D = charSequence;
        this.f13858E = m15231g(charSequence);
        this.f13878b0 = null;
        if (this.f13859F) {
            m15237p();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f13855B = charSequence;
        this.f13856C = m15231g(charSequence);
        this.f13877a0 = null;
        if (this.f13859F) {
            m15237p();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i8;
        int i9;
        Rect rect = this.f13884h0;
        int i10 = this.f13870Q;
        int i11 = this.f13871R;
        int i12 = this.f13872S;
        int i13 = this.f13873T;
        int thumbOffset = getThumbOffset() + i10;
        Drawable drawable = this.f13885n;
        Rect rectM15135d = drawable != null ? AbstractC3366J.m15135d(drawable) : AbstractC3366J.f13742c;
        Drawable drawable2 = this.f13890s;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i14 = rect.left;
            thumbOffset += i14;
            if (rectM15135d != null) {
                int i15 = rectM15135d.left;
                if (i15 > i14) {
                    i10 += i15 - i14;
                }
                int i16 = rectM15135d.top;
                int i17 = rect.top;
                i8 = i16 > i17 ? (i16 - i17) + i11 : i11;
                int i18 = rectM15135d.right;
                int i19 = rect.right;
                if (i18 > i19) {
                    i12 -= i18 - i19;
                }
                int i20 = rectM15135d.bottom;
                int i21 = rect.bottom;
                if (i20 > i21) {
                    i9 = i13 - (i20 - i21);
                }
                this.f13890s.setBounds(i10, i8, i12, i9);
            } else {
                i8 = i11;
            }
            i9 = i13;
            this.f13890s.setBounds(i10, i8, i12, i9);
        }
        Drawable drawable3 = this.f13885n;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i22 = thumbOffset - rect.left;
            int i23 = thumbOffset + this.f13869P + rect.right;
            this.f13885n.setBounds(i22, i11, i23, i13);
            Drawable background = getBackground();
            if (background != null) {
                AbstractC0746a.m3520l(background, i22, i11, i23, i13);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableHotspotChanged(float f9, float f10) {
        super.drawableHotspotChanged(f9, f10);
        Drawable drawable = this.f13885n;
        if (drawable != null) {
            AbstractC0746a.m3519k(drawable, f9, f10);
        }
        Drawable drawable2 = this.f13890s;
        if (drawable2 != null) {
            AbstractC0746a.m3519k(drawable2, f9, f10);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f13885n;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f13890s;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!AbstractC3412i0.m15435a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.f13867N;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.f13897z : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (AbstractC3412i0.m15435a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.f13867N;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.f13897z : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return AbstractC3486g.m15993o(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f13859F;
    }

    public boolean getSplitTrack() {
        return this.f13854A;
    }

    public int getSwitchMinWidth() {
        return this.f13896y;
    }

    public int getSwitchPadding() {
        return this.f13897z;
    }

    public CharSequence getTextOff() {
        return this.f13857D;
    }

    public CharSequence getTextOn() {
        return this.f13855B;
    }

    public Drawable getThumbDrawable() {
        return this.f13885n;
    }

    protected final float getThumbPosition() {
        return this.f13866M;
    }

    public int getThumbTextPadding() {
        return this.f13895x;
    }

    public ColorStateList getThumbTintList() {
        return this.f13886o;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f13887p;
    }

    public Drawable getTrackDrawable() {
        return this.f13890s;
    }

    public ColorStateList getTrackTintList() {
        return this.f13891t;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f13892u;
    }

    /* JADX INFO: renamed from: j */
    void m15239j() {
        setTextOnInternal(this.f13855B);
        setTextOffInternal(this.f13857D);
        requestLayout();
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f13885n;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f13890s;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f13880d0;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f13880d0.end();
        this.f13880d0 = null;
    }

    /* JADX INFO: renamed from: m */
    public void m15240m(Context context, int i8) {
        C3393Y c3393yM15338s = C3393Y.m15338s(context, i8, AbstractC6160i.f27588V1);
        ColorStateList colorStateListM15343c = c3393yM15338s.m15343c(AbstractC6160i.f27604Z1);
        if (colorStateListM15343c != null) {
            this.f13876W = colorStateListM15343c;
        } else {
            this.f13876W = getTextColors();
        }
        int iM15346f = c3393yM15338s.m15346f(AbstractC6160i.f27592W1, 0);
        if (iM15346f != 0) {
            float f9 = iM15346f;
            if (f9 != this.f13875V.getTextSize()) {
                this.f13875V.setTextSize(f9);
                requestLayout();
            }
        }
        m15236o(c3393yM15338s.m15351k(AbstractC6160i.f27596X1, -1), c3393yM15338s.m15351k(AbstractC6160i.f27600Y1, -1));
        if (c3393yM15338s.m15341a(AbstractC6160i.f27648k2, false)) {
            this.f13879c0 = new C6563a(getContext());
        } else {
            this.f13879c0 = null;
        }
        setTextOnInternal(this.f13855B);
        setTextOffInternal(this.f13857D);
        c3393yM15338s.m15360w();
    }

    /* JADX INFO: renamed from: n */
    public void m15241n(Typeface typeface, int i8) {
        if (i8 <= 0) {
            this.f13875V.setFakeBoldText(false);
            this.f13875V.setTextSkewX(0.0f);
            setSwitchTypeface(typeface);
        } else {
            Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i8) : Typeface.create(typeface, i8);
            setSwitchTypeface(typefaceDefaultFromStyle);
            int i9 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i8;
            this.f13875V.setFakeBoldText((i9 & 1) != 0);
            this.f13875V.setTextSkewX((i9 & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i8) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i8 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f13853j0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Rect rect = this.f13884h0;
        Drawable drawable = this.f13890s;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i8 = this.f13871R;
        int i9 = this.f13873T;
        int i10 = i8 + rect.top;
        int i11 = i9 - rect.bottom;
        Drawable drawable2 = this.f13885n;
        if (drawable != null) {
            if (!this.f13854A || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectM15135d = AbstractC3366J.m15135d(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectM15135d.left;
                rect.right -= rectM15135d.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        Layout layout = getTargetCheckedState() ? this.f13877a0 : this.f13878b0;
        if (layout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.f13876W;
            if (colorStateList != null) {
                this.f13875V.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            this.f13875V.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (layout.getWidth() / 2), ((i10 + i11) / 2) - (layout.getHeight() / 2));
            layout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f13855B : this.f13857D;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        int iMax;
        int width;
        int paddingLeft;
        int i12;
        int paddingTop;
        int height;
        super.onLayout(z8, i8, i9, i10, i11);
        int iMax2 = 0;
        if (this.f13885n != null) {
            Rect rect = this.f13884h0;
            Drawable drawable = this.f13890s;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectM15135d = AbstractC3366J.m15135d(this.f13885n);
            iMax = Math.max(0, rectM15135d.left - rect.left);
            iMax2 = Math.max(0, rectM15135d.right - rect.right);
        } else {
            iMax = 0;
        }
        if (AbstractC3412i0.m15435a(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.f13867N + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.f13867N) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity != 16) {
            if (gravity != 80) {
                paddingTop = getPaddingTop();
                i12 = this.f13868O;
            } else {
                height = getHeight() - getPaddingBottom();
                paddingTop = height - this.f13868O;
            }
            this.f13870Q = paddingLeft;
            this.f13871R = paddingTop;
            this.f13873T = height;
            this.f13872S = width;
        }
        int paddingTop2 = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2;
        i12 = this.f13868O;
        paddingTop = paddingTop2 - (i12 / 2);
        height = i12 + paddingTop;
        this.f13870Q = paddingLeft;
        this.f13871R = paddingTop;
        this.f13873T = height;
        this.f13872S = width;
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i8, int i9) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (this.f13859F) {
            if (this.f13877a0 == null) {
                this.f13877a0 = m15233i(this.f13856C);
            }
            if (this.f13878b0 == null) {
                this.f13878b0 = m15233i(this.f13858E);
            }
        }
        Rect rect = this.f13884h0;
        Drawable drawable = this.f13885n;
        int intrinsicHeight2 = 0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f13885n.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f13885n.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.f13869P = Math.max(this.f13859F ? Math.max(this.f13877a0.getWidth(), this.f13878b0.getWidth()) + (this.f13895x * 2) : 0, intrinsicWidth);
        Drawable drawable2 = this.f13890s;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f13890s.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.f13885n;
        if (drawable3 != null) {
            Rect rectM15135d = AbstractC3366J.m15135d(drawable3);
            iMax = Math.max(iMax, rectM15135d.left);
            iMax2 = Math.max(iMax2, rectM15135d.right);
        }
        int iMax3 = this.f13874U ? Math.max(this.f13896y, (this.f13869P * 2) + iMax + iMax2) : this.f13896y;
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.f13867N = iMax3;
        this.f13868O = iMax4;
        super.onMeasure(i8, i9);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f13855B : this.f13857D;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0089  */
    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0094  */
    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f9;
        this.f13864K.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x8 = motionEvent.getX();
            float y8 = motionEvent.getY();
            if (isEnabled() && m15232h(x8, y8)) {
                this.f13860G = 1;
                this.f13862I = x8;
                this.f13863J = y8;
            }
        } else if (actionMasked == 1) {
            if (this.f13860G == 2) {
                m15238q(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f13860G = 0;
            this.f13864K.clear();
        } else if (actionMasked == 2) {
            int i8 = this.f13860G;
            if (i8 == 1) {
                float x9 = motionEvent.getX();
                float y9 = motionEvent.getY();
                if (Math.abs(x9 - this.f13862I) > this.f13861H || Math.abs(y9 - this.f13863J) > this.f13861H) {
                    this.f13860G = 2;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    this.f13862I = x9;
                    this.f13863J = y9;
                    return true;
                }
            } else if (i8 == 2) {
                float x10 = motionEvent.getX();
                int thumbScrollRange = getThumbScrollRange();
                float f10 = x10 - this.f13862I;
                if (thumbScrollRange != 0) {
                    f9 = f10 / thumbScrollRange;
                } else {
                    f9 = f10 > 0.0f ? 1.0f : -1.0f;
                }
                if (AbstractC3412i0.m15435a(this)) {
                    f9 = -f9;
                }
                float fM15230f = m15230f(this.f13866M + f9, 0.0f, 1.0f);
                if (fM15230f != this.f13866M) {
                    this.f13862I = x10;
                    setThumbPosition(fM15230f);
                }
                return true;
            }
        } else if (actionMasked == 3) {
            if (this.f13860G == 2) {
                m15238q(motionEvent);
                super.onTouchEvent(motionEvent);
                return true;
            }
            this.f13860G = 0;
            this.f13864K.clear();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z8) {
        super.setAllCaps(z8);
        getEmojiTextViewHelper().m15467d(z8);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z8) {
        super.setChecked(z8);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            m15235l();
        } else {
            m15234k();
        }
        if (getWindowToken() != null && isLaidOut()) {
            m15225a(zIsChecked);
        } else {
            m15228d();
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC3486g.m15994p(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z8) {
        getEmojiTextViewHelper().m15468e(z8);
        setTextOnInternal(this.f13855B);
        setTextOffInternal(this.f13857D);
        requestLayout();
    }

    protected final void setEnforceSwitchWidth(boolean z8) {
        this.f13874U = z8;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m15464a(inputFilterArr));
    }

    public void setShowText(boolean z8) {
        if (this.f13859F != z8) {
            this.f13859F = z8;
            requestLayout();
            if (z8) {
                m15237p();
            }
        }
    }

    public void setSplitTrack(boolean z8) {
        this.f13854A = z8;
        invalidate();
    }

    public void setSwitchMinWidth(int i8) {
        this.f13896y = i8;
        requestLayout();
    }

    public void setSwitchPadding(int i8) {
        this.f13897z = i8;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        if ((this.f13875V.getTypeface() == null || this.f13875V.getTypeface().equals(typeface)) && (this.f13875V.getTypeface() != null || typeface == null)) {
            return;
        }
        this.f13875V.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            return;
        }
        m15234k();
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (isChecked()) {
            m15235l();
        }
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f13885n;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f13885n = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    void setThumbPosition(float f9) {
        this.f13866M = f9;
        invalidate();
    }

    public void setThumbResource(int i8) {
        setThumbDrawable(AbstractC6285a.m31210b(getContext(), i8));
    }

    public void setThumbTextPadding(int i8) {
        this.f13895x = i8;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f13886o = colorStateList;
        this.f13888q = true;
        m15226b();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f13887p = mode;
        this.f13889r = true;
        m15226b();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f13890s;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f13890s = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i8) {
        setTrackDrawable(AbstractC6285a.m31210b(getContext(), i8));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f13891t = colorStateList;
        this.f13893v = true;
        m15227c();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f13892u = mode;
        this.f13894w = true;
        m15227c();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f13885n || drawable == this.f13890s;
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f13886o = null;
        this.f13887p = null;
        this.f13888q = false;
        this.f13889r = false;
        this.f13891t = null;
        this.f13892u = null;
        this.f13893v = false;
        this.f13894w = false;
        this.f13864K = VelocityTracker.obtain();
        this.f13874U = true;
        this.f13884h0 = new Rect();
        AbstractC3391W.m15331a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.f13875V = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        C3393Y c3393yM15340u = C3393Y.m15340u(context, attributeSet, AbstractC6160i.f27528G1, i8, 0);
        AbstractC1883a0.m8987b0(this, context, AbstractC6160i.f27528G1, attributeSet, c3393yM15340u.m15357q(), i8, 0);
        Drawable drawableM15347g = c3393yM15340u.m15347g(AbstractC6160i.f27540J1);
        this.f13885n = drawableM15347g;
        if (drawableM15347g != null) {
            drawableM15347g.setCallback(this);
        }
        Drawable drawableM15347g2 = c3393yM15340u.m15347g(AbstractC6160i.f27576S1);
        this.f13890s = drawableM15347g2;
        if (drawableM15347g2 != null) {
            drawableM15347g2.setCallback(this);
        }
        setTextOnInternal(c3393yM15340u.m15356p(AbstractC6160i.f27532H1));
        setTextOffInternal(c3393yM15340u.m15356p(AbstractC6160i.f27536I1));
        this.f13859F = c3393yM15340u.m15341a(AbstractC6160i.f27544K1, true);
        this.f13895x = c3393yM15340u.m15346f(AbstractC6160i.f27564P1, 0);
        this.f13896y = c3393yM15340u.m15346f(AbstractC6160i.f27552M1, 0);
        this.f13897z = c3393yM15340u.m15346f(AbstractC6160i.f27556N1, 0);
        this.f13854A = c3393yM15340u.m15341a(AbstractC6160i.f27548L1, false);
        ColorStateList colorStateListM15343c = c3393yM15340u.m15343c(AbstractC6160i.f27568Q1);
        if (colorStateListM15343c != null) {
            this.f13886o = colorStateListM15343c;
            this.f13888q = true;
        }
        PorterDuff.Mode modeM15136e = AbstractC3366J.m15136e(c3393yM15340u.m15351k(AbstractC6160i.f27572R1, -1), null);
        if (this.f13887p != modeM15136e) {
            this.f13887p = modeM15136e;
            this.f13889r = true;
        }
        if (this.f13888q || this.f13889r) {
            m15226b();
        }
        ColorStateList colorStateListM15343c2 = c3393yM15340u.m15343c(AbstractC6160i.f27580T1);
        if (colorStateListM15343c2 != null) {
            this.f13891t = colorStateListM15343c2;
            this.f13893v = true;
        }
        PorterDuff.Mode modeM15136e2 = AbstractC3366J.m15136e(c3393yM15340u.m15351k(AbstractC6160i.f27584U1, -1), null);
        if (this.f13892u != modeM15136e2) {
            this.f13892u = modeM15136e2;
            this.f13894w = true;
        }
        if (this.f13893v || this.f13894w) {
            m15227c();
        }
        int iM15354n = c3393yM15340u.m15354n(AbstractC6160i.f27560O1, 0);
        if (iM15354n != 0) {
            m15240m(context, iM15354n);
        }
        C3427x c3427x = new C3427x(this);
        this.f13881e0 = c3427x;
        c3427x.m15525p(attributeSet, i8);
        c3393yM15340u.m15360w();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f13861H = viewConfiguration.getScaledTouchSlop();
        this.f13865L = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().m15466c(attributeSet, i8);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
