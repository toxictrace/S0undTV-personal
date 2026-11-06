package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import p135P.AbstractC1883a0;
import p297g.AbstractC6152a;
import p297g.AbstractC6155d;
import p297g.AbstractC6158g;
import p297g.AbstractC6160i;
import p317i.AbstractC6285a;
import p362n.C6684a;

/* JADX INFO: renamed from: androidx.appcompat.widget.c0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3400c0 implements InterfaceC3361E {

    /* JADX INFO: renamed from: a */
    Toolbar f14035a;

    /* JADX INFO: renamed from: b */
    private int f14036b;

    /* JADX INFO: renamed from: c */
    private View f14037c;

    /* JADX INFO: renamed from: d */
    private Drawable f14038d;

    /* JADX INFO: renamed from: e */
    private Drawable f14039e;

    /* JADX INFO: renamed from: f */
    private Drawable f14040f;

    /* JADX INFO: renamed from: g */
    private boolean f14041g;

    /* JADX INFO: renamed from: h */
    CharSequence f14042h;

    /* JADX INFO: renamed from: i */
    private CharSequence f14043i;

    /* JADX INFO: renamed from: j */
    private CharSequence f14044j;

    /* JADX INFO: renamed from: k */
    Window.Callback f14045k;

    /* JADX INFO: renamed from: l */
    boolean f14046l;

    /* JADX INFO: renamed from: m */
    private int f14047m;

    /* JADX INFO: renamed from: n */
    private int f14048n;

    /* JADX INFO: renamed from: o */
    private Drawable f14049o;

    /* JADX INFO: renamed from: androidx.appcompat.widget.c0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: n */
        final C6684a f14050n;

        a() {
            this.f14050n = new C6684a(C3400c0.this.f14035a.getContext(), 0, R.id.home, 0, 0, C3400c0.this.f14042h);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C3400c0 c3400c0 = C3400c0.this;
            Window.Callback callback = c3400c0.f14045k;
            if (callback == null || !c3400c0.f14046l) {
                return;
            }
            callback.onMenuItemSelected(0, this.f14050n);
        }
    }

    public C3400c0(Toolbar toolbar, boolean z8) {
        this(toolbar, z8, AbstractC6158g.f27486a, AbstractC6155d.f27444n);
    }

    /* JADX INFO: renamed from: d */
    private int m15383d() {
        if (this.f14035a.getNavigationIcon() == null) {
            return 11;
        }
        this.f14049o = this.f14035a.getNavigationIcon();
        return 15;
    }

    /* JADX INFO: renamed from: o */
    private void m15384o(CharSequence charSequence) {
        this.f14042h = charSequence;
        if ((this.f14036b & 8) != 0) {
            this.f14035a.setTitle(charSequence);
            if (this.f14041g) {
                AbstractC1883a0.m8995f0(this.f14035a.getRootView(), charSequence);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    private void m15385p() {
        if ((this.f14036b & 4) != 0) {
            if (TextUtils.isEmpty(this.f14044j)) {
                this.f14035a.setNavigationContentDescription(this.f14048n);
            } else {
                this.f14035a.setNavigationContentDescription(this.f14044j);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private void m15386q() {
        if ((this.f14036b & 4) == 0) {
            this.f14035a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f14035a;
        Drawable drawable = this.f14040f;
        if (drawable == null) {
            drawable = this.f14049o;
        }
        toolbar.setNavigationIcon(drawable);
    }

    /* JADX INFO: renamed from: r */
    private void m15387r() {
        Drawable drawable;
        int i8 = this.f14036b;
        if ((i8 & 2) == 0) {
            drawable = null;
        } else if ((i8 & 1) == 0 || (drawable = this.f14039e) == null) {
            drawable = this.f14038d;
        }
        this.f14035a.setLogo(drawable);
    }

    @Override // androidx.appcompat.widget.InterfaceC3361E
    /* JADX INFO: renamed from: a */
    public void mo15125a(CharSequence charSequence) {
        if (this.f14041g) {
            return;
        }
        m15384o(charSequence);
    }

    @Override // androidx.appcompat.widget.InterfaceC3361E
    /* JADX INFO: renamed from: b */
    public void mo15126b(int i8) {
        m15392i(i8 != 0 ? AbstractC6285a.m31210b(m15388e(), i8) : null);
    }

    @Override // androidx.appcompat.widget.InterfaceC3361E
    /* JADX INFO: renamed from: c */
    public void mo15127c(Window.Callback callback) {
        this.f14045k = callback;
    }

    /* JADX INFO: renamed from: e */
    public Context m15388e() {
        return this.f14035a.getContext();
    }

    /* JADX INFO: renamed from: f */
    public void m15389f(View view) {
        View view2 = this.f14037c;
        if (view2 != null && (this.f14036b & 16) != 0) {
            this.f14035a.removeView(view2);
        }
        this.f14037c = view;
        if (view == null || (this.f14036b & 16) == 0) {
            return;
        }
        this.f14035a.addView(view);
    }

    /* JADX INFO: renamed from: g */
    public void m15390g(int i8) {
        if (i8 == this.f14048n) {
            return;
        }
        this.f14048n = i8;
        if (TextUtils.isEmpty(this.f14035a.getNavigationContentDescription())) {
            m15393j(this.f14048n);
        }
    }

    @Override // androidx.appcompat.widget.InterfaceC3361E
    public CharSequence getTitle() {
        return this.f14035a.getTitle();
    }

    /* JADX INFO: renamed from: h */
    public void m15391h(int i8) {
        View view;
        int i9 = this.f14036b ^ i8;
        this.f14036b = i8;
        if (i9 != 0) {
            if ((i9 & 4) != 0) {
                if ((i8 & 4) != 0) {
                    m15385p();
                }
                m15386q();
            }
            if ((i9 & 3) != 0) {
                m15387r();
            }
            if ((i9 & 8) != 0) {
                if ((i8 & 8) != 0) {
                    this.f14035a.setTitle(this.f14042h);
                    this.f14035a.setSubtitle(this.f14043i);
                } else {
                    this.f14035a.setTitle((CharSequence) null);
                    this.f14035a.setSubtitle((CharSequence) null);
                }
            }
            if ((i9 & 16) == 0 || (view = this.f14037c) == null) {
                return;
            }
            if ((i8 & 16) != 0) {
                this.f14035a.addView(view);
            } else {
                this.f14035a.removeView(view);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void m15392i(Drawable drawable) {
        this.f14039e = drawable;
        m15387r();
    }

    /* JADX INFO: renamed from: j */
    public void m15393j(int i8) {
        m15394k(i8 == 0 ? null : m15388e().getString(i8));
    }

    /* JADX INFO: renamed from: k */
    public void m15394k(CharSequence charSequence) {
        this.f14044j = charSequence;
        m15385p();
    }

    /* JADX INFO: renamed from: l */
    public void m15395l(Drawable drawable) {
        this.f14040f = drawable;
        m15386q();
    }

    /* JADX INFO: renamed from: m */
    public void m15396m(CharSequence charSequence) {
        this.f14043i = charSequence;
        if ((this.f14036b & 8) != 0) {
            this.f14035a.setSubtitle(charSequence);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m15397n(CharSequence charSequence) {
        this.f14041g = true;
        m15384o(charSequence);
    }

    @Override // androidx.appcompat.widget.InterfaceC3361E
    public void setIcon(int i8) {
        setIcon(i8 != 0 ? AbstractC6285a.m31210b(m15388e(), i8) : null);
    }

    public C3400c0(Toolbar toolbar, boolean z8, int i8, int i9) {
        Drawable drawable;
        this.f14047m = 0;
        this.f14048n = 0;
        this.f14035a = toolbar;
        this.f14042h = toolbar.getTitle();
        this.f14043i = toolbar.getSubtitle();
        this.f14041g = this.f14042h != null;
        this.f14040f = toolbar.getNavigationIcon();
        C3393Y c3393yM15340u = C3393Y.m15340u(toolbar.getContext(), null, AbstractC6160i.f27605a, AbstractC6152a.f27376c, 0);
        this.f14049o = c3393yM15340u.m15347g(AbstractC6160i.f27641j);
        if (z8) {
            CharSequence charSequenceM15356p = c3393yM15340u.m15356p(AbstractC6160i.f27665p);
            if (!TextUtils.isEmpty(charSequenceM15356p)) {
                m15397n(charSequenceM15356p);
            }
            CharSequence charSequenceM15356p2 = c3393yM15340u.m15356p(AbstractC6160i.f27657n);
            if (!TextUtils.isEmpty(charSequenceM15356p2)) {
                m15396m(charSequenceM15356p2);
            }
            Drawable drawableM15347g = c3393yM15340u.m15347g(AbstractC6160i.f27649l);
            if (drawableM15347g != null) {
                m15392i(drawableM15347g);
            }
            Drawable drawableM15347g2 = c3393yM15340u.m15347g(AbstractC6160i.f27645k);
            if (drawableM15347g2 != null) {
                setIcon(drawableM15347g2);
            }
            if (this.f14040f == null && (drawable = this.f14049o) != null) {
                m15395l(drawable);
            }
            m15391h(c3393yM15340u.m15351k(AbstractC6160i.f27633h, 0));
            int iM15354n = c3393yM15340u.m15354n(AbstractC6160i.f27629g, 0);
            if (iM15354n != 0) {
                m15389f(LayoutInflater.from(this.f14035a.getContext()).inflate(iM15354n, (ViewGroup) this.f14035a, false));
                m15391h(this.f14036b | 16);
            }
            int iM15353m = c3393yM15340u.m15353m(AbstractC6160i.f27637i, 0);
            if (iM15353m > 0) {
                ViewGroup.LayoutParams layoutParams = this.f14035a.getLayoutParams();
                layoutParams.height = iM15353m;
                this.f14035a.setLayoutParams(layoutParams);
            }
            int iM15345e = c3393yM15340u.m15345e(AbstractC6160i.f27625f, -1);
            int iM15345e2 = c3393yM15340u.m15345e(AbstractC6160i.f27621e, -1);
            if (iM15345e >= 0 || iM15345e2 >= 0) {
                this.f14035a.m15300H(Math.max(iM15345e, 0), Math.max(iM15345e2, 0));
            }
            int iM15354n2 = c3393yM15340u.m15354n(AbstractC6160i.f27669q, 0);
            if (iM15354n2 != 0) {
                Toolbar toolbar2 = this.f14035a;
                toolbar2.m15302J(toolbar2.getContext(), iM15354n2);
            }
            int iM15354n3 = c3393yM15340u.m15354n(AbstractC6160i.f27661o, 0);
            if (iM15354n3 != 0) {
                Toolbar toolbar3 = this.f14035a;
                toolbar3.m15301I(toolbar3.getContext(), iM15354n3);
            }
            int iM15354n4 = c3393yM15340u.m15354n(AbstractC6160i.f27653m, 0);
            if (iM15354n4 != 0) {
                this.f14035a.setPopupTheme(iM15354n4);
            }
        } else {
            this.f14036b = m15383d();
        }
        c3393yM15340u.m15360w();
        m15390g(i8);
        this.f14044j = this.f14035a.getNavigationContentDescription();
        this.f14035a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.InterfaceC3361E
    public void setIcon(Drawable drawable) {
        this.f14038d = drawable;
        m15387r();
    }
}
