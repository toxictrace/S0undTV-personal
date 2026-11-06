package androidx.leanback.widget;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: renamed from: androidx.leanback.widget.s0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3761s0 {

    /* JADX INFO: renamed from: a */
    static final ViewOutlineProvider f17052a = new a();

    /* JADX INFO: renamed from: androidx.leanback.widget.s0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends ViewOutlineProvider {
        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRect(0, 0, view.getWidth(), view.getHeight());
            outline.setAlpha(1.0f);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.s0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b {

        /* JADX INFO: renamed from: a */
        View f17053a;

        /* JADX INFO: renamed from: b */
        float f17054b;

        /* JADX INFO: renamed from: c */
        float f17055c;

        b() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m18729a(View view, float f9, float f10, int i8) {
        if (i8 > 0) {
            AbstractC3739j0.m18620a(view, true, i8);
        } else {
            view.setOutlineProvider(f17052a);
        }
        b bVar = new b();
        bVar.f17053a = view;
        bVar.f17054b = f9;
        bVar.f17055c = f10;
        view.setZ(f9);
        return bVar;
    }

    /* JADX INFO: renamed from: b */
    public static void m18730b(Object obj, float f9) {
        b bVar = (b) obj;
        View view = bVar.f17053a;
        float f10 = bVar.f17054b;
        view.setZ(f10 + (f9 * (bVar.f17055c - f10)));
    }
}
