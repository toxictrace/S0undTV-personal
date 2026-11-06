package androidx.core.view.insets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;
import p009B.AbstractC0108b;
import p171T.AbstractC2383a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ProtectionLayout extends FrameLayout {

    /* JADX INFO: renamed from: p */
    private static final Object f15019p = new Object();

    /* JADX INFO: renamed from: n */
    private final List f15020n;

    /* JADX INFO: renamed from: o */
    private C3471a f15021o;

    public ProtectionLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: a */
    private void m15848a(Context context, int i8, AbstractC2383a abstractC2383a) {
        throw null;
    }

    /* JADX INFO: renamed from: b */
    private void m15849b() {
        if (this.f15020n.isEmpty()) {
            m15851d();
            return;
        }
        C3474d orInstallSystemBarStateMonitor = getOrInstallSystemBarStateMonitor();
        m15851d();
        this.f15021o = new C3471a(orInstallSystemBarStateMonitor, this.f15020n);
        int childCount = getChildCount();
        int iM15861i = this.f15021o.m15861i();
        for (int i8 = 0; i8 < iM15861i; i8++) {
            this.f15021o.m15860h(i8);
            m15848a(getContext(), i8 + childCount, null);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m15850c() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(AbstractC0108b.f301R);
        if (tag instanceof C3474d) {
            C3474d c3474d = (C3474d) tag;
            if (c3474d.m15873l()) {
                return;
            }
            c3474d.m15872i();
            viewGroup.setTag(AbstractC0108b.f301R, null);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m15851d() {
        if (this.f15021o != null) {
            removeViews(getChildCount() - this.f15021o.m15861i(), this.f15021o.m15861i());
            if (this.f15021o.m15861i() > 0) {
                this.f15021o.m15860h(0);
                throw null;
            }
            this.f15021o.m15859g();
            this.f15021o = null;
        }
    }

    private C3474d getOrInstallSystemBarStateMonitor() {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        Object tag = viewGroup.getTag(AbstractC0108b.f301R);
        if (tag instanceof C3474d) {
            return (C3474d) tag;
        }
        C3474d c3474d = new C3474d(viewGroup);
        viewGroup.setTag(AbstractC0108b.f301R, c3474d);
        return c3474d;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        if (view != null && view.getTag() != f15019p) {
            C3471a c3471a = this.f15021o;
            int childCount = getChildCount() - (c3471a != null ? c3471a.m15861i() : 0);
            if (i8 > childCount || i8 < 0) {
                i8 = childCount;
            }
        }
        super.addView(view, i8, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m15849b();
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m15851d();
        m15850c();
    }

    public void setProtections(List<AbstractC2383a> list) {
        this.f15020n.clear();
        this.f15020n.addAll(list);
        if (isAttachedToWindow()) {
            m15849b();
            requestApplyInsets();
        }
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, 0);
    }

    public ProtectionLayout(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        this.f15020n = new ArrayList();
    }
}
