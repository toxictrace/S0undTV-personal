package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: androidx.transition.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4139D {

    /* JADX INFO: renamed from: a */
    private static boolean f19345a = true;

    /* JADX INFO: renamed from: b */
    private static Field f19346b;

    /* JADX INFO: renamed from: c */
    private static boolean f19347c;

    /* JADX INFO: renamed from: androidx.transition.D$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static float m21734a(View view) {
            return view.getTransitionAlpha();
        }

        /* JADX INFO: renamed from: b */
        static void m21735b(View view, float f9) {
            view.setTransitionAlpha(f9);
        }
    }

    AbstractC4139D() {
    }

    /* JADX INFO: renamed from: b */
    public float mo21727b(View view) {
        if (f19345a) {
            try {
                return a.m21734a(view);
            } catch (NoSuchMethodError unused) {
                f19345a = false;
            }
        }
        return view.getAlpha();
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo21729d(View view, int i8, int i9, int i10, int i11);

    /* JADX INFO: renamed from: e */
    public void mo21730e(View view, float f9) {
        if (f19345a) {
            try {
                a.m21735b(view, f9);
                return;
            } catch (NoSuchMethodError unused) {
                f19345a = false;
            }
        }
        view.setAlpha(f9);
    }

    /* JADX INFO: renamed from: f */
    public void mo21731f(View view, int i8) {
        if (!f19347c) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f19346b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsApi19", "fetchViewFlagsField: ");
            }
            f19347c = true;
        }
        Field field = f19346b;
        if (field != null) {
            try {
                f19346b.setInt(view, i8 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo21732g(View view, Matrix matrix);

    /* JADX INFO: renamed from: h */
    public abstract void mo21733h(View view, Matrix matrix);

    /* JADX INFO: renamed from: a */
    public void m21726a(View view) {
    }

    /* JADX INFO: renamed from: c */
    public void m21728c(View view) {
    }
}
