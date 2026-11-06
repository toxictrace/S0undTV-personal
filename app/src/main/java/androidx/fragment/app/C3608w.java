package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: androidx.fragment.app.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3608w {

    /* JADX INFO: renamed from: a */
    private final ArrayList f15871a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final HashMap f15872b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final HashMap f15873c = new HashMap();

    /* JADX INFO: renamed from: d */
    private C3605t f15874d;

    C3608w() {
    }

    /* JADX INFO: renamed from: A */
    void m17490A(C3605t c3605t) {
        this.f15874d = c3605t;
    }

    /* JADX INFO: renamed from: B */
    Bundle m17491B(String str, Bundle bundle) {
        return bundle != null ? (Bundle) this.f15873c.put(str, bundle) : (Bundle) this.f15873c.remove(str);
    }

    /* JADX INFO: renamed from: a */
    void m17492a(ComponentCallbacksC3594i componentCallbacksC3594i) {
        if (this.f15871a.contains(componentCallbacksC3594i)) {
            throw new IllegalStateException("Fragment already added: " + componentCallbacksC3594i);
        }
        synchronized (this.f15871a) {
            this.f15871a.add(componentCallbacksC3594i);
        }
        componentCallbacksC3594i.f15709y = true;
    }

    /* JADX INFO: renamed from: b */
    void m17493b() {
        this.f15872b.values().removeAll(Collections.singleton(null));
    }

    /* JADX INFO: renamed from: c */
    boolean m17494c(String str) {
        return this.f15872b.get(str) != null;
    }

    /* JADX INFO: renamed from: d */
    void m17495d(int i8) {
        for (C3607v c3607v : this.f15872b.values()) {
            if (c3607v != null) {
                c3607v.m17487s(i8);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    void m17496e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f15872b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (C3607v c3607v : this.f15872b.values()) {
                printWriter.print(str);
                if (c3607v != null) {
                    ComponentCallbacksC3594i componentCallbacksC3594iM17480k = c3607v.m17480k();
                    printWriter.println(componentCallbacksC3594iM17480k);
                    componentCallbacksC3594iM17480k.mo14121r(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f15871a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i8 = 0; i8 < size; i8++) {
                ComponentCallbacksC3594i componentCallbacksC3594i = (ComponentCallbacksC3594i) this.f15871a.get(i8);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i8);
                printWriter.print(": ");
                printWriter.println(componentCallbacksC3594i.toString());
            }
        }
    }

    /* JADX INFO: renamed from: f */
    ComponentCallbacksC3594i m17497f(String str) {
        C3607v c3607v = (C3607v) this.f15872b.get(str);
        if (c3607v != null) {
            return c3607v.m17480k();
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    ComponentCallbacksC3594i m17498g(int i8) {
        for (int size = this.f15871a.size() - 1; size >= 0; size--) {
            ComponentCallbacksC3594i componentCallbacksC3594i = (ComponentCallbacksC3594i) this.f15871a.get(size);
            if (componentCallbacksC3594i != null && componentCallbacksC3594i.f15667K == i8) {
                return componentCallbacksC3594i;
            }
        }
        for (C3607v c3607v : this.f15872b.values()) {
            if (c3607v != null) {
                ComponentCallbacksC3594i componentCallbacksC3594iM17480k = c3607v.m17480k();
                if (componentCallbacksC3594iM17480k.f15667K == i8) {
                    return componentCallbacksC3594iM17480k;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    ComponentCallbacksC3594i m17499h(String str) {
        if (str != null) {
            for (int size = this.f15871a.size() - 1; size >= 0; size--) {
                ComponentCallbacksC3594i componentCallbacksC3594i = (ComponentCallbacksC3594i) this.f15871a.get(size);
                if (componentCallbacksC3594i != null && str.equals(componentCallbacksC3594i.f15669M)) {
                    return componentCallbacksC3594i;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (C3607v c3607v : this.f15872b.values()) {
            if (c3607v != null) {
                ComponentCallbacksC3594i componentCallbacksC3594iM17480k = c3607v.m17480k();
                if (str.equals(componentCallbacksC3594iM17480k.f15669M)) {
                    return componentCallbacksC3594iM17480k;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    ComponentCallbacksC3594i m17500i(String str) {
        ComponentCallbacksC3594i componentCallbacksC3594iM17238u;
        for (C3607v c3607v : this.f15872b.values()) {
            if (c3607v != null && (componentCallbacksC3594iM17238u = c3607v.m17480k().m17238u(str)) != null) {
                return componentCallbacksC3594iM17238u;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    int m17501j(ComponentCallbacksC3594i componentCallbacksC3594i) {
        View view;
        View view2;
        ViewGroup viewGroup = componentCallbacksC3594i.f15677U;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f15871a.indexOf(componentCallbacksC3594i);
        for (int i8 = iIndexOf - 1; i8 >= 0; i8--) {
            ComponentCallbacksC3594i componentCallbacksC3594i2 = (ComponentCallbacksC3594i) this.f15871a.get(i8);
            if (componentCallbacksC3594i2.f15677U == viewGroup && (view2 = componentCallbacksC3594i2.f15678V) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f15871a.size()) {
                return -1;
            }
            ComponentCallbacksC3594i componentCallbacksC3594i3 = (ComponentCallbacksC3594i) this.f15871a.get(iIndexOf);
            if (componentCallbacksC3594i3.f15677U == viewGroup && (view = componentCallbacksC3594i3.f15678V) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    List m17502k() {
        ArrayList arrayList = new ArrayList();
        for (C3607v c3607v : this.f15872b.values()) {
            if (c3607v != null) {
                arrayList.add(c3607v);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    List m17503l() {
        ArrayList arrayList = new ArrayList();
        for (C3607v c3607v : this.f15872b.values()) {
            if (c3607v != null) {
                arrayList.add(c3607v.m17480k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    HashMap m17504m() {
        return this.f15873c;
    }

    /* JADX INFO: renamed from: n */
    C3607v m17505n(String str) {
        return (C3607v) this.f15872b.get(str);
    }

    /* JADX INFO: renamed from: o */
    List m17506o() {
        ArrayList arrayList;
        if (this.f15871a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f15871a) {
            arrayList = new ArrayList(this.f15871a);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: p */
    C3605t m17507p() {
        return this.f15874d;
    }

    /* JADX INFO: renamed from: q */
    Bundle m17508q(String str) {
        return (Bundle) this.f15873c.get(str);
    }

    /* JADX INFO: renamed from: r */
    void m17509r(C3607v c3607v) {
        ComponentCallbacksC3594i componentCallbacksC3594iM17480k = c3607v.m17480k();
        if (m17494c(componentCallbacksC3594iM17480k.f15703s)) {
            return;
        }
        this.f15872b.put(componentCallbacksC3594iM17480k.f15703s, c3607v);
        if (componentCallbacksC3594iM17480k.f15673Q) {
            if (componentCallbacksC3594iM17480k.f15672P) {
                this.f15874d.m17452e(componentCallbacksC3594iM17480k);
            } else {
                this.f15874d.m17460o(componentCallbacksC3594iM17480k);
            }
            componentCallbacksC3594iM17480k.f15673Q = false;
        }
        if (AbstractC3602q.m17317H0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + componentCallbacksC3594iM17480k);
        }
    }

    /* JADX INFO: renamed from: s */
    void m17510s(C3607v c3607v) {
        ComponentCallbacksC3594i componentCallbacksC3594iM17480k = c3607v.m17480k();
        if (componentCallbacksC3594iM17480k.f15672P) {
            this.f15874d.m17460o(componentCallbacksC3594iM17480k);
        }
        if (this.f15872b.get(componentCallbacksC3594iM17480k.f15703s) == c3607v && ((C3607v) this.f15872b.put(componentCallbacksC3594iM17480k.f15703s, null)) != null && AbstractC3602q.m17317H0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + componentCallbacksC3594iM17480k);
        }
    }

    /* JADX INFO: renamed from: t */
    void m17511t() {
        ArrayList arrayList = this.f15871a;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C3607v c3607v = (C3607v) this.f15872b.get(((ComponentCallbacksC3594i) obj).f15703s);
            if (c3607v != null) {
                c3607v.m17481m();
            }
        }
        for (C3607v c3607v2 : this.f15872b.values()) {
            if (c3607v2 != null) {
                c3607v2.m17481m();
                ComponentCallbacksC3594i componentCallbacksC3594iM17480k = c3607v2.m17480k();
                if (componentCallbacksC3594iM17480k.f15710z && !componentCallbacksC3594iM17480k.m17220l0()) {
                    if (componentCallbacksC3594iM17480k.f15657A && !this.f15873c.containsKey(componentCallbacksC3594iM17480k.f15703s)) {
                        m17491B(componentCallbacksC3594iM17480k.f15703s, c3607v2.m17485q());
                    }
                    m17510s(c3607v2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: u */
    void m17512u(ComponentCallbacksC3594i componentCallbacksC3594i) {
        synchronized (this.f15871a) {
            this.f15871a.remove(componentCallbacksC3594i);
        }
        componentCallbacksC3594i.f15709y = false;
    }

    /* JADX INFO: renamed from: v */
    void m17513v() {
        this.f15872b.clear();
    }

    /* JADX INFO: renamed from: w */
    void m17514w(List list) {
        this.f15871a.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                ComponentCallbacksC3594i componentCallbacksC3594iM17497f = m17497f(str);
                if (componentCallbacksC3594iM17497f == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (AbstractC3602q.m17317H0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + componentCallbacksC3594iM17497f);
                }
                m17492a(componentCallbacksC3594iM17497f);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    void m17515x(HashMap map) {
        this.f15873c.clear();
        this.f15873c.putAll(map);
    }

    /* JADX INFO: renamed from: y */
    ArrayList m17516y() {
        ArrayList arrayList = new ArrayList(this.f15872b.size());
        for (C3607v c3607v : this.f15872b.values()) {
            if (c3607v != null) {
                ComponentCallbacksC3594i componentCallbacksC3594iM17480k = c3607v.m17480k();
                m17491B(componentCallbacksC3594iM17480k.f15703s, c3607v.m17485q());
                arrayList.add(componentCallbacksC3594iM17480k.f15703s);
                if (AbstractC3602q.m17317H0(2)) {
                    Log.v("FragmentManager", "Saved state of " + componentCallbacksC3594iM17480k + ": " + componentCallbacksC3594iM17480k.f15698o);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: z */
    ArrayList m17517z() {
        synchronized (this.f15871a) {
            try {
                if (this.f15871a.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(this.f15871a.size());
                ArrayList arrayList2 = this.f15871a;
                int size = arrayList2.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList2.get(i8);
                    i8++;
                    ComponentCallbacksC3594i componentCallbacksC3594i = (ComponentCallbacksC3594i) obj;
                    arrayList.add(componentCallbacksC3594i.f15703s);
                    if (AbstractC3602q.m17317H0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + componentCallbacksC3594i.f15703s + "): " + componentCallbacksC3594i);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
