package p353m;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.support.v4.media.session.AbstractC3307b;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.C3337d;
import androidx.appcompat.view.menu.C3338e;
import androidx.appcompat.widget.AbstractC3366J;
import androidx.appcompat.widget.C3393Y;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p072I.InterfaceMenuC1011a;
import p135P.AbstractC1831A;
import p297g.AbstractC6160i;

/* JADX INFO: renamed from: m.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6589c extends MenuInflater {

    /* JADX INFO: renamed from: e */
    static final Class[] f28914e;

    /* JADX INFO: renamed from: f */
    static final Class[] f28915f;

    /* JADX INFO: renamed from: a */
    final Object[] f28916a;

    /* JADX INFO: renamed from: b */
    final Object[] f28917b;

    /* JADX INFO: renamed from: c */
    Context f28918c;

    /* JADX INFO: renamed from: d */
    private Object f28919d;

    /* JADX INFO: renamed from: m.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: p */
        private static final Class[] f28920p = {MenuItem.class};

        /* JADX INFO: renamed from: n */
        private Object f28921n;

        /* JADX INFO: renamed from: o */
        private Method f28922o;

        public a(Object obj, String str) {
            this.f28921n = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f28922o = cls.getMethod(str, f28920p);
            } catch (Exception e9) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e9);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f28922o.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f28922o.invoke(this.f28921n, menuItem)).booleanValue();
                }
                this.f28922o.invoke(this.f28921n, menuItem);
                return true;
            } catch (Exception e9) {
                throw new RuntimeException(e9);
            }
        }
    }

    /* JADX INFO: renamed from: m.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class b {

        /* JADX INFO: renamed from: A */
        private CharSequence f28923A;

        /* JADX INFO: renamed from: B */
        private CharSequence f28924B;

        /* JADX INFO: renamed from: C */
        private ColorStateList f28925C = null;

        /* JADX INFO: renamed from: D */
        private PorterDuff.Mode f28926D = null;

        /* JADX INFO: renamed from: a */
        private Menu f28928a;

        /* JADX INFO: renamed from: b */
        private int f28929b;

        /* JADX INFO: renamed from: c */
        private int f28930c;

        /* JADX INFO: renamed from: d */
        private int f28931d;

        /* JADX INFO: renamed from: e */
        private int f28932e;

        /* JADX INFO: renamed from: f */
        private boolean f28933f;

        /* JADX INFO: renamed from: g */
        private boolean f28934g;

        /* JADX INFO: renamed from: h */
        private boolean f28935h;

        /* JADX INFO: renamed from: i */
        private int f28936i;

        /* JADX INFO: renamed from: j */
        private int f28937j;

        /* JADX INFO: renamed from: k */
        private CharSequence f28938k;

        /* JADX INFO: renamed from: l */
        private CharSequence f28939l;

        /* JADX INFO: renamed from: m */
        private int f28940m;

        /* JADX INFO: renamed from: n */
        private char f28941n;

        /* JADX INFO: renamed from: o */
        private int f28942o;

        /* JADX INFO: renamed from: p */
        private char f28943p;

        /* JADX INFO: renamed from: q */
        private int f28944q;

        /* JADX INFO: renamed from: r */
        private int f28945r;

        /* JADX INFO: renamed from: s */
        private boolean f28946s;

        /* JADX INFO: renamed from: t */
        private boolean f28947t;

        /* JADX INFO: renamed from: u */
        private boolean f28948u;

        /* JADX INFO: renamed from: v */
        private int f28949v;

        /* JADX INFO: renamed from: w */
        private int f28950w;

        /* JADX INFO: renamed from: x */
        private String f28951x;

        /* JADX INFO: renamed from: y */
        private String f28952y;

        /* JADX INFO: renamed from: z */
        private String f28953z;

        public b(Menu menu) {
            this.f28928a = menu;
            m32119h();
        }

        /* JADX INFO: renamed from: c */
        private char m32111c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        /* JADX INFO: renamed from: e */
        private Object m32112e(String str, Class[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, C6589c.this.f28918c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception e9) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e9);
                return null;
            }
        }

        /* JADX INFO: renamed from: i */
        private void m32113i(MenuItem menuItem) {
            boolean z8 = false;
            menuItem.setChecked(this.f28946s).setVisible(this.f28947t).setEnabled(this.f28948u).setCheckable(this.f28945r >= 1).setTitleCondensed(this.f28939l).setIcon(this.f28940m);
            int i8 = this.f28949v;
            if (i8 >= 0) {
                menuItem.setShowAsAction(i8);
            }
            if (this.f28953z != null) {
                if (C6589c.this.f28918c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(C6589c.this.m32110b(), this.f28953z));
            }
            if (this.f28945r >= 2 && (menuItem instanceof C3338e)) {
                ((C3338e) menuItem).m14995s(true);
            }
            String str = this.f28951x;
            if (str != null) {
                menuItem.setActionView((View) m32112e(str, C6589c.f28914e, C6589c.this.f28916a));
                z8 = true;
            }
            int i9 = this.f28950w;
            if (i9 > 0) {
                if (z8) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i9);
                }
            }
            AbstractC1831A.m8843b(menuItem, this.f28923A);
            AbstractC1831A.m8847f(menuItem, this.f28924B);
            AbstractC1831A.m8842a(menuItem, this.f28941n, this.f28942o);
            AbstractC1831A.m8846e(menuItem, this.f28943p, this.f28944q);
            PorterDuff.Mode mode = this.f28926D;
            if (mode != null) {
                AbstractC1831A.m8845d(menuItem, mode);
            }
            ColorStateList colorStateList = this.f28925C;
            if (colorStateList != null) {
                AbstractC1831A.m8844c(menuItem, colorStateList);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m32114a() {
            this.f28935h = true;
            m32113i(this.f28928a.add(this.f28929b, this.f28936i, this.f28937j, this.f28938k));
        }

        /* JADX INFO: renamed from: b */
        public SubMenu m32115b() {
            this.f28935h = true;
            SubMenu subMenuAddSubMenu = this.f28928a.addSubMenu(this.f28929b, this.f28936i, this.f28937j, this.f28938k);
            m32113i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        /* JADX INFO: renamed from: d */
        public boolean m32116d() {
            return this.f28935h;
        }

        /* JADX INFO: renamed from: f */
        public void m32117f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = C6589c.this.f28918c.obtainStyledAttributes(attributeSet, AbstractC6160i.f27555N0);
            this.f28929b = typedArrayObtainStyledAttributes.getResourceId(AbstractC6160i.f27563P0, 0);
            this.f28930c = typedArrayObtainStyledAttributes.getInt(AbstractC6160i.f27571R0, 0);
            this.f28931d = typedArrayObtainStyledAttributes.getInt(AbstractC6160i.f27575S0, 0);
            this.f28932e = typedArrayObtainStyledAttributes.getInt(AbstractC6160i.f27579T0, 0);
            this.f28933f = typedArrayObtainStyledAttributes.getBoolean(AbstractC6160i.f27567Q0, true);
            this.f28934g = typedArrayObtainStyledAttributes.getBoolean(AbstractC6160i.f27559O0, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: g */
        public void m32118g(AttributeSet attributeSet) {
            C3393Y c3393yM15339t = C3393Y.m15339t(C6589c.this.f28918c, attributeSet, AbstractC6160i.f27583U0);
            this.f28936i = c3393yM15339t.m15354n(AbstractC6160i.f27595X0, 0);
            this.f28937j = (c3393yM15339t.m15351k(AbstractC6160i.f27607a1, this.f28930c) & (-65536)) | (c3393yM15339t.m15351k(AbstractC6160i.f27611b1, this.f28931d) & 65535);
            this.f28938k = c3393yM15339t.m15356p(AbstractC6160i.f27615c1);
            this.f28939l = c3393yM15339t.m15356p(AbstractC6160i.f27619d1);
            this.f28940m = c3393yM15339t.m15354n(AbstractC6160i.f27587V0, 0);
            this.f28941n = m32111c(c3393yM15339t.m15355o(AbstractC6160i.f27623e1));
            this.f28942o = c3393yM15339t.m15351k(AbstractC6160i.f27651l1, 4096);
            this.f28943p = m32111c(c3393yM15339t.m15355o(AbstractC6160i.f27627f1));
            this.f28944q = c3393yM15339t.m15351k(AbstractC6160i.f27667p1, 4096);
            if (c3393yM15339t.m15358r(AbstractC6160i.f27631g1)) {
                this.f28945r = c3393yM15339t.m15341a(AbstractC6160i.f27631g1, false) ? 1 : 0;
            } else {
                this.f28945r = this.f28932e;
            }
            this.f28946s = c3393yM15339t.m15341a(AbstractC6160i.f27599Y0, false);
            this.f28947t = c3393yM15339t.m15341a(AbstractC6160i.f27603Z0, this.f28933f);
            this.f28948u = c3393yM15339t.m15341a(AbstractC6160i.f27591W0, this.f28934g);
            this.f28949v = c3393yM15339t.m15351k(AbstractC6160i.f27671q1, -1);
            this.f28953z = c3393yM15339t.m15355o(AbstractC6160i.f27635h1);
            this.f28950w = c3393yM15339t.m15354n(AbstractC6160i.f27639i1, 0);
            this.f28951x = c3393yM15339t.m15355o(AbstractC6160i.f27647k1);
            String strM15355o = c3393yM15339t.m15355o(AbstractC6160i.f27643j1);
            this.f28952y = strM15355o;
            boolean z8 = strM15355o != null;
            if (z8 && this.f28950w == 0 && this.f28951x == null) {
                AbstractC3307b.m14783a(m32112e(strM15355o, C6589c.f28915f, C6589c.this.f28917b));
            } else if (z8) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
            }
            this.f28923A = c3393yM15339t.m15356p(AbstractC6160i.f27655m1);
            this.f28924B = c3393yM15339t.m15356p(AbstractC6160i.f27675r1);
            if (c3393yM15339t.m15358r(AbstractC6160i.f27663o1)) {
                this.f28926D = AbstractC3366J.m15136e(c3393yM15339t.m15351k(AbstractC6160i.f27663o1, -1), this.f28926D);
            } else {
                this.f28926D = null;
            }
            if (c3393yM15339t.m15358r(AbstractC6160i.f27659n1)) {
                this.f28925C = c3393yM15339t.m15343c(AbstractC6160i.f27659n1);
            } else {
                this.f28925C = null;
            }
            c3393yM15339t.m15360w();
            this.f28935h = false;
        }

        /* JADX INFO: renamed from: h */
        public void m32119h() {
            this.f28929b = 0;
            this.f28930c = 0;
            this.f28931d = 0;
            this.f28932e = 0;
            this.f28933f = true;
            this.f28934g = true;
        }
    }

    static {
        Class[] clsArr = {Context.class};
        f28914e = clsArr;
        f28915f = clsArr;
    }

    public C6589c(Context context) {
        super(context);
        this.f28918c = context;
        Object[] objArr = {context};
        this.f28916a = objArr;
        this.f28917b = objArr;
    }

    /* JADX INFO: renamed from: a */
    private Object m32108a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m32108a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX INFO: renamed from: c */
    private void m32109c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                }
                throw new RuntimeException("Expecting menu, got " + name);
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z8 = false;
        boolean z9 = false;
        String str = null;
        while (!z8) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z9 && name2.equals(str)) {
                        z9 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar.m32119h();
                    } else if (name2.equals("item")) {
                        if (!bVar.m32116d()) {
                            bVar.m32114a();
                        }
                    } else if (name2.equals("menu")) {
                        z8 = true;
                    }
                }
            } else if (!z9) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.m32117f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.m32118g(attributeSet);
                } else if (name3.equals("menu")) {
                    m32109c(xmlPullParser, attributeSet, bVar.m32115b());
                } else {
                    str = name3;
                    z9 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    /* JADX INFO: renamed from: b */
    Object m32110b() {
        if (this.f28919d == null) {
            this.f28919d = m32108a(this.f28918c);
        }
        return this.f28919d;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i8, Menu menu) {
        if (!(menu instanceof InterfaceMenuC1011a)) {
            super.inflate(i8, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z8 = false;
        try {
            try {
                layout = this.f28918c.getResources().getLayout(i8);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof C3337d) {
                    C3337d c3337d = (C3337d) menu;
                    if (c3337d.m14934B()) {
                        c3337d.m14952W();
                        z8 = true;
                    }
                }
                m32109c(layout, attributeSetAsAttributeSet, menu);
                if (z8) {
                    ((C3337d) menu).m14951V();
                }
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e9) {
                throw new InflateException("Error inflating menu XML", e9);
            } catch (XmlPullParserException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            }
        } catch (Throwable th) {
            if (z8) {
                ((C3337d) menu).m14951V();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
