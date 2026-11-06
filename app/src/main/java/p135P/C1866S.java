package p135P;

import android.R;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: renamed from: P.S */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1866S {

    /* JADX INFO: renamed from: a */
    private final c f8145a;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P.S$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a extends c {

        /* JADX INFO: renamed from: a */
        private final View f8146a;

        a(View view) {
            this.f8146a = view;
        }

        @Override // p135P.C1866S.c
        /* JADX INFO: renamed from: a */
        void mo8922a() {
            final View viewFindViewById = this.f8146a;
            if (viewFindViewById == null) {
                return;
            }
            if (viewFindViewById.isInEditMode() || viewFindViewById.onCheckIsTextEditor()) {
                viewFindViewById.requestFocus();
            } else {
                viewFindViewById = viewFindViewById.getRootView().findFocus();
            }
            if (viewFindViewById == null) {
                viewFindViewById = this.f8146a.getRootView().findViewById(R.id.content);
            }
            if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
                return;
            }
            viewFindViewById.post(new Runnable() { // from class: P.Q
                @Override // java.lang.Runnable
                public final void run() {
                    View view = viewFindViewById;
                    ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                }
            });
        }
    }

    /* JADX INFO: renamed from: P.S$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c {
        c() {
        }

        /* JADX INFO: renamed from: a */
        abstract void mo8922a();
    }

    public C1866S(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f8145a = new b(view);
        } else {
            this.f8145a = new a(view);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m8920a() {
        this.f8145a.mo8922a();
    }

    /* JADX INFO: renamed from: P.S$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b extends a {

        /* JADX INFO: renamed from: b */
        private View f8147b;

        /* JADX INFO: renamed from: c */
        private WindowInsetsController f8148c;

        b(View view) {
            super(view);
            this.f8147b = view;
        }

        @Override // p135P.C1866S.a, p135P.C1866S.c
        /* JADX INFO: renamed from: a */
        void mo8922a() {
            View view = this.f8147b;
            if (view != null && Build.VERSION.SDK_INT < 33) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
            }
            WindowInsetsController windowInsetsController = this.f8148c;
            if (windowInsetsController == null) {
                View view2 = this.f8147b;
                windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
            }
            if (windowInsetsController != null) {
                windowInsetsController.show(WindowInsets.Type.ime());
            }
            super.mo8922a();
        }

        b(WindowInsetsController windowInsetsController) {
            super(null);
            this.f8148c = windowInsetsController;
        }
    }

    C1866S(WindowInsetsController windowInsetsController) {
        this.f8145a = new b(windowInsetsController);
    }
}
