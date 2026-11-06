package p217Y0;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.WindowManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p010B0.AbstractC0165p;
import p086J4.AbstractC1315o;
import p208X0.InterfaceC2780z;

/* JADX INFO: renamed from: Y0.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2942l extends GLSurfaceView {

    /* JADX INFO: renamed from: z */
    public static final /* synthetic */ int f12342z = 0;

    /* JADX INFO: renamed from: n */
    private final CopyOnWriteArrayList f12343n;

    /* JADX INFO: renamed from: o */
    private final SensorManager f12344o;

    /* JADX INFO: renamed from: p */
    private final Sensor f12345p;

    /* JADX INFO: renamed from: q */
    private final C2934d f12346q;

    /* JADX INFO: renamed from: r */
    private final Handler f12347r;

    /* JADX INFO: renamed from: s */
    private final ViewOnTouchListenerC2943m f12348s;

    /* JADX INFO: renamed from: t */
    private final C2939i f12349t;

    /* JADX INFO: renamed from: u */
    private SurfaceTexture f12350u;

    /* JADX INFO: renamed from: v */
    private Surface f12351v;

    /* JADX INFO: renamed from: w */
    private boolean f12352w;

    /* JADX INFO: renamed from: x */
    private boolean f12353x;

    /* JADX INFO: renamed from: y */
    private boolean f12354y;

    /* JADX INFO: renamed from: Y0.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class a implements GLSurfaceView.Renderer, ViewOnTouchListenerC2943m.a, C2934d.a {

        /* JADX INFO: renamed from: n */
        private final C2939i f12355n;

        /* JADX INFO: renamed from: q */
        private final float[] f12358q;

        /* JADX INFO: renamed from: r */
        private final float[] f12359r;

        /* JADX INFO: renamed from: s */
        private final float[] f12360s;

        /* JADX INFO: renamed from: t */
        private float f12361t;

        /* JADX INFO: renamed from: u */
        private float f12362u;

        /* JADX INFO: renamed from: o */
        private final float[] f12356o = new float[16];

        /* JADX INFO: renamed from: p */
        private final float[] f12357p = new float[16];

        /* JADX INFO: renamed from: v */
        private final float[] f12363v = new float[16];

        /* JADX INFO: renamed from: w */
        private final float[] f12364w = new float[16];

        public a(C2939i c2939i) {
            float[] fArr = new float[16];
            this.f12358q = fArr;
            float[] fArr2 = new float[16];
            this.f12359r = fArr2;
            float[] fArr3 = new float[16];
            this.f12360s = fArr3;
            this.f12355n = c2939i;
            AbstractC0165p.m568p(fArr);
            AbstractC0165p.m568p(fArr2);
            AbstractC0165p.m568p(fArr3);
            this.f12362u = 3.1415927f;
        }

        /* JADX INFO: renamed from: c */
        private float m13668c(float f9) {
            if (f9 > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f9))) * 2.0d);
            }
            return 90.0f;
        }

        /* JADX INFO: renamed from: d */
        private void m13669d() {
            Matrix.setRotateM(this.f12359r, 0, -this.f12361t, (float) Math.cos(this.f12362u), (float) Math.sin(this.f12362u), 0.0f);
        }

        @Override // p217Y0.C2934d.a
        /* JADX INFO: renamed from: a */
        public synchronized void mo13634a(float[] fArr, float f9) {
            float[] fArr2 = this.f12358q;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.f12362u = -f9;
            m13669d();
        }

        @Override // p217Y0.ViewOnTouchListenerC2943m.a
        /* JADX INFO: renamed from: b */
        public synchronized void mo13670b(PointF pointF) {
            this.f12361t = pointF.y;
            m13669d();
            Matrix.setRotateM(this.f12360s, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.f12364w, 0, this.f12358q, 0, this.f12360s, 0);
                Matrix.multiplyMM(this.f12363v, 0, this.f12359r, 0, this.f12364w, 0);
            }
            Matrix.multiplyMM(this.f12357p, 0, this.f12356o, 0, this.f12363v, 0);
            this.f12355n.m13657c(this.f12357p, false);
        }

        @Override // p217Y0.ViewOnTouchListenerC2943m.a
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return C2942l.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i8, int i9) {
            GLES20.glViewport(0, 0, i8, i9);
            float f9 = i8 / i9;
            Matrix.perspectiveM(this.f12356o, 0, m13668c(f9), f9, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            C2942l.this.m13663e(this.f12355n.m13658f());
        }
    }

    /* JADX INFO: renamed from: Y0.l$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: E */
        void mo13671E(Surface surface);

        /* JADX INFO: renamed from: H */
        void mo13672H(Surface surface);
    }

    public C2942l(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m13660a(C2942l c2942l) {
        Surface surface = c2942l.f12351v;
        if (surface != null) {
            Iterator it = c2942l.f12343n.iterator();
            while (it.hasNext()) {
                ((b) it.next()).mo13671E(surface);
            }
        }
        m13664f(c2942l.f12350u, surface);
        c2942l.f12350u = null;
        c2942l.f12351v = null;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m13661b(C2942l c2942l, SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = c2942l.f12350u;
        Surface surface = c2942l.f12351v;
        Surface surface2 = new Surface(surfaceTexture);
        c2942l.f12350u = surfaceTexture;
        c2942l.f12351v = surface2;
        Iterator it = c2942l.f12343n.iterator();
        while (it.hasNext()) {
            ((b) it.next()).mo13672H(surface2);
        }
        m13664f(surfaceTexture2, surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m13663e(final SurfaceTexture surfaceTexture) {
        this.f12347r.post(new Runnable() { // from class: Y0.k
            @Override // java.lang.Runnable
            public final void run() {
                C2942l.m13661b(this.f12340n, surfaceTexture);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    private static void m13664f(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    /* JADX INFO: renamed from: h */
    private void m13665h() {
        boolean z8 = this.f12352w && this.f12353x;
        Sensor sensor = this.f12345p;
        if (sensor == null || z8 == this.f12354y) {
            return;
        }
        if (z8) {
            this.f12344o.registerListener(this.f12346q, sensor, 0);
        } else {
            this.f12344o.unregisterListener(this.f12346q);
        }
        this.f12354y = z8;
    }

    /* JADX INFO: renamed from: d */
    public void m13666d(b bVar) {
        this.f12343n.add(bVar);
    }

    /* JADX INFO: renamed from: g */
    public void m13667g(b bVar) {
        this.f12343n.remove(bVar);
    }

    public InterfaceC2931a getCameraMotionListener() {
        return this.f12349t;
    }

    public InterfaceC2780z getVideoFrameMetadataListener() {
        return this.f12349t;
    }

    public Surface getVideoSurface() {
        return this.f12351v;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f12347r.post(new Runnable() { // from class: Y0.j
            @Override // java.lang.Runnable
            public final void run() {
                C2942l.m13660a(this.f12339n);
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.f12353x = false;
        m13665h();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.f12353x = true;
        m13665h();
    }

    public void setDefaultStereoMode(int i8) {
        this.f12349t.m13659g(i8);
    }

    public void setUseSensorRotation(boolean z8) {
        this.f12352w = z8;
        m13665h();
    }

    public C2942l(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12343n = new CopyOnWriteArrayList();
        this.f12347r = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) AbstractC1315o.m5662p(context.getSystemService("sensor"));
        this.f12344o = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.f12345p = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        C2939i c2939i = new C2939i();
        this.f12349t = c2939i;
        a aVar = new a(c2939i);
        ViewOnTouchListenerC2943m viewOnTouchListenerC2943m = new ViewOnTouchListenerC2943m(context, aVar, 25.0f);
        this.f12348s = viewOnTouchListenerC2943m;
        this.f12346q = new C2934d(((WindowManager) AbstractC1315o.m5662p((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), viewOnTouchListenerC2943m, aVar);
        this.f12352w = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(viewOnTouchListenerC2943m);
    }
}
