package p135P;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: P.i0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1903i0 {
    /* JADX INFO: renamed from: a */
    public static boolean m9152a(ViewParent viewParent, View view, float f9, float f10, boolean z8) {
        try {
            return viewParent.onNestedFling(view, f9, f10, z8);
        } catch (AbstractMethodError e9) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedFling", e9);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m9153b(ViewParent viewParent, View view, float f9, float f10) {
        try {
            return viewParent.onNestedPreFling(view, f9, f10);
        } catch (AbstractMethodError e9) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreFling", e9);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m9154c(ViewParent viewParent, View view, int i8, int i9, int[] iArr, int i10) {
        if (viewParent instanceof InterfaceC1839E) {
            ((InterfaceC1839E) viewParent).mo8885g(view, i8, i9, iArr, i10);
            return;
        }
        if (i10 == 0) {
            try {
                viewParent.onNestedPreScroll(view, i8, i9, iArr);
            } catch (AbstractMethodError e9) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreScroll", e9);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m9155d(ViewParent viewParent, View view, int i8, int i9, int i10, int i11, int i12, int[] iArr) {
        if (viewParent instanceof InterfaceC1841F) {
            ((InterfaceC1841F) viewParent).mo8887b(view, i8, i9, i10, i11, i12, iArr);
            return;
        }
        iArr[0] = iArr[0] + i10;
        iArr[1] = iArr[1] + i11;
        if (viewParent instanceof InterfaceC1839E) {
            ((InterfaceC1839E) viewParent).mo8881c(view, i8, i9, i10, i11, i12);
            return;
        }
        if (i12 == 0) {
            try {
                viewParent.onNestedScroll(view, i8, i9, i10, i11);
            } catch (AbstractMethodError e9) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScroll", e9);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m9156e(ViewParent viewParent, View view, View view2, int i8, int i9) {
        if (viewParent instanceof InterfaceC1839E) {
            ((InterfaceC1839E) viewParent).mo8883e(view, view2, i8, i9);
            return;
        }
        if (i9 == 0) {
            try {
                viewParent.onNestedScrollAccepted(view, view2, i8);
            } catch (AbstractMethodError e9) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScrollAccepted", e9);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m9157f(ViewParent viewParent, View view, View view2, int i8, int i9) {
        if (viewParent instanceof InterfaceC1839E) {
            return ((InterfaceC1839E) viewParent).mo8882d(view, view2, i8, i9);
        }
        if (i9 != 0) {
            return false;
        }
        try {
            return viewParent.onStartNestedScroll(view, view2, i8);
        } catch (AbstractMethodError e9) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStartNestedScroll", e9);
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m9158g(ViewParent viewParent, View view, int i8) {
        if (viewParent instanceof InterfaceC1839E) {
            ((InterfaceC1839E) viewParent).mo8884f(view, i8);
            return;
        }
        if (i8 == 0) {
            try {
                viewParent.onStopNestedScroll(view);
            } catch (AbstractMethodError e9) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStopNestedScroll", e9);
            }
        }
    }
}
