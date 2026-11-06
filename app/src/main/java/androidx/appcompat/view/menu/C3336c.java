package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3336c extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    C3337d f13518a;

    /* JADX INFO: renamed from: b */
    private int f13519b = -1;

    /* JADX INFO: renamed from: c */
    private boolean f13520c;

    /* JADX INFO: renamed from: d */
    private final boolean f13521d;

    /* JADX INFO: renamed from: e */
    private final LayoutInflater f13522e;

    /* JADX INFO: renamed from: f */
    private final int f13523f;

    public C3336c(C3337d c3337d, LayoutInflater layoutInflater, boolean z8, int i8) {
        this.f13521d = z8;
        this.f13522e = layoutInflater;
        this.f13518a = c3337d;
        this.f13523f = i8;
        m14921a();
    }

    /* JADX INFO: renamed from: a */
    void m14921a() {
        C3338e c3338eM14968t = this.f13518a.m14968t();
        if (c3338eM14968t != null) {
            ArrayList arrayListM14970v = this.f13518a.m14970v();
            int size = arrayListM14970v.size();
            for (int i8 = 0; i8 < size; i8++) {
                if (((C3338e) arrayListM14970v.get(i8)) == c3338eM14968t) {
                    this.f13519b = i8;
                    return;
                }
            }
        }
        this.f13519b = -1;
    }

    /* JADX INFO: renamed from: b */
    public C3337d m14922b() {
        return this.f13518a;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C3338e getItem(int i8) {
        ArrayList arrayListM14970v = this.f13521d ? this.f13518a.m14970v() : this.f13518a.m14933A();
        int i9 = this.f13519b;
        if (i9 >= 0 && i8 >= i9) {
            i8++;
        }
        return (C3338e) arrayListM14970v.get(i8);
    }

    /* JADX INFO: renamed from: d */
    public void m14924d(boolean z8) {
        this.f13520c = z8;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList arrayListM14970v = this.f13521d ? this.f13518a.m14970v() : this.f13518a.m14933A();
        return this.f13519b < 0 ? arrayListM14970v.size() : arrayListM14970v.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i8) {
        return i8;
    }

    @Override // android.widget.Adapter
    public View getView(int i8, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f13522e.inflate(this.f13523f, viewGroup, false);
        }
        int groupId = getItem(i8).getGroupId();
        int i9 = i8 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f13518a.mo14935C() && groupId != (i9 >= 0 ? getItem(i9).getGroupId() : groupId));
        InterfaceC3342i.a aVar = (InterfaceC3342i.a) view;
        if (this.f13520c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.mo14872d(getItem(i8), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        m14921a();
        super.notifyDataSetChanged();
    }
}
