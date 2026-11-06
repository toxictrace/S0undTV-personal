package androidx.leanback.app;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.FragmentManager;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import java.lang.ref.WeakReference;
import p027D.AbstractC0274b;
import p063H.AbstractC0746a;
import p345l0.C6564a;
import p354m0.AbstractC6594e;
import p354m0.AbstractC6596g;

/* JADX INFO: renamed from: androidx.leanback.app.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3613b {

    /* JADX INFO: renamed from: v */
    private static final String f15925v = "androidx.leanback.app.b";

    /* JADX INFO: renamed from: a */
    Activity f15926a;

    /* JADX INFO: renamed from: b */
    Handler f15927b;

    /* JADX INFO: renamed from: c */
    private View f15928c;

    /* JADX INFO: renamed from: d */
    private c f15929d;

    /* JADX INFO: renamed from: e */
    private int f15930e;

    /* JADX INFO: renamed from: f */
    private FragmentC3612a f15931f;

    /* JADX INFO: renamed from: g */
    private boolean f15932g = true;

    /* JADX INFO: renamed from: h */
    private int f15933h;

    /* JADX INFO: renamed from: i */
    private int f15934i;

    /* JADX INFO: renamed from: j */
    int f15935j;

    /* JADX INFO: renamed from: k */
    Drawable f15936k;

    /* JADX INFO: renamed from: l */
    boolean f15937l;

    /* JADX INFO: renamed from: m */
    private long f15938m;

    /* JADX INFO: renamed from: n */
    final ValueAnimator f15939n;

    /* JADX INFO: renamed from: o */
    h f15940o;

    /* JADX INFO: renamed from: p */
    int f15941p;

    /* JADX INFO: renamed from: q */
    int f15942q;

    /* JADX INFO: renamed from: r */
    e f15943r;

    /* JADX INFO: renamed from: s */
    private boolean f15944s;

    /* JADX INFO: renamed from: t */
    private final Animator.AnimatorListener f15945t;

    /* JADX INFO: renamed from: u */
    private final ValueAnimator.AnimatorUpdateListener f15946u;

    /* JADX INFO: renamed from: androidx.leanback.app.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            C3613b c3613b = C3613b.this;
            int i8 = c3613b.f15941p;
            if (i8 != -1) {
                c3613b.f15940o.m17578c(i8, iIntValue);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.b$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c {

        /* JADX INFO: renamed from: f */
        private static c f15951f = new c();

        /* JADX INFO: renamed from: a */
        private int f15952a;

        /* JADX INFO: renamed from: b */
        private Drawable f15953b;

        /* JADX INFO: renamed from: c */
        private int f15954c;

        /* JADX INFO: renamed from: d */
        private int f15955d;

        /* JADX INFO: renamed from: e */
        private WeakReference f15956e;

        private c() {
            m17564e();
        }

        /* JADX INFO: renamed from: c */
        public static c m17563c() {
            c cVar = f15951f;
            cVar.f15954c++;
            return cVar;
        }

        /* JADX INFO: renamed from: e */
        private void m17564e() {
            this.f15952a = 0;
            this.f15953b = null;
        }

        /* JADX INFO: renamed from: a */
        public int m17565a() {
            return this.f15952a;
        }

        /* JADX INFO: renamed from: b */
        public Drawable m17566b() {
            return this.f15953b;
        }

        /* JADX INFO: renamed from: d */
        public Drawable m17567d(Context context, int i8) {
            Drawable.ConstantState constantState;
            WeakReference weakReference = this.f15956e;
            Drawable drawableNewDrawable = (weakReference == null || this.f15955d != i8 || (constantState = (Drawable.ConstantState) weakReference.get()) == null) ? null : constantState.newDrawable();
            if (drawableNewDrawable != null) {
                return drawableNewDrawable;
            }
            Drawable drawableM1182e = AbstractC0274b.m1182e(context, i8);
            this.f15956e = new WeakReference(drawableM1182e.getConstantState());
            this.f15955d = i8;
            return drawableM1182e;
        }

        /* JADX INFO: renamed from: f */
        public void m17568f(int i8) {
            this.f15952a = i8;
            this.f15953b = null;
        }

        /* JADX INFO: renamed from: g */
        public void m17569g(Drawable drawable) {
            this.f15953b = drawable;
        }

        /* JADX INFO: renamed from: h */
        public void m17570h() {
            int i8 = this.f15954c;
            if (i8 <= 0) {
                throw new IllegalStateException("Can't unref, count " + this.f15954c);
            }
            int i9 = i8 - 1;
            this.f15954c = i9;
            if (i9 == 0) {
                m17564e();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.b$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class d extends Drawable {

        /* JADX INFO: renamed from: a */
        a f15957a;

        /* JADX INFO: renamed from: b */
        boolean f15958b;

        d(Resources resources, Bitmap bitmap) {
            this(resources, bitmap, null);
        }

        /* JADX INFO: renamed from: a */
        Bitmap m17571a() {
            return this.f15957a.f15959a;
        }

        @Override // android.graphics.drawable.Drawable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public a getConstantState() {
            return this.f15957a;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            a aVar = this.f15957a;
            if (aVar.f15959a == null) {
                return;
            }
            if (aVar.f15961c.getAlpha() < 255 && this.f15957a.f15961c.getColorFilter() != null) {
                throw new IllegalStateException("Can't draw with translucent alpha and color filter");
            }
            a aVar2 = this.f15957a;
            canvas.drawBitmap(aVar2.f15959a, aVar2.f15960b, aVar2.f15961c);
        }

        @Override // android.graphics.drawable.Drawable
        public ColorFilter getColorFilter() {
            return this.f15957a.f15961c.getColorFilter();
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public Drawable mutate() {
            if (!this.f15958b) {
                this.f15958b = true;
                this.f15957a = new a(this.f15957a);
            }
            return this;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i8) {
            mutate();
            if (this.f15957a.f15961c.getAlpha() != i8) {
                this.f15957a.f15961c.setAlpha(i8);
                invalidateSelf();
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            mutate();
            this.f15957a.f15961c.setColorFilter(colorFilter);
            invalidateSelf();
        }

        d(Resources resources, Bitmap bitmap, Matrix matrix) {
            this.f15957a = new a(bitmap, matrix);
        }

        d(a aVar) {
            this.f15957a = aVar;
        }

        /* JADX INFO: renamed from: androidx.leanback.app.b$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class a extends Drawable.ConstantState {

            /* JADX INFO: renamed from: a */
            final Bitmap f15959a;

            /* JADX INFO: renamed from: b */
            final Matrix f15960b;

            /* JADX INFO: renamed from: c */
            final Paint f15961c;

            a(Bitmap bitmap, Matrix matrix) {
                Paint paint = new Paint();
                this.f15961c = paint;
                this.f15959a = bitmap;
                this.f15960b = matrix == null ? new Matrix() : matrix;
                paint.setFilterBitmap(true);
            }

            @Override // android.graphics.drawable.Drawable.ConstantState
            public int getChangingConfigurations() {
                return 0;
            }

            @Override // android.graphics.drawable.Drawable.ConstantState
            public Drawable newDrawable() {
                return new d(this);
            }

            a(a aVar) {
                Paint paint = new Paint();
                this.f15961c = paint;
                this.f15959a = aVar.f15959a;
                this.f15960b = aVar.f15960b != null ? new Matrix(aVar.f15960b) : new Matrix();
                if (aVar.f15961c.getAlpha() != 255) {
                    paint.setAlpha(aVar.f15961c.getAlpha());
                }
                if (aVar.f15961c.getColorFilter() != null) {
                    paint.setColorFilter(aVar.f15961c.getColorFilter());
                }
                paint.setFilterBitmap(true);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.b$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final class e implements Runnable {

        /* JADX INFO: renamed from: n */
        final Drawable f15962n;

        e(Drawable drawable) {
            this.f15962n = drawable;
        }

        /* JADX INFO: renamed from: b */
        private void m17573b() {
            C3613b c3613b = C3613b.this;
            if (c3613b.f15940o == null) {
                return;
            }
            f fVarM17551h = c3613b.m17551h();
            if (fVarM17551h != null) {
                if (C3613b.this.m17559t(this.f15962n, fVarM17551h.m17575a())) {
                    return;
                }
                C3613b c3613b2 = C3613b.this;
                c3613b2.f15940o.m17576a(AbstractC6596g.f29111d, c3613b2.f15926a);
                C3613b.this.f15940o.m17579d(AbstractC6596g.f29113e, fVarM17551h.m17575a());
            }
            m17574a();
        }

        /* JADX INFO: renamed from: a */
        void m17574a() {
            Drawable drawable;
            C3613b c3613b = C3613b.this;
            if (c3613b.f15937l) {
                if (c3613b.m17551h() == null && (drawable = this.f15962n) != null) {
                    C3613b.this.f15940o.m17579d(AbstractC6596g.f29111d, drawable);
                    C3613b c3613b2 = C3613b.this;
                    c3613b2.f15940o.m17578c(c3613b2.f15941p, 0);
                }
                C3613b.this.f15939n.setDuration(500L);
                C3613b.this.f15939n.start();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            m17573b();
            C3613b.this.f15943r = null;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.b$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class g extends d {
        g(Resources resources) {
            super(resources, null);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.b$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class h extends LayerDrawable {

        /* JADX INFO: renamed from: n */
        f[] f15966n;

        /* JADX INFO: renamed from: o */
        int f15967o;

        /* JADX INFO: renamed from: p */
        boolean f15968p;

        /* JADX INFO: renamed from: q */
        WeakReference f15969q;

        h(C3613b c3613b, Drawable[] drawableArr) {
            super(drawableArr);
            this.f15967o = 255;
            this.f15969q = new WeakReference(c3613b);
            int length = drawableArr.length;
            this.f15966n = new f[length];
            for (int i8 = 0; i8 < length; i8++) {
                this.f15966n[i8] = new f(drawableArr[i8]);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m17576a(int i8, Context context) {
            for (int i9 = 0; i9 < getNumberOfLayers(); i9++) {
                if (getId(i9) == i8) {
                    this.f15966n[i9] = null;
                    if (getDrawable(i9) instanceof g) {
                        return;
                    }
                    super.setDrawableByLayerId(i8, C3613b.m17537c(context));
                    return;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public int m17577b(int i8) {
            for (int i9 = 0; i9 < getNumberOfLayers(); i9++) {
                if (getId(i9) == i8) {
                    return i9;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: c */
        void m17578c(int i8, int i9) {
            f fVar = this.f15966n[i8];
            if (fVar != null) {
                fVar.f15964a = i9;
                invalidateSelf();
            }
        }

        /* JADX INFO: renamed from: d */
        public f m17579d(int i8, Drawable drawable) {
            super.setDrawableByLayerId(i8, drawable);
            for (int i9 = 0; i9 < getNumberOfLayers(); i9++) {
                if (getId(i9) == i8) {
                    this.f15966n[i9] = new f(drawable);
                    invalidateSelf();
                    return this.f15966n[i9];
                }
            }
            return null;
        }

        @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Drawable drawableM17575a;
            int i8;
            int i9;
            int i10 = 0;
            while (true) {
                f[] fVarArr = this.f15966n;
                if (i10 >= fVarArr.length) {
                    return;
                }
                f fVar = fVarArr[i10];
                if (fVar != null && (drawableM17575a = fVar.m17575a()) != null) {
                    int iM3512d = AbstractC0746a.m3512d(drawableM17575a);
                    int i11 = this.f15967o;
                    if (i11 < 255) {
                        i9 = i11 * iM3512d;
                        i8 = 1;
                    } else {
                        i8 = 0;
                        i9 = iM3512d;
                    }
                    int i12 = this.f15966n[i10].f15964a;
                    if (i12 < 255) {
                        i9 *= i12;
                        i8++;
                    }
                    if (i8 == 0) {
                        drawableM17575a.draw(canvas);
                    } else {
                        if (i8 == 1) {
                            i9 /= 255;
                        } else if (i8 == 2) {
                            i9 /= 65025;
                        }
                        try {
                            this.f15968p = true;
                            drawableM17575a.setAlpha(i9);
                            drawableM17575a.draw(canvas);
                            drawableM17575a.setAlpha(iM3512d);
                            this.f15968p = false;
                        } catch (Throwable th) {
                            this.f15968p = false;
                            throw th;
                        }
                    }
                }
                i10++;
            }
        }

        @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
        public int getAlpha() {
            return this.f15967o;
        }

        @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            if (this.f15968p) {
                return;
            }
            super.invalidateDrawable(drawable);
        }

        @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
        public Drawable mutate() {
            Drawable drawableMutate = super.mutate();
            int numberOfLayers = getNumberOfLayers();
            for (int i8 = 0; i8 < numberOfLayers; i8++) {
                f[] fVarArr = this.f15966n;
                f fVar = fVarArr[i8];
                if (fVar != null) {
                    fVarArr[i8] = new f(fVar, getDrawable(i8));
                }
            }
            return drawableMutate;
        }

        @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
        public void setAlpha(int i8) {
            if (this.f15967o != i8) {
                this.f15967o = i8;
                invalidateSelf();
                C3613b c3613b = (C3613b) this.f15969q.get();
                if (c3613b != null) {
                    c3613b.m17557r();
                }
            }
        }

        @Override // android.graphics.drawable.LayerDrawable
        public boolean setDrawableByLayerId(int i8, Drawable drawable) {
            return m17579d(i8, drawable) != null;
        }
    }

    private C3613b(Activity activity) {
        a aVar = new a();
        this.f15945t = aVar;
        b bVar = new b();
        this.f15946u = bVar;
        this.f15926a = activity;
        this.f15929d = c.m17563c();
        this.f15933h = this.f15926a.getResources().getDisplayMetrics().heightPixels;
        this.f15934i = this.f15926a.getResources().getDisplayMetrics().widthPixels;
        this.f15927b = new Handler();
        C6564a c6564a = new C6564a();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 255);
        this.f15939n = valueAnimatorOfInt;
        valueAnimatorOfInt.addListener(aVar);
        valueAnimatorOfInt.addUpdateListener(bVar);
        valueAnimatorOfInt.setInterpolator(c6564a);
        TypedArray typedArrayObtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{R.attr.windowBackground});
        this.f15930e = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        m17538d(activity);
    }

    /* JADX INFO: renamed from: c */
    static Drawable m17537c(Context context) {
        return new g(context.getResources());
    }

    /* JADX INFO: renamed from: d */
    private void m17538d(Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        String str = f15925v;
        FragmentC3612a fragmentC3612a = (FragmentC3612a) fragmentManager.findFragmentByTag(str);
        if (fragmentC3612a == null) {
            fragmentC3612a = new FragmentC3612a();
            activity.getFragmentManager().beginTransaction().add(fragmentC3612a, str).commit();
        } else if (fragmentC3612a.m17535a() != null) {
            throw new IllegalStateException("Created duplicated BackgroundManager for same activity, please use getInstance() instead");
        }
        fragmentC3612a.m17536b(this);
        this.f15931f = fragmentC3612a;
    }

    /* JADX INFO: renamed from: i */
    public static C3613b m17539i(Activity activity) {
        C3613b c3613bM17535a;
        FragmentC3612a fragmentC3612a = (FragmentC3612a) activity.getFragmentManager().findFragmentByTag(f15925v);
        return (fragmentC3612a == null || (c3613bM17535a = fragmentC3612a.m17535a()) == null) ? new C3613b(activity) : c3613bM17535a;
    }

    /* JADX INFO: renamed from: j */
    private long m17540j() {
        return Math.max(0L, (this.f15938m + 500) - System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: k */
    private Drawable m17541k() {
        int i8 = this.f15930e;
        Drawable drawableM17567d = i8 != -1 ? this.f15929d.m17567d(this.f15926a, i8) : null;
        return drawableM17567d == null ? m17537c(this.f15926a) : drawableM17567d;
    }

    /* JADX INFO: renamed from: n */
    private void m17542n() {
        if (this.f15940o != null) {
            return;
        }
        h hVarM17548e = m17548e((LayerDrawable) AbstractC0274b.m1182e(this.f15926a, AbstractC6594e.f29055a).mutate());
        this.f15940o = hVarM17548e;
        this.f15941p = hVarM17548e.m17577b(AbstractC6596g.f29111d);
        this.f15942q = this.f15940o.m17577b(AbstractC6596g.f29113e);
        if (this.f15928c.getBackground() != null) {
            this.f15940o.setAlpha(this.f15928c.getBackground().getAlpha());
        }
        this.f15928c.setBackground(this.f15940o);
    }

    /* JADX INFO: renamed from: x */
    private void m17543x(Drawable drawable) {
        if (!this.f15937l) {
            throw new IllegalStateException("Must attach before setting background drawable");
        }
        e eVar = this.f15943r;
        if (eVar != null) {
            if (m17559t(drawable, eVar.f15962n)) {
                return;
            }
            this.f15927b.removeCallbacks(this.f15943r);
            this.f15943r = null;
        }
        this.f15943r = new e(drawable);
        this.f15944s = true;
        m17557r();
    }

    /* JADX INFO: renamed from: y */
    private void m17544y() {
        int iM17565a = this.f15929d.m17565a();
        Drawable drawableM17566b = this.f15929d.m17566b();
        this.f15935j = iM17565a;
        this.f15936k = drawableM17566b == null ? null : drawableM17566b.getConstantState().newDrawable().mutate();
        m17545z();
    }

    /* JADX INFO: renamed from: z */
    private void m17545z() {
        if (this.f15937l) {
            m17542n();
            Drawable drawable = this.f15936k;
            if (drawable == null) {
                this.f15940o.m17579d(AbstractC6596g.f29111d, m17550g());
            } else {
                this.f15940o.m17579d(AbstractC6596g.f29111d, drawable);
            }
            this.f15940o.m17576a(AbstractC6596g.f29113e, this.f15926a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17546a(Window window) {
        m17547b(window.getDecorView());
    }

    /* JADX INFO: renamed from: b */
    void m17547b(View view) {
        if (this.f15937l) {
            throw new IllegalStateException("Already attached to " + this.f15928c);
        }
        this.f15928c = view;
        this.f15937l = true;
        m17544y();
    }

    /* JADX INFO: renamed from: e */
    h m17548e(LayerDrawable layerDrawable) {
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i8 = 0; i8 < numberOfLayers; i8++) {
            drawableArr[i8] = layerDrawable.getDrawable(i8);
        }
        h hVar = new h(this, drawableArr);
        for (int i9 = 0; i9 < numberOfLayers; i9++) {
            hVar.setId(i9, layerDrawable.getId(i9));
        }
        return hVar;
    }

    /* JADX INFO: renamed from: f */
    void m17549f() {
        m17558s();
        this.f15928c = null;
        this.f15937l = false;
        c cVar = this.f15929d;
        if (cVar != null) {
            cVar.m17570h();
            this.f15929d = null;
        }
    }

    /* JADX INFO: renamed from: g */
    Drawable m17550g() {
        return this.f15935j != 0 ? new ColorDrawable(this.f15935j) : m17541k();
    }

    /* JADX INFO: renamed from: h */
    f m17551h() {
        h hVar = this.f15940o;
        if (hVar == null) {
            return null;
        }
        return hVar.f15966n[this.f15941p];
    }

    /* JADX INFO: renamed from: l */
    public boolean m17552l() {
        return this.f15937l;
    }

    /* JADX INFO: renamed from: m */
    public boolean m17553m() {
        return this.f15932g;
    }

    /* JADX INFO: renamed from: o */
    void m17554o() {
        m17545z();
    }

    /* JADX INFO: renamed from: p */
    void m17555p() {
        m17557r();
    }

    /* JADX INFO: renamed from: q */
    void m17556q() {
        if (m17553m()) {
            m17558s();
        }
    }

    /* JADX INFO: renamed from: r */
    void m17557r() {
        if (this.f15943r == null || !this.f15944s || this.f15939n.isStarted() || !this.f15931f.isResumed() || this.f15940o.getAlpha() < 255) {
            return;
        }
        long jM17540j = m17540j();
        this.f15938m = System.currentTimeMillis();
        this.f15927b.postDelayed(this.f15943r, jM17540j);
        this.f15944s = false;
    }

    /* JADX INFO: renamed from: s */
    public void m17558s() {
        e eVar = this.f15943r;
        if (eVar != null) {
            this.f15927b.removeCallbacks(eVar);
            this.f15943r = null;
        }
        if (this.f15939n.isStarted()) {
            this.f15939n.cancel();
        }
        h hVar = this.f15940o;
        if (hVar != null) {
            hVar.m17576a(AbstractC6596g.f29111d, this.f15926a);
            this.f15940o.m17576a(AbstractC6596g.f29113e, this.f15926a);
            this.f15940o = null;
        }
        this.f15936k = null;
    }

    /* JADX INFO: renamed from: t */
    boolean m17559t(Drawable drawable, Drawable drawable2) {
        if (drawable != null && drawable2 != null) {
            if (drawable == drawable2) {
                return true;
            }
            if ((drawable instanceof d) && (drawable2 instanceof d) && ((d) drawable).m17571a().sameAs(((d) drawable2).m17571a())) {
                return true;
            }
            if ((drawable instanceof ColorDrawable) && (drawable2 instanceof ColorDrawable) && ((ColorDrawable) drawable).getColor() == ((ColorDrawable) drawable2).getColor()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: u */
    public void m17560u(Bitmap bitmap) {
        Matrix matrix = null;
        if (bitmap == null) {
            m17562w(null);
            return;
        }
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return;
        }
        if (bitmap.getWidth() != this.f15934i || bitmap.getHeight() != this.f15933h) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i8 = this.f15933h;
            int i9 = width * i8;
            int i10 = this.f15934i;
            float f9 = i9 > i10 * height ? i8 / height : i10 / width;
            int iMax = Math.max(0, (width - Math.min((int) (i10 / f9), width)) / 2);
            Matrix matrix2 = new Matrix();
            matrix2.setScale(f9, f9);
            matrix2.preTranslate(-iMax, 0.0f);
            matrix = matrix2;
        }
        m17562w(new d(this.f15926a.getResources(), bitmap, matrix));
    }

    /* JADX INFO: renamed from: v */
    public void m17561v(int i8) {
        this.f15929d.m17568f(i8);
        this.f15935j = i8;
        this.f15936k = null;
        if (this.f15940o == null) {
            return;
        }
        m17543x(m17550g());
    }

    /* JADX INFO: renamed from: w */
    public void m17562w(Drawable drawable) {
        this.f15929d.m17569g(drawable);
        this.f15936k = drawable;
        if (this.f15940o == null) {
            return;
        }
        if (drawable == null) {
            m17543x(m17550g());
        } else {
            m17543x(drawable);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.b$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class f {

        /* JADX INFO: renamed from: a */
        int f15964a;

        /* JADX INFO: renamed from: b */
        final Drawable f15965b;

        public f(Drawable drawable) {
            this.f15964a = 255;
            this.f15965b = drawable;
        }

        /* JADX INFO: renamed from: a */
        public Drawable m17575a() {
            return this.f15965b;
        }

        public f(f fVar, Drawable drawable) {
            this.f15964a = 255;
            this.f15965b = drawable;
            this.f15964a = fVar.f15964a;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        final Runnable f15947a = new RunnableC8091a();

        /* JADX INFO: renamed from: androidx.leanback.app.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class RunnableC8091a implements Runnable {
            RunnableC8091a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C3613b.this.m17557r();
            }
        }

        a() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C3613b c3613b = C3613b.this;
            h hVar = c3613b.f15940o;
            if (hVar != null) {
                hVar.m17576a(AbstractC6596g.f29113e, c3613b.f15926a);
            }
            C3613b.this.f15927b.post(this.f15947a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
