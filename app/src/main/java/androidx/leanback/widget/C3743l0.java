package androidx.leanback.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6598i;

/* JADX INFO: renamed from: androidx.leanback.widget.l0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3743l0 extends LinearLayout {

    /* JADX INFO: renamed from: n */
    private ViewGroup f16956n;

    /* JADX INFO: renamed from: o */
    private Drawable f16957o;

    /* JADX INFO: renamed from: p */
    private boolean f16958p;

    public C3743l0(Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: renamed from: a */
    public void m18634a(View view) {
        if (this.f16956n.indexOfChild(view) < 0) {
            this.f16956n.addView(view, 0);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18635b(View view) {
        addView(view);
    }

    /* JADX INFO: renamed from: c */
    public void m18636c(int i8) {
        Drawable drawable = this.f16957o;
        if (!(drawable instanceof ColorDrawable)) {
            setForeground(new ColorDrawable(i8));
        } else {
            ((ColorDrawable) drawable.mutate()).setColor(i8);
            invalidate();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m18637d(boolean z8) {
        this.f16956n.setVisibility(z8 ? 0 : 8);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        Drawable drawable = this.f16957o;
        if (drawable != null) {
            if (this.f16958p) {
                this.f16958p = false;
                drawable.setBounds(0, 0, getWidth(), getHeight());
            }
            this.f16957o.draw(canvas);
        }
    }

    @Override // android.view.View
    public Drawable getForeground() {
        return this.f16957o;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i8, int i9, int i10, int i11) {
        super.onSizeChanged(i8, i9, i10, i11);
        this.f16958p = true;
    }

    @Override // android.view.View
    public void setForeground(Drawable drawable) {
        this.f16957o = drawable;
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public C3743l0(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f16958p = true;
        setOrientation(1);
        LayoutInflater.from(context).inflate(AbstractC6598i.f29169E, this);
        this.f16956n = (ViewGroup) findViewById(AbstractC6596g.f29110c0);
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
    }
}
