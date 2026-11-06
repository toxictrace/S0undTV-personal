package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p027D.AbstractC0274b;
import p072I.InterfaceMenuC1011a;
import p135P.AbstractC1892d0;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3337d implements InterfaceMenuC1011a {

    /* JADX INFO: renamed from: A */
    private static final int[] f13524A = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a */
    private final Context f13525a;

    /* JADX INFO: renamed from: b */
    private final Resources f13526b;

    /* JADX INFO: renamed from: c */
    private boolean f13527c;

    /* JADX INFO: renamed from: d */
    private boolean f13528d;

    /* JADX INFO: renamed from: e */
    private a f13529e;

    /* JADX INFO: renamed from: m */
    private ContextMenu.ContextMenuInfo f13537m;

    /* JADX INFO: renamed from: n */
    CharSequence f13538n;

    /* JADX INFO: renamed from: o */
    Drawable f13539o;

    /* JADX INFO: renamed from: p */
    View f13540p;

    /* JADX INFO: renamed from: x */
    private C3338e f13548x;

    /* JADX INFO: renamed from: z */
    private boolean f13550z;

    /* JADX INFO: renamed from: l */
    private int f13536l = 0;

    /* JADX INFO: renamed from: q */
    private boolean f13541q = false;

    /* JADX INFO: renamed from: r */
    private boolean f13542r = false;

    /* JADX INFO: renamed from: s */
    private boolean f13543s = false;

    /* JADX INFO: renamed from: t */
    private boolean f13544t = false;

    /* JADX INFO: renamed from: u */
    private boolean f13545u = false;

    /* JADX INFO: renamed from: v */
    private ArrayList f13546v = new ArrayList();

    /* JADX INFO: renamed from: w */
    private CopyOnWriteArrayList f13547w = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: y */
    private boolean f13549y = false;

    /* JADX INFO: renamed from: f */
    private ArrayList f13530f = new ArrayList();

    /* JADX INFO: renamed from: g */
    private ArrayList f13531g = new ArrayList();

    /* JADX INFO: renamed from: h */
    private boolean f13532h = true;

    /* JADX INFO: renamed from: i */
    private ArrayList f13533i = new ArrayList();

    /* JADX INFO: renamed from: j */
    private ArrayList f13534j = new ArrayList();

    /* JADX INFO: renamed from: k */
    private boolean f13535k = true;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo14974a(C3337d c3337d, MenuItem menuItem);

        /* JADX INFO: renamed from: b */
        void mo14975b(C3337d c3337d);
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean mo14877a(C3338e c3338e);
    }

    public C3337d(Context context) {
        this.f13525a = context;
        this.f13526b = context.getResources();
        m14927U(true);
    }

    /* JADX INFO: renamed from: K */
    private void m14925K(int i8, boolean z8) {
        if (i8 < 0 || i8 >= this.f13530f.size()) {
            return;
        }
        this.f13530f.remove(i8);
        if (z8) {
            m14940H(true);
        }
    }

    /* JADX INFO: renamed from: Q */
    private void m14926Q(int i8, CharSequence charSequence, int i9, Drawable drawable, View view) {
        Resources resourcesM14972y = m14972y();
        if (view != null) {
            this.f13540p = view;
            this.f13538n = null;
            this.f13539o = null;
        } else {
            if (i8 > 0) {
                this.f13538n = resourcesM14972y.getText(i8);
            } else if (charSequence != null) {
                this.f13538n = charSequence;
            }
            if (i9 > 0) {
                this.f13539o = AbstractC0274b.m1182e(m14967s(), i9);
            } else if (drawable != null) {
                this.f13539o = drawable;
            }
            this.f13540p = null;
        }
        m14940H(false);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX INFO: renamed from: U */
    private void m14927U(boolean z8) {
        boolean z9;
        if (z8) {
            z9 = this.f13526b.getConfiguration().keyboard != 1 && AbstractC1892d0.m9129l(ViewConfiguration.get(this.f13525a), this.f13525a);
        }
        this.f13528d = z9;
    }

    /* JADX INFO: renamed from: f */
    private C3338e m14928f(int i8, int i9, int i10, int i11, CharSequence charSequence, int i12) {
        return new C3338e(this, i8, i9, i10, i11, charSequence, i12);
    }

    /* JADX INFO: renamed from: h */
    private void m14929h(boolean z8) {
        if (this.f13547w.isEmpty()) {
            return;
        }
        m14952W();
        for (WeakReference weakReference : this.f13547w) {
            InterfaceC3341h interfaceC3341h = (InterfaceC3341h) weakReference.get();
            if (interfaceC3341h == null) {
                this.f13547w.remove(weakReference);
            } else {
                interfaceC3341h.mo14885b(z8);
            }
        }
        m14951V();
    }

    /* JADX INFO: renamed from: i */
    private boolean m14930i(SubMenuC3344k subMenuC3344k, InterfaceC3341h interfaceC3341h) {
        if (this.f13547w.isEmpty()) {
            return false;
        }
        boolean zMo14893k = interfaceC3341h != null ? interfaceC3341h.mo14893k(subMenuC3344k) : false;
        for (WeakReference weakReference : this.f13547w) {
            InterfaceC3341h interfaceC3341h2 = (InterfaceC3341h) weakReference.get();
            if (interfaceC3341h2 == null) {
                this.f13547w.remove(weakReference);
            } else if (!zMo14893k) {
                zMo14893k = interfaceC3341h2.mo14893k(subMenuC3344k);
            }
        }
        return zMo14893k;
    }

    /* JADX INFO: renamed from: m */
    private static int m14931m(ArrayList arrayList, int i8) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((C3338e) arrayList.get(size)).m14980d() <= i8) {
                return size + 1;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: x */
    private static int m14932x(int i8) {
        int i9 = ((-65536) & i8) >> 16;
        if (i9 >= 0) {
            int[] iArr = f13524A;
            if (i9 < iArr.length) {
                return (i8 & 65535) | (iArr[i9] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    /* JADX INFO: renamed from: A */
    public ArrayList m14933A() {
        if (!this.f13532h) {
            return this.f13531g;
        }
        this.f13531g.clear();
        int size = this.f13530f.size();
        for (int i8 = 0; i8 < size; i8++) {
            C3338e c3338e = (C3338e) this.f13530f.get(i8);
            if (c3338e.isVisible()) {
                this.f13531g.add(c3338e);
            }
        }
        this.f13532h = false;
        this.f13535k = true;
        return this.f13531g;
    }

    /* JADX INFO: renamed from: B */
    public boolean m14934B() {
        return !this.f13541q;
    }

    /* JADX INFO: renamed from: C */
    public boolean mo14935C() {
        return this.f13549y;
    }

    /* JADX INFO: renamed from: D */
    boolean mo14936D() {
        return this.f13527c;
    }

    /* JADX INFO: renamed from: E */
    public boolean mo14937E() {
        return this.f13528d;
    }

    /* JADX INFO: renamed from: F */
    void m14938F(C3338e c3338e) {
        this.f13535k = true;
        m14940H(true);
    }

    /* JADX INFO: renamed from: G */
    void m14939G(C3338e c3338e) {
        this.f13532h = true;
        m14940H(true);
    }

    /* JADX INFO: renamed from: H */
    public void m14940H(boolean z8) {
        if (this.f13541q) {
            this.f13542r = true;
            if (z8) {
                this.f13543s = true;
                return;
            }
            return;
        }
        if (z8) {
            this.f13532h = true;
            this.f13535k = true;
        }
        m14929h(z8);
    }

    /* JADX INFO: renamed from: I */
    public boolean m14941I(MenuItem menuItem, int i8) {
        return m14942J(menuItem, null, i8);
    }

    /* JADX INFO: renamed from: J */
    public boolean m14942J(MenuItem menuItem, InterfaceC3341h interfaceC3341h, int i8) {
        C3338e c3338e = (C3338e) menuItem;
        if (c3338e == null || !c3338e.isEnabled()) {
            return false;
        }
        boolean zM14986j = c3338e.m14986j();
        c3338e.m14983g();
        if (c3338e.m14985i()) {
            boolean zExpandActionView = c3338e.expandActionView() | zM14986j;
            if (zExpandActionView) {
                m14956d(true);
            }
            return zExpandActionView;
        }
        if (!c3338e.hasSubMenu()) {
            if ((i8 & 1) == 0) {
                m14956d(true);
            }
            return zM14986j;
        }
        if ((i8 & 4) == 0) {
            m14956d(false);
        }
        if (!c3338e.hasSubMenu()) {
            c3338e.m14999w(new SubMenuC3344k(m14967s(), this, c3338e));
        }
        boolean zM14930i = m14930i((SubMenuC3344k) c3338e.getSubMenu(), interfaceC3341h) | zM14986j;
        if (!zM14930i) {
            m14956d(true);
        }
        return zM14930i;
    }

    /* JADX INFO: renamed from: L */
    public void m14943L(InterfaceC3341h interfaceC3341h) {
        for (WeakReference weakReference : this.f13547w) {
            InterfaceC3341h interfaceC3341h2 = (InterfaceC3341h) weakReference.get();
            if (interfaceC3341h2 == null || interfaceC3341h2 == interfaceC3341h) {
                this.f13547w.remove(weakReference);
            }
        }
    }

    /* JADX INFO: renamed from: M */
    public void mo14944M(a aVar) {
        this.f13529e = aVar;
    }

    /* JADX INFO: renamed from: N */
    void m14945N(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f13530f.size();
        m14952W();
        for (int i8 = 0; i8 < size; i8++) {
            C3338e c3338e = (C3338e) this.f13530f.get(i8);
            if (c3338e.getGroupId() == groupId && c3338e.m14988l() && c3338e.isCheckable()) {
                c3338e.m14994r(c3338e == menuItem);
            }
        }
        m14951V();
    }

    /* JADX INFO: renamed from: O */
    protected C3337d m14946O(int i8) {
        m14926Q(0, null, i8, null, null);
        return this;
    }

    /* JADX INFO: renamed from: P */
    protected C3337d m14947P(Drawable drawable) {
        m14926Q(0, null, 0, drawable, null);
        return this;
    }

    /* JADX INFO: renamed from: R */
    protected C3337d m14948R(int i8) {
        m14926Q(i8, null, 0, null, null);
        return this;
    }

    /* JADX INFO: renamed from: S */
    protected C3337d m14949S(CharSequence charSequence) {
        m14926Q(0, charSequence, 0, null, null);
        return this;
    }

    /* JADX INFO: renamed from: T */
    protected C3337d m14950T(View view) {
        m14926Q(0, null, 0, null, view);
        return this;
    }

    /* JADX INFO: renamed from: V */
    public void m14951V() {
        this.f13541q = false;
        if (this.f13542r) {
            this.f13542r = false;
            m14940H(this.f13543s);
        }
    }

    /* JADX INFO: renamed from: W */
    public void m14952W() {
        if (this.f13541q) {
            return;
        }
        this.f13541q = true;
        this.f13542r = false;
        this.f13543s = false;
    }

    /* JADX INFO: renamed from: a */
    protected MenuItem m14953a(int i8, int i9, int i10, CharSequence charSequence) {
        int iM14932x = m14932x(i10);
        C3338e c3338eM14928f = m14928f(i8, i9, i10, iM14932x, charSequence, this.f13536l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f13537m;
        if (contextMenuInfo != null) {
            c3338eM14928f.m14997u(contextMenuInfo);
        }
        ArrayList arrayList = this.f13530f;
        arrayList.add(m14931m(arrayList, iM14932x), c3338eM14928f);
        m14940H(true);
        return c3338eM14928f;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return m14953a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i8, int i9, int i10, ComponentName componentName, Intent[] intentArr, Intent intent, int i11, MenuItem[] menuItemArr) {
        int i12;
        PackageManager packageManager = this.f13525a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i11 & 1) == 0) {
            removeGroup(i8);
        }
        for (int i13 = 0; i13 < size; i13++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i13);
            int i14 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i14 < 0 ? intent : intentArr[i14]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i8, i9, i10, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i12 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i12] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    /* JADX INFO: renamed from: b */
    public void m14954b(InterfaceC3341h interfaceC3341h, Context context) {
        this.f13547w.add(new WeakReference(interfaceC3341h));
        interfaceC3341h.mo14891i(context, this);
        this.f13535k = true;
    }

    /* JADX INFO: renamed from: c */
    public void m14955c() {
        a aVar = this.f13529e;
        if (aVar != null) {
            aVar.mo14975b(this);
        }
    }

    @Override // android.view.Menu
    public void clear() {
        C3338e c3338e = this.f13548x;
        if (c3338e != null) {
            mo14957e(c3338e);
        }
        this.f13530f.clear();
        m14940H(true);
    }

    public void clearHeader() {
        this.f13539o = null;
        this.f13538n = null;
        this.f13540p = null;
        m14940H(false);
    }

    @Override // android.view.Menu
    public void close() {
        m14956d(true);
    }

    /* JADX INFO: renamed from: d */
    public final void m14956d(boolean z8) {
        if (this.f13545u) {
            return;
        }
        this.f13545u = true;
        for (WeakReference weakReference : this.f13547w) {
            InterfaceC3341h interfaceC3341h = (InterfaceC3341h) weakReference.get();
            if (interfaceC3341h == null) {
                this.f13547w.remove(weakReference);
            } else {
                interfaceC3341h.mo14884a(this, z8);
            }
        }
        this.f13545u = false;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo14957e(C3338e c3338e) {
        boolean zMo14886d = false;
        if (!this.f13547w.isEmpty() && this.f13548x == c3338e) {
            m14952W();
            for (WeakReference weakReference : this.f13547w) {
                InterfaceC3341h interfaceC3341h = (InterfaceC3341h) weakReference.get();
                if (interfaceC3341h != null) {
                    zMo14886d = interfaceC3341h.mo14886d(this, c3338e);
                    if (zMo14886d) {
                        break;
                    }
                } else {
                    this.f13547w.remove(weakReference);
                }
            }
            m14951V();
            if (zMo14886d) {
                this.f13548x = null;
            }
        }
        return zMo14886d;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i8) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            C3338e c3338e = (C3338e) this.f13530f.get(i9);
            if (c3338e.getItemId() == i8) {
                return c3338e;
            }
            if (c3338e.hasSubMenu() && (menuItemFindItem = c3338e.getSubMenu().findItem(i8)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    boolean mo14958g(C3337d c3337d, MenuItem menuItem) {
        a aVar = this.f13529e;
        return aVar != null && aVar.mo14974a(c3337d, menuItem);
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i8) {
        return (MenuItem) this.f13530f.get(i8);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f13550z) {
            return true;
        }
        int size = size();
        for (int i8 = 0; i8 < size; i8++) {
            if (((C3338e) this.f13530f.get(i8)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i8, KeyEvent keyEvent) {
        return m14963o(i8, keyEvent) != null;
    }

    /* JADX INFO: renamed from: j */
    public boolean mo14959j(C3338e c3338e) {
        boolean zMo14888f = false;
        if (this.f13547w.isEmpty()) {
            return false;
        }
        m14952W();
        for (WeakReference weakReference : this.f13547w) {
            InterfaceC3341h interfaceC3341h = (InterfaceC3341h) weakReference.get();
            if (interfaceC3341h != null) {
                zMo14888f = interfaceC3341h.mo14888f(this, c3338e);
                if (zMo14888f) {
                    break;
                }
            } else {
                this.f13547w.remove(weakReference);
            }
        }
        m14951V();
        if (zMo14888f) {
            this.f13548x = c3338e;
        }
        return zMo14888f;
    }

    /* JADX INFO: renamed from: k */
    public int m14960k(int i8) {
        return m14961l(i8, 0);
    }

    /* JADX INFO: renamed from: l */
    public int m14961l(int i8, int i9) {
        int size = size();
        if (i9 < 0) {
            i9 = 0;
        }
        while (i9 < size) {
            if (((C3338e) this.f13530f.get(i9)).getGroupId() == i8) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: n */
    public int m14962n(int i8) {
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            if (((C3338e) this.f13530f.get(i9)).getItemId() == i8) {
                return i9;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: o */
    C3338e m14963o(int i8, KeyEvent keyEvent) {
        ArrayList arrayList = this.f13546v;
        arrayList.clear();
        m14964p(arrayList, i8, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (C3338e) arrayList.get(0);
        }
        boolean zMo14936D = mo14936D();
        for (int i9 = 0; i9 < size; i9++) {
            C3338e c3338e = (C3338e) arrayList.get(i9);
            char alphabeticShortcut = zMo14936D ? c3338e.getAlphabeticShortcut() : c3338e.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zMo14936D && alphabeticShortcut == '\b' && i8 == 67))) {
                return c3338e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    void m14964p(List list, int i8, KeyEvent keyEvent) {
        boolean zMo14936D = mo14936D();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i8 == 67) {
            int size = this.f13530f.size();
            for (int i9 = 0; i9 < size; i9++) {
                C3338e c3338e = (C3338e) this.f13530f.get(i9);
                if (c3338e.hasSubMenu()) {
                    ((C3337d) c3338e.getSubMenu()).m14964p(list, i8, keyEvent);
                }
                char alphabeticShortcut = zMo14936D ? c3338e.getAlphabeticShortcut() : c3338e.getNumericShortcut();
                if ((modifiers & 69647) == ((zMo14936D ? c3338e.getAlphabeticModifiers() : c3338e.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zMo14936D && alphabeticShortcut == '\b' && i8 == 67)) && c3338e.isEnabled()) {
                        list.add(c3338e);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i8, int i9) {
        return m14941I(findItem(i8), i9);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i8, KeyEvent keyEvent, int i9) {
        C3338e c3338eM14963o = m14963o(i8, keyEvent);
        boolean zM14941I = c3338eM14963o != null ? m14941I(c3338eM14963o, i9) : false;
        if ((i9 & 2) != 0) {
            m14956d(true);
        }
        return zM14941I;
    }

    /* JADX INFO: renamed from: q */
    public void m14965q() {
        ArrayList arrayListM14933A = m14933A();
        if (this.f13535k) {
            boolean zMo14905c = false;
            for (WeakReference weakReference : this.f13547w) {
                InterfaceC3341h interfaceC3341h = (InterfaceC3341h) weakReference.get();
                if (interfaceC3341h == null) {
                    this.f13547w.remove(weakReference);
                } else {
                    zMo14905c |= interfaceC3341h.mo14905c();
                }
            }
            if (zMo14905c) {
                this.f13533i.clear();
                this.f13534j.clear();
                int size = arrayListM14933A.size();
                for (int i8 = 0; i8 < size; i8++) {
                    C3338e c3338e = (C3338e) arrayListM14933A.get(i8);
                    if (c3338e.m14987k()) {
                        this.f13533i.add(c3338e);
                    } else {
                        this.f13534j.add(c3338e);
                    }
                }
            } else {
                this.f13533i.clear();
                this.f13534j.clear();
                this.f13534j.addAll(m14933A());
            }
            this.f13535k = false;
        }
    }

    /* JADX INFO: renamed from: r */
    public ArrayList m14966r() {
        m14965q();
        return this.f13533i;
    }

    @Override // android.view.Menu
    public void removeGroup(int i8) {
        int iM14960k = m14960k(i8);
        if (iM14960k >= 0) {
            int size = this.f13530f.size() - iM14960k;
            int i9 = 0;
            while (true) {
                int i10 = i9 + 1;
                if (i9 >= size || ((C3338e) this.f13530f.get(iM14960k)).getGroupId() != i8) {
                    break;
                }
                m14925K(iM14960k, false);
                i9 = i10;
            }
            m14940H(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i8) {
        m14925K(m14962n(i8), true);
    }

    /* JADX INFO: renamed from: s */
    public Context m14967s() {
        return this.f13525a;
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i8, boolean z8, boolean z9) {
        int size = this.f13530f.size();
        for (int i9 = 0; i9 < size; i9++) {
            C3338e c3338e = (C3338e) this.f13530f.get(i9);
            if (c3338e.getGroupId() == i8) {
                c3338e.m14995s(z9);
                c3338e.setCheckable(z8);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z8) {
        this.f13549y = z8;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i8, boolean z8) {
        int size = this.f13530f.size();
        for (int i9 = 0; i9 < size; i9++) {
            C3338e c3338e = (C3338e) this.f13530f.get(i9);
            if (c3338e.getGroupId() == i8) {
                c3338e.setEnabled(z8);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i8, boolean z8) {
        int size = this.f13530f.size();
        boolean z9 = false;
        for (int i9 = 0; i9 < size; i9++) {
            C3338e c3338e = (C3338e) this.f13530f.get(i9);
            if (c3338e.getGroupId() == i8 && c3338e.m15000x(z8)) {
                z9 = true;
            }
        }
        if (z9) {
            m14940H(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z8) {
        this.f13527c = z8;
        m14940H(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f13530f.size();
    }

    /* JADX INFO: renamed from: t */
    public C3338e m14968t() {
        return this.f13548x;
    }

    /* JADX INFO: renamed from: u */
    public CharSequence m14969u() {
        return this.f13538n;
    }

    /* JADX INFO: renamed from: v */
    public ArrayList m14970v() {
        m14965q();
        return this.f13534j;
    }

    /* JADX INFO: renamed from: w */
    boolean m14971w() {
        return this.f13544t;
    }

    /* JADX INFO: renamed from: y */
    Resources m14972y() {
        return this.f13526b;
    }

    @Override // android.view.Menu
    public MenuItem add(int i8) {
        return m14953a(0, 0, 0, this.f13526b.getString(i8));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i8) {
        return addSubMenu(0, 0, 0, this.f13526b.getString(i8));
    }

    @Override // android.view.Menu
    public MenuItem add(int i8, int i9, int i10, CharSequence charSequence) {
        return m14953a(i8, i9, i10, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i8, int i9, int i10, CharSequence charSequence) {
        C3338e c3338e = (C3338e) m14953a(i8, i9, i10, charSequence);
        SubMenuC3344k subMenuC3344k = new SubMenuC3344k(this.f13525a, this, c3338e);
        c3338e.m14999w(subMenuC3344k);
        return subMenuC3344k;
    }

    @Override // android.view.Menu
    public MenuItem add(int i8, int i9, int i10, int i11) {
        return m14953a(i8, i9, i10, this.f13526b.getString(i11));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i8, int i9, int i10, int i11) {
        return addSubMenu(i8, i9, i10, this.f13526b.getString(i11));
    }

    /* JADX INFO: renamed from: z */
    public C3337d mo14973z() {
        return this;
    }
}
