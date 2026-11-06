package p059G4;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Looper;

/* JADX INFO: renamed from: G4.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0724n {

    /* JADX INFO: renamed from: a */
    private final C0725o[] f3095a = new C0725o[4];

    /* JADX INFO: renamed from: b */
    private final Matrix[] f3096b = new Matrix[4];

    /* JADX INFO: renamed from: c */
    private final Matrix[] f3097c = new Matrix[4];

    /* JADX INFO: renamed from: d */
    private final PointF f3098d = new PointF();

    /* JADX INFO: renamed from: e */
    private final Path f3099e = new Path();

    /* JADX INFO: renamed from: f */
    private final Path f3100f = new Path();

    /* JADX INFO: renamed from: g */
    private final C0725o f3101g = new C0725o();

    /* JADX INFO: renamed from: h */
    private final float[] f3102h = new float[2];

    /* JADX INFO: renamed from: i */
    private final float[] f3103i = new float[2];

    /* JADX INFO: renamed from: j */
    private final Path f3104j = new Path();

    /* JADX INFO: renamed from: k */
    private final Path f3105k = new Path();

    /* JADX INFO: renamed from: l */
    private boolean f3106l = true;

    /* JADX INFO: renamed from: G4.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {

        /* JADX INFO: renamed from: a */
        static final C0724n f3107a = new C0724n();
    }

    /* JADX INFO: renamed from: G4.n$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo3258a(C0725o c0725o, Matrix matrix, int i8);

        /* JADX INFO: renamed from: b */
        void mo3259b(C0725o c0725o, Matrix matrix, int i8);
    }

    /* JADX INFO: renamed from: G4.n$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c {

        /* JADX INFO: renamed from: a */
        public final C0723m f3108a;

        /* JADX INFO: renamed from: b */
        public final Path f3109b;

        /* JADX INFO: renamed from: c */
        public final RectF f3110c;

        /* JADX INFO: renamed from: d */
        public final b f3111d;

        /* JADX INFO: renamed from: e */
        public final float f3112e;

        c(C0723m c0723m, float f9, RectF rectF, b bVar, Path path) {
            this.f3111d = bVar;
            this.f3108a = c0723m;
            this.f3112e = f9;
            this.f3110c = rectF;
            this.f3109b = path;
        }
    }

    public C0724n() {
        for (int i8 = 0; i8 < 4; i8++) {
            this.f3095a[i8] = new C0725o();
            this.f3096b[i8] = new Matrix();
            this.f3097c[i8] = new Matrix();
        }
    }

    /* JADX INFO: renamed from: a */
    private float m3339a(int i8) {
        return ((i8 + 1) % 4) * 90;
    }

    /* JADX INFO: renamed from: b */
    private void m3340b(c cVar, int i8) {
        this.f3102h[0] = this.f3095a[i8].m3369k();
        this.f3102h[1] = this.f3095a[i8].m3370l();
        this.f3096b[i8].mapPoints(this.f3102h);
        if (i8 == 0) {
            Path path = cVar.f3109b;
            float[] fArr = this.f3102h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = cVar.f3109b;
            float[] fArr2 = this.f3102h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f3095a[i8].m3364d(this.f3096b[i8], cVar.f3109b);
        b bVar = cVar.f3111d;
        if (bVar != null) {
            bVar.mo3258a(this.f3095a[i8], this.f3096b[i8], i8);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m3341c(c cVar, int i8) {
        int i9 = (i8 + 1) % 4;
        this.f3102h[0] = this.f3095a[i8].m3367i();
        this.f3102h[1] = this.f3095a[i8].m3368j();
        this.f3096b[i8].mapPoints(this.f3102h);
        this.f3103i[0] = this.f3095a[i9].m3369k();
        this.f3103i[1] = this.f3095a[i9].m3370l();
        this.f3096b[i9].mapPoints(this.f3103i);
        float[] fArr = this.f3102h;
        float f9 = fArr[0];
        float[] fArr2 = this.f3103i;
        float fMax = Math.max(((float) Math.hypot(f9 - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float fM3344h = m3344h(cVar.f3110c, i8);
        this.f3101g.m3372n(0.0f, 0.0f);
        C0717g c0717gM3345i = m3345i(i8, cVar.f3108a);
        c0717gM3345i.m3184b(fMax, fM3344h, cVar.f3112e, this.f3101g);
        this.f3104j.reset();
        this.f3101g.m3364d(this.f3097c[i8], this.f3104j);
        if (this.f3106l && (c0717gM3345i.m3183a() || m3348l(this.f3104j, i8) || m3348l(this.f3104j, i9))) {
            Path path = this.f3104j;
            path.op(path, this.f3100f, Path.Op.DIFFERENCE);
            this.f3102h[0] = this.f3101g.m3369k();
            this.f3102h[1] = this.f3101g.m3370l();
            this.f3097c[i8].mapPoints(this.f3102h);
            Path path2 = this.f3099e;
            float[] fArr3 = this.f3102h;
            path2.moveTo(fArr3[0], fArr3[1]);
            this.f3101g.m3364d(this.f3097c[i8], this.f3099e);
        } else {
            this.f3101g.m3364d(this.f3097c[i8], cVar.f3109b);
        }
        b bVar = cVar.f3111d;
        if (bVar != null) {
            bVar.mo3259b(this.f3101g, this.f3097c[i8], i8);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m3342e(int i8, RectF rectF, PointF pointF) {
        if (i8 == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i8 == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i8 != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    /* JADX INFO: renamed from: g */
    private AbstractC0715e m3343g(int i8, C0723m c0723m) {
        if (i8 == 1) {
            return c0723m.m3298s();
        }
        if (i8 != 2) {
            return i8 != 3 ? c0723m.m3289A() : c0723m.m3303y();
        }
        return c0723m.m3296q();
    }

    /* JADX INFO: renamed from: h */
    private float m3344h(RectF rectF, int i8) {
        float[] fArr = this.f3102h;
        C0725o c0725o = this.f3095a[i8];
        fArr[0] = c0725o.f3115c;
        fArr[1] = c0725o.f3116d;
        this.f3096b[i8].mapPoints(fArr);
        return (i8 == 1 || i8 == 3) ? Math.abs(rectF.centerX() - this.f3102h[0]) : Math.abs(rectF.centerY() - this.f3102h[1]);
    }

    /* JADX INFO: renamed from: i */
    private C0717g m3345i(int i8, C0723m c0723m) {
        if (i8 == 1) {
            return c0723m.m3295p();
        }
        if (i8 != 2) {
            return i8 != 3 ? c0723m.m3301w() : c0723m.m3302x();
        }
        return c0723m.m3300v();
    }

    /* JADX INFO: renamed from: j */
    public static C0724n m3346j() {
        return a.f3107a;
    }

    /* JADX INFO: renamed from: k */
    public static C0724n m3347k() {
        return Looper.getMainLooper().getThread() == Thread.currentThread() ? m3346j() : new C0724n();
    }

    /* JADX INFO: renamed from: l */
    private boolean m3348l(Path path, int i8) {
        this.f3105k.reset();
        this.f3095a[i8].m3364d(this.f3096b[i8], this.f3105k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f3105k.computeBounds(rectF, true);
        path.op(this.f3105k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    /* JADX INFO: renamed from: m */
    private void m3349m(c cVar, int i8, float[] fArr) {
        m3343g(i8, cVar.f3108a).m3182b(this.f3095a[i8], 90.0f, cVar.f3112e, cVar.f3110c, fArr == null ? m3352f(i8, cVar.f3108a) : new C0713c(fArr[i8]));
        float fM3339a = m3339a(i8);
        this.f3096b[i8].reset();
        m3342e(i8, cVar.f3110c, this.f3098d);
        Matrix matrix = this.f3096b[i8];
        PointF pointF = this.f3098d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f3096b[i8].preRotate(fM3339a);
    }

    /* JADX INFO: renamed from: n */
    private void m3350n(int i8) {
        this.f3102h[0] = this.f3095a[i8].m3367i();
        this.f3102h[1] = this.f3095a[i8].m3368j();
        this.f3096b[i8].mapPoints(this.f3102h);
        float fM3339a = m3339a(i8);
        this.f3097c[i8].reset();
        Matrix matrix = this.f3097c[i8];
        float[] fArr = this.f3102h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f3097c[i8].preRotate(fM3339a);
    }

    /* JADX INFO: renamed from: d */
    public void m3351d(C0723m c0723m, float[] fArr, float f9, RectF rectF, b bVar, Path path) {
        path.rewind();
        this.f3099e.rewind();
        this.f3100f.rewind();
        this.f3100f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(c0723m, f9, rectF, bVar, path);
        for (int i8 = 0; i8 < 4; i8++) {
            m3349m(cVar, i8, fArr);
            m3350n(i8);
        }
        for (int i9 = 0; i9 < 4; i9++) {
            m3340b(cVar, i9);
            m3341c(cVar, i9);
        }
        path.close();
        this.f3099e.close();
        if (this.f3099e.isEmpty()) {
            return;
        }
        path.op(this.f3099e, Path.Op.UNION);
    }

    /* JADX INFO: renamed from: f */
    InterfaceC0714d m3352f(int i8, C0723m c0723m) {
        if (i8 == 1) {
            return c0723m.m3299t();
        }
        if (i8 != 2) {
            return i8 != 3 ? c0723m.m3290B() : c0723m.m3304z();
        }
        return c0723m.m3297r();
    }
}
