package androidx.leanback.widget;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import java.util.Map;
import p408s.C7171k;

/* JADX INFO: renamed from: androidx.leanback.widget.G0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3668G0 {

    /* JADX INFO: renamed from: a */
    private int f16477a = 0;

    /* JADX INFO: renamed from: b */
    private int f16478b = 100;

    /* JADX INFO: renamed from: c */
    private C7171k f16479c;

    C3668G0() {
    }

    /* JADX INFO: renamed from: a */
    private void m18057a() {
        int i8 = this.f16477a;
        if (i8 == 2) {
            if (this.f16478b <= 0) {
                throw new IllegalArgumentException();
            }
            C7171k c7171k = this.f16479c;
            if (c7171k == null || c7171k.m33844e() != this.f16478b) {
                this.f16479c = new C7171k(this.f16478b);
                return;
            }
            return;
        }
        if (i8 != 3 && i8 != 1) {
            this.f16479c = null;
            return;
        }
        C7171k c7171k2 = this.f16479c;
        if (c7171k2 == null || c7171k2.m33844e() != Integer.MAX_VALUE) {
            this.f16479c = new C7171k(Integer.MAX_VALUE);
        }
    }

    /* JADX INFO: renamed from: e */
    static String m18058e(int i8) {
        return Integer.toString(i8);
    }

    /* JADX INFO: renamed from: l */
    private void m18059l(View view, int i8) {
        if (this.f16479c != null) {
            String strM18058e = m18058e(i8);
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            view.saveHierarchyState(sparseArray);
            this.f16479c.m33845f(strM18058e, sparseArray);
        }
    }

    /* JADX INFO: renamed from: b */
    void m18060b() {
        C7171k c7171k = this.f16479c;
        if (c7171k != null) {
            c7171k.m33842c();
        }
    }

    /* JADX INFO: renamed from: c */
    int m18061c() {
        return this.f16478b;
    }

    /* JADX INFO: renamed from: d */
    int m18062d() {
        return this.f16477a;
    }

    /* JADX INFO: renamed from: f */
    void m18063f(Bundle bundle) {
        C7171k c7171k = this.f16479c;
        if (c7171k == null || bundle == null) {
            return;
        }
        c7171k.m33842c();
        for (String str : bundle.keySet()) {
            this.f16479c.m33845f(str, bundle.getSparseParcelableArray(str));
        }
    }

    /* JADX INFO: renamed from: g */
    void m18064g(View view, int i8) {
        if (this.f16479c != null) {
            SparseArray<Parcelable> sparseArray = (SparseArray) this.f16479c.m33846g(m18058e(i8));
            if (sparseArray != null) {
                view.restoreHierarchyState(sparseArray);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    void m18065h(int i8) {
        C7171k c7171k = this.f16479c;
        if (c7171k == null || c7171k.m33847i() == 0) {
            return;
        }
        this.f16479c.m33846g(m18058e(i8));
    }

    /* JADX INFO: renamed from: i */
    Bundle m18066i() {
        C7171k c7171k = this.f16479c;
        if (c7171k == null || c7171k.m33847i() == 0) {
            return null;
        }
        Map mapM33849k = this.f16479c.m33849k();
        Bundle bundle = new Bundle();
        for (Map.Entry entry : mapM33849k.entrySet()) {
            bundle.putSparseParcelableArray((String) entry.getKey(), (SparseArray) entry.getValue());
        }
        return bundle;
    }

    /* JADX INFO: renamed from: j */
    void m18067j(View view, int i8) {
        int i9 = this.f16477a;
        if (i9 == 1) {
            m18065h(i8);
        } else if (i9 == 2 || i9 == 3) {
            m18059l(view, i8);
        }
    }

    /* JADX INFO: renamed from: k */
    Bundle m18068k(Bundle bundle, View view, int i8) {
        if (this.f16477a != 0) {
            String strM18058e = m18058e(i8);
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            view.saveHierarchyState(sparseArray);
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray(strM18058e, sparseArray);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: m */
    void m18069m(int i8) {
        this.f16478b = i8;
        m18057a();
    }

    /* JADX INFO: renamed from: n */
    void m18070n(int i8) {
        this.f16477a = i8;
        m18057a();
    }
}
