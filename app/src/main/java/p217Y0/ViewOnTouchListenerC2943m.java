package p217Y0;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: Y0.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class ViewOnTouchListenerC2943m extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, C2934d.a {

    /* JADX INFO: renamed from: p */
    private final a f12368p;

    /* JADX INFO: renamed from: q */
    private final float f12369q;

    /* JADX INFO: renamed from: r */
    private final GestureDetector f12370r;

    /* JADX INFO: renamed from: n */
    private final PointF f12366n = new PointF();

    /* JADX INFO: renamed from: o */
    private final PointF f12367o = new PointF();

    /* JADX INFO: renamed from: s */
    private volatile float f12371s = 3.1415927f;

    /* JADX INFO: renamed from: Y0.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo13670b(PointF pointF);

        boolean onSingleTapUp(MotionEvent motionEvent);
    }

    public ViewOnTouchListenerC2943m(Context context, a aVar, float f9) {
        this.f12368p = aVar;
        this.f12369q = f9;
        this.f12370r = new GestureDetector(context, this);
    }

    @Override // p217Y0.C2934d.a
    /* JADX INFO: renamed from: a */
    public void mo13634a(float[] fArr, float f9) {
        this.f12371s = -f9;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f12366n.set(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f9, float f10) {
        float x8 = (motionEvent2.getX() - this.f12366n.x) / this.f12369q;
        float y8 = motionEvent2.getY();
        PointF pointF = this.f12366n;
        float f11 = (y8 - pointF.y) / this.f12369q;
        pointF.set(motionEvent2.getX(), motionEvent2.getY());
        double d9 = this.f12371s;
        float fCos = (float) Math.cos(d9);
        float fSin = (float) Math.sin(d9);
        PointF pointF2 = this.f12367o;
        pointF2.x -= (fCos * x8) - (fSin * f11);
        float f12 = pointF2.y + (fSin * x8) + (fCos * f11);
        pointF2.y = f12;
        pointF2.y = Math.max(-45.0f, Math.min(45.0f, f12));
        this.f12368p.mo13670b(this.f12367o);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.f12368p.onSingleTapUp(motionEvent);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f12370r.onTouchEvent(motionEvent);
    }
}
