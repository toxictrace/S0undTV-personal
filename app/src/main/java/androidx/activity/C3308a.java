package androidx.activity;

import android.window.BackEvent;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.activity.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3308a {

    /* JADX INFO: renamed from: a */
    public static final C3308a f13341a = new C3308a();

    private C3308a() {
    }

    /* JADX INFO: renamed from: a */
    public final BackEvent m14784a(float f9, float f10, float f11, int i8) {
        return new BackEvent(f9, f10, f11, i8);
    }

    /* JADX INFO: renamed from: b */
    public final float m14785b(BackEvent backEvent) {
        AbstractC6232n.m31003e(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    /* JADX INFO: renamed from: c */
    public final int m14786c(BackEvent backEvent) {
        AbstractC6232n.m31003e(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    /* JADX INFO: renamed from: d */
    public final float m14787d(BackEvent backEvent) {
        AbstractC6232n.m31003e(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    /* JADX INFO: renamed from: e */
    public final float m14788e(BackEvent backEvent) {
        AbstractC6232n.m31003e(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
