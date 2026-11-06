package androidx.leanback.widget;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import java.util.List;

/* JADX INFO: renamed from: androidx.leanback.widget.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3772y extends C3720a {

    /* JADX INFO: renamed from: f */
    int f17152f;

    /* JADX INFO: renamed from: g */
    private CharSequence f17153g;

    /* JADX INFO: renamed from: h */
    private CharSequence f17154h;

    /* JADX INFO: renamed from: i */
    int f17155i;

    /* JADX INFO: renamed from: j */
    int f17156j;

    /* JADX INFO: renamed from: k */
    int f17157k;

    /* JADX INFO: renamed from: l */
    int f17158l;

    /* JADX INFO: renamed from: m */
    int f17159m;

    /* JADX INFO: renamed from: n */
    String[] f17160n;

    /* JADX INFO: renamed from: o */
    int f17161o;

    /* JADX INFO: renamed from: p */
    List f17162p;

    /* JADX INFO: renamed from: q */
    Intent f17163q;

    /* JADX INFO: renamed from: androidx.leanback.widget.y$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a extends b {
        public a(Context context) {
            super(context);
        }

        /* JADX INFO: renamed from: e */
        public C3772y m18869e() {
            C3772y c3772y = new C3772y();
            m18870a(c3772y);
            return c3772y;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.y$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        private Context f17164a;

        /* JADX INFO: renamed from: b */
        private long f17165b;

        /* JADX INFO: renamed from: c */
        private CharSequence f17166c;

        /* JADX INFO: renamed from: d */
        private CharSequence f17167d;

        /* JADX INFO: renamed from: e */
        private CharSequence f17168e;

        /* JADX INFO: renamed from: f */
        private CharSequence f17169f;

        /* JADX INFO: renamed from: g */
        private String[] f17170g;

        /* JADX INFO: renamed from: h */
        private Drawable f17171h;

        /* JADX INFO: renamed from: p */
        private List f17179p;

        /* JADX INFO: renamed from: q */
        private Intent f17180q;

        /* JADX INFO: renamed from: j */
        private int f17173j = 0;

        /* JADX INFO: renamed from: k */
        private int f17174k = 524289;

        /* JADX INFO: renamed from: l */
        private int f17175l = 524289;

        /* JADX INFO: renamed from: m */
        private int f17176m = 1;

        /* JADX INFO: renamed from: n */
        private int f17177n = 1;

        /* JADX INFO: renamed from: o */
        private int f17178o = 0;

        /* JADX INFO: renamed from: i */
        private int f17172i = 112;

        public b(Context context) {
            this.f17164a = context;
        }

        /* JADX INFO: renamed from: a */
        protected final void m18870a(C3772y c3772y) {
            c3772y.m18531f(this.f17165b);
            c3772y.m18532g(this.f17166c);
            c3772y.m18849N(this.f17167d);
            c3772y.m18533h(this.f17168e);
            c3772y.m18848M(this.f17169f);
            c3772y.m18530e(this.f17171h);
            c3772y.f17163q = this.f17180q;
            c3772y.f17155i = this.f17173j;
            c3772y.f17156j = this.f17174k;
            c3772y.f17157k = this.f17175l;
            c3772y.f17160n = this.f17170g;
            c3772y.f17158l = this.f17176m;
            c3772y.f17159m = this.f17177n;
            c3772y.f17152f = this.f17172i;
            c3772y.f17161o = this.f17178o;
            c3772y.f17162p = this.f17179p;
        }

        /* JADX INFO: renamed from: b */
        public Context m18871b() {
            return this.f17164a;
        }

        /* JADX INFO: renamed from: c */
        public b m18872c(long j8) {
            this.f17165b = j8;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m18873d(int i8) {
            this.f17166c = m18871b().getString(i8);
            return this;
        }
    }

    protected C3772y() {
        super(0L);
    }

    /* JADX INFO: renamed from: F */
    static boolean m18835F(int i8) {
        int i9 = i8 & 4080;
        return i9 == 128 || i9 == 144 || i9 == 224;
    }

    /* JADX INFO: renamed from: O */
    private void m18836O(int i8, int i9) {
        this.f17152f = (i8 & i9) | (this.f17152f & (~i9));
    }

    /* JADX INFO: renamed from: A */
    public boolean m18837A() {
        return (this.f17152f & 1) == 1;
    }

    /* JADX INFO: renamed from: B */
    public boolean m18838B() {
        return this.f17155i == 2;
    }

    /* JADX INFO: renamed from: C */
    public boolean m18839C() {
        return this.f17155i == 1;
    }

    /* JADX INFO: renamed from: D */
    public boolean m18840D() {
        return (this.f17152f & 16) == 16;
    }

    /* JADX INFO: renamed from: E */
    public boolean m18841E() {
        return (this.f17152f & 32) == 32;
    }

    /* JADX INFO: renamed from: G */
    final boolean m18842G() {
        return m18838B() && !m18835F(m18854l());
    }

    /* JADX INFO: renamed from: H */
    final boolean m18843H() {
        return m18839C() && !m18835F(m18857o());
    }

    /* JADX INFO: renamed from: I */
    public void m18844I(Bundle bundle, String str) {
        if (m18843H()) {
            String string = bundle.getString(str);
            if (string != null) {
                m18850P(string);
                return;
            }
            return;
        }
        if (!m18842G()) {
            if (m18852j() != 0) {
                m18846K(bundle.getBoolean(str, m18837A()));
            }
        } else {
            String string2 = bundle.getString(str);
            if (string2 != null) {
                m18847L(string2);
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public void m18845J(Bundle bundle, String str) {
        if (m18843H() && m18861s() != null) {
            bundle.putString(str, m18861s().toString());
            return;
        }
        if (m18842G() && m18853k() != null) {
            bundle.putString(str, m18853k().toString());
        } else if (m18852j() != 0) {
            bundle.putBoolean(str, m18837A());
        }
    }

    /* JADX INFO: renamed from: K */
    public void m18846K(boolean z8) {
        m18836O(z8 ? 1 : 0, 1);
    }

    /* JADX INFO: renamed from: L */
    public void m18847L(CharSequence charSequence) {
        m18533h(charSequence);
    }

    /* JADX INFO: renamed from: M */
    public void m18848M(CharSequence charSequence) {
        this.f17154h = charSequence;
    }

    /* JADX INFO: renamed from: N */
    public void m18849N(CharSequence charSequence) {
        this.f17153g = charSequence;
    }

    /* JADX INFO: renamed from: P */
    public void m18850P(CharSequence charSequence) {
        m18532g(charSequence);
    }

    /* JADX INFO: renamed from: i */
    public String[] m18851i() {
        return this.f17160n;
    }

    /* JADX INFO: renamed from: j */
    public int m18852j() {
        return this.f17161o;
    }

    /* JADX INFO: renamed from: k */
    public CharSequence m18853k() {
        return m18529d();
    }

    /* JADX INFO: renamed from: l */
    public int m18854l() {
        return this.f17159m;
    }

    /* JADX INFO: renamed from: m */
    public int m18855m() {
        return this.f17157k;
    }

    /* JADX INFO: renamed from: n */
    public CharSequence m18856n() {
        return this.f17154h;
    }

    /* JADX INFO: renamed from: o */
    public int m18857o() {
        return this.f17158l;
    }

    /* JADX INFO: renamed from: p */
    public CharSequence m18858p() {
        return this.f17153g;
    }

    /* JADX INFO: renamed from: q */
    public int m18859q() {
        return this.f17156j;
    }

    /* JADX INFO: renamed from: r */
    public List m18860r() {
        return this.f17162p;
    }

    /* JADX INFO: renamed from: s */
    public CharSequence m18861s() {
        return m18528c();
    }

    /* JADX INFO: renamed from: t */
    public boolean m18862t() {
        return this.f17155i == 3;
    }

    /* JADX INFO: renamed from: u */
    public boolean m18863u() {
        return (this.f17152f & 2) == 2;
    }

    /* JADX INFO: renamed from: v */
    public boolean m18864v() {
        return (this.f17152f & 4) == 4;
    }

    /* JADX INFO: renamed from: w */
    public boolean m18865w() {
        return this.f17162p != null;
    }

    /* JADX INFO: renamed from: x */
    public boolean m18866x() {
        int i8 = this.f17155i;
        return i8 == 1 || i8 == 2;
    }

    /* JADX INFO: renamed from: y */
    public boolean m18867y() {
        return (this.f17152f & 8) == 8;
    }

    /* JADX INFO: renamed from: z */
    public final boolean m18868z() {
        return (this.f17152f & 64) == 64;
    }
}
