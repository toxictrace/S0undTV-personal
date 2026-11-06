package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: androidx.appcompat.widget.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3397b extends Drawable {

    /* JADX INFO: renamed from: a */
    final ActionBarContainer f14004a;

    public C3397b(ActionBarContainer actionBarContainer) {
        this.f14004a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f14004a;
        if (actionBarContainer.f13638u) {
            Drawable drawable = actionBarContainer.f13637t;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f13635r;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        ActionBarContainer actionBarContainer2 = this.f14004a;
        Drawable drawable3 = actionBarContainer2.f13636s;
        if (drawable3 == null || !actionBarContainer2.f13639v) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        ActionBarContainer actionBarContainer = this.f14004a;
        if (actionBarContainer.f13638u) {
            if (actionBarContainer.f13637t != null) {
                actionBarContainer.f13635r.getOutline(outline);
            }
        } else {
            Drawable drawable = actionBarContainer.f13635r;
            if (drawable != null) {
                drawable.getOutline(outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
