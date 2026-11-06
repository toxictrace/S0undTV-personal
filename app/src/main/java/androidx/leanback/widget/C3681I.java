package androidx.leanback.widget;

import android.view.ViewGroup;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: androidx.leanback.widget.I */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3681I extends AbstractC3747n0 {
    public C3681I() {
        m18647E(null);
    }

    @Override // androidx.leanback.widget.AbstractC3747n0
    /* JADX INFO: renamed from: k */
    protected AbstractC3747n0.b mo18326k(ViewGroup viewGroup) {
        RelativeLayout relativeLayout = new RelativeLayout(viewGroup.getContext());
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(0, 0));
        return new AbstractC3747n0.b(relativeLayout);
    }
}
