package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import p032D4.AbstractC0342c;
import p059G4.C0718h;
import p059G4.C0723m;
import p126O.AbstractC1770h;
import p395q4.AbstractC6960j;

/* JADX INFO: renamed from: com.google.android.material.datepicker.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5429b {

    /* JADX INFO: renamed from: a */
    private final Rect f23436a;

    /* JADX INFO: renamed from: b */
    private final ColorStateList f23437b;

    /* JADX INFO: renamed from: c */
    private final ColorStateList f23438c;

    /* JADX INFO: renamed from: d */
    private final ColorStateList f23439d;

    /* JADX INFO: renamed from: e */
    private final int f23440e;

    /* JADX INFO: renamed from: f */
    private final C0723m f23441f;

    private C5429b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i8, C0723m c0723m, Rect rect) {
        AbstractC1770h.m8440d(rect.left);
        AbstractC1770h.m8440d(rect.top);
        AbstractC1770h.m8440d(rect.right);
        AbstractC1770h.m8440d(rect.bottom);
        this.f23436a = rect;
        this.f23437b = colorStateList2;
        this.f23438c = colorStateList;
        this.f23439d = colorStateList3;
        this.f23440e = i8;
        this.f23441f = c0723m;
    }

    /* JADX INFO: renamed from: a */
    static C5429b m26874a(Context context, int i8) {
        AbstractC1770h.m8438b(i8 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i8, AbstractC6960j.f30590w2);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC6960j.f30597x2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC6960j.f30611z2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC6960j.f30604y2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC6960j.f30270A2, 0));
        ColorStateList colorStateListM1399a = AbstractC0342c.m1399a(context, typedArrayObtainStyledAttributes, AbstractC6960j.f30277B2);
        ColorStateList colorStateListM1399a2 = AbstractC0342c.m1399a(context, typedArrayObtainStyledAttributes, AbstractC6960j.f30312G2);
        ColorStateList colorStateListM1399a3 = AbstractC0342c.m1399a(context, typedArrayObtainStyledAttributes, AbstractC6960j.f30298E2);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC6960j.f30305F2, 0);
        C0723m c0723mM3326m = C0723m.m3279g(context, typedArrayObtainStyledAttributes.getResourceId(AbstractC6960j.f30284C2, 0), typedArrayObtainStyledAttributes.getResourceId(AbstractC6960j.f30291D2, 0)).m3326m();
        typedArrayObtainStyledAttributes.recycle();
        return new C5429b(colorStateListM1399a, colorStateListM1399a2, colorStateListM1399a3, dimensionPixelSize, c0723mM3326m, rect);
    }

    /* JADX INFO: renamed from: b */
    C0723m m26875b() {
        return this.f23441f;
    }

    /* JADX INFO: renamed from: c */
    void m26876c(TextView textView) {
        m26877d(textView, null, null);
    }

    /* JADX INFO: renamed from: d */
    void m26877d(TextView textView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        C0718h c0718h = new C0718h();
        C0718h c0718h2 = new C0718h();
        c0718h.setShapeAppearanceModel(this.f23441f);
        c0718h2.setShapeAppearanceModel(this.f23441f);
        if (colorStateList == null) {
            colorStateList = this.f23438c;
        }
        c0718h.m3241d0(colorStateList);
        c0718h.m3249l0(this.f23440e, this.f23439d);
        if (colorStateList2 == null) {
            colorStateList2 = this.f23437b;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f23437b.withAlpha(30), c0718h, c0718h2);
        Rect rect = this.f23436a;
        textView.setBackground(new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
