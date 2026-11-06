package p135P;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: P.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1843G {

    /* JADX INFO: renamed from: a */
    private int f8134a;

    /* JADX INFO: renamed from: b */
    private int f8135b;

    public C1843G(ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: a */
    public int m8889a() {
        return this.f8134a | this.f8135b;
    }

    /* JADX INFO: renamed from: b */
    public void m8890b(View view, View view2, int i8) {
        m8891c(view, view2, i8, 0);
    }

    /* JADX INFO: renamed from: c */
    public void m8891c(View view, View view2, int i8, int i9) {
        if (i9 == 1) {
            this.f8135b = i8;
        } else {
            this.f8134a = i8;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m8892d(View view, int i8) {
        if (i8 == 1) {
            this.f8135b = 0;
        } else {
            this.f8134a = 0;
        }
    }
}
