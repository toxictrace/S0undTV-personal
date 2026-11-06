package androidx.transition;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* JADX INFO: renamed from: androidx.transition.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4158i implements TypeEvaluator {

    /* JADX INFO: renamed from: a */
    private Rect f19429a;

    C4158i() {
    }

    @Override // android.animation.TypeEvaluator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Rect evaluate(float f9, Rect rect, Rect rect2) {
        int i8 = rect.left;
        int i9 = i8 + ((int) ((rect2.left - i8) * f9));
        int i10 = rect.top;
        int i11 = i10 + ((int) ((rect2.top - i10) * f9));
        int i12 = rect.right;
        int i13 = i12 + ((int) ((rect2.right - i12) * f9));
        int i14 = rect.bottom;
        int i15 = i14 + ((int) ((rect2.bottom - i14) * f9));
        Rect rect3 = this.f19429a;
        if (rect3 == null) {
            return new Rect(i9, i11, i13, i15);
        }
        rect3.set(i9, i11, i13, i15);
        return this.f19429a;
    }
}
