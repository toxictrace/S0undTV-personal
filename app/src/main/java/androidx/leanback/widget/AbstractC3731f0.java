package androidx.leanback.widget;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.leanback.widget.f0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3731f0 {

    /* JADX INFO: renamed from: a */
    private ViewGroup f16907a;

    /* JADX INFO: renamed from: b */
    private AbstractC3729e0 f16908b;

    /* JADX INFO: renamed from: c */
    private AbstractC3727d0 f16909c;

    /* JADX INFO: renamed from: d */
    private AbstractC3727d0.a f16910d;

    /* JADX INFO: renamed from: h */
    private void m18585h(boolean z8) {
        AbstractC3727d0.a aVar = this.f16910d;
        if (aVar != null) {
            m18591g(aVar.f16892n, z8);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m18586i(Object obj) {
        AbstractC3727d0 abstractC3727d0Mo17673a = this.f16908b.mo17673a(obj);
        AbstractC3727d0 abstractC3727d0 = this.f16909c;
        if (abstractC3727d0Mo17673a != abstractC3727d0) {
            m18585h(false);
            m18587a();
            this.f16909c = abstractC3727d0Mo17673a;
            if (abstractC3727d0Mo17673a == null) {
                return;
            }
            AbstractC3727d0.a aVarMo4194e = abstractC3727d0Mo17673a.mo4194e(this.f16907a);
            this.f16910d = aVarMo4194e;
            mo18050d(aVarMo4194e.f16892n);
        } else if (abstractC3727d0 == null) {
            return;
        } else {
            abstractC3727d0.mo4195f(this.f16910d);
        }
        this.f16909c.mo4192c(this.f16910d, obj);
        mo18051e(this.f16910d.f16892n);
    }

    /* JADX INFO: renamed from: a */
    public void m18587a() {
        AbstractC3727d0 abstractC3727d0 = this.f16909c;
        if (abstractC3727d0 != null) {
            abstractC3727d0.mo4195f(this.f16910d);
            this.f16907a.removeView(this.f16910d.f16892n);
            this.f16910d = null;
            this.f16909c = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final ViewGroup m18588b() {
        return this.f16907a;
    }

    /* JADX INFO: renamed from: c */
    public void m18589c(ViewGroup viewGroup, AbstractC3729e0 abstractC3729e0) {
        m18587a();
        this.f16907a = viewGroup;
        this.f16908b = abstractC3729e0;
    }

    /* JADX INFO: renamed from: d */
    protected abstract void mo18050d(View view);

    /* JADX INFO: renamed from: e */
    protected abstract void mo18051e(View view);

    /* JADX INFO: renamed from: f */
    public void m18590f(Object obj) {
        m18586i(obj);
        m18585h(true);
    }

    /* JADX INFO: renamed from: g */
    protected void m18591g(View view, boolean z8) {
        view.setVisibility(z8 ? 0 : 8);
    }

    /* JADX INFO: renamed from: j */
    public void m18592j() {
        m18585h(false);
    }
}
