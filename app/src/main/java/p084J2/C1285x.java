package p084J2;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import p054G.AbstractC0579e;
import p054G.EnumC0575a;
import p456x2.C7764a;

/* JADX INFO: renamed from: J2.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1285x {

    /* JADX INFO: renamed from: B */
    private static final Matrix f5082B = new Matrix();

    /* JADX INFO: renamed from: A */
    private C1265d f5083A;

    /* JADX INFO: renamed from: a */
    private Canvas f5084a;

    /* JADX INFO: renamed from: b */
    private b f5085b;

    /* JADX INFO: renamed from: c */
    private c f5086c;

    /* JADX INFO: renamed from: d */
    private RectF f5087d;

    /* JADX INFO: renamed from: e */
    private RectF f5088e;

    /* JADX INFO: renamed from: f */
    private Rect f5089f;

    /* JADX INFO: renamed from: g */
    private RectF f5090g;

    /* JADX INFO: renamed from: h */
    private RectF f5091h;

    /* JADX INFO: renamed from: i */
    private Rect f5092i;

    /* JADX INFO: renamed from: j */
    private RectF f5093j;

    /* JADX INFO: renamed from: k */
    private Paint f5094k;

    /* JADX INFO: renamed from: l */
    private Bitmap f5095l;

    /* JADX INFO: renamed from: m */
    private Canvas f5096m;

    /* JADX INFO: renamed from: n */
    private Rect f5097n;

    /* JADX INFO: renamed from: o */
    private C7764a f5098o;

    /* JADX INFO: renamed from: p */
    Matrix f5099p;

    /* JADX INFO: renamed from: q */
    float[] f5100q;

    /* JADX INFO: renamed from: r */
    private Bitmap f5101r;

    /* JADX INFO: renamed from: s */
    private Bitmap f5102s;

    /* JADX INFO: renamed from: t */
    private Canvas f5103t;

    /* JADX INFO: renamed from: u */
    private Canvas f5104u;

    /* JADX INFO: renamed from: v */
    private C7764a f5105v;

    /* JADX INFO: renamed from: w */
    private BlurMaskFilter f5106w;

    /* JADX INFO: renamed from: x */
    private float f5107x = 0.0f;

    /* JADX INFO: renamed from: y */
    private RenderNode f5108y;

    /* JADX INFO: renamed from: z */
    private RenderNode f5109z;

    /* JADX INFO: renamed from: J2.x$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f5110a;

        static {
            int[] iArr = new int[c.values().length];
            f5110a = iArr;
            try {
                iArr[c.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5110a[c.SAVE_LAYER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5110a[c.BITMAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5110a[c.RENDER_NODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: J2.x$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b {

        /* JADX INFO: renamed from: a */
        public int f5111a;

        /* JADX INFO: renamed from: b */
        public EnumC0575a f5112b;

        /* JADX INFO: renamed from: c */
        public ColorFilter f5113c;

        /* JADX INFO: renamed from: d */
        public C1265d f5114d;

        public b() {
            m5528f();
        }

        /* JADX INFO: renamed from: a */
        public boolean m5523a() {
            EnumC0575a enumC0575a = this.f5112b;
            return (enumC0575a == null || enumC0575a == EnumC0575a.SRC_OVER) ? false : true;
        }

        /* JADX INFO: renamed from: b */
        public boolean m5524b() {
            return this.f5113c != null;
        }

        /* JADX INFO: renamed from: c */
        public boolean m5525c() {
            return this.f5114d != null;
        }

        /* JADX INFO: renamed from: d */
        public boolean m5526d() {
            return (m5527e() || m5523a() || m5525c() || m5524b()) ? false : true;
        }

        /* JADX INFO: renamed from: e */
        public boolean m5527e() {
            return this.f5111a < 255;
        }

        /* JADX INFO: renamed from: f */
        public void m5528f() {
            this.f5111a = 255;
            this.f5112b = null;
            this.f5113c = null;
            this.f5114d = null;
        }
    }

    /* JADX INFO: renamed from: J2.x$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    protected enum c {
        DIRECT,
        SAVE_LAYER,
        BITMAP,
        RENDER_NODE
    }

    /* JADX INFO: renamed from: a */
    private Bitmap m5513a(RectF rectF, Bitmap.Config config) {
        return Bitmap.createBitmap(Math.max((int) Math.ceil(((double) rectF.width()) * 1.05d), 1), Math.max((int) Math.ceil(((double) rectF.height()) * 1.05d), 1), config);
    }

    /* JADX INFO: renamed from: b */
    private RectF m5514b(RectF rectF, C1265d c1265d) {
        if (this.f5088e == null) {
            this.f5088e = new RectF();
        }
        if (this.f5090g == null) {
            this.f5090g = new RectF();
        }
        this.f5088e.set(rectF);
        this.f5088e.offsetTo(rectF.left + c1265d.m5445f(), rectF.top + c1265d.m5446g());
        this.f5088e.inset(-c1265d.m5447h(), -c1265d.m5447h());
        this.f5090g.set(rectF);
        this.f5088e.union(this.f5090g);
        return this.f5088e;
    }

    /* JADX INFO: renamed from: c */
    private c m5515c(Canvas canvas, b bVar) {
        if (bVar.m5526d()) {
            return c.DIRECT;
        }
        if (!bVar.m5525c()) {
            return c.SAVE_LAYER;
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 29 || !canvas.isHardwareAccelerated()) {
            return c.BITMAP;
        }
        return i8 <= 31 ? c.BITMAP : c.RENDER_NODE;
    }

    /* JADX INFO: renamed from: d */
    private void m5516d(Bitmap bitmap) {
        bitmap.recycle();
    }

    /* JADX INFO: renamed from: g */
    private boolean m5517g(Bitmap bitmap, RectF rectF) {
        return bitmap == null || rectF.width() >= ((float) bitmap.getWidth()) || rectF.height() >= ((float) bitmap.getHeight()) || rectF.width() < ((float) bitmap.getWidth()) * 0.75f || rectF.height() < ((float) bitmap.getHeight()) * 0.75f;
    }

    /* JADX INFO: renamed from: h */
    private void m5518h(Canvas canvas, C1265d c1265d) {
        C7764a c7764a;
        RectF rectF = this.f5087d;
        if (rectF == null || this.f5095l == null) {
            throw new IllegalStateException("Cannot render to bitmap outside a start()/finish() block");
        }
        RectF rectFM5514b = m5514b(rectF, c1265d);
        if (this.f5089f == null) {
            this.f5089f = new Rect();
        }
        this.f5089f.set((int) Math.floor(rectFM5514b.left), (int) Math.floor(rectFM5514b.top), (int) Math.ceil(rectFM5514b.right), (int) Math.ceil(rectFM5514b.bottom));
        float[] fArr = this.f5100q;
        float f9 = fArr != null ? fArr[0] : 1.0f;
        float f10 = fArr != null ? fArr[4] : 1.0f;
        if (this.f5091h == null) {
            this.f5091h = new RectF();
        }
        this.f5091h.set(rectFM5514b.left * f9, rectFM5514b.top * f10, rectFM5514b.right * f9, rectFM5514b.bottom * f10);
        if (this.f5092i == null) {
            this.f5092i = new Rect();
        }
        this.f5092i.set(0, 0, Math.round(this.f5091h.width()), Math.round(this.f5091h.height()));
        if (m5517g(this.f5101r, this.f5091h)) {
            Bitmap bitmap = this.f5101r;
            if (bitmap != null) {
                m5516d(bitmap);
            }
            Bitmap bitmap2 = this.f5102s;
            if (bitmap2 != null) {
                m5516d(bitmap2);
            }
            this.f5101r = m5513a(this.f5091h, Bitmap.Config.ARGB_8888);
            this.f5102s = m5513a(this.f5091h, Bitmap.Config.ALPHA_8);
            this.f5103t = new Canvas(this.f5101r);
            this.f5104u = new Canvas(this.f5102s);
        } else {
            Canvas canvas2 = this.f5103t;
            if (canvas2 == null || this.f5104u == null || (c7764a = this.f5098o) == null) {
                throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas and bitmap ready");
            }
            canvas2.drawRect(this.f5092i, c7764a);
            this.f5104u.drawRect(this.f5092i, this.f5098o);
        }
        if (this.f5102s == null) {
            throw new IllegalStateException("Expected to have allocated a shadow mask bitmap");
        }
        if (this.f5105v == null) {
            this.f5105v = new C7764a(1);
        }
        RectF rectF2 = this.f5087d;
        this.f5104u.drawBitmap(this.f5095l, Math.round((rectF2.left - rectFM5514b.left) * f9), Math.round((rectF2.top - rectFM5514b.top) * f10), (Paint) null);
        if (this.f5106w == null || this.f5107x != c1265d.m5447h()) {
            float fM5447h = (c1265d.m5447h() * (f9 + f10)) / 2.0f;
            if (fM5447h > 0.0f) {
                this.f5106w = new BlurMaskFilter(fM5447h, BlurMaskFilter.Blur.NORMAL);
            } else {
                this.f5106w = null;
            }
            this.f5107x = c1265d.m5447h();
        }
        this.f5105v.setColor(c1265d.m5444e());
        if (c1265d.m5447h() > 0.0f) {
            this.f5105v.setMaskFilter(this.f5106w);
        } else {
            this.f5105v.setMaskFilter(null);
        }
        this.f5105v.setFilterBitmap(true);
        this.f5103t.drawBitmap(this.f5102s, Math.round(c1265d.m5445f() * f9), Math.round(c1265d.m5446g() * f10), this.f5105v);
        canvas.drawBitmap(this.f5101r, this.f5092i, this.f5089f, this.f5094k);
    }

    /* JADX INFO: renamed from: i */
    private void m5519i(Canvas canvas, C1265d c1265d) {
        if (this.f5108y == null || this.f5109z == null) {
            throw new IllegalStateException("Cannot render to render node outside a start()/finish() block");
        }
        if (Build.VERSION.SDK_INT < 31) {
            throw new RuntimeException("RenderEffect is not supported on API level <31");
        }
        float[] fArr = this.f5100q;
        float f9 = fArr != null ? fArr[0] : 1.0f;
        float f10 = fArr != null ? fArr[4] : 1.0f;
        C1265d c1265d2 = this.f5083A;
        if (c1265d2 == null || !c1265d.m5449j(c1265d2)) {
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new PorterDuffColorFilter(c1265d.m5444e(), PorterDuff.Mode.SRC_IN));
            if (c1265d.m5447h() > 0.0f) {
                float fM5447h = (c1265d.m5447h() * (f9 + f10)) / 2.0f;
                renderEffectCreateColorFilterEffect = RenderEffect.createBlurEffect(fM5447h, fM5447h, renderEffectCreateColorFilterEffect, Shader.TileMode.CLAMP);
            }
            this.f5109z.setRenderEffect(renderEffectCreateColorFilterEffect);
            this.f5083A = c1265d;
        }
        RectF rectFM5514b = m5514b(this.f5087d, c1265d);
        RectF rectF = new RectF(rectFM5514b.left * f9, rectFM5514b.top * f10, rectFM5514b.right * f9, rectFM5514b.bottom * f10);
        this.f5109z.setPosition(0, 0, (int) rectF.width(), (int) rectF.height());
        RecordingCanvas recordingCanvasBeginRecording = this.f5109z.beginRecording((int) rectF.width(), (int) rectF.height());
        recordingCanvasBeginRecording.translate((-rectF.left) + (c1265d.m5445f() * f9), (-rectF.top) + (c1265d.m5446g() * f10));
        recordingCanvasBeginRecording.drawRenderNode(this.f5108y);
        this.f5109z.endRecording();
        canvas.save();
        canvas.translate(rectF.left, rectF.top);
        canvas.drawRenderNode(this.f5109z);
        canvas.restore();
    }

    /* JADX INFO: renamed from: e */
    public void m5520e() {
        if (this.f5084a == null || this.f5085b == null || this.f5100q == null || this.f5087d == null) {
            throw new IllegalStateException("OffscreenBitmap: finish() call without matching start()");
        }
        int i8 = a.f5110a[this.f5086c.ordinal()];
        if (i8 == 1 || i8 == 2) {
            this.f5084a.restore();
        } else if (i8 != 3) {
            if (i8 == 4) {
                if (this.f5108y == null) {
                    throw new IllegalStateException("RenderNode is not ready; should've been initialized at start() time");
                }
                if (Build.VERSION.SDK_INT < 29) {
                    throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
                }
                this.f5084a.save();
                Canvas canvas = this.f5084a;
                float[] fArr = this.f5100q;
                canvas.scale(1.0f / fArr[0], 1.0f / fArr[4]);
                this.f5108y.endRecording();
                if (this.f5085b.m5525c()) {
                    m5519i(this.f5084a, this.f5085b.f5114d);
                }
                this.f5084a.drawRenderNode(this.f5108y);
                this.f5084a.restore();
            }
        } else {
            if (this.f5095l == null) {
                throw new IllegalStateException("Bitmap is not ready; should've been initialized at start() time");
            }
            if (this.f5085b.m5525c()) {
                m5518h(this.f5084a, this.f5085b.f5114d);
            }
            if (this.f5097n == null) {
                this.f5097n = new Rect();
            }
            this.f5097n.set(0, 0, (int) (this.f5087d.width() * this.f5100q[0]), (int) (this.f5087d.height() * this.f5100q[4]));
            this.f5084a.drawBitmap(this.f5095l, this.f5097n, this.f5087d, this.f5094k);
        }
        this.f5084a = null;
    }

    /* JADX INFO: renamed from: f */
    public boolean m5521f() {
        return this.f5086c == c.RENDER_NODE;
    }

    /* JADX INFO: renamed from: j */
    public Canvas m5522j(Canvas canvas, RectF rectF, b bVar) {
        if (this.f5084a != null) {
            throw new IllegalStateException("Cannot nest start() calls on a single OffscreenBitmap - call finish() first");
        }
        if (this.f5100q == null) {
            this.f5100q = new float[9];
        }
        if (this.f5099p == null) {
            this.f5099p = new Matrix();
        }
        canvas.getMatrix(this.f5099p);
        this.f5099p.getValues(this.f5100q);
        float[] fArr = this.f5100q;
        float f9 = fArr[0];
        float f10 = fArr[4];
        if (this.f5093j == null) {
            this.f5093j = new RectF();
        }
        this.f5093j.set(rectF.left * f9, rectF.top * f10, rectF.right * f9, rectF.bottom * f10);
        this.f5084a = canvas;
        this.f5085b = bVar;
        this.f5086c = m5515c(canvas, bVar);
        if (this.f5087d == null) {
            this.f5087d = new RectF();
        }
        this.f5087d.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        if (this.f5094k == null) {
            this.f5094k = new C7764a();
        }
        this.f5094k.reset();
        int i8 = a.f5110a[this.f5086c.ordinal()];
        if (i8 == 1) {
            canvas.save();
            return canvas;
        }
        if (i8 == 2) {
            this.f5094k.setAlpha(bVar.f5111a);
            this.f5094k.setColorFilter(bVar.f5113c);
            if (bVar.m5523a()) {
                AbstractC0579e.m2726b(this.f5094k, bVar.f5112b);
            }
            AbstractC1287z.m5547n(canvas, rectF, this.f5094k);
            return canvas;
        }
        if (i8 == 3) {
            if (this.f5098o == null) {
                C7764a c7764a = new C7764a();
                this.f5098o = c7764a;
                c7764a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            if (m5517g(this.f5095l, this.f5093j)) {
                Bitmap bitmap = this.f5095l;
                if (bitmap != null) {
                    m5516d(bitmap);
                }
                this.f5095l = m5513a(this.f5093j, Bitmap.Config.ARGB_8888);
                this.f5096m = new Canvas(this.f5095l);
            } else {
                Canvas canvas2 = this.f5096m;
                if (canvas2 == null) {
                    throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas ready");
                }
                canvas2.setMatrix(f5082B);
                this.f5096m.drawRect(-1.0f, -1.0f, this.f5093j.width() + 1.0f, this.f5093j.height() + 1.0f, this.f5098o);
            }
            AbstractC0579e.m2726b(this.f5094k, bVar.f5112b);
            this.f5094k.setColorFilter(bVar.f5113c);
            this.f5094k.setAlpha(bVar.f5111a);
            Canvas canvas3 = this.f5096m;
            canvas3.scale(f9, f10);
            canvas3.translate(-rectF.left, -rectF.top);
            return canvas3;
        }
        if (i8 != 4) {
            throw new RuntimeException("Invalid render strategy for OffscreenLayer");
        }
        if (Build.VERSION.SDK_INT < 29) {
            throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
        }
        if (this.f5108y == null) {
            this.f5108y = AbstractC1282u.m5510a("OffscreenLayer.main");
        }
        if (bVar.m5525c() && this.f5109z == null) {
            this.f5109z = AbstractC1282u.m5510a("OffscreenLayer.shadow");
            this.f5083A = null;
        }
        if (bVar.m5523a() || bVar.m5524b()) {
            if (this.f5094k == null) {
                this.f5094k = new C7764a();
            }
            this.f5094k.reset();
            AbstractC0579e.m2726b(this.f5094k, bVar.f5112b);
            this.f5094k.setColorFilter(bVar.f5113c);
            this.f5108y.setUseCompositingLayer(true, this.f5094k);
            if (bVar.m5525c()) {
                RenderNode renderNode = this.f5109z;
                if (renderNode == null) {
                    throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
                }
                renderNode.setUseCompositingLayer(true, this.f5094k);
            }
        }
        this.f5108y.setAlpha(bVar.f5111a / 255.0f);
        if (bVar.m5525c()) {
            RenderNode renderNode2 = this.f5109z;
            if (renderNode2 == null) {
                throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
            }
            renderNode2.setAlpha(bVar.f5111a / 255.0f);
        }
        this.f5108y.setHasOverlappingRendering(true);
        RenderNode renderNode3 = this.f5108y;
        RectF rectF2 = this.f5093j;
        renderNode3.setPosition((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
        RecordingCanvas recordingCanvasBeginRecording = this.f5108y.beginRecording((int) this.f5093j.width(), (int) this.f5093j.height());
        recordingCanvasBeginRecording.setMatrix(f5082B);
        recordingCanvasBeginRecording.scale(f9, f10);
        recordingCanvasBeginRecording.translate(-rectF.left, -rectF.top);
        return recordingCanvasBeginRecording;
    }
}
