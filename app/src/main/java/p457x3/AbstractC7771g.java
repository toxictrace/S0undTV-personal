package p457x3;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p013B3.InterfaceC0182b;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6232n;
import p448w3.C7724i;
import p475z3.C7998b;

/* JADX INFO: renamed from: x3.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7771g {

    /* JADX INFO: renamed from: a */
    private final List f33678a;

    /* JADX INFO: renamed from: b */
    private float f33679b;

    /* JADX INFO: renamed from: c */
    private float f33680c;

    /* JADX INFO: renamed from: d */
    private float f33681d;

    /* JADX INFO: renamed from: e */
    private float f33682e;

    /* JADX INFO: renamed from: f */
    private float f33683f;

    /* JADX INFO: renamed from: g */
    private float f33684g;

    /* JADX INFO: renamed from: h */
    private float f33685h;

    /* JADX INFO: renamed from: i */
    private float f33686i;

    public AbstractC7771g(List list) {
        AbstractC6232n.m31003e(list, "dataSets");
        List list2 = list instanceof ArrayList ? (ArrayList) list : null;
        this.f33678a = list2 == null ? AbstractC2370p.m11091m0(list) : list2;
        this.f33679b = -3.4028235E38f;
        this.f33680c = Float.MAX_VALUE;
        this.f33681d = -3.4028235E38f;
        this.f33682e = Float.MAX_VALUE;
        this.f33683f = -3.4028235E38f;
        this.f33684g = Float.MAX_VALUE;
        this.f33685h = -3.4028235E38f;
        this.f33686i = Float.MAX_VALUE;
        m36059s();
    }

    /* JADX INFO: renamed from: a */
    public final void m36041a(InterfaceC0182b interfaceC0182b) {
        if (interfaceC0182b == null) {
            return;
        }
        m36044d(interfaceC0182b);
        this.f33678a.add(interfaceC0182b);
    }

    /* JADX INFO: renamed from: b */
    public final void m36042b(C7773i c7773i, int i8) {
        AbstractC6232n.m31003e(c7773i, "e");
        if (this.f33678a.size() <= i8 || i8 < 0) {
            Log.e("addEntry", "Cannot add Entry<*> because dataSetIndex too high or too low.");
            return;
        }
        Object obj = this.f33678a.get(i8);
        AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type com.github.mikephil.charting.interfaces.datasets.IDataSet<com.github.mikephil.charting.data.Entry<*>>");
        if (((InterfaceC0182b) obj).mo676N(c7773i)) {
            m36044d((InterfaceC0182b) this.f33678a.get(i8));
        }
    }

    /* JADX INFO: renamed from: c */
    protected void m36043c() {
        this.f33679b = -3.4028235E38f;
        this.f33680c = Float.MAX_VALUE;
        this.f33681d = -3.4028235E38f;
        this.f33682e = Float.MAX_VALUE;
        Iterator it = this.f33678a.iterator();
        while (it.hasNext()) {
            m36044d((InterfaceC0182b) it.next());
        }
        this.f33683f = -3.4028235E38f;
        this.f33684g = Float.MAX_VALUE;
        this.f33685h = -3.4028235E38f;
        this.f33686i = Float.MAX_VALUE;
        InterfaceC0182b interfaceC0182bM36051k = m36051k(this.f33678a);
        if (interfaceC0182bM36051k != null) {
            this.f33683f = interfaceC0182bM36051k.mo695k();
            this.f33684g = interfaceC0182bM36051k.mo700u();
            for (InterfaceC0182b interfaceC0182b : this.f33678a) {
                if (interfaceC0182b.mo683V() == C7724i.a.LEFT) {
                    if (interfaceC0182b.mo700u() < this.f33684g) {
                        this.f33684g = interfaceC0182b.mo700u();
                    }
                    if (interfaceC0182b.mo695k() > this.f33683f) {
                        this.f33683f = interfaceC0182b.mo695k();
                    }
                }
            }
        }
        InterfaceC0182b interfaceC0182bM36052l = m36052l(this.f33678a);
        if (interfaceC0182bM36052l != null) {
            this.f33685h = interfaceC0182bM36052l.mo695k();
            this.f33686i = interfaceC0182bM36052l.mo700u();
            for (InterfaceC0182b interfaceC0182b2 : this.f33678a) {
                if (interfaceC0182b2.mo683V() == C7724i.a.RIGHT) {
                    if (interfaceC0182b2.mo700u() < this.f33686i) {
                        this.f33686i = interfaceC0182b2.mo700u();
                    }
                    if (interfaceC0182b2.mo695k() > this.f33685h) {
                        this.f33685h = interfaceC0182b2.mo695k();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    protected final void m36044d(InterfaceC0182b interfaceC0182b) {
        AbstractC6232n.m31003e(interfaceC0182b, "d");
        if (this.f33679b < interfaceC0182b.mo695k()) {
            this.f33679b = interfaceC0182b.mo695k();
        }
        if (this.f33680c > interfaceC0182b.mo700u()) {
            this.f33680c = interfaceC0182b.mo700u();
        }
        if (this.f33681d < interfaceC0182b.mo679Q()) {
            this.f33681d = interfaceC0182b.mo679Q();
        }
        if (this.f33682e > interfaceC0182b.mo694i()) {
            this.f33682e = interfaceC0182b.mo694i();
        }
        if (interfaceC0182b.mo683V() == C7724i.a.LEFT) {
            if (this.f33683f < interfaceC0182b.mo695k()) {
                this.f33683f = interfaceC0182b.mo695k();
            }
            if (this.f33684g > interfaceC0182b.mo700u()) {
                this.f33684g = interfaceC0182b.mo700u();
                return;
            }
            return;
        }
        if (this.f33685h < interfaceC0182b.mo695k()) {
            this.f33685h = interfaceC0182b.mo695k();
        }
        if (this.f33686i > interfaceC0182b.mo700u()) {
            this.f33686i = interfaceC0182b.mo700u();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m36045e(float f9, float f10) {
        Iterator it = this.f33678a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0182b) it.next()).mo677O(f9, f10);
        }
        m36043c();
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC0182b m36046f(int i8) {
        if (i8 < 0 || i8 >= this.f33678a.size()) {
            return null;
        }
        return (InterfaceC0182b) this.f33678a.get(i8);
    }

    /* JADX INFO: renamed from: g */
    public final int m36047g() {
        return this.f33678a.size();
    }

    /* JADX INFO: renamed from: h */
    public final List m36048h() {
        return this.f33678a;
    }

    /* JADX INFO: renamed from: i */
    public final int m36049i() {
        Iterator it = this.f33678a.iterator();
        int iMo685X = 0;
        while (it.hasNext()) {
            iMo685X += ((InterfaceC0182b) it.next()).mo685X();
        }
        return iMo685X;
    }

    /* JADX INFO: renamed from: j */
    public C7773i m36050j(C7998b c7998b) {
        AbstractC6232n.m31003e(c7998b, "highlight");
        int size = this.f33678a.size();
        int iM37504c = c7998b.m37504c();
        if (iM37504c < 0 || iM37504c >= size) {
            return null;
        }
        return InterfaceC0182b.a.m703a((InterfaceC0182b) this.f33678a.get(c7998b.m37504c()), c7998b.m37505d(), c7998b.m37507f(), null, 4, null);
    }

    /* JADX INFO: renamed from: k */
    protected final InterfaceC0182b m36051k(List list) {
        Object next;
        AbstractC6232n.m31003e(list, "sets");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((InterfaceC0182b) next).mo683V() == C7724i.a.LEFT) {
                return (InterfaceC0182b) next;
            }
        }
        next = null;
        return (InterfaceC0182b) next;
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC0182b m36052l(List list) {
        Object next;
        AbstractC6232n.m31003e(list, "sets");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((InterfaceC0182b) next).mo683V() == C7724i.a.RIGHT) {
                return (InterfaceC0182b) next;
            }
        }
        next = null;
        return (InterfaceC0182b) next;
    }

    /* JADX INFO: renamed from: m */
    public final float m36053m() {
        return this.f33681d;
    }

    /* JADX INFO: renamed from: n */
    public final float m36054n() {
        return this.f33682e;
    }

    /* JADX INFO: renamed from: o */
    public final float m36055o() {
        return this.f33679b;
    }

    /* JADX INFO: renamed from: p */
    public final float m36056p(C7724i.a aVar) {
        AbstractC6232n.m31003e(aVar, "axis");
        if (aVar == C7724i.a.LEFT) {
            float f9 = this.f33683f;
            return f9 == -3.4028235E38f ? this.f33685h : f9;
        }
        float f10 = this.f33685h;
        return f10 == -3.4028235E38f ? this.f33683f : f10;
    }

    /* JADX INFO: renamed from: q */
    public final float m36057q() {
        return this.f33680c;
    }

    /* JADX INFO: renamed from: r */
    public final float m36058r(C7724i.a aVar) {
        AbstractC6232n.m31003e(aVar, "axis");
        if (aVar == C7724i.a.LEFT) {
            float f9 = this.f33684g;
            return f9 == Float.MAX_VALUE ? this.f33686i : f9;
        }
        float f10 = this.f33686i;
        return f10 == Float.MAX_VALUE ? this.f33684g : f10;
    }

    /* JADX INFO: renamed from: s */
    public void m36059s() {
        m36043c();
    }

    public AbstractC7771g() {
        this(new ArrayList());
    }
}
