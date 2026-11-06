package com.google.android.material.textfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.appcompat.widget.AbstractC3415l;
import com.google.android.material.internal.AbstractC5474e;
import com.google.android.material.internal.AbstractC5480k;
import p077I4.AbstractC1137a;
import p297g.AbstractC6152a;
import p395q4.AbstractC6959i;
import p395q4.AbstractC6960j;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class TextInputEditText extends AbstractC3415l {

    /* JADX INFO: renamed from: u */
    private final Rect f23848u;

    /* JADX INFO: renamed from: v */
    private boolean f23849v;

    public TextInputEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6152a.f27389p);
    }

    /* JADX INFO: renamed from: g */
    private boolean m27395g(TextInputLayout textInputLayout) {
        return textInputLayout != null && this.f23849v;
    }

    private CharSequence getHintFromLayout() {
        TextInputLayout textInputLayout = getTextInputLayout();
        if (textInputLayout != null) {
            return textInputLayout.getHint();
        }
        return null;
    }

    private TextInputLayout getTextInputLayout() {
        for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        super.getFocusedRect(rect);
        TextInputLayout textInputLayout = getTextInputLayout();
        if (!m27395g(textInputLayout) || rect == null) {
            return;
        }
        textInputLayout.getFocusedRect(this.f23848u);
        rect.bottom = this.f23848u.bottom;
    }

    @Override // android.view.View
    public boolean getGlobalVisibleRect(Rect rect, Point point) {
        TextInputLayout textInputLayout = getTextInputLayout();
        if (!m27395g(textInputLayout)) {
            return super.getGlobalVisibleRect(rect, point);
        }
        boolean globalVisibleRect = textInputLayout.getGlobalVisibleRect(rect, point);
        if (globalVisibleRect && point != null) {
            point.offset(-getScrollX(), -getScrollY());
        }
        return globalVisibleRect;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayout = getTextInputLayout();
        return (textInputLayout == null || !textInputLayout.m27466T()) ? super.getHint() : textInputLayout.getHint();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayout = getTextInputLayout();
        if (textInputLayout != null && textInputLayout.m27466T() && super.getHint() == null && AbstractC5474e.m27202b()) {
            setHint("");
        }
    }

    @Override // androidx.appcompat.widget.AbstractC3415l, android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null && editorInfo.hintText == null) {
            editorInfo.hintText = getHintFromLayout();
        }
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        getTextInputLayout();
    }

    @Override // android.view.View
    public boolean requestRectangleOnScreen(Rect rect) {
        TextInputLayout textInputLayout = getTextInputLayout();
        if (!m27395g(textInputLayout) || rect == null) {
            return super.requestRectangleOnScreen(rect);
        }
        this.f23848u.set(rect.left, rect.top, rect.right, rect.bottom + (textInputLayout.getHeight() - getHeight()));
        return super.requestRectangleOnScreen(this.f23848u);
    }

    public void setTextInputLayoutFocusedRectEnabled(boolean z8) {
        this.f23849v = z8;
    }

    public TextInputEditText(Context context, AttributeSet attributeSet, int i8) {
        super(AbstractC1137a.m5083d(context, attributeSet, i8, 0), attributeSet, i8);
        this.f23848u = new Rect();
        TypedArray typedArrayM27233h = AbstractC5480k.m27233h(context, attributeSet, AbstractC6960j.f30487h4, i8, AbstractC6959i.f30255c, new int[0]);
        setTextInputLayoutFocusedRectEnabled(typedArrayM27233h.getBoolean(AbstractC6960j.f30494i4, false));
        typedArrayM27233h.recycle();
    }
}
