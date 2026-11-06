package p135P;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import p009B.AbstractC0108b;

/* JADX INFO: renamed from: P.f0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1897f0 {

    /* JADX INFO: renamed from: a */
    private static final WindowInsets f8206a = C1935y0.f8276b.m9259B();

    /* JADX INFO: renamed from: b */
    static boolean f8207b = false;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ WindowInsets m9139a(WindowInsets[] windowInsetsArr, View.OnApplyWindowInsetsListener onApplyWindowInsetsListener, View view, WindowInsets windowInsets) {
        windowInsetsArr[0] = onApplyWindowInsetsListener != null ? onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets) : view.onApplyWindowInsets(windowInsets);
        return f8206a;
    }

    /* JADX INFO: renamed from: b */
    static WindowInsets m9140b(View view, WindowInsets windowInsets) {
        Object tag = view.getTag(AbstractC0108b.f296M);
        Object tag2 = view.getTag(AbstractC0108b.f304U);
        final View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = tag instanceof View.OnApplyWindowInsetsListener ? (View.OnApplyWindowInsetsListener) tag : tag2 instanceof View.OnApplyWindowInsetsListener ? (View.OnApplyWindowInsetsListener) tag2 : null;
        final WindowInsets[] windowInsetsArr = {f8206a};
        view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: P.e0
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets2) {
                return AbstractC1897f0.m9139a(windowInsetsArr, onApplyWindowInsetsListener, view2, windowInsets2);
            }
        });
        view.dispatchApplyWindowInsets(windowInsets);
        Object tag3 = view.getTag(AbstractC0108b.f295L);
        if (tag3 instanceof View.OnApplyWindowInsetsListener) {
            onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) tag3;
        }
        view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListener);
        WindowInsets windowInsets2 = windowInsetsArr[0];
        if (windowInsets2 != null && !windowInsets2.isConsumed() && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                m9140b(viewGroup.getChildAt(i8), windowInsetsArr[0]);
            }
        }
        WindowInsets windowInsets3 = windowInsetsArr[0];
        return windowInsets3 != null ? windowInsets3 : f8206a;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m9141c(ViewGroup viewGroup) {
        return viewGroup.isTransitionGroup();
    }
}
