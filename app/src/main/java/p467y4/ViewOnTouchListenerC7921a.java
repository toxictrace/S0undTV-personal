package p467y4;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: y4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ViewOnTouchListenerC7921a implements View.OnTouchListener {

    /* JADX INFO: renamed from: n */
    private final Dialog f35168n;

    /* JADX INFO: renamed from: o */
    private final int f35169o;

    /* JADX INFO: renamed from: p */
    private final int f35170p;

    /* JADX INFO: renamed from: q */
    private final int f35171q;

    public ViewOnTouchListenerC7921a(Dialog dialog, Rect rect) {
        this.f35168n = dialog;
        this.f35169o = rect.left;
        this.f35170p = rect.top;
        this.f35171q = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = this.f35169o + viewFindViewById.getLeft();
        int width = viewFindViewById.getWidth() + left;
        int top = this.f35170p + viewFindViewById.getTop();
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i8 = this.f35171q;
            motionEventObtain.setLocation((-i8) - 1, (-i8) - 1);
        }
        view.performClick();
        return this.f35168n.onTouchEvent(motionEventObtain);
    }
}
