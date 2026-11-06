package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p135P.AbstractC1883a0;
import p408s.C7161a;
import p408s.C7169i;

/* JADX INFO: renamed from: androidx.transition.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4160k implements Cloneable {

    /* JADX INFO: renamed from: V */
    private static final Animator[] f19430V = new Animator[0];

    /* JADX INFO: renamed from: W */
    private static final int[] f19431W = {2, 1, 3, 4};

    /* JADX INFO: renamed from: X */
    private static final AbstractC4156g f19432X = new a();

    /* JADX INFO: renamed from: Y */
    private static ThreadLocal f19433Y = new ThreadLocal();

    /* JADX INFO: renamed from: G */
    private ArrayList f19440G;

    /* JADX INFO: renamed from: H */
    private ArrayList f19441H;

    /* JADX INFO: renamed from: I */
    private f[] f19442I;

    /* JADX INFO: renamed from: S */
    private e f19452S;

    /* JADX INFO: renamed from: T */
    private C7161a f19453T;

    /* JADX INFO: renamed from: n */
    private String f19455n = getClass().getName();

    /* JADX INFO: renamed from: o */
    private long f19456o = -1;

    /* JADX INFO: renamed from: p */
    long f19457p = -1;

    /* JADX INFO: renamed from: q */
    private TimeInterpolator f19458q = null;

    /* JADX INFO: renamed from: r */
    ArrayList f19459r = new ArrayList();

    /* JADX INFO: renamed from: s */
    ArrayList f19460s = new ArrayList();

    /* JADX INFO: renamed from: t */
    private ArrayList f19461t = null;

    /* JADX INFO: renamed from: u */
    private ArrayList f19462u = null;

    /* JADX INFO: renamed from: v */
    private ArrayList f19463v = null;

    /* JADX INFO: renamed from: w */
    private ArrayList f19464w = null;

    /* JADX INFO: renamed from: x */
    private ArrayList f19465x = null;

    /* JADX INFO: renamed from: y */
    private ArrayList f19466y = null;

    /* JADX INFO: renamed from: z */
    private ArrayList f19467z = null;

    /* JADX INFO: renamed from: A */
    private ArrayList f19434A = null;

    /* JADX INFO: renamed from: B */
    private ArrayList f19435B = null;

    /* JADX INFO: renamed from: C */
    private C4174y f19436C = new C4174y();

    /* JADX INFO: renamed from: D */
    private C4174y f19437D = new C4174y();

    /* JADX INFO: renamed from: E */
    C4171v f19438E = null;

    /* JADX INFO: renamed from: F */
    private int[] f19439F = f19431W;

    /* JADX INFO: renamed from: J */
    boolean f19443J = false;

    /* JADX INFO: renamed from: K */
    ArrayList f19444K = new ArrayList();

    /* JADX INFO: renamed from: L */
    private Animator[] f19445L = f19430V;

    /* JADX INFO: renamed from: M */
    int f19446M = 0;

    /* JADX INFO: renamed from: N */
    private boolean f19447N = false;

    /* JADX INFO: renamed from: O */
    boolean f19448O = false;

    /* JADX INFO: renamed from: P */
    private AbstractC4160k f19449P = null;

    /* JADX INFO: renamed from: Q */
    private ArrayList f19450Q = null;

    /* JADX INFO: renamed from: R */
    ArrayList f19451R = new ArrayList();

    /* JADX INFO: renamed from: U */
    private AbstractC4156g f19454U = f19432X;

    /* JADX INFO: renamed from: androidx.transition.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC4156g {
        a() {
        }

        @Override // androidx.transition.AbstractC4156g
        /* JADX INFO: renamed from: a */
        public Path mo21791a(float f9, float f10, float f11, float f12) {
            Path path = new Path();
            path.moveTo(f9, f10);
            path.lineTo(f11, f12);
            return path;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C7161a f19468a;

        b(C7161a c7161a) {
            this.f19468a = c7161a;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f19468a.remove(animator);
            AbstractC4160k.this.f19444K.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AbstractC4160k.this.f19444K.add(animator);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC4160k.this.m21840t();
            animator.removeListener(this);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d {

        /* JADX INFO: renamed from: a */
        View f19471a;

        /* JADX INFO: renamed from: b */
        String f19472b;

        /* JADX INFO: renamed from: c */
        C4173x f19473c;

        /* JADX INFO: renamed from: d */
        WindowId f19474d;

        /* JADX INFO: renamed from: e */
        AbstractC4160k f19475e;

        /* JADX INFO: renamed from: f */
        Animator f19476f;

        d(View view, String str, AbstractC4160k abstractC4160k, WindowId windowId, C4173x c4173x, Animator animator) {
            this.f19471a = view;
            this.f19472b = str;
            this.f19473c = c4173x;
            this.f19474d = windowId;
            this.f19475e = abstractC4160k;
            this.f19476f = animator;
        }
    }

    /* JADX INFO: renamed from: androidx.transition.k$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class e {
    }

    /* JADX INFO: renamed from: androidx.transition.k$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo21760a(AbstractC4160k abstractC4160k);

        /* JADX INFO: renamed from: b */
        void mo21761b(AbstractC4160k abstractC4160k);

        /* JADX INFO: renamed from: c */
        void mo21762c(AbstractC4160k abstractC4160k, boolean z8);

        /* JADX INFO: renamed from: d */
        void mo21763d(AbstractC4160k abstractC4160k);

        /* JADX INFO: renamed from: e */
        void mo21764e(AbstractC4160k abstractC4160k);

        /* JADX INFO: renamed from: f */
        void mo21765f(AbstractC4160k abstractC4160k, boolean z8);

        /* JADX INFO: renamed from: g */
        void mo21766g(AbstractC4160k abstractC4160k);
    }

    /* JADX INFO: renamed from: androidx.transition.k$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface g {

        /* JADX INFO: renamed from: a */
        public static final g f19477a = new g() { // from class: androidx.transition.m
            @Override // androidx.transition.AbstractC4160k.g
            /* JADX INFO: renamed from: a */
            public final void mo21846a(AbstractC4160k.f fVar, AbstractC4160k abstractC4160k, boolean z8) {
                fVar.mo21765f(abstractC4160k, z8);
            }
        };

        /* JADX INFO: renamed from: b */
        public static final g f19478b = new g() { // from class: androidx.transition.n
            @Override // androidx.transition.AbstractC4160k.g
            /* JADX INFO: renamed from: a */
            public final void mo21846a(AbstractC4160k.f fVar, AbstractC4160k abstractC4160k, boolean z8) {
                fVar.mo21762c(abstractC4160k, z8);
            }
        };

        /* JADX INFO: renamed from: c */
        public static final g f19479c = new g() { // from class: androidx.transition.o
            @Override // androidx.transition.AbstractC4160k.g
            /* JADX INFO: renamed from: a */
            public final void mo21846a(AbstractC4160k.f fVar, AbstractC4160k abstractC4160k, boolean z8) {
                fVar.mo21764e(abstractC4160k);
            }
        };

        /* JADX INFO: renamed from: d */
        public static final g f19480d = new g() { // from class: androidx.transition.p
            @Override // androidx.transition.AbstractC4160k.g
            /* JADX INFO: renamed from: a */
            public final void mo21846a(AbstractC4160k.f fVar, AbstractC4160k abstractC4160k, boolean z8) {
                fVar.mo21761b(abstractC4160k);
            }
        };

        /* JADX INFO: renamed from: e */
        public static final g f19481e = new g() { // from class: androidx.transition.q
            @Override // androidx.transition.AbstractC4160k.g
            /* JADX INFO: renamed from: a */
            public final void mo21846a(AbstractC4160k.f fVar, AbstractC4160k abstractC4160k, boolean z8) {
                fVar.mo21766g(abstractC4160k);
            }
        };

        /* JADX INFO: renamed from: a */
        void mo21846a(f fVar, AbstractC4160k abstractC4160k, boolean z8);
    }

    /* JADX INFO: renamed from: D */
    private static C7161a m21795D() {
        C7161a c7161a = (C7161a) f19433Y.get();
        if (c7161a != null) {
            return c7161a;
        }
        C7161a c7161a2 = new C7161a();
        f19433Y.set(c7161a2);
        return c7161a2;
    }

    /* JADX INFO: renamed from: N */
    private static boolean m21796N(C4173x c4173x, C4173x c4173x2, String str) {
        Object obj = c4173x.f19498a.get(str);
        Object obj2 = c4173x2.f19498a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* JADX INFO: renamed from: O */
    private void m21797O(C7161a c7161a, C7161a c7161a2, SparseArray sparseArray, SparseArray sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i8 = 0; i8 < size; i8++) {
            View view2 = (View) sparseArray.valueAt(i8);
            if (view2 != null && m21816M(view2) && (view = (View) sparseArray2.get(sparseArray.keyAt(i8))) != null && m21816M(view)) {
                C4173x c4173x = (C4173x) c7161a.get(view2);
                C4173x c4173x2 = (C4173x) c7161a2.get(view);
                if (c4173x != null && c4173x2 != null) {
                    this.f19440G.add(c4173x);
                    this.f19441H.add(c4173x2);
                    c7161a.remove(view2);
                    c7161a2.remove(view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: P */
    private void m21798P(C7161a c7161a, C7161a c7161a2) {
        C4173x c4173x;
        for (int size = c7161a.size() - 1; size >= 0; size--) {
            View view = (View) c7161a.m33877f(size);
            if (view != null && m21816M(view) && (c4173x = (C4173x) c7161a2.remove(view)) != null && m21816M(c4173x.f19499b)) {
                this.f19440G.add((C4173x) c7161a.mo32274h(size));
                this.f19441H.add(c4173x);
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    private void m21799Q(C7161a c7161a, C7161a c7161a2, C7169i c7169i, C7169i c7169i2) {
        View view;
        int iM33838p = c7169i.m33838p();
        for (int i8 = 0; i8 < iM33838p; i8++) {
            View view2 = (View) c7169i.m33839q(i8);
            if (view2 != null && m21816M(view2) && (view = (View) c7169i2.m33831e(c7169i.m33834i(i8))) != null && m21816M(view)) {
                C4173x c4173x = (C4173x) c7161a.get(view2);
                C4173x c4173x2 = (C4173x) c7161a2.get(view);
                if (c4173x != null && c4173x2 != null) {
                    this.f19440G.add(c4173x);
                    this.f19441H.add(c4173x2);
                    c7161a.remove(view2);
                    c7161a2.remove(view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: R */
    private void m21800R(C7161a c7161a, C7161a c7161a2, C7161a c7161a3, C7161a c7161a4) {
        View view;
        int size = c7161a3.size();
        for (int i8 = 0; i8 < size; i8++) {
            View view2 = (View) c7161a3.m33878j(i8);
            if (view2 != null && m21816M(view2) && (view = (View) c7161a4.get(c7161a3.m33877f(i8))) != null && m21816M(view)) {
                C4173x c4173x = (C4173x) c7161a.get(view2);
                C4173x c4173x2 = (C4173x) c7161a2.get(view);
                if (c4173x != null && c4173x2 != null) {
                    this.f19440G.add(c4173x);
                    this.f19441H.add(c4173x2);
                    c7161a.remove(view2);
                    c7161a2.remove(view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: S */
    private void m21801S(C4174y c4174y, C4174y c4174y2) {
        C7161a c7161a = new C7161a(c4174y.f19501a);
        C7161a c7161a2 = new C7161a(c4174y2.f19501a);
        int i8 = 0;
        while (true) {
            int[] iArr = this.f19439F;
            if (i8 >= iArr.length) {
                m21804c(c7161a, c7161a2);
                return;
            }
            int i9 = iArr[i8];
            if (i9 == 1) {
                m21798P(c7161a, c7161a2);
            } else if (i9 == 2) {
                m21800R(c7161a, c7161a2, c4174y.f19504d, c4174y2.f19504d);
            } else if (i9 == 3) {
                m21797O(c7161a, c7161a2, c4174y.f19502b, c4174y2.f19502b);
            } else if (i9 == 4) {
                m21799Q(c7161a, c7161a2, c4174y.f19503c, c4174y2.f19503c);
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: T */
    private void m21802T(AbstractC4160k abstractC4160k, g gVar, boolean z8) {
        AbstractC4160k abstractC4160k2 = this.f19449P;
        if (abstractC4160k2 != null) {
            abstractC4160k2.m21802T(abstractC4160k, gVar, z8);
        }
        ArrayList arrayList = this.f19450Q;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f19450Q.size();
        f[] fVarArr = this.f19442I;
        if (fVarArr == null) {
            fVarArr = new f[size];
        }
        this.f19442I = null;
        f[] fVarArr2 = (f[]) this.f19450Q.toArray(fVarArr);
        for (int i8 = 0; i8 < size; i8++) {
            gVar.mo21846a(fVarArr2[i8], abstractC4160k, z8);
            fVarArr2[i8] = null;
        }
        this.f19442I = fVarArr2;
    }

    /* JADX INFO: renamed from: a0 */
    private void m21803a0(Animator animator, C7161a c7161a) {
        if (animator != null) {
            animator.addListener(new b(c7161a));
            m21828e(animator);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m21804c(C7161a c7161a, C7161a c7161a2) {
        for (int i8 = 0; i8 < c7161a.size(); i8++) {
            C4173x c4173x = (C4173x) c7161a.m33878j(i8);
            if (m21816M(c4173x.f19499b)) {
                this.f19440G.add(c4173x);
                this.f19441H.add(null);
            }
        }
        for (int i9 = 0; i9 < c7161a2.size(); i9++) {
            C4173x c4173x2 = (C4173x) c7161a2.m33878j(i9);
            if (m21816M(c4173x2.f19499b)) {
                this.f19441H.add(c4173x2);
                this.f19440G.add(null);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m21805d(C4174y c4174y, View view, C4173x c4173x) {
        c4174y.f19501a.put(view, c4173x);
        int id = view.getId();
        if (id >= 0) {
            if (c4174y.f19502b.indexOfKey(id) >= 0) {
                c4174y.f19502b.put(id, null);
            } else {
                c4174y.f19502b.put(id, view);
            }
        }
        String strM8960C = AbstractC1883a0.m8960C(view);
        if (strM8960C != null) {
            if (c4174y.f19504d.containsKey(strM8960C)) {
                c4174y.f19504d.put(strM8960C, null);
            } else {
                c4174y.f19504d.put(strM8960C, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (c4174y.f19503c.m33833h(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    c4174y.f19503c.m33835j(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) c4174y.f19503c.m33831e(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    c4174y.f19503c.m33835j(itemIdAtPosition, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private void m21806h(View view, boolean z8) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList arrayList = this.f19463v;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList arrayList2 = this.f19464w;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList arrayList3 = this.f19465x;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i8 = 0; i8 < size; i8++) {
                        if (((Class) this.f19465x.get(i8)).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    C4173x c4173x = new C4173x(view);
                    if (z8) {
                        mo21751j(c4173x);
                    } else {
                        mo21750g(c4173x);
                    }
                    c4173x.f19500c.add(this);
                    mo21833i(c4173x);
                    if (z8) {
                        m21805d(this.f19436C, view, c4173x);
                    } else {
                        m21805d(this.f19437D, view, c4173x);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList arrayList4 = this.f19467z;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList arrayList5 = this.f19434A;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList arrayList6 = this.f19435B;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i9 = 0; i9 < size2; i9++) {
                                    if (((Class) this.f19435B.get(i9)).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                                m21806h(viewGroup.getChildAt(i10), z8);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public AbstractC4156g m21807A() {
        return this.f19454U;
    }

    /* JADX INFO: renamed from: B */
    public AbstractC4170u m21808B() {
        return null;
    }

    /* JADX INFO: renamed from: C */
    public final AbstractC4160k m21809C() {
        C4171v c4171v = this.f19438E;
        return c4171v != null ? c4171v.m21809C() : this;
    }

    /* JADX INFO: renamed from: E */
    public long m21810E() {
        return this.f19456o;
    }

    /* JADX INFO: renamed from: F */
    public List m21811F() {
        return this.f19459r;
    }

    /* JADX INFO: renamed from: G */
    public List m21812G() {
        return this.f19461t;
    }

    /* JADX INFO: renamed from: H */
    public List m21813H() {
        return this.f19462u;
    }

    /* JADX INFO: renamed from: I */
    public List m21814I() {
        return this.f19460s;
    }

    /* JADX INFO: renamed from: J */
    public String[] mo21748J() {
        return null;
    }

    /* JADX INFO: renamed from: K */
    public C4173x m21815K(View view, boolean z8) {
        C4171v c4171v = this.f19438E;
        if (c4171v != null) {
            return c4171v.m21815K(view, z8);
        }
        return (C4173x) (z8 ? this.f19436C : this.f19437D).f19501a.get(view);
    }

    /* JADX INFO: renamed from: L */
    public boolean mo21749L(C4173x c4173x, C4173x c4173x2) {
        if (c4173x != null && c4173x2 != null) {
            String[] strArrMo21748J = mo21748J();
            if (strArrMo21748J != null) {
                for (String str : strArrMo21748J) {
                    if (m21796N(c4173x, c4173x2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = c4173x.f19498a.keySet().iterator();
                while (it.hasNext()) {
                    if (m21796N(c4173x, c4173x2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: M */
    boolean m21816M(View view) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int id = view.getId();
        ArrayList arrayList3 = this.f19463v;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList arrayList4 = this.f19464w;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList arrayList5 = this.f19465x;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i8 = 0; i8 < size; i8++) {
                if (((Class) this.f19465x.get(i8)).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f19466y != null && AbstractC1883a0.m8960C(view) != null && this.f19466y.contains(AbstractC1883a0.m8960C(view))) {
            return false;
        }
        if ((this.f19459r.size() == 0 && this.f19460s.size() == 0 && (((arrayList = this.f19462u) == null || arrayList.isEmpty()) && ((arrayList2 = this.f19461t) == null || arrayList2.isEmpty()))) || this.f19459r.contains(Integer.valueOf(id)) || this.f19460s.contains(view)) {
            return true;
        }
        ArrayList arrayList6 = this.f19461t;
        if (arrayList6 != null && arrayList6.contains(AbstractC1883a0.m8960C(view))) {
            return true;
        }
        if (this.f19462u != null) {
            for (int i9 = 0; i9 < this.f19462u.size(); i9++) {
                if (((Class) this.f19462u.get(i9)).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: U */
    void m21817U(g gVar, boolean z8) {
        m21802T(this, gVar, z8);
    }

    /* JADX INFO: renamed from: V */
    public void mo21818V(View view) {
        if (this.f19448O) {
            return;
        }
        int size = this.f19444K.size();
        Animator[] animatorArr = (Animator[]) this.f19444K.toArray(this.f19445L);
        this.f19445L = f19430V;
        for (int i8 = size - 1; i8 >= 0; i8--) {
            Animator animator = animatorArr[i8];
            animatorArr[i8] = null;
            animator.pause();
        }
        this.f19445L = animatorArr;
        m21817U(g.f19480d, false);
        this.f19447N = true;
    }

    /* JADX INFO: renamed from: W */
    void m21819W(ViewGroup viewGroup) {
        d dVar;
        this.f19440G = new ArrayList();
        this.f19441H = new ArrayList();
        m21801S(this.f19436C, this.f19437D);
        C7161a c7161aM21795D = m21795D();
        int size = c7161aM21795D.size();
        WindowId windowId = viewGroup.getWindowId();
        for (int i8 = size - 1; i8 >= 0; i8--) {
            Animator animator = (Animator) c7161aM21795D.m33877f(i8);
            if (animator != null && (dVar = (d) c7161aM21795D.get(animator)) != null && dVar.f19471a != null && windowId.equals(dVar.f19474d)) {
                C4173x c4173x = dVar.f19473c;
                View view = dVar.f19471a;
                C4173x c4173xM21815K = m21815K(view, true);
                C4173x c4173xM21844y = m21844y(view, true);
                if (c4173xM21815K == null && c4173xM21844y == null) {
                    c4173xM21844y = (C4173x) this.f19437D.f19501a.get(view);
                }
                if ((c4173xM21815K != null || c4173xM21844y != null) && dVar.f19475e.mo21749L(c4173x, c4173xM21844y)) {
                    dVar.f19475e.m21809C().getClass();
                    if (animator.isRunning() || animator.isStarted()) {
                        animator.cancel();
                    } else {
                        c7161aM21795D.remove(animator);
                    }
                }
            }
        }
        mo21839s(viewGroup, this.f19436C, this.f19437D, this.f19440G, this.f19441H);
        mo21825b0();
    }

    /* JADX INFO: renamed from: X */
    public AbstractC4160k mo21820X(f fVar) {
        AbstractC4160k abstractC4160k;
        ArrayList arrayList = this.f19450Q;
        if (arrayList != null) {
            if (!arrayList.remove(fVar) && (abstractC4160k = this.f19449P) != null) {
                abstractC4160k.mo21820X(fVar);
            }
            if (this.f19450Q.size() == 0) {
                this.f19450Q = null;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: Y */
    public AbstractC4160k mo21821Y(View view) {
        this.f19460s.remove(view);
        return this;
    }

    /* JADX INFO: renamed from: Z */
    public void mo21822Z(View view) {
        if (this.f19447N) {
            if (!this.f19448O) {
                int size = this.f19444K.size();
                Animator[] animatorArr = (Animator[]) this.f19444K.toArray(this.f19445L);
                this.f19445L = f19430V;
                for (int i8 = size - 1; i8 >= 0; i8--) {
                    Animator animator = animatorArr[i8];
                    animatorArr[i8] = null;
                    animator.resume();
                }
                this.f19445L = animatorArr;
                m21817U(g.f19481e, false);
            }
            this.f19447N = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public AbstractC4160k mo21823a(f fVar) {
        if (this.f19450Q == null) {
            this.f19450Q = new ArrayList();
        }
        this.f19450Q.add(fVar);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public AbstractC4160k mo21824b(View view) {
        this.f19460s.add(view);
        return this;
    }

    /* JADX INFO: renamed from: b0 */
    protected void mo21825b0() {
        m21834i0();
        C7161a c7161aM21795D = m21795D();
        ArrayList arrayList = this.f19451R;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            Animator animator = (Animator) obj;
            if (c7161aM21795D.containsKey(animator)) {
                m21834i0();
                m21803a0(animator, c7161aM21795D);
            }
        }
        this.f19451R.clear();
        m21840t();
    }

    /* JADX INFO: renamed from: c0 */
    public AbstractC4160k mo21826c0(long j8) {
        this.f19457p = j8;
        return this;
    }

    protected void cancel() {
        int size = this.f19444K.size();
        Animator[] animatorArr = (Animator[]) this.f19444K.toArray(this.f19445L);
        this.f19445L = f19430V;
        for (int i8 = size - 1; i8 >= 0; i8--) {
            Animator animator = animatorArr[i8];
            animatorArr[i8] = null;
            animator.cancel();
        }
        this.f19445L = animatorArr;
        m21817U(g.f19479c, false);
    }

    /* JADX INFO: renamed from: d0 */
    public void mo21827d0(e eVar) {
        this.f19452S = eVar;
    }

    /* JADX INFO: renamed from: e */
    protected void m21828e(Animator animator) {
        if (animator == null) {
            m21840t();
            return;
        }
        if (m21841u() >= 0) {
            animator.setDuration(m21841u());
        }
        if (m21810E() >= 0) {
            animator.setStartDelay(m21810E() + animator.getStartDelay());
        }
        if (m21843x() != null) {
            animator.setInterpolator(m21843x());
        }
        animator.addListener(new c());
        animator.start();
    }

    /* JADX INFO: renamed from: e0 */
    public AbstractC4160k mo21829e0(TimeInterpolator timeInterpolator) {
        this.f19458q = timeInterpolator;
        return this;
    }

    /* JADX INFO: renamed from: f0 */
    public void mo21830f0(AbstractC4156g abstractC4156g) {
        if (abstractC4156g == null) {
            this.f19454U = f19432X;
        } else {
            this.f19454U = abstractC4156g;
        }
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo21750g(C4173x c4173x);

    /* JADX INFO: renamed from: h0 */
    public AbstractC4160k mo21832h0(long j8) {
        this.f19456o = j8;
        return this;
    }

    /* JADX INFO: renamed from: i0 */
    protected void m21834i0() {
        if (this.f19446M == 0) {
            m21817U(g.f19477a, false);
            this.f19448O = false;
        }
        this.f19446M++;
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo21751j(C4173x c4173x);

    /* JADX INFO: renamed from: j0 */
    String mo21835j0(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.f19457p != -1) {
            sb.append("dur(");
            sb.append(this.f19457p);
            sb.append(") ");
        }
        if (this.f19456o != -1) {
            sb.append("dly(");
            sb.append(this.f19456o);
            sb.append(") ");
        }
        if (this.f19458q != null) {
            sb.append("interp(");
            sb.append(this.f19458q);
            sb.append(") ");
        }
        if (this.f19459r.size() > 0 || this.f19460s.size() > 0) {
            sb.append("tgts(");
            if (this.f19459r.size() > 0) {
                for (int i8 = 0; i8 < this.f19459r.size(); i8++) {
                    if (i8 > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.f19459r.get(i8));
                }
            }
            if (this.f19460s.size() > 0) {
                for (int i9 = 0; i9 < this.f19460s.size(); i9++) {
                    if (i9 > 0) {
                        sb.append(", ");
                    }
                    sb.append(this.f19460s.get(i9));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: l */
    void m21836l(ViewGroup viewGroup, boolean z8) {
        ArrayList arrayList;
        ArrayList arrayList2;
        C7161a c7161a;
        m21837o(z8);
        if ((this.f19459r.size() > 0 || this.f19460s.size() > 0) && (((arrayList = this.f19461t) == null || arrayList.isEmpty()) && ((arrayList2 = this.f19462u) == null || arrayList2.isEmpty()))) {
            for (int i8 = 0; i8 < this.f19459r.size(); i8++) {
                View viewFindViewById = viewGroup.findViewById(((Integer) this.f19459r.get(i8)).intValue());
                if (viewFindViewById != null) {
                    C4173x c4173x = new C4173x(viewFindViewById);
                    if (z8) {
                        mo21751j(c4173x);
                    } else {
                        mo21750g(c4173x);
                    }
                    c4173x.f19500c.add(this);
                    mo21833i(c4173x);
                    if (z8) {
                        m21805d(this.f19436C, viewFindViewById, c4173x);
                    } else {
                        m21805d(this.f19437D, viewFindViewById, c4173x);
                    }
                }
            }
            for (int i9 = 0; i9 < this.f19460s.size(); i9++) {
                View view = (View) this.f19460s.get(i9);
                C4173x c4173x2 = new C4173x(view);
                if (z8) {
                    mo21751j(c4173x2);
                } else {
                    mo21750g(c4173x2);
                }
                c4173x2.f19500c.add(this);
                mo21833i(c4173x2);
                if (z8) {
                    m21805d(this.f19436C, view, c4173x2);
                } else {
                    m21805d(this.f19437D, view, c4173x2);
                }
            }
        } else {
            m21806h(viewGroup, z8);
        }
        if (z8 || (c7161a = this.f19453T) == null) {
            return;
        }
        int size = c7161a.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList3.add((View) this.f19436C.f19504d.remove((String) this.f19453T.m33877f(i10)));
        }
        for (int i11 = 0; i11 < size; i11++) {
            View view2 = (View) arrayList3.get(i11);
            if (view2 != null) {
                this.f19436C.f19504d.put((String) this.f19453T.m33878j(i11), view2);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    void m21837o(boolean z8) {
        if (z8) {
            this.f19436C.f19501a.clear();
            this.f19436C.f19502b.clear();
            this.f19436C.f19503c.m33828b();
        } else {
            this.f19437D.f19501a.clear();
            this.f19437D.f19502b.clear();
            this.f19437D.f19503c.m33828b();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: p */
    public AbstractC4160k clone() {
        try {
            AbstractC4160k abstractC4160k = (AbstractC4160k) super.clone();
            abstractC4160k.f19451R = new ArrayList();
            abstractC4160k.f19436C = new C4174y();
            abstractC4160k.f19437D = new C4174y();
            abstractC4160k.f19440G = null;
            abstractC4160k.f19441H = null;
            abstractC4160k.f19449P = this;
            abstractC4160k.f19450Q = null;
            return abstractC4160k;
        } catch (CloneNotSupportedException e9) {
            throw new RuntimeException(e9);
        }
    }

    /* JADX INFO: renamed from: q */
    public Animator mo21756q(ViewGroup viewGroup, C4173x c4173x, C4173x c4173x2) {
        return null;
    }

    /* JADX INFO: renamed from: s */
    void mo21839s(ViewGroup viewGroup, C4174y c4174y, C4174y c4174y2, ArrayList arrayList, ArrayList arrayList2) {
        View view;
        Animator animator;
        C4173x c4173x;
        View view2;
        Animator animator2;
        C7161a c7161aM21795D = m21795D();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        m21809C().getClass();
        for (int i8 = 0; i8 < size; i8++) {
            C4173x c4173x2 = (C4173x) arrayList.get(i8);
            C4173x c4173x3 = (C4173x) arrayList2.get(i8);
            if (c4173x2 != null && !c4173x2.f19500c.contains(this)) {
                c4173x2 = null;
            }
            if (c4173x3 != null && !c4173x3.f19500c.contains(this)) {
                c4173x3 = null;
            }
            if ((c4173x2 != null || c4173x3 != null) && (c4173x2 == null || c4173x3 == null || mo21749L(c4173x2, c4173x3))) {
                Animator animatorMo21756q = mo21756q(viewGroup, c4173x2, c4173x3);
                if (animatorMo21756q != null) {
                    if (c4173x3 != null) {
                        View view3 = c4173x3.f19499b;
                        String[] strArrMo21748J = mo21748J();
                        if (strArrMo21748J != null && strArrMo21748J.length > 0) {
                            c4173x = new C4173x(view3);
                            C4173x c4173x4 = (C4173x) c4174y2.f19501a.get(view3);
                            if (c4173x4 != null) {
                                int i9 = 0;
                                while (i9 < strArrMo21748J.length) {
                                    Map map = c4173x.f19498a;
                                    String[] strArr = strArrMo21748J;
                                    String str = strArr[i9];
                                    map.put(str, c4173x4.f19498a.get(str));
                                    i9++;
                                    strArrMo21748J = strArr;
                                }
                            }
                            int size2 = c7161aM21795D.size();
                            int i10 = 0;
                            while (true) {
                                if (i10 >= size2) {
                                    view2 = view3;
                                    animator2 = animatorMo21756q;
                                    break;
                                }
                                d dVar = (d) c7161aM21795D.get((Animator) c7161aM21795D.m33877f(i10));
                                if (dVar.f19473c != null && dVar.f19471a == view3) {
                                    view2 = view3;
                                    if (dVar.f19472b.equals(m21845z()) && dVar.f19473c.equals(c4173x)) {
                                        animator2 = null;
                                        break;
                                    }
                                } else {
                                    view2 = view3;
                                }
                                i10++;
                                view3 = view2;
                            }
                        } else {
                            view2 = view3;
                            animator2 = animatorMo21756q;
                            c4173x = null;
                        }
                        animator = animator2;
                        view = view2;
                    } else {
                        view = c4173x2.f19499b;
                        animator = animatorMo21756q;
                        c4173x = null;
                    }
                    if (animator != null) {
                        c7161aM21795D.put(animator, new d(view, m21845z(), this, viewGroup.getWindowId(), c4173x, animator));
                        this.f19451R.add(animator);
                    }
                }
            }
        }
        if (sparseIntArray.size() != 0) {
            for (int i11 = 0; i11 < sparseIntArray.size(); i11++) {
                d dVar2 = (d) c7161aM21795D.get((Animator) this.f19451R.get(sparseIntArray.keyAt(i11)));
                dVar2.f19476f.setStartDelay((((long) sparseIntArray.valueAt(i11)) - Long.MAX_VALUE) + dVar2.f19476f.getStartDelay());
            }
        }
    }

    /* JADX INFO: renamed from: t */
    protected void m21840t() {
        int i8 = this.f19446M - 1;
        this.f19446M = i8;
        if (i8 == 0) {
            m21817U(g.f19478b, false);
            for (int i9 = 0; i9 < this.f19436C.f19503c.m33838p(); i9++) {
                View view = (View) this.f19436C.f19503c.m33839q(i9);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i10 = 0; i10 < this.f19437D.f19503c.m33838p(); i10++) {
                View view2 = (View) this.f19437D.f19503c.m33839q(i10);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.f19448O = true;
        }
    }

    public String toString() {
        return mo21835j0("");
    }

    /* JADX INFO: renamed from: u */
    public long m21841u() {
        return this.f19457p;
    }

    /* JADX INFO: renamed from: w */
    public e m21842w() {
        return this.f19452S;
    }

    /* JADX INFO: renamed from: x */
    public TimeInterpolator m21843x() {
        return this.f19458q;
    }

    /* JADX INFO: renamed from: y */
    C4173x m21844y(View view, boolean z8) {
        C4171v c4171v = this.f19438E;
        if (c4171v != null) {
            return c4171v.m21844y(view, z8);
        }
        ArrayList arrayList = z8 ? this.f19440G : this.f19441H;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                i8 = -1;
                break;
            }
            C4173x c4173x = (C4173x) arrayList.get(i8);
            if (c4173x == null) {
                return null;
            }
            if (c4173x.f19499b == view) {
                break;
            }
            i8++;
        }
        if (i8 >= 0) {
            return (C4173x) (z8 ? this.f19441H : this.f19440G).get(i8);
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    public String m21845z() {
        return this.f19455n;
    }

    /* JADX INFO: renamed from: g0 */
    public void mo21831g0(AbstractC4170u abstractC4170u) {
    }

    /* JADX INFO: renamed from: i */
    void mo21833i(C4173x c4173x) {
    }
}
