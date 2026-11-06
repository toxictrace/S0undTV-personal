package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.C3337d;
import androidx.appcompat.view.menu.C3338e;
import androidx.appcompat.view.menu.InterfaceC3341h;
import androidx.appcompat.view.menu.SubMenuC3344k;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p135P.AbstractC1883a0;
import p135P.AbstractC1928v;
import p135P.C1936z;
import p135P.InterfaceC1833B;
import p135P.InterfaceC1934y;
import p189V.AbstractC2569a;
import p297g.AbstractC6152a;
import p297g.AbstractC6160i;
import p307h.AbstractC6249a;
import p317i.AbstractC6285a;
import p353m.C6589c;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC1934y {

    /* JADX INFO: renamed from: A */
    int f13909A;

    /* JADX INFO: renamed from: B */
    private int f13910B;

    /* JADX INFO: renamed from: C */
    private int f13911C;

    /* JADX INFO: renamed from: D */
    private int f13912D;

    /* JADX INFO: renamed from: E */
    private int f13913E;

    /* JADX INFO: renamed from: F */
    private int f13914F;

    /* JADX INFO: renamed from: G */
    private C3388U f13915G;

    /* JADX INFO: renamed from: H */
    private int f13916H;

    /* JADX INFO: renamed from: I */
    private int f13917I;

    /* JADX INFO: renamed from: J */
    private int f13918J;

    /* JADX INFO: renamed from: K */
    private CharSequence f13919K;

    /* JADX INFO: renamed from: L */
    private CharSequence f13920L;

    /* JADX INFO: renamed from: M */
    private ColorStateList f13921M;

    /* JADX INFO: renamed from: N */
    private ColorStateList f13922N;

    /* JADX INFO: renamed from: O */
    private boolean f13923O;

    /* JADX INFO: renamed from: P */
    private boolean f13924P;

    /* JADX INFO: renamed from: Q */
    private final ArrayList f13925Q;

    /* JADX INFO: renamed from: R */
    private final ArrayList f13926R;

    /* JADX INFO: renamed from: S */
    private final int[] f13927S;

    /* JADX INFO: renamed from: T */
    final C1936z f13928T;

    /* JADX INFO: renamed from: U */
    private ArrayList f13929U;

    /* JADX INFO: renamed from: V */
    private final ActionMenuView.InterfaceC3356e f13930V;

    /* JADX INFO: renamed from: W */
    private C3400c0 f13931W;

    /* JADX INFO: renamed from: a0 */
    private C3399c f13932a0;

    /* JADX INFO: renamed from: b0 */
    private C3384f f13933b0;

    /* JADX INFO: renamed from: c0 */
    private InterfaceC3341h.a f13934c0;

    /* JADX INFO: renamed from: d0 */
    C3337d.a f13935d0;

    /* JADX INFO: renamed from: e0 */
    private boolean f13936e0;

    /* JADX INFO: renamed from: f0 */
    private OnBackInvokedCallback f13937f0;

    /* JADX INFO: renamed from: g0 */
    private OnBackInvokedDispatcher f13938g0;

    /* JADX INFO: renamed from: h0 */
    private boolean f13939h0;

    /* JADX INFO: renamed from: i0 */
    private final Runnable f13940i0;

    /* JADX INFO: renamed from: n */
    ActionMenuView f13941n;

    /* JADX INFO: renamed from: o */
    private TextView f13942o;

    /* JADX INFO: renamed from: p */
    private TextView f13943p;

    /* JADX INFO: renamed from: q */
    private ImageButton f13944q;

    /* JADX INFO: renamed from: r */
    private ImageView f13945r;

    /* JADX INFO: renamed from: s */
    private Drawable f13946s;

    /* JADX INFO: renamed from: t */
    private CharSequence f13947t;

    /* JADX INFO: renamed from: u */
    ImageButton f13948u;

    /* JADX INFO: renamed from: v */
    View f13949v;

    /* JADX INFO: renamed from: w */
    private Context f13950w;

    /* JADX INFO: renamed from: x */
    private int f13951x;

    /* JADX INFO: renamed from: y */
    private int f13952y;

    /* JADX INFO: renamed from: z */
    private int f13953z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3379a implements ActionMenuView.InterfaceC3356e {
        C3379a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC3356e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.f13928T.m9347d(menuItem)) {
                return true;
            }
            Toolbar.this.getClass();
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class RunnableC3380b implements Runnable {
        RunnableC3380b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.m15303M();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3381c implements C3337d.a {
        C3381c() {
        }

        @Override // androidx.appcompat.view.menu.C3337d.a
        /* JADX INFO: renamed from: a */
        public boolean mo14974a(C3337d c3337d, MenuItem menuItem) {
            C3337d.a aVar = Toolbar.this.f13935d0;
            return aVar != null && aVar.mo14974a(c3337d, menuItem);
        }

        @Override // androidx.appcompat.view.menu.C3337d.a
        /* JADX INFO: renamed from: b */
        public void mo14975b(C3337d c3337d) {
            if (!Toolbar.this.f13941n.m15079F()) {
                Toolbar.this.f13928T.m9348e(c3337d);
            }
            C3337d.a aVar = Toolbar.this.f13935d0;
            if (aVar != null) {
                aVar.mo14975b(c3337d);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class ViewOnClickListenerC3382d implements View.OnClickListener {
        ViewOnClickListenerC3382d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.m15306e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C3383e {
        /* JADX INFO: renamed from: a */
        static OnBackInvokedDispatcher m15315a(View view) {
            return view.findOnBackInvokedDispatcher();
        }

        /* JADX INFO: renamed from: b */
        static OnBackInvokedCallback m15316b(final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.b0
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        /* JADX INFO: renamed from: c */
        static void m15317c(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        /* JADX INFO: renamed from: d */
        static void m15318d(Object obj, Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC3386h {
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6152a.f27396w);
    }

    /* JADX INFO: renamed from: A */
    private int m15277A(View view, int i8, int[] iArr, int i9) {
        C3385g c3385g = (C3385g) view.getLayoutParams();
        int i10 = ((ViewGroup.MarginLayoutParams) c3385g).leftMargin - iArr[0];
        int iMax = i8 + Math.max(0, i10);
        iArr[0] = Math.max(0, -i10);
        int iM15293q = m15293q(view, i9);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iM15293q, iMax + measuredWidth, view.getMeasuredHeight() + iM15293q);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) c3385g).rightMargin;
    }

    /* JADX INFO: renamed from: B */
    private int m15278B(View view, int i8, int[] iArr, int i9) {
        C3385g c3385g = (C3385g) view.getLayoutParams();
        int i10 = ((ViewGroup.MarginLayoutParams) c3385g).rightMargin - iArr[1];
        int iMax = i8 - Math.max(0, i10);
        iArr[1] = Math.max(0, -i10);
        int iM15293q = m15293q(view, i9);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iM15293q, iMax, view.getMeasuredHeight() + iM15293q);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) c3385g).leftMargin);
    }

    /* JADX INFO: renamed from: C */
    private int m15279C(View view, int i8, int i9, int i10, int i11, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i12 = marginLayoutParams.leftMargin - iArr[0];
        int i13 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i12) + Math.max(0, i13);
        iArr[0] = Math.max(0, -i12);
        iArr[1] = Math.max(0, -i13);
        view.measure(ViewGroup.getChildMeasureSpec(i8, getPaddingLeft() + getPaddingRight() + iMax + i9, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i10, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i11, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    /* JADX INFO: renamed from: D */
    private void m15280D(View view, int i8, int i9, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i8, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i9, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i10, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i11, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i12 >= 0) {
            if (mode != 0) {
                i12 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i12);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* JADX INFO: renamed from: E */
    private void m15281E() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.f13928T.m9345b(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f13929U = currentMenuItems2;
    }

    /* JADX INFO: renamed from: F */
    private void m15282F() {
        removeCallbacks(this.f13940i0);
        post(this.f13940i0);
    }

    /* JADX INFO: renamed from: K */
    private boolean m15283K() {
        if (!this.f13936e0) {
            return false;
        }
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (m15284L(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: L */
    private boolean m15284L(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    private void m15285b(List list, int i8) {
        boolean z8 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int iM9242b = AbstractC1928v.m9242b(i8, getLayoutDirection());
        list.clear();
        if (!z8) {
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                C3385g c3385g = (C3385g) childAt.getLayoutParams();
                if (c3385g.f13961b == 0 && m15284L(childAt) && m15292p(c3385g.f27887a) == iM9242b) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            View childAt2 = getChildAt(i10);
            C3385g c3385g2 = (C3385g) childAt2.getLayoutParams();
            if (c3385g2.f13961b == 0 && m15284L(childAt2) && m15292p(c3385g2.f27887a) == iM9242b) {
                list.add(childAt2);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m15286d(View view, boolean z8) {
        C3385g c3385gGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            c3385gGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            c3385gGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (C3385g) layoutParams;
        }
        c3385gGenerateLayoutParams.f13961b = 1;
        if (!z8 || this.f13949v == null) {
            addView(view, c3385gGenerateLayoutParams);
        } else {
            view.setLayoutParams(c3385gGenerateLayoutParams);
            this.f13926R.add(view);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m15287g() {
        if (this.f13915G == null) {
            this.f13915G = new C3388U();
        }
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i8 = 0; i8 < menu.size(); i8++) {
            arrayList.add(menu.getItem(i8));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C6589c(getContext());
    }

    /* JADX INFO: renamed from: i */
    private void m15288i() {
        if (this.f13945r == null) {
            this.f13945r = new C3421r(getContext());
        }
    }

    /* JADX INFO: renamed from: j */
    private void m15289j() {
        m15290k();
        if (this.f13941n.m15080I() == null) {
            C3337d c3337d = (C3337d) this.f13941n.getMenu();
            if (this.f13933b0 == null) {
                this.f13933b0 = new C3384f();
            }
            this.f13941n.setExpandedActionViewsExclusive(true);
            c3337d.m14954b(this.f13933b0, this.f13950w);
            m15304N();
        }
    }

    /* JADX INFO: renamed from: k */
    private void m15290k() {
        if (this.f13941n == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f13941n = actionMenuView;
            actionMenuView.setPopupTheme(this.f13951x);
            this.f13941n.setOnMenuItemClickListener(this.f13930V);
            this.f13941n.m15081J(this.f13934c0, new C3381c());
            C3385g c3385gGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c3385gGenerateDefaultLayoutParams.f27887a = (this.f13909A & 112) | 8388613;
            this.f13941n.setLayoutParams(c3385gGenerateDefaultLayoutParams);
            m15286d(this.f13941n, false);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m15291l() {
        if (this.f13944q == null) {
            this.f13944q = new C3419p(getContext(), null, AbstractC6152a.f27395v);
            C3385g c3385gGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c3385gGenerateDefaultLayoutParams.f27887a = (this.f13909A & 112) | 8388611;
            this.f13944q.setLayoutParams(c3385gGenerateDefaultLayoutParams);
        }
    }

    /* JADX INFO: renamed from: p */
    private int m15292p(int i8) {
        int layoutDirection = getLayoutDirection();
        int iM9242b = AbstractC1928v.m9242b(i8, layoutDirection) & 7;
        if (iM9242b == 1 || iM9242b == 3 || iM9242b == 5) {
            return iM9242b;
        }
        return layoutDirection == 1 ? 5 : 3;
    }

    /* JADX INFO: renamed from: q */
    private int m15293q(View view, int i8) {
        C3385g c3385g = (C3385g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i9 = i8 > 0 ? (measuredHeight - i8) / 2 : 0;
        int iM15294r = m15294r(c3385g.f27887a);
        if (iM15294r == 48) {
            return getPaddingTop() - i9;
        }
        if (iM15294r == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c3385g).bottomMargin) - i9;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i10 = ((ViewGroup.MarginLayoutParams) c3385g).topMargin;
        if (iMax < i10) {
            iMax = i10;
        } else {
            int i11 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i12 = ((ViewGroup.MarginLayoutParams) c3385g).bottomMargin;
            if (i11 < i12) {
                iMax = Math.max(0, iMax - (i12 - i11));
            }
        }
        return paddingTop + iMax;
    }

    /* JADX INFO: renamed from: r */
    private int m15294r(int i8) {
        int i9 = i8 & 112;
        return (i9 == 16 || i9 == 48 || i9 == 80) ? i9 : this.f13918J & 112;
    }

    /* JADX INFO: renamed from: s */
    private int m15295s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    /* JADX INFO: renamed from: t */
    private int m15296t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: u */
    private int m15297u(List list, int[] iArr) {
        int i8 = iArr[0];
        int i9 = iArr[1];
        int size = list.size();
        int i10 = 0;
        int measuredWidth = 0;
        while (i10 < size) {
            View view = (View) list.get(i10);
            C3385g c3385g = (C3385g) view.getLayoutParams();
            int i11 = ((ViewGroup.MarginLayoutParams) c3385g).leftMargin - i8;
            int i12 = ((ViewGroup.MarginLayoutParams) c3385g).rightMargin - i9;
            int iMax = Math.max(0, i11);
            int iMax2 = Math.max(0, i12);
            int iMax3 = Math.max(0, -i11);
            int iMax4 = Math.max(0, -i12);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i10++;
            i9 = iMax4;
            i8 = iMax3;
        }
        return measuredWidth;
    }

    /* JADX INFO: renamed from: y */
    private boolean m15298y(View view) {
        return view.getParent() == this || this.f13926R.contains(view);
    }

    /* JADX INFO: renamed from: G */
    void m15299G() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((C3385g) childAt.getLayoutParams()).f13961b != 2 && childAt != this.f13941n) {
                removeViewAt(childCount);
                this.f13926R.add(childAt);
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public void m15300H(int i8, int i9) {
        m15287g();
        this.f13915G.m15329g(i8, i9);
    }

    /* JADX INFO: renamed from: I */
    public void m15301I(Context context, int i8) {
        this.f13953z = i8;
        TextView textView = this.f13943p;
        if (textView != null) {
            textView.setTextAppearance(context, i8);
        }
    }

    /* JADX INFO: renamed from: J */
    public void m15302J(Context context, int i8) {
        this.f13952y = i8;
        TextView textView = this.f13942o;
        if (textView != null) {
            textView.setTextAppearance(context, i8);
        }
    }

    /* JADX INFO: renamed from: M */
    public boolean m15303M() {
        ActionMenuView actionMenuView = this.f13941n;
        return actionMenuView != null && actionMenuView.m15082K();
    }

    /* JADX INFO: renamed from: N */
    void m15304N() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherM15315a = C3383e.m15315a(this);
            boolean z8 = m15311v() && onBackInvokedDispatcherM15315a != null && isAttachedToWindow() && this.f13939h0;
            if (z8 && this.f13938g0 == null) {
                if (this.f13937f0 == null) {
                    this.f13937f0 = C3383e.m15316b(new Runnable() { // from class: androidx.appcompat.widget.Z
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f13993n.m15306e();
                        }
                    });
                }
                C3383e.m15317c(onBackInvokedDispatcherM15315a, this.f13937f0);
                this.f13938g0 = onBackInvokedDispatcherM15315a;
                return;
            }
            if (z8 || (onBackInvokedDispatcher = this.f13938g0) == null) {
                return;
            }
            C3383e.m15318d(onBackInvokedDispatcher, this.f13937f0);
            this.f13938g0 = null;
        }
    }

    /* JADX INFO: renamed from: a */
    void m15305a() {
        for (int size = this.f13926R.size() - 1; size >= 0; size--) {
            addView((View) this.f13926R.get(size));
        }
        this.f13926R.clear();
    }

    @Override // p135P.InterfaceC1934y
    /* JADX INFO: renamed from: c */
    public void mo9253c(InterfaceC1833B interfaceC1833B) {
        this.f13928T.m9349f(interfaceC1833B);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C3385g);
    }

    /* JADX INFO: renamed from: e */
    public void m15306e() {
        C3384f c3384f = this.f13933b0;
        C3338e c3338e = c3384f == null ? null : c3384f.f13959o;
        if (c3338e != null) {
            c3338e.collapseActionView();
        }
    }

    /* JADX INFO: renamed from: f */
    void m15307f() {
        if (this.f13948u == null) {
            C3419p c3419p = new C3419p(getContext(), null, AbstractC6152a.f27395v);
            this.f13948u = c3419p;
            c3419p.setImageDrawable(this.f13946s);
            this.f13948u.setContentDescription(this.f13947t);
            C3385g c3385gGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c3385gGenerateDefaultLayoutParams.f27887a = (this.f13909A & 112) | 8388611;
            c3385gGenerateDefaultLayoutParams.f13961b = 2;
            this.f13948u.setLayoutParams(c3385gGenerateDefaultLayoutParams);
            this.f13948u.setOnClickListener(new ViewOnClickListenerC3382d());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f13948u;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f13948u;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C3388U c3388u = this.f13915G;
        if (c3388u != null) {
            return c3388u.m15323a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i8 = this.f13917I;
        return i8 != Integer.MIN_VALUE ? i8 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C3388U c3388u = this.f13915G;
        if (c3388u != null) {
            return c3388u.m15324b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        C3388U c3388u = this.f13915G;
        if (c3388u != null) {
            return c3388u.m15325c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        C3388U c3388u = this.f13915G;
        if (c3388u != null) {
            return c3388u.m15326d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i8 = this.f13916H;
        return i8 != Integer.MIN_VALUE ? i8 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        C3337d c3337dM15080I;
        ActionMenuView actionMenuView = this.f13941n;
        return (actionMenuView == null || (c3337dM15080I = actionMenuView.m15080I()) == null || !c3337dM15080I.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f13917I, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f13916H, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f13945r;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f13945r;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m15289j();
        return this.f13941n.getMenu();
    }

    View getNavButtonView() {
        return this.f13944q;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f13944q;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f13944q;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    C3399c getOuterActionMenuPresenter() {
        return this.f13932a0;
    }

    public Drawable getOverflowIcon() {
        m15289j();
        return this.f13941n.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f13950w;
    }

    public int getPopupTheme() {
        return this.f13951x;
    }

    public CharSequence getSubtitle() {
        return this.f13920L;
    }

    final TextView getSubtitleTextView() {
        return this.f13943p;
    }

    public CharSequence getTitle() {
        return this.f13919K;
    }

    public int getTitleMarginBottom() {
        return this.f13914F;
    }

    public int getTitleMarginEnd() {
        return this.f13912D;
    }

    public int getTitleMarginStart() {
        return this.f13911C;
    }

    public int getTitleMarginTop() {
        return this.f13913E;
    }

    final TextView getTitleTextView() {
        return this.f13942o;
    }

    public InterfaceC3361E getWrapper() {
        if (this.f13931W == null) {
            this.f13931W = new C3400c0(this, true);
        }
        return this.f13931W;
    }

    @Override // p135P.InterfaceC1934y
    /* JADX INFO: renamed from: h */
    public void mo9254h(InterfaceC1833B interfaceC1833B) {
        this.f13928T.m9344a(interfaceC1833B);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C3385g generateDefaultLayoutParams() {
        return new C3385g(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C3385g generateLayoutParams(AttributeSet attributeSet) {
        return new C3385g(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public C3385g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C3385g) {
            return new C3385g((C3385g) layoutParams);
        }
        if (layoutParams instanceof AbstractC6249a) {
            return new C3385g((AbstractC6249a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C3385g((ViewGroup.MarginLayoutParams) layoutParams) : new C3385g(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m15304N();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f13940i0);
        m15304N();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f13924P = false;
        }
        if (!this.f13924P) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f13924P = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f13924P = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0280  */
    /* JADX WARN: Code duplicated, block: B:102:0x0283  */
    /* JADX WARN: Code duplicated, block: B:105:0x0297 A[LOOP:0: B:104:0x0295->B:105:0x0297, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x02b5 A[LOOP:1: B:107:0x02b3->B:108:0x02b5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x02dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x02df  */
    /* JADX WARN: Code duplicated, block: B:114:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ec A[LOOP:2: B:116:0x02ea->B:117:0x02ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x011d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0129  */
    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0130  */
    /* JADX WARN: Code duplicated, block: B:53:0x0133  */
    /* JADX WARN: Code duplicated, block: B:56:0x0145  */
    /* JADX WARN: Code duplicated, block: B:58:0x014d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0166  */
    /* JADX WARN: Code duplicated, block: B:67:0x016a  */
    /* JADX WARN: Code duplicated, block: B:69:0x017d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0180  */
    /* JADX WARN: Code duplicated, block: B:72:0x018c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0198  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x0212  */
    /* JADX WARN: Code duplicated, block: B:88:0x0215  */
    /* JADX WARN: Code duplicated, block: B:90:0x021e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0220  */
    /* JADX WARN: Code duplicated, block: B:93:0x0224  */
    /* JADX WARN: Code duplicated, block: B:96:0x0238  */
    /* JADX WARN: Code duplicated, block: B:97:0x025b  */
    /* JADX WARN: Code duplicated, block: B:99:0x025e  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        int iM15277A;
        int iM15278B;
        int iMax;
        int iMin;
        boolean zM15284L;
        boolean zM15284L2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        C3385g c3385g;
        C3385g c3385g2;
        int i12;
        boolean z9;
        int i13;
        int i14;
        int paddingTop;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int iMax2;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int size;
        int iM15277A2;
        int i27;
        int size2;
        int i28;
        int i29;
        int i30;
        int size3;
        boolean z10 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i31 = width - paddingRight;
        int[] iArr = this.f13927S;
        iArr[1] = 0;
        iArr[0] = 0;
        int iM9028x = AbstractC1883a0.m9028x(this);
        int iMin2 = iM9028x >= 0 ? Math.min(iM9028x, i11 - i9) : 0;
        if (m15284L(this.f13944q)) {
            if (z10) {
                iM15278B = m15278B(this.f13944q, i31, iArr, iMin2);
                iM15277A = paddingLeft;
            } else {
                iM15277A = m15277A(this.f13944q, paddingLeft, iArr, iMin2);
            }
            if (m15284L(this.f13948u)) {
                if (z10) {
                    iM15278B = m15278B(this.f13948u, iM15278B, iArr, iMin2);
                } else {
                    iM15277A = m15277A(this.f13948u, iM15277A, iArr, iMin2);
                }
            }
            if (m15284L(this.f13941n)) {
                if (z10) {
                    iM15277A = m15277A(this.f13941n, iM15277A, iArr, iMin2);
                } else {
                    iM15278B = m15278B(this.f13941n, iM15278B, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iM15277A);
            iArr[1] = Math.max(0, currentContentInsetRight - (i31 - iM15278B));
            iMax = Math.max(iM15277A, currentContentInsetLeft);
            iMin = Math.min(iM15278B, i31 - currentContentInsetRight);
            if (m15284L(this.f13949v)) {
                if (z10) {
                    iMin = m15278B(this.f13949v, iMin, iArr, iMin2);
                } else {
                    iMax = m15277A(this.f13949v, iMax, iArr, iMin2);
                }
            }
            if (m15284L(this.f13945r)) {
                if (z10) {
                    iMin = m15278B(this.f13945r, iMin, iArr, iMin2);
                } else {
                    iMax = m15277A(this.f13945r, iMax, iArr, iMin2);
                }
            }
            zM15284L = m15284L(this.f13942o);
            zM15284L2 = m15284L(this.f13943p);
            if (zM15284L) {
                C3385g c3385g3 = (C3385g) this.f13942o.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) c3385g3).bottomMargin + ((ViewGroup.MarginLayoutParams) c3385g3).topMargin + this.f13942o.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            if (zM15284L2) {
                C3385g c3385g4 = (C3385g) this.f13943p.getLayoutParams();
                measuredHeight += ((ViewGroup.MarginLayoutParams) c3385g4).topMargin + this.f13943p.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3385g4).bottomMargin;
            }
            if (!zM15284L || zM15284L2) {
                if (zM15284L) {
                    textView = this.f13942o;
                } else {
                    textView = this.f13943p;
                }
                if (zM15284L2) {
                    textView2 = this.f13943p;
                } else {
                    textView2 = this.f13942o;
                }
                c3385g = (C3385g) textView.getLayoutParams();
                c3385g2 = (C3385g) textView2.getLayoutParams();
                i12 = measuredHeight;
                z9 = (!zM15284L && this.f13942o.getMeasuredWidth() > 0) || (zM15284L2 && this.f13943p.getMeasuredWidth() > 0);
                i13 = this.f13918J & 112;
                i14 = iMax;
                if (i13 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c3385g).topMargin + this.f13913E;
                } else if (i13 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i12) / 2;
                    i22 = ((ViewGroup.MarginLayoutParams) c3385g).topMargin;
                    i23 = this.f13913E;
                    if (iMax2 < i22 + i23) {
                        iMax2 = i22 + i23;
                    } else {
                        i24 = (((height - paddingBottom) - i12) - iMax2) - paddingTop2;
                        i25 = ((ViewGroup.MarginLayoutParams) c3385g).bottomMargin;
                        i26 = this.f13914F;
                        if (i24 < i25 + i26) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c3385g2).bottomMargin + i26) - i24));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c3385g2).bottomMargin) - this.f13914F) - i12;
                }
                if (z10) {
                    if (z9) {
                        i19 = this.f13911C;
                    } else {
                        i19 = 0;
                    }
                    int i32 = i19 - iArr[1];
                    iMin -= Math.max(0, i32);
                    iArr[1] = Math.max(0, -i32);
                    if (zM15284L) {
                        C3385g c3385g5 = (C3385g) this.f13942o.getLayoutParams();
                        int measuredWidth = iMin - this.f13942o.getMeasuredWidth();
                        int measuredHeight2 = this.f13942o.getMeasuredHeight() + paddingTop;
                        this.f13942o.layout(measuredWidth, paddingTop, iMin, measuredHeight2);
                        i20 = measuredWidth - this.f13912D;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) c3385g5).bottomMargin;
                    } else {
                        i20 = iMin;
                    }
                    if (zM15284L2) {
                        int i33 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C3385g) this.f13943p.getLayoutParams())).topMargin;
                        this.f13943p.layout(iMin - this.f13943p.getMeasuredWidth(), i33, iMin, this.f13943p.getMeasuredHeight() + i33);
                        i21 = iMin - this.f13912D;
                    } else {
                        i21 = iMin;
                    }
                    if (z9) {
                        iMin = Math.min(i20, i21);
                    }
                    iMax = i14;
                    i16 = 0;
                } else {
                    if (z9) {
                        i15 = this.f13911C;
                    } else {
                        i15 = 0;
                    }
                    i16 = 0;
                    int i34 = i15 - iArr[0];
                    iMax = i14 + Math.max(0, i34);
                    iArr[0] = Math.max(0, -i34);
                    if (zM15284L) {
                        C3385g c3385g6 = (C3385g) this.f13942o.getLayoutParams();
                        int measuredWidth2 = this.f13942o.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f13942o.getMeasuredHeight() + paddingTop;
                        this.f13942o.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                        i17 = measuredWidth2 + this.f13912D;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) c3385g6).bottomMargin;
                    } else {
                        i17 = iMax;
                    }
                    if (zM15284L2) {
                        int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C3385g) this.f13943p.getLayoutParams())).topMargin;
                        int measuredWidth3 = this.f13943p.getMeasuredWidth() + iMax;
                        this.f13943p.layout(iMax, i35, measuredWidth3, this.f13943p.getMeasuredHeight() + i35);
                        i18 = measuredWidth3 + this.f13912D;
                    } else {
                        i18 = iMax;
                    }
                    if (z9) {
                        iMax = Math.max(i17, i18);
                    }
                }
            } else {
                i16 = 0;
            }
            m15285b(this.f13925Q, 3);
            size = this.f13925Q.size();
            iM15277A2 = iMax;
            for (i27 = i16; i27 < size; i27++) {
                iM15277A2 = m15277A((View) this.f13925Q.get(i27), iM15277A2, iArr, iMin2);
            }
            m15285b(this.f13925Q, 5);
            size2 = this.f13925Q.size();
            for (i28 = i16; i28 < size2; i28++) {
                iMin = m15278B((View) this.f13925Q.get(i28), iMin, iArr, iMin2);
            }
            m15285b(this.f13925Q, 1);
            int iM15297u = m15297u(this.f13925Q, iArr);
            i29 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iM15297u / 2);
            i30 = iM15297u + i29;
            if (i29 >= iM15277A2) {
                if (i30 > iMin) {
                    iM15277A2 = i29 - (i30 - iMin);
                } else {
                    iM15277A2 = i29;
                }
            }
            size3 = this.f13925Q.size();
            while (i16 < size3) {
                iM15277A2 = m15277A((View) this.f13925Q.get(i16), iM15277A2, iArr, iMin2);
                i16++;
            }
            this.f13925Q.clear();
        }
        iM15277A = paddingLeft;
        iM15278B = i31;
        if (m15284L(this.f13948u)) {
            if (z10) {
                iM15278B = m15278B(this.f13948u, iM15278B, iArr, iMin2);
            } else {
                iM15277A = m15277A(this.f13948u, iM15277A, iArr, iMin2);
            }
        }
        if (m15284L(this.f13941n)) {
            if (z10) {
                iM15277A = m15277A(this.f13941n, iM15277A, iArr, iMin2);
            } else {
                iM15278B = m15278B(this.f13941n, iM15278B, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iM15277A);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i31 - iM15278B));
        iMax = Math.max(iM15277A, currentContentInsetLeft2);
        iMin = Math.min(iM15278B, i31 - currentContentInsetRight2);
        if (m15284L(this.f13949v)) {
            if (z10) {
                iMin = m15278B(this.f13949v, iMin, iArr, iMin2);
            } else {
                iMax = m15277A(this.f13949v, iMax, iArr, iMin2);
            }
        }
        if (m15284L(this.f13945r)) {
            if (z10) {
                iMin = m15278B(this.f13945r, iMin, iArr, iMin2);
            } else {
                iMax = m15277A(this.f13945r, iMax, iArr, iMin2);
            }
        }
        zM15284L = m15284L(this.f13942o);
        zM15284L2 = m15284L(this.f13943p);
        if (zM15284L) {
            C3385g c3385g7 = (C3385g) this.f13942o.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) c3385g7).bottomMargin + ((ViewGroup.MarginLayoutParams) c3385g7).topMargin + this.f13942o.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        if (zM15284L2) {
            C3385g c3385g8 = (C3385g) this.f13943p.getLayoutParams();
            measuredHeight += ((ViewGroup.MarginLayoutParams) c3385g8).topMargin + this.f13943p.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c3385g8).bottomMargin;
        }
        if (zM15284L) {
            if (zM15284L) {
                textView = this.f13942o;
            } else {
                textView = this.f13943p;
            }
            if (zM15284L2) {
                textView2 = this.f13943p;
            } else {
                textView2 = this.f13942o;
            }
            c3385g = (C3385g) textView.getLayoutParams();
            c3385g2 = (C3385g) textView2.getLayoutParams();
            i12 = measuredHeight;
            if (zM15284L) {
            }
            i13 = this.f13918J & 112;
            i14 = iMax;
            if (i13 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c3385g).topMargin + this.f13913E;
            } else if (i13 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i12) / 2;
                i22 = ((ViewGroup.MarginLayoutParams) c3385g).topMargin;
                i23 = this.f13913E;
                if (iMax2 < i22 + i23) {
                    iMax2 = i22 + i23;
                } else {
                    i24 = (((height - paddingBottom) - i12) - iMax2) - paddingTop2;
                    i25 = ((ViewGroup.MarginLayoutParams) c3385g).bottomMargin;
                    i26 = this.f13914F;
                    if (i24 < i25 + i26) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c3385g2).bottomMargin + i26) - i24));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c3385g2).bottomMargin) - this.f13914F) - i12;
            }
            if (z10) {
                if (z9) {
                    i19 = this.f13911C;
                } else {
                    i19 = 0;
                }
                int i36 = i19 - iArr[1];
                iMin -= Math.max(0, i36);
                iArr[1] = Math.max(0, -i36);
                if (zM15284L) {
                    C3385g c3385g9 = (C3385g) this.f13942o.getLayoutParams();
                    int measuredWidth4 = iMin - this.f13942o.getMeasuredWidth();
                    int measuredHeight4 = this.f13942o.getMeasuredHeight() + paddingTop;
                    this.f13942o.layout(measuredWidth4, paddingTop, iMin, measuredHeight4);
                    i20 = measuredWidth4 - this.f13912D;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) c3385g9).bottomMargin;
                } else {
                    i20 = iMin;
                }
                if (zM15284L2) {
                    int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C3385g) this.f13943p.getLayoutParams())).topMargin;
                    this.f13943p.layout(iMin - this.f13943p.getMeasuredWidth(), i37, iMin, this.f13943p.getMeasuredHeight() + i37);
                    i21 = iMin - this.f13912D;
                } else {
                    i21 = iMin;
                }
                if (z9) {
                    iMin = Math.min(i20, i21);
                }
                iMax = i14;
                i16 = 0;
            } else {
                if (z9) {
                    i15 = this.f13911C;
                } else {
                    i15 = 0;
                }
                i16 = 0;
                int i38 = i15 - iArr[0];
                iMax = i14 + Math.max(0, i38);
                iArr[0] = Math.max(0, -i38);
                if (zM15284L) {
                    C3385g c3385g10 = (C3385g) this.f13942o.getLayoutParams();
                    int measuredWidth5 = this.f13942o.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f13942o.getMeasuredHeight() + paddingTop;
                    this.f13942o.layout(iMax, paddingTop, measuredWidth5, measuredHeight5);
                    i17 = measuredWidth5 + this.f13912D;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) c3385g10).bottomMargin;
                } else {
                    i17 = iMax;
                }
                if (zM15284L2) {
                    int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C3385g) this.f13943p.getLayoutParams())).topMargin;
                    int measuredWidth6 = this.f13943p.getMeasuredWidth() + iMax;
                    this.f13943p.layout(iMax, i39, measuredWidth6, this.f13943p.getMeasuredHeight() + i39);
                    i18 = measuredWidth6 + this.f13912D;
                } else {
                    i18 = iMax;
                }
                if (z9) {
                    iMax = Math.max(i17, i18);
                }
            }
        } else {
            if (zM15284L) {
                textView = this.f13942o;
            } else {
                textView = this.f13943p;
            }
            if (zM15284L2) {
                textView2 = this.f13943p;
            } else {
                textView2 = this.f13942o;
            }
            c3385g = (C3385g) textView.getLayoutParams();
            c3385g2 = (C3385g) textView2.getLayoutParams();
            i12 = measuredHeight;
            if (zM15284L) {
            }
            i13 = this.f13918J & 112;
            i14 = iMax;
            if (i13 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c3385g).topMargin + this.f13913E;
            } else if (i13 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i12) / 2;
                i22 = ((ViewGroup.MarginLayoutParams) c3385g).topMargin;
                i23 = this.f13913E;
                if (iMax2 < i22 + i23) {
                    iMax2 = i22 + i23;
                } else {
                    i24 = (((height - paddingBottom) - i12) - iMax2) - paddingTop2;
                    i25 = ((ViewGroup.MarginLayoutParams) c3385g).bottomMargin;
                    i26 = this.f13914F;
                    if (i24 < i25 + i26) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c3385g2).bottomMargin + i26) - i24));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c3385g2).bottomMargin) - this.f13914F) - i12;
            }
            if (z10) {
                if (z9) {
                    i19 = this.f13911C;
                } else {
                    i19 = 0;
                }
                int i310 = i19 - iArr[1];
                iMin -= Math.max(0, i310);
                iArr[1] = Math.max(0, -i310);
                if (zM15284L) {
                    C3385g c3385g11 = (C3385g) this.f13942o.getLayoutParams();
                    int measuredWidth7 = iMin - this.f13942o.getMeasuredWidth();
                    int measuredHeight6 = this.f13942o.getMeasuredHeight() + paddingTop;
                    this.f13942o.layout(measuredWidth7, paddingTop, iMin, measuredHeight6);
                    i20 = measuredWidth7 - this.f13912D;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) c3385g11).bottomMargin;
                } else {
                    i20 = iMin;
                }
                if (zM15284L2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C3385g) this.f13943p.getLayoutParams())).topMargin;
                    this.f13943p.layout(iMin - this.f13943p.getMeasuredWidth(), i311, iMin, this.f13943p.getMeasuredHeight() + i311);
                    i21 = iMin - this.f13912D;
                } else {
                    i21 = iMin;
                }
                if (z9) {
                    iMin = Math.min(i20, i21);
                }
                iMax = i14;
                i16 = 0;
            } else {
                if (z9) {
                    i15 = this.f13911C;
                } else {
                    i15 = 0;
                }
                i16 = 0;
                int i312 = i15 - iArr[0];
                iMax = i14 + Math.max(0, i312);
                iArr[0] = Math.max(0, -i312);
                if (zM15284L) {
                    C3385g c3385g12 = (C3385g) this.f13942o.getLayoutParams();
                    int measuredWidth8 = this.f13942o.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f13942o.getMeasuredHeight() + paddingTop;
                    this.f13942o.layout(iMax, paddingTop, measuredWidth8, measuredHeight7);
                    i17 = measuredWidth8 + this.f13912D;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) c3385g12).bottomMargin;
                } else {
                    i17 = iMax;
                }
                if (zM15284L2) {
                    int i313 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C3385g) this.f13943p.getLayoutParams())).topMargin;
                    int measuredWidth9 = this.f13943p.getMeasuredWidth() + iMax;
                    this.f13943p.layout(iMax, i313, measuredWidth9, this.f13943p.getMeasuredHeight() + i313);
                    i18 = measuredWidth9 + this.f13912D;
                } else {
                    i18 = iMax;
                }
                if (z9) {
                    iMax = Math.max(i17, i18);
                }
            }
        }
        m15285b(this.f13925Q, 3);
        size = this.f13925Q.size();
        iM15277A2 = iMax;
        while (i27 < size) {
            iM15277A2 = m15277A((View) this.f13925Q.get(i27), iM15277A2, iArr, iMin2);
        }
        m15285b(this.f13925Q, 5);
        size2 = this.f13925Q.size();
        while (i28 < size2) {
            iMin = m15278B((View) this.f13925Q.get(i28), iMin, iArr, iMin2);
        }
        m15285b(this.f13925Q, 1);
        int iM15297u2 = m15297u(this.f13925Q, iArr);
        i29 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iM15297u2 / 2);
        i30 = iM15297u2 + i29;
        if (i29 >= iM15277A2) {
            if (i30 > iMin) {
                iM15277A2 = i29 - (i30 - iMin);
            } else {
                iM15277A2 = i29;
            }
        }
        size3 = this.f13925Q.size();
        while (i16 < size3) {
            iM15277A2 = m15277A((View) this.f13925Q.get(i16), iM15277A2, iArr, iMin2);
            i16++;
        }
        this.f13925Q.clear();
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int[] iArr;
        int measuredHeight;
        int iCombineMeasuredStates2;
        int iMax2;
        int[] iArr2 = this.f13927S;
        boolean zM15435a = AbstractC3412i0.m15435a(this);
        int i10 = !zM15435a ? 1 : 0;
        if (m15284L(this.f13944q)) {
            m15280D(this.f13944q, i8, 0, i9, 0, this.f13910B);
            measuredWidth = this.f13944q.getMeasuredWidth() + m15295s(this.f13944q);
            iMax = Math.max(0, this.f13944q.getMeasuredHeight() + m15296t(this.f13944q));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f13944q.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (m15284L(this.f13948u)) {
            m15280D(this.f13948u, i8, 0, i9, 0, this.f13910B);
            measuredWidth = this.f13948u.getMeasuredWidth() + m15295s(this.f13948u);
            iMax = Math.max(iMax, this.f13948u.getMeasuredHeight() + m15296t(this.f13948u));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f13948u.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr2[zM15435a ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (m15284L(this.f13941n)) {
            m15280D(this.f13941n, i8, iMax3, i9, 0, this.f13910B);
            measuredWidth2 = this.f13941n.getMeasuredWidth() + m15295s(this.f13941n);
            iMax = Math.max(iMax, this.f13941n.getMeasuredHeight() + m15296t(this.f13941n));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f13941n.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr2[i10] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (m15284L(this.f13949v)) {
            iArr = iArr2;
            iMax4 += m15279C(this.f13949v, i8, iMax4, i9, 0, iArr);
            iMax = Math.max(iMax, this.f13949v.getMeasuredHeight() + m15296t(this.f13949v));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f13949v.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (m15284L(this.f13945r)) {
            iMax4 += m15279C(this.f13945r, i8, iMax4, i9, 0, iArr);
            iMax = Math.max(iMax, this.f13945r.getMeasuredHeight() + m15296t(this.f13945r));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f13945r.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (((C3385g) childAt.getLayoutParams()).f13961b == 0 && m15284L(childAt)) {
                iMax4 += m15279C(childAt, i8, iMax4, i9, 0, iArr);
                int iMax5 = Math.max(iMax, childAt.getMeasuredHeight() + m15296t(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax5;
            } else {
                iMax4 = iMax4;
            }
        }
        int i12 = iMax4;
        int i13 = this.f13913E + this.f13914F;
        int i14 = this.f13911C + this.f13912D;
        if (m15284L(this.f13942o)) {
            m15279C(this.f13942o, i8, i12 + i14, i9, i13, iArr);
            int measuredWidth3 = this.f13942o.getMeasuredWidth() + m15295s(this.f13942o);
            measuredHeight = this.f13942o.getMeasuredHeight() + m15296t(this.f13942o);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f13942o.getMeasuredState());
            iMax2 = measuredWidth3;
        } else {
            measuredHeight = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (m15284L(this.f13943p)) {
            iMax2 = Math.max(iMax2, m15279C(this.f13943p, i8, i12 + i14, i9, measuredHeight + i13, iArr));
            measuredHeight += this.f13943p.getMeasuredHeight() + m15296t(this.f13943p);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f13943p.getMeasuredState());
        }
        if (m15284L(this.f13942o) || m15284L(this.f13943p)) {
            measuredHeight += i13;
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i12 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i8, (-16777216) & iCombineMeasuredStates2), m15283K() ? 0 : View.resolveSizeAndState(Math.max(Math.max(iMax, measuredHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i9, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof C3387i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C3387i c3387i = (C3387i) parcelable;
        super.onRestoreInstanceState(c3387i.m12162a());
        ActionMenuView actionMenuView = this.f13941n;
        C3337d c3337dM15080I = actionMenuView != null ? actionMenuView.m15080I() : null;
        int i8 = c3387i.f13962p;
        if (i8 != 0 && this.f13933b0 != null && c3337dM15080I != null && (menuItemFindItem = c3337dM15080I.findItem(i8)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (c3387i.f13963q) {
            m15282F();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i8) {
        super.onRtlPropertiesChanged(i8);
        m15287g();
        this.f13915G.m15328f(i8 == 1);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C3338e c3338e;
        C3387i c3387i = new C3387i(super.onSaveInstanceState());
        C3384f c3384f = this.f13933b0;
        if (c3384f != null && (c3338e = c3384f.f13959o) != null) {
            c3387i.f13962p = c3338e.getItemId();
        }
        c3387i.f13963q = m15314z();
        return c3387i;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f13923O = false;
        }
        if (!this.f13923O) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f13923O = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f13923O = false;
        }
        return true;
    }

    public void setBackInvokedCallbackEnabled(boolean z8) {
        if (this.f13939h0 != z8) {
            this.f13939h0 = z8;
            m15304N();
        }
    }

    public void setCollapseContentDescription(int i8) {
        setCollapseContentDescription(i8 != 0 ? getContext().getText(i8) : null);
    }

    public void setCollapseIcon(int i8) {
        setCollapseIcon(AbstractC6285a.m31210b(getContext(), i8));
    }

    public void setCollapsible(boolean z8) {
        this.f13936e0 = z8;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i8) {
        if (i8 < 0) {
            i8 = Integer.MIN_VALUE;
        }
        if (i8 != this.f13917I) {
            this.f13917I = i8;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i8) {
        if (i8 < 0) {
            i8 = Integer.MIN_VALUE;
        }
        if (i8 != this.f13916H) {
            this.f13916H = i8;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i8) {
        setLogo(AbstractC6285a.m31210b(getContext(), i8));
    }

    public void setLogoDescription(int i8) {
        setLogoDescription(getContext().getText(i8));
    }

    public void setNavigationContentDescription(int i8) {
        setNavigationContentDescription(i8 != 0 ? getContext().getText(i8) : null);
    }

    public void setNavigationIcon(int i8) {
        setNavigationIcon(AbstractC6285a.m31210b(getContext(), i8));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m15291l();
        this.f13944q.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        m15289j();
        this.f13941n.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i8) {
        if (this.f13951x != i8) {
            this.f13951x = i8;
            if (i8 == 0) {
                this.f13950w = getContext();
            } else {
                this.f13950w = new ContextThemeWrapper(getContext(), i8);
            }
        }
    }

    public void setSubtitle(int i8) {
        setSubtitle(getContext().getText(i8));
    }

    public void setSubtitleTextColor(int i8) {
        setSubtitleTextColor(ColorStateList.valueOf(i8));
    }

    public void setTitle(int i8) {
        setTitle(getContext().getText(i8));
    }

    public void setTitleMarginBottom(int i8) {
        this.f13914F = i8;
        requestLayout();
    }

    public void setTitleMarginEnd(int i8) {
        this.f13912D = i8;
        requestLayout();
    }

    public void setTitleMarginStart(int i8) {
        this.f13911C = i8;
        requestLayout();
    }

    public void setTitleMarginTop(int i8) {
        this.f13913E = i8;
        requestLayout();
    }

    public void setTitleTextColor(int i8) {
        setTitleTextColor(ColorStateList.valueOf(i8));
    }

    /* JADX INFO: renamed from: v */
    public boolean m15311v() {
        C3384f c3384f = this.f13933b0;
        return (c3384f == null || c3384f.f13959o == null) ? false : true;
    }

    /* JADX INFO: renamed from: w */
    public void m15312w(int i8) {
        getMenuInflater().inflate(i8, getMenu());
    }

    /* JADX INFO: renamed from: x */
    public void m15313x() {
        ArrayList arrayList = this.f13929U;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            getMenu().removeItem(((MenuItem) obj).getItemId());
        }
        m15281E();
    }

    /* JADX INFO: renamed from: z */
    public boolean m15314z() {
        ActionMenuView actionMenuView = this.f13941n;
        return actionMenuView != null && actionMenuView.m15079F();
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C3385g extends AbstractC6249a {

        /* JADX INFO: renamed from: b */
        int f13961b;

        public C3385g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f13961b = 0;
        }

        /* JADX INFO: renamed from: a */
        void m15319a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public C3385g(int i8, int i9) {
            super(i8, i9);
            this.f13961b = 0;
            this.f27887a = 8388627;
        }

        public C3385g(C3385g c3385g) {
            super((AbstractC6249a) c3385g);
            this.f13961b = 0;
            this.f13961b = c3385g.f13961b;
        }

        public C3385g(AbstractC6249a abstractC6249a) {
            super(abstractC6249a);
            this.f13961b = 0;
        }

        public C3385g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f13961b = 0;
            m15319a(marginLayoutParams);
        }

        public C3385g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f13961b = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f13918J = 8388627;
        this.f13925Q = new ArrayList();
        this.f13926R = new ArrayList();
        this.f13927S = new int[2];
        this.f13928T = new C1936z(new Runnable() { // from class: androidx.appcompat.widget.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.f14003n.m15313x();
            }
        });
        this.f13929U = new ArrayList();
        this.f13930V = new C3379a();
        this.f13940i0 = new RunnableC3380b();
        C3393Y c3393yM15340u = C3393Y.m15340u(getContext(), attributeSet, AbstractC6160i.f27656m2, i8, 0);
        AbstractC1883a0.m8987b0(this, context, AbstractC6160i.f27656m2, attributeSet, c3393yM15340u.m15357q(), i8, 0);
        this.f13952y = c3393yM15340u.m15354n(AbstractC6160i.f27561O2, 0);
        this.f13953z = c3393yM15340u.m15354n(AbstractC6160i.f27525F2, 0);
        this.f13918J = c3393yM15340u.m15352l(AbstractC6160i.f27660n2, this.f13918J);
        this.f13909A = c3393yM15340u.m15352l(AbstractC6160i.f27664o2, 48);
        int iM15345e = c3393yM15340u.m15345e(AbstractC6160i.f27537I2, 0);
        iM15345e = c3393yM15340u.m15358r(AbstractC6160i.f27557N2) ? c3393yM15340u.m15345e(AbstractC6160i.f27557N2, iM15345e) : iM15345e;
        this.f13914F = iM15345e;
        this.f13913E = iM15345e;
        this.f13912D = iM15345e;
        this.f13911C = iM15345e;
        int iM15345e2 = c3393yM15340u.m15345e(AbstractC6160i.f27549L2, -1);
        if (iM15345e2 >= 0) {
            this.f13911C = iM15345e2;
        }
        int iM15345e3 = c3393yM15340u.m15345e(AbstractC6160i.f27545K2, -1);
        if (iM15345e3 >= 0) {
            this.f13912D = iM15345e3;
        }
        int iM15345e4 = c3393yM15340u.m15345e(AbstractC6160i.f27553M2, -1);
        if (iM15345e4 >= 0) {
            this.f13913E = iM15345e4;
        }
        int iM15345e5 = c3393yM15340u.m15345e(AbstractC6160i.f27541J2, -1);
        if (iM15345e5 >= 0) {
            this.f13914F = iM15345e5;
        }
        this.f13910B = c3393yM15340u.m15346f(AbstractC6160i.f27708z2, -1);
        int iM15345e6 = c3393yM15340u.m15345e(AbstractC6160i.f27692v2, Integer.MIN_VALUE);
        int iM15345e7 = c3393yM15340u.m15345e(AbstractC6160i.f27676r2, Integer.MIN_VALUE);
        int iM15346f = c3393yM15340u.m15346f(AbstractC6160i.f27684t2, 0);
        int iM15346f2 = c3393yM15340u.m15346f(AbstractC6160i.f27688u2, 0);
        m15287g();
        this.f13915G.m15327e(iM15346f, iM15346f2);
        if (iM15345e6 != Integer.MIN_VALUE || iM15345e7 != Integer.MIN_VALUE) {
            this.f13915G.m15329g(iM15345e6, iM15345e7);
        }
        this.f13916H = c3393yM15340u.m15345e(AbstractC6160i.f27696w2, Integer.MIN_VALUE);
        this.f13917I = c3393yM15340u.m15345e(AbstractC6160i.f27680s2, Integer.MIN_VALUE);
        this.f13946s = c3393yM15340u.m15347g(AbstractC6160i.f27672q2);
        this.f13947t = c3393yM15340u.m15356p(AbstractC6160i.f27668p2);
        CharSequence charSequenceM15356p = c3393yM15340u.m15356p(AbstractC6160i.f27533H2);
        if (!TextUtils.isEmpty(charSequenceM15356p)) {
            setTitle(charSequenceM15356p);
        }
        CharSequence charSequenceM15356p2 = c3393yM15340u.m15356p(AbstractC6160i.f27521E2);
        if (!TextUtils.isEmpty(charSequenceM15356p2)) {
            setSubtitle(charSequenceM15356p2);
        }
        this.f13950w = getContext();
        setPopupTheme(c3393yM15340u.m15354n(AbstractC6160i.f27517D2, 0));
        Drawable drawableM15347g = c3393yM15340u.m15347g(AbstractC6160i.f27513C2);
        if (drawableM15347g != null) {
            setNavigationIcon(drawableM15347g);
        }
        CharSequence charSequenceM15356p3 = c3393yM15340u.m15356p(AbstractC6160i.f27509B2);
        if (!TextUtils.isEmpty(charSequenceM15356p3)) {
            setNavigationContentDescription(charSequenceM15356p3);
        }
        Drawable drawableM15347g2 = c3393yM15340u.m15347g(AbstractC6160i.f27700x2);
        if (drawableM15347g2 != null) {
            setLogo(drawableM15347g2);
        }
        CharSequence charSequenceM15356p4 = c3393yM15340u.m15356p(AbstractC6160i.f27704y2);
        if (!TextUtils.isEmpty(charSequenceM15356p4)) {
            setLogoDescription(charSequenceM15356p4);
        }
        if (c3393yM15340u.m15358r(AbstractC6160i.f27565P2)) {
            setTitleTextColor(c3393yM15340u.m15343c(AbstractC6160i.f27565P2));
        }
        if (c3393yM15340u.m15358r(AbstractC6160i.f27529G2)) {
            setSubtitleTextColor(c3393yM15340u.m15343c(AbstractC6160i.f27529G2));
        }
        if (c3393yM15340u.m15358r(AbstractC6160i.f27505A2)) {
            m15312w(c3393yM15340u.m15354n(AbstractC6160i.f27505A2, 0));
        }
        c3393yM15340u.m15360w();
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m15307f();
        }
        ImageButton imageButton = this.f13948u;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            m15307f();
            this.f13948u.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f13948u;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f13946s);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            m15288i();
            if (!m15298y(this.f13945r)) {
                m15286d(this.f13945r, true);
            }
        } else {
            ImageView imageView = this.f13945r;
            if (imageView != null && m15298y(imageView)) {
                removeView(this.f13945r);
                this.f13926R.remove(this.f13945r);
            }
        }
        ImageView imageView2 = this.f13945r;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m15288i();
        }
        ImageView imageView = this.f13945r;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m15291l();
        }
        ImageButton imageButton = this.f13944q;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            AbstractC3402d0.m15399a(this.f13944q, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m15291l();
            if (!m15298y(this.f13944q)) {
                m15286d(this.f13944q, true);
            }
        } else {
            ImageButton imageButton = this.f13944q;
            if (imageButton != null && m15298y(imageButton)) {
                removeView(this.f13944q);
                this.f13926R.remove(this.f13944q);
            }
        }
        ImageButton imageButton2 = this.f13944q;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f13943p;
            if (textView != null && m15298y(textView)) {
                removeView(this.f13943p);
                this.f13926R.remove(this.f13943p);
            }
        } else {
            if (this.f13943p == null) {
                Context context = getContext();
                C3345A c3345a = new C3345A(context);
                this.f13943p = c3345a;
                c3345a.setSingleLine();
                this.f13943p.setEllipsize(TextUtils.TruncateAt.END);
                int i8 = this.f13953z;
                if (i8 != 0) {
                    this.f13943p.setTextAppearance(context, i8);
                }
                ColorStateList colorStateList = this.f13922N;
                if (colorStateList != null) {
                    this.f13943p.setTextColor(colorStateList);
                }
            }
            if (!m15298y(this.f13943p)) {
                m15286d(this.f13943p, true);
            }
        }
        TextView textView2 = this.f13943p;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f13920L = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f13922N = colorStateList;
        TextView textView = this.f13943p;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f13942o;
            if (textView != null && m15298y(textView)) {
                removeView(this.f13942o);
                this.f13926R.remove(this.f13942o);
            }
        } else {
            if (this.f13942o == null) {
                Context context = getContext();
                C3345A c3345a = new C3345A(context);
                this.f13942o = c3345a;
                c3345a.setSingleLine();
                this.f13942o.setEllipsize(TextUtils.TruncateAt.END);
                int i8 = this.f13952y;
                if (i8 != 0) {
                    this.f13942o.setTextAppearance(context, i8);
                }
                ColorStateList colorStateList = this.f13921M;
                if (colorStateList != null) {
                    this.f13942o.setTextColor(colorStateList);
                }
            }
            if (!m15298y(this.f13942o)) {
                m15286d(this.f13942o, true);
            }
        }
        TextView textView2 = this.f13942o;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f13919K = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f13921M = colorStateList;
        TextView textView = this.f13942o;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C3387i extends AbstractC2569a {
        public static final Parcelable.Creator<C3387i> CREATOR = new a();

        /* JADX INFO: renamed from: p */
        int f13962p;

        /* JADX INFO: renamed from: q */
        boolean f13963q;

        /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$i$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C3387i createFromParcel(Parcel parcel) {
                return new C3387i(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C3387i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C3387i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C3387i[] newArray(int i8) {
                return new C3387i[i8];
            }
        }

        public C3387i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f13962p = parcel.readInt();
            this.f13963q = parcel.readInt() != 0;
        }

        @Override // p189V.AbstractC2569a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeInt(this.f13962p);
            parcel.writeInt(this.f13963q ? 1 : 0);
        }

        public C3387i(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public void setOnMenuItemClickListener(InterfaceC3386h interfaceC3386h) {
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class C3384f implements InterfaceC3341h {

        /* JADX INFO: renamed from: n */
        C3337d f13958n;

        /* JADX INFO: renamed from: o */
        C3338e f13959o;

        C3384f() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3341h
        /* JADX INFO: renamed from: b */
        public void mo14885b(boolean z8) {
            if (this.f13959o != null) {
                C3337d c3337d = this.f13958n;
                if (c3337d != null) {
                    int size = c3337d.size();
                    for (int i8 = 0; i8 < size; i8++) {
                        if (this.f13958n.getItem(i8) == this.f13959o) {
                            return;
                        }
                    }
                }
                mo14886d(this.f13958n, this.f13959o);
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3341h
        /* JADX INFO: renamed from: c */
        public boolean mo14905c() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3341h
        /* JADX INFO: renamed from: d */
        public boolean mo14886d(C3337d c3337d, C3338e c3338e) {
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f13949v);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f13948u);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f13949v = null;
            toolbar3.m15305a();
            this.f13959o = null;
            Toolbar.this.requestLayout();
            c3338e.m14993q(false);
            Toolbar.this.m15304N();
            return true;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3341h
        /* JADX INFO: renamed from: f */
        public boolean mo14888f(C3337d c3337d, C3338e c3338e) {
            Toolbar.this.m15307f();
            ViewParent parent = Toolbar.this.f13948u.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f13948u);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f13948u);
            }
            Toolbar.this.f13949v = c3338e.getActionView();
            this.f13959o = c3338e;
            ViewParent parent2 = Toolbar.this.f13949v.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f13949v);
                }
                C3385g c3385gGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                c3385gGenerateDefaultLayoutParams.f27887a = (toolbar4.f13909A & 112) | 8388611;
                c3385gGenerateDefaultLayoutParams.f13961b = 2;
                toolbar4.f13949v.setLayoutParams(c3385gGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f13949v);
            }
            Toolbar.this.m15299G();
            Toolbar.this.requestLayout();
            c3338e.m14993q(true);
            Toolbar toolbar6 = Toolbar.this;
            View view = toolbar6.f13949v;
            toolbar6.m15304N();
            return true;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3341h
        /* JADX INFO: renamed from: i */
        public void mo14891i(Context context, C3337d c3337d) {
            C3338e c3338e;
            C3337d c3337d2 = this.f13958n;
            if (c3337d2 != null && (c3338e = this.f13959o) != null) {
                c3337d2.mo14957e(c3338e);
            }
            this.f13958n = c3337d;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3341h
        /* JADX INFO: renamed from: k */
        public boolean mo14893k(SubMenuC3344k subMenuC3344k) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3341h
        /* JADX INFO: renamed from: a */
        public void mo14884a(C3337d c3337d, boolean z8) {
        }
    }
}
