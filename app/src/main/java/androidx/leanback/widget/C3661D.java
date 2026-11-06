package androidx.leanback.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.leanback.transition.AbstractC3649c;
import androidx.leanback.transition.AbstractC3650d;
import androidx.leanback.transition.AbstractC3651e;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.List;
import p027D.AbstractC0274b;
import p354m0.AbstractC6591b;
import p354m0.AbstractC6593d;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6598i;
import p354m0.AbstractC6602m;

/* JADX INFO: renamed from: androidx.leanback.widget.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3661D {

    /* JADX INFO: renamed from: x */
    static final C3683K f16416x;

    /* JADX INFO: renamed from: a */
    ViewGroup f16417a;

    /* JADX INFO: renamed from: b */
    private VerticalGridView f16418b;

    /* JADX INFO: renamed from: c */
    VerticalGridView f16419c;

    /* JADX INFO: renamed from: d */
    private View f16420d;

    /* JADX INFO: renamed from: e */
    private View f16421e;

    /* JADX INFO: renamed from: f */
    private boolean f16422f;

    /* JADX INFO: renamed from: g */
    private float f16423g;

    /* JADX INFO: renamed from: h */
    private float f16424h;

    /* JADX INFO: renamed from: i */
    private float f16425i;

    /* JADX INFO: renamed from: j */
    private float f16426j;

    /* JADX INFO: renamed from: k */
    private float f16427k;

    /* JADX INFO: renamed from: l */
    private float f16428l;

    /* JADX INFO: renamed from: m */
    private int f16429m;

    /* JADX INFO: renamed from: n */
    private int f16430n;

    /* JADX INFO: renamed from: o */
    private int f16431o;

    /* JADX INFO: renamed from: p */
    private int f16432p;

    /* JADX INFO: renamed from: q */
    private int f16433q;

    /* JADX INFO: renamed from: r */
    private C3774z.h f16434r;

    /* JADX INFO: renamed from: t */
    Object f16436t;

    /* JADX INFO: renamed from: w */
    private float f16439w;

    /* JADX INFO: renamed from: s */
    C3772y f16435s = null;

    /* JADX INFO: renamed from: u */
    private boolean f16437u = true;

    /* JADX INFO: renamed from: v */
    private boolean f16438v = true;

    /* JADX INFO: renamed from: androidx.leanback.widget.D$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements GuidedActionsRelativeLayout.InterfaceC3678a {
        a() {
        }

        @Override // androidx.leanback.widget.GuidedActionsRelativeLayout.InterfaceC3678a
        /* JADX INFO: renamed from: a */
        public boolean mo18022a(KeyEvent keyEvent) {
            C3772y c3772y;
            if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1 || (c3772y = C3661D.this.f16435s) == null) {
                return false;
            }
            if ((!c3772y.m18865w() || !C3661D.this.m18008m()) && (!C3661D.this.f16435s.m18862t() || !C3661D.this.m18007l())) {
                return false;
            }
            C3661D.this.m18001a(true);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.D$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ h f16441n;

        b(h hVar) {
            this.f16441n = hVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C3661D.this.m18011p()) {
                return;
            }
            ((C3774z) C3661D.this.m18003c().getAdapter()).m18891T(this.f16441n);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.D$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements InterfaceC3666F0 {
        c() {
        }

        @Override // androidx.leanback.widget.InterfaceC3666F0
        /* JADX INFO: renamed from: a */
        public void mo18023a(RecyclerView.AbstractC4075F abstractC4075F) {
            h hVar = (h) abstractC4075F;
            if (hVar.m18026O().m18862t()) {
                C3661D.this.m17998Q(hVar, true, false);
            } else {
                C3661D.this.m17993L(hVar);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.D$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d implements InterfaceC3666F0 {
        d() {
        }

        @Override // androidx.leanback.widget.InterfaceC3666F0
        /* JADX INFO: renamed from: a */
        public void mo18023a(RecyclerView.AbstractC4075F abstractC4075F) {
            h hVar = (h) abstractC4075F;
            if (hVar.m18026O().m18862t()) {
                C3661D.this.m17998Q(hVar, true, true);
            } else {
                C3661D.this.m18000V(hVar, true);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.D$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e extends AbstractC3649c {

        /* JADX INFO: renamed from: a */
        Rect f16445a = new Rect();

        e() {
        }

        @Override // androidx.leanback.transition.AbstractC3649c
        /* JADX INFO: renamed from: a */
        public Rect mo17908a(Object obj) {
            int iM18005j = C3661D.this.m18005j();
            this.f16445a.set(0, iM18005j, 0, iM18005j);
            return this.f16445a;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.D$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class f extends AbstractC3651e {
        f() {
        }

        @Override // androidx.leanback.transition.AbstractC3651e
        /* JADX INFO: renamed from: b */
        public void mo17617b(Object obj) {
            C3661D.this.f16436t = null;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.D$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class g {
        /* JADX INFO: renamed from: a */
        static void m18024a(View view, String... strArr) {
            view.setAutofillHints(strArr);
        }

        /* JADX INFO: renamed from: b */
        static void m18025b(View view, int i8) {
            view.setImportantForAutofill(i8);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.D$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class h extends RecyclerView.AbstractC4075F implements InterfaceC3750p {

        /* JADX INFO: renamed from: H */
        C3772y f16448H;

        /* JADX INFO: renamed from: I */
        private View f16449I;

        /* JADX INFO: renamed from: J */
        TextView f16450J;

        /* JADX INFO: renamed from: K */
        TextView f16451K;

        /* JADX INFO: renamed from: L */
        View f16452L;

        /* JADX INFO: renamed from: M */
        ImageView f16453M;

        /* JADX INFO: renamed from: N */
        ImageView f16454N;

        /* JADX INFO: renamed from: O */
        ImageView f16455O;

        /* JADX INFO: renamed from: P */
        int f16456P;

        /* JADX INFO: renamed from: Q */
        private final boolean f16457Q;

        /* JADX INFO: renamed from: R */
        Animator f16458R;

        /* JADX INFO: renamed from: S */
        final View.AccessibilityDelegate f16459S;

        /* JADX INFO: renamed from: androidx.leanback.widget.D$h$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends View.AccessibilityDelegate {
            a() {
            }

            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                C3772y c3772y = h.this.f16448H;
                accessibilityEvent.setChecked(c3772y != null && c3772y.m18837A());
            }

            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                C3772y c3772y = h.this.f16448H;
                boolean z8 = false;
                accessibilityNodeInfo.setCheckable((c3772y == null || c3772y.m18852j() == 0) ? false : true);
                C3772y c3772y2 = h.this.f16448H;
                if (c3772y2 != null && c3772y2.m18837A()) {
                    z8 = true;
                }
                accessibilityNodeInfo.setChecked(z8);
            }
        }

        /* JADX INFO: renamed from: androidx.leanback.widget.D$h$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class b extends AnimatorListenerAdapter {
            b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                h.this.f16458R = null;
            }
        }

        public h(View view, boolean z8) {
            super(view);
            this.f16456P = 0;
            a aVar = new a();
            this.f16459S = aVar;
            this.f16449I = view.findViewById(AbstractC6596g.f29091M);
            this.f16450J = (TextView) view.findViewById(AbstractC6596g.f29094P);
            this.f16452L = view.findViewById(AbstractC6596g.f29086H);
            this.f16451K = (TextView) view.findViewById(AbstractC6596g.f29092N);
            this.f16453M = (ImageView) view.findViewById(AbstractC6596g.f29093O);
            this.f16454N = (ImageView) view.findViewById(AbstractC6596g.f29089K);
            this.f16455O = (ImageView) view.findViewById(AbstractC6596g.f29090L);
            this.f16457Q = z8;
            view.setAccessibilityDelegate(aVar);
        }

        /* JADX INFO: renamed from: O */
        public C3772y m18026O() {
            return this.f16448H;
        }

        /* JADX INFO: renamed from: P */
        public TextView m18027P() {
            return this.f16451K;
        }

        /* JADX INFO: renamed from: Q */
        public EditText m18028Q() {
            TextView textView = this.f16451K;
            if (textView instanceof EditText) {
                return (EditText) textView;
            }
            return null;
        }

        /* JADX INFO: renamed from: R */
        public EditText m18029R() {
            TextView textView = this.f16450J;
            if (textView instanceof EditText) {
                return (EditText) textView;
            }
            return null;
        }

        /* JADX INFO: renamed from: S */
        public View m18030S() {
            int i8 = this.f16456P;
            if (i8 == 1) {
                return this.f16450J;
            }
            if (i8 == 2) {
                return this.f16451K;
            }
            if (i8 != 3) {
                return null;
            }
            return this.f16452L;
        }

        /* JADX INFO: renamed from: T */
        public TextView m18031T() {
            return this.f16450J;
        }

        /* JADX INFO: renamed from: U */
        public boolean m18032U() {
            return this.f16456P != 0;
        }

        /* JADX INFO: renamed from: V */
        public boolean m18033V() {
            int i8 = this.f16456P;
            return i8 == 1 || i8 == 2;
        }

        /* JADX INFO: renamed from: W */
        public boolean m18034W() {
            return this.f16457Q;
        }

        /* JADX INFO: renamed from: X */
        void m18035X(boolean z8) {
            Animator animator = this.f16458R;
            if (animator != null) {
                animator.cancel();
                this.f16458R = null;
            }
            int i8 = z8 ? AbstractC6591b.f28975i : AbstractC6591b.f28978l;
            Context context = this.f18936n.getContext();
            TypedValue typedValue = new TypedValue();
            if (context.getTheme().resolveAttribute(i8, typedValue, true)) {
                Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, typedValue.resourceId);
                this.f16458R = animatorLoadAnimator;
                animatorLoadAnimator.setTarget(this.f18936n);
                this.f16458R.addListener(new b());
                this.f16458R.start();
            }
        }

        /* JADX INFO: renamed from: Y */
        void m18036Y(boolean z8) {
            this.f16452L.setActivated(z8);
            View view = this.f18936n;
            if (view instanceof GuidedActionItemContainer) {
                ((GuidedActionItemContainer) view).m18287b(!z8);
            }
        }

        @Override // androidx.leanback.widget.InterfaceC3750p
        /* JADX INFO: renamed from: a */
        public Object mo18037a(Class cls) {
            if (cls == C3683K.class) {
                return C3661D.f16416x;
            }
            return null;
        }
    }

    static {
        C3683K c3683k = new C3683K();
        f16416x = c3683k;
        C3683K.a aVar = new C3683K.a();
        aVar.m18342k(AbstractC6596g.f29094P);
        aVar.m18337f(true);
        aVar.m18339h(0);
        aVar.m18341j(true);
        aVar.m18340i(0.0f);
        c3683k.m18331b(new C3683K.a[]{aVar});
    }

    /* JADX INFO: renamed from: R */
    private boolean m17973R(ImageView imageView, C3772y c3772y) {
        Drawable drawableM18526a;
        if (imageView != null) {
            drawableM18526a = c3772y.m18526a();
            if (drawableM18526a != null) {
                imageView.setImageLevel(drawableM18526a.getLevel());
                imageView.setImageDrawable(drawableM18526a);
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        } else {
            drawableM18526a = null;
        }
        return drawableM18526a != null;
    }

    /* JADX INFO: renamed from: S */
    private static void m17974S(TextView textView, int i8) {
        if (i8 == 1) {
            textView.setSingleLine(true);
        } else {
            textView.setSingleLine(false);
            textView.setMaxLines(i8);
        }
    }

    /* JADX INFO: renamed from: U */
    private void m17975U(EditText editText) {
        if (editText != null) {
            editText.setImeOptions(5);
        }
    }

    /* JADX INFO: renamed from: W */
    private void m17976W(h hVar) {
        if (!hVar.m18034W()) {
            if (this.f16435s == null) {
                hVar.f18936n.setVisibility(0);
                hVar.f18936n.setTranslationY(0.0f);
                if (hVar.f16452L != null) {
                    hVar.m18036Y(false);
                }
            } else if (hVar.m18026O() == this.f16435s) {
                hVar.f18936n.setVisibility(0);
                if (hVar.m18026O().m18865w()) {
                    hVar.f18936n.setTranslationY(m18005j() - hVar.f18936n.getBottom());
                } else if (hVar.f16452L != null) {
                    hVar.f18936n.setTranslationY(0.0f);
                    hVar.m18036Y(true);
                }
            } else {
                hVar.f18936n.setVisibility(4);
                hVar.f18936n.setTranslationY(0.0f);
            }
        }
        if (hVar.f16455O != null) {
            m18018w(hVar, hVar.m18026O());
        }
    }

    /* JADX INFO: renamed from: d */
    private int m17977d(TextView textView) {
        return (this.f16433q - (this.f16432p * 2)) - ((this.f16430n * 2) * textView.getLineHeight());
    }

    /* JADX INFO: renamed from: e */
    private static int m17978e(Context context, TypedValue typedValue, int i8) {
        context.getTheme().resolveAttribute(i8, typedValue, true);
        return context.getResources().getDimensionPixelSize(typedValue.resourceId);
    }

    /* JADX INFO: renamed from: f */
    private static float m17979f(Context context, TypedValue typedValue, int i8) {
        context.getTheme().resolveAttribute(i8, typedValue, true);
        return typedValue.getFloat();
    }

    /* JADX INFO: renamed from: g */
    private static float m17980g(Resources resources, TypedValue typedValue, int i8) {
        resources.getValue(i8, typedValue, true);
        return typedValue.getFloat();
    }

    /* JADX INFO: renamed from: h */
    private static int m17981h(Context context, TypedValue typedValue, int i8) {
        context.getTheme().resolveAttribute(i8, typedValue, true);
        return context.getResources().getInteger(typedValue.resourceId);
    }

    /* JADX INFO: renamed from: A */
    public h m17982A(ViewGroup viewGroup, int i8) {
        if (i8 == 0) {
            return m18021z(viewGroup);
        }
        return new h(LayoutInflater.from(viewGroup.getContext()).inflate(m17990I(i8), viewGroup, false), viewGroup == this.f16419c);
    }

    /* JADX INFO: renamed from: B */
    public void m17983B() {
        this.f16435s = null;
        this.f16436t = null;
        this.f16418b = null;
        this.f16419c = null;
        this.f16420d = null;
        this.f16421e = null;
        this.f16417a = null;
    }

    /* JADX INFO: renamed from: C */
    void m17984C(h hVar, boolean z8, boolean z9) {
        C3774z.h hVar2;
        if (z8) {
            m18000V(hVar, z9);
            hVar.f18936n.setFocusable(false);
            hVar.f16452L.requestFocus();
            hVar.f16452L.setOnClickListener(new b(hVar));
            return;
        }
        if (m17992K(hVar, hVar.m18026O()) && (hVar2 = this.f16434r) != null) {
            hVar2.mo17792a(hVar.m18026O());
        }
        hVar.f18936n.setFocusable(true);
        hVar.f18936n.requestFocus();
        m18000V(null, z9);
        hVar.f16452L.setOnClickListener(null);
        hVar.f16452L.setClickable(false);
    }

    /* JADX INFO: renamed from: E */
    protected void m17986E(h hVar, boolean z8, boolean z9) {
        C3772y c3772yM18026O = hVar.m18026O();
        TextView textViewM18031T = hVar.m18031T();
        TextView textViewM18027P = hVar.m18027P();
        if (z8) {
            CharSequence charSequenceM18858p = c3772yM18026O.m18858p();
            if (textViewM18031T != null && charSequenceM18858p != null) {
                textViewM18031T.setText(charSequenceM18858p);
            }
            CharSequence charSequenceM18856n = c3772yM18026O.m18856n();
            if (textViewM18027P != null && charSequenceM18856n != null) {
                textViewM18027P.setText(charSequenceM18856n);
            }
            if (c3772yM18026O.m18838B()) {
                if (textViewM18027P != null) {
                    textViewM18027P.setVisibility(0);
                    textViewM18027P.setInputType(c3772yM18026O.m18854l());
                    textViewM18027P.requestFocusFromTouch();
                }
                hVar.f16456P = 2;
            } else if (c3772yM18026O.m18839C()) {
                if (textViewM18031T != null) {
                    textViewM18031T.setInputType(c3772yM18026O.m18857o());
                    textViewM18031T.requestFocusFromTouch();
                }
                hVar.f16456P = 1;
            } else if (hVar.f16452L != null) {
                m17984C(hVar, z8, z9);
                hVar.f16456P = 3;
            }
        } else {
            if (textViewM18031T != null) {
                textViewM18031T.setText(c3772yM18026O.m18861s());
            }
            if (textViewM18027P != null) {
                textViewM18027P.setText(c3772yM18026O.m18853k());
            }
            int i8 = hVar.f16456P;
            if (i8 == 2) {
                if (textViewM18027P != null) {
                    textViewM18027P.setVisibility(TextUtils.isEmpty(c3772yM18026O.m18853k()) ? 8 : 0);
                    textViewM18027P.setInputType(c3772yM18026O.m18855m());
                }
            } else if (i8 == 1) {
                if (textViewM18031T != null) {
                    textViewM18031T.setInputType(c3772yM18026O.m18859q());
                }
            } else if (i8 == 3 && hVar.f16452L != null) {
                m17984C(hVar, z8, z9);
            }
            hVar.f16456P = 0;
        }
        m17985D(hVar, c3772yM18026O, z8);
    }

    /* JADX INFO: renamed from: H */
    public int m17989H() {
        return AbstractC6598i.f29190l;
    }

    /* JADX INFO: renamed from: I */
    public int m17990I(int i8) {
        if (i8 == 0) {
            return m17989H();
        }
        if (i8 == 1) {
            return AbstractC6598i.f29189k;
        }
        throw new RuntimeException("ViewType " + i8 + " not supported in GuidedActionsStylist");
    }

    /* JADX INFO: renamed from: J */
    public int m17991J() {
        return this.f16422f ? AbstractC6598i.f29191m : AbstractC6598i.f29188j;
    }

    /* JADX INFO: renamed from: K */
    public boolean m17992K(h hVar, C3772y c3772y) {
        return false;
    }

    /* JADX INFO: renamed from: L */
    public void m17993L(h hVar) {
        if (hVar == null) {
            this.f16435s = null;
            this.f16418b.setPruneChild(true);
        } else if (hVar.m18026O() != this.f16435s) {
            this.f16435s = hVar.m18026O();
            this.f16418b.setPruneChild(false);
        }
        this.f16418b.setAnimateChildLayout(false);
        int childCount = this.f16418b.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            VerticalGridView verticalGridView = this.f16418b;
            m17976W((h) verticalGridView.m20952n0(verticalGridView.getChildAt(i8)));
        }
    }

    /* JADX INFO: renamed from: M */
    void m17994M(C3772y c3772y, boolean z8) {
        VerticalGridView verticalGridView = this.f16419c;
        if (verticalGridView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) verticalGridView.getLayoutParams();
            C3774z c3774z = (C3774z) this.f16419c.getAdapter();
            if (z8) {
                marginLayoutParams.topMargin = -2;
                marginLayoutParams.height = -1;
                this.f16419c.setLayoutParams(marginLayoutParams);
                this.f16419c.setVisibility(0);
                this.f16420d.setVisibility(0);
                this.f16419c.requestFocus();
                c3774z.m18892U(c3772y.m18860r());
                return;
            }
            marginLayoutParams.topMargin = this.f16418b.getLayoutManager().mo20788I(((C3774z) this.f16418b.getAdapter()).m18890S(c3772y)).getBottom();
            marginLayoutParams.height = 0;
            this.f16419c.setVisibility(4);
            this.f16420d.setVisibility(4);
            this.f16419c.setLayoutParams(marginLayoutParams);
            c3774z.m18892U(Collections.EMPTY_LIST);
            this.f16418b.requestFocus();
        }
    }

    /* JADX INFO: renamed from: N */
    public void m17995N() {
        if (this.f16417a != null) {
            throw new IllegalStateException("setAsButtonActions() must be called before creating views");
        }
        this.f16422f = true;
    }

    /* JADX INFO: renamed from: O */
    public void m17996O(C3774z.h hVar) {
        this.f16434r = hVar;
    }

    /* JADX INFO: renamed from: P */
    void m17997P(h hVar, boolean z8) {
        m17998Q(hVar, z8, true);
    }

    /* JADX INFO: renamed from: Q */
    void m17998Q(h hVar, boolean z8, boolean z9) {
        if (z8 == hVar.m18032U() || m18011p()) {
            return;
        }
        m17986E(hVar, z8, z9);
    }

    /* JADX INFO: renamed from: T */
    protected void m17999T(h hVar, C3772y c3772y) {
        m17975U(hVar.m18029R());
        m17975U(hVar.m18028Q());
    }

    /* JADX INFO: renamed from: V */
    void m18000V(h hVar, boolean z8) {
        h hVar2;
        int childCount = this.f16418b.getChildCount();
        int i8 = 0;
        while (true) {
            if (i8 >= childCount) {
                hVar2 = null;
                break;
            }
            VerticalGridView verticalGridView = this.f16418b;
            hVar2 = (h) verticalGridView.m20952n0(verticalGridView.getChildAt(i8));
            if ((hVar == null && hVar2.f18936n.getVisibility() == 0) || (hVar != null && hVar2.m18026O() == hVar.m18026O())) {
                break;
            } else {
                i8++;
            }
        }
        if (hVar2 == null) {
            return;
        }
        boolean z9 = hVar != null;
        boolean zM18865w = hVar2.m18026O().m18865w();
        if (z8) {
            Object objM17921j = AbstractC3650d.m17921j(false);
            Object objM17918g = AbstractC3650d.m17918g(112, zM18865w ? hVar2.f18936n.getHeight() : hVar2.f18936n.getHeight() * 0.5f);
            AbstractC3650d.m17934w(objM17918g, new e());
            Object objM17916e = AbstractC3650d.m17916e();
            Object objM17915d = AbstractC3650d.m17915d(false);
            Object objM17919h = AbstractC3650d.m17919h(3);
            Object objM17915d2 = AbstractC3650d.m17915d(false);
            if (hVar == null) {
                AbstractC3650d.m17909A(objM17918g, 150L);
                AbstractC3650d.m17909A(objM17916e, 100L);
                AbstractC3650d.m17909A(objM17915d, 100L);
                AbstractC3650d.m17909A(objM17915d2, 100L);
            } else {
                AbstractC3650d.m17909A(objM17919h, 100L);
                AbstractC3650d.m17909A(objM17915d2, 50L);
                AbstractC3650d.m17909A(objM17916e, 50L);
                AbstractC3650d.m17909A(objM17915d, 50L);
            }
            for (int i9 = 0; i9 < childCount; i9++) {
                VerticalGridView verticalGridView2 = this.f16418b;
                h hVar3 = (h) verticalGridView2.m20952n0(verticalGridView2.getChildAt(i9));
                if (hVar3 != hVar2) {
                    AbstractC3650d.m17929r(objM17918g, hVar3.f18936n);
                    AbstractC3650d.m17923l(objM17919h, hVar3.f18936n, true);
                } else if (zM18865w) {
                    AbstractC3650d.m17929r(objM17916e, hVar3.f18936n);
                    AbstractC3650d.m17929r(objM17915d, hVar3.f18936n);
                }
            }
            AbstractC3650d.m17929r(objM17915d2, this.f16419c);
            AbstractC3650d.m17929r(objM17915d2, this.f16420d);
            AbstractC3650d.m17912a(objM17921j, objM17918g);
            if (zM18865w) {
                AbstractC3650d.m17912a(objM17921j, objM17916e);
                AbstractC3650d.m17912a(objM17921j, objM17915d);
            }
            AbstractC3650d.m17912a(objM17921j, objM17919h);
            AbstractC3650d.m17912a(objM17921j, objM17915d2);
            this.f16436t = objM17921j;
            AbstractC3650d.m17913b(objM17921j, new f());
            if (z9 && zM18865w) {
                int bottom = hVar.f18936n.getBottom();
                VerticalGridView verticalGridView3 = this.f16419c;
                verticalGridView3.offsetTopAndBottom(bottom - verticalGridView3.getTop());
                View view = this.f16420d;
                view.offsetTopAndBottom(bottom - view.getTop());
            }
            AbstractC3650d.m17914c(this.f16417a, this.f16436t);
        }
        m17993L(hVar);
        if (zM18865w) {
            m17994M(hVar2.m18026O(), z9);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18001a(boolean z8) {
        if (m18011p() || this.f16435s == null) {
            return;
        }
        boolean z9 = m18009n() && z8;
        int iM18890S = ((C3774z) m18003c().getAdapter()).m18890S(this.f16435s);
        if (iM18890S < 0) {
            return;
        }
        if (this.f16435s.m18862t()) {
            m17998Q((h) m18003c().m20933e0(iM18890S), false, z9);
        } else {
            m18000V(null, z9);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m18002b(C3772y c3772y, boolean z8) {
        int iM18890S;
        if (m18011p() || this.f16435s != null || (iM18890S = ((C3774z) m18003c().getAdapter()).m18890S(c3772y)) < 0) {
            return;
        }
        if (m18009n() && z8) {
            m18003c().m18582X1(iM18890S, new d());
            return;
        }
        m18003c().m18582X1(iM18890S, new c());
        if (c3772y.m18865w()) {
            m17994M(c3772y, true);
        }
    }

    /* JADX INFO: renamed from: c */
    public VerticalGridView m18003c() {
        return this.f16418b;
    }

    /* JADX INFO: renamed from: i */
    public int m18004i(C3772y c3772y) {
        return 0;
    }

    /* JADX INFO: renamed from: j */
    int m18005j() {
        return (int) ((this.f16439w * this.f16418b.getHeight()) / 100.0f);
    }

    /* JADX INFO: renamed from: k */
    public VerticalGridView m18006k() {
        return this.f16419c;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m18007l() {
        return this.f16438v;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m18008m() {
        return this.f16437u;
    }

    /* JADX INFO: renamed from: n */
    public boolean m18009n() {
        return true;
    }

    /* JADX INFO: renamed from: o */
    public boolean m18010o() {
        return this.f16435s != null;
    }

    /* JADX INFO: renamed from: p */
    public boolean m18011p() {
        return this.f16436t != null;
    }

    /* JADX INFO: renamed from: q */
    public void m18012q(h hVar, boolean z8) {
        KeyEvent.Callback callback = hVar.f16454N;
        if (callback instanceof Checkable) {
            ((Checkable) callback).setChecked(z8);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m18014s(h hVar, boolean z8) {
        hVar.m18035X(z8);
    }

    /* JADX INFO: renamed from: t */
    public void m18015t(h hVar) {
        hVar.m18035X(false);
    }

    /* JADX INFO: renamed from: v */
    public void m18017v(h hVar, C3772y c3772y) {
        if (c3772y.m18852j() == 0) {
            hVar.f16454N.setVisibility(8);
            return;
        }
        hVar.f16454N.setVisibility(0);
        int i8 = c3772y.m18852j() == -1 ? R.attr.listChoiceIndicatorMultiple : R.attr.listChoiceIndicatorSingle;
        Context context = hVar.f16454N.getContext();
        TypedValue typedValue = new TypedValue();
        hVar.f16454N.setImageDrawable(context.getTheme().resolveAttribute(i8, typedValue, true) ? AbstractC0274b.m1182e(context, typedValue.resourceId) : null);
        KeyEvent.Callback callback = hVar.f16454N;
        if (callback instanceof Checkable) {
            ((Checkable) callback).setChecked(c3772y.m18837A());
        }
    }

    /* JADX INFO: renamed from: w */
    public void m18018w(h hVar, C3772y c3772y) {
        boolean zM18864v = c3772y.m18864v();
        boolean zM18865w = c3772y.m18865w();
        if (!zM18864v && !zM18865w) {
            hVar.f16455O.setVisibility(8);
            return;
        }
        hVar.f16455O.setVisibility(0);
        hVar.f16455O.setAlpha(c3772y.m18840D() ? this.f16427k : this.f16428l);
        if (zM18864v) {
            ViewGroup viewGroup = this.f16417a;
            hVar.f16455O.setRotation((viewGroup == null || viewGroup.getLayoutDirection() != 1) ? 0.0f : 180.0f);
        } else if (c3772y == this.f16435s) {
            hVar.f16455O.setRotation(270.0f);
        } else {
            hVar.f16455O.setRotation(90.0f);
        }
    }

    /* JADX INFO: renamed from: x */
    public void m18019x(h hVar, C3772y c3772y) {
        hVar.f16448H = c3772y;
        TextView textView = hVar.f16450J;
        if (textView != null) {
            textView.setInputType(c3772y.m18859q());
            hVar.f16450J.setText(c3772y.m18861s());
            hVar.f16450J.setAlpha(c3772y.m18840D() ? this.f16423g : this.f16424h);
            hVar.f16450J.setFocusable(false);
            hVar.f16450J.setClickable(false);
            hVar.f16450J.setLongClickable(false);
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 28) {
                if (c3772y.m18839C()) {
                    g.m18024a(hVar.f16450J, c3772y.m18851i());
                } else {
                    g.m18024a(hVar.f16450J, null);
                }
            } else if (i8 >= 26) {
                g.m18025b(hVar.f16450J, 2);
            }
        }
        TextView textView2 = hVar.f16451K;
        if (textView2 != null) {
            textView2.setInputType(c3772y.m18855m());
            hVar.f16451K.setText(c3772y.m18853k());
            hVar.f16451K.setVisibility(TextUtils.isEmpty(c3772y.m18853k()) ? 8 : 0);
            hVar.f16451K.setAlpha(c3772y.m18840D() ? this.f16425i : this.f16426j);
            hVar.f16451K.setFocusable(false);
            hVar.f16451K.setClickable(false);
            hVar.f16451K.setLongClickable(false);
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 28) {
                if (c3772y.m18838B()) {
                    g.m18024a(hVar.f16451K, c3772y.m18851i());
                } else {
                    g.m18024a(hVar.f16451K, null);
                }
            } else if (i9 >= 26) {
                g.m18025b(hVar.f16450J, 2);
            }
        }
        if (hVar.f16454N != null) {
            m18017v(hVar, c3772y);
        }
        m17973R(hVar.f16453M, c3772y);
        if (c3772y.m18863u()) {
            TextView textView3 = hVar.f16450J;
            if (textView3 != null) {
                m17974S(textView3, this.f16430n);
                TextView textView4 = hVar.f16450J;
                textView4.setInputType(textView4.getInputType() | 131072);
                TextView textView5 = hVar.f16451K;
                if (textView5 != null) {
                    textView5.setInputType(textView5.getInputType() | 131072);
                    hVar.f16451K.setMaxHeight(m17977d(hVar.f16450J));
                }
            }
        } else {
            TextView textView6 = hVar.f16450J;
            if (textView6 != null) {
                m17974S(textView6, this.f16429m);
            }
            TextView textView7 = hVar.f16451K;
            if (textView7 != null) {
                m17974S(textView7, this.f16431o);
            }
        }
        if (hVar.f16452L != null) {
            m18016u(hVar, c3772y);
        }
        m17998Q(hVar, false, false);
        if (c3772y.m18841E()) {
            hVar.f18936n.setFocusable(true);
            ((ViewGroup) hVar.f18936n).setDescendantFocusability(131072);
        } else {
            hVar.f18936n.setFocusable(false);
            ((ViewGroup) hVar.f18936n).setDescendantFocusability(393216);
        }
        m17999T(hVar, c3772y);
        m17976W(hVar);
    }

    /* JADX INFO: renamed from: y */
    public View m18020y(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        float f9 = layoutInflater.getContext().getTheme().obtainStyledAttributes(AbstractC6602m.f29243a).getFloat(AbstractC6602m.f29245b, 40.0f);
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(m17991J(), viewGroup, false);
        this.f16417a = viewGroup2;
        this.f16421e = viewGroup2.findViewById(this.f16422f ? AbstractC6596g.f29088J : AbstractC6596g.f29087I);
        ViewGroup viewGroup3 = this.f16417a;
        if (viewGroup3 instanceof VerticalGridView) {
            this.f16418b = (VerticalGridView) viewGroup3;
        } else {
            VerticalGridView verticalGridView = (VerticalGridView) viewGroup3.findViewById(this.f16422f ? AbstractC6596g.f29096R : AbstractC6596g.f29095Q);
            this.f16418b = verticalGridView;
            if (verticalGridView == null) {
                throw new IllegalStateException("No ListView exists.");
            }
            verticalGridView.setWindowAlignmentOffsetPercent(f9);
            this.f16418b.setWindowAlignment(0);
            if (!this.f16422f) {
                this.f16419c = (VerticalGridView) this.f16417a.findViewById(AbstractC6596g.f29097S);
                this.f16420d = this.f16417a.findViewById(AbstractC6596g.f29098T);
            }
        }
        this.f16418b.setFocusable(false);
        this.f16418b.setFocusableInTouchMode(false);
        Context context = this.f16417a.getContext();
        TypedValue typedValue = new TypedValue();
        this.f16427k = m17979f(context, typedValue, AbstractC6591b.f28974h);
        this.f16428l = m17979f(context, typedValue, AbstractC6591b.f28973g);
        this.f16429m = m17981h(context, typedValue, AbstractC6591b.f28977k);
        this.f16430n = m17981h(context, typedValue, AbstractC6591b.f28976j);
        this.f16431o = m17981h(context, typedValue, AbstractC6591b.f28972f);
        this.f16432p = m17978e(context, typedValue, AbstractC6591b.f28979m);
        this.f16433q = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getHeight();
        this.f16423g = m17980g(context.getResources(), typedValue, AbstractC6593d.f29052x);
        this.f16424h = m17980g(context.getResources(), typedValue, AbstractC6593d.f29050v);
        this.f16425i = m17980g(context.getResources(), typedValue, AbstractC6593d.f29051w);
        this.f16426j = m17980g(context.getResources(), typedValue, AbstractC6593d.f29049u);
        this.f16439w = GuidanceStylingRelativeLayout.m18286a(context);
        View view = this.f16421e;
        if (view instanceof GuidedActionsRelativeLayout) {
            ((GuidedActionsRelativeLayout) view).m18288a(new a());
        }
        return this.f16417a;
    }

    /* JADX INFO: renamed from: z */
    public h m18021z(ViewGroup viewGroup) {
        return new h(LayoutInflater.from(viewGroup.getContext()).inflate(m17989H(), viewGroup, false), viewGroup == this.f16419c);
    }

    /* JADX INFO: renamed from: F */
    public void m17987F(List list) {
    }

    /* JADX INFO: renamed from: G */
    public void m17988G(List list) {
    }

    /* JADX INFO: renamed from: r */
    public void m18013r(h hVar, boolean z8) {
    }

    /* JADX INFO: renamed from: u */
    public void m18016u(h hVar, C3772y c3772y) {
    }

    /* JADX INFO: renamed from: D */
    protected void m17985D(h hVar, C3772y c3772y, boolean z8) {
    }
}
