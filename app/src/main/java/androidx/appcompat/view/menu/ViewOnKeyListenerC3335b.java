package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.C3373Q;
import androidx.appcompat.widget.InterfaceC3372P;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p135P.AbstractC1928v;
import p297g.AbstractC6154c;
import p297g.AbstractC6157f;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class ViewOnKeyListenerC3335b extends AbstractC3339f implements InterfaceC3341h, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: O */
    private static final int f13481O = AbstractC6157f.f27479e;

    /* JADX INFO: renamed from: B */
    private View f13483B;

    /* JADX INFO: renamed from: C */
    View f13484C;

    /* JADX INFO: renamed from: E */
    private boolean f13486E;

    /* JADX INFO: renamed from: F */
    private boolean f13487F;

    /* JADX INFO: renamed from: G */
    private int f13488G;

    /* JADX INFO: renamed from: H */
    private int f13489H;

    /* JADX INFO: renamed from: J */
    private boolean f13491J;

    /* JADX INFO: renamed from: K */
    private InterfaceC3341h.a f13492K;

    /* JADX INFO: renamed from: L */
    ViewTreeObserver f13493L;

    /* JADX INFO: renamed from: M */
    private PopupWindow.OnDismissListener f13494M;

    /* JADX INFO: renamed from: N */
    boolean f13495N;

    /* JADX INFO: renamed from: o */
    private final Context f13496o;

    /* JADX INFO: renamed from: p */
    private final int f13497p;

    /* JADX INFO: renamed from: q */
    private final int f13498q;

    /* JADX INFO: renamed from: r */
    private final int f13499r;

    /* JADX INFO: renamed from: s */
    private final boolean f13500s;

    /* JADX INFO: renamed from: t */
    final Handler f13501t;

    /* JADX INFO: renamed from: u */
    private final List f13502u = new ArrayList();

    /* JADX INFO: renamed from: v */
    final List f13503v = new ArrayList();

    /* JADX INFO: renamed from: w */
    final ViewTreeObserver.OnGlobalLayoutListener f13504w = new a();

    /* JADX INFO: renamed from: x */
    private final View.OnAttachStateChangeListener f13505x = new b();

    /* JADX INFO: renamed from: y */
    private final InterfaceC3372P f13506y = new c();

    /* JADX INFO: renamed from: z */
    private int f13507z = 0;

    /* JADX INFO: renamed from: A */
    private int f13482A = 0;

    /* JADX INFO: renamed from: I */
    private boolean f13490I = false;

    /* JADX INFO: renamed from: D */
    private int f13485D = m14901D();

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!ViewOnKeyListenerC3335b.this.mo14906e() || ViewOnKeyListenerC3335b.this.f13503v.size() <= 0 || ((d) ViewOnKeyListenerC3335b.this.f13503v.get(0)).f13515a.m15201n()) {
                return;
            }
            View view = ViewOnKeyListenerC3335b.this.f13484C;
            if (view == null || !view.isShown()) {
                ViewOnKeyListenerC3335b.this.dismiss();
                return;
            }
            Iterator it = ViewOnKeyListenerC3335b.this.f13503v.iterator();
            while (it.hasNext()) {
                ((d) it.next()).f13515a.mo14907h();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements InterfaceC3372P {

        /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a implements Runnable {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ d f13511n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ MenuItem f13512o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ C3337d f13513p;

            a(d dVar, MenuItem menuItem, C3337d c3337d) {
                this.f13511n = dVar;
                this.f13512o = menuItem;
                this.f13513p = c3337d;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f13511n;
                if (dVar != null) {
                    ViewOnKeyListenerC3335b.this.f13495N = true;
                    dVar.f13516b.m14956d(false);
                    ViewOnKeyListenerC3335b.this.f13495N = false;
                }
                if (this.f13512o.isEnabled() && this.f13512o.hasSubMenu()) {
                    this.f13513p.m14941I(this.f13512o, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.InterfaceC3372P
        /* JADX INFO: renamed from: a */
        public void mo14918a(C3337d c3337d, MenuItem menuItem) {
            ViewOnKeyListenerC3335b.this.f13501t.removeCallbacksAndMessages(null);
            int size = ViewOnKeyListenerC3335b.this.f13503v.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size) {
                    i8 = -1;
                    break;
                } else if (c3337d == ((d) ViewOnKeyListenerC3335b.this.f13503v.get(i8)).f13516b) {
                    break;
                } else {
                    i8++;
                }
            }
            if (i8 == -1) {
                return;
            }
            int i9 = i8 + 1;
            ViewOnKeyListenerC3335b.this.f13501t.postAtTime(new a(i9 < ViewOnKeyListenerC3335b.this.f13503v.size() ? (d) ViewOnKeyListenerC3335b.this.f13503v.get(i9) : null, menuItem, c3337d), c3337d, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.InterfaceC3372P
        /* JADX INFO: renamed from: b */
        public void mo14919b(C3337d c3337d, MenuItem menuItem) {
            ViewOnKeyListenerC3335b.this.f13501t.removeCallbacksAndMessages(c3337d);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d {

        /* JADX INFO: renamed from: a */
        public final C3373Q f13515a;

        /* JADX INFO: renamed from: b */
        public final C3337d f13516b;

        /* JADX INFO: renamed from: c */
        public final int f13517c;

        public d(C3373Q c3373q, C3337d c3337d, int i8) {
            this.f13515a = c3373q;
            this.f13516b = c3337d;
            this.f13517c = i8;
        }

        /* JADX INFO: renamed from: a */
        public ListView m14920a() {
            return this.f13515a.mo14908j();
        }
    }

    public ViewOnKeyListenerC3335b(Context context, View view, int i8, int i9, boolean z8) {
        this.f13496o = context;
        this.f13483B = view;
        this.f13498q = i8;
        this.f13499r = i9;
        this.f13500s = z8;
        Resources resources = context.getResources();
        this.f13497p = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(AbstractC6154c.f27404b));
        this.f13501t = new Handler();
    }

    /* JADX INFO: renamed from: A */
    private int m14898A(C3337d c3337d) {
        int size = this.f13503v.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (c3337d == ((d) this.f13503v.get(i8)).f13516b) {
                return i8;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: B */
    private MenuItem m14899B(C3337d c3337d, C3337d c3337d2) {
        int size = c3337d.size();
        for (int i8 = 0; i8 < size; i8++) {
            MenuItem item = c3337d.getItem(i8);
            if (item.hasSubMenu() && c3337d2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    private View m14900C(d dVar, C3337d c3337d) {
        C3336c c3336c;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemM14899B = m14899B(dVar.f13516b, c3337d);
        if (menuItemM14899B == null) {
            return null;
        }
        ListView listViewM14920a = dVar.m14920a();
        ListAdapter adapter = listViewM14920a.getAdapter();
        int i8 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            c3336c = (C3336c) headerViewListAdapter.getWrappedAdapter();
        } else {
            c3336c = (C3336c) adapter;
            headersCount = 0;
        }
        int count = c3336c.getCount();
        while (true) {
            if (i8 >= count) {
                i8 = -1;
                break;
            }
            if (menuItemM14899B == c3336c.getItem(i8)) {
                break;
            }
            i8++;
        }
        if (i8 != -1 && (firstVisiblePosition = (i8 + headersCount) - listViewM14920a.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewM14920a.getChildCount()) {
            return listViewM14920a.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    private int m14901D() {
        return this.f13483B.getLayoutDirection() == 1 ? 0 : 1;
    }

    /* JADX INFO: renamed from: E */
    private int m14902E(int i8) {
        List list = this.f13503v;
        ListView listViewM14920a = ((d) list.get(list.size() - 1)).m14920a();
        int[] iArr = new int[2];
        listViewM14920a.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f13484C.getWindowVisibleDisplayFrame(rect);
        if (this.f13485D == 1) {
            return (iArr[0] + listViewM14920a.getWidth()) + i8 > rect.right ? 0 : 1;
        }
        return iArr[0] - i8 < 0 ? 1 : 0;
    }

    /* JADX INFO: renamed from: F */
    private void m14903F(C3337d c3337d) {
        d dVar;
        View viewM14900C;
        int i8;
        int i9;
        int i10;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f13496o);
        C3336c c3336c = new C3336c(c3337d, layoutInflaterFrom, this.f13500s, f13481O);
        if (!mo14906e() && this.f13490I) {
            c3336c.m14924d(true);
        } else if (mo14906e()) {
            c3336c.m14924d(AbstractC3339f.m15004x(c3337d));
        }
        int iM15003o = AbstractC3339f.m15003o(c3336c, null, this.f13496o, this.f13497p);
        C3373Q c3373qM14904z = m14904z();
        c3373qM14904z.m15202p(c3336c);
        c3373qM14904z.m15205s(iM15003o);
        c3373qM14904z.m15206t(this.f13482A);
        if (this.f13503v.size() > 0) {
            List list = this.f13503v;
            dVar = (d) list.get(list.size() - 1);
            viewM14900C = m14900C(dVar, c3337d);
        } else {
            dVar = null;
            viewM14900C = null;
        }
        if (viewM14900C != null) {
            c3373qM14904z.m15219H(false);
            c3373qM14904z.m15216E(null);
            int iM14902E = m14902E(iM15003o);
            boolean z8 = iM14902E == 1;
            this.f13485D = iM14902E;
            if (Build.VERSION.SDK_INT >= 26) {
                c3373qM14904z.m15203q(viewM14900C);
                i9 = 0;
                i8 = 0;
            } else {
                int[] iArr = new int[2];
                this.f13483B.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewM14900C.getLocationOnScreen(iArr2);
                if ((this.f13482A & 7) == 5) {
                    iArr[0] = iArr[0] + this.f13483B.getWidth();
                    iArr2[0] = iArr2[0] + viewM14900C.getWidth();
                }
                i8 = iArr2[0] - iArr[0];
                i9 = iArr2[1] - iArr[1];
            }
            if ((this.f13482A & 5) == 5) {
                if (z8) {
                    i10 = i8 + iM15003o;
                } else {
                    iM15003o = viewM14900C.getWidth();
                    i10 = i8 - iM15003o;
                }
            } else if (z8) {
                iM15003o = viewM14900C.getWidth();
                i10 = i8 + iM15003o;
            } else {
                i10 = i8 - iM15003o;
            }
            c3373qM14904z.m15208v(i10);
            c3373qM14904z.m15192A(true);
            c3373qM14904z.m15193C(i9);
        } else {
            if (this.f13486E) {
                c3373qM14904z.m15208v(this.f13488G);
            }
            if (this.f13487F) {
                c3373qM14904z.m15193C(this.f13489H);
            }
            c3373qM14904z.m15207u(m15006n());
        }
        this.f13503v.add(new d(c3373qM14904z, c3337d, this.f13485D));
        c3373qM14904z.mo14907h();
        ListView listViewMo14908j = c3373qM14904z.mo14908j();
        listViewMo14908j.setOnKeyListener(this);
        if (dVar == null && this.f13491J && c3337d.m14969u() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(AbstractC6157f.f27483i, (ViewGroup) listViewMo14908j, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(c3337d.m14969u());
            listViewMo14908j.addHeaderView(frameLayout, null, false);
            c3373qM14904z.mo14907h();
        }
    }

    /* JADX INFO: renamed from: z */
    private C3373Q m14904z() {
        C3373Q c3373q = new C3373Q(this.f13496o, null, this.f13498q, this.f13499r);
        c3373q.m15218G(this.f13506y);
        c3373q.m15212z(this);
        c3373q.m15211y(this);
        c3373q.m15203q(this.f13483B);
        c3373q.m15206t(this.f13482A);
        c3373q.m15210x(true);
        c3373q.m15209w(2);
        return c3373q;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: a */
    public void mo14884a(C3337d c3337d, boolean z8) {
        int iM14898A = m14898A(c3337d);
        if (iM14898A < 0) {
            return;
        }
        int i8 = iM14898A + 1;
        if (i8 < this.f13503v.size()) {
            ((d) this.f13503v.get(i8)).f13516b.m14956d(false);
        }
        d dVar = (d) this.f13503v.remove(iM14898A);
        dVar.f13516b.m14943L(this);
        if (this.f13495N) {
            dVar.f13515a.m15217F(null);
            dVar.f13515a.m15204r(0);
        }
        dVar.f13515a.dismiss();
        int size = this.f13503v.size();
        if (size > 0) {
            this.f13485D = ((d) this.f13503v.get(size - 1)).f13517c;
        } else {
            this.f13485D = m14901D();
        }
        if (size != 0) {
            if (z8) {
                ((d) this.f13503v.get(0)).f13516b.m14956d(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC3341h.a aVar = this.f13492K;
        if (aVar != null) {
            aVar.mo15022a(c3337d, true);
        }
        ViewTreeObserver viewTreeObserver = this.f13493L;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f13493L.removeGlobalOnLayoutListener(this.f13504w);
            }
            this.f13493L = null;
        }
        this.f13484C.removeOnAttachStateChangeListener(this.f13505x);
        this.f13494M.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: b */
    public void mo14885b(boolean z8) {
        Iterator it = this.f13503v.iterator();
        while (it.hasNext()) {
            AbstractC3339f.m15005y(((d) it.next()).m14920a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: c */
    public boolean mo14905c() {
        return false;
    }

    @Override // p362n.InterfaceC6685b
    public void dismiss() {
        int size = this.f13503v.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f13503v.toArray(new d[size]);
            for (int i8 = size - 1; i8 >= 0; i8--) {
                d dVar = dVarArr[i8];
                if (dVar.f13515a.mo14906e()) {
                    dVar.f13515a.dismiss();
                }
            }
        }
    }

    @Override // p362n.InterfaceC6685b
    /* JADX INFO: renamed from: e */
    public boolean mo14906e() {
        return this.f13503v.size() > 0 && ((d) this.f13503v.get(0)).f13515a.mo14906e();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: g */
    public void mo14889g(InterfaceC3341h.a aVar) {
        this.f13492K = aVar;
    }

    @Override // p362n.InterfaceC6685b
    /* JADX INFO: renamed from: h */
    public void mo14907h() {
        if (mo14906e()) {
            return;
        }
        Iterator it = this.f13502u.iterator();
        while (it.hasNext()) {
            m14903F((C3337d) it.next());
        }
        this.f13502u.clear();
        View view = this.f13483B;
        this.f13484C = view;
        if (view != null) {
            boolean z8 = this.f13493L == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f13493L = viewTreeObserver;
            if (z8) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f13504w);
            }
            this.f13484C.addOnAttachStateChangeListener(this.f13505x);
        }
    }

    @Override // p362n.InterfaceC6685b
    /* JADX INFO: renamed from: j */
    public ListView mo14908j() {
        if (this.f13503v.isEmpty()) {
            return null;
        }
        List list = this.f13503v;
        return ((d) list.get(list.size() - 1)).m14920a();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3341h
    /* JADX INFO: renamed from: k */
    public boolean mo14893k(SubMenuC3344k subMenuC3344k) {
        for (d dVar : this.f13503v) {
            if (subMenuC3344k == dVar.f13516b) {
                dVar.m14920a().requestFocus();
                return true;
            }
        }
        if (!subMenuC3344k.hasVisibleItems()) {
            return false;
        }
        mo14909l(subMenuC3344k);
        InterfaceC3341h.a aVar = this.f13492K;
        if (aVar != null) {
            aVar.mo15023b(subMenuC3344k);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3339f
    /* JADX INFO: renamed from: l */
    public void mo14909l(C3337d c3337d) {
        c3337d.m14954b(this, this.f13496o);
        if (mo14906e()) {
            m14903F(c3337d);
        } else {
            this.f13502u.add(c3337d);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC3339f
    /* JADX INFO: renamed from: m */
    protected boolean mo14910m() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f13503v.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                dVar = null;
                break;
            }
            dVar = (d) this.f13503v.get(i8);
            if (!dVar.f13515a.mo14906e()) {
                break;
            } else {
                i8++;
            }
        }
        if (dVar != null) {
            dVar.f13516b.m14956d(false);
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
        if (this.f13483B != view) {
            this.f13483B = view;
            this.f13482A = AbstractC1928v.m9242b(this.f13507z, view.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC3339f
    /* JADX INFO: renamed from: r */
    public void mo14912r(boolean z8) {
        this.f13490I = z8;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3339f
    /* JADX INFO: renamed from: s */
    public void mo14913s(int i8) {
        if (this.f13507z != i8) {
            this.f13507z = i8;
            this.f13482A = AbstractC1928v.m9242b(i8, this.f13483B.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC3339f
    /* JADX INFO: renamed from: t */
    public void mo14914t(int i8) {
        this.f13486E = true;
        this.f13488G = i8;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3339f
    /* JADX INFO: renamed from: u */
    public void mo14915u(PopupWindow.OnDismissListener onDismissListener) {
        this.f13494M = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3339f
    /* JADX INFO: renamed from: v */
    public void mo14916v(boolean z8) {
        this.f13491J = z8;
    }

    @Override // androidx.appcompat.view.menu.AbstractC3339f
    /* JADX INFO: renamed from: w */
    public void mo14917w(int i8) {
        this.f13487F = true;
        this.f13489H = i8;
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = ViewOnKeyListenerC3335b.this.f13493L;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    ViewOnKeyListenerC3335b.this.f13493L = view.getViewTreeObserver();
                }
                ViewOnKeyListenerC3335b viewOnKeyListenerC3335b = ViewOnKeyListenerC3335b.this;
                viewOnKeyListenerC3335b.f13493L.removeGlobalOnLayoutListener(viewOnKeyListenerC3335b.f13504w);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
