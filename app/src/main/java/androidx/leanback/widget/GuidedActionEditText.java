package androidx.leanback.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillValue;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.widget.AbstractC3486g;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AppCompatCustomView"})
public class GuidedActionEditText extends EditText implements InterfaceC3679H, InterfaceC3655B {

    /* JADX INFO: renamed from: n */
    private InterfaceC3679H.a f16549n;

    /* JADX INFO: renamed from: o */
    private InterfaceC3655B.a f16550o;

    /* JADX INFO: renamed from: p */
    private final Drawable f16551p;

    /* JADX INFO: renamed from: q */
    private final Drawable f16552q;

    public GuidedActionEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.editTextStyle);
    }

    @Override // android.widget.TextView, android.view.View
    public void autofill(AutofillValue autofillValue) {
        super.autofill(autofillValue);
        InterfaceC3655B.a aVar = this.f16550o;
        if (aVar != null) {
            aVar.mo17954a(this);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int getAutofillType() {
        return 1;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z8, int i8, Rect rect) {
        super.onFocusChanged(z8, i8, rect);
        if (z8) {
            setBackground(this.f16551p);
        } else {
            setBackground(this.f16552q);
        }
        if (z8) {
            return;
        }
        setFocusable(false);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName((isFocused() ? EditText.class : TextView.class).getName());
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i8, KeyEvent keyEvent) {
        InterfaceC3679H.a aVar = this.f16549n;
        boolean zMo18289a = aVar != null ? aVar.mo18289a(this, i8, keyEvent) : false;
        return !zMo18289a ? super.onKeyPreIme(i8, keyEvent) : zMo18289a;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isInTouchMode() || isFocusableInTouchMode() || isTextSelectable()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC3486g.m15994p(this, callback));
    }

    @Override // androidx.leanback.widget.InterfaceC3679H
    public void setImeKeyListener(InterfaceC3679H.a aVar) {
        this.f16549n = aVar;
    }

    @Override // androidx.leanback.widget.InterfaceC3655B
    public void setOnAutofillListener(InterfaceC3655B.a aVar) {
        this.f16550o = aVar;
    }

    public GuidedActionEditText(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f16551p = getBackground();
        C3677a c3677a = new C3677a();
        this.f16552q = c3677a;
        setBackground(c3677a);
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.GuidedActionEditText$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class C3677a extends Drawable {
        C3677a() {
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -2;
        }

        @Override // android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            rect.set(0, 0, 0, 0);
            return true;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i8) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }
}
