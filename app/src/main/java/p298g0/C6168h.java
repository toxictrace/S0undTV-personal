package p298g0;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import androidx.emoji2.text.C3561f;

/* JADX INFO: renamed from: g0.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C6168h implements TransformationMethod {

    /* JADX INFO: renamed from: n */
    private final TransformationMethod f27737n;

    C6168h(TransformationMethod transformationMethod) {
        this.f27737n = transformationMethod;
    }

    /* JADX INFO: renamed from: a */
    public TransformationMethod m30797a() {
        return this.f27737n;
    }

    @Override // android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f27737n;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        return (charSequence == null || C3561f.m16855c().m16863e() != 1) ? charSequence : C3561f.m16855c().m16868p(charSequence);
    }

    @Override // android.text.method.TransformationMethod
    public void onFocusChanged(View view, CharSequence charSequence, boolean z8, int i8, Rect rect) {
        TransformationMethod transformationMethod = this.f27737n;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z8, i8, rect);
        }
    }
}
