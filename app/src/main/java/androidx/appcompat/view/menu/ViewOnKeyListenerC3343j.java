package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.C3373Q;
import p297g.AbstractC6154c;
import p297g.AbstractC6157f;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class ViewOnKeyListenerC3343j extends AbstractC3339f implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, InterfaceC3341h, View.OnKeyListener {

    /* JADX INFO: renamed from: I */
    private static final int f13595I = AbstractC6157f.f27484j;

    /* JADX INFO: renamed from: A */
    View f13596A;

    /* JADX INFO: renamed from: B */
    private InterfaceC3341h.a f13597B;

    /* JADX INFO: renamed from: C */
    ViewTreeObserver f13598C;

    /* JADX INFO: renamed from: D */
    private boolean f13599D;

    /* JADX INFO: renamed from: E */
    private boolean f13600E;

    /* JADX INFO: renamed from: F */
    private int f13601F;

    /* JADX INFO: renamed from: H */
    private boolean f13603H;

    /* JADX INFO: renamed from: o */
    private final Context f13604o;

    /* JADX INFO: renamed from: p */
    private final C3337d f13605p;

    /* JADX INFO: renamed from: q */
    private final C3336c f13606q;

    /* JADX INFO: renamed from: r */
    private final boolean f13607r;

    /* JADX INFO: renamed from: s */
    private final int f13608s;

    /* JADX INFO: renamed from: t */
    private final int f13609t;

    /* JADX INFO: renamed from: u */
    private final int f13610u;

    /* JADX INFO: renamed from: v */
    final C3373Q f13611v;

    /* JADX INFO: renamed from: y */
    private PopupWindow.OnDismissListener f13614y;

    /* JADX INFO: renamed from: z */
    private View f13615z;

    /* JADX INFO: renamed from: w */
    final ViewTreeObserver.OnGlobalLayoutListener f13612w = new a();

    /* JADX INFO: renamed from: x */
    private final View.OnAttachStateChangeListener f13613x = new b();

    /* JADX INFO: renamed from: G */
    private int f13602G = 0;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!ViewOnKeyListenerC3343j.this.mo14906e() || ViewOnKeyListenerC3343j.this.f13611v.m15201n()) {
                return;
            }
            View view = ViewOnKeyListenerC3343j.this.f13596A;
            if (view == null || !view.isShown()) {
                ViewOnKeyListenerC3343j.this.dismiss();
            } else {
                ViewOnKeyListenerC3343j.this.f13611v.mo14907h();
            }
        }
    }

    public ViewOnKeyListenerC3343j(Context context, C3337d c3337d, View view, int i8, int i9, boolean z8) {
        this.f13604o = context;
        this.f13605p = c3337d;
        this.f13607r = z8;
        this.f13606q = new C3336c(c3337d, LayoutInflater.from(context), z8, f13595I);
        this.f13609t = i8;
        this.f13610u = i9;
        Resources resources = context.getResources();
        this.f13608s = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(AbstractC6154c.f27404b));
        this.f13615z = view;
        this.f13611v = new C3373Q(context, null, i8, i9);
        c3337d.m14954b(this, context);
    }

    /* JADX INFO: renamed from: z */
    private boolean m15024z() {
        View view;
        if (mo14906e()) {
            return true;
        }
        if (this.f13599D || (view = this.f13615z) == null) {
            return false;
        }
        this.f13596A = view;
        this.f13611v.m15211y(this);
        this.f13611v.m15212z(this);
        this.f13611v.m15210x(true);
        View view2 = this.f13596A;
        boolean z8 = this.f13598C == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f13598C = viewTreeObserver;
        if (z8) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f13612w);
        }
        view2.addOnAttachStateChangeListener(this.f13613x);
        this.f13611v.m15203q(view2);
        this.f13611v.m15206t(this.f13602G);
        if (!this.f13600E) {
            this.f13601F = AbstractC3339f.m15003o(this.f13606q, null, this.f13604o, this.f13608s);
            this.f13600E = true;
        }
        this.f13611v.m15205s(this.f13601F);
        this.f13611v.m15209w(2);
        this.f13611v.m15207u(m15006n());
        this.f13611v.mo14907h();
        ListView listViewMo14908j = this.f13611v.mo14908j();
        listViewMo14908j.setOnKeyListener(this);
        if (this.f13603H && this.f13605p.m14969u() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f13604o).inflate(AbstractC6157f.f27483i, (ViewGroup) listViewMo14908j, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f13605p.m14969u());
            }
            frameLayout.setEnabled(false);
            listViewMo14908j.addHeaderView(frameLayout, null, false);
        }
        this.f13611v.m15202p(this.f13606q);
        this.f13611v.mo14907h();
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: a */
    public void mo14884a(C3337d c3337d, boolean z8) {
        if (c3337d != this.f13605p) {
            return;
        }
        dismiss();
        InterfaceC3341h.a aVar = this.f13597B;
        if (aVar != null) {
            aVar.mo15022a(c3337d, z8);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: b */
    public void mo14885b(boolean z8) {
        this.f13600E = false;
        C3336c c3336c = this.f13606q;
        if (c3336c != null) {
            c3336c.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: c */
    public boolean mo14905c() {
        return false;
    }

    @Override // p362n.InterfaceC6685b
    public void dismiss() {
        if (mo14906e()) {
            this.f13611v.dismiss();
        }
    }

    @Override // p362n.InterfaceC6685b
    /* JADX INFO: renamed from: e */
    public boolean mo14906e() {
        return !this.f13599D && this.f13611v.mo14906e();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: g */
    public void mo14889g(InterfaceC3341h.a aVar) {
        this.f13597B = aVar;
    }

    @Override // p362n.InterfaceC6685b
    /* JADX INFO: renamed from: h */
    public void mo14907h() {
        if (!m15024z()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // p362n.InterfaceC6685b
    /* JADX INFO: renamed from: j */
    public ListView mo14908j() {
        return this.f13611v.mo14908j();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: k */
    public boolean mo14893k(SubMenuC3344k subMenuC3344k) {
        if (subMenuC3344k.hasVisibleItems()) {
            C3340g c3340g = new C3340g(this.f13604o, subMenuC3344k, this.f13596A, this.f13607r, this.f13609t, this.f13610u);
            c3340g.m15018j(this.f13597B);
            c3340g.m15015g(AbstractC3339f.m15004x(subMenuC3344k));
            c3340g.m15017i(this.f13614y);
            this.f13614y = null;
            this.f13605p.m14956d(false);
            int iM15198i = this.f13611v.m15198i();
            int iM15199l = this.f13611v.m15199l();
            if ((Gravity.getAbsoluteGravity(this.f13602G, this.f13615z.getLayoutDirection()) & 7) == 5) {
                iM15198i += this.f13615z.getWidth();
            }
            if (c3340g.m15021n(iM15198i, iM15199l)) {
                InterfaceC3341h.a aVar = this.f13597B;
                if (aVar == null) {
                    return true;
                }
                aVar.mo15023b(subMenuC3344k);
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f13599D = true;
        this.f13605p.close();
        ViewTreeObserver viewTreeObserver = this.f13598C;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f13598C = this.f13596A.getViewTreeObserver();
            }
            this.f13598C.removeGlobalOnLayoutListener(this.f13612w);
            this.f13598C = null;
        }
        this.f13596A.removeOnAttachStateChangeListener(this.f13613x);
        PopupWindow.OnDismissListener onDismissListener = this.f13614y;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i8, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i8 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3339f
    /* JADX INFO: renamed from: p */
    public void mo14911p(View view) {
        this.f13615z = view;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3339f
    /* JADX INFO: renamed from: r */
    public void mo14912r(boolean z8) {
        this.f13606q.m14924d(z8);
    }

    @Override // androidx.appcompat.view.menu.AbstractC3339f
    /* JADX INFO: renamed from: s */
    public void mo14913s(int i8) {
        this.f13602G = i8;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3339f
    /* JADX INFO: renamed from: t */
    public void mo14914t(int i8) {
        this.f13611v.m15208v(i8);
    }

    @Override // androidx.appcompat.view.menu.AbstractC3339f
    /* JADX INFO: renamed from: u */
    public void mo14915u(PopupWindow.OnDismissListener onDismissListener) {
        this.f13614y = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3339f
    /* JADX INFO: renamed from: v */
    public void mo14916v(boolean z8) {
        this.f13603H = z8;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3339f
    /* JADX INFO: renamed from: w */
    public void mo14917w(int i8) {
        this.f13611v.m15193C(i8);
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = ViewOnKeyListenerC3343j.this.f13598C;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    ViewOnKeyListenerC3343j.this.f13598C = view.getViewTreeObserver();
                }
                ViewOnKeyListenerC3343j viewOnKeyListenerC3343j = ViewOnKeyListenerC3343j.this;
                viewOnKeyListenerC3343j.f13598C.removeGlobalOnLayoutListener(viewOnKeyListenerC3343j.f13612w);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC3339f
    /* JADX INFO: renamed from: l */
    public void mo14909l(C3337d c3337d) {
    }
}
