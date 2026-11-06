package androidx.leanback.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import p354m0.AbstractC6596g;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class GuidedActionsRelativeLayout extends RelativeLayout {

    /* JADX INFO: renamed from: n */
    private float f16554n;

    /* JADX INFO: renamed from: o */
    private boolean f16555o;

    /* JADX INFO: renamed from: p */
    private InterfaceC3678a f16556p;

    /* JADX INFO: renamed from: androidx.leanback.widget.GuidedActionsRelativeLayout$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface InterfaceC3678a {
        /* JADX INFO: renamed from: a */
        boolean mo18022a(KeyEvent keyEvent);
    }

    public GuidedActionsRelativeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: a */
    public void m18288a(InterfaceC3678a interfaceC3678a) {
        this.f16556p = interfaceC3678a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        InterfaceC3678a interfaceC3678a = this.f16556p;
        if (interfaceC3678a == null || !interfaceC3678a.mo18022a(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        super.onLayout(z8, i8, i9, i10, i11);
        this.f16555o = false;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        View viewFindViewById;
        int size = View.MeasureSpec.getSize(i9);
        if (size > 0 && (viewFindViewById = findViewById(AbstractC6596g.f29097S)) != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams();
            if (marginLayoutParams.topMargin < 0 && !this.f16555o) {
                this.f16555o = true;
            }
            if (this.f16555o) {
                marginLayoutParams.topMargin = (int) ((this.f16554n * size) / 100.0f);
            }
        }
        super.onMeasure(i8, i9);
    }

    public GuidedActionsRelativeLayout(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f16555o = false;
        this.f16554n = GuidanceStylingRelativeLayout.m18286a(context);
    }
}
