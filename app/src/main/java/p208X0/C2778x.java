package p208X0;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.support.v4.media.session.AbstractC3307b;
import android.util.AttributeSet;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import p010B0.AbstractC0165p;
import p010B0.AbstractC0172u;
import p010B0.C0163o;
import p046F0.AbstractC0462l;

/* JADX INFO: renamed from: X0.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2778x extends GLSurfaceView implements InterfaceC2779y {

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ int f11702o = 0;

    /* JADX INFO: renamed from: n */
    private final a f11703n;

    /* JADX INFO: renamed from: X0.x$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements GLSurfaceView.Renderer {

        /* JADX INFO: renamed from: n */
        private final GLSurfaceView f11709n;

        /* JADX INFO: renamed from: o */
        private final int[] f11710o = new int[3];

        /* JADX INFO: renamed from: p */
        private final int[] f11711p = new int[3];

        /* JADX INFO: renamed from: q */
        private final int[] f11712q = new int[3];

        /* JADX INFO: renamed from: r */
        private final int[] f11713r = new int[3];

        /* JADX INFO: renamed from: s */
        private final AtomicReference f11714s = new AtomicReference();

        /* JADX INFO: renamed from: t */
        private final FloatBuffer[] f11715t = new FloatBuffer[3];

        /* JADX INFO: renamed from: u */
        private C0163o f11716u;

        /* JADX INFO: renamed from: v */
        private int f11717v;

        /* JADX INFO: renamed from: w */
        private static final float[] f11705w = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};

        /* JADX INFO: renamed from: x */
        private static final float[] f11706x = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};

        /* JADX INFO: renamed from: y */
        private static final float[] f11707y = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};

        /* JADX INFO: renamed from: z */
        private static final String[] f11708z = {"y_tex", "u_tex", "v_tex"};

        /* JADX INFO: renamed from: A */
        private static final FloatBuffer f11704A = AbstractC0165p.m558f(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        public a(GLSurfaceView gLSurfaceView) {
            this.f11709n = gLSurfaceView;
            for (int i8 = 0; i8 < 3; i8++) {
                int[] iArr = this.f11712q;
                this.f11713r[i8] = -1;
                iArr[i8] = -1;
            }
        }

        /* JADX INFO: renamed from: b */
        private void m13169b() {
            try {
                GLES20.glGenTextures(3, this.f11710o, 0);
                for (int i8 = 0; i8 < 3; i8++) {
                    GLES20.glUniform1i(this.f11716u.m550j(f11708z[i8]), i8);
                    GLES20.glActiveTexture(33984 + i8);
                    AbstractC0165p.m553a(3553, this.f11710o[i8], 9729);
                }
                AbstractC0165p.m555c();
            } catch (AbstractC0165p.a e9) {
                AbstractC0172u.m609d("VideoDecoderGLSV", "Failed to set up the textures", e9);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m13170a(AbstractC0462l abstractC0462l) {
            AbstractC3307b.m14783a(this.f11714s.getAndSet(abstractC0462l));
            this.f11709n.requestRender();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            AbstractC3307b.m14783a(this.f11714s.getAndSet(null));
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i8, int i9) {
            GLES20.glViewport(0, 0, i8, i9);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            try {
                C0163o c0163o = new C0163o("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
                this.f11716u = c0163o;
                GLES20.glVertexAttribPointer(c0163o.m549e("in_pos"), 2, 5126, false, 0, (Buffer) f11704A);
                this.f11711p[0] = this.f11716u.m549e("in_tc_y");
                this.f11711p[1] = this.f11716u.m549e("in_tc_u");
                this.f11711p[2] = this.f11716u.m549e("in_tc_v");
                this.f11717v = this.f11716u.m550j("mColorConversion");
                AbstractC0165p.m555c();
                m13169b();
                AbstractC0165p.m555c();
            } catch (AbstractC0165p.a e9) {
                AbstractC0172u.m609d("VideoDecoderGLSV", "Failed to set up the textures and program", e9);
            }
        }
    }

    public C2778x(Context context) {
        this(context, null);
    }

    public void setOutputBuffer(AbstractC0462l abstractC0462l) {
        this.f11703n.m13170a(abstractC0462l);
    }

    public C2778x(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a(this);
        this.f11703n = aVar;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setRenderMode(0);
    }

    @Deprecated
    public InterfaceC2779y getVideoDecoderOutputBufferRenderer() {
        return this;
    }
}
