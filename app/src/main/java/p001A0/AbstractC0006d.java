package p001A0;

import android.os.Bundle;
import android.text.Spannable;
import android.text.Spanned;
import java.util.ArrayList;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: A0.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0006d {

    /* JADX INFO: renamed from: a */
    private static final String f81a = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: b */
    private static final String f82b = AbstractC0144e0.m337I0(1);

    /* JADX INFO: renamed from: c */
    private static final String f83c = AbstractC0144e0.m337I0(2);

    /* JADX INFO: renamed from: d */
    private static final String f84d = AbstractC0144e0.m337I0(3);

    /* JADX INFO: renamed from: e */
    private static final String f85e = AbstractC0144e0.m337I0(4);

    /* JADX INFO: renamed from: a */
    public static ArrayList m25a(Spanned spanned) {
        ArrayList arrayList = new ArrayList();
        for (C0009g c0009g : (C0009g[]) spanned.getSpans(0, spanned.length(), C0009g.class)) {
            arrayList.add(m26b(spanned, c0009g, 1, c0009g.m29b()));
        }
        for (C0011i c0011i : (C0011i[]) spanned.getSpans(0, spanned.length(), C0011i.class)) {
            arrayList.add(m26b(spanned, c0011i, 2, c0011i.m34b()));
        }
        for (C0007e c0007e : (C0007e[]) spanned.getSpans(0, spanned.length(), C0007e.class)) {
            arrayList.add(m26b(spanned, c0007e, 3, null));
        }
        for (C0012j c0012j : (C0012j[]) spanned.getSpans(0, spanned.length(), C0012j.class)) {
            arrayList.add(m26b(spanned, c0012j, 4, c0012j.m36b()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private static Bundle m26b(Spanned spanned, Object obj, int i8, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f81a, spanned.getSpanStart(obj));
        bundle2.putInt(f82b, spanned.getSpanEnd(obj));
        bundle2.putInt(f83c, spanned.getSpanFlags(obj));
        bundle2.putInt(f84d, i8);
        if (bundle != null) {
            bundle2.putBundle(f85e, bundle);
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: c */
    public static void m27c(Bundle bundle, Spannable spannable) {
        int i8 = bundle.getInt(f81a);
        int i9 = bundle.getInt(f82b);
        int i10 = bundle.getInt(f83c);
        int i11 = bundle.getInt(f84d, -1);
        Bundle bundle2 = bundle.getBundle(f85e);
        if (i11 == 1) {
            spannable.setSpan(C0009g.m28a((Bundle) AbstractC1315o.m5662p(bundle2)), i8, i9, i10);
            return;
        }
        if (i11 == 2) {
            spannable.setSpan(C0011i.m33a((Bundle) AbstractC1315o.m5662p(bundle2)), i8, i9, i10);
        } else if (i11 == 3) {
            spannable.setSpan(new C0007e(), i8, i9, i10);
        } else {
            if (i11 != 4) {
                return;
            }
            spannable.setSpan(C0012j.m35a((Bundle) AbstractC1315o.m5662p(bundle2)), i8, i9, i10);
        }
    }
}
