package p430u3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Html;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.ComponentCallbacksC3594i;
import java.util.Arrays;

/* JADX INFO: renamed from: u3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7430a {

    /* JADX INFO: renamed from: a */
    private View f32241a;

    /* JADX INFO: renamed from: b */
    private final View f32242b;

    /* JADX INFO: renamed from: c */
    private final k f32243c;

    /* JADX INFO: renamed from: u3.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements NestedScrollView.InterfaceC3478d {
        a() {
        }

        @Override // androidx.core.widget.NestedScrollView.InterfaceC3478d
        /* JADX INFO: renamed from: a */
        public void mo15924a(NestedScrollView nestedScrollView, int i8, int i9, int i10, int i11) {
            C7430a.this.f32243c.setTranslationY(C7430a.this.f32243c.getTranslationY() - (i9 - i11));
        }
    }

    /* JADX INFO: renamed from: u3.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ ViewGroup f32245n;

        /* JADX INFO: renamed from: u3.a$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ Rect f32247n;

            a(Rect rect) {
                this.f32247n = rect;
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                C7430a.this.f32243c.m35025m(this.f32247n, b.this.f32245n.getWidth());
                C7430a.this.f32243c.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
            }
        }

        b(ViewGroup viewGroup) {
            this.f32245n = viewGroup;
        }

        @Override // java.lang.Runnable
        public void run() {
            Rect rect = new Rect();
            C7430a.this.f32242b.getGlobalVisibleRect(rect);
            Rect rect2 = new Rect();
            Point point = new Point();
            this.f32245n.getGlobalVisibleRect(rect2, point);
            int[] iArr = new int[2];
            C7430a.this.f32242b.getLocationOnScreen(iArr);
            int i8 = iArr[0];
            int i9 = rect.top;
            int i10 = point.y;
            rect.top = i9 - i10;
            rect.bottom -= i10;
            int i11 = point.x;
            rect.left = i8 - i11;
            rect.right -= i11;
            this.f32245n.addView(C7430a.this.f32243c, -2, -2);
            C7430a.this.f32243c.getViewTreeObserver().addOnPreDrawListener(new a(rect));
        }
    }

    /* JADX INFO: renamed from: u3.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f32249a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f32250b;

        static {
            int[] iArr = new int[d.values().length];
            f32250b = iArr;
            try {
                iArr[d.END.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32250b[d.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[i.values().length];
            f32249a = iArr2;
            try {
                iArr2[i.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32249a[i.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f32249a[i.LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f32249a[i.RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: u3.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum d {
        START,
        CENTER,
        END
    }

    /* JADX INFO: renamed from: u3.a$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class e implements j {

        /* JADX INFO: renamed from: a */
        private long f32255a = 400;

        @Override // p430u3.C7430a.j
        /* JADX INFO: renamed from: a */
        public void mo35010a(View view, Animator.AnimatorListener animatorListener) {
            view.setAlpha(0.0f);
            view.animate().alpha(1.0f).setDuration(this.f32255a).setListener(animatorListener);
        }

        @Override // p430u3.C7430a.j
        /* JADX INFO: renamed from: b */
        public void mo35011b(View view, Animator.AnimatorListener animatorListener) {
            view.animate().alpha(0.0f).setDuration(this.f32255a).setListener(animatorListener);
        }
    }

    /* JADX INFO: renamed from: u3.a$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface f {
    }

    /* JADX INFO: renamed from: u3.a$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface g {
    }

    /* JADX INFO: renamed from: u3.a$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class h {

        /* JADX INFO: renamed from: a */
        private ComponentCallbacksC3594i f32256a;

        /* JADX INFO: renamed from: b */
        private Activity f32257b;

        public h(Activity activity) {
            this.f32257b = activity;
        }

        /* JADX INFO: renamed from: a */
        public Context m35012a() {
            Activity activity = this.f32257b;
            return activity != null ? activity : this.f32256a.m17243w();
        }
    }

    /* JADX INFO: renamed from: u3.a$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum i {
        LEFT,
        RIGHT,
        TOP,
        BOTTOM
    }

    /* JADX INFO: renamed from: u3.a$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface j {
        /* JADX INFO: renamed from: a */
        void mo35010a(View view, Animator.AnimatorListener animatorListener);

        /* JADX INFO: renamed from: b */
        void mo35011b(View view, Animator.AnimatorListener animatorListener);
    }

    private C7430a(h hVar, View view) {
        this.f32242b = view;
        this.f32243c = new k(hVar.m35012a());
        NestedScrollView nestedScrollViewM34994j = m34994j(view);
        if (nestedScrollViewM34994j != null) {
            nestedScrollViewM34994j.setOnScrollChangeListener(new a());
        }
    }

    /* JADX INFO: renamed from: j */
    private NestedScrollView m34994j(View view) {
        if (view.getParent() == null || !(view.getParent() instanceof View)) {
            return null;
        }
        return view.getParent() instanceof NestedScrollView ? (NestedScrollView) view.getParent() : m34994j((View) view.getParent());
    }

    /* JADX INFO: renamed from: k */
    private static Activity m34995k(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static C7430a m34996l(View view) {
        return new C7430a(new h(m34995k(view.getContext())), view);
    }

    /* JADX INFO: renamed from: c */
    public C7430a m34997c(d dVar) {
        this.f32243c.setAlign(dVar);
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C7430a m34998d(int i8) {
        this.f32243c.setArrowHeight(i8);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C7430a m34999e(int i8) {
        this.f32243c.setArrowWidth(i8);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C7430a m35000f(boolean z8, long j8) {
        this.f32243c.setAutoHide(z8);
        this.f32243c.setDuration(j8);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C7430a m35001g(int i8) {
        this.f32243c.setColor(i8);
        return this;
    }

    /* JADX INFO: renamed from: h */
    public C7430a m35002h(int i8) {
        this.f32243c.setCorner(i8);
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C7430a m35003i(int i8) {
        this.f32243c.setDistanceWithView(i8);
        return this;
    }

    /* JADX INFO: renamed from: m */
    public C7430a m35004m(i iVar) {
        this.f32243c.setPosition(iVar);
        return this;
    }

    /* JADX INFO: renamed from: n */
    public C7430a m35005n(int i8) {
        this.f32243c.setShadowColor(i8);
        return this;
    }

    /* JADX INFO: renamed from: o */
    public k m35006o() {
        Context context = this.f32243c.getContext();
        if (context != null && (context instanceof Activity)) {
            View view = this.f32241a;
            this.f32242b.postDelayed(new b(view != null ? (ViewGroup) view : (ViewGroup) ((Activity) context).getWindow().getDecorView()), 100L);
        }
        return this.f32243c;
    }

    /* JADX INFO: renamed from: p */
    public C7430a m35007p(String str) {
        this.f32243c.setText(str);
        return this;
    }

    /* JADX INFO: renamed from: q */
    public C7430a m35008q(int i8) {
        this.f32243c.setTextColor(i8);
        return this;
    }

    /* JADX INFO: renamed from: r */
    public C7430a m35009r(boolean z8) {
        this.f32243c.setWithShadow(z8);
        return this;
    }

    /* JADX INFO: renamed from: u3.a$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class k extends FrameLayout {

        /* JADX INFO: renamed from: A */
        private long f32263A;

        /* JADX INFO: renamed from: B */
        private j f32264B;

        /* JADX INFO: renamed from: C */
        private int f32265C;

        /* JADX INFO: renamed from: D */
        private int f32266D;

        /* JADX INFO: renamed from: E */
        private int f32267E;

        /* JADX INFO: renamed from: F */
        private int f32268F;

        /* JADX INFO: renamed from: G */
        private int f32269G;

        /* JADX INFO: renamed from: H */
        int f32270H;

        /* JADX INFO: renamed from: I */
        int f32271I;

        /* JADX INFO: renamed from: J */
        private Rect f32272J;

        /* JADX INFO: renamed from: K */
        private int f32273K;

        /* JADX INFO: renamed from: L */
        private int f32274L;

        /* JADX INFO: renamed from: n */
        private int f32275n;

        /* JADX INFO: renamed from: o */
        private int f32276o;

        /* JADX INFO: renamed from: p */
        private int f32277p;

        /* JADX INFO: renamed from: q */
        private int f32278q;

        /* JADX INFO: renamed from: r */
        protected View f32279r;

        /* JADX INFO: renamed from: s */
        private int f32280s;

        /* JADX INFO: renamed from: t */
        private Path f32281t;

        /* JADX INFO: renamed from: u */
        private Paint f32282u;

        /* JADX INFO: renamed from: v */
        private Paint f32283v;

        /* JADX INFO: renamed from: w */
        private i f32284w;

        /* JADX INFO: renamed from: x */
        private d f32285x;

        /* JADX INFO: renamed from: y */
        private boolean f32286y;

        /* JADX INFO: renamed from: z */
        private boolean f32287z;

        /* JADX INFO: renamed from: u3.a$k$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends AnimatorListenerAdapter {
            a() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                k.m35013a(k.this);
            }
        }

        /* JADX INFO: renamed from: u3.a$k$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class b extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Animator.AnimatorListener f32289a;

            b(Animator.AnimatorListener animatorListener) {
                this.f32289a = animatorListener;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                this.f32289a.onAnimationEnd(animator);
                k.m35014b(k.this);
            }
        }

        /* JADX INFO: renamed from: u3.a$k$c */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class c implements View.OnClickListener {
            c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (k.this.f32286y) {
                    k.this.m35023k();
                }
            }
        }

        /* JADX INFO: renamed from: u3.a$k$d */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class d implements Runnable {
            d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                k.this.m35023k();
            }
        }

        /* JADX INFO: renamed from: u3.a$k$e */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class e extends AnimatorListenerAdapter {
            e() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                k.this.m35024l();
            }
        }

        /* JADX INFO: renamed from: u3.a$k$f */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class f implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ Rect f32294n;

            f(Rect rect) {
                this.f32294n = rect;
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                k.this.m35019j(this.f32294n);
                k.this.getViewTreeObserver().removeOnPreDrawListener(this);
                return false;
            }
        }

        public k(Context context) {
            super(context);
            this.f32275n = 15;
            this.f32276o = 15;
            this.f32277p = 0;
            this.f32278q = 0;
            this.f32280s = Color.parseColor("#1F7C82");
            this.f32284w = i.BOTTOM;
            this.f32285x = d.CENTER;
            this.f32287z = true;
            this.f32263A = 4000L;
            this.f32264B = new e();
            this.f32265C = 30;
            this.f32266D = 20;
            this.f32267E = 30;
            this.f32268F = 30;
            this.f32269G = 30;
            this.f32270H = 4;
            this.f32271I = 8;
            this.f32273K = 0;
            this.f32274L = Color.parseColor("#aaaaaa");
            setWillNotDraw(false);
            TextView textView = new TextView(context);
            this.f32279r = textView;
            textView.setTextColor(-1);
            addView(this.f32279r, -2, -2);
            this.f32279r.setPadding(0, 0, 0, 0);
            Paint paint = new Paint(1);
            this.f32282u = paint;
            paint.setColor(this.f32280s);
            this.f32282u.setStyle(Paint.Style.FILL);
            this.f32283v = null;
            setLayerType(1, this.f32282u);
            setWithShadow(true);
        }

        /* JADX INFO: renamed from: a */
        static /* synthetic */ f m35013a(k kVar) {
            kVar.getClass();
            return null;
        }

        /* JADX INFO: renamed from: b */
        static /* synthetic */ g m35014b(k kVar) {
            kVar.getClass();
            return null;
        }

        /* JADX INFO: renamed from: g */
        private Path m35017g(RectF rectF, float f9, float f10, float f11, float f12) {
            float f13;
            float f14;
            Path path = new Path();
            Rect rect = this.f32272J;
            if (rect == null) {
                return path;
            }
            float f15 = f9 < 0.0f ? 0.0f : f9;
            float f16 = f10 < 0.0f ? 0.0f : f10;
            float f17 = f12 < 0.0f ? 0.0f : f12;
            float f18 = f11 < 0.0f ? 0.0f : f11;
            i iVar = this.f32284w;
            i iVar2 = i.RIGHT;
            float f19 = iVar == iVar2 ? this.f32275n : 0.0f;
            i iVar3 = i.BOTTOM;
            float f20 = iVar == iVar3 ? this.f32275n : 0.0f;
            i iVar4 = i.LEFT;
            float f21 = iVar == iVar4 ? this.f32275n : 0.0f;
            i iVar5 = i.TOP;
            float f22 = iVar == iVar5 ? this.f32275n : 0.0f;
            float f23 = f19 + rectF.left;
            float f24 = f20 + rectF.top;
            float f25 = rectF.right - f21;
            float f26 = rectF.bottom - f22;
            float fCenterX = rect.centerX() - getX();
            float f27 = f15;
            float f28 = Arrays.asList(iVar5, iVar3).contains(this.f32284w) ? fCenterX + this.f32277p : fCenterX;
            float f29 = Arrays.asList(iVar5, iVar3).contains(this.f32284w) ? fCenterX + this.f32278q : fCenterX;
            float f30 = f16;
            if (Arrays.asList(iVar2, iVar4).contains(this.f32284w)) {
                f13 = 2.0f;
                f14 = (f26 / 2.0f) - this.f32277p;
            } else {
                f13 = 2.0f;
                f14 = f26 / 2.0f;
            }
            float f31 = f14;
            float f32 = Arrays.asList(iVar2, iVar4).contains(this.f32284w) ? (f26 / f13) - this.f32278q : f26 / f13;
            float f33 = f27 / f13;
            float f34 = f23 + f33;
            path.moveTo(f34, f24);
            float f35 = f17;
            if (this.f32284w == iVar3) {
                path.lineTo(f28 - this.f32276o, f24);
                path.lineTo(f29, rectF.top);
                path.lineTo(f28 + this.f32276o, f24);
            }
            float f36 = f30 / f13;
            path.lineTo(f25 - f36, f24);
            path.quadTo(f25, f24, f25, f36 + f24);
            if (this.f32284w == iVar4) {
                path.lineTo(f25, f31 - this.f32276o);
                path.lineTo(rectF.right, f32);
                path.lineTo(f25, f31 + this.f32276o);
            }
            float f37 = f18 / f13;
            path.lineTo(f25, f26 - f37);
            path.quadTo(f25, f26, f25 - f37, f26);
            if (this.f32284w == iVar5) {
                path.lineTo(f28 + this.f32276o, f26);
                path.lineTo(f29, rectF.bottom);
                path.lineTo(f28 - this.f32276o, f26);
            }
            float f38 = f35 / f13;
            path.lineTo(f23 + f38, f26);
            path.quadTo(f23, f26, f23, f26 - f38);
            if (this.f32284w == iVar2) {
                path.lineTo(f23, f31 + this.f32276o);
                path.lineTo(rectF.left, f32);
                path.lineTo(f23, f31 - this.f32276o);
            }
            path.lineTo(f23, f24 + f33);
            path.quadTo(f23, f24, f34, f24);
            path.close();
            return path;
        }

        /* JADX INFO: renamed from: h */
        private int m35018h(int i8, int i9) {
            int i10 = c.f32250b[this.f32285x.ordinal()];
            if (i10 == 1) {
                return i9 - i8;
            }
            if (i10 != 2) {
                return 0;
            }
            return (i9 - i8) / 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public void m35019j(Rect rect) {
            setupPosition(rect);
            int i8 = this.f32270H;
            RectF rectF = new RectF(i8, i8, getWidth() - (this.f32270H * 2.0f), getHeight() - (this.f32270H * 2.0f));
            int i9 = this.f32265C;
            this.f32281t = m35017g(rectF, i9, i9, i9, i9);
            m35026n();
            m35022i();
        }

        /* JADX WARN: Code duplicated, block: B:12:0x003f  */
        /* JADX WARN: Code duplicated, block: B:14:0x0046  */
        /* JADX WARN: Code duplicated, block: B:18:0x004d  */
        /* JADX WARN: Code duplicated, block: B:20:0x0064  */
        /* JADX WARN: Code duplicated, block: B:21:0x007d  */
        /* JADX WARN: Code duplicated, block: B:23:0x008e  */
        /* JADX WARN: Code duplicated, block: B:24:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:27:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:30:0x00af  */
        /* JADX WARN: Code duplicated, block: B:7:0x0024  */
        /* JADX WARN: Instruction removed from duplicated block: B:12:0x003f, please report this as an issue */
        /* JADX INFO: renamed from: e */
        public boolean m35020e(Rect rect, int i8) {
            i iVar;
            int i9;
            int i10;
            float f9;
            getGlobalVisibleRect(new Rect());
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            boolean z8 = true;
            if (this.f32284w == i.LEFT) {
                int width = getWidth();
                int i11 = rect.left;
                if (width > i11) {
                    layoutParams.width = (i11 - 30) - this.f32273K;
                } else if (this.f32284w == i.RIGHT || rect.right + getWidth() <= i8) {
                    iVar = this.f32284w;
                    if (iVar != i.TOP || iVar == i.BOTTOM) {
                        i9 = rect.left;
                        i10 = rect.right;
                        f9 = i8;
                        if (rect.centerX() + (getWidth() / 2.0f) > f9) {
                            float fCenterX = (rect.centerX() + (getWidth() / 2.0f)) - f9;
                            i9 = (int) (i9 - fCenterX);
                            i10 = (int) (i10 - fCenterX);
                            setAlign(d.CENTER);
                        } else if (rect.centerX() - (getWidth() / 2.0f) < 0.0f) {
                            float f10 = -(rect.centerX() - (getWidth() / 2.0f));
                            i9 = (int) (i9 + f10);
                            i10 = (int) (i10 + f10);
                            setAlign(d.CENTER);
                        } else {
                            z8 = false;
                        }
                        int i12 = i9 >= 0 ? i9 : 0;
                        if (i10 <= i8) {
                            i8 = i10;
                        }
                        rect.left = i12;
                        rect.right = i8;
                    } else {
                        z8 = false;
                    }
                } else {
                    layoutParams.width = ((i8 - rect.right) - 30) - this.f32273K;
                }
            } else if (this.f32284w == i.RIGHT) {
                iVar = this.f32284w;
                if (iVar != i.TOP) {
                    i9 = rect.left;
                    i10 = rect.right;
                    f9 = i8;
                    if (rect.centerX() + (getWidth() / 2.0f) > f9) {
                        float fCenterX2 = (rect.centerX() + (getWidth() / 2.0f)) - f9;
                        i9 = (int) (i9 - fCenterX2);
                        i10 = (int) (i10 - fCenterX2);
                        setAlign(d.CENTER);
                    } else if (rect.centerX() - (getWidth() / 2.0f) < 0.0f) {
                        float f11 = -(rect.centerX() - (getWidth() / 2.0f));
                        i9 = (int) (i9 + f11);
                        i10 = (int) (i10 + f11);
                        setAlign(d.CENTER);
                    } else {
                        z8 = false;
                    }
                    if (i9 >= 0) {
                    }
                    if (i10 <= i8) {
                        i8 = i10;
                    }
                    rect.left = i12;
                    rect.right = i8;
                } else {
                    i9 = rect.left;
                    i10 = rect.right;
                    f9 = i8;
                    if (rect.centerX() + (getWidth() / 2.0f) > f9) {
                        float fCenterX3 = (rect.centerX() + (getWidth() / 2.0f)) - f9;
                        i9 = (int) (i9 - fCenterX3);
                        i10 = (int) (i10 - fCenterX3);
                        setAlign(d.CENTER);
                    } else if (rect.centerX() - (getWidth() / 2.0f) < 0.0f) {
                        float f12 = -(rect.centerX() - (getWidth() / 2.0f));
                        i9 = (int) (i9 + f12);
                        i10 = (int) (i10 + f12);
                        setAlign(d.CENTER);
                    } else {
                        z8 = false;
                    }
                    if (i9 >= 0) {
                    }
                    if (i10 <= i8) {
                        i8 = i10;
                    }
                    rect.left = i12;
                    rect.right = i8;
                }
            } else {
                iVar = this.f32284w;
                if (iVar != i.TOP) {
                    i9 = rect.left;
                    i10 = rect.right;
                    f9 = i8;
                    if (rect.centerX() + (getWidth() / 2.0f) > f9) {
                        float fCenterX4 = (rect.centerX() + (getWidth() / 2.0f)) - f9;
                        i9 = (int) (i9 - fCenterX4);
                        i10 = (int) (i10 - fCenterX4);
                        setAlign(d.CENTER);
                    } else if (rect.centerX() - (getWidth() / 2.0f) < 0.0f) {
                        float f13 = -(rect.centerX() - (getWidth() / 2.0f));
                        i9 = (int) (i9 + f13);
                        i10 = (int) (i10 + f13);
                        setAlign(d.CENTER);
                    } else {
                        z8 = false;
                    }
                    if (i9 >= 0) {
                    }
                    if (i10 <= i8) {
                        i8 = i10;
                    }
                    rect.left = i12;
                    rect.right = i8;
                } else {
                    i9 = rect.left;
                    i10 = rect.right;
                    f9 = i8;
                    if (rect.centerX() + (getWidth() / 2.0f) > f9) {
                        float fCenterX5 = (rect.centerX() + (getWidth() / 2.0f)) - f9;
                        i9 = (int) (i9 - fCenterX5);
                        i10 = (int) (i10 - fCenterX5);
                        setAlign(d.CENTER);
                    } else if (rect.centerX() - (getWidth() / 2.0f) < 0.0f) {
                        float f14 = -(rect.centerX() - (getWidth() / 2.0f));
                        i9 = (int) (i9 + f14);
                        i10 = (int) (i10 + f14);
                        setAlign(d.CENTER);
                    } else {
                        z8 = false;
                    }
                    if (i9 >= 0) {
                    }
                    if (i10 <= i8) {
                        i8 = i10;
                    }
                    rect.left = i12;
                    rect.right = i8;
                }
            }
            setLayoutParams(layoutParams);
            postInvalidate();
            return z8;
        }

        /* JADX INFO: renamed from: f */
        public void m35021f() {
            m35024l();
        }

        public int getArrowHeight() {
            return this.f32275n;
        }

        public int getArrowSourceMargin() {
            return this.f32277p;
        }

        public int getArrowTargetMargin() {
            return this.f32278q;
        }

        public int getArrowWidth() {
            return this.f32276o;
        }

        /* JADX INFO: renamed from: i */
        protected void m35022i() {
            if (this.f32286y) {
                setOnClickListener(new c());
            }
            if (this.f32287z) {
                postDelayed(new d(), this.f32263A);
            }
        }

        /* JADX INFO: renamed from: k */
        public void m35023k() {
            m35027o(new e());
        }

        /* JADX INFO: renamed from: l */
        public void m35024l() {
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
        }

        /* JADX INFO: renamed from: m */
        public void m35025m(Rect rect, int i8) {
            this.f32272J = new Rect(rect);
            Rect rect2 = new Rect(rect);
            if (m35020e(rect2, i8)) {
                getViewTreeObserver().addOnPreDrawListener(new f(rect2));
            } else {
                m35019j(rect2);
            }
        }

        /* JADX INFO: renamed from: n */
        protected void m35026n() {
            this.f32264B.mo35010a(this, new a());
        }

        /* JADX INFO: renamed from: o */
        protected void m35027o(Animator.AnimatorListener animatorListener) {
            this.f32264B.mo35011b(this, new b(animatorListener));
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            Path path = this.f32281t;
            if (path != null) {
                canvas.drawPath(path, this.f32282u);
                Paint paint = this.f32283v;
                if (paint != null) {
                    canvas.drawPath(this.f32281t, paint);
                }
            }
        }

        @Override // android.view.View
        protected void onSizeChanged(int i8, int i9, int i10, int i11) {
            super.onSizeChanged(i8, i9, i10, i11);
            int i12 = this.f32270H;
            RectF rectF = new RectF(i12, i12, i8 - (i12 * 2), i9 - (i12 * 2));
            int i13 = this.f32265C;
            this.f32281t = m35017g(rectF, i13, i13, i13, i13);
        }

        public void setAlign(d dVar) {
            this.f32285x = dVar;
            postInvalidate();
        }

        public void setArrowHeight(int i8) {
            this.f32275n = i8;
            postInvalidate();
        }

        public void setArrowSourceMargin(int i8) {
            this.f32277p = i8;
            postInvalidate();
        }

        public void setArrowTargetMargin(int i8) {
            this.f32278q = i8;
            postInvalidate();
        }

        public void setArrowWidth(int i8) {
            this.f32276o = i8;
            postInvalidate();
        }

        public void setAutoHide(boolean z8) {
            this.f32287z = z8;
        }

        public void setBorderPaint(Paint paint) {
            this.f32283v = paint;
            postInvalidate();
        }

        public void setClickToHide(boolean z8) {
            this.f32286y = z8;
        }

        public void setColor(int i8) {
            this.f32280s = i8;
            this.f32282u.setColor(i8);
            postInvalidate();
        }

        public void setCorner(int i8) {
            this.f32265C = i8;
        }

        public void setCustomView(View view) {
            removeView(this.f32279r);
            this.f32279r = view;
            addView(view, -2, -2);
        }

        public void setDistanceWithView(int i8) {
            this.f32273K = i8;
        }

        public void setDuration(long j8) {
            this.f32263A = j8;
        }

        public void setPaint(Paint paint) {
            this.f32282u = paint;
            setLayerType(1, paint);
            postInvalidate();
        }

        public void setPosition(i iVar) {
            this.f32284w = iVar;
            int i8 = c.f32249a[iVar.ordinal()];
            if (i8 == 1) {
                setPadding(this.f32269G, this.f32266D, this.f32268F, this.f32267E + this.f32275n);
            } else if (i8 == 2) {
                setPadding(this.f32269G, this.f32266D + this.f32275n, this.f32268F, this.f32267E);
            } else if (i8 == 3) {
                setPadding(this.f32269G, this.f32266D, this.f32268F + this.f32275n, this.f32267E);
            } else if (i8 == 4) {
                setPadding(this.f32269G + this.f32275n, this.f32266D, this.f32268F, this.f32267E);
            }
            postInvalidate();
        }

        public void setShadowColor(int i8) {
            this.f32274L = i8;
            postInvalidate();
        }

        public void setText(String str) {
            View view = this.f32279r;
            if (view instanceof TextView) {
                ((TextView) view).setText(Html.fromHtml(str));
            }
            postInvalidate();
        }

        public void setTextColor(int i8) {
            View view = this.f32279r;
            if (view instanceof TextView) {
                ((TextView) view).setTextColor(i8);
            }
            postInvalidate();
        }

        public void setTextGravity(int i8) {
            View view = this.f32279r;
            if (view instanceof TextView) {
                ((TextView) view).setGravity(i8);
            }
            postInvalidate();
        }

        public void setTextTypeFace(Typeface typeface) {
            View view = this.f32279r;
            if (view instanceof TextView) {
                ((TextView) view).setTypeface(typeface);
            }
            postInvalidate();
        }

        public void setTooltipAnimation(j jVar) {
            this.f32264B = jVar;
        }

        public void setWithShadow(boolean z8) {
            if (z8) {
                this.f32282u.setShadowLayer(this.f32271I, 0.0f, 0.0f, this.f32274L);
            } else {
                this.f32282u.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
            }
        }

        public void setupPosition(Rect rect) {
            int width;
            int iM35018h;
            i iVar = this.f32284w;
            i iVar2 = i.LEFT;
            if (iVar == iVar2 || iVar == i.RIGHT) {
                width = iVar == iVar2 ? (rect.left - getWidth()) - this.f32273K : rect.right + this.f32273K;
                iM35018h = rect.top + m35018h(getHeight(), rect.height());
            } else {
                iM35018h = iVar == i.BOTTOM ? rect.bottom + this.f32273K : (rect.top - getHeight()) - this.f32273K;
                width = rect.left + m35018h(getWidth(), rect.width());
            }
            setTranslationX(width);
            setTranslationY(iM35018h);
        }

        public void setText(int i8) {
            View view = this.f32279r;
            if (view instanceof TextView) {
                ((TextView) view).setText(i8);
            }
            postInvalidate();
        }

        public void setListenerDisplay(f fVar) {
        }

        public void setListenerHide(g gVar) {
        }
    }
}
