package androidx.leanback.widget;

import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.leanback.widget.h0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3735h0 extends AbstractC3719Z {

    /* JADX INFO: renamed from: f */
    RecyclerView f16929f;

    /* JADX INFO: renamed from: g */
    boolean f16930g;

    /* JADX INFO: renamed from: h */
    RecyclerView.AbstractC4096u f16931h = new a();

    /* JADX INFO: renamed from: i */
    View.OnLayoutChangeListener f16932i = new b();

    /* JADX INFO: renamed from: androidx.leanback.widget.h0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends RecyclerView.AbstractC4096u {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4096u
        /* JADX INFO: renamed from: b */
        public void mo9354b(RecyclerView recyclerView, int i8, int i9) {
            AbstractC3735h0.this.mo18514j();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.h0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements View.OnLayoutChangeListener {
        b() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
            AbstractC3735h0.this.mo18514j();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.h0$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c extends AbstractC3719Z.a {

        /* JADX INFO: renamed from: b */
        int f16935b;

        /* JADX INFO: renamed from: c */
        int f16936c;

        /* JADX INFO: renamed from: d */
        int f16937d;

        /* JADX INFO: renamed from: e */
        float f16938e;

        c(String str, int i8) {
            super(str, i8);
        }

        /* JADX INFO: renamed from: h */
        public c m18596h(int i8) {
            this.f16935b = i8;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public c m18597i(float f9) {
            this.f16938e = f9;
            return this;
        }

        /* JADX INFO: renamed from: j */
        void m18598j(AbstractC3735h0 abstractC3735h0) {
            RecyclerView recyclerView = abstractC3735h0.f16929f;
            RecyclerView.AbstractC4075F abstractC4075FM20930c0 = recyclerView == null ? null : recyclerView.m20930c0(this.f16935b);
            if (abstractC4075FM20930c0 == null) {
                if (recyclerView == null || recyclerView.getLayoutManager().m21172P() == 0) {
                    abstractC3735h0.m18513i(m18522f(), Integer.MAX_VALUE);
                    return;
                } else if (recyclerView.m20925X(recyclerView.getLayoutManager().m21170O(0)).m21031k() < this.f16935b) {
                    abstractC3735h0.m18513i(m18522f(), Integer.MAX_VALUE);
                    return;
                } else {
                    abstractC3735h0.m18513i(m18522f(), Integer.MIN_VALUE);
                    return;
                }
            }
            View viewFindViewById = abstractC4075FM20930c0.f18936n.findViewById(this.f16936c);
            if (viewFindViewById == null) {
                return;
            }
            Rect rect = new Rect(0, 0, viewFindViewById.getWidth(), viewFindViewById.getHeight());
            recyclerView.offsetDescendantRectToMyCoords(viewFindViewById, rect);
            float translationX = 0.0f;
            float translationY = 0.0f;
            while (viewFindViewById != recyclerView && viewFindViewById != null) {
                if (viewFindViewById.getParent() != recyclerView || !recyclerView.m20890F0()) {
                    translationX += viewFindViewById.getTranslationX();
                    translationY += viewFindViewById.getTranslationY();
                }
                viewFindViewById = (View) viewFindViewById.getParent();
            }
            rect.offset((int) translationX, (int) translationY);
            if (abstractC3735h0.f16930g) {
                abstractC3735h0.m18513i(m18522f(), rect.top + this.f16937d + ((int) (this.f16938e * rect.height())));
            } else {
                abstractC3735h0.m18513i(m18522f(), rect.left + this.f16937d + ((int) (this.f16938e * rect.width())));
            }
        }

        /* JADX INFO: renamed from: k */
        public c m18599k(int i8) {
            this.f16936c = i8;
            return this;
        }
    }

    @Override // androidx.leanback.widget.AbstractC3719Z
    /* JADX INFO: renamed from: f */
    public float mo18510f() {
        RecyclerView recyclerView = this.f16929f;
        if (recyclerView == null) {
            return 0.0f;
        }
        return this.f16930g ? recyclerView.getHeight() : recyclerView.getWidth();
    }

    @Override // androidx.leanback.widget.AbstractC3719Z
    /* JADX INFO: renamed from: j */
    public void mo18514j() {
        Iterator it = m18511g().iterator();
        while (it.hasNext()) {
            ((c) ((Property) it.next())).m18598j(this);
        }
        super.mo18514j();
    }

    @Override // androidx.leanback.widget.AbstractC3719Z
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public c mo18507c(String str, int i8) {
        return new c(str, i8);
    }

    /* JADX INFO: renamed from: n */
    public void m18595n(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f16929f;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            recyclerView2.m20953n1(this.f16931h);
            this.f16929f.removeOnLayoutChangeListener(this.f16932i);
        }
        this.f16929f = recyclerView;
        if (recyclerView != null) {
            recyclerView.getLayoutManager();
            this.f16930g = RecyclerView.AbstractC4092q.m21140n0(this.f16929f.getContext(), null, 0, 0).f18993a == 1;
            this.f16929f.m20945l(this.f16931h);
            this.f16929f.addOnLayoutChangeListener(this.f16932i);
        }
    }
}
