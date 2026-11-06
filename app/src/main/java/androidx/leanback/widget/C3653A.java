package androidx.leanback.widget;

import android.util.Pair;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.leanback.widget.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3653A {

    /* JADX INFO: renamed from: a */
    ArrayList f16382a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private boolean f16383b;

    /* JADX INFO: renamed from: c */
    private C3774z.h f16384c;

    /* JADX INFO: renamed from: i */
    private void m17941i(C3661D.h hVar, TextView textView) {
        C3772y c3772yM18026O = hVar.m18026O();
        if (textView == hVar.m18027P()) {
            if (c3772yM18026O.m18856n() != null) {
                c3772yM18026O.m18848M(textView.getText());
                return;
            } else {
                c3772yM18026O.m18847L(textView.getText());
                return;
            }
        }
        if (textView == hVar.m18031T()) {
            if (c3772yM18026O.m18858p() != null) {
                c3772yM18026O.m18849N(textView.getText());
            } else {
                c3772yM18026O.m18850P(textView.getText());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17942a(C3774z c3774z, C3774z c3774z2) {
        this.f16382a.add(new Pair(c3774z, c3774z2));
        if (c3774z != null) {
            c3774z.f17196m = this;
        }
        if (c3774z2 != null) {
            c3774z2.f17196m = this;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m17943b(View view) {
        if (this.f16383b) {
            this.f16383b = false;
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            this.f16384c.mo17795d();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m17944c(C3774z c3774z, TextView textView) {
        C3661D.h hVarM18885N = c3774z.m18885N(textView);
        m17941i(hVarM18885N, textView);
        c3774z.m18891T(hVarM18885N);
        long jMo17792a = this.f16384c.mo17792a(hVarM18885N.m18026O());
        boolean zM17946e = false;
        c3774z.m18887P().m17997P(hVarM18885N, false);
        if (jMo17792a != -3 && jMo17792a != hVarM18885N.m18026O().m18527b()) {
            zM17946e = m17946e(c3774z, hVarM18885N.m18026O(), jMo17792a);
        }
        if (zM17946e) {
            return;
        }
        m17943b(textView);
        hVarM18885N.f18936n.requestFocus();
    }

    /* JADX INFO: renamed from: d */
    public void m17945d(C3774z c3774z, TextView textView) {
        C3661D.h hVarM18885N = c3774z.m18885N(textView);
        m17941i(hVarM18885N, textView);
        this.f16384c.mo17794c(hVarM18885N.m18026O());
        c3774z.m18887P().m17997P(hVarM18885N, false);
        m17943b(textView);
        hVarM18885N.f18936n.requestFocus();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0011 A[LOOP:0: B:9:0x0012->B:8:0x0011, LOOP_END] */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0012, code lost:
    
        r8 = 0;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean m17946e(androidx.leanback.widget.C3774z r7, androidx.leanback.widget.C3772y r8, long r9) {
        /*
            r6 = this;
            r0 = -2
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L11
            int r8 = r7.m18890S(r8)
            if (r8 >= 0) goto Lf
            return r2
        Lf:
            int r8 = r8 + r1
            goto L12
        L11:
            r8 = r2
        L12:
            int r3 = r7.m18886O()
            if (r0 != 0) goto L27
        L18:
            if (r8 >= r3) goto L38
            androidx.leanback.widget.y r4 = r7.m18888Q(r8)
            boolean r4 = r4.m18841E()
            if (r4 != 0) goto L38
            int r8 = r8 + 1
            goto L18
        L27:
            if (r8 >= r3) goto L38
            androidx.leanback.widget.y r4 = r7.m18888Q(r8)
            long r4 = r4.m18527b()
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r4 == 0) goto L38
            int r8 = r8 + 1
            goto L27
        L38:
            if (r8 >= r3) goto L64
            androidx.leanback.widget.D r9 = r7.m18887P()
            androidx.leanback.widget.VerticalGridView r9 = r9.m18003c()
            androidx.recyclerview.widget.RecyclerView$F r8 = r9.m20933e0(r8)
            androidx.leanback.widget.D$h r8 = (androidx.leanback.widget.C3661D.h) r8
            if (r8 == 0) goto L63
            androidx.leanback.widget.y r9 = r8.m18026O()
            boolean r9 = r9.m18866x()
            if (r9 == 0) goto L58
            r6.m17948g(r7, r8)
            goto L62
        L58:
            android.view.View r7 = r8.f18936n
            r6.m17943b(r7)
            android.view.View r7 = r8.f18936n
            r7.requestFocus()
        L62:
            return r1
        L63:
            return r2
        L64:
            androidx.leanback.widget.z r7 = r6.m17947f(r7)
            if (r7 != 0) goto L11
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.leanback.widget.C3653A.m17946e(androidx.leanback.widget.z, androidx.leanback.widget.y, long):boolean");
    }

    /* JADX INFO: renamed from: f */
    public C3774z m17947f(C3774z c3774z) {
        for (int i8 = 0; i8 < this.f16382a.size(); i8++) {
            Pair pair = (Pair) this.f16382a.get(i8);
            if (pair.first == c3774z) {
                return (C3774z) pair.second;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public void m17948g(C3774z c3774z, C3661D.h hVar) {
        c3774z.m18887P().m17997P(hVar, true);
        View viewM18030S = hVar.m18030S();
        if (viewM18030S == null || !hVar.m18033V()) {
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) viewM18030S.getContext().getSystemService("input_method");
        viewM18030S.setFocusable(true);
        viewM18030S.requestFocus();
        inputMethodManager.showSoftInput(viewM18030S, 0);
        if (this.f16383b) {
            return;
        }
        this.f16383b = true;
        this.f16384c.mo17793b();
    }

    /* JADX INFO: renamed from: h */
    public void m17949h(C3774z.h hVar) {
        this.f16384c = hVar;
    }
}
