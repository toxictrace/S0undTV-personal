package p180U;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import p135P.AbstractC1899g0;
import p135P.AbstractC1901h0;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: U.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2503a {

    /* JADX INFO: renamed from: a */
    private static final int f10680a = AbstractC2505c.f10684b;

    /* JADX INFO: renamed from: b */
    private static final int f10681b = AbstractC2505c.f10683a;

    /* JADX INFO: renamed from: a */
    public static final void m11955a(View view) {
        AbstractC6232n.m31003e(view, "<this>");
        Iterator it = AbstractC1901h0.m9149a(view).iterator();
        while (it.hasNext()) {
            m11957c((View) it.next()).m11959a();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m11956b(ViewGroup viewGroup) {
        AbstractC6232n.m31003e(viewGroup, "<this>");
        Iterator it = AbstractC1899g0.m9143a(viewGroup).iterator();
        while (it.hasNext()) {
            m11957c((View) it.next()).m11959a();
        }
    }

    /* JADX INFO: renamed from: c */
    private static final C2504b m11957c(View view) {
        int i8 = f10680a;
        C2504b c2504b = (C2504b) view.getTag(i8);
        if (c2504b != null) {
            return c2504b;
        }
        C2504b c2504b2 = new C2504b();
        view.setTag(i8, c2504b2);
        return c2504b2;
    }

    /* JADX INFO: renamed from: d */
    public static final void m11958d(View view, boolean z8) {
        AbstractC6232n.m31003e(view, "<this>");
        view.setTag(f10681b, Boolean.valueOf(z8));
    }
}
