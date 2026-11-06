package p135P;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: P.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1914o {

    /* JADX INFO: renamed from: a */
    private final Context f8251a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1916p f8252b;

    /* JADX INFO: renamed from: c */
    private final b f8253c;

    /* JADX INFO: renamed from: d */
    private final a f8254d;

    /* JADX INFO: renamed from: e */
    private VelocityTracker f8255e;

    /* JADX INFO: renamed from: f */
    private float f8256f;

    /* JADX INFO: renamed from: g */
    private int f8257g;

    /* JADX INFO: renamed from: h */
    private int f8258h;

    /* JADX INFO: renamed from: i */
    private int f8259i;

    /* JADX INFO: renamed from: j */
    private final int[] f8260j;

    /* JADX INFO: renamed from: P.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface a {
        /* JADX INFO: renamed from: a */
        float mo9208a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i8);
    }

    /* JADX INFO: renamed from: P.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface b {
        /* JADX INFO: renamed from: a */
        void mo9206a(Context context, int[] iArr, MotionEvent motionEvent, int i8);
    }

    public C1914o(Context context, InterfaceC1916p interfaceC1916p) {
        this(context, interfaceC1916p, new b() { // from class: P.m
            @Override // p135P.C1914o.b
            /* JADX INFO: renamed from: a */
            public final void mo9206a(Context context2, int[] iArr, MotionEvent motionEvent, int i8) {
                C1914o.m9212c(context2, iArr, motionEvent, i8);
            }
        }, new a() { // from class: P.n
            @Override // p135P.C1914o.a
            /* JADX INFO: renamed from: a */
            public final float mo9208a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i8) {
                return C1914o.m9215f(velocityTracker, motionEvent, i8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static void m9212c(Context context, int[] iArr, MotionEvent motionEvent, int i8) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = AbstractC1892d0.m9126i(context, viewConfiguration, motionEvent.getDeviceId(), i8, motionEvent.getSource());
        iArr[1] = AbstractC1892d0.m9125h(context, viewConfiguration, motionEvent.getDeviceId(), i8, motionEvent.getSource());
    }

    /* JADX INFO: renamed from: d */
    private boolean m9213d(MotionEvent motionEvent, int i8) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f8258h == source && this.f8259i == deviceId && this.f8257g == i8) {
            return false;
        }
        this.f8253c.mo9206a(this.f8251a, this.f8260j, motionEvent, i8);
        this.f8258h = source;
        this.f8259i = deviceId;
        this.f8257g = i8;
        return true;
    }

    /* JADX INFO: renamed from: e */
    private float m9214e(MotionEvent motionEvent, int i8) {
        if (this.f8255e == null) {
            this.f8255e = VelocityTracker.obtain();
        }
        return this.f8254d.mo9208a(this.f8255e, motionEvent, i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static float m9215f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i8) {
        AbstractC1876X.m8932a(velocityTracker, motionEvent);
        AbstractC1876X.m8933b(velocityTracker, DateTimeConstants.MILLIS_PER_SECOND);
        return AbstractC1876X.m8935d(velocityTracker, i8);
    }

    /* JADX INFO: renamed from: g */
    public void m9216g(MotionEvent motionEvent, int i8) {
        boolean zM9213d = m9213d(motionEvent, i8);
        if (this.f8260j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f8255e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f8255e = null;
                return;
            }
            return;
        }
        float fM9214e = m9214e(motionEvent, i8) * this.f8252b.mo9219b();
        float fSignum = Math.signum(fM9214e);
        if (zM9213d || (fSignum != Math.signum(this.f8256f) && fSignum != 0.0f)) {
            this.f8252b.mo9220c();
        }
        float fAbs = Math.abs(fM9214e);
        int[] iArr = this.f8260j;
        if (fAbs < iArr[0]) {
            return;
        }
        int i9 = iArr[1];
        float fMax = Math.max(-i9, Math.min(fM9214e, i9));
        this.f8256f = this.f8252b.mo9218a(fMax) ? fMax : 0.0f;
    }

    C1914o(Context context, InterfaceC1916p interfaceC1916p, b bVar, a aVar) {
        this.f8257g = -1;
        this.f8258h = -1;
        this.f8259i = -1;
        this.f8260j = new int[]{Integer.MAX_VALUE, 0};
        this.f8251a = context;
        this.f8252b = interfaceC1916p;
        this.f8253c = bVar;
        this.f8254d = aVar;
    }
}
