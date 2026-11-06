package p135P;

import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: P.X */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1876X {

    /* JADX INFO: renamed from: a */
    private static Map f8152a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: P.X$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {
        /* JADX INFO: renamed from: a */
        static float m8937a(VelocityTracker velocityTracker, int i8) {
            return velocityTracker.getAxisVelocity(i8);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m8932a(VelocityTracker velocityTracker, MotionEvent motionEvent) {
        velocityTracker.addMovement(motionEvent);
        if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            if (!f8152a.containsKey(velocityTracker)) {
                f8152a.put(velocityTracker, new C1878Y());
            }
            ((C1878Y) f8152a.get(velocityTracker)).m8942a(motionEvent);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m8933b(VelocityTracker velocityTracker, int i8) {
        m8934c(velocityTracker, i8, Float.MAX_VALUE);
    }

    /* JADX INFO: renamed from: c */
    public static void m8934c(VelocityTracker velocityTracker, int i8, float f9) {
        velocityTracker.computeCurrentVelocity(i8, f9);
        C1878Y c1878yM8936e = m8936e(velocityTracker);
        if (c1878yM8936e != null) {
            c1878yM8936e.m8943c(i8, f9);
        }
    }

    /* JADX INFO: renamed from: d */
    public static float m8935d(VelocityTracker velocityTracker, int i8) {
        if (Build.VERSION.SDK_INT >= 34) {
            return a.m8937a(velocityTracker, i8);
        }
        if (i8 == 0) {
            return velocityTracker.getXVelocity();
        }
        if (i8 == 1) {
            return velocityTracker.getYVelocity();
        }
        C1878Y c1878yM8936e = m8936e(velocityTracker);
        if (c1878yM8936e != null) {
            return c1878yM8936e.m8944d(i8);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: e */
    private static C1878Y m8936e(VelocityTracker velocityTracker) {
        return (C1878Y) f8152a.get(velocityTracker);
    }
}
