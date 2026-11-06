package androidx.core.widget;

import android.widget.ListView;

/* JADX INFO: renamed from: androidx.core.widget.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3484e extends AbstractViewOnTouchListenerC3480a {

    /* JADX INFO: renamed from: F */
    private final ListView f15107F;

    public C3484e(ListView listView) {
        super(listView);
        this.f15107F = listView;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC3480a
    /* JADX INFO: renamed from: a */
    public boolean mo15934a(int i8) {
        return false;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC3480a
    /* JADX INFO: renamed from: b */
    public boolean mo15935b(int i8) {
        ListView listView = this.f15107F;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i9 = firstVisiblePosition + childCount;
        if (i8 > 0) {
            if (i9 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i8 >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.core.widget.AbstractViewOnTouchListenerC3480a
    /* JADX INFO: renamed from: j */
    public void mo15937j(int i8, int i9) {
        this.f15107F.scrollListBy(i9);
    }
}
