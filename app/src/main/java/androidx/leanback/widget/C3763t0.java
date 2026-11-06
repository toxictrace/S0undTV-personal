package androidx.leanback.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: androidx.leanback.widget.t0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3763t0 extends FrameLayout {

    /* JADX INFO: renamed from: x */
    private static final Rect f17056x = new Rect();

    /* JADX INFO: renamed from: n */
    private boolean f17057n;

    /* JADX INFO: renamed from: o */
    private Object f17058o;

    /* JADX INFO: renamed from: p */
    private View f17059p;

    /* JADX INFO: renamed from: q */
    private boolean f17060q;

    /* JADX INFO: renamed from: r */
    private int f17061r;

    /* JADX INFO: renamed from: s */
    private float f17062s;

    /* JADX INFO: renamed from: t */
    private float f17063t;

    /* JADX INFO: renamed from: u */
    private int f17064u;

    /* JADX INFO: renamed from: v */
    private Paint f17065v;

    /* JADX INFO: renamed from: w */
    int f17066w;

    C3763t0(Context context, int i8, boolean z8, float f9, float f10, int i9) {
        super(context);
        this.f17061r = 1;
        this.f17062s = f9;
        this.f17063t = f10;
        m18735a(i8, z8, i9);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m18734b() {
        return AbstractC3759r0.m18716c();
    }

    /* JADX INFO: renamed from: a */
    void m18735a(int i8, boolean z8, int i9) {
        if (this.f17057n) {
            throw new IllegalStateException();
        }
        this.f17057n = true;
        this.f17064u = i9;
        this.f17060q = i9 > 0;
        this.f17061r = i8;
        if (i8 == 2) {
            this.f17058o = AbstractC3654A0.m17950a(this);
        } else if (i8 == 3) {
            this.f17058o = AbstractC3759r0.m18714a(this, this.f17062s, this.f17063t, i9);
        }
        if (!z8) {
            setWillNotDraw(true);
            this.f17065v = null;
            return;
        }
        setWillNotDraw(false);
        this.f17066w = 0;
        Paint paint = new Paint();
        this.f17065v = paint;
        paint.setColor(this.f17066w);
        this.f17065v.setStyle(Paint.Style.FILL);
    }

    /* JADX INFO: renamed from: c */
    public void m18736c(View view) {
        if (!this.f17057n || this.f17059p != null) {
            throw new IllegalStateException();
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams.width, layoutParams.height);
            layoutParams.width = layoutParams.width == -1 ? -1 : -2;
            layoutParams.height = layoutParams.height == -1 ? -1 : -2;
            setLayoutParams(layoutParams);
            addView(view, layoutParams2);
        } else {
            addView(view);
        }
        if (this.f17060q && this.f17061r != 3) {
            AbstractC3737i0.m18605a(this, true);
        }
        this.f17059p = view;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f17065v == null || this.f17066w == 0) {
            return;
        }
        canvas.drawRect(this.f17059p.getLeft(), this.f17059p.getTop(), this.f17059p.getRight(), this.f17059p.getBottom(), this.f17065v);
    }

    public int getShadowType() {
        return this.f17061r;
    }

    public View getWrappedView() {
        return this.f17059p;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        View view;
        super.onLayout(z8, i8, i9, i10, i11);
        if (!z8 || (view = this.f17059p) == null) {
            return;
        }
        Rect rect = f17056x;
        rect.left = (int) view.getPivotX();
        rect.top = (int) this.f17059p.getPivotY();
        offsetDescendantRectToMyCoords(this.f17059p, rect);
        setPivotX(rect.left);
        setPivotY(rect.top);
    }

    public void setOverlayColor(int i8) {
        Paint paint = this.f17065v;
        if (paint == null || i8 == this.f17066w) {
            return;
        }
        this.f17066w = i8;
        paint.setColor(i8);
        invalidate();
    }

    public void setShadowFocusLevel(float f9) {
        Object obj = this.f17058o;
        if (obj != null) {
            C3765u0.m18762k(obj, this.f17061r, f9);
        }
    }
}
