package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import p362n.InterfaceC6685b;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: androidx.appcompat.view.menu.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3339f implements InterfaceC6685b, InterfaceC3341h, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: n */
    private Rect f13581n;

    AbstractC3339f() {
    }

    /* JADX INFO: renamed from: o */
    protected static int m15003o(ListAdapter listAdapter, ViewGroup viewGroup, Context context, int i8) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i9 = 0;
        int i10 = 0;
        View view = null;
        for (int i11 = 0; i11 < count; i11++) {
            int itemViewType = listAdapter.getItemViewType(i11);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            if (viewGroup == null) {
                viewGroup = new FrameLayout(context);
            }
            view = listAdapter.getView(i11, view, viewGroup);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i8) {
                return i8;
            }
            if (measuredWidth > i9) {
                i9 = measuredWidth;
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: x */
    protected static boolean m15004x(C3337d c3337d) {
        int size = c3337d.size();
        for (int i8 = 0; i8 < size; i8++) {
            MenuItem item = c3337d.getItem(i8);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    protected static C3336c m15005y(ListAdapter listAdapter) {
        return listAdapter instanceof HeaderViewListAdapter ? (C3336c) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C3336c) listAdapter;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: d */
    public boolean mo14886d(C3337d c3337d, C3338e c3338e) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: f */
    public boolean mo14888f(C3337d c3337d, C3338e c3338e) {
        return false;
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo14909l(C3337d c3337d);

    /* JADX INFO: renamed from: m */
    protected boolean mo14910m() {
        return true;
    }

    /* JADX INFO: renamed from: n */
    public Rect m15006n() {
        return this.f13581n;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i8, long j8) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        m15005y(listAdapter).f13518a.m14942J((MenuItem) listAdapter.getItem(i8), this, mo14910m() ? 0 : 4);
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo14911p(View view);

    /* JADX INFO: renamed from: q */
    public void m15007q(Rect rect) {
        this.f13581n = rect;
    }

    /* JADX INFO: renamed from: r */
    public abstract void mo14912r(boolean z8);

    /* JADX INFO: renamed from: s */
    public abstract void mo14913s(int i8);

    /* JADX INFO: renamed from: t */
    public abstract void mo14914t(int i8);

    /* JADX INFO: renamed from: u */
    public abstract void mo14915u(PopupWindow.OnDismissListener onDismissListener);

    /* JADX INFO: renamed from: v */
    public abstract void mo14916v(boolean z8);

    /* JADX INFO: renamed from: w */
    public abstract void mo14917w(int i8);

    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: i */
    public void mo14891i(Context context, C3337d c3337d) {
    }
}
