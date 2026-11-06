package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.internal.AbstractC5480k;
import p027D.AbstractC0274b;
import p032D4.AbstractC0342c;
import p059G4.C0718h;
import p077I4.AbstractC1137a;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6953c;
import p395q4.AbstractC6959i;
import p395q4.AbstractC6960j;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class MaterialDivider extends View {

    /* JADX INFO: renamed from: s */
    private static final int f23570s = AbstractC6959i.f30264l;

    /* JADX INFO: renamed from: n */
    private final C0718h f23571n;

    /* JADX INFO: renamed from: o */
    private int f23572o;

    /* JADX INFO: renamed from: p */
    private int f23573p;

    /* JADX INFO: renamed from: q */
    private int f23574q;

    /* JADX INFO: renamed from: r */
    private int f23575r;

    public MaterialDivider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6951a.f30087r);
    }

    public int getDividerColor() {
        return this.f23573p;
    }

    public int getDividerInsetEnd() {
        return this.f23575r;
    }

    public int getDividerInsetStart() {
        return this.f23574q;
    }

    public int getDividerThickness() {
        return this.f23572o;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int width;
        int i8;
        super.onDraw(canvas);
        boolean z8 = getLayoutDirection() == 1;
        int i9 = z8 ? this.f23575r : this.f23574q;
        if (z8) {
            width = getWidth();
            i8 = this.f23574q;
        } else {
            width = getWidth();
            i8 = this.f23575r;
        }
        this.f23571n.setBounds(i9, 0, width - i8, getBottom() - getTop());
        this.f23571n.draw(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        int mode = View.MeasureSpec.getMode(i9);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i10 = this.f23572o;
            if (i10 > 0 && measuredHeight != i10) {
                measuredHeight = i10;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(int i8) {
        if (this.f23573p != i8) {
            this.f23573p = i8;
            this.f23571n.m3241d0(ColorStateList.valueOf(i8));
            invalidate();
        }
    }

    public void setDividerColorResource(int i8) {
        setDividerColor(AbstractC0274b.m1180c(getContext(), i8));
    }

    public void setDividerInsetEnd(int i8) {
        this.f23575r = i8;
    }

    public void setDividerInsetEndResource(int i8) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i8));
    }

    public void setDividerInsetStart(int i8) {
        this.f23574q = i8;
    }

    public void setDividerInsetStartResource(int i8) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i8));
    }

    public void setDividerThickness(int i8) {
        if (this.f23572o != i8) {
            this.f23572o = i8;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(int i8) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i8));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialDivider(Context context, AttributeSet attributeSet, int i8) {
        int i9 = f23570s;
        super(AbstractC1137a.m5083d(context, attributeSet, i8, i9), attributeSet, i8);
        Context context2 = getContext();
        this.f23571n = new C0718h();
        TypedArray typedArrayM27233h = AbstractC5480k.m27233h(context2, attributeSet, AbstractC6960j.f30340K2, i8, i9, new int[0]);
        this.f23572o = typedArrayM27233h.getDimensionPixelSize(AbstractC6960j.f30364O2, getResources().getDimensionPixelSize(AbstractC6953c.f30153v));
        this.f23574q = typedArrayM27233h.getDimensionPixelOffset(AbstractC6960j.f30358N2, 0);
        this.f23575r = typedArrayM27233h.getDimensionPixelOffset(AbstractC6960j.f30352M2, 0);
        setDividerColor(AbstractC0342c.m1399a(context2, typedArrayM27233h, AbstractC6960j.f30346L2).getDefaultColor());
        typedArrayM27233h.recycle();
    }
}
