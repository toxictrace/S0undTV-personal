package androidx.leanback.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.widget.TextView;
import androidx.core.widget.AbstractC3486g;
import p354m0.AbstractC6602m;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AppCompatCustomView"})
class ResizingTextView extends TextView {

    /* JADX INFO: renamed from: n */
    private int f16704n;

    /* JADX INFO: renamed from: o */
    private int f16705o;

    /* JADX INFO: renamed from: p */
    private boolean f16706p;

    /* JADX INFO: renamed from: q */
    private int f16707q;

    /* JADX INFO: renamed from: r */
    private int f16708r;

    /* JADX INFO: renamed from: s */
    private boolean f16709s;

    /* JADX INFO: renamed from: t */
    private boolean f16710t;

    /* JADX INFO: renamed from: u */
    private int f16711u;

    /* JADX INFO: renamed from: v */
    private float f16712v;

    /* JADX INFO: renamed from: w */
    private int f16713w;

    /* JADX INFO: renamed from: x */
    private int f16714x;

    public ResizingTextView(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8);
        this.f16709s = false;
        this.f16710t = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6602m.f29232P, i8, i9);
        try {
            this.f16704n = typedArrayObtainStyledAttributes.getInt(AbstractC6602m.f29234R, 1);
            this.f16705o = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC6602m.f29237U, -1);
            this.f16706p = typedArrayObtainStyledAttributes.getBoolean(AbstractC6602m.f29233Q, false);
            this.f16707q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC6602m.f29236T, 0);
            this.f16708r = typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC6602m.f29235S, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m18442a(int i8, int i9) {
        if (isPaddingRelative()) {
            setPaddingRelative(getPaddingStart(), i8, getPaddingEnd(), i9);
        } else {
            setPadding(getPaddingLeft(), i8, getPaddingRight(), i9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0053  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3 A[PHI: r2
      0x00d3: PHI (r2v7 boolean) = (r2v2 boolean), (r2v9 boolean) binds: [B:43:0x00d0, B:28:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i8, int i9) {
        boolean z8;
        int i10;
        boolean z9 = true;
        if (!this.f16710t) {
            this.f16711u = (int) getTextSize();
            this.f16712v = getLineSpacingExtra();
            this.f16713w = getPaddingTop();
            this.f16714x = getPaddingBottom();
            this.f16710t = true;
        }
        boolean z10 = false;
        setTextSize(0, this.f16711u);
        setLineSpacing(this.f16712v, getLineSpacingMultiplier());
        m18442a(this.f16713w, this.f16714x);
        super.onMeasure(i8, i9);
        Layout layout = getLayout();
        if (layout == null || (this.f16704n & 1) <= 0) {
            z8 = false;
        } else {
            int lineCount = layout.getLineCount();
            int maxLines = getMaxLines();
            if (maxLines <= 1 || lineCount != maxLines) {
                z8 = false;
            } else {
                z8 = true;
            }
        }
        int textSize = (int) getTextSize();
        if (z8) {
            int i11 = this.f16705o;
            if (i11 != -1 && textSize != i11) {
                setTextSize(0, i11);
                z10 = true;
            }
            float f9 = (this.f16712v + this.f16711u) - this.f16705o;
            if (this.f16706p && getLineSpacingExtra() != f9) {
                setLineSpacing(f9, getLineSpacingMultiplier());
                z10 = true;
            }
            int i12 = this.f16713w + this.f16707q;
            int i13 = this.f16714x + this.f16708r;
            if (getPaddingTop() == i12 && getPaddingBottom() == i13) {
                z9 = z10;
            } else {
                m18442a(i12, i13);
            }
        } else {
            if (this.f16705o != -1 && textSize != (i10 = this.f16711u)) {
                setTextSize(0, i10);
                z10 = true;
            }
            if (this.f16706p) {
                float lineSpacingExtra = getLineSpacingExtra();
                float f10 = this.f16712v;
                if (lineSpacingExtra != f10) {
                    setLineSpacing(f10, getLineSpacingMultiplier());
                    z10 = true;
                }
            }
            if (getPaddingTop() == this.f16713w && getPaddingBottom() == this.f16714x) {
                z9 = z10;
            } else {
                m18442a(this.f16713w, this.f16714x);
            }
        }
        this.f16709s = z8;
        if (z9) {
            super.onMeasure(i8, i9);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(AbstractC3486g.m15994p(this, callback));
    }

    public ResizingTextView(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, 0);
    }

    public ResizingTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }
}
