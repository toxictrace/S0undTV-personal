package androidx.core.widget;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: renamed from: androidx.core.widget.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3485f {
    /* JADX INFO: renamed from: a */
    public static void m15976a(PopupWindow popupWindow, boolean z8) {
        popupWindow.setOverlapAnchor(z8);
    }

    /* JADX INFO: renamed from: b */
    public static void m15977b(PopupWindow popupWindow, int i8) {
        popupWindow.setWindowLayoutType(i8);
    }

    /* JADX INFO: renamed from: c */
    public static void m15978c(PopupWindow popupWindow, View view, int i8, int i9, int i10) {
        popupWindow.showAsDropDown(view, i8, i9, i10);
    }
}
