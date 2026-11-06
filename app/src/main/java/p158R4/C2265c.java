package p158R4;

import android.content.Context;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p176T4.InterfaceC2457a;
import p432u5.InterfaceC7433b;

/* JADX INFO: renamed from: R4.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2265c {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7433b f9584a;

    /* JADX INFO: renamed from: b */
    private final String f9585b;

    /* JADX INFO: renamed from: c */
    private Integer f9586c = null;

    public C2265c(Context context, InterfaceC7433b interfaceC7433b, String str) {
        this.f9584a = interfaceC7433b;
        this.f9585b = str;
    }

    /* JADX INFO: renamed from: a */
    private void m10651a(InterfaceC2457a.c cVar) {
        ((InterfaceC2457a) this.f9584a.get()).mo11554c(cVar);
    }

    /* JADX INFO: renamed from: b */
    private void m10652b(List list) {
        ArrayDeque arrayDeque = new ArrayDeque(m10655f());
        int iM10658i = m10658i();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2264b c2264b = (C2264b) it.next();
            while (arrayDeque.size() >= iM10658i) {
                m10659k(((InterfaceC2457a.c) arrayDeque.pollFirst()).f10387b);
            }
            InterfaceC2457a.c cVarM10650f = c2264b.m10650f(this.f9585b);
            m10651a(cVarM10650f);
            arrayDeque.offer(cVarM10650f);
        }
    }

    /* JADX INFO: renamed from: c */
    private static List m10653c(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C2264b.m10645b((Map) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    private boolean m10654d(List list, C2264b c2264b) {
        String strM10647c = c2264b.m10647c();
        String strM10649e = c2264b.m10649e();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2264b c2264b2 = (C2264b) it.next();
            if (c2264b2.m10647c().equals(strM10647c) && c2264b2.m10649e().equals(strM10649e)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private List m10655f() {
        return ((InterfaceC2457a) this.f9584a.get()).mo11557f(this.f9585b, "");
    }

    /* JADX INFO: renamed from: g */
    private ArrayList m10656g(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2264b c2264b = (C2264b) it.next();
            if (!m10654d(list2, c2264b)) {
                arrayList.add(c2264b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    private ArrayList m10657h(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C2264b c2264b = (C2264b) it.next();
            if (!m10654d(list2, c2264b)) {
                arrayList.add(c2264b.m10650f(this.f9585b));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    private int m10658i() {
        if (this.f9586c == null) {
            this.f9586c = Integer.valueOf(((InterfaceC2457a) this.f9584a.get()).mo11556e(this.f9585b));
        }
        return this.f9586c.intValue();
    }

    /* JADX INFO: renamed from: k */
    private void m10659k(String str) {
        ((InterfaceC2457a) this.f9584a.get()).clearConditionalUserProperty(str, null, null);
    }

    /* JADX INFO: renamed from: l */
    private void m10660l(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            m10659k(((InterfaceC2457a.c) it.next()).f10387b);
        }
    }

    /* JADX INFO: renamed from: n */
    private void m10661n(List list) throws C2263a {
        if (list.isEmpty()) {
            m10664j();
            return;
        }
        List listM10663e = m10663e();
        m10660l(m10657h(listM10663e, list));
        m10652b(m10656g(list, listM10663e));
    }

    /* JADX INFO: renamed from: o */
    private void m10662o() throws C2263a {
        if (this.f9584a.get() == null) {
            throw new C2263a("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
        }
    }

    /* JADX INFO: renamed from: e */
    public List m10663e() throws C2263a {
        m10662o();
        List listM10655f = m10655f();
        ArrayList arrayList = new ArrayList();
        Iterator it = listM10655f.iterator();
        while (it.hasNext()) {
            arrayList.add(C2264b.m10644a((InterfaceC2457a.c) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public void m10664j() throws C2263a {
        m10662o();
        m10660l(m10655f());
    }

    /* JADX INFO: renamed from: m */
    public void m10665m(List list) throws C2263a {
        m10662o();
        if (list == null) {
            throw new IllegalArgumentException("The replacementExperiments list is null.");
        }
        m10661n(m10653c(list));
    }
}
