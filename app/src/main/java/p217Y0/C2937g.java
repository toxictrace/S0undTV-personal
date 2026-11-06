package p217Y0;

import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import p010B0.AbstractC0165p;
import p010B0.AbstractC0172u;
import p010B0.C0163o;

/* JADX INFO: renamed from: Y0.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2937g {

    /* JADX INFO: renamed from: j */
    private static final float[] f12307j = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: k */
    private static final float[] f12308k = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: l */
    private static final float[] f12309l = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: m */
    private static final float[] f12310m = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: n */
    private static final float[] f12311n = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* JADX INFO: renamed from: a */
    private int f12312a;

    /* JADX INFO: renamed from: b */
    private a f12313b;

    /* JADX INFO: renamed from: c */
    private a f12314c;

    /* JADX INFO: renamed from: d */
    private C0163o f12315d;

    /* JADX INFO: renamed from: e */
    private int f12316e;

    /* JADX INFO: renamed from: f */
    private int f12317f;

    /* JADX INFO: renamed from: g */
    private int f12318g;

    /* JADX INFO: renamed from: h */
    private int f12319h;

    /* JADX INFO: renamed from: i */
    private int f12320i;

    /* JADX INFO: renamed from: Y0.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {

        /* JADX INFO: renamed from: a */
        private final int f12321a;

        /* JADX INFO: renamed from: b */
        private final FloatBuffer f12322b;

        /* JADX INFO: renamed from: c */
        private final FloatBuffer f12323c;

        /* JADX INFO: renamed from: d */
        private final int f12324d;

        public a(C2935e.b bVar) {
            this.f12321a = bVar.m13639a();
            this.f12322b = AbstractC0165p.m558f(bVar.f12304c);
            this.f12323c = AbstractC0165p.m558f(bVar.f12305d);
            int i8 = bVar.f12303b;
            if (i8 == 1) {
                this.f12324d = 5;
            } else if (i8 != 2) {
                this.f12324d = 4;
            } else {
                this.f12324d = 6;
            }
        }
    }

    C2937g() {
    }

    /* JADX INFO: renamed from: c */
    public static boolean m13647c(C2935e c2935e) {
        C2935e.a aVar = c2935e.f12297a;
        C2935e.a aVar2 = c2935e.f12298b;
        return aVar.m13638b() == 1 && aVar.m13637a(0).f12302a == 0 && aVar2.m13638b() == 1 && aVar2.m13637a(0).f12302a == 0;
    }

    /* JADX INFO: renamed from: a */
    public void m13648a(int i8, float[] fArr, boolean z8) {
        float[] fArr2;
        a aVar = z8 ? this.f12314c : this.f12313b;
        if (aVar == null) {
            return;
        }
        int i9 = this.f12312a;
        if (i9 == 1) {
            fArr2 = z8 ? f12309l : f12308k;
        } else if (i9 == 2) {
            fArr2 = z8 ? f12311n : f12310m;
        } else {
            fArr2 = f12307j;
        }
        GLES20.glUniformMatrix3fv(this.f12317f, 1, false, fArr2, 0);
        GLES20.glUniformMatrix4fv(this.f12316e, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i8);
        GLES20.glUniform1i(this.f12320i, 0);
        try {
            AbstractC0165p.m555c();
        } catch (AbstractC0165p.a e9) {
            AbstractC0172u.m609d("ProjectionRenderer", "Failed to bind uniforms", e9);
        }
        GLES20.glVertexAttribPointer(this.f12318g, 3, 5126, false, 12, (Buffer) aVar.f12322b);
        try {
            AbstractC0165p.m555c();
        } catch (AbstractC0165p.a e10) {
            AbstractC0172u.m609d("ProjectionRenderer", "Failed to load position data", e10);
        }
        GLES20.glVertexAttribPointer(this.f12319h, 2, 5126, false, 8, (Buffer) aVar.f12323c);
        try {
            AbstractC0165p.m555c();
        } catch (AbstractC0165p.a e11) {
            AbstractC0172u.m609d("ProjectionRenderer", "Failed to load texture data", e11);
        }
        GLES20.glDrawArrays(aVar.f12324d, 0, aVar.f12321a);
        try {
            AbstractC0165p.m555c();
        } catch (AbstractC0165p.a e12) {
            AbstractC0172u.m609d("ProjectionRenderer", "Failed to render", e12);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m13649b() {
        try {
            C0163o c0163o = new C0163o("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
            this.f12315d = c0163o;
            this.f12316e = c0163o.m550j("uMvpMatrix");
            this.f12317f = this.f12315d.m550j("uTexMatrix");
            this.f12318g = this.f12315d.m549e("aPosition");
            this.f12319h = this.f12315d.m549e("aTexCoords");
            this.f12320i = this.f12315d.m550j("uTexture");
        } catch (AbstractC0165p.a e9) {
            AbstractC0172u.m609d("ProjectionRenderer", "Failed to initialize the program", e9);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m13650d(C2935e c2935e) {
        if (m13647c(c2935e)) {
            this.f12312a = c2935e.f12299c;
            a aVar = new a(c2935e.f12297a.m13637a(0));
            this.f12313b = aVar;
            if (!c2935e.f12300d) {
                aVar = new a(c2935e.f12298b.m13637a(0));
            }
            this.f12314c = aVar;
        }
    }
}
