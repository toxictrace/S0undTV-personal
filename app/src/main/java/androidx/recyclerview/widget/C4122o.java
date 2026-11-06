package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.Map;
import java.util.WeakHashMap;
import p135P.AbstractC1883a0;
import p135P.C1882a;
import p144Q.C2031y;
import p144Q.C2032z;

/* JADX INFO: renamed from: androidx.recyclerview.widget.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4122o extends C1882a {

    /* JADX INFO: renamed from: d */
    final RecyclerView f19250d;

    /* JADX INFO: renamed from: e */
    private final a f19251e;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a extends C1882a {

        /* JADX INFO: renamed from: d */
        final C4122o f19252d;

        /* JADX INFO: renamed from: e */
        private Map f19253e = new WeakHashMap();

        public a(C4122o c4122o) {
            this.f19252d = c4122o;
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: a */
        public boolean mo8950a(View view, AccessibilityEvent accessibilityEvent) {
            C1882a c1882a = (C1882a) this.f19253e.get(view);
            return c1882a != null ? c1882a.mo8950a(view, accessibilityEvent) : super.mo8950a(view, accessibilityEvent);
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: b */
        public C2032z mo8951b(View view) {
            C1882a c1882a = (C1882a) this.f19253e.get(view);
            return c1882a != null ? c1882a.mo8951b(view) : super.mo8951b(view);
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: f */
        public void mo8953f(View view, AccessibilityEvent accessibilityEvent) {
            C1882a c1882a = (C1882a) this.f19253e.get(view);
            if (c1882a != null) {
                c1882a.mo8953f(view, accessibilityEvent);
            } else {
                super.mo8953f(view, accessibilityEvent);
            }
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: g */
        public void mo7233g(View view, C2031y c2031y) {
            if (this.f19252d.m21587o() || this.f19252d.f19250d.getLayoutManager() == null) {
                super.mo7233g(view, c2031y);
                return;
            }
            this.f19252d.f19250d.getLayoutManager().m21178V0(view, c2031y);
            C1882a c1882a = (C1882a) this.f19253e.get(view);
            if (c1882a != null) {
                c1882a.mo7233g(view, c2031y);
            } else {
                super.mo7233g(view, c2031y);
            }
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: h */
        public void mo8954h(View view, AccessibilityEvent accessibilityEvent) {
            C1882a c1882a = (C1882a) this.f19253e.get(view);
            if (c1882a != null) {
                c1882a.mo8954h(view, accessibilityEvent);
            } else {
                super.mo8954h(view, accessibilityEvent);
            }
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: i */
        public boolean mo8955i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            C1882a c1882a = (C1882a) this.f19253e.get(viewGroup);
            return c1882a != null ? c1882a.mo8955i(viewGroup, view, accessibilityEvent) : super.mo8955i(viewGroup, view, accessibilityEvent);
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: j */
        public boolean mo7234j(View view, int i8, Bundle bundle) {
            if (this.f19252d.m21587o() || this.f19252d.f19250d.getLayoutManager() == null) {
                return super.mo7234j(view, i8, bundle);
            }
            C1882a c1882a = (C1882a) this.f19253e.get(view);
            if (c1882a != null) {
                if (c1882a.mo7234j(view, i8, bundle)) {
                    return true;
                }
            } else if (super.mo7234j(view, i8, bundle)) {
                return true;
            }
            return this.f19252d.f19250d.getLayoutManager().m21205p1(view, i8, bundle);
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: l */
        public void mo8956l(View view, int i8) {
            C1882a c1882a = (C1882a) this.f19253e.get(view);
            if (c1882a != null) {
                c1882a.mo8956l(view, i8);
            } else {
                super.mo8956l(view, i8);
            }
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: m */
        public void mo8957m(View view, AccessibilityEvent accessibilityEvent) {
            C1882a c1882a = (C1882a) this.f19253e.get(view);
            if (c1882a != null) {
                c1882a.mo8957m(view, accessibilityEvent);
            } else {
                super.mo8957m(view, accessibilityEvent);
            }
        }

        /* JADX INFO: renamed from: n */
        C1882a m21588n(View view) {
            return (C1882a) this.f19253e.remove(view);
        }

        /* JADX INFO: renamed from: o */
        void m21589o(View view) {
            C1882a c1882aM9002j = AbstractC1883a0.m9002j(view);
            if (c1882aM9002j == null || c1882aM9002j == this) {
                return;
            }
            this.f19253e.put(view, c1882aM9002j);
        }
    }

    public C4122o(RecyclerView recyclerView) {
        this.f19250d = recyclerView;
        C1882a c1882aMo7232n = mo7232n();
        if (c1882aMo7232n == null || !(c1882aMo7232n instanceof a)) {
            this.f19251e = new a(this);
        } else {
            this.f19251e = (a) c1882aMo7232n;
        }
    }

    @Override // p135P.C1882a
    /* JADX INFO: renamed from: f */
    public void mo8953f(View view, AccessibilityEvent accessibilityEvent) {
        super.mo8953f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || m21587o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().mo20792R0(accessibilityEvent);
        }
    }

    @Override // p135P.C1882a
    /* JADX INFO: renamed from: g */
    public void mo7233g(View view, C2031y c2031y) {
        super.mo7233g(view, c2031y);
        if (m21587o() || this.f19250d.getLayoutManager() == null) {
            return;
        }
        this.f19250d.getLayoutManager().m21177T0(c2031y);
    }

    @Override // p135P.C1882a
    /* JADX INFO: renamed from: j */
    public boolean mo7234j(View view, int i8, Bundle bundle) {
        if (super.mo7234j(view, i8, bundle)) {
            return true;
        }
        if (m21587o() || this.f19250d.getLayoutManager() == null) {
            return false;
        }
        return this.f19250d.getLayoutManager().mo20738n1(i8, bundle);
    }

    /* JADX INFO: renamed from: n */
    public C1882a mo7232n() {
        return this.f19251e;
    }

    /* JADX INFO: renamed from: o */
    boolean m21587o() {
        return this.f19250d.m20966w0();
    }
}
