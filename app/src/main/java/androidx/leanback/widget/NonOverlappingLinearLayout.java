package androidx.leanback.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class NonOverlappingLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: n */
    boolean f16626n;

    /* JADX INFO: renamed from: o */
    boolean f16627o;

    /* JADX INFO: renamed from: p */
    final ArrayList f16628p;

    public NonOverlappingLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void focusableViewAvailable(View view) {
        int iIndexOfChild;
        if (!this.f16627o) {
            super.focusableViewAvailable(view);
            return;
        }
        View view2 = view;
        while (true) {
            if (view2 == this || view2 == null) {
                iIndexOfChild = -1;
                break;
            } else {
                if (view2.getParent() == this) {
                    iIndexOfChild = indexOfChild(view2);
                    break;
                }
                view2 = (View) view2.getParent();
            }
        }
        if (iIndexOfChild != -1) {
            ((ArrayList) this.f16628p.get(iIndexOfChild)).add(view);
        }
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0019  */
    /* JADX WARN: Code duplicated, block: B:16:0x001e A[Catch: all -> 0x0014, LOOP:0: B:16:0x001e->B:18:0x002a, LOOP_START, TRY_ENTER, TryCatch #0 {all -> 0x0014, blocks: (B:6:0x0006, B:8:0x000c, B:16:0x001e, B:18:0x002a, B:19:0x0035, B:21:0x0041), top: B:53:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x002a A[Catch: all -> 0x0014, LOOP:0: B:16:0x001e->B:18:0x002a, LOOP_END, TryCatch #0 {all -> 0x0014, blocks: (B:6:0x0006, B:8:0x000c, B:16:0x001e, B:18:0x002a, B:19:0x0035, B:21:0x0041), top: B:53:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0041 A[Catch: all -> 0x0014, LOOP:1: B:19:0x0035->B:21:0x0041, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x0014, blocks: (B:6:0x0006, B:8:0x000c, B:16:0x001e, B:18:0x002a, B:19:0x0035, B:21:0x0041), top: B:53:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0062  */
    /* JADX WARN: Code duplicated, block: B:32:0x0071 A[Catch: all -> 0x0085, TRY_LEAVE, TryCatch #1 {all -> 0x0085, blocks: (B:24:0x0052, B:27:0x005a, B:30:0x0063, B:32:0x0071), top: B:55:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x008f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0099 A[LOOP:5: B:40:0x0091->B:42:0x0099, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00af  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b9 A[LOOP:2: B:49:0x00b1->B:51:0x00b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c7  */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) throws Throwable {
        NonOverlappingLinearLayout nonOverlappingLinearLayout;
        Throwable th;
        boolean z9;
        int i12;
        int i13;
        int i14 = 0;
        try {
            if (!this.f16626n) {
                z9 = false;
                this.f16627o = z9;
                if (z9) {
                    while (this.f16628p.size() > getChildCount()) {
                        ArrayList arrayList = this.f16628p;
                        arrayList.remove(arrayList.size() - 1);
                    }
                    while (this.f16628p.size() < getChildCount()) {
                        this.f16628p.add(new ArrayList());
                    }
                }
                nonOverlappingLinearLayout = this;
                super.onLayout(z8, i8, i9, i10, i11);
                if (nonOverlappingLinearLayout.f16627o) {
                    for (i12 = 0; i12 < nonOverlappingLinearLayout.f16628p.size(); i12++) {
                        for (i13 = 0; i13 < ((ArrayList) nonOverlappingLinearLayout.f16628p.get(i12)).size(); i13++) {
                            super.focusableViewAvailable((View) ((ArrayList) nonOverlappingLinearLayout.f16628p.get(i12)).get(i13));
                        }
                    }
                }
                if (nonOverlappingLinearLayout.f16627o) {
                    nonOverlappingLinearLayout.f16627o = false;
                    while (i14 < nonOverlappingLinearLayout.f16628p.size()) {
                        ((ArrayList) nonOverlappingLinearLayout.f16628p.get(i14)).clear();
                        i14++;
                    }
                    return;
                }
                return;
            }
            try {
                if (getOrientation() == 0 && getLayoutDirection() == 1) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                this.f16627o = z9;
                if (z9) {
                    while (this.f16628p.size() > getChildCount()) {
                        ArrayList arrayList2 = this.f16628p;
                        arrayList2.remove(arrayList2.size() - 1);
                    }
                    while (this.f16628p.size() < getChildCount()) {
                        this.f16628p.add(new ArrayList());
                    }
                }
                nonOverlappingLinearLayout = this;
                try {
                    super.onLayout(z8, i8, i9, i10, i11);
                    if (nonOverlappingLinearLayout.f16627o) {
                        while (i12 < nonOverlappingLinearLayout.f16628p.size()) {
                            while (i13 < ((ArrayList) nonOverlappingLinearLayout.f16628p.get(i12)).size()) {
                                super.focusableViewAvailable((View) ((ArrayList) nonOverlappingLinearLayout.f16628p.get(i12)).get(i13));
                            }
                        }
                    }
                    if (nonOverlappingLinearLayout.f16627o) {
                        nonOverlappingLinearLayout.f16627o = false;
                        while (i14 < nonOverlappingLinearLayout.f16628p.size()) {
                            ((ArrayList) nonOverlappingLinearLayout.f16628p.get(i14)).clear();
                            i14++;
                        }
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    if (nonOverlappingLinearLayout.f16627o) {
                        throw th;
                    }
                    nonOverlappingLinearLayout.f16627o = false;
                    while (i14 < nonOverlappingLinearLayout.f16628p.size()) {
                        ((ArrayList) nonOverlappingLinearLayout.f16628p.get(i14)).clear();
                        i14++;
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                nonOverlappingLinearLayout = this;
            }
        } catch (Throwable th4) {
            th = th4;
            nonOverlappingLinearLayout = this;
        }
        if (nonOverlappingLinearLayout.f16627o) {
            throw th;
        }
        nonOverlappingLinearLayout.f16627o = false;
        while (i14 < nonOverlappingLinearLayout.f16628p.size()) {
            ((ArrayList) nonOverlappingLinearLayout.f16628p.get(i14)).clear();
            i14++;
        }
        throw th;
    }

    public void setFocusableViewAvailableFixEnabled(boolean z8) {
        this.f16626n = z8;
    }

    public NonOverlappingLinearLayout(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f16626n = false;
        this.f16628p = new ArrayList();
    }
}
