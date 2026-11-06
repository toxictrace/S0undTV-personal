package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import p297g.AbstractC6160i;
import p298g0.C6161a;

/* JADX INFO: renamed from: androidx.appcompat.widget.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3416m {

    /* JADX INFO: renamed from: a */
    private final EditText f14117a;

    /* JADX INFO: renamed from: b */
    private final C6161a f14118b;

    C3416m(EditText editText) {
        this.f14117a = editText;
        this.f14118b = new C6161a(editText, false);
    }

    /* JADX INFO: renamed from: a */
    KeyListener m15459a(KeyListener keyListener) {
        return m15460b(keyListener) ? this.f14118b.m30761a(keyListener) : keyListener;
    }

    /* JADX INFO: renamed from: b */
    boolean m15460b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    /* JADX INFO: renamed from: c */
    void m15461c(AttributeSet attributeSet, int i8) {
        TypedArray typedArrayObtainStyledAttributes = this.f14117a.getContext().obtainStyledAttributes(attributeSet, AbstractC6160i.f27590W, i8, 0);
        try {
            boolean z8 = typedArrayObtainStyledAttributes.hasValue(AbstractC6160i.f27646k0) ? typedArrayObtainStyledAttributes.getBoolean(AbstractC6160i.f27646k0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m15463e(z8);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    InputConnection m15462d(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.f14118b.m30762b(inputConnection, editorInfo);
    }

    /* JADX INFO: renamed from: e */
    void m15463e(boolean z8) {
        this.f14118b.m30763c(z8);
    }
}
