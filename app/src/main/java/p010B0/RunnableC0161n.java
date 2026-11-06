package p010B0;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: B0.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0161n implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* JADX INFO: renamed from: t */
    private static final int[] f532t = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* JADX INFO: renamed from: n */
    private final Handler f533n;

    /* JADX INFO: renamed from: o */
    private final int[] f534o;

    /* JADX INFO: renamed from: p */
    private EGLDisplay f535p;

    /* JADX INFO: renamed from: q */
    private EGLContext f536q;

    /* JADX INFO: renamed from: r */
    private EGLSurface f537r;

    /* JADX INFO: renamed from: s */
    private SurfaceTexture f538s;

    /* JADX INFO: renamed from: B0.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
    }

    public RunnableC0161n(Handler handler) {
        this(handler, null);
    }

    /* JADX INFO: renamed from: a */
    private static EGLConfig m532a(EGLDisplay eGLDisplay) throws AbstractC0165p.a {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, f532t, 0, eGLConfigArr, 0, 1, iArr, 0);
        AbstractC0165p.m556d(zEglChooseConfig && iArr[0] > 0 && eGLConfigArr[0] != null, AbstractC0144e0.m332G("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
        return eGLConfigArr[0];
    }

    /* JADX INFO: renamed from: b */
    private static EGLContext m533b(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i8) throws AbstractC0165p.a {
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, i8 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        AbstractC0165p.m556d(eGLContextEglCreateContext != null, "eglCreateContext failed");
        return eGLContextEglCreateContext;
    }

    /* JADX INFO: renamed from: c */
    private static EGLSurface m534c(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i8) throws AbstractC0165p.a {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        if (i8 == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i8 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            AbstractC0165p.m556d(eGLSurfaceEglCreatePbufferSurface != null, "eglCreatePbufferSurface failed");
        }
        AbstractC0165p.m556d(EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContext), "eglMakeCurrent failed");
        return eGLSurfaceEglCreatePbufferSurface;
    }

    /* JADX INFO: renamed from: e */
    private static void m536e(int[] iArr) throws AbstractC0165p.a {
        GLES20.glGenTextures(1, iArr, 0);
        AbstractC0165p.m555c();
    }

    /* JADX INFO: renamed from: f */
    private static EGLDisplay m537f() throws AbstractC0165p.a {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        AbstractC0165p.m556d(eGLDisplayEglGetDisplay != null, "eglGetDisplay failed");
        int[] iArr = new int[2];
        AbstractC0165p.m556d(EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1), "eglInitialize failed");
        return eGLDisplayEglGetDisplay;
    }

    /* JADX INFO: renamed from: g */
    public SurfaceTexture m538g() {
        return (SurfaceTexture) AbstractC1315o.m5662p(this.f538s);
    }

    /* JADX INFO: renamed from: h */
    public void m539h(int i8) throws AbstractC0165p.a {
        EGLDisplay eGLDisplayM537f = m537f();
        this.f535p = eGLDisplayM537f;
        EGLConfig eGLConfigM532a = m532a(eGLDisplayM537f);
        EGLContext eGLContextM533b = m533b(this.f535p, eGLConfigM532a, i8);
        this.f536q = eGLContextM533b;
        this.f537r = m534c(this.f535p, eGLConfigM532a, eGLContextM533b, i8);
        m536e(this.f534o);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f534o[0]);
        this.f538s = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public void m540i() {
        this.f533n.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.f538s;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f534o, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.f535p;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f535p;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f537r;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f535p, this.f537r);
            }
            EGLContext eGLContext = this.f536q;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f535p, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay3 = this.f535p;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f535p);
            }
            this.f535p = null;
            this.f536q = null;
            this.f537r = null;
            this.f538s = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f533n.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        m535d();
        SurfaceTexture surfaceTexture = this.f538s;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }

    public RunnableC0161n(Handler handler, a aVar) {
        this.f533n = handler;
        this.f534o = new int[1];
    }

    /* JADX INFO: renamed from: d */
    private void m535d() {
    }
}
