package com.airbnb.lottie;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.airbnb.lottie.C4414o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p003A2.EnumC0016a;
import p012B2.C0179a;
import p012B2.C0180b;
import p021C2.C0252c;
import p021C2.C0254e;
import p021C2.C0257h;
import p048F2.C0475c;
import p066H2.AbstractC0923v;
import p084J2.AbstractC1268g;
import p084J2.AbstractC1273l;
import p084J2.AbstractC1287z;
import p084J2.ChoreographerFrameCallbackC1271j;
import p084J2.ThreadFactoryC1269h;
import p093K2.C1389c;
import p447w2.AbstractC7689G;
import p447w2.AbstractC7691b;
import p447w2.AbstractC7694e;
import p447w2.C7684B;
import p447w2.C7698i;
import p447w2.C7711v;
import p447w2.EnumC7687E;
import p447w2.EnumC7690a;
import p447w2.EnumC7710u;
import p447w2.InterfaceC7692c;
import p447w2.InterfaceC7714y;
import p456x2.C7764a;

/* JADX INFO: renamed from: com.airbnb.lottie.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4414o extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: g0 */
    private static final boolean f20479g0;

    /* JADX INFO: renamed from: h0 */
    private static final List f20480h0;

    /* JADX INFO: renamed from: i0 */
    private static final Executor f20481i0;

    /* JADX INFO: renamed from: A */
    private boolean f20482A;

    /* JADX INFO: renamed from: B */
    private boolean f20483B;

    /* JADX INFO: renamed from: C */
    private C0475c f20484C;

    /* JADX INFO: renamed from: D */
    private int f20485D;

    /* JADX INFO: renamed from: E */
    private boolean f20486E;

    /* JADX INFO: renamed from: F */
    private boolean f20487F;

    /* JADX INFO: renamed from: G */
    private boolean f20488G;

    /* JADX INFO: renamed from: H */
    private boolean f20489H;

    /* JADX INFO: renamed from: I */
    private boolean f20490I;

    /* JADX INFO: renamed from: J */
    private EnumC7687E f20491J;

    /* JADX INFO: renamed from: K */
    private boolean f20492K;

    /* JADX INFO: renamed from: L */
    private final Matrix f20493L;

    /* JADX INFO: renamed from: M */
    private Bitmap f20494M;

    /* JADX INFO: renamed from: N */
    private Canvas f20495N;

    /* JADX INFO: renamed from: O */
    private Rect f20496O;

    /* JADX INFO: renamed from: P */
    private RectF f20497P;

    /* JADX INFO: renamed from: Q */
    private Paint f20498Q;

    /* JADX INFO: renamed from: R */
    private Rect f20499R;

    /* JADX INFO: renamed from: S */
    private Rect f20500S;

    /* JADX INFO: renamed from: T */
    private RectF f20501T;

    /* JADX INFO: renamed from: U */
    private RectF f20502U;

    /* JADX INFO: renamed from: V */
    private Matrix f20503V;

    /* JADX INFO: renamed from: W */
    private float[] f20504W;

    /* JADX INFO: renamed from: X */
    private Matrix f20505X;

    /* JADX INFO: renamed from: Y */
    private boolean f20506Y;

    /* JADX INFO: renamed from: Z */
    private EnumC7690a f20507Z;

    /* JADX INFO: renamed from: a0 */
    private final ValueAnimator.AnimatorUpdateListener f20508a0;

    /* JADX INFO: renamed from: b0 */
    private final Semaphore f20509b0;

    /* JADX INFO: renamed from: c0 */
    private Handler f20510c0;

    /* JADX INFO: renamed from: d0 */
    private Runnable f20511d0;

    /* JADX INFO: renamed from: e0 */
    private final Runnable f20512e0;

    /* JADX INFO: renamed from: f0 */
    private float f20513f0;

    /* JADX INFO: renamed from: n */
    private C7698i f20514n;

    /* JADX INFO: renamed from: o */
    private final ChoreographerFrameCallbackC1271j f20515o;

    /* JADX INFO: renamed from: p */
    private boolean f20516p;

    /* JADX INFO: renamed from: q */
    private boolean f20517q;

    /* JADX INFO: renamed from: r */
    private boolean f20518r;

    /* JADX INFO: renamed from: s */
    private b f20519s;

    /* JADX INFO: renamed from: t */
    private final ArrayList f20520t;

    /* JADX INFO: renamed from: u */
    private C0180b f20521u;

    /* JADX INFO: renamed from: v */
    private String f20522v;

    /* JADX INFO: renamed from: w */
    private C0179a f20523w;

    /* JADX INFO: renamed from: x */
    private Map f20524x;

    /* JADX INFO: renamed from: y */
    String f20525y;

    /* JADX INFO: renamed from: z */
    private final C4415p f20526z;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.airbnb.lottie.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo23039a(C7698i c7698i);
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private enum b {
        NONE,
        PLAY,
        RESUME
    }

    static {
        f20479g0 = Build.VERSION.SDK_INT <= 25;
        f20480h0 = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
        f20481i0 = new ThreadPoolExecutor(0, 2, 35L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC1269h());
    }

    public C4414o() {
        ChoreographerFrameCallbackC1271j choreographerFrameCallbackC1271j = new ChoreographerFrameCallbackC1271j();
        this.f20515o = choreographerFrameCallbackC1271j;
        this.f20516p = true;
        this.f20517q = false;
        this.f20518r = false;
        this.f20519s = b.NONE;
        this.f20520t = new ArrayList();
        this.f20526z = new C4415p();
        this.f20482A = false;
        this.f20483B = true;
        this.f20485D = 255;
        this.f20490I = false;
        this.f20491J = EnumC7687E.AUTOMATIC;
        this.f20492K = false;
        this.f20493L = new Matrix();
        this.f20504W = new float[9];
        this.f20506Y = false;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: w2.s
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4414o.m23053g(this.f33081a, valueAnimator);
            }
        };
        this.f20508a0 = animatorUpdateListener;
        this.f20509b0 = new Semaphore(1);
        this.f20512e0 = new Runnable() { // from class: w2.t
            @Override // java.lang.Runnable
            public final void run() {
                C4414o.m23059k(this.f33082n);
            }
        };
        this.f20513f0 = -3.4028235E38f;
        choreographerFrameCallbackC1271j.addUpdateListener(animatorUpdateListener);
    }

    /* JADX INFO: renamed from: A */
    private void m23040A(int i8, int i9) {
        Bitmap bitmap = this.f20494M;
        if (bitmap == null || bitmap.getWidth() < i8 || this.f20494M.getHeight() < i9) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i8, i9, Bitmap.Config.ARGB_8888);
            this.f20494M = bitmapCreateBitmap;
            this.f20495N.setBitmap(bitmapCreateBitmap);
            this.f20506Y = true;
            return;
        }
        if (this.f20494M.getWidth() > i8 || this.f20494M.getHeight() > i9) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.f20494M, 0, 0, i8, i9);
            this.f20494M = bitmapCreateBitmap2;
            this.f20495N.setBitmap(bitmapCreateBitmap2);
            this.f20506Y = true;
        }
    }

    /* JADX INFO: renamed from: B */
    private void m23041B() {
        if (this.f20495N != null) {
            return;
        }
        this.f20495N = new Canvas();
        this.f20502U = new RectF();
        this.f20503V = new Matrix();
        this.f20505X = new Matrix();
        this.f20496O = new Rect();
        this.f20497P = new RectF();
        this.f20498Q = new C7764a();
        this.f20499R = new Rect();
        this.f20500S = new Rect();
        this.f20501T = new RectF();
    }

    /* JADX INFO: renamed from: I */
    private Context m23042I() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    /* JADX INFO: renamed from: J */
    private C0179a m23043J() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f20523w == null) {
            C0179a c0179a = new C0179a(getCallback(), null);
            this.f20523w = c0179a;
            String str = this.f20525y;
            if (str != null) {
                c0179a.m661c(str);
            }
        }
        return this.f20523w;
    }

    /* JADX INFO: renamed from: L */
    private C0180b m23044L() {
        C0180b c0180b = this.f20521u;
        if (c0180b != null && !c0180b.m665b(m23042I())) {
            this.f20521u = null;
        }
        if (this.f20521u == null) {
            this.f20521u = new C0180b(getCallback(), this.f20522v, null, this.f20514n.m35389j());
        }
        return this.f20521u;
    }

    /* JADX INFO: renamed from: U0 */
    private boolean m23045U0() {
        C7698i c7698i = this.f20514n;
        if (c7698i == null) {
            return false;
        }
        float f9 = this.f20513f0;
        float fM5482o = this.f20515o.m5482o();
        this.f20513f0 = fM5482o;
        return Math.abs(fM5482o - f9) * c7698i.m35383d() >= 50.0f;
    }

    /* JADX INFO: renamed from: a0 */
    private boolean m23047a0() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        if (parent instanceof ViewGroup) {
            return !((ViewGroup) parent).getClipChildren();
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m23053g(C4414o c4414o, ValueAnimator valueAnimator) {
        if (c4414o.m23076D()) {
            c4414o.invalidateSelf();
            return;
        }
        C0475c c0475c = c4414o.f20484C;
        if (c0475c != null) {
            c0475c.mo2276N(c4414o.f20515o.m5482o());
        }
    }

    /* JADX INFO: renamed from: g0 */
    private static boolean m23054g0(float f9) {
        return (Float.isNaN(f9) || Float.isInfinite(f9)) ? false : true;
    }

    /* JADX INFO: renamed from: h0 */
    private static boolean m23056h0(RectF rectF) {
        return m23054g0(rectF.left) && m23054g0(rectF.top) && m23054g0(rectF.right) && m23054g0(rectF.bottom);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m23059k(final C4414o c4414o) {
        C0475c c0475c = c4414o.f20484C;
        if (c0475c == null) {
            return;
        }
        try {
            c4414o.f20509b0.acquire();
            c0475c.mo2276N(c4414o.f20515o.m5482o());
            if (f20479g0 && c4414o.f20506Y) {
                if (c4414o.f20510c0 == null) {
                    c4414o.f20510c0 = new Handler(Looper.getMainLooper());
                    c4414o.f20511d0 = new Runnable() { // from class: w2.r
                        @Override // java.lang.Runnable
                        public final void run() {
                            C4414o.m23063n(this.f33080n);
                        }
                    };
                }
                c4414o.f20510c0.post(c4414o.f20511d0);
            }
        } catch (InterruptedException unused) {
        } finally {
            c4414o.f20509b0.release();
        }
    }

    /* JADX INFO: renamed from: k0 */
    private void m23060k0(Canvas canvas, C0475c c0475c) {
        if (this.f20514n == null || c0475c == null) {
            return;
        }
        m23041B();
        canvas.getMatrix(this.f20503V);
        canvas.getClipBounds(this.f20496O);
        m23069v(this.f20496O, this.f20497P);
        this.f20503V.mapRect(this.f20497P);
        m23070w(this.f20497P, this.f20496O);
        if (this.f20483B) {
            this.f20502U.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            c0475c.mo2279f(this.f20502U, null, false);
        }
        this.f20503V.mapRect(this.f20502U);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        m23064n0(this.f20502U, fWidth, fHeight);
        if (!m23047a0()) {
            RectF rectF = this.f20502U;
            Rect rect = this.f20496O;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        if (!m23056h0(this.f20502U)) {
            AbstractC1268g.m5461c("Skipping software rendering: transformed bounds contain non-finite values.");
            return;
        }
        int iCeil = (int) Math.ceil(this.f20502U.width());
        int iCeil2 = (int) Math.ceil(this.f20502U.height());
        if (iCeil <= 0 || iCeil2 <= 0) {
            AbstractC1268g.m5461c("Skipping software rendering: transformed bounds have negative values.");
            return;
        }
        long j8 = ((long) iCeil) * ((long) iCeil2);
        if (j8 > 50000000) {
            AbstractC1268g.m5461c("Skipping software rendering: bitmap request exceeds safe pixel count (" + j8 + ")");
            return;
        }
        m23040A(iCeil, iCeil2);
        if (this.f20506Y) {
            this.f20503V.getValues(this.f20504W);
            float[] fArr = this.f20504W;
            float f9 = fArr[0];
            float f10 = fArr[4];
            this.f20493L.set(this.f20503V);
            this.f20493L.preScale(fWidth, fHeight);
            Matrix matrix = this.f20493L;
            RectF rectF2 = this.f20502U;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.f20493L.postScale(1.0f / f9, 1.0f / f10);
            this.f20494M.eraseColor(0);
            this.f20495N.setMatrix(AbstractC1287z.f5120a);
            this.f20495N.scale(f9, f10);
            c0475c.mo2278d(this.f20495N, this.f20493L, this.f20485D, null);
            this.f20503V.invert(this.f20505X);
            this.f20505X.mapRect(this.f20501T, this.f20502U);
            m23070w(this.f20501T, this.f20500S);
        }
        this.f20499R.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.f20494M, this.f20499R, this.f20500S, this.f20498Q);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m23063n(C4414o c4414o) {
        Drawable.Callback callback = c4414o.getCallback();
        if (callback != null) {
            callback.invalidateDrawable(c4414o);
        }
    }

    /* JADX INFO: renamed from: n0 */
    private void m23064n0(RectF rectF, float f9, float f10) {
        rectF.set(rectF.left * f9, rectF.top * f10, rectF.right * f9, rectF.bottom * f10);
    }

    /* JADX INFO: renamed from: s */
    private void m23067s() {
        C7698i c7698i = this.f20514n;
        if (c7698i == null) {
            return;
        }
        C0475c c0475c = new C0475c(this, AbstractC0923v.m4038b(c7698i), c7698i.m35390k(), c7698i);
        this.f20484C = c0475c;
        if (this.f20487F) {
            c0475c.mo2274L(true);
        }
        this.f20484C.m2286R(this.f20483B);
    }

    /* JADX INFO: renamed from: u */
    private void m23068u() {
        C7698i c7698i = this.f20514n;
        if (c7698i == null) {
            return;
        }
        this.f20492K = this.f20491J.m35368f(Build.VERSION.SDK_INT, c7698i.m35396q(), c7698i.m35392m());
    }

    /* JADX INFO: renamed from: v */
    private void m23069v(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: w */
    private void m23070w(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    /* JADX INFO: renamed from: x */
    private void m23071x(Canvas canvas) {
        C0475c c0475c = this.f20484C;
        C7698i c7698i = this.f20514n;
        if (c0475c == null || c7698i == null) {
            return;
        }
        this.f20493L.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            float fWidth = bounds.width() / c7698i.m35381b().width();
            float fHeight = bounds.height() / c7698i.m35381b().height();
            this.f20493L.preTranslate(bounds.left, bounds.top);
            this.f20493L.preScale(fWidth, fHeight);
        }
        c0475c.mo2278d(canvas, this.f20493L, this.f20485D, null);
    }

    /* JADX INFO: renamed from: A0 */
    public void m23072A0(String str) {
        this.f20522v = str;
    }

    /* JADX INFO: renamed from: B0 */
    public void m23073B0(boolean z8) {
        this.f20482A = z8;
    }

    /* JADX INFO: renamed from: C */
    public EnumC7690a m23074C() {
        EnumC7690a enumC7690a = this.f20507Z;
        return enumC7690a != null ? enumC7690a : AbstractC7694e.m35373d();
    }

    /* JADX INFO: renamed from: C0 */
    public void m23075C0(final int i8) {
        if (this.f20514n == null) {
            this.f20520t.add(new a() { // from class: com.airbnb.lottie.c
                @Override // com.airbnb.lottie.C4414o.a
                /* JADX INFO: renamed from: a */
                public final void mo23039a(C7698i c7698i) {
                    this.f20454a.m23075C0(i8);
                }
            });
        } else {
            this.f20515o.m5475G(i8 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: D */
    public boolean m23076D() {
        return m23074C() == EnumC7690a.ENABLED;
    }

    /* JADX INFO: renamed from: D0 */
    public void m23077D0(final String str) {
        C7698i c7698i = this.f20514n;
        if (c7698i == null) {
            this.f20520t.add(new a() { // from class: com.airbnb.lottie.i
                @Override // com.airbnb.lottie.C4414o.a
                /* JADX INFO: renamed from: a */
                public final void mo23039a(C7698i c7698i2) {
                    this.f20468a.m23077D0(str);
                }
            });
            return;
        }
        C0257h c0257hM35391l = c7698i.m35391l(str);
        if (c0257hM35391l != null) {
            m23075C0((int) (c0257hM35391l.f1011b + c0257hM35391l.f1012c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    /* JADX INFO: renamed from: E */
    public Bitmap m23078E(String str) {
        C0180b c0180bM23044L = m23044L();
        if (c0180bM23044L != null) {
            return c0180bM23044L.m664a(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: E0 */
    public void m23079E0(final float f9) {
        C7698i c7698i = this.f20514n;
        if (c7698i == null) {
            this.f20520t.add(new a() { // from class: com.airbnb.lottie.f
                @Override // com.airbnb.lottie.C4414o.a
                /* JADX INFO: renamed from: a */
                public final void mo23039a(C7698i c7698i2) {
                    this.f20462a.m23079E0(f9);
                }
            });
        } else {
            this.f20515o.m5475G(AbstractC1273l.m5499i(c7698i.m35395p(), this.f20514n.m35385f(), f9));
        }
    }

    /* JADX INFO: renamed from: F */
    public boolean m23080F() {
        return this.f20490I;
    }

    /* JADX INFO: renamed from: F0 */
    public void m23081F0(final int i8, final int i9) {
        if (this.f20514n == null) {
            this.f20520t.add(new a() { // from class: com.airbnb.lottie.g
                @Override // com.airbnb.lottie.C4414o.a
                /* JADX INFO: renamed from: a */
                public final void mo23039a(C7698i c7698i) {
                    this.f20464a.m23081F0(i8, i9);
                }
            });
        } else {
            this.f20515o.m5476H(i8, i9 + 0.99f);
        }
    }

    /* JADX INFO: renamed from: G */
    public boolean m23082G() {
        return this.f20483B;
    }

    /* JADX INFO: renamed from: G0 */
    public void m23083G0(final String str) {
        C7698i c7698i = this.f20514n;
        if (c7698i == null) {
            this.f20520t.add(new a() { // from class: com.airbnb.lottie.b
                @Override // com.airbnb.lottie.C4414o.a
                /* JADX INFO: renamed from: a */
                public final void mo23039a(C7698i c7698i2) {
                    this.f20452a.m23083G0(str);
                }
            });
            return;
        }
        C0257h c0257hM35391l = c7698i.m35391l(str);
        if (c0257hM35391l != null) {
            int i8 = (int) c0257hM35391l.f1011b;
            m23081F0(i8, ((int) c0257hM35391l.f1012c) + i8);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    /* JADX INFO: renamed from: H */
    public C7698i m23084H() {
        return this.f20514n;
    }

    /* JADX INFO: renamed from: H0 */
    public void m23085H0(final int i8) {
        if (this.f20514n == null) {
            this.f20520t.add(new a() { // from class: com.airbnb.lottie.d
                @Override // com.airbnb.lottie.C4414o.a
                /* JADX INFO: renamed from: a */
                public final void mo23039a(C7698i c7698i) {
                    this.f20456a.m23085H0(i8);
                }
            });
        } else {
            this.f20515o.m5477I(i8);
        }
    }

    /* JADX INFO: renamed from: I0 */
    public void m23086I0(final String str) {
        C7698i c7698i = this.f20514n;
        if (c7698i == null) {
            this.f20520t.add(new a() { // from class: com.airbnb.lottie.j
                @Override // com.airbnb.lottie.C4414o.a
                /* JADX INFO: renamed from: a */
                public final void mo23039a(C7698i c7698i2) {
                    this.f20470a.m23086I0(str);
                }
            });
            return;
        }
        C0257h c0257hM35391l = c7698i.m35391l(str);
        if (c0257hM35391l != null) {
            m23085H0((int) c0257hM35391l.f1011b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    /* JADX INFO: renamed from: J0 */
    public void m23087J0(final float f9) {
        C7698i c7698i = this.f20514n;
        if (c7698i == null) {
            this.f20520t.add(new a() { // from class: com.airbnb.lottie.l
                @Override // com.airbnb.lottie.C4414o.a
                /* JADX INFO: renamed from: a */
                public final void mo23039a(C7698i c7698i2) {
                    this.f20473a.m23087J0(f9);
                }
            });
        } else {
            m23085H0((int) AbstractC1273l.m5499i(c7698i.m35395p(), this.f20514n.m35385f(), f9));
        }
    }

    /* JADX INFO: renamed from: K */
    public int m23088K() {
        return (int) this.f20515o.m5483p();
    }

    /* JADX INFO: renamed from: K0 */
    public void m23089K0(boolean z8) {
        if (this.f20487F == z8) {
            return;
        }
        this.f20487F = z8;
        C0475c c0475c = this.f20484C;
        if (c0475c != null) {
            c0475c.mo2274L(z8);
        }
    }

    /* JADX INFO: renamed from: L0 */
    public void m23090L0(boolean z8) {
        this.f20486E = z8;
        C7698i c7698i = this.f20514n;
        if (c7698i != null) {
            c7698i.m35401v(z8);
        }
    }

    /* JADX INFO: renamed from: M */
    public String m23091M() {
        return this.f20522v;
    }

    /* JADX INFO: renamed from: M0 */
    public void m23092M0(final float f9) {
        if (this.f20514n == null) {
            this.f20520t.add(new a() { // from class: com.airbnb.lottie.m
                @Override // com.airbnb.lottie.C4414o.a
                /* JADX INFO: renamed from: a */
                public final void mo23039a(C7698i c7698i) {
                    this.f20475a.m23092M0(f9);
                }
            });
            return;
        }
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35371b("Drawable#setProgress");
        }
        this.f20515o.m5474F(this.f20514n.m35387h(f9));
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35372c("Drawable#setProgress");
        }
    }

    /* JADX INFO: renamed from: N */
    public C7711v m23093N(String str) {
        C7698i c7698i = this.f20514n;
        if (c7698i == null) {
            return null;
        }
        return (C7711v) c7698i.m35389j().get(str);
    }

    /* JADX INFO: renamed from: N0 */
    public void m23094N0(EnumC7687E enumC7687E) {
        this.f20491J = enumC7687E;
        m23068u();
    }

    /* JADX INFO: renamed from: O */
    public boolean m23095O() {
        return this.f20482A;
    }

    /* JADX INFO: renamed from: O0 */
    public void m23096O0(int i8) {
        this.f20515o.setRepeatCount(i8);
    }

    /* JADX INFO: renamed from: P */
    public C0257h m23097P() {
        Iterator it = f20480h0.iterator();
        C0257h c0257hM35391l = null;
        while (it.hasNext()) {
            c0257hM35391l = this.f20514n.m35391l((String) it.next());
            if (c0257hM35391l != null) {
                break;
            }
        }
        return c0257hM35391l;
    }

    /* JADX INFO: renamed from: P0 */
    public void m23098P0(int i8) {
        this.f20515o.setRepeatMode(i8);
    }

    /* JADX INFO: renamed from: Q */
    public float m23099Q() {
        return this.f20515o.m5484s();
    }

    /* JADX INFO: renamed from: Q0 */
    public void m23100Q0(boolean z8) {
        this.f20518r = z8;
    }

    /* JADX INFO: renamed from: R */
    public float m23101R() {
        return this.f20515o.m5485t();
    }

    /* JADX INFO: renamed from: R0 */
    public void m23102R0(float f9) {
        this.f20515o.m5478J(f9);
    }

    /* JADX INFO: renamed from: S */
    public C7684B m23103S() {
        C7698i c7698i = this.f20514n;
        if (c7698i != null) {
            return c7698i.m35393n();
        }
        return null;
    }

    /* JADX INFO: renamed from: T */
    public float m23105T() {
        return this.f20515o.m5482o();
    }

    /* JADX INFO: renamed from: T0 */
    public void m23106T0(boolean z8) {
        this.f20515o.m5479K(z8);
    }

    /* JADX INFO: renamed from: U */
    public EnumC7687E m23107U() {
        return this.f20492K ? EnumC7687E.SOFTWARE : EnumC7687E.HARDWARE;
    }

    /* JADX INFO: renamed from: V */
    public int m23108V() {
        return this.f20515o.getRepeatCount();
    }

    /* JADX INFO: renamed from: V0 */
    public boolean m23109V0() {
        return this.f20524x == null && this.f20514n.m35382c().m33887j() > 0;
    }

    /* JADX INFO: renamed from: W */
    public int m23110W() {
        return this.f20515o.getRepeatMode();
    }

    /* JADX INFO: renamed from: X */
    public float m23111X() {
        return this.f20515o.m5486u();
    }

    /* JADX INFO: renamed from: Y */
    public AbstractC7689G m23112Y() {
        return null;
    }

    /* JADX INFO: renamed from: Z */
    public Typeface m23113Z(C0252c c0252c) {
        Map map = this.f20524x;
        if (map != null) {
            String strM1071a = c0252c.m1071a();
            if (map.containsKey(strM1071a)) {
                return (Typeface) map.get(strM1071a);
            }
            String strM1072b = c0252c.m1072b();
            if (map.containsKey(strM1072b)) {
                return (Typeface) map.get(strM1072b);
            }
            String str = c0252c.m1071a() + "-" + c0252c.m1073c();
            if (map.containsKey(str)) {
                return (Typeface) map.get(str);
            }
        }
        C0179a c0179aM23043J = m23043J();
        if (c0179aM23043J != null) {
            return c0179aM23043J.m660b(c0252c);
        }
        return null;
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m23114b0() {
        ChoreographerFrameCallbackC1271j choreographerFrameCallbackC1271j = this.f20515o;
        if (choreographerFrameCallbackC1271j == null) {
            return false;
        }
        return choreographerFrameCallbackC1271j.isRunning();
    }

    /* JADX INFO: renamed from: c0 */
    boolean m23115c0() {
        if (isVisible()) {
            return this.f20515o.isRunning();
        }
        b bVar = this.f20519s;
        return bVar == b.PLAY || bVar == b.RESUME;
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m23116d0() {
        return this.f20488G;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float fM2285Q;
        float fM5482o;
        C0475c c0475c = this.f20484C;
        if (c0475c == null) {
            return;
        }
        boolean zM23076D = m23076D();
        if (zM23076D) {
            try {
                this.f20509b0.acquire();
            } catch (InterruptedException unused) {
                if (!zM23076D) {
                    return;
                } else {
                    if ((fM2285Q > fM5482o ? 1 : (fM2285Q == fM5482o ? 0 : -1)) == 0) {
                        return;
                    }
                }
            } finally {
                if (AbstractC7694e.m35377h()) {
                    AbstractC7694e.m35372c("Drawable#draw");
                }
                if (zM23076D) {
                    this.f20509b0.release();
                    if (c0475c.m2285Q() != this.f20515o.m5482o()) {
                        f20481i0.execute(this.f20512e0);
                    }
                }
            }
        }
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35371b("Drawable#draw");
        }
        if (zM23076D && m23045U0()) {
            m23092M0(this.f20515o.m5482o());
        }
        if (this.f20518r) {
            try {
                if (this.f20492K) {
                    m23060k0(canvas, c0475c);
                } else {
                    m23071x(canvas);
                }
            } catch (Throwable th) {
                AbstractC1268g.m5460b("Lottie crashed in draw!", th);
            }
        } else if (this.f20492K) {
            m23060k0(canvas, c0475c);
        } else {
            m23071x(canvas);
        }
        this.f20506Y = false;
    }

    /* JADX INFO: renamed from: e0 */
    public boolean m23117e0() {
        return this.f20489H;
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m23118f0(EnumC7710u enumC7710u) {
        return this.f20526z.m23142b(enumC7710u);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f20485D;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        C7698i c7698i = this.f20514n;
        if (c7698i == null) {
            return -1;
        }
        return c7698i.m35381b().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        C7698i c7698i = this.f20514n;
        if (c7698i == null) {
            return -1;
        }
        return c7698i.m35381b().width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    /* JADX INFO: renamed from: i0 */
    public void m23119i0() {
        this.f20520t.clear();
        this.f20515o.m5487x();
        if (isVisible()) {
            return;
        }
        this.f20519s = b.NONE;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable.Callback callback;
        if (this.f20506Y) {
            return;
        }
        this.f20506Y = true;
        if ((!f20479g0 || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return m23114b0();
    }

    /* JADX INFO: renamed from: j0 */
    public void m23120j0() {
        if (this.f20484C == null) {
            this.f20520t.add(new a() { // from class: com.airbnb.lottie.k
                @Override // com.airbnb.lottie.C4414o.a
                /* JADX INFO: renamed from: a */
                public final void mo23039a(C7698i c7698i) {
                    this.f20472a.m23120j0();
                }
            });
            return;
        }
        m23068u();
        if (m23127r(m23042I()) || m23108V() == 0) {
            if (isVisible()) {
                this.f20515o.m5488y();
                this.f20519s = b.NONE;
            } else {
                this.f20519s = b.PLAY;
            }
        }
        if (m23127r(m23042I())) {
            return;
        }
        C0257h c0257hM23097P = m23097P();
        if (c0257hM23097P != null) {
            m23135x0((int) c0257hM23097P.f1011b);
        } else {
            m23135x0((int) (m23111X() < 0.0f ? m23101R() : m23099Q()));
        }
        this.f20515o.m5481l();
        if (isVisible()) {
            return;
        }
        this.f20519s = b.NONE;
    }

    /* JADX INFO: renamed from: l0 */
    public List m23121l0(C0254e c0254e) {
        if (this.f20484C == null) {
            AbstractC1268g.m5461c("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        this.f20484C.mo1088e(c0254e, 0, arrayList, new C0254e(new String[0]));
        return arrayList;
    }

    /* JADX INFO: renamed from: m0 */
    public void m23122m0() {
        if (this.f20484C == null) {
            this.f20520t.add(new a() { // from class: com.airbnb.lottie.h
                @Override // com.airbnb.lottie.C4414o.a
                /* JADX INFO: renamed from: a */
                public final void mo23039a(C7698i c7698i) {
                    this.f20467a.m23122m0();
                }
            });
            return;
        }
        m23068u();
        if (m23127r(m23042I()) || m23108V() == 0) {
            if (isVisible()) {
                this.f20515o.m5471C();
                this.f20519s = b.NONE;
            } else {
                this.f20519s = b.RESUME;
            }
        }
        if (m23127r(m23042I())) {
            return;
        }
        m23135x0((int) (m23111X() < 0.0f ? m23101R() : m23099Q()));
        this.f20515o.m5481l();
        if (isVisible()) {
            return;
        }
        this.f20519s = b.NONE;
    }

    /* JADX INFO: renamed from: o0 */
    public void m23123o0(boolean z8) {
        this.f20488G = z8;
    }

    /* JADX INFO: renamed from: p0 */
    public void m23124p0(boolean z8) {
        this.f20489H = z8;
    }

    /* JADX INFO: renamed from: q */
    public void m23125q(final C0254e c0254e, final Object obj, final C1389c c1389c) {
        C0475c c0475c = this.f20484C;
        if (c0475c == null) {
            this.f20520t.add(new a() { // from class: com.airbnb.lottie.e
                @Override // com.airbnb.lottie.C4414o.a
                /* JADX INFO: renamed from: a */
                public final void mo23039a(C7698i c7698i) {
                    this.f20458a.m23125q(c0254e, obj, c1389c);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (c0254e == C0254e.f1005c) {
            c0475c.mo1089j(obj, c1389c);
        } else if (c0254e.m1083d() != null) {
            c0254e.m1083d().mo1089j(obj, c1389c);
        } else {
            List listM23121l0 = m23121l0(c0254e);
            for (int i8 = 0; i8 < listM23121l0.size(); i8++) {
                ((C0254e) listM23121l0.get(i8)).m1083d().mo1089j(obj, c1389c);
            }
            zIsEmpty = true ^ listM23121l0.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == InterfaceC7714y.f33099H) {
                m23092M0(m23105T());
            }
        }
    }

    /* JADX INFO: renamed from: q0 */
    public void m23126q0(EnumC7690a enumC7690a) {
        this.f20507Z = enumC7690a;
    }

    /* JADX INFO: renamed from: r */
    public boolean m23127r(Context context) {
        if (this.f20517q) {
            return true;
        }
        return this.f20516p && AbstractC7694e.m35375f().mo69a(context) == EnumC0016a.STANDARD_MOTION;
    }

    /* JADX INFO: renamed from: r0 */
    public void m23128r0(boolean z8) {
        if (z8 != this.f20490I) {
            this.f20490I = z8;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: s0 */
    public void m23129s0(boolean z8) {
        if (z8 != this.f20483B) {
            this.f20483B = z8;
            C0475c c0475c = this.f20484C;
            if (c0475c != null) {
                c0475c.m2286R(z8);
            }
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j8) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        this.f20485D = i8;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        AbstractC1268g.m5461c("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z8, boolean z9) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z8, z9);
        if (z8) {
            b bVar = this.f20519s;
            if (bVar == b.PLAY) {
                m23120j0();
                return visible;
            }
            if (bVar == b.RESUME) {
                m23122m0();
                return visible;
            }
        } else {
            if (this.f20515o.isRunning()) {
                m23119i0();
                this.f20519s = b.RESUME;
                return visible;
            }
            if (zIsVisible) {
                this.f20519s = b.NONE;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        m23120j0();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        m23138z();
    }

    /* JADX INFO: renamed from: t */
    public void m23130t() {
        if (this.f20515o.isRunning()) {
            this.f20515o.cancel();
            if (!isVisible()) {
                this.f20519s = b.NONE;
            }
        }
        this.f20514n = null;
        this.f20484C = null;
        this.f20521u = null;
        this.f20513f0 = -3.4028235E38f;
        this.f20515o.m5480j();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m23131t0(C7698i c7698i) {
        if (this.f20514n == c7698i) {
            return false;
        }
        this.f20506Y = true;
        m23130t();
        this.f20514n = c7698i;
        m23067s();
        this.f20515o.m5473E(c7698i);
        m23092M0(this.f20515o.getAnimatedFraction());
        Iterator it = new ArrayList(this.f20520t).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar != null) {
                aVar.mo23039a(c7698i);
            }
            it.remove();
        }
        this.f20520t.clear();
        c7698i.m35401v(this.f20486E);
        m23068u();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    /* JADX INFO: renamed from: u0 */
    public void m23132u0(String str) {
        this.f20525y = str;
        C0179a c0179aM23043J = m23043J();
        if (c0179aM23043J != null) {
            c0179aM23043J.m661c(str);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    /* JADX INFO: renamed from: v0 */
    public void m23133v0(AbstractC7691b abstractC7691b) {
        C0179a c0179a = this.f20523w;
        if (c0179a != null) {
            c0179a.m662d(abstractC7691b);
        }
    }

    /* JADX INFO: renamed from: w0 */
    public void m23134w0(Map map) {
        if (map == this.f20524x) {
            return;
        }
        this.f20524x = map;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: x0 */
    public void m23135x0(final int i8) {
        if (this.f20514n == null) {
            this.f20520t.add(new a() { // from class: com.airbnb.lottie.n
                @Override // com.airbnb.lottie.C4414o.a
                /* JADX INFO: renamed from: a */
                public final void mo23039a(C7698i c7698i) {
                    this.f20477a.m23135x0(i8);
                }
            });
        } else {
            this.f20515o.m5474F(i8);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m23136y(EnumC7710u enumC7710u, boolean z8) {
        boolean zM23141a = this.f20526z.m23141a(enumC7710u, z8);
        if (this.f20514n == null || !zM23141a) {
            return;
        }
        m23067s();
    }

    /* JADX INFO: renamed from: y0 */
    public void m23137y0(boolean z8) {
        this.f20517q = z8;
    }

    /* JADX INFO: renamed from: z */
    public void m23138z() {
        this.f20520t.clear();
        this.f20515o.m5481l();
        if (isVisible()) {
            return;
        }
        this.f20519s = b.NONE;
    }

    /* JADX INFO: renamed from: z0 */
    public void m23139z0(InterfaceC7692c interfaceC7692c) {
        C0180b c0180b = this.f20521u;
        if (c0180b != null) {
            c0180b.m666d(interfaceC7692c);
        }
    }

    /* JADX INFO: renamed from: S0 */
    public void m23104S0(AbstractC7689G abstractC7689G) {
    }
}
