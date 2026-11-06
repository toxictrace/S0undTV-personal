package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class Guideline extends View {

    /* JADX INFO: renamed from: n */
    private boolean f14348n;

    public Guideline(Context context) {
        super(context);
        this.f14348n = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        setMeasuredDimension(0, 0);
    }

    public void setFilterRedundantCalls(boolean z8) {
        this.f14348n = z8;
    }

    public void setGuidelineBegin(int i8) {
        ConstraintLayout.C3444b c3444b = (ConstraintLayout.C3444b) getLayoutParams();
        if (this.f14348n && c3444b.f14290a == i8) {
            return;
        }
        c3444b.f14290a = i8;
        setLayoutParams(c3444b);
    }

    public void setGuidelineEnd(int i8) {
        ConstraintLayout.C3444b c3444b = (ConstraintLayout.C3444b) getLayoutParams();
        if (this.f14348n && c3444b.f14292b == i8) {
            return;
        }
        c3444b.f14292b = i8;
        setLayoutParams(c3444b);
    }

    public void setGuidelinePercent(float f9) {
        ConstraintLayout.C3444b c3444b = (ConstraintLayout.C3444b) getLayoutParams();
        if (this.f14348n && c3444b.f14294c == f9) {
            return;
        }
        c3444b.f14294c = f9;
        setLayoutParams(c3444b);
    }

    public Guideline(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14348n = true;
        super.setVisibility(8);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public void setVisibility(int i8) {
    }
}
