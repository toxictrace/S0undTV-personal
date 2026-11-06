package p010B0;

import android.opengl.GLES20;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: B0.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0163o {

    /* JADX INFO: renamed from: a */
    private final int f543a;

    /* JADX INFO: renamed from: b */
    private final a[] f544b;

    /* JADX INFO: renamed from: c */
    private final b[] f545c;

    /* JADX INFO: renamed from: d */
    private final Map f546d;

    /* JADX INFO: renamed from: e */
    private final Map f547e;

    /* JADX INFO: renamed from: B0.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public final String f548a;

        /* JADX INFO: renamed from: b */
        private final int f549b;

        private a(String str, int i8) {
            this.f548a = str;
            this.f549b = i8;
        }

        /* JADX INFO: renamed from: a */
        public static a m551a(int i8, int i9) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i8, 35722, iArr, 0);
            int i10 = iArr[0];
            byte[] bArr = new byte[i10];
            GLES20.glGetActiveAttrib(i8, i9, i10, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, C0163o.m547h(bArr));
            return new a(str, C0163o.m545f(i8, str));
        }
    }

    /* JADX INFO: renamed from: B0.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        public final String f550a;

        /* JADX INFO: renamed from: b */
        private final int f551b;

        /* JADX INFO: renamed from: c */
        private final int f552c;

        /* JADX INFO: renamed from: d */
        private final float[] f553d = new float[16];

        /* JADX INFO: renamed from: e */
        private final int[] f554e = new int[4];

        /* JADX INFO: renamed from: f */
        private int f555f = 9729;

        private b(String str, int i8, int i9) {
            this.f550a = str;
            this.f551b = i8;
            this.f552c = i9;
        }

        /* JADX INFO: renamed from: a */
        public static b m552a(int i8, int i9) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i8, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i10 = iArr[0];
            byte[] bArr = new byte[i10];
            GLES20.glGetActiveUniform(i8, i9, i10, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, C0163o.m547h(bArr));
            return new b(str, C0163o.m548i(i8, str), iArr2[0]);
        }
    }

    public C0163o(String str, String str2) throws AbstractC0165p.a {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f543a = iGlCreateProgram;
        AbstractC0165p.m555c();
        m544d(iGlCreateProgram, 35633, str);
        m544d(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        AbstractC0165p.m556d(iArr[0] == 1, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glUseProgram(iGlCreateProgram);
        this.f546d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.f544b = new a[iArr2[0]];
        for (int i8 = 0; i8 < iArr2[0]; i8++) {
            a aVarM551a = a.m551a(this.f543a, i8);
            this.f544b[i8] = aVarM551a;
            this.f546d.put(aVarM551a.f548a, aVarM551a);
        }
        this.f547e = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.f543a, 35718, iArr3, 0);
        this.f545c = new b[iArr3[0]];
        for (int i9 = 0; i9 < iArr3[0]; i9++) {
            b bVarM552a = b.m552a(this.f543a, i9);
            this.f545c[i9] = bVarM552a;
            this.f547e.put(bVarM552a.f550a, bVarM552a);
        }
        AbstractC0165p.m555c();
    }

    /* JADX INFO: renamed from: d */
    private static void m544d(int i8, int i9, String str) throws AbstractC0165p.a {
        int iGlCreateShader = GLES20.glCreateShader(i9);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        AbstractC0165p.m556d(iArr[0] == 1, GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: \n" + str);
        GLES20.glAttachShader(i8, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        AbstractC0165p.m555c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static int m545f(int i8, String str) {
        return GLES20.glGetAttribLocation(i8, str);
    }

    /* JADX INFO: renamed from: g */
    private int m546g(String str) {
        return m545f(this.f543a, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static int m547h(byte[] bArr) {
        for (int i8 = 0; i8 < bArr.length; i8++) {
            if (bArr[i8] == 0) {
                return i8;
            }
        }
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static int m548i(int i8, String str) {
        return GLES20.glGetUniformLocation(i8, str);
    }

    /* JADX INFO: renamed from: e */
    public int m549e(String str) throws AbstractC0165p.a {
        int iM546g = m546g(str);
        GLES20.glEnableVertexAttribArray(iM546g);
        AbstractC0165p.m555c();
        return iM546g;
    }

    /* JADX INFO: renamed from: j */
    public int m550j(String str) {
        return m548i(this.f543a, str);
    }
}
