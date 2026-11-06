package androidx.leanback.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.leanback.widget.L */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3684L {

    /* JADX INFO: renamed from: a */
    private static final Rect f16599a = new Rect();

    /* JADX INFO: renamed from: a */
    static int m18343a(View view, C3683K.a aVar, int i8) {
        View viewFindViewById;
        GridLayoutManager.C3674f c3674f = (GridLayoutManager.C3674f) view.getLayoutParams();
        int i9 = aVar.f16593a;
        if (i9 == 0 || (viewFindViewById = view.findViewById(i9)) == null) {
            viewFindViewById = view;
        }
        int iM18274r = aVar.f16595c;
        if (i8 != 0) {
            if (aVar.f16597e) {
                float f9 = aVar.f16596d;
                if (f9 == 0.0f) {
                    iM18274r += viewFindViewById.getPaddingTop();
                } else if (f9 == 100.0f) {
                    iM18274r -= viewFindViewById.getPaddingBottom();
                }
            }
            if (aVar.f16596d != -1.0f) {
                iM18274r += (int) (((viewFindViewById == view ? c3674f.m18268l(viewFindViewById) : viewFindViewById.getHeight()) * aVar.f16596d) / 100.0f);
            }
            if (view != viewFindViewById) {
                Rect rect = f16599a;
                rect.top = iM18274r;
                ((ViewGroup) view).offsetDescendantRectToMyCoords(viewFindViewById, rect);
                iM18274r = rect.top - c3674f.m18274r();
            }
            return aVar.m18336e() ? iM18274r + viewFindViewById.getBaseline() : iM18274r;
        }
        if (view.getLayoutDirection() != 1) {
            if (aVar.f16597e) {
                float f10 = aVar.f16596d;
                if (f10 == 0.0f) {
                    iM18274r += viewFindViewById.getPaddingLeft();
                } else if (f10 == 100.0f) {
                    iM18274r -= viewFindViewById.getPaddingRight();
                }
            }
            if (aVar.f16596d != -1.0f) {
                iM18274r += (int) (((viewFindViewById == view ? c3674f.m18275s(viewFindViewById) : viewFindViewById.getWidth()) * aVar.f16596d) / 100.0f);
            }
            if (view == viewFindViewById) {
                return iM18274r;
            }
            Rect rect2 = f16599a;
            rect2.left = iM18274r;
            ((ViewGroup) view).offsetDescendantRectToMyCoords(viewFindViewById, rect2);
            return rect2.left - c3674f.m18270n();
        }
        int iM18275s = (viewFindViewById == view ? c3674f.m18275s(viewFindViewById) : viewFindViewById.getWidth()) - iM18274r;
        if (aVar.f16597e) {
            float f11 = aVar.f16596d;
            if (f11 == 0.0f) {
                iM18275s -= viewFindViewById.getPaddingRight();
            } else if (f11 == 100.0f) {
                iM18275s += viewFindViewById.getPaddingLeft();
            }
        }
        if (aVar.f16596d != -1.0f) {
            iM18275s -= (int) (((viewFindViewById == view ? c3674f.m18275s(viewFindViewById) : viewFindViewById.getWidth()) * aVar.f16596d) / 100.0f);
        }
        if (view == viewFindViewById) {
            return iM18275s;
        }
        Rect rect3 = f16599a;
        rect3.right = iM18275s;
        ((ViewGroup) view).offsetDescendantRectToMyCoords(viewFindViewById, rect3);
        return rect3.right + c3674f.m18272p();
    }
}
