package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.AbstractC3334a;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C3337d;
import androidx.appcompat.view.menu.C3338e;
import androidx.appcompat.view.menu.C3340g;
import androidx.appcompat.view.menu.InterfaceC3341h;
import androidx.appcompat.view.menu.InterfaceC3342i;
import androidx.appcompat.view.menu.SubMenuC3344k;
import java.util.ArrayList;
import p063H.AbstractC0746a;
import p297g.AbstractC6152a;
import p297g.AbstractC6157f;
import p353m.C6587a;
import p362n.InterfaceC6685b;

/* JADX INFO: renamed from: androidx.appcompat.widget.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3399c extends AbstractC3334a {

    /* JADX INFO: renamed from: A */
    private boolean f14006A;

    /* JADX INFO: renamed from: B */
    private int f14007B;

    /* JADX INFO: renamed from: C */
    private int f14008C;

    /* JADX INFO: renamed from: D */
    private int f14009D;

    /* JADX INFO: renamed from: E */
    private boolean f14010E;

    /* JADX INFO: renamed from: F */
    private boolean f14011F;

    /* JADX INFO: renamed from: G */
    private boolean f14012G;

    /* JADX INFO: renamed from: H */
    private boolean f14013H;

    /* JADX INFO: renamed from: I */
    private int f14014I;

    /* JADX INFO: renamed from: J */
    private final SparseBooleanArray f14015J;

    /* JADX INFO: renamed from: K */
    e f14016K;

    /* JADX INFO: renamed from: L */
    a f14017L;

    /* JADX INFO: renamed from: M */
    c f14018M;

    /* JADX INFO: renamed from: N */
    private b f14019N;

    /* JADX INFO: renamed from: O */
    final f f14020O;

    /* JADX INFO: renamed from: P */
    int f14021P;

    /* JADX INFO: renamed from: w */
    d f14022w;

    /* JADX INFO: renamed from: x */
    private Drawable f14023x;

    /* JADX INFO: renamed from: y */
    private boolean f14024y;

    /* JADX INFO: renamed from: z */
    private boolean f14025z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class a extends C3340g {
        public a(Context context, SubMenuC3344k subMenuC3344k, View view) {
            super(context, subMenuC3344k, view, false, AbstractC6152a.f27379f);
            if (!((C3338e) subMenuC3344k.getItem()).m14987k()) {
                View view2 = C3399c.this.f14022w;
                m15014f(view2 == null ? (View) ((AbstractC3334a) C3399c.this).f13480v : view2);
            }
            m15018j(C3399c.this.f14020O);
        }

        @Override // androidx.appcompat.view.menu.C3340g
        /* JADX INFO: renamed from: e */
        protected void mo15013e() {
            C3399c c3399c = C3399c.this;
            c3399c.f14017L = null;
            c3399c.f14021P = 0;
            super.mo15013e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class b extends ActionMenuItemView.AbstractC3333b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.AbstractC3333b
        /* JADX INFO: renamed from: a */
        public InterfaceC6685b mo14876a() {
            a aVar = C3399c.this.f14017L;
            if (aVar != null) {
                return aVar.m15011c();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class c implements Runnable {

        /* JADX INFO: renamed from: n */
        private e f14028n;

        public c(e eVar) {
            this.f14028n = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((AbstractC3334a) C3399c.this).f13474p != null) {
                ((AbstractC3334a) C3399c.this).f13474p.m14955c();
            }
            View view = (View) ((AbstractC3334a) C3399c.this).f13480v;
            if (view != null && view.getWindowToken() != null && this.f14028n.m15020m()) {
                C3399c.this.f14016K = this.f14028n;
            }
            C3399c.this.f14018M = null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class d extends C3421r implements ActionMenuView.InterfaceC3352a {

        /* JADX INFO: renamed from: androidx.appcompat.widget.c$d$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends AbstractViewOnTouchListenerC3369M {

            /* JADX INFO: renamed from: w */
            final /* synthetic */ C3399c f14031w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, C3399c c3399c) {
                super(view);
                this.f14031w = c3399c;
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC3369M
            /* JADX INFO: renamed from: b */
            public InterfaceC6685b mo14874b() {
                e eVar = C3399c.this.f14016K;
                if (eVar == null) {
                    return null;
                }
                return eVar.m15011c();
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC3369M
            /* JADX INFO: renamed from: c */
            public boolean mo14875c() {
                C3399c.this.m15379H();
                return true;
            }

            @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC3369M
            /* JADX INFO: renamed from: d */
            public boolean mo15168d() {
                C3399c c3399c = C3399c.this;
                if (c3399c.f14018M != null) {
                    return false;
                }
                c3399c.m15382z();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, AbstractC6152a.f27378e);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            AbstractC3402d0.m15399a(this, getContentDescription());
            setOnTouchListener(new a(this, C3399c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC3352a
        /* JADX INFO: renamed from: a */
        public boolean mo14869a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC3352a
        /* JADX INFO: renamed from: b */
        public boolean mo14870b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            C3399c.this.m15379H();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i8, int i9, int i10, int i11) {
            boolean frame = super.setFrame(i8, i9, i10, i11);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                AbstractC0746a.m3520l(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class e extends C3340g {
        public e(Context context, C3337d c3337d, View view, boolean z8) {
            super(context, c3337d, view, z8, AbstractC6152a.f27379f);
            m15016h(8388613);
            m15018j(C3399c.this.f14020O);
        }

        @Override // androidx.appcompat.view.menu.C3340g
        /* JADX INFO: renamed from: e */
        protected void mo15013e() {
            if (((AbstractC3334a) C3399c.this).f13474p != null) {
                ((AbstractC3334a) C3399c.this).f13474p.close();
            }
            C3399c.this.f14016K = null;
            super.mo15013e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class f implements InterfaceC3341h.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3341h.a
        /* JADX INFO: renamed from: a */
        public void mo15022a(C3337d c3337d, boolean z8) {
            if (c3337d instanceof SubMenuC3344k) {
                c3337d.mo14973z().m14956d(false);
            }
            InterfaceC3341h.a aVarM14895m = C3399c.this.m14895m();
            if (aVarM14895m != null) {
                aVarM14895m.mo15022a(c3337d, z8);
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC3341h.a
        /* JADX INFO: renamed from: b */
        public boolean mo15023b(C3337d c3337d) {
            if (c3337d == ((AbstractC3334a) C3399c.this).f13474p) {
                return false;
            }
            C3399c.this.f14021P = ((SubMenuC3344k) c3337d).getItem().getItemId();
            InterfaceC3341h.a aVarM14895m = C3399c.this.m14895m();
            if (aVarM14895m != null) {
                return aVarM14895m.mo15023b(c3337d);
            }
            return false;
        }
    }

    public C3399c(Context context) {
        super(context, AbstractC6157f.f27477c, AbstractC6157f.f27476b);
        this.f14015J = new SparseBooleanArray();
        this.f14020O = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x */
    private View m15371x(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f13480v;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = viewGroup.getChildAt(i8);
            if ((childAt instanceof InterfaceC3342i.a) && ((InterfaceC3342i.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: A */
    public boolean m15372A() {
        a aVar = this.f14017L;
        if (aVar == null) {
            return false;
        }
        aVar.m15010b();
        return true;
    }

    /* JADX INFO: renamed from: B */
    public boolean m15373B() {
        e eVar = this.f14016K;
        return eVar != null && eVar.m15012d();
    }

    /* JADX INFO: renamed from: C */
    public void m15374C(Configuration configuration) {
        if (!this.f14010E) {
            this.f14009D = C6587a.m32098a(this.f13473o).m32100c();
        }
        C3337d c3337d = this.f13474p;
        if (c3337d != null) {
            c3337d.m14940H(true);
        }
    }

    /* JADX INFO: renamed from: D */
    public void m15375D(boolean z8) {
        this.f14013H = z8;
    }

    /* JADX INFO: renamed from: E */
    public void m15376E(ActionMenuView actionMenuView) {
        this.f13480v = actionMenuView;
        actionMenuView.m15078E(this.f13474p);
    }

    /* JADX INFO: renamed from: F */
    public void m15377F(Drawable drawable) {
        d dVar = this.f14022w;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.f14024y = true;
            this.f14023x = drawable;
        }
    }

    /* JADX INFO: renamed from: G */
    public void m15378G(boolean z8) {
        this.f14025z = z8;
        this.f14006A = true;
    }

    /* JADX INFO: renamed from: H */
    public boolean m15379H() {
        C3337d c3337d;
        if (!this.f14025z || m15373B() || (c3337d = this.f13474p) == null || this.f13480v == null || this.f14018M != null || c3337d.m14970v().isEmpty()) {
            return false;
        }
        c cVar = new c(new e(this.f13473o, this.f13474p, this.f14022w, true));
        this.f14018M = cVar;
        ((View) this.f13480v).post(cVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3334a, androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: a */
    public void mo14884a(C3337d c3337d, boolean z8) {
        m15380w();
        super.mo14884a(c3337d, z8);
    }

    @Override // androidx.appcompat.view.menu.AbstractC3334a, androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: b */
    public void mo14885b(boolean z8) {
        super.mo14885b(z8);
        ((View) this.f13480v).requestLayout();
        C3337d c3337d = this.f13474p;
        boolean z9 = false;
        if (c3337d != null) {
            ArrayList arrayListM14966r = c3337d.m14966r();
            int size = arrayListM14966r.size();
            for (int i8 = 0; i8 < size; i8++) {
                ((C3338e) arrayListM14966r.get(i8)).m14983g();
            }
        }
        C3337d c3337d2 = this.f13474p;
        ArrayList arrayListM14970v = c3337d2 != null ? c3337d2.m14970v() : null;
        if (this.f14025z && arrayListM14970v != null) {
            int size2 = arrayListM14970v.size();
            if (size2 == 1) {
                z9 = !((C3338e) arrayListM14970v.get(0)).isActionViewExpanded();
            } else if (size2 > 0) {
                z9 = true;
            }
        }
        if (z9) {
            if (this.f14022w == null) {
                this.f14022w = new d(this.f13472n);
            }
            ViewGroup viewGroup = (ViewGroup) this.f14022w.getParent();
            if (viewGroup != this.f13480v) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f14022w);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f13480v;
                actionMenuView.addView(this.f14022w, actionMenuView.m15076C());
            }
        } else {
            d dVar = this.f14022w;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.f13480v;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f14022w);
                }
            }
        }
        ((ActionMenuView) this.f13480v).setOverflowReserved(this.f14025z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.appcompat.widget.c] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r15v1, types: [androidx.appcompat.view.menu.e] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: c */
    public boolean mo14905c() {
        ArrayList arrayListM14933A;
        int size;
        int i8;
        int iM15072G;
        boolean r8;
        C3399c c3399c = this;
        C3337d c3337d = c3399c.f13474p;
        View view = null;
        int r9 = 0;
        if (c3337d != null) {
            arrayListM14933A = c3337d.m14933A();
            size = arrayListM14933A.size();
        } else {
            arrayListM14933A = null;
            size = 0;
        }
        int i9 = c3399c.f14009D;
        int i10 = c3399c.f14008C;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c3399c.f13480v;
        boolean z8 = false;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            C3338e c3338e = (C3338e) arrayListM14933A.get(i13);
            if (c3338e.m14990n()) {
                i11++;
            } else if (c3338e.m14989m()) {
                i12++;
            } else {
                z8 = true;
            }
            if (c3399c.f14013H && c3338e.isActionViewExpanded()) {
                i9 = 0;
            }
        }
        if (c3399c.f14025z && (z8 || i12 + i11 > i9)) {
            i9--;
        }
        int i14 = i9 - i11;
        SparseBooleanArray sparseBooleanArray = c3399c.f14015J;
        sparseBooleanArray.clear();
        if (c3399c.f14011F) {
            int i15 = c3399c.f14014I;
            iM15072G = i10 / i15;
            i8 = i15 + ((i10 % i15) / iM15072G);
        } else {
            i8 = 0;
            iM15072G = 0;
        }
        int i16 = 0;
        int i17 = 0;
        C3399c r10 = c3399c;
        while (i16 < size) {
            C3338e r15 = (C3338e) arrayListM14933A.get(i16);
            if (r15.m14990n()) {
                View viewMo14896n = r10.mo14896n(r15, view, viewGroup);
                if (r10.f14011F) {
                    iM15072G -= ActionMenuView.m15072G(viewMo14896n, i8, iM15072G, iMakeMeasureSpec, r9);
                } else {
                    viewMo14896n.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewMo14896n.getMeasuredWidth();
                i10 -= measuredWidth;
                if (i17 == 0) {
                    i17 = measuredWidth;
                }
                int groupId = r15.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                r15.m14996t(true);
                r8 = false;
            } else if (r15.m14989m()) {
                int groupId2 = r15.getGroupId();
                boolean z9 = sparseBooleanArray.get(groupId2);
                boolean z10 = (i14 > 0 || z9) && i10 > 0 && (!r10.f14011F || iM15072G > 0);
                boolean z11 = z10;
                if (z10) {
                    View viewMo14896n2 = r10.mo14896n(r15, null, viewGroup);
                    if (r10.f14011F) {
                        int iM15072G2 = ActionMenuView.m15072G(viewMo14896n2, i8, iM15072G, iMakeMeasureSpec, 0);
                        iM15072G -= iM15072G2;
                        if (iM15072G2 == 0) {
                            z11 = false;
                        }
                    } else {
                        viewMo14896n2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z12 = z11;
                    int measuredWidth2 = viewMo14896n2.getMeasuredWidth();
                    i10 -= measuredWidth2;
                    if (i17 == 0) {
                        i17 = measuredWidth2;
                    }
                    z10 = z12 & (!r10.f14011F ? i10 + i17 <= 0 : i10 < 0);
                }
                if (z10 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z9) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i18 = 0; i18 < i16; i18++) {
                        C3338e c3338e2 = (C3338e) arrayListM14933A.get(i18);
                        if (c3338e2.getGroupId() == groupId2) {
                            if (c3338e2.m14987k()) {
                                i14++;
                            }
                            c3338e2.m14996t(false);
                        }
                    }
                }
                if (z10) {
                    i14--;
                }
                r15.m14996t(z10);
                r8 = false;
            } else {
                r8 = r9;
                r15.m14996t(r8);
            }
            i16++;
            r9 = r8 ? 1 : 0;
            size = size;
            view = null;
            r10 = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3334a
    /* JADX INFO: renamed from: h */
    public void mo14890h(C3338e c3338e, InterfaceC3342i.a aVar) {
        aVar.mo14872d(c3338e, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f13480v);
        if (this.f14019N == null) {
            this.f14019N = new b();
        }
        actionMenuItemView.setPopupCallback(this.f14019N);
    }

    @Override // androidx.appcompat.view.menu.AbstractC3334a, androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: i */
    public void mo14891i(Context context, C3337d c3337d) {
        super.mo14891i(context, c3337d);
        Resources resources = context.getResources();
        C6587a c6587aM32098a = C6587a.m32098a(context);
        if (!this.f14006A) {
            this.f14025z = c6587aM32098a.m32101d();
        }
        if (!this.f14012G) {
            this.f14007B = c6587aM32098a.m32099b();
        }
        if (!this.f14010E) {
            this.f14009D = c6587aM32098a.m32100c();
        }
        int measuredWidth = this.f14007B;
        if (this.f14025z) {
            if (this.f14022w == null) {
                d dVar = new d(this.f13472n);
                this.f14022w = dVar;
                if (this.f14024y) {
                    dVar.setImageDrawable(this.f14023x);
                    this.f14023x = null;
                    this.f14024y = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f14022w.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f14022w.getMeasuredWidth();
        } else {
            this.f14022w = null;
        }
        this.f14008C = measuredWidth;
        this.f14014I = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.AbstractC3334a, androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: k */
    public boolean mo14893k(SubMenuC3344k subMenuC3344k) {
        boolean z8 = false;
        if (!subMenuC3344k.hasVisibleItems()) {
            return false;
        }
        SubMenuC3344k subMenuC3344k2 = subMenuC3344k;
        while (subMenuC3344k2.m15025X() != this.f13474p) {
            subMenuC3344k2 = (SubMenuC3344k) subMenuC3344k2.m15025X();
        }
        View viewM15371x = m15371x(subMenuC3344k2.getItem());
        if (viewM15371x == null) {
            return false;
        }
        this.f14021P = subMenuC3344k.getItem().getItemId();
        int size = subMenuC3344k.size();
        for (int i8 = 0; i8 < size; i8++) {
            MenuItem item = subMenuC3344k.getItem(i8);
            if (item.isVisible() && item.getIcon() != null) {
                z8 = true;
                break;
            }
        }
        a aVar = new a(this.f13473o, subMenuC3344k, viewM15371x);
        this.f14017L = aVar;
        aVar.m15015g(z8);
        this.f14017L.m15019k();
        super.mo14893k(subMenuC3344k);
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3334a
    /* JADX INFO: renamed from: l */
    public boolean mo14894l(ViewGroup viewGroup, int i8) {
        if (viewGroup.getChildAt(i8) == this.f14022w) {
            return false;
        }
        return super.mo14894l(viewGroup, i8);
    }

    @Override // androidx.appcompat.view.menu.AbstractC3334a
    /* JADX INFO: renamed from: n */
    public View mo14896n(C3338e c3338e, View view, ViewGroup viewGroup) {
        View actionView = c3338e.getActionView();
        if (actionView == null || c3338e.m14985i()) {
            actionView = super.mo14896n(c3338e, view, viewGroup);
        }
        actionView.setVisibility(c3338e.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3334a
    /* JADX INFO: renamed from: o */
    public boolean mo14897o(int i8, C3338e c3338e) {
        return c3338e.m14987k();
    }

    /* JADX INFO: renamed from: w */
    public boolean m15380w() {
        return m15382z() | m15372A();
    }

    /* JADX INFO: renamed from: y */
    public Drawable m15381y() {
        d dVar = this.f14022w;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f14024y) {
            return this.f14023x;
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    public boolean m15382z() {
        Object obj;
        c cVar = this.f14018M;
        if (cVar != null && (obj = this.f13480v) != null) {
            ((View) obj).removeCallbacks(cVar);
            this.f14018M = null;
            return true;
        }
        e eVar = this.f14016K;
        if (eVar == null) {
            return false;
        }
        eVar.m15010b();
        return true;
    }
}
