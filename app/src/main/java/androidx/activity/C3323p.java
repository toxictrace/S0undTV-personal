package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.AbstractC3816m;
import androidx.lifecycle.InterfaceC3818o;
import androidx.lifecycle.InterfaceC3820q;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: androidx.activity.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3323p implements InterfaceC3818o {

    /* JADX INFO: renamed from: o */
    private static int f13402o;

    /* JADX INFO: renamed from: p */
    private static Field f13403p;

    /* JADX INFO: renamed from: q */
    private static Field f13404q;

    /* JADX INFO: renamed from: r */
    private static Field f13405r;

    /* JADX INFO: renamed from: n */
    private Activity f13406n;

    C3323p(Activity activity) {
        this.f13406n = activity;
    }

    /* JADX INFO: renamed from: d */
    private static void m14823d() {
        try {
            f13402o = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            f13404q = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            f13405r = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            f13403p = declaredField3;
            declaredField3.setAccessible(true);
            f13402o = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.lifecycle.InterfaceC3818o
    /* JADX INFO: renamed from: c */
    public void mo13172c(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar) {
        if (aVar != AbstractC3816m.a.ON_DESTROY) {
            return;
        }
        if (f13402o == 0) {
            m14823d();
        }
        if (f13402o == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f13406n.getSystemService("input_method");
            try {
                Object obj = f13403p.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            try {
                                View view = (View) f13404q.get(inputMethodManager);
                                if (view == null) {
                                    return;
                                }
                                if (view.isAttachedToWindow()) {
                                    return;
                                }
                                try {
                                    f13405r.set(inputMethodManager, null);
                                    inputMethodManager.isActive();
                                } catch (IllegalAccessException unused) {
                                }
                            } catch (ClassCastException unused2) {
                            }
                        } catch (IllegalAccessException unused3) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (IllegalAccessException unused4) {
            }
        }
    }
}
