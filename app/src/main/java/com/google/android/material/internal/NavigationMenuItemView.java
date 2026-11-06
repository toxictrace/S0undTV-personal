package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.C3338e;
import androidx.appcompat.view.menu.InterfaceC3342i;
import androidx.appcompat.widget.AbstractC3370N;
import androidx.appcompat.widget.AbstractC3402d0;
import androidx.core.widget.AbstractC3486g;
import p045F.AbstractC0446k;
import p063H.AbstractC0746a;
import p135P.AbstractC1883a0;
import p135P.C1882a;
import p144Q.C2031y;
import p297g.AbstractC6152a;
import p395q4.AbstractC6953c;
import p395q4.AbstractC6954d;
import p395q4.AbstractC6955e;
import p395q4.AbstractC6957g;
import p395q4.AbstractC6958h;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class NavigationMenuItemView extends AbstractC5473d implements InterfaceC3342i.a {

    /* JADX INFO: renamed from: T */
    private static final int[] f23634T = {R.attr.state_checked};

    /* JADX INFO: renamed from: I */
    private int f23635I;

    /* JADX INFO: renamed from: J */
    private boolean f23636J;

    /* JADX INFO: renamed from: K */
    boolean f23637K;

    /* JADX INFO: renamed from: L */
    boolean f23638L;

    /* JADX INFO: renamed from: M */
    private final CheckedTextView f23639M;

    /* JADX INFO: renamed from: N */
    private FrameLayout f23640N;

    /* JADX INFO: renamed from: O */
    private C3338e f23641O;

    /* JADX INFO: renamed from: P */
    private ColorStateList f23642P;

    /* JADX INFO: renamed from: Q */
    private boolean f23643Q;

    /* JADX INFO: renamed from: R */
    private Drawable f23644R;

    /* JADX INFO: renamed from: S */
    private final C1882a f23645S;

    /* JADX INFO: renamed from: com.google.android.material.internal.NavigationMenuItemView$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5469a extends C1882a {
        C5469a() {
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: g */
        public void mo7233g(View view, C2031y c2031y) {
            super.mo7233g(view, c2031y);
            c2031y.m9572o0(NavigationMenuItemView.this.f23637K);
            c2031y.m9528I0(NavigationMenuItemView.this.getResources().getString(AbstractC6958h.f30236j));
        }
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: A */
    private boolean m27116A() {
        return this.f23641O.getTitle() == null && this.f23641O.getIcon() == null && this.f23641O.getActionView() != null;
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f23640N == null) {
                this.f23640N = (FrameLayout) ((ViewStub) findViewById(AbstractC6955e.f30181d)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f23640N.removeAllViews();
            this.f23640N.addView(view);
        }
    }

    /* JADX INFO: renamed from: y */
    private void m27117y() {
        if (m27116A()) {
            this.f23639M.setVisibility(8);
            FrameLayout frameLayout = this.f23640N;
            if (frameLayout != null) {
                AbstractC3370N.a aVar = (AbstractC3370N.a) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) aVar).width = -1;
                this.f23640N.setLayoutParams(aVar);
                return;
            }
            return;
        }
        this.f23639M.setVisibility(0);
        FrameLayout frameLayout2 = this.f23640N;
        if (frameLayout2 != null) {
            AbstractC3370N.a aVar2 = (AbstractC3370N.a) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) aVar2).width = -2;
            this.f23640N.setLayoutParams(aVar2);
        }
    }

    /* JADX INFO: renamed from: z */
    private StateListDrawable m27118z() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(AbstractC6152a.f27384k, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f23634T, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3342i.a
    /* JADX INFO: renamed from: c */
    public boolean mo14871c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3342i.a
    /* JADX INFO: renamed from: d */
    public void mo14872d(C3338e c3338e, int i8) {
        this.f23641O = c3338e;
        if (c3338e.getItemId() > 0) {
            setId(c3338e.getItemId());
        }
        setVisibility(c3338e.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            setBackground(m27118z());
        }
        setCheckable(c3338e.isCheckable());
        setChecked(c3338e.isChecked());
        setEnabled(c3338e.isEnabled());
        setTitle(c3338e.getTitle());
        setIcon(c3338e.getIcon());
        setActionView(c3338e.getActionView());
        setContentDescription(c3338e.getContentDescription());
        AbstractC3402d0.m15399a(this, c3338e.getTooltipText());
        m27117y();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3342i.a
    public C3338e getItemData() {
        return this.f23641O;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i8) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i8 + 1);
        C3338e c3338e = this.f23641O;
        if (c3338e != null && c3338e.isCheckable() && this.f23641O.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f23634T);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z8) {
        refreshDrawableState();
        if (this.f23637K != z8) {
            this.f23637K = z8;
            this.f23645S.mo8956l(this.f23639M, 2048);
        }
    }

    public void setChecked(boolean z8) {
        refreshDrawableState();
        this.f23639M.setChecked(z8);
        CheckedTextView checkedTextView = this.f23639M;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z8 && this.f23638L) ? 1 : 0);
    }

    public void setHorizontalPadding(int i8) {
        setPadding(i8, getPaddingTop(), i8, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f23643Q) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = AbstractC0746a.m3526r(drawable).mutate();
                drawable.setTintList(this.f23642P);
            }
            int i8 = this.f23635I;
            drawable.setBounds(0, 0, i8, i8);
        } else if (this.f23636J) {
            if (this.f23644R == null) {
                Drawable drawableM2065e = AbstractC0446k.m2065e(getResources(), AbstractC6954d.f30163f, getContext().getTheme());
                this.f23644R = drawableM2065e;
                if (drawableM2065e != null) {
                    int i9 = this.f23635I;
                    drawableM2065e.setBounds(0, 0, i9, i9);
                }
            }
            drawable = this.f23644R;
        }
        this.f23639M.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i8) {
        this.f23639M.setCompoundDrawablePadding(i8);
    }

    public void setIconSize(int i8) {
        this.f23635I = i8;
    }

    void setIconTintList(ColorStateList colorStateList) {
        this.f23642P = colorStateList;
        this.f23643Q = colorStateList != null;
        C3338e c3338e = this.f23641O;
        if (c3338e != null) {
            setIcon(c3338e.getIcon());
        }
    }

    public void setMaxLines(int i8) {
        this.f23639M.setMaxLines(i8);
    }

    public void setNeedsEmptyIcon(boolean z8) {
        this.f23636J = z8;
    }

    public void setTextAppearance(int i8) {
        AbstractC3486g.m15991m(this.f23639M, i8);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f23639M.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f23639M.setText(charSequence);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f23638L = true;
        C5469a c5469a = new C5469a();
        this.f23645S = c5469a;
        setOrientation(0);
        LayoutInflater.from(context).inflate(AbstractC6957g.f30205a, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(AbstractC6953c.f30130b));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(AbstractC6955e.f30182e);
        this.f23639M = checkedTextView;
        AbstractC1883a0.m8991d0(checkedTextView, c5469a);
    }
}
