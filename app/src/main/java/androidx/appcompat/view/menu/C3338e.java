package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import p063H.AbstractC0746a;
import p072I.InterfaceMenuItemC1012b;
import p135P.AbstractC1885b;
import p297g.AbstractC6158g;
import p317i.AbstractC6285a;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3338e implements InterfaceMenuItemC1012b {

    /* JADX INFO: renamed from: A */
    private View f13551A;

    /* JADX INFO: renamed from: B */
    private MenuItem.OnActionExpandListener f13552B;

    /* JADX INFO: renamed from: D */
    private ContextMenu.ContextMenuInfo f13554D;

    /* JADX INFO: renamed from: a */
    private final int f13555a;

    /* JADX INFO: renamed from: b */
    private final int f13556b;

    /* JADX INFO: renamed from: c */
    private final int f13557c;

    /* JADX INFO: renamed from: d */
    private final int f13558d;

    /* JADX INFO: renamed from: e */
    private CharSequence f13559e;

    /* JADX INFO: renamed from: f */
    private CharSequence f13560f;

    /* JADX INFO: renamed from: g */
    private Intent f13561g;

    /* JADX INFO: renamed from: h */
    private char f13562h;

    /* JADX INFO: renamed from: j */
    private char f13564j;

    /* JADX INFO: renamed from: l */
    private Drawable f13566l;

    /* JADX INFO: renamed from: n */
    C3337d f13568n;

    /* JADX INFO: renamed from: o */
    private SubMenuC3344k f13569o;

    /* JADX INFO: renamed from: p */
    private Runnable f13570p;

    /* JADX INFO: renamed from: q */
    private MenuItem.OnMenuItemClickListener f13571q;

    /* JADX INFO: renamed from: r */
    private CharSequence f13572r;

    /* JADX INFO: renamed from: s */
    private CharSequence f13573s;

    /* JADX INFO: renamed from: z */
    private int f13580z;

    /* JADX INFO: renamed from: i */
    private int f13563i = 4096;

    /* JADX INFO: renamed from: k */
    private int f13565k = 4096;

    /* JADX INFO: renamed from: m */
    private int f13567m = 0;

    /* JADX INFO: renamed from: t */
    private ColorStateList f13574t = null;

    /* JADX INFO: renamed from: u */
    private PorterDuff.Mode f13575u = null;

    /* JADX INFO: renamed from: v */
    private boolean f13576v = false;

    /* JADX INFO: renamed from: w */
    private boolean f13577w = false;

    /* JADX INFO: renamed from: x */
    private boolean f13578x = false;

    /* JADX INFO: renamed from: y */
    private int f13579y = 16;

    /* JADX INFO: renamed from: C */
    private boolean f13553C = false;

    C3338e(C3337d c3337d, int i8, int i9, int i10, int i11, CharSequence charSequence, int i12) {
        this.f13568n = c3337d;
        this.f13555a = i9;
        this.f13556b = i8;
        this.f13557c = i10;
        this.f13558d = i11;
        this.f13559e = charSequence;
        this.f13580z = i12;
    }

    /* JADX INFO: renamed from: b */
    private static void m14976b(StringBuilder sb, int i8, int i9, String str) {
        if ((i8 & i9) == i9) {
            sb.append(str);
        }
    }

    /* JADX INFO: renamed from: c */
    private Drawable m14977c(Drawable drawable) {
        if (drawable != null && this.f13578x && (this.f13576v || this.f13577w)) {
            drawable = AbstractC0746a.m3526r(drawable).mutate();
            if (this.f13576v) {
                AbstractC0746a.m3523o(drawable, this.f13574t);
            }
            if (this.f13577w) {
                AbstractC0746a.m3524p(drawable, this.f13575u);
            }
            this.f13578x = false;
        }
        return drawable;
    }

    /* JADX INFO: renamed from: A */
    public boolean m14978A() {
        return (this.f13580z & 4) == 4;
    }

    /* JADX INFO: renamed from: a */
    public void m14979a() {
        this.f13568n.m14938F(this);
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f13580z & 8) == 0) {
            return false;
        }
        if (this.f13551A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f13552B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f13568n.mo14957e(this);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public int m14980d() {
        return this.f13558d;
    }

    /* JADX INFO: renamed from: e */
    char m14981e() {
        return this.f13568n.mo14936D() ? this.f13564j : this.f13562h;
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        if (!m14985i()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f13552B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f13568n.mo14959j(this);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    String m14982f() {
        char cM14981e = m14981e();
        if (cM14981e == 0) {
            return "";
        }
        Resources resources = this.f13568n.m14967s().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f13568n.m14967s()).hasPermanentMenuKey()) {
            sb.append(resources.getString(AbstractC6158g.f27498m));
        }
        int i8 = this.f13568n.mo14936D() ? this.f13565k : this.f13563i;
        m14976b(sb, i8, 65536, resources.getString(AbstractC6158g.f27494i));
        m14976b(sb, i8, 4096, resources.getString(AbstractC6158g.f27490e));
        m14976b(sb, i8, 2, resources.getString(AbstractC6158g.f27489d));
        m14976b(sb, i8, 1, resources.getString(AbstractC6158g.f27495j));
        m14976b(sb, i8, 4, resources.getString(AbstractC6158g.f27497l));
        m14976b(sb, i8, 8, resources.getString(AbstractC6158g.f27493h));
        if (cM14981e == '\b') {
            sb.append(resources.getString(AbstractC6158g.f27491f));
        } else if (cM14981e == '\n') {
            sb.append(resources.getString(AbstractC6158g.f27492g));
        } else if (cM14981e != ' ') {
            sb.append(cM14981e);
        } else {
            sb.append(resources.getString(AbstractC6158g.f27496k));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: g */
    public AbstractC1885b m14983g() {
        return null;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        View view = this.f13551A;
        if (view != null) {
            return view;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f13565k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f13564j;
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f13572r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f13556b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f13566l;
        if (drawable != null) {
            return m14977c(drawable);
        }
        if (this.f13567m == 0) {
            return null;
        }
        Drawable drawableM31210b = AbstractC6285a.m31210b(this.f13568n.m14967s(), this.f13567m);
        this.f13567m = 0;
        this.f13566l = drawableM31210b;
        return m14977c(drawableM31210b);
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f13574t;
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f13575u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f13561g;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f13555a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f13554D;
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.f13563i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f13562h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f13557c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f13569o;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f13559e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f13560f;
        return charSequence != null ? charSequence : this.f13559e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f13573s;
    }

    /* JADX INFO: renamed from: h */
    CharSequence m14984h(InterfaceC3342i.a aVar) {
        return (aVar == null || !aVar.mo14871c()) ? getTitle() : getTitleCondensed();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f13569o != null;
    }

    /* JADX INFO: renamed from: i */
    public boolean m14985i() {
        return ((this.f13580z & 8) == 0 || this.f13551A == null) ? false : true;
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f13553C;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f13579y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f13579y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f13579y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f13579y & 8) == 0;
    }

    /* JADX INFO: renamed from: j */
    public boolean m14986j() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f13571q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        C3337d c3337d = this.f13568n;
        if (c3337d.mo14958g(c3337d, this)) {
            return true;
        }
        Runnable runnable = this.f13570p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f13561g == null) {
            return false;
        }
        try {
            this.f13568n.m14967s().startActivity(this.f13561g);
            return true;
        } catch (ActivityNotFoundException e9) {
            Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e9);
            return false;
        }
    }

    /* JADX INFO: renamed from: k */
    public boolean m14987k() {
        return (this.f13579y & 32) == 32;
    }

    /* JADX INFO: renamed from: l */
    public boolean m14988l() {
        return (this.f13579y & 4) != 0;
    }

    /* JADX INFO: renamed from: m */
    public boolean m14989m() {
        return (this.f13580z & 1) == 1;
    }

    /* JADX INFO: renamed from: n */
    public boolean m14990n() {
        return (this.f13580z & 2) == 2;
    }

    @Override // android.view.MenuItem
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC1012b setActionView(int i8) {
        Context contextM14967s = this.f13568n.m14967s();
        setActionView(LayoutInflater.from(contextM14967s).inflate(i8, (ViewGroup) new LinearLayout(contextM14967s), false));
        return this;
    }

    @Override // android.view.MenuItem
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC1012b setActionView(View view) {
        int i8;
        this.f13551A = view;
        if (view != null && view.getId() == -1 && (i8 = this.f13555a) > 0) {
            view.setId(i8);
        }
        this.f13568n.m14938F(this);
        return this;
    }

    /* JADX INFO: renamed from: q */
    public void m14993q(boolean z8) {
        this.f13553C = z8;
        this.f13568n.m14940H(false);
    }

    /* JADX INFO: renamed from: r */
    void m14994r(boolean z8) {
        int i8 = this.f13579y;
        int i9 = (z8 ? 2 : 0) | (i8 & (-3));
        this.f13579y = i9;
        if (i8 != i9) {
            this.f13568n.m14940H(false);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m14995s(boolean z8) {
        this.f13579y = (z8 ? 4 : 0) | (this.f13579y & (-5));
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c9) {
        if (this.f13564j == c9) {
            return this;
        }
        this.f13564j = Character.toLowerCase(c9);
        this.f13568n.m14940H(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z8) {
        int i8 = this.f13579y;
        int i9 = (z8 ? 1 : 0) | (i8 & (-2));
        this.f13579y = i9;
        if (i8 != i9) {
            this.f13568n.m14940H(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z8) {
        if ((this.f13579y & 4) != 0) {
            this.f13568n.m14945N(this);
            return this;
        }
        m14994r(z8);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z8) {
        if (z8) {
            this.f13579y |= 16;
        } else {
            this.f13579y &= -17;
        }
        this.f13568n.m14940H(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f13567m = 0;
        this.f13566l = drawable;
        this.f13578x = true;
        this.f13568n.m14940H(false);
        return this;
    }

    @Override // p072I.InterfaceMenuItemC1012b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f13574t = colorStateList;
        this.f13576v = true;
        this.f13578x = true;
        this.f13568n.m14940H(false);
        return this;
    }

    @Override // p072I.InterfaceMenuItemC1012b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f13575u = mode;
        this.f13577w = true;
        this.f13578x = true;
        this.f13568n.m14940H(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f13561g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c9) {
        if (this.f13562h == c9) {
            return this;
        }
        this.f13562h = c9;
        this.f13568n.m14940H(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f13552B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f13571q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c9, char c10) {
        this.f13562h = c9;
        this.f13564j = Character.toLowerCase(c10);
        this.f13568n.m14940H(false);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i8) {
        int i9 = i8 & 3;
        if (i9 != 0 && i9 != 1 && i9 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f13580z = i8;
        this.f13568n.m14938F(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f13559e = charSequence;
        this.f13568n.m14940H(false);
        SubMenuC3344k subMenuC3344k = this.f13569o;
        if (subMenuC3344k != null) {
            subMenuC3344k.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f13560f = charSequence;
        this.f13568n.m14940H(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z8) {
        if (m15000x(z8)) {
            this.f13568n.m14939G(this);
        }
        return this;
    }

    /* JADX INFO: renamed from: t */
    public void m14996t(boolean z8) {
        if (z8) {
            this.f13579y |= 32;
        } else {
            this.f13579y &= -33;
        }
    }

    public String toString() {
        CharSequence charSequence = this.f13559e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    void m14997u(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f13554D = contextMenuInfo;
    }

    @Override // android.view.MenuItem
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC1012b setShowAsActionFlags(int i8) {
        setShowAsAction(i8);
        return this;
    }

    /* JADX INFO: renamed from: w */
    public void m14999w(SubMenuC3344k subMenuC3344k) {
        this.f13569o = subMenuC3344k;
        subMenuC3344k.setHeaderTitle(getTitle());
    }

    /* JADX INFO: renamed from: x */
    boolean m15000x(boolean z8) {
        int i8 = this.f13579y;
        int i9 = (z8 ? 0 : 8) | (i8 & (-9));
        this.f13579y = i9;
        return i8 != i9;
    }

    /* JADX INFO: renamed from: y */
    public boolean m15001y() {
        return this.f13568n.m14971w();
    }

    /* JADX INFO: renamed from: z */
    boolean m15002z() {
        return this.f13568n.mo14937E() && m14981e() != 0;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC1012b setContentDescription(CharSequence charSequence) {
        this.f13572r = charSequence;
        this.f13568n.m14940H(false);
        return this;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC1012b setTooltipText(CharSequence charSequence) {
        this.f13573s = charSequence;
        this.f13568n.m14940H(false);
        return this;
    }

    @Override // p072I.InterfaceMenuItemC1012b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c9, int i8) {
        if (this.f13564j == c9 && this.f13565k == i8) {
            return this;
        }
        this.f13564j = Character.toLowerCase(c9);
        this.f13565k = KeyEvent.normalizeMetaState(i8);
        this.f13568n.m14940H(false);
        return this;
    }

    @Override // p072I.InterfaceMenuItemC1012b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c9, int i8) {
        if (this.f13562h == c9 && this.f13563i == i8) {
            return this;
        }
        this.f13562h = c9;
        this.f13563i = KeyEvent.normalizeMetaState(i8);
        this.f13568n.m14940H(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c9, char c10, int i8, int i9) {
        this.f13562h = c9;
        this.f13563i = KeyEvent.normalizeMetaState(i8);
        this.f13564j = Character.toLowerCase(c10);
        this.f13565k = KeyEvent.normalizeMetaState(i9);
        this.f13568n.m14940H(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i8) {
        this.f13566l = null;
        this.f13567m = i8;
        this.f13578x = true;
        this.f13568n.m14940H(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i8) {
        return setTitle(this.f13568n.m14967s().getString(i8));
    }
}
