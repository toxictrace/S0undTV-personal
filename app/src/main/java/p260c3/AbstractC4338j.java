package p260c3;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import p174T2.InterfaceC2449t;
import p174T2.InterfaceC2453x;
import p281e3.C5974c;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: c3.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4338j implements InterfaceC2453x, InterfaceC2449t {

    /* JADX INFO: renamed from: n */
    protected final Drawable f20232n;

    public AbstractC4338j(Drawable drawable) {
        this.f20232n = (Drawable) AbstractC6725k.m32302e(drawable);
    }

    /* JADX INFO: renamed from: a */
    public void mo10138a() {
        Drawable drawable = this.f20232n;
        if (drawable instanceof BitmapDrawable) {
            ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
        } else if (drawable instanceof C5974c) {
            ((C5974c) drawable).m29996e().prepareToDraw();
        }
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final Drawable get() {
        Drawable.ConstantState constantState = this.f20232n.getConstantState();
        return constantState == null ? this.f20232n : constantState.newDrawable();
    }
}
