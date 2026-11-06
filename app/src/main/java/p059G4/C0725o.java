package p059G4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p050F4.C0489a;

/* JADX INFO: renamed from: G4.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0725o {

    /* JADX INFO: renamed from: a */
    public float f3113a;

    /* JADX INFO: renamed from: b */
    public float f3114b;

    /* JADX INFO: renamed from: c */
    public float f3115c;

    /* JADX INFO: renamed from: d */
    public float f3116d;

    /* JADX INFO: renamed from: e */
    public float f3117e;

    /* JADX INFO: renamed from: f */
    public float f3118f;

    /* JADX INFO: renamed from: g */
    private final List f3119g = new ArrayList();

    /* JADX INFO: renamed from: h */
    private final List f3120h = new ArrayList();

    /* JADX INFO: renamed from: i */
    private boolean f3121i;

    /* JADX INFO: renamed from: G4.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends g {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ List f3122c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Matrix f3123d;

        a(List list, Matrix matrix) {
            this.f3122c = list;
            this.f3123d = matrix;
        }

        @Override // p059G4.C0725o.g
        /* JADX INFO: renamed from: b */
        public void mo3374b(Matrix matrix, C0489a c0489a, int i8, Canvas canvas) {
            Iterator it = this.f3122c.iterator();
            while (it.hasNext()) {
                ((g) it.next()).mo3374b(this.f3123d, c0489a, i8, canvas);
            }
        }
    }

    /* JADX INFO: renamed from: G4.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b extends g {

        /* JADX INFO: renamed from: c */
        private final d f3125c;

        public b(d dVar) {
            this.f3125c = dVar;
        }

        @Override // p059G4.C0725o.g
        /* JADX INFO: renamed from: b */
        public void mo3374b(Matrix matrix, C0489a c0489a, int i8, Canvas canvas) {
            c0489a.m2443a(canvas, matrix, new RectF(this.f3125c.m3385k(), this.f3125c.m3389o(), this.f3125c.m3386l(), this.f3125c.m3384j()), i8, this.f3125c.m3387m(), this.f3125c.m3388n());
        }
    }

    /* JADX INFO: renamed from: G4.o$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c extends g {

        /* JADX INFO: renamed from: c */
        private final e f3126c;

        /* JADX INFO: renamed from: d */
        private final float f3127d;

        /* JADX INFO: renamed from: e */
        private final float f3128e;

        public c(e eVar, float f9, float f10) {
            this.f3126c = eVar;
            this.f3127d = f9;
            this.f3128e = f10;
        }

        @Override // p059G4.C0725o.g
        /* JADX INFO: renamed from: b */
        public void mo3374b(Matrix matrix, C0489a c0489a, int i8, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f3126c.f3137c - this.f3128e, this.f3126c.f3136b - this.f3127d), 0.0f);
            this.f3140a.set(matrix);
            this.f3140a.preTranslate(this.f3127d, this.f3128e);
            this.f3140a.preRotate(m3375c());
            c0489a.m2444b(canvas, this.f3140a, rectF, i8);
        }

        /* JADX INFO: renamed from: c */
        float m3375c() {
            return (float) Math.toDegrees(Math.atan((this.f3126c.f3137c - this.f3128e) / (this.f3126c.f3136b - this.f3127d)));
        }
    }

    /* JADX INFO: renamed from: G4.o$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class d extends f {

        /* JADX INFO: renamed from: h */
        private static final RectF f3129h = new RectF();

        /* JADX INFO: renamed from: b */
        public float f3130b;

        /* JADX INFO: renamed from: c */
        public float f3131c;

        /* JADX INFO: renamed from: d */
        public float f3132d;

        /* JADX INFO: renamed from: e */
        public float f3133e;

        /* JADX INFO: renamed from: f */
        public float f3134f;

        /* JADX INFO: renamed from: g */
        public float f3135g;

        public d(float f9, float f10, float f11, float f12) {
            m3391q(f9);
            m3395u(f10);
            m3392r(f11);
            m3390p(f12);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public float m3384j() {
            return this.f3133e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public float m3385k() {
            return this.f3130b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public float m3386l() {
            return this.f3132d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public float m3387m() {
            return this.f3134f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public float m3388n() {
            return this.f3135g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public float m3389o() {
            return this.f3131c;
        }

        /* JADX INFO: renamed from: p */
        private void m3390p(float f9) {
            this.f3133e = f9;
        }

        /* JADX INFO: renamed from: q */
        private void m3391q(float f9) {
            this.f3130b = f9;
        }

        /* JADX INFO: renamed from: r */
        private void m3392r(float f9) {
            this.f3132d = f9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public void m3393s(float f9) {
            this.f3134f = f9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t */
        public void m3394t(float f9) {
            this.f3135g = f9;
        }

        /* JADX INFO: renamed from: u */
        private void m3395u(float f9) {
            this.f3131c = f9;
        }

        @Override // p059G4.C0725o.f
        /* JADX INFO: renamed from: a */
        public void mo3396a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f3138a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f3129h;
            rectF.set(m3385k(), m3389o(), m3386l(), m3384j());
            path.arcTo(rectF, m3387m(), m3388n(), false);
            path.transform(matrix);
        }
    }

    /* JADX INFO: renamed from: G4.o$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class e extends f {

        /* JADX INFO: renamed from: b */
        private float f3136b;

        /* JADX INFO: renamed from: c */
        private float f3137c;

        @Override // p059G4.C0725o.f
        /* JADX INFO: renamed from: a */
        public void mo3396a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f3138a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f3136b, this.f3137c);
            path.transform(matrix);
        }
    }

    /* JADX INFO: renamed from: G4.o$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class f {

        /* JADX INFO: renamed from: a */
        protected final Matrix f3138a = new Matrix();

        /* JADX INFO: renamed from: a */
        public abstract void mo3396a(Matrix matrix, Path path);
    }

    /* JADX INFO: renamed from: G4.o$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class g {

        /* JADX INFO: renamed from: b */
        static final Matrix f3139b = new Matrix();

        /* JADX INFO: renamed from: a */
        final Matrix f3140a = new Matrix();

        g() {
        }

        /* JADX INFO: renamed from: a */
        public final void m3401a(C0489a c0489a, int i8, Canvas canvas) {
            mo3374b(f3139b, c0489a, i8, canvas);
        }

        /* JADX INFO: renamed from: b */
        public abstract void mo3374b(Matrix matrix, C0489a c0489a, int i8, Canvas canvas);
    }

    public C0725o() {
        m3372n(0.0f, 0.0f);
    }

    /* JADX INFO: renamed from: b */
    private void m3353b(float f9) {
        if (m3355g() == f9) {
            return;
        }
        float fM3355g = ((f9 - m3355g()) + 360.0f) % 360.0f;
        if (fM3355g > 180.0f) {
            return;
        }
        d dVar = new d(m3367i(), m3368j(), m3367i(), m3368j());
        dVar.m3393s(m3355g());
        dVar.m3394t(fM3355g);
        this.f3120h.add(new b(dVar));
        m3357p(f9);
    }

    /* JADX INFO: renamed from: c */
    private void m3354c(g gVar, float f9, float f10) {
        m3353b(f9);
        this.f3120h.add(gVar);
        m3357p(f10);
    }

    /* JADX INFO: renamed from: g */
    private float m3355g() {
        return this.f3117e;
    }

    /* JADX INFO: renamed from: h */
    private float m3356h() {
        return this.f3118f;
    }

    /* JADX INFO: renamed from: p */
    private void m3357p(float f9) {
        this.f3117e = f9;
    }

    /* JADX INFO: renamed from: q */
    private void m3358q(float f9) {
        this.f3118f = f9;
    }

    /* JADX INFO: renamed from: r */
    private void m3359r(float f9) {
        this.f3115c = f9;
    }

    /* JADX INFO: renamed from: s */
    private void m3360s(float f9) {
        this.f3116d = f9;
    }

    /* JADX INFO: renamed from: t */
    private void m3361t(float f9) {
        this.f3113a = f9;
    }

    /* JADX INFO: renamed from: u */
    private void m3362u(float f9) {
        this.f3114b = f9;
    }

    /* JADX INFO: renamed from: a */
    public void m3363a(float f9, float f10, float f11, float f12, float f13, float f14) {
        d dVar = new d(f9, f10, f11, f12);
        dVar.m3393s(f13);
        dVar.m3394t(f14);
        this.f3119g.add(dVar);
        b bVar = new b(dVar);
        float f15 = f13 + f14;
        boolean z8 = f14 < 0.0f;
        if (z8) {
            f13 = (f13 + 180.0f) % 360.0f;
        }
        m3354c(bVar, f13, z8 ? (180.0f + f15) % 360.0f : f15);
        double d9 = f15;
        m3359r(((f9 + f11) * 0.5f) + (((f11 - f9) / 2.0f) * ((float) Math.cos(Math.toRadians(d9)))));
        m3360s(((f10 + f12) * 0.5f) + (((f12 - f10) / 2.0f) * ((float) Math.sin(Math.toRadians(d9)))));
    }

    /* JADX INFO: renamed from: d */
    public void m3364d(Matrix matrix, Path path) {
        int size = this.f3119g.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((f) this.f3119g.get(i8)).mo3396a(matrix, path);
        }
    }

    /* JADX INFO: renamed from: e */
    boolean m3365e() {
        return this.f3121i;
    }

    /* JADX INFO: renamed from: f */
    g m3366f(Matrix matrix) {
        m3353b(m3356h());
        return new a(new ArrayList(this.f3120h), new Matrix(matrix));
    }

    /* JADX INFO: renamed from: i */
    float m3367i() {
        return this.f3115c;
    }

    /* JADX INFO: renamed from: j */
    float m3368j() {
        return this.f3116d;
    }

    /* JADX INFO: renamed from: k */
    float m3369k() {
        return this.f3113a;
    }

    /* JADX INFO: renamed from: l */
    float m3370l() {
        return this.f3114b;
    }

    /* JADX INFO: renamed from: m */
    public void m3371m(float f9, float f10) {
        e eVar = new e();
        eVar.f3136b = f9;
        eVar.f3137c = f10;
        this.f3119g.add(eVar);
        c cVar = new c(eVar, m3367i(), m3368j());
        m3354c(cVar, cVar.m3375c() + 270.0f, cVar.m3375c() + 270.0f);
        m3359r(f9);
        m3360s(f10);
    }

    /* JADX INFO: renamed from: n */
    public void m3372n(float f9, float f10) {
        m3373o(f9, f10, 270.0f, 0.0f);
    }

    /* JADX INFO: renamed from: o */
    public void m3373o(float f9, float f10, float f11, float f12) {
        m3361t(f9);
        m3362u(f10);
        m3359r(f9);
        m3360s(f10);
        m3357p(f11);
        m3358q((f11 + f12) % 360.0f);
        this.f3119g.clear();
        this.f3120h.clear();
        this.f3121i = false;
    }
}
