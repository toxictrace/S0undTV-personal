package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.widget.C3393Y;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements C3337d.b, InterfaceC3342i, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: p */
    private static final int[] f13452p = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: n */
    private C3337d f13453n;

    /* JADX INFO: renamed from: o */
    private int f13454o;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // androidx.appcompat.view.menu.C3337d.b
    /* JADX INFO: renamed from: a */
    public boolean mo14877a(C3338e c3338e) {
        return this.f13453n.m14941I(c3338e, 0);
    }

    public int getWindowAnimations() {
        return this.f13454o;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i8, long j8) {
        mo14877a((C3338e) getAdapter().getItem(i8));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C3393Y c3393yM15340u = C3393Y.m15340u(context, attributeSet, f13452p, i8, 0);
        if (c3393yM15340u.m15358r(0)) {
            setBackgroundDrawable(c3393yM15340u.m15347g(0));
        }
        if (c3393yM15340u.m15358r(1)) {
            setDivider(c3393yM15340u.m15347g(1));
        }
        c3393yM15340u.m15360w();
    }
}
