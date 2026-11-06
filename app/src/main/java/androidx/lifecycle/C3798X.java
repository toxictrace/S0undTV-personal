package androidx.lifecycle;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p169S6.AbstractC2345G;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6215C;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6804a;

/* JADX INFO: renamed from: androidx.lifecycle.X */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3798X {

    /* JADX INFO: renamed from: a */
    private final Map f17267a = new LinkedHashMap();

    /* JADX INFO: renamed from: a */
    public final void m18975a() {
        Map mapS = AbstractC2345G.m10934s(this.f17267a);
        this.f17267a.clear();
        Iterator it = mapS.values().iterator();
        while (it.hasNext()) {
            ((AbstractC3795U) it.next()).m18958b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC3795U m18976b(Object obj) {
        return (AbstractC3795U) this.f17267a.get(obj);
    }

    /* JADX INFO: renamed from: c */
    public final Set m18977c() {
        return AbstractC2370p.m11093o0(this.f17267a.keySet());
    }

    /* JADX INFO: renamed from: d */
    public final void m18978d(Object obj, AbstractC3795U abstractC3795U) {
        AbstractC6232n.m31003e(abstractC3795U, "viewModel");
        AbstractC3795U abstractC3795U2 = (AbstractC3795U) this.f17267a.put(obj, abstractC3795U);
        if (abstractC3795U2 != null) {
            abstractC3795U2.m18958b();
        }
    }

    public String toString() {
        String strMo30987b = AbstractC6215C.m30953b(getClass()).mo30987b();
        if (strMo30987b == null) {
            strMo30987b = "ViewModelStore";
        }
        String string = Integer.toString(hashCode(), AbstractC6804a.m32564a(16));
        AbstractC6232n.m31002d(string, "toString(...)");
        return strMo30987b + "@" + string + "(keys=" + m18977c() + ")";
    }
}
