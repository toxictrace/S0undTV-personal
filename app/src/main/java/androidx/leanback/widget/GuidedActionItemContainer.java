package androidx.leanback.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class GuidedActionItemContainer extends AbstractC3695S {

    /* JADX INFO: renamed from: q */
    private boolean f16553q;

    public GuidedActionItemContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: b */
    public void m18287b(boolean z8) {
        this.f16553q = z8;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i8) {
        if (this.f16553q || !AbstractC3664E0.m18049a(this, view)) {
            return super.focusSearch(view, i8);
        }
        View viewFocusSearch = super.focusSearch(view, i8);
        if (AbstractC3664E0.m18049a(this, viewFocusSearch)) {
            return viewFocusSearch;
        }
        return null;
    }

    public GuidedActionItemContainer(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f16553q = true;
    }
}
