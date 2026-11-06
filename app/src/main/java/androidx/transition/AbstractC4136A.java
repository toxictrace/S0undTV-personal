package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;

/* JADX INFO: renamed from: androidx.transition.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4136A {

    /* JADX INFO: renamed from: a */
    private static final AbstractC4139D f19342a;

    /* JADX INFO: renamed from: b */
    static final Property f19343b;

    /* JADX INFO: renamed from: c */
    static final Property f19344c;

    /* JADX INFO: renamed from: androidx.transition.A$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(AbstractC4136A.m21713b(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f9) {
            AbstractC4136A.m21716e(view, f9.floatValue());
        }
    }

    /* JADX INFO: renamed from: androidx.transition.A$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends Property {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return view.getClipBounds();
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            view.setClipBounds(rect);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f19342a = new C4148M();
        } else {
            f19342a = new C4147L();
        }
        f19343b = new a(Float.class, "translationAlpha");
        f19344c = new b(Rect.class, "clipBounds");
    }

    /* JADX INFO: renamed from: a */
    static void m21712a(View view) {
        f19342a.m21726a(view);
    }

    /* JADX INFO: renamed from: b */
    static float m21713b(View view) {
        return f19342a.mo21727b(view);
    }

    /* JADX INFO: renamed from: c */
    static void m21714c(View view) {
        f19342a.m21728c(view);
    }

    /* JADX INFO: renamed from: d */
    static void m21715d(View view, int i8, int i9, int i10, int i11) {
        f19342a.mo21729d(view, i8, i9, i10, i11);
    }

    /* JADX INFO: renamed from: e */
    static void m21716e(View view, float f9) {
        f19342a.mo21730e(view, f9);
    }

    /* JADX INFO: renamed from: f */
    static void m21717f(View view, int i8) {
        f19342a.mo21731f(view, i8);
    }

    /* JADX INFO: renamed from: g */
    static void m21718g(View view, Matrix matrix) {
        f19342a.mo21732g(view, matrix);
    }

    /* JADX INFO: renamed from: h */
    static void m21719h(View view, Matrix matrix) {
        f19342a.mo21733h(view, matrix);
    }
}
