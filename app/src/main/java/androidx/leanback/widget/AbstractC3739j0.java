package androidx.leanback.widget;

import android.graphics.Outline;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: renamed from: androidx.leanback.widget.j0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3739j0 {

    /* JADX INFO: renamed from: a */
    private static SparseArray f16948a;

    /* JADX INFO: renamed from: androidx.leanback.widget.j0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a */
        private int f16949a;

        a(int i8) {
            this.f16949a = i8;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f16949a);
            outline.setAlpha(1.0f);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18620a(View view, boolean z8, int i8) {
        if (z8) {
            if (f16948a == null) {
                f16948a = new SparseArray();
            }
            ViewOutlineProvider aVar = (ViewOutlineProvider) f16948a.get(i8);
            if (aVar == null) {
                aVar = new a(i8);
                if (f16948a.size() < 32) {
                    f16948a.put(i8, aVar);
                }
            }
            view.setOutlineProvider(aVar);
        } else {
            view.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        }
        view.setClipToOutline(z8);
    }
}
