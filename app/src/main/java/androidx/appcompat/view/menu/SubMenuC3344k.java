package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class SubMenuC3344k extends C3337d implements SubMenu {

    /* JADX INFO: renamed from: B */
    private C3337d f13618B;

    /* JADX INFO: renamed from: C */
    private C3338e f13619C;

    public SubMenuC3344k(Context context, C3337d c3337d, C3338e c3338e) {
        super(context);
        this.f13618B = c3337d;
        this.f13619C = c3338e;
    }

    @Override // androidx.appcompat.view.menu.C3337d
    /* JADX INFO: renamed from: C */
    public boolean mo14935C() {
        return this.f13618B.mo14935C();
    }

    @Override // androidx.appcompat.view.menu.C3337d
    /* JADX INFO: renamed from: D */
    public boolean mo14936D() {
        return this.f13618B.mo14936D();
    }

    @Override // androidx.appcompat.view.menu.C3337d
    /* JADX INFO: renamed from: E */
    public boolean mo14937E() {
        return this.f13618B.mo14937E();
    }

    @Override // androidx.appcompat.view.menu.C3337d
    /* JADX INFO: renamed from: M */
    public void mo14944M(C3337d.a aVar) {
        this.f13618B.mo14944M(aVar);
    }

    /* JADX INFO: renamed from: X */
    public Menu m15025X() {
        return this.f13618B;
    }

    @Override // androidx.appcompat.view.menu.C3337d
    /* JADX INFO: renamed from: e */
    public boolean mo14957e(C3338e c3338e) {
        return this.f13618B.mo14957e(c3338e);
    }

    @Override // androidx.appcompat.view.menu.C3337d
    /* JADX INFO: renamed from: g */
    boolean mo14958g(C3337d c3337d, MenuItem menuItem) {
        return super.mo14958g(c3337d, menuItem) || this.f13618B.mo14958g(c3337d, menuItem);
    }

    @Override // android.view.SubMenu
    public MenuItem getItem() {
        return this.f13619C;
    }

    @Override // androidx.appcompat.view.menu.C3337d
    /* JADX INFO: renamed from: j */
    public boolean mo14959j(C3338e c3338e) {
        return this.f13618B.mo14959j(c3338e);
    }

    @Override // androidx.appcompat.view.menu.C3337d, android.view.Menu
    public void setGroupDividerEnabled(boolean z8) {
        this.f13618B.setGroupDividerEnabled(z8);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(Drawable drawable) {
        return (SubMenu) super.m14947P(drawable);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(CharSequence charSequence) {
        return (SubMenu) super.m14949S(charSequence);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderView(View view) {
        return (SubMenu) super.m14950T(view);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(Drawable drawable) {
        this.f13619C.setIcon(drawable);
        return this;
    }

    @Override // androidx.appcompat.view.menu.C3337d, android.view.Menu
    public void setQwertyMode(boolean z8) {
        this.f13618B.setQwertyMode(z8);
    }

    @Override // androidx.appcompat.view.menu.C3337d
    /* JADX INFO: renamed from: z */
    public C3337d mo14973z() {
        return this.f13618B.mo14973z();
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderIcon(int i8) {
        return (SubMenu) super.m14946O(i8);
    }

    @Override // android.view.SubMenu
    public SubMenu setHeaderTitle(int i8) {
        return (SubMenu) super.m14948R(i8);
    }

    @Override // android.view.SubMenu
    public SubMenu setIcon(int i8) {
        this.f13619C.setIcon(i8);
        return this;
    }
}
