package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import p023C4.AbstractC0264d;
import p395q4.AbstractC6951a;
import p395q4.AbstractC6953c;
import p395q4.AbstractC6955e;
import p404r4.AbstractC7133a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* JADX INFO: renamed from: n */
    private TextView f23822n;

    /* JADX INFO: renamed from: o */
    private Button f23823o;

    /* JADX INFO: renamed from: p */
    private Button f23824p;

    /* JADX INFO: renamed from: q */
    private final TimeInterpolator f23825q;

    /* JADX INFO: renamed from: r */
    private int f23826r;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23825q = AbstractC0264d.m1117g(context, AbstractC6951a.f30061C, AbstractC7133a.f31092b);
    }

    /* JADX INFO: renamed from: a */
    private static void m27337a(View view, int i8, int i9) {
        if (view.isPaddingRelative()) {
            view.setPaddingRelative(view.getPaddingStart(), i8, view.getPaddingEnd(), i9);
        } else {
            view.setPadding(view.getPaddingLeft(), i8, view.getPaddingRight(), i9);
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m27338b(int i8, int i9, int i10) {
        boolean z8;
        if (i8 != getOrientation()) {
            setOrientation(i8);
            z8 = true;
        } else {
            z8 = false;
        }
        if (this.f23822n.getPaddingTop() == i9 && this.f23822n.getPaddingBottom() == i10) {
            return z8;
        }
        m27337a(this.f23822n, i9, i10);
        return true;
    }

    public Button getActionView() {
        return this.f23823o;
    }

    public Button getCloseView() {
        return this.f23824p;
    }

    public TextView getMessageView() {
        return this.f23822n;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f23822n = (TextView) findViewById(AbstractC6955e.f30169F);
        this.f23823o = (Button) findViewById(AbstractC6955e.f30168E);
        this.f23824p = (Button) findViewById(AbstractC6955e.f30166C);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        super.onMeasure(i8, i9);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(AbstractC6953c.f30134d);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(AbstractC6953c.f30132c);
        Layout layout = this.f23822n.getLayout();
        boolean z8 = layout != null && layout.getLineCount() > 1;
        if (!z8 || this.f23826r <= 0 || this.f23823o.getMeasuredWidth() <= this.f23826r) {
            if (!z8) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!m27338b(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!m27338b(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i8, i9);
    }

    public void setMaxInlineActionWidth(int i8) {
        this.f23826r = i8;
    }
}
