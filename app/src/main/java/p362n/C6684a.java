package p362n;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import p027D.AbstractC0274b;
import p063H.AbstractC0746a;
import p072I.InterfaceMenuItemC1012b;

/* JADX INFO: renamed from: n.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6684a implements InterfaceMenuItemC1012b {

    /* JADX INFO: renamed from: a */
    private final int f29359a;

    /* JADX INFO: renamed from: b */
    private final int f29360b;

    /* JADX INFO: renamed from: c */
    private final int f29361c;

    /* JADX INFO: renamed from: d */
    private CharSequence f29362d;

    /* JADX INFO: renamed from: e */
    private CharSequence f29363e;

    /* JADX INFO: renamed from: f */
    private Intent f29364f;

    /* JADX INFO: renamed from: g */
    private char f29365g;

    /* JADX INFO: renamed from: i */
    private char f29367i;

    /* JADX INFO: renamed from: k */
    private Drawable f29369k;

    /* JADX INFO: renamed from: l */
    private Context f29370l;

    /* JADX INFO: renamed from: m */
    private MenuItem.OnMenuItemClickListener f29371m;

    /* JADX INFO: renamed from: n */
    private CharSequence f29372n;

    /* JADX INFO: renamed from: o */
    private CharSequence f29373o;

    /* JADX INFO: renamed from: h */
    private int f29366h = 4096;

    /* JADX INFO: renamed from: j */
    private int f29368j = 4096;

    /* JADX INFO: renamed from: p */
    private ColorStateList f29374p = null;

    /* JADX INFO: renamed from: q */
    private PorterDuff.Mode f29375q = null;

    /* JADX INFO: renamed from: r */
    private boolean f29376r = false;

    /* JADX INFO: renamed from: s */
    private boolean f29377s = false;

    /* JADX INFO: renamed from: t */
    private int f29378t = 16;

    public C6684a(Context context, int i8, int i9, int i10, int i11, CharSequence charSequence) {
        this.f29370l = context;
        this.f29359a = i9;
        this.f29360b = i8;
        this.f29361c = i11;
        this.f29362d = charSequence;
    }

    /* JADX INFO: renamed from: a */
    private void m32189a() {
        Drawable drawable = this.f29369k;
        if (drawable != null) {
            if (this.f29376r || this.f29377s) {
                Drawable drawableM3526r = AbstractC0746a.m3526r(drawable);
                this.f29369k = drawableM3526r;
                Drawable drawableMutate = drawableM3526r.mutate();
                this.f29369k = drawableMutate;
                if (this.f29376r) {
                    AbstractC0746a.m3523o(drawableMutate, this.f29374p);
                }
                if (this.f29377s) {
                    AbstractC0746a.m3524p(this.f29369k, this.f29375q);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC1012b setActionView(int i8) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC1012b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceMenuItemC1012b setShowAsActionFlags(int i8) {
        setShowAsAction(i8);
        return this;
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f29368j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f29367i;
    }

    @Override // android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f29372n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f29360b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f29369k;
    }

    @Override // android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f29374p;
    }

    @Override // android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f29375q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f29364f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f29359a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // android.view.MenuItem
    public int getNumericModifiers() {
        return this.f29366h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f29365g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f29361c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f29362d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f29363e;
        return charSequence != null ? charSequence : this.f29362d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f29373o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f29378t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f29378t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f29378t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f29378t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c9) {
        this.f29367i = Character.toLowerCase(c9);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z8) {
        this.f29378t = (z8 ? 1 : 0) | (this.f29378t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z8) {
        this.f29378t = (z8 ? 2 : 0) | (this.f29378t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z8) {
        this.f29378t = (z8 ? 16 : 0) | (this.f29378t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f29369k = drawable;
        m32189a();
        return this;
    }

    @Override // p072I.InterfaceMenuItemC1012b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f29374p = colorStateList;
        this.f29376r = true;
        m32189a();
        return this;
    }

    @Override // p072I.InterfaceMenuItemC1012b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f29375q = mode;
        this.f29377s = true;
        m32189a();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f29364f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c9) {
        this.f29365g = c9;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f29371m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c9, char c10) {
        this.f29365g = c9;
        this.f29367i = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f29362d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f29363e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z8) {
        this.f29378t = (this.f29378t & 8) | (z8 ? 0 : 8);
        return this;
    }

    @Override // p072I.InterfaceMenuItemC1012b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c9, int i8) {
        this.f29367i = Character.toLowerCase(c9);
        this.f29368j = KeyEvent.normalizeMetaState(i8);
        return this;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC1012b setContentDescription(CharSequence charSequence) {
        this.f29372n = charSequence;
        return this;
    }

    @Override // p072I.InterfaceMenuItemC1012b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c9, int i8) {
        this.f29365g = c9;
        this.f29366h = KeyEvent.normalizeMetaState(i8);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i8) {
        this.f29362d = this.f29370l.getResources().getString(i8);
        return this;
    }

    @Override // android.view.MenuItem
    public InterfaceMenuItemC1012b setTooltipText(CharSequence charSequence) {
        this.f29373o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i8) {
        this.f29369k = AbstractC0274b.m1182e(this.f29370l, i8);
        m32189a();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c9, char c10, int i8, int i9) {
        this.f29365g = c9;
        this.f29366h = KeyEvent.normalizeMetaState(i8);
        this.f29367i = Character.toLowerCase(c10);
        this.f29368j = KeyEvent.normalizeMetaState(i9);
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int i8) {
    }
}
