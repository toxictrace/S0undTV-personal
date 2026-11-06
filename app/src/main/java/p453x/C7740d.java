package p453x;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p426u.C7408c;
import p426u.C7414i;
import p462y.AbstractC7835i;
import p462y.C7841o;

/* JADX INFO: renamed from: x.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7740d {

    /* JADX INFO: renamed from: b */
    private int f33337b;

    /* JADX INFO: renamed from: c */
    private boolean f33338c;

    /* JADX INFO: renamed from: d */
    public final C7741e f33339d;

    /* JADX INFO: renamed from: e */
    public final a f33340e;

    /* JADX INFO: renamed from: f */
    public C7740d f33341f;

    /* JADX INFO: renamed from: i */
    C7414i f33344i;

    /* JADX INFO: renamed from: a */
    private HashSet f33336a = null;

    /* JADX INFO: renamed from: g */
    public int f33342g = 0;

    /* JADX INFO: renamed from: h */
    int f33343h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: x.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public C7740d(C7741e c7741e, a aVar) {
        this.f33339d = c7741e;
        this.f33340e = aVar;
    }

    /* JADX INFO: renamed from: a */
    public boolean m35648a(C7740d c7740d, int i8) {
        return m35649b(c7740d, i8, Integer.MIN_VALUE, false);
    }

    /* JADX INFO: renamed from: b */
    public boolean m35649b(C7740d c7740d, int i8, int i9, boolean z8) {
        if (c7740d == null) {
            m35664q();
            return true;
        }
        if (!z8 && !m35663p(c7740d)) {
            return false;
        }
        this.f33341f = c7740d;
        if (c7740d.f33336a == null) {
            c7740d.f33336a = new HashSet();
        }
        HashSet hashSet = this.f33341f.f33336a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f33342g = i8;
        this.f33343h = i9;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public void m35650c(int i8, ArrayList arrayList, C7841o c7841o) {
        HashSet hashSet = this.f33336a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                AbstractC7835i.m36563a(((C7740d) it.next()).f33339d, i8, arrayList, c7841o);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public HashSet m35651d() {
        return this.f33336a;
    }

    /* JADX INFO: renamed from: e */
    public int m35652e() {
        if (this.f33338c) {
            return this.f33337b;
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public int m35653f() {
        C7740d c7740d;
        if (this.f33339d.m35718V() == 8) {
            return 0;
        }
        return (this.f33343h == Integer.MIN_VALUE || (c7740d = this.f33341f) == null || c7740d.f33339d.m35718V() != 8) ? this.f33342g : this.f33343h;
    }

    /* JADX INFO: renamed from: g */
    public final C7740d m35654g() {
        switch (this.f33340e) {
            case NONE:
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
                return null;
            case LEFT:
                return this.f33339d.f33382Q;
            case TOP:
                return this.f33339d.f33383R;
            case RIGHT:
                return this.f33339d.f33380O;
            case BOTTOM:
                return this.f33339d.f33381P;
            default:
                throw new AssertionError(this.f33340e.name());
        }
    }

    /* JADX INFO: renamed from: h */
    public C7741e m35655h() {
        return this.f33339d;
    }

    /* JADX INFO: renamed from: i */
    public C7414i m35656i() {
        return this.f33344i;
    }

    /* JADX INFO: renamed from: j */
    public C7740d m35657j() {
        return this.f33341f;
    }

    /* JADX INFO: renamed from: k */
    public a m35658k() {
        return this.f33340e;
    }

    /* JADX INFO: renamed from: l */
    public boolean m35659l() {
        HashSet hashSet = this.f33336a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((C7740d) it.next()).m35654g().m35662o()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public boolean m35660m() {
        HashSet hashSet = this.f33336a;
        return hashSet != null && hashSet.size() > 0;
    }

    /* JADX INFO: renamed from: n */
    public boolean m35661n() {
        return this.f33338c;
    }

    /* JADX INFO: renamed from: o */
    public boolean m35662o() {
        return this.f33341f != null;
    }

    /* JADX INFO: renamed from: p */
    public boolean m35663p(C7740d c7740d) {
        if (c7740d == null) {
            return false;
        }
        a aVarM35658k = c7740d.m35658k();
        a aVar = this.f33340e;
        if (aVarM35658k == aVar) {
            return aVar != a.BASELINE || (c7740d.m35655h().m35726Z() && m35655h().m35726Z());
        }
        switch (aVar) {
            case NONE:
            case CENTER_X:
            case CENTER_Y:
                return false;
            case LEFT:
            case RIGHT:
                boolean z8 = aVarM35658k == a.LEFT || aVarM35658k == a.RIGHT;
                if (c7740d.m35655h() instanceof C7744h) {
                    return z8 || aVarM35658k == a.CENTER_X;
                }
                return z8;
            case TOP:
            case BOTTOM:
                boolean z9 = aVarM35658k == a.TOP || aVarM35658k == a.BOTTOM;
                if (c7740d.m35655h() instanceof C7744h) {
                    return z9 || aVarM35658k == a.CENTER_Y;
                }
                return z9;
            case BASELINE:
                return (aVarM35658k == a.LEFT || aVarM35658k == a.RIGHT) ? false : true;
            case CENTER:
                return (aVarM35658k == a.BASELINE || aVarM35658k == a.CENTER_X || aVarM35658k == a.CENTER_Y) ? false : true;
            default:
                throw new AssertionError(this.f33340e.name());
        }
    }

    /* JADX INFO: renamed from: q */
    public void m35664q() {
        HashSet hashSet;
        C7740d c7740d = this.f33341f;
        if (c7740d != null && (hashSet = c7740d.f33336a) != null) {
            hashSet.remove(this);
            if (this.f33341f.f33336a.size() == 0) {
                this.f33341f.f33336a = null;
            }
        }
        this.f33336a = null;
        this.f33341f = null;
        this.f33342g = 0;
        this.f33343h = Integer.MIN_VALUE;
        this.f33338c = false;
        this.f33337b = 0;
    }

    /* JADX INFO: renamed from: r */
    public void m35665r() {
        this.f33338c = false;
        this.f33337b = 0;
    }

    /* JADX INFO: renamed from: s */
    public void m35666s(C7408c c7408c) {
        C7414i c7414i = this.f33344i;
        if (c7414i == null) {
            this.f33344i = new C7414i(C7414i.a.UNRESTRICTED, null);
        } else {
            c7414i.m34922k();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m35667t(int i8) {
        this.f33337b = i8;
        this.f33338c = true;
    }

    public String toString() {
        return this.f33339d.m35774t() + ":" + this.f33340e.toString();
    }

    /* JADX INFO: renamed from: u */
    public void m35668u(int i8) {
        if (m35662o()) {
            this.f33343h = i8;
        }
    }
}
