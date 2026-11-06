package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import p453x.AbstractC7748l;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3455j extends AbstractC3448c {

    /* JADX INFO: renamed from: w */
    private boolean f14947w;

    /* JADX INFO: renamed from: x */
    private boolean f14948x;

    public AbstractC3455j(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.constraintlayout.widget.AbstractC3448c
    /* JADX INFO: renamed from: f */
    protected void mo15671f(ConstraintLayout constraintLayout) {
        m15670e(constraintLayout);
    }

    @Override // androidx.constraintlayout.widget.AbstractC3448c
    /* JADX INFO: renamed from: i */
    protected void mo15628i(AttributeSet attributeSet) {
        super.mo15628i(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC3453h.f14696V0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i8);
                if (index == AbstractC3453h.f14755c1) {
                    this.f14947w = true;
                } else if (index == AbstractC3453h.f14811j1) {
                    this.f14948x = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.AbstractC3448c, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f14947w || this.f14948x) {
            ViewParent parent = getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                int visibility = getVisibility();
                float elevation = getElevation();
                for (int i8 = 0; i8 < this.f14370o; i8++) {
                    View viewM15646q = constraintLayout.m15646q(this.f14369n[i8]);
                    if (viewM15646q != null) {
                        if (this.f14947w) {
                            viewM15646q.setVisibility(visibility);
                        }
                        if (this.f14948x && elevation > 0.0f) {
                            viewM15646q.setTranslationZ(viewM15646q.getTranslationZ() + elevation);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo15630p(AbstractC7748l abstractC7748l, int i8, int i9);

    @Override // android.view.View
    public void setElevation(float f9) {
        super.setElevation(f9);
        m15669d();
    }

    @Override // android.view.View
    public void setVisibility(int i8) {
        super.setVisibility(i8);
        m15669d();
    }
}
