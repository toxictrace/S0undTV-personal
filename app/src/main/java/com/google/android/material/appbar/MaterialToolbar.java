package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.drawable.AbstractC5457d;
import com.google.android.material.internal.AbstractC5480k;
import com.google.android.material.internal.AbstractC5481l;
import p059G4.AbstractC0719i;
import p059G4.C0718h;
import p059G4.C0723m;
import p063H.AbstractC0746a;
import p077I4.AbstractC1137a;
import p297g.AbstractC6152a;
import p395q4.AbstractC6959i;
import p395q4.AbstractC6960j;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class MaterialToolbar extends Toolbar {

    /* JADX INFO: renamed from: o0 */
    private static final int f22946o0 = AbstractC6959i.f30266n;

    /* JADX INFO: renamed from: p0 */
    private static final ImageView.ScaleType[] f22947p0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: j0 */
    private Integer f22948j0;

    /* JADX INFO: renamed from: k0 */
    private boolean f22949k0;

    /* JADX INFO: renamed from: l0 */
    private boolean f22950l0;

    /* JADX INFO: renamed from: m0 */
    private ImageView.ScaleType f22951m0;

    /* JADX INFO: renamed from: n0 */
    private Boolean f22952n0;

    public MaterialToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6152a.f27396w);
    }

    /* JADX INFO: renamed from: O */
    private Pair m26194O(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i8 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i8 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i8 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    /* JADX INFO: renamed from: P */
    private void m26195P(Context context, C0723m c0723m) {
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : AbstractC5457d.m27005a(background);
        if (colorStateListValueOf != null) {
            C0718h c0718h = new C0718h(c0723m);
            c0718h.m3241d0(colorStateListValueOf);
            c0718h.m3234R(context);
            c0718h.m3240c0(getElevation());
            setBackground(c0718h);
        }
    }

    /* JADX INFO: renamed from: Q */
    private void m26196Q(View view, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i8 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i9 = measuredWidth2 + i8;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i8, 0), Math.max(i9 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i8 += iMax;
            i9 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i9 - i8, 1073741824), view.getMeasuredHeightAndState());
        }
        view.layout(i8, view.getTop(), i9, view.getBottom());
    }

    /* JADX INFO: renamed from: R */
    private void m26197R() {
        if (this.f22949k0 || this.f22950l0) {
            TextView textViewM27239e = AbstractC5481l.m27239e(this);
            TextView textViewM27237c = AbstractC5481l.m27237c(this);
            if (textViewM27239e == null && textViewM27237c == null) {
                return;
            }
            Pair pairM26194O = m26194O(textViewM27239e, textViewM27237c);
            if (this.f22949k0 && textViewM27239e != null) {
                m26196Q(textViewM27239e, pairM26194O);
            }
            if (!this.f22950l0 || textViewM27237c == null) {
                return;
            }
            m26196Q(textViewM27237c, pairM26194O);
        }
    }

    /* JADX INFO: renamed from: S */
    private Drawable m26198S(Drawable drawable) {
        if (drawable == null || this.f22948j0 == null) {
            return drawable;
        }
        Drawable drawableM3526r = AbstractC0746a.m3526r(drawable.mutate());
        drawableM3526r.setTint(this.f22948j0.intValue());
        return drawableM3526r;
    }

    /* JADX INFO: renamed from: T */
    private void m26199T() {
        ImageView imageViewM27236b = AbstractC5481l.m27236b(this);
        if (imageViewM27236b != null) {
            Boolean bool = this.f22952n0;
            if (bool != null) {
                imageViewM27236b.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f22951m0;
            if (scaleType != null) {
                imageViewM27236b.setScaleType(scaleType);
            }
        }
    }

    public ImageView.ScaleType getLogoScaleType() {
        return this.f22951m0;
    }

    public Integer getNavigationIconTint() {
        return this.f22948j0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC0719i.m3269e(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        m26197R();
        m26199T();
    }

    @Override // android.view.View
    public void setElevation(float f9) {
        super.setElevation(f9);
        AbstractC0719i.m3268d(this, f9);
    }

    public void setLogoAdjustViewBounds(boolean z8) {
        Boolean bool = this.f22952n0;
        if (bool == null || bool.booleanValue() != z8) {
            this.f22952n0 = Boolean.valueOf(z8);
            requestLayout();
        }
    }

    public void setLogoScaleType(ImageView.ScaleType scaleType) {
        if (this.f22951m0 != scaleType) {
            this.f22951m0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(m26198S(drawable));
    }

    public void setNavigationIconTint(int i8) {
        this.f22948j0 = Integer.valueOf(i8);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z8) {
        if (this.f22950l0 != z8) {
            this.f22950l0 = z8;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z8) {
        if (this.f22949k0 != z8) {
            this.f22949k0 = z8;
            requestLayout();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialToolbar(Context context, AttributeSet attributeSet, int i8) {
        int i9 = f22946o0;
        super(AbstractC1137a.m5083d(context, attributeSet, i8, i9), attributeSet, i8);
        Context context2 = getContext();
        TypedArray typedArrayM27233h = AbstractC5480k.m27233h(context2, attributeSet, AbstractC6960j.f30458d3, i8, i9, new int[0]);
        if (typedArrayM27233h.hasValue(AbstractC6960j.f30479g3)) {
            setNavigationIconTint(typedArrayM27233h.getColor(AbstractC6960j.f30479g3, -1));
        }
        this.f22949k0 = typedArrayM27233h.getBoolean(AbstractC6960j.f30493i3, false);
        this.f22950l0 = typedArrayM27233h.getBoolean(AbstractC6960j.f30486h3, false);
        int i10 = typedArrayM27233h.getInt(AbstractC6960j.f30472f3, -1);
        if (i10 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f22947p0;
            if (i10 < scaleTypeArr.length) {
                this.f22951m0 = scaleTypeArr[i10];
            }
        }
        if (typedArrayM27233h.hasValue(AbstractC6960j.f30465e3)) {
            this.f22952n0 = Boolean.valueOf(typedArrayM27233h.getBoolean(AbstractC6960j.f30465e3, false));
        }
        typedArrayM27233h.recycle();
        m26195P(context2, C0723m.m3282j(context2, attributeSet, i8, i9).m3326m());
    }
}
