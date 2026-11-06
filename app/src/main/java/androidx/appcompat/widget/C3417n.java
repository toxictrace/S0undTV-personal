package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import p297g.AbstractC6160i;
import p298g0.C6166f;

/* JADX INFO: renamed from: androidx.appcompat.widget.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3417n {

    /* JADX INFO: renamed from: a */
    private final TextView f14119a;

    /* JADX INFO: renamed from: b */
    private final C6166f f14120b;

    C3417n(TextView textView) {
        this.f14119a = textView;
        this.f14120b = new C6166f(textView, false);
    }

    /* JADX INFO: renamed from: a */
    InputFilter[] m15464a(InputFilter[] inputFilterArr) {
        return this.f14120b.m30774a(inputFilterArr);
    }

    /* JADX INFO: renamed from: b */
    public boolean m15465b() {
        return this.f14120b.m30775b();
    }

    /* JADX INFO: renamed from: c */
    void m15466c(AttributeSet attributeSet, int i8) {
        TypedArray typedArrayObtainStyledAttributes = this.f14119a.getContext().obtainStyledAttributes(attributeSet, AbstractC6160i.f27590W, i8, 0);
        try {
            boolean z8 = typedArrayObtainStyledAttributes.hasValue(AbstractC6160i.f27646k0) ? typedArrayObtainStyledAttributes.getBoolean(AbstractC6160i.f27646k0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m15468e(z8);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    void m15467d(boolean z8) {
        this.f14120b.m30776c(z8);
    }

    /* JADX INFO: renamed from: e */
    void m15468e(boolean z8) {
        this.f14120b.m30777d(z8);
    }

    /* JADX INFO: renamed from: f */
    public TransformationMethod m15469f(TransformationMethod transformationMethod) {
        return this.f14120b.m30778e(transformationMethod);
    }
}
