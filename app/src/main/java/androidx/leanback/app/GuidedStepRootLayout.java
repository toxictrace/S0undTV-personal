package androidx.leanback.app;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class GuidedStepRootLayout extends LinearLayout {

    /* JADX INFO: renamed from: n */
    private boolean f15922n;

    /* JADX INFO: renamed from: o */
    private boolean f15923o;

    public GuidedStepRootLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15922n = false;
        this.f15923o = false;
    }

    /* JADX INFO: renamed from: a */
    public void m17533a(boolean z8) {
        this.f15923o = z8;
    }

    /* JADX INFO: renamed from: b */
    public void m17534b(boolean z8) {
        this.f15922n = z8;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0027 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0020, code lost:
    
        if (r4.f15922n != false) goto L19;
     */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View focusSearch(android.view.View r5, int r6) {
        /*
            r4 = this;
            android.view.View r0 = super.focusSearch(r5, r6)
            r1 = 66
            r2 = 17
            if (r6 == r2) goto Lc
            if (r6 != r1) goto L28
        Lc:
            boolean r3 = androidx.leanback.widget.AbstractC3664E0.m18049a(r4, r0)
            if (r3 == 0) goto L13
            goto L28
        L13:
            int r3 = r4.getLayoutDirection()
            if (r3 != 0) goto L1c
            if (r6 != r2) goto L23
            goto L1e
        L1c:
            if (r6 != r1) goto L23
        L1e:
            boolean r6 = r4.f15922n
            if (r6 != 0) goto L28
            goto L27
        L23:
            boolean r6 = r4.f15923o
            if (r6 != 0) goto L28
        L27:
            return r5
        L28:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.leanback.app.GuidedStepRootLayout.focusSearch(android.view.View, int):android.view.View");
    }
}
