package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.core.widget.AbstractC3485f;
import java.lang.reflect.Method;
import p297g.AbstractC6160i;
import p362n.InterfaceC6685b;

/* JADX INFO: renamed from: androidx.appcompat.widget.O */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3371O implements InterfaceC6685b {

    /* JADX INFO: renamed from: T */
    private static Method f13794T;

    /* JADX INFO: renamed from: U */
    private static Method f13795U;

    /* JADX INFO: renamed from: V */
    private static Method f13796V;

    /* JADX INFO: renamed from: C */
    private View f13799C;

    /* JADX INFO: renamed from: E */
    private DataSetObserver f13801E;

    /* JADX INFO: renamed from: F */
    private View f13802F;

    /* JADX INFO: renamed from: G */
    private Drawable f13803G;

    /* JADX INFO: renamed from: H */
    private AdapterView.OnItemClickListener f13804H;

    /* JADX INFO: renamed from: I */
    private AdapterView.OnItemSelectedListener f13805I;

    /* JADX INFO: renamed from: N */
    private Runnable f13810N;

    /* JADX INFO: renamed from: O */
    final Handler f13811O;

    /* JADX INFO: renamed from: Q */
    private Rect f13813Q;

    /* JADX INFO: renamed from: R */
    private boolean f13814R;

    /* JADX INFO: renamed from: S */
    PopupWindow f13815S;

    /* JADX INFO: renamed from: n */
    private Context f13816n;

    /* JADX INFO: renamed from: o */
    private ListAdapter f13817o;

    /* JADX INFO: renamed from: p */
    AbstractC3367K f13818p;

    /* JADX INFO: renamed from: s */
    private int f13821s;

    /* JADX INFO: renamed from: t */
    private int f13822t;

    /* JADX INFO: renamed from: v */
    private boolean f13824v;

    /* JADX INFO: renamed from: w */
    private boolean f13825w;

    /* JADX INFO: renamed from: x */
    private boolean f13826x;

    /* JADX INFO: renamed from: q */
    private int f13819q = -2;

    /* JADX INFO: renamed from: r */
    private int f13820r = -2;

    /* JADX INFO: renamed from: u */
    private int f13823u = 1002;

    /* JADX INFO: renamed from: y */
    private int f13827y = 0;

    /* JADX INFO: renamed from: z */
    private boolean f13828z = false;

    /* JADX INFO: renamed from: A */
    private boolean f13797A = false;

    /* JADX INFO: renamed from: B */
    int f13798B = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: D */
    private int f13800D = 0;

    /* JADX INFO: renamed from: J */
    final i f13806J = new i();

    /* JADX INFO: renamed from: K */
    private final h f13807K = new h();

    /* JADX INFO: renamed from: L */
    private final g f13808L = new g();

    /* JADX INFO: renamed from: M */
    private final e f13809M = new e();

    /* JADX INFO: renamed from: P */
    private final Rect f13812P = new Rect();

    /* JADX INFO: renamed from: androidx.appcompat.widget.O$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewM15197g = AbstractC3371O.this.m15197g();
            if (viewM15197g == null || viewM15197g.getWindowToken() == null) {
                return;
            }
            AbstractC3371O.this.mo14907h();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.O$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c {
        /* JADX INFO: renamed from: a */
        static int m15213a(PopupWindow popupWindow, View view, int i8, boolean z8) {
            return popupWindow.getMaxAvailableHeight(view, i8, z8);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.O$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class d {
        /* JADX INFO: renamed from: a */
        static void m15214a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        /* JADX INFO: renamed from: b */
        static void m15215b(PopupWindow popupWindow, boolean z8) {
            popupWindow.setIsClippedToScreen(z8);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.O$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3371O.this.m15195d();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.O$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class f extends DataSetObserver {
        f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (AbstractC3371O.this.mo14906e()) {
                AbstractC3371O.this.mo14907h();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            AbstractC3371O.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.O$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class h implements View.OnTouchListener {
        h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x8 = (int) motionEvent.getX();
            int y8 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = AbstractC3371O.this.f13815S) != null && popupWindow.isShowing() && x8 >= 0 && x8 < AbstractC3371O.this.f13815S.getWidth() && y8 >= 0 && y8 < AbstractC3371O.this.f13815S.getHeight()) {
                AbstractC3371O abstractC3371O = AbstractC3371O.this;
                abstractC3371O.f13811O.postDelayed(abstractC3371O.f13806J, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            AbstractC3371O abstractC3371O2 = AbstractC3371O.this;
            abstractC3371O2.f13811O.removeCallbacks(abstractC3371O2.f13806J);
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.O$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3367K abstractC3367K = AbstractC3371O.this.f13818p;
            if (abstractC3367K == null || !abstractC3367K.isAttachedToWindow() || AbstractC3371O.this.f13818p.getCount() <= AbstractC3371O.this.f13818p.getChildCount()) {
                return;
            }
            int childCount = AbstractC3371O.this.f13818p.getChildCount();
            AbstractC3371O abstractC3371O = AbstractC3371O.this;
            if (childCount <= abstractC3371O.f13798B) {
                abstractC3371O.f13815S.setInputMethodMode(2);
                AbstractC3371O.this.mo14907h();
            }
        }
    }

    static {
        int i8 = Build.VERSION.SDK_INT;
        Class cls = Boolean.TYPE;
        if (i8 <= 28) {
            try {
                f13794T = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", cls);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f13796V = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT == 23) {
            try {
                f13795U = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, cls);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public AbstractC3371O(Context context, AttributeSet attributeSet, int i8, int i9) {
        this.f13816n = context;
        this.f13811O = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6160i.f27543K0, i8, i9);
        this.f13821s = typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC6160i.f27547L0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC6160i.f27551M0, 0);
        this.f13822t = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f13824v = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C3422s c3422s = new C3422s(context, attributeSet, i8, i9);
        this.f13815S = c3422s;
        c3422s.setInputMethodMode(1);
    }

    /* JADX INFO: renamed from: B */
    private void m15188B(boolean z8) {
        if (Build.VERSION.SDK_INT > 28) {
            d.m15215b(this.f13815S, z8);
            return;
        }
        Method method = f13794T;
        if (method != null) {
            try {
                method.invoke(this.f13815S, Boolean.valueOf(z8));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private int m15189c() {
        int measuredHeight;
        int i8;
        int iMakeMeasureSpec;
        View view;
        int i9;
        if (this.f13818p == null) {
            Context context = this.f13816n;
            this.f13810N = new a();
            AbstractC3367K abstractC3367KMo15196f = mo15196f(context, !this.f13814R);
            this.f13818p = abstractC3367KMo15196f;
            Drawable drawable = this.f13803G;
            if (drawable != null) {
                abstractC3367KMo15196f.setSelector(drawable);
            }
            this.f13818p.setAdapter(this.f13817o);
            this.f13818p.setOnItemClickListener(this.f13804H);
            this.f13818p.setFocusable(true);
            this.f13818p.setFocusableInTouchMode(true);
            this.f13818p.setOnItemSelectedListener(new b());
            this.f13818p.setOnScrollListener(this.f13808L);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f13805I;
            if (onItemSelectedListener != null) {
                this.f13818p.setOnItemSelectedListener(onItemSelectedListener);
            }
            AbstractC3367K abstractC3367K = this.f13818p;
            View view2 = this.f13799C;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i10 = this.f13800D;
                if (i10 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(abstractC3367K, layoutParams);
                } else if (i10 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f13800D);
                } else {
                    linearLayout.addView(abstractC3367K, layoutParams);
                    linearLayout.addView(view2);
                }
                int i11 = this.f13820r;
                if (i11 >= 0) {
                    i9 = Integer.MIN_VALUE;
                } else {
                    i11 = 0;
                    i9 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i11, i9), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = abstractC3367K;
            }
            this.f13815S.setContentView(view);
        } else {
            View view3 = this.f13799C;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.f13815S.getBackground();
        if (background != null) {
            background.getPadding(this.f13812P);
            Rect rect = this.f13812P;
            int i12 = rect.top;
            i8 = rect.bottom + i12;
            if (!this.f13824v) {
                this.f13822t = -i12;
            }
        } else {
            this.f13812P.setEmpty();
            i8 = 0;
        }
        int iM15190k = m15190k(m15197g(), this.f13822t, this.f13815S.getInputMethodMode() == 2);
        if (this.f13828z || this.f13819q == -1) {
            return iM15190k + i8;
        }
        int i13 = this.f13820r;
        if (i13 == -2) {
            int i14 = this.f13816n.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.f13812P;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i14 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i13 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
        } else {
            int i15 = this.f13816n.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.f13812P;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15 - (rect3.left + rect3.right), 1073741824);
        }
        int iMo15151d = this.f13818p.mo15151d(iMakeMeasureSpec, 0, -1, iM15190k - measuredHeight, -1);
        if (iMo15151d > 0) {
            measuredHeight += i8 + this.f13818p.getPaddingTop() + this.f13818p.getPaddingBottom();
        }
        return iMo15151d + measuredHeight;
    }

    /* JADX INFO: renamed from: k */
    private int m15190k(View view, int i8, boolean z8) {
        if (Build.VERSION.SDK_INT != 23) {
            return c.m15213a(this.f13815S, view, i8, z8);
        }
        Method method = f13795U;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.f13815S, view, Integer.valueOf(i8), Boolean.valueOf(z8))).intValue();
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
            }
        }
        return this.f13815S.getMaxAvailableHeight(view, i8);
    }

    /* JADX INFO: renamed from: o */
    private void m15191o() {
        View view = this.f13799C;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f13799C);
            }
        }
    }

    /* JADX INFO: renamed from: A */
    public void m15192A(boolean z8) {
        this.f13826x = true;
        this.f13825w = z8;
    }

    /* JADX INFO: renamed from: C */
    public void m15193C(int i8) {
        this.f13822t = i8;
        this.f13824v = true;
    }

    /* JADX INFO: renamed from: D */
    public void m15194D(int i8) {
        this.f13820r = i8;
    }

    /* JADX INFO: renamed from: d */
    public void m15195d() {
        AbstractC3367K abstractC3367K = this.f13818p;
        if (abstractC3367K != null) {
            abstractC3367K.setListSelectionHidden(true);
            abstractC3367K.requestLayout();
        }
    }

    @Override // p362n.InterfaceC6685b
    public void dismiss() {
        this.f13815S.dismiss();
        m15191o();
        this.f13815S.setContentView(null);
        this.f13818p = null;
        this.f13811O.removeCallbacks(this.f13806J);
    }

    @Override // p362n.InterfaceC6685b
    /* JADX INFO: renamed from: e */
    public boolean mo14906e() {
        return this.f13815S.isShowing();
    }

    /* JADX INFO: renamed from: f */
    abstract AbstractC3367K mo15196f(Context context, boolean z8);

    /* JADX INFO: renamed from: g */
    public View m15197g() {
        return this.f13802F;
    }

    @Override // p362n.InterfaceC6685b
    /* JADX INFO: renamed from: h */
    public void mo14907h() {
        int iM15189c = m15189c();
        boolean zM15200m = m15200m();
        AbstractC3485f.m15977b(this.f13815S, this.f13823u);
        if (this.f13815S.isShowing()) {
            if (m15197g().isAttachedToWindow()) {
                int width = this.f13820r;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = m15197g().getWidth();
                }
                int i8 = this.f13819q;
                if (i8 == -1) {
                    if (!zM15200m) {
                        iM15189c = -1;
                    }
                    if (zM15200m) {
                        this.f13815S.setWidth(this.f13820r == -1 ? -1 : 0);
                        this.f13815S.setHeight(0);
                    } else {
                        this.f13815S.setWidth(this.f13820r == -1 ? -1 : 0);
                        this.f13815S.setHeight(-1);
                    }
                } else if (i8 != -2) {
                    iM15189c = i8;
                }
                this.f13815S.setOutsideTouchable((this.f13797A || this.f13828z) ? false : true);
                this.f13815S.update(m15197g(), this.f13821s, this.f13822t, width < 0 ? -1 : width, iM15189c < 0 ? -1 : iM15189c);
                return;
            }
            return;
        }
        int width2 = this.f13820r;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = m15197g().getWidth();
        }
        int i9 = this.f13819q;
        if (i9 == -1) {
            iM15189c = -1;
        } else if (i9 != -2) {
            iM15189c = i9;
        }
        this.f13815S.setWidth(width2);
        this.f13815S.setHeight(iM15189c);
        m15188B(true);
        this.f13815S.setOutsideTouchable((this.f13797A || this.f13828z) ? false : true);
        this.f13815S.setTouchInterceptor(this.f13807K);
        if (this.f13826x) {
            AbstractC3485f.m15976a(this.f13815S, this.f13825w);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f13796V;
            if (method != null) {
                try {
                    method.invoke(this.f13815S, this.f13813Q);
                } catch (Exception e9) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e9);
                }
            }
        } else {
            d.m15214a(this.f13815S, this.f13813Q);
        }
        AbstractC3485f.m15978c(this.f13815S, m15197g(), this.f13821s, this.f13822t, this.f13827y);
        this.f13818p.setSelection(-1);
        if (!this.f13814R || this.f13818p.isInTouchMode()) {
            m15195d();
        }
        if (this.f13814R) {
            return;
        }
        this.f13811O.post(this.f13809M);
    }

    /* JADX INFO: renamed from: i */
    public int m15198i() {
        return this.f13821s;
    }

    @Override // p362n.InterfaceC6685b
    /* JADX INFO: renamed from: j */
    public ListView mo14908j() {
        return this.f13818p;
    }

    /* JADX INFO: renamed from: l */
    public int m15199l() {
        if (this.f13824v) {
            return this.f13822t;
        }
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public boolean m15200m() {
        return this.f13815S.getInputMethodMode() == 2;
    }

    /* JADX INFO: renamed from: n */
    public boolean m15201n() {
        return this.f13814R;
    }

    /* JADX INFO: renamed from: p */
    public void m15202p(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f13801E;
        if (dataSetObserver == null) {
            this.f13801E = new f();
        } else {
            ListAdapter listAdapter2 = this.f13817o;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f13817o = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f13801E);
        }
        AbstractC3367K abstractC3367K = this.f13818p;
        if (abstractC3367K != null) {
            abstractC3367K.setAdapter(this.f13817o);
        }
    }

    /* JADX INFO: renamed from: q */
    public void m15203q(View view) {
        this.f13802F = view;
    }

    /* JADX INFO: renamed from: r */
    public void m15204r(int i8) {
        this.f13815S.setAnimationStyle(i8);
    }

    /* JADX INFO: renamed from: s */
    public void m15205s(int i8) {
        Drawable background = this.f13815S.getBackground();
        if (background == null) {
            m15194D(i8);
            return;
        }
        background.getPadding(this.f13812P);
        Rect rect = this.f13812P;
        this.f13820r = rect.left + rect.right + i8;
    }

    /* JADX INFO: renamed from: t */
    public void m15206t(int i8) {
        this.f13827y = i8;
    }

    /* JADX INFO: renamed from: u */
    public void m15207u(Rect rect) {
        this.f13813Q = rect != null ? new Rect(rect) : null;
    }

    /* JADX INFO: renamed from: v */
    public void m15208v(int i8) {
        this.f13821s = i8;
    }

    /* JADX INFO: renamed from: w */
    public void m15209w(int i8) {
        this.f13815S.setInputMethodMode(i8);
    }

    /* JADX INFO: renamed from: x */
    public void m15210x(boolean z8) {
        this.f13814R = z8;
        this.f13815S.setFocusable(z8);
    }

    /* JADX INFO: renamed from: y */
    public void m15211y(PopupWindow.OnDismissListener onDismissListener) {
        this.f13815S.setOnDismissListener(onDismissListener);
    }

    /* JADX INFO: renamed from: z */
    public void m15212z(AdapterView.OnItemClickListener onItemClickListener) {
        this.f13804H = onItemClickListener;
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.O$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements AdapterView.OnItemSelectedListener {
        b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i8, long j8) {
            AbstractC3367K abstractC3367K;
            if (i8 == -1 || (abstractC3367K = AbstractC3371O.this.f13818p) == null) {
                return;
            }
            abstractC3367K.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.O$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class g implements AbsListView.OnScrollListener {
        g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i8) {
            if (i8 != 1 || AbstractC3371O.this.m15200m() || AbstractC3371O.this.f13815S.getContentView() == null) {
                return;
            }
            AbstractC3371O abstractC3371O = AbstractC3371O.this;
            abstractC3371O.f13811O.removeCallbacks(abstractC3371O.f13806J);
            AbstractC3371O.this.f13806J.run();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i8, int i9, int i10) {
        }
    }
}
