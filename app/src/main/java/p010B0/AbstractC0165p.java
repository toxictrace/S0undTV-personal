package p010B0;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.opengl.Matrix;
import android.os.Build;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.List;
import p095K4.AbstractC1451w;

/* JADX INFO: renamed from: B0.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0165p {

    /* JADX INFO: renamed from: a */
    public static final int[] f558a = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};

    /* JADX INFO: renamed from: b */
    public static final int[] f559b = {12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};

    /* JADX INFO: renamed from: c */
    private static final int[] f560c = {12445, 13120, 12344, 12344};

    /* JADX INFO: renamed from: d */
    private static final int[] f561d = {12445, 13632, 12344, 12344};

    /* JADX INFO: renamed from: e */
    private static final int[] f562e = {12344};

    /* JADX INFO: renamed from: B0.p$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends Exception {

        /* JADX INFO: renamed from: n */
        public final AbstractC1451w f563n;

        public a(String str) {
            this(str, AbstractC1451w.m6715B());
        }

        public a(String str, List list) {
            super(str);
            this.f563n = AbstractC1451w.m6729x(list);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m553a(int i8, int i9, int i10) throws a {
        GLES20.glBindTexture(i8, i9);
        m555c();
        GLES20.glTexParameteri(i8, 10240, i10);
        m555c();
        GLES20.glTexParameteri(i8, 10241, i10);
        m555c();
        GLES20.glTexParameteri(i8, 10242, 33071);
        m555c();
        GLES20.glTexParameteri(i8, 10243, 33071);
        m555c();
    }

    /* JADX INFO: renamed from: b */
    public static void m554b(String str) throws a {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        throw new a(str + ", error code: 0x" + Integer.toHexString(iEglGetError), AbstractC1451w.m6716C(Integer.valueOf(iEglGetError)));
    }

    /* JADX INFO: renamed from: c */
    public static void m555c() throws a {
        StringBuilder sb = new StringBuilder();
        AbstractC1451w.a aVar = new AbstractC1451w.a();
        boolean z8 = false;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            if (z8) {
                sb.append('\n');
            }
            String strGluErrorString = GLU.gluErrorString(iGlGetError);
            if (strGluErrorString == null) {
                strGluErrorString = "error code: 0x" + Integer.toHexString(iGlGetError);
            }
            sb.append("glError: ");
            sb.append(strGluErrorString);
            aVar.mo6354a(Integer.valueOf(iGlGetError));
            z8 = true;
        }
        if (z8) {
            throw new a(sb.toString(), aVar.m6738k());
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m556d(boolean z8, String str) throws a {
        if (!z8) {
            throw new a(str);
        }
    }

    /* JADX INFO: renamed from: e */
    private static FloatBuffer m557e(int i8) {
        return ByteBuffer.allocateDirect(i8 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    /* JADX INFO: renamed from: f */
    public static FloatBuffer m558f(float[] fArr) {
        return (FloatBuffer) m557e(fArr.length).put(fArr).flip();
    }

    /* JADX INFO: renamed from: g */
    public static int m559g() throws a {
        int iM560h = m560h();
        m553a(36197, iM560h, 9729);
        return iM560h;
    }

    /* JADX INFO: renamed from: h */
    public static int m560h() throws a {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        m555c();
        return iArr[0];
    }

    /* JADX INFO: renamed from: i */
    public static EGLDisplay m561i() throws a {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        m556d(!eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY), "No EGL display.");
        m556d(EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0), "Error in eglInitialize.");
        m554b("Error in getDefaultEglDisplay");
        return eGLDisplayEglGetDisplay;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m562j() {
        return m565m("EGL_EXT_gl_colorspace_bt2020_hlg");
    }

    /* JADX INFO: renamed from: k */
    public static boolean m563k() {
        return Build.VERSION.SDK_INT >= 33 && m565m("EGL_EXT_gl_colorspace_bt2020_pq");
    }

    /* JADX INFO: renamed from: l */
    public static boolean m564l(int i8) {
        if (i8 == 6) {
            return m563k();
        }
        if (i8 == 7) {
            return m562j();
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    private static boolean m565m(String str) {
        String strEglQueryString = EGL14.eglQueryString(m561i(), 12373);
        return strEglQueryString != null && strEglQueryString.contains(str);
    }

    /* JADX INFO: renamed from: n */
    public static boolean m566n(Context context) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 24) {
            return false;
        }
        if (i8 < 26 && ("samsung".equals(Build.MANUFACTURER) || "XT1650".equals(Build.MODEL))) {
            return false;
        }
        if (i8 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) {
            return m565m("EGL_EXT_protected_content");
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m567o() {
        return m565m("EGL_KHR_surfaceless_context");
    }

    /* JADX INFO: renamed from: p */
    public static void m568p(float[] fArr) {
        Matrix.setIdentityM(fArr, 0);
    }
}
