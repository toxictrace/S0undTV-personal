package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import p135P.AbstractC1928v;
import p297g.AbstractC6154c;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3340g {

    /* JADX INFO: renamed from: a */
    private final Context f13582a;

    /* JADX INFO: renamed from: b */
    private final C3337d f13583b;

    /* JADX INFO: renamed from: c */
    private final boolean f13584c;

    /* JADX INFO: renamed from: d */
    private final int f13585d;

    /* JADX INFO: renamed from: e */
    private final int f13586e;

    /* JADX INFO: renamed from: f */
    private View f13587f;

    /* JADX INFO: renamed from: g */
    private int f13588g;

    /* JADX INFO: renamed from: h */
    private boolean f13589h;

    /* JADX INFO: renamed from: i */
    private InterfaceC3341h.a f13590i;

    /* JADX INFO: renamed from: j */
    private AbstractC3339f f13591j;

    /* JADX INFO: renamed from: k */
    private PopupWindow.OnDismissListener f13592k;

    /* JADX INFO: renamed from: l */
    private final PopupWindow.OnDismissListener f13593l;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements PopupWindow.OnDismissListener {
        a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            C3340g.this.mo15013e();
        }
    }

    public C3340g(Context context, C3337d c3337d, View view, boolean z8, int i8) {
        this(context, c3337d, view, z8, i8, 0);
    }

    /* JADX INFO: renamed from: a */
    private AbstractC3339f m15008a() {
        Display defaultDisplay = ((WindowManager) this.f13582a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        AbstractC3339f viewOnKeyListenerC3335b = Math.min(point.x, point.y) >= this.f13582a.getResources().getDimensionPixelSize(AbstractC6154c.f27403a) ? new ViewOnKeyListenerC3335b(this.f13582a, this.f13587f, this.f13585d, this.f13586e, this.f13584c) : new ViewOnKeyListenerC3343j(this.f13582a, this.f13583b, this.f13587f, this.f13585d, this.f13586e, this.f13584c);
        viewOnKeyListenerC3335b.mo14909l(this.f13583b);
        viewOnKeyListenerC3335b.mo14915u(this.f13593l);
        viewOnKeyListenerC3335b.mo14911p(this.f13587f);
        viewOnKeyListenerC3335b.mo14889g(this.f13590i);
        viewOnKeyListenerC3335b.mo14912r(this.f13589h);
        viewOnKeyListenerC3335b.mo14913s(this.f13588g);
        return viewOnKeyListenerC3335b;
    }

    /* JADX INFO: renamed from: l */
    private void m15009l(int i8, int i9, boolean z8, boolean z9) {
        AbstractC3339f abstractC3339fM15011c = m15011c();
        abstractC3339fM15011c.mo14916v(z9);
        if (z8) {
            if ((AbstractC1928v.m9242b(this.f13588g, this.f13587f.getLayoutDirection()) & 7) == 5) {
                i8 -= this.f13587f.getWidth();
            }
            abstractC3339fM15011c.mo14914t(i8);
            abstractC3339fM15011c.mo14917w(i9);
            int i10 = (int) ((this.f13582a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            abstractC3339fM15011c.m15007q(new Rect(i8 - i10, i9 - i10, i8 + i10, i9 + i10));
        }
        abstractC3339fM15011c.mo14907h();
    }

    /* JADX INFO: renamed from: b */
    public void m15010b() {
        if (m15012d()) {
            this.f13591j.dismiss();
        }
    }

    /* JADX INFO: renamed from: c */
    public AbstractC3339f m15011c() {
        if (this.f13591j == null) {
            this.f13591j = m15008a();
        }
        return this.f13591j;
    }

    /* JADX INFO: renamed from: d */
    public boolean m15012d() {
        AbstractC3339f abstractC3339f = this.f13591j;
        return abstractC3339f != null && abstractC3339f.mo14906e();
    }

    /* JADX INFO: renamed from: e */
    protected void mo15013e() {
        this.f13591j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f13592k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m15014f(View view) {
        this.f13587f = view;
    }

    /* JADX INFO: renamed from: g */
    public void m15015g(boolean z8) {
        this.f13589h = z8;
        AbstractC3339f abstractC3339f = this.f13591j;
        if (abstractC3339f != null) {
            abstractC3339f.mo14912r(z8);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m15016h(int i8) {
        this.f13588g = i8;
    }

    /* JADX INFO: renamed from: i */
    public void m15017i(PopupWindow.OnDismissListener onDismissListener) {
        this.f13592k = onDismissListener;
    }

    /* JADX INFO: renamed from: j */
    public void m15018j(InterfaceC3341h.a aVar) {
        this.f13590i = aVar;
        AbstractC3339f abstractC3339f = this.f13591j;
        if (abstractC3339f != null) {
            abstractC3339f.mo14889g(aVar);
        }
    }

    /* JADX INFO: renamed from: k */
    public void m15019k() {
        if (!m15020m()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    /* JADX INFO: renamed from: m */
    public boolean m15020m() {
        if (m15012d()) {
            return true;
        }
        if (this.f13587f == null) {
            return false;
        }
        m15009l(0, 0, false, false);
        return true;
    }

    /* JADX INFO: renamed from: n */
    public boolean m15021n(int i8, int i9) {
        if (m15012d()) {
            return true;
        }
        if (this.f13587f == null) {
            return false;
        }
        m15009l(i8, i9, true, true);
        return true;
    }

    public C3340g(Context context, C3337d c3337d, View view, boolean z8, int i8, int i9) {
        this.f13588g = 8388611;
        this.f13593l = new a();
        this.f13582a = context;
        this.f13583b = c3337d;
        this.f13587f = view;
        this.f13584c = z8;
        this.f13585d = i8;
        this.f13586e = i9;
    }
}
