package androidx.media3.p245ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;
import p083J1.AbstractC1256u;
import p083J1.AbstractC1259x;

/* JADX INFO: renamed from: androidx.media3.ui.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3999v {

    /* JADX INFO: renamed from: B */
    private boolean f18453B;

    /* JADX INFO: renamed from: C */
    private boolean f18454C;

    /* JADX INFO: renamed from: a */
    private final PlayerControlView f18456a;

    /* JADX INFO: renamed from: b */
    private final View f18457b;

    /* JADX INFO: renamed from: c */
    private final ViewGroup f18458c;

    /* JADX INFO: renamed from: d */
    private final ViewGroup f18459d;

    /* JADX INFO: renamed from: e */
    private final ViewGroup f18460e;

    /* JADX INFO: renamed from: f */
    private final ViewGroup f18461f;

    /* JADX INFO: renamed from: g */
    private final ViewGroup f18462g;

    /* JADX INFO: renamed from: h */
    private final ViewGroup f18463h;

    /* JADX INFO: renamed from: i */
    private final ViewGroup f18464i;

    /* JADX INFO: renamed from: j */
    private final ViewGroup f18465j;

    /* JADX INFO: renamed from: k */
    private final View f18466k;

    /* JADX INFO: renamed from: l */
    private final View f18467l;

    /* JADX INFO: renamed from: m */
    private final AnimatorSet f18468m;

    /* JADX INFO: renamed from: n */
    private final AnimatorSet f18469n;

    /* JADX INFO: renamed from: o */
    private final AnimatorSet f18470o;

    /* JADX INFO: renamed from: p */
    private final AnimatorSet f18471p;

    /* JADX INFO: renamed from: q */
    private final AnimatorSet f18472q;

    /* JADX INFO: renamed from: r */
    private final ValueAnimator f18473r;

    /* JADX INFO: renamed from: s */
    private final ValueAnimator f18474s;

    /* JADX INFO: renamed from: t */
    private final Runnable f18475t = new Runnable() { // from class: androidx.media3.ui.i
        @Override // java.lang.Runnable
        public final void run() {
            this.f18439n.m20260Z();
        }
    };

    /* JADX INFO: renamed from: u */
    private final Runnable f18476u = new Runnable() { // from class: androidx.media3.ui.o
        @Override // java.lang.Runnable
        public final void run() {
            this.f18445n.m20249E();
        }
    };

    /* JADX INFO: renamed from: v */
    private final Runnable f18477v = new Runnable() { // from class: androidx.media3.ui.p
        @Override // java.lang.Runnable
        public final void run() {
            this.f18446n.m20252I();
        }
    };

    /* JADX INFO: renamed from: w */
    private final Runnable f18478w = new Runnable() { // from class: androidx.media3.ui.q
        @Override // java.lang.Runnable
        public final void run() {
            this.f18447n.m20251H();
        }
    };

    /* JADX INFO: renamed from: x */
    private final Runnable f18479x = new Runnable() { // from class: androidx.media3.ui.r
        @Override // java.lang.Runnable
        public final void run() {
            this.f18448n.m20250F();
        }
    };

    /* JADX INFO: renamed from: y */
    private final View.OnLayoutChangeListener f18480y = new View.OnLayoutChangeListener() { // from class: androidx.media3.ui.s
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f18449a.m20254O(view, i8, i9, i10, i11, i12, i13, i14, i15);
        }
    };

    /* JADX INFO: renamed from: D */
    private boolean f18455D = true;

    /* JADX INFO: renamed from: A */
    private int f18452A = 0;

    /* JADX INFO: renamed from: z */
    private final List f18481z = new ArrayList();

    /* JADX INFO: renamed from: androidx.media3.ui.v$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C3999v.this.f18457b != null) {
                C3999v.this.f18457b.setVisibility(4);
            }
            if (C3999v.this.f18458c != null) {
                C3999v.this.f18458c.setVisibility(4);
            }
            if (C3999v.this.f18459d != null) {
                C3999v.this.f18459d.setVisibility(4);
            }
            if (C3999v.this.f18461f != null) {
                C3999v.this.f18461f.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!(C3999v.this.f18466k instanceof DefaultTimeBar) || C3999v.this.f18453B) {
                return;
            }
            ((DefaultTimeBar) C3999v.this.f18466k).m20020h(250L);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.v$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C3999v.this.f18457b != null) {
                C3999v.this.f18457b.setVisibility(0);
            }
            if (C3999v.this.f18458c != null) {
                C3999v.this.f18458c.setVisibility(0);
            }
            if (C3999v.this.f18459d != null) {
                C3999v.this.f18459d.setVisibility(0);
            }
            if (C3999v.this.f18461f != null) {
                C3999v.this.f18461f.setVisibility(C3999v.this.f18453B ? 0 : 4);
            }
            if (!(C3999v.this.f18466k instanceof DefaultTimeBar) || C3999v.this.f18453B) {
                return;
            }
            ((DefaultTimeBar) C3999v.this.f18466k).m20023q(250L);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.v$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ PlayerControlView f18484a;

        c(PlayerControlView playerControlView) {
            this.f18484a = playerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C3999v.this.m20258W(1);
            if (C3999v.this.f18454C) {
                this.f18484a.post(C3999v.this.f18475t);
                C3999v.this.f18454C = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C3999v.this.m20258W(3);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.v$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ PlayerControlView f18486a;

        d(PlayerControlView playerControlView) {
            this.f18486a = playerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C3999v.this.m20258W(2);
            if (C3999v.this.f18454C) {
                this.f18486a.post(C3999v.this.f18475t);
                C3999v.this.f18454C = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C3999v.this.m20258W(3);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.v$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ PlayerControlView f18488a;

        e(PlayerControlView playerControlView) {
            this.f18488a = playerControlView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C3999v.this.m20258W(2);
            if (C3999v.this.f18454C) {
                this.f18488a.post(C3999v.this.f18475t);
                C3999v.this.f18454C = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C3999v.this.m20258W(3);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.v$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class f extends AnimatorListenerAdapter {
        f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C3999v.this.m20258W(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C3999v.this.m20258W(4);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.v$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class g extends AnimatorListenerAdapter {
        g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C3999v.this.m20258W(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C3999v.this.m20258W(4);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.v$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class h extends AnimatorListenerAdapter {
        h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C3999v.this.f18462g != null) {
                C3999v.this.f18462g.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C3999v.this.f18464i != null) {
                C3999v.this.f18464i.setVisibility(0);
                C3999v.this.f18464i.setTranslationX(C3999v.this.f18464i.getWidth());
                C3999v.this.f18464i.scrollTo(C3999v.this.f18464i.getWidth(), 0);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.media3.ui.v$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class i extends AnimatorListenerAdapter {
        i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (C3999v.this.f18464i != null) {
                C3999v.this.f18464i.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (C3999v.this.f18462g != null) {
                C3999v.this.f18462g.setVisibility(0);
            }
        }
    }

    public C3999v(PlayerControlView playerControlView) {
        this.f18456a = playerControlView;
        this.f18458c = (ViewGroup) playerControlView.findViewById(AbstractC1259x.f5014U);
        this.f18457b = playerControlView.findViewById(AbstractC1259x.f5027l);
        this.f18459d = (ViewGroup) playerControlView.findViewById(AbstractC1259x.f5022g);
        this.f18461f = (ViewGroup) playerControlView.findViewById(AbstractC1259x.f5039x);
        ViewGroup viewGroup = (ViewGroup) playerControlView.findViewById(AbstractC1259x.f5020e);
        this.f18460e = viewGroup;
        this.f18465j = (ViewGroup) playerControlView.findViewById(AbstractC1259x.f5013T);
        View viewFindViewById = playerControlView.findViewById(AbstractC1259x.f5001H);
        this.f18466k = viewFindViewById;
        this.f18462g = (ViewGroup) playerControlView.findViewById(AbstractC1259x.f5019d);
        this.f18463h = (ViewGroup) playerControlView.findViewById(AbstractC1259x.f5030o);
        this.f18464i = (ViewGroup) playerControlView.findViewById(AbstractC1259x.f5031p);
        View viewFindViewById2 = playerControlView.findViewById(AbstractC1259x.f4995B);
        this.f18467l = viewFindViewById2;
        View viewFindViewById3 = playerControlView.findViewById(AbstractC1259x.f4994A);
        if (viewFindViewById2 != null && viewFindViewById3 != null) {
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f18450n.m20256Q(view);
                }
            });
            viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: androidx.media3.ui.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f18450n.m20256Q(view);
                }
            });
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.u
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C3999v.m20266d(this.f18451a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new a());
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.j
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C3999v.m20268f(this.f18440a, valueAnimator);
            }
        });
        valueAnimatorOfFloat2.addListener(new b());
        Resources resources = playerControlView.getResources();
        float dimension = resources.getDimension(AbstractC1256u.f4971b) - resources.getDimension(AbstractC1256u.f4972c);
        float dimension2 = resources.getDimension(AbstractC1256u.f4971b);
        AnimatorSet animatorSet = new AnimatorSet();
        this.f18468m = animatorSet;
        animatorSet.setDuration(250L);
        animatorSet.addListener(new c(playerControlView));
        animatorSet.play(valueAnimatorOfFloat).with(m20253K(0.0f, dimension, viewFindViewById)).with(m20253K(0.0f, dimension, viewGroup));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f18469n = animatorSet2;
        animatorSet2.setDuration(250L);
        animatorSet2.addListener(new d(playerControlView));
        animatorSet2.play(m20253K(dimension, dimension2, viewFindViewById)).with(m20253K(dimension, dimension2, viewGroup));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f18470o = animatorSet3;
        animatorSet3.setDuration(250L);
        animatorSet3.addListener(new e(playerControlView));
        animatorSet3.play(valueAnimatorOfFloat).with(m20253K(0.0f, dimension2, viewFindViewById)).with(m20253K(0.0f, dimension2, viewGroup));
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.f18471p = animatorSet4;
        animatorSet4.setDuration(250L);
        animatorSet4.addListener(new f());
        animatorSet4.play(valueAnimatorOfFloat2).with(m20253K(dimension, 0.0f, viewFindViewById)).with(m20253K(dimension, 0.0f, viewGroup));
        AnimatorSet animatorSet5 = new AnimatorSet();
        this.f18472q = animatorSet5;
        animatorSet5.setDuration(250L);
        animatorSet5.addListener(new g());
        animatorSet5.play(valueAnimatorOfFloat2).with(m20253K(dimension2, 0.0f, viewFindViewById)).with(m20253K(dimension2, 0.0f, viewGroup));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f18473r = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.setDuration(250L);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.m
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C3999v.m20261a(this.f18443a, valueAnimator);
            }
        });
        valueAnimatorOfFloat3.addListener(new h());
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f18474s = valueAnimatorOfFloat4;
        valueAnimatorOfFloat4.setDuration(250L);
        valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.n
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C3999v.m20274l(this.f18444a, valueAnimator);
            }
        });
        valueAnimatorOfFloat4.addListener(new i());
    }

    /* JADX INFO: renamed from: A */
    private static int m20247A(View view) {
        if (view == null) {
            return 0;
        }
        int height = view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return height;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return height + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: C */
    private static int m20248C(View view) {
        if (view == null) {
            return 0;
        }
        int width = view.getWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return width;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return width + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public void m20249E() {
        this.f18470o.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public void m20250F() {
        m20258W(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public void m20251H() {
        this.f18468m.start();
        m20257R(this.f18477v, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public void m20252I() {
        this.f18469n.start();
    }

    /* JADX INFO: renamed from: K */
    private static ObjectAnimator m20253K(float f9, float f10, View view) {
        return ObjectAnimator.ofFloat(view, "translationY", f9, f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public void m20254O(View view, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        boolean zM20264b0 = m20264b0();
        if (this.f18453B != zM20264b0) {
            this.f18453B = zM20264b0;
            view.post(new Runnable() { // from class: androidx.media3.ui.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18441n.m20262a0();
                }
            });
        }
        boolean z8 = i10 - i8 != i14 - i12;
        if (this.f18453B || !z8) {
            return;
        }
        view.post(new Runnable() { // from class: androidx.media3.ui.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f18442n.m20255P();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public void m20255P() {
        int i8;
        if (this.f18462g == null || this.f18463h == null) {
            return;
        }
        int width = (this.f18456a.getWidth() - this.f18456a.getPaddingLeft()) - this.f18456a.getPaddingRight();
        while (true) {
            if (this.f18463h.getChildCount() <= 1) {
                break;
            }
            int childCount = this.f18463h.getChildCount() - 2;
            View childAt = this.f18463h.getChildAt(childCount);
            this.f18463h.removeViewAt(childCount);
            this.f18462g.addView(childAt, 0);
        }
        View view = this.f18467l;
        if (view != null) {
            view.setVisibility(8);
        }
        int iM20248C = m20248C(this.f18465j);
        int childCount2 = this.f18462g.getChildCount() - 1;
        for (int i9 = 0; i9 < childCount2; i9++) {
            iM20248C += m20248C(this.f18462g.getChildAt(i9));
        }
        if (iM20248C <= width) {
            ViewGroup viewGroup = this.f18464i;
            if (viewGroup == null || viewGroup.getVisibility() != 0 || this.f18474s.isStarted()) {
                return;
            }
            this.f18473r.cancel();
            this.f18474s.start();
            return;
        }
        View view2 = this.f18467l;
        if (view2 != null) {
            view2.setVisibility(0);
            iM20248C += m20248C(this.f18467l);
        }
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < childCount2; i10++) {
            View childAt2 = this.f18462g.getChildAt(i10);
            iM20248C -= m20248C(childAt2);
            arrayList.add(childAt2);
            if (iM20248C <= width) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.f18462g.removeViews(0, arrayList.size());
        for (i8 = 0; i8 < arrayList.size(); i8++) {
            this.f18463h.addView((View) arrayList.get(i8), this.f18463h.getChildCount() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public void m20256Q(View view) {
        m20297T();
        if (view.getId() == AbstractC1259x.f4995B) {
            this.f18473r.start();
        } else if (view.getId() == AbstractC1259x.f4994A) {
            this.f18474s.start();
        }
    }

    /* JADX INFO: renamed from: R */
    private void m20257R(Runnable runnable, long j8) {
        if (j8 >= 0) {
            this.f18456a.postDelayed(runnable, j8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public void m20258W(int i8) {
        int i9 = this.f18452A;
        this.f18452A = i8;
        if (i8 == 2) {
            this.f18456a.setVisibility(8);
        } else if (i9 == 2) {
            this.f18456a.setVisibility(0);
        }
        if (i9 != i8) {
            this.f18456a.m20128o0();
        }
    }

    /* JADX INFO: renamed from: X */
    private boolean m20259X(View view) {
        int id = view.getId();
        return id == AbstractC1259x.f5020e || id == AbstractC1259x.f5038w || id == AbstractC1259x.f5000G || id == AbstractC1259x.f5041z || id == AbstractC1259x.f5004K || id == AbstractC1259x.f5005L || id == AbstractC1259x.f5032q || id == AbstractC1259x.f5033r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public void m20260Z() {
        if (!this.f18455D) {
            m20258W(0);
            m20297T();
            return;
        }
        int i8 = this.f18452A;
        if (i8 == 1) {
            this.f18471p.start();
        } else if (i8 == 2) {
            this.f18472q.start();
        } else if (i8 == 3) {
            this.f18454C = true;
        } else if (i8 == 4) {
            return;
        }
        m20297T();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m20261a(C3999v c3999v, ValueAnimator valueAnimator) {
        c3999v.getClass();
        c3999v.m20288z(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public void m20262a0() {
        ViewGroup viewGroup = this.f18461f;
        if (viewGroup != null) {
            viewGroup.setVisibility(this.f18453B ? 0 : 4);
        }
        if (this.f18466k != null) {
            int dimensionPixelSize = this.f18456a.getResources().getDimensionPixelSize(AbstractC1256u.f4973d);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f18466k.getLayoutParams();
            if (marginLayoutParams != null) {
                if (this.f18453B) {
                    dimensionPixelSize = 0;
                }
                marginLayoutParams.bottomMargin = dimensionPixelSize;
                this.f18466k.setLayoutParams(marginLayoutParams);
            }
            View view = this.f18466k;
            if (view instanceof DefaultTimeBar) {
                DefaultTimeBar defaultTimeBar = (DefaultTimeBar) view;
                if (this.f18453B) {
                    defaultTimeBar.m20021i(true);
                } else {
                    int i8 = this.f18452A;
                    if (i8 == 1) {
                        defaultTimeBar.m20021i(false);
                    } else if (i8 != 3) {
                        defaultTimeBar.m20022p();
                    }
                }
            }
        }
        for (View view2 : this.f18481z) {
            view2.setVisibility((this.f18453B && m20259X(view2)) ? 4 : 0);
        }
    }

    /* JADX INFO: renamed from: b0 */
    private boolean m20264b0() {
        int width = (this.f18456a.getWidth() - this.f18456a.getPaddingLeft()) - this.f18456a.getPaddingRight();
        int height = (this.f18456a.getHeight() - this.f18456a.getPaddingBottom()) - this.f18456a.getPaddingTop();
        int iM20248C = m20248C(this.f18459d);
        ViewGroup viewGroup = this.f18459d;
        int paddingLeft = iM20248C - (viewGroup != null ? viewGroup.getPaddingLeft() + this.f18459d.getPaddingRight() : 0);
        int iM20247A = m20247A(this.f18459d);
        ViewGroup viewGroup2 = this.f18459d;
        return width <= Math.max(paddingLeft, m20248C(this.f18465j) + m20248C(this.f18467l)) || height <= (iM20247A - (viewGroup2 != null ? viewGroup2.getPaddingTop() + this.f18459d.getPaddingBottom() : 0)) + (m20247A(this.f18460e) * 2);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m20266d(C3999v c3999v, ValueAnimator valueAnimator) {
        c3999v.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = c3999v.f18457b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = c3999v.f18458c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = c3999v.f18459d;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup3 = c3999v.f18461f;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(fFloatValue);
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m20268f(C3999v c3999v, ValueAnimator valueAnimator) {
        c3999v.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        View view = c3999v.f18457b;
        if (view != null) {
            view.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup = c3999v.f18458c;
        if (viewGroup != null) {
            viewGroup.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup2 = c3999v.f18459d;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(fFloatValue);
        }
        ViewGroup viewGroup3 = c3999v.f18461f;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(fFloatValue);
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m20274l(C3999v c3999v, ValueAnimator valueAnimator) {
        c3999v.getClass();
        c3999v.m20288z(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: renamed from: z */
    private void m20288z(float f9) {
        ViewGroup viewGroup = this.f18464i;
        if (viewGroup != null) {
            this.f18464i.setTranslationX((int) (viewGroup.getWidth() * (1.0f - f9)));
        }
        ViewGroup viewGroup2 = this.f18465j;
        if (viewGroup2 != null) {
            viewGroup2.setAlpha(1.0f - f9);
        }
        ViewGroup viewGroup3 = this.f18462g;
        if (viewGroup3 != null) {
            viewGroup3.setAlpha(1.0f - f9);
        }
    }

    /* JADX INFO: renamed from: B */
    public boolean m20289B(View view) {
        return view != null && this.f18481z.contains(view);
    }

    /* JADX INFO: renamed from: D */
    public void m20290D() {
        int i8 = this.f18452A;
        if (i8 == 3 || i8 == 2) {
            return;
        }
        m20296S();
        if (!this.f18455D) {
            m20250F();
        } else if (this.f18452A == 1) {
            m20252I();
        } else {
            m20249E();
        }
    }

    /* JADX INFO: renamed from: G */
    public void m20291G() {
        int i8 = this.f18452A;
        if (i8 == 3 || i8 == 2) {
            return;
        }
        m20296S();
        m20250F();
    }

    /* JADX INFO: renamed from: J */
    public boolean m20292J() {
        return this.f18452A == 0 && this.f18456a.m20127n0();
    }

    /* JADX INFO: renamed from: L */
    public void m20293L() {
        this.f18456a.addOnLayoutChangeListener(this.f18480y);
    }

    /* JADX INFO: renamed from: M */
    public void m20294M() {
        this.f18456a.removeOnLayoutChangeListener(this.f18480y);
    }

    /* JADX INFO: renamed from: N */
    public void m20295N(boolean z8, int i8, int i9, int i10, int i11) {
        View view = this.f18457b;
        if (view != null) {
            view.layout(0, 0, i10 - i8, i11 - i9);
        }
    }

    /* JADX INFO: renamed from: S */
    public void m20296S() {
        this.f18456a.removeCallbacks(this.f18479x);
        this.f18456a.removeCallbacks(this.f18476u);
        this.f18456a.removeCallbacks(this.f18478w);
        this.f18456a.removeCallbacks(this.f18477v);
    }

    /* JADX INFO: renamed from: T */
    public void m20297T() {
        if (this.f18452A == 3) {
            return;
        }
        m20296S();
        int showTimeoutMs = this.f18456a.getShowTimeoutMs();
        if (showTimeoutMs > 0) {
            if (!this.f18455D) {
                m20257R(this.f18479x, showTimeoutMs);
            } else if (this.f18452A == 1) {
                m20257R(this.f18477v, 2000L);
            } else {
                m20257R(this.f18478w, showTimeoutMs);
            }
        }
    }

    /* JADX INFO: renamed from: U */
    public void m20298U(boolean z8) {
        this.f18455D = z8;
    }

    /* JADX INFO: renamed from: V */
    public void m20299V(View view, boolean z8) {
        if (view == null) {
            return;
        }
        if (!z8) {
            view.setVisibility(8);
            this.f18481z.remove(view);
            return;
        }
        if (this.f18453B && m20259X(view)) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
        this.f18481z.add(view);
    }

    /* JADX INFO: renamed from: Y */
    public void m20300Y() {
        if (!this.f18456a.m20127n0()) {
            this.f18456a.setVisibility(0);
            this.f18456a.m20132w0();
            this.f18456a.m20130t0();
        }
        m20260Z();
    }
}
