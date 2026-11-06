package androidx.media3.p245ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import p083J1.AbstractC1234D;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: n */
    private final RunnableC3948c f18155n;

    /* JADX INFO: renamed from: o */
    private float f18156o;

    /* JADX INFO: renamed from: p */
    private int f18157p;

    /* JADX INFO: renamed from: androidx.media3.ui.AspectRatioFrameLayout$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC3947b {
    }

    /* JADX INFO: renamed from: androidx.media3.ui.AspectRatioFrameLayout$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class RunnableC3948c implements Runnable {

        /* JADX INFO: renamed from: n */
        private float f18158n;

        /* JADX INFO: renamed from: o */
        private float f18159o;

        /* JADX INFO: renamed from: p */
        private boolean f18160p;

        /* JADX INFO: renamed from: q */
        private boolean f18161q;

        private RunnableC3948c() {
        }

        /* JADX INFO: renamed from: a */
        public void m19994a(float f9, float f10, boolean z8) {
            this.f18158n = f9;
            this.f18159o = f10;
            this.f18160p = z8;
            if (this.f18161q) {
                return;
            }
            this.f18161q = true;
            AspectRatioFrameLayout.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f18161q = false;
            AspectRatioFrameLayout.m19993a(AspectRatioFrameLayout.this);
        }
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18157p = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, AbstractC1234D.f4913a, 0, 0);
            try {
                this.f18157p = typedArrayObtainStyledAttributes.getInt(AbstractC1234D.f4915b, 0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        this.f18155n = new RunnableC3948c();
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ InterfaceC3947b m19993a(AspectRatioFrameLayout aspectRatioFrameLayout) {
        aspectRatioFrameLayout.getClass();
        return null;
    }

    public int getResizeMode() {
        return this.f18157p;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        float f9;
        float f10;
        super.onMeasure(i8, i9);
        if (this.f18156o <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f11 = measuredWidth;
        float f12 = measuredHeight;
        float f13 = f11 / f12;
        float f14 = (this.f18156o / f13) - 1.0f;
        if (Math.abs(f14) <= 0.01f) {
            this.f18155n.m19994a(this.f18156o, f13, false);
            return;
        }
        int i10 = this.f18157p;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    f9 = this.f18156o;
                } else if (i10 == 4) {
                    if (f14 > 0.0f) {
                        f9 = this.f18156o;
                    } else {
                        f10 = this.f18156o;
                    }
                }
                measuredWidth = (int) (f12 * f9);
            } else {
                f10 = this.f18156o;
            }
            measuredHeight = (int) (f11 / f10);
        } else if (f14 > 0.0f) {
            f10 = this.f18156o;
            measuredHeight = (int) (f11 / f10);
        } else {
            f9 = this.f18156o;
            measuredWidth = (int) (f12 * f9);
        }
        this.f18155n.m19994a(this.f18156o, f13, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f9) {
        if (this.f18156o != f9) {
            this.f18156o = f9;
            requestLayout();
        }
    }

    public void setResizeMode(int i8) {
        if (this.f18157p != i8) {
            this.f18157p = i8;
            requestLayout();
        }
    }

    public void setAspectRatioListener(InterfaceC3947b interfaceC3947b) {
    }
}
