package androidx.core.view.insets;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054G.C0578d;
import p135P.AbstractC1883a0;
import p135P.C1907k0;
import p135P.C1935y0;
import p135P.InterfaceC1845H;

/* JADX INFO: renamed from: androidx.core.view.insets.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3474d {

    /* JADX INFO: renamed from: a */
    private final View f15030a;

    /* JADX INFO: renamed from: b */
    private final ArrayList f15031b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private C0578d f15032c;

    /* JADX INFO: renamed from: d */
    private C0578d f15033d;

    /* JADX INFO: renamed from: e */
    private int f15034e;

    /* JADX INFO: renamed from: androidx.core.view.insets.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends View {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ ViewGroup f15035n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, ViewGroup viewGroup) {
            super(context);
            this.f15035n = viewGroup;
        }

        @Override // android.view.View
        protected void onConfigurationChanged(Configuration configuration) {
            Drawable background = this.f15035n.getBackground();
            int color = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
            if (C3474d.this.f15034e != color) {
                C3474d.this.f15034e = color;
                for (int size = C3474d.this.f15031b.size() - 1; size >= 0; size--) {
                    ((d) C3474d.this.f15031b.get(size)).mo15858e(color);
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.insets.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends C1907k0.b {

        /* JADX INFO: renamed from: c */
        private final HashMap f15037c;

        b(int i8) {
            super(i8);
            this.f15037c = new HashMap();
        }

        /* JADX INFO: renamed from: f */
        private boolean m15875f(C1907k0 c1907k0) {
            return (c1907k0.m9171d() & C1935y0.s.m9340e()) != 0;
        }

        @Override // p135P.C1907k0.b
        /* JADX INFO: renamed from: b */
        public void mo9178b(C1907k0 c1907k0) {
            if (m15875f(c1907k0)) {
                this.f15037c.remove(c1907k0);
                for (int size = C3474d.this.f15031b.size() - 1; size >= 0; size--) {
                    ((d) C3474d.this.f15031b.get(size)).mo15855b();
                }
            }
        }

        @Override // p135P.C1907k0.b
        /* JADX INFO: renamed from: c */
        public void mo9179c(C1907k0 c1907k0) {
            if (m15875f(c1907k0)) {
                for (int size = C3474d.this.f15031b.size() - 1; size >= 0; size--) {
                    ((d) C3474d.this.f15031b.get(size)).mo15854a();
                }
            }
        }

        @Override // p135P.C1907k0.b
        /* JADX INFO: renamed from: d */
        public C1935y0 mo9180d(C1935y0 c1935y0, List list) {
            RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
            int i8 = 0;
            for (int size = list.size() - 1; size >= 0; size--) {
                C1907k0 c1907k0 = (C1907k0) list.get(size);
                Integer num = (Integer) this.f15037c.get(c1907k0);
                if (num != null) {
                    int iIntValue = num.intValue();
                    float fM9168a = c1907k0.m9168a();
                    if ((iIntValue & 1) != 0) {
                        rectF.left = fM9168a;
                    }
                    if ((iIntValue & 2) != 0) {
                        rectF.top = fM9168a;
                    }
                    if ((iIntValue & 4) != 0) {
                        rectF.right = fM9168a;
                    }
                    if ((iIntValue & 8) != 0) {
                        rectF.bottom = fM9168a;
                    }
                    i8 |= iIntValue;
                }
            }
            C0578d c0578dM15869j = C3474d.this.m15869j(c1935y0);
            for (int size2 = C3474d.this.f15031b.size() - 1; size2 >= 0; size2--) {
                ((d) C3474d.this.f15031b.get(size2)).mo15856c(i8, c0578dM15869j, rectF);
            }
            return c1935y0;
        }

        @Override // p135P.C1907k0.b
        /* JADX INFO: renamed from: e */
        public C1907k0.a mo9181e(C1907k0 c1907k0, C1907k0.a aVar) {
            if (!m15875f(c1907k0)) {
                return aVar;
            }
            C0578d c0578dM9175b = aVar.m9175b();
            C0578d c0578dM9174a = aVar.m9174a();
            int i8 = c0578dM9175b.f2446a != c0578dM9174a.f2446a ? 1 : 0;
            if (c0578dM9175b.f2447b != c0578dM9174a.f2447b) {
                i8 |= 2;
            }
            if (c0578dM9175b.f2448c != c0578dM9174a.f2448c) {
                i8 |= 4;
            }
            if (c0578dM9175b.f2449d != c0578dM9174a.f2449d) {
                i8 |= 8;
            }
            this.f15037c.put(c1907k0, Integer.valueOf(i8));
            return aVar;
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.insets.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ ViewGroup f15039n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ View f15040o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ int f15041p;

        c(ViewGroup viewGroup, View view, int i8) {
            this.f15039n = viewGroup;
            this.f15040o = view;
            this.f15041p = i8;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f15039n.addView(this.f15040o, this.f15041p);
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.f15039n.addView(this.f15040o, this.f15041p);
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.insets.d$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface d {
        /* JADX INFO: renamed from: a */
        void mo15854a();

        /* JADX INFO: renamed from: b */
        void mo15855b();

        /* JADX INFO: renamed from: c */
        void mo15856c(int i8, C0578d c0578d, RectF rectF);

        /* JADX INFO: renamed from: d */
        void mo15857d(C0578d c0578d, C0578d c0578d2);

        /* JADX INFO: renamed from: e */
        void mo15858e(int i8);
    }

    C3474d(ViewGroup viewGroup) {
        C0578d c0578d = C0578d.f2445e;
        this.f15032c = c0578d;
        this.f15033d = c0578d;
        Drawable background = viewGroup.getBackground();
        this.f15034e = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        a aVar = new a(viewGroup.getContext(), viewGroup);
        this.f15030a = aVar;
        aVar.setVisibility(8);
        aVar.setWillNotDraw(true);
        AbstractC1883a0.m9011n0(aVar, new InterfaceC1845H() { // from class: androidx.core.view.insets.b
            @Override // p135P.InterfaceC1845H
            /* JADX INFO: renamed from: a */
            public final C1935y0 mo8894a(View view, C1935y0 c1935y0) {
                return C3474d.m15863b(this.f15028a, view, c1935y0);
            }
        });
        AbstractC1883a0.m9019r0(aVar, new b(0));
        m15868h(viewGroup, aVar, 0);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m15862a(C3474d c3474d) {
        ViewParent parent = c3474d.f15030a.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(c3474d.f15030a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C1935y0 m15863b(C3474d c3474d, View view, C1935y0 c1935y0) {
        C0578d c0578dM15869j = c3474d.m15869j(c1935y0);
        C0578d c0578dM15870k = c3474d.m15870k(c1935y0);
        if (!c0578dM15869j.equals(c3474d.f15032c) || !c0578dM15870k.equals(c3474d.f15033d)) {
            c3474d.f15032c = c0578dM15869j;
            c3474d.f15033d = c0578dM15870k;
            for (int size = c3474d.f15031b.size() - 1; size >= 0; size--) {
                ((d) c3474d.f15031b.get(size)).mo15857d(c0578dM15869j, c0578dM15870k);
            }
        }
        return c1935y0;
    }

    /* JADX INFO: renamed from: h */
    private static void m15868h(ViewGroup viewGroup, View view, int i8) {
        View childAt;
        int childCount = viewGroup.getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                childAt = null;
                break;
            }
            childAt = viewGroup.getChildAt(childCount);
            if (childAt.isAttachedToWindow() != viewGroup.isAttachedToWindow()) {
                break;
            } else {
                childCount--;
            }
        }
        if (childAt == null) {
            viewGroup.addView(view, i8);
        } else {
            childAt.addOnAttachStateChangeListener(new c(viewGroup, view, i8));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public C0578d m15869j(C1935y0 c1935y0) {
        return C0578d.m2719b(c1935y0.m9266g(C1935y0.s.m9340e()), c1935y0.m9266g(C1935y0.s.m9341f()));
    }

    /* JADX INFO: renamed from: k */
    private C0578d m15870k(C1935y0 c1935y0) {
        return C0578d.m2719b(c1935y0.m9267h(C1935y0.s.m9340e()), c1935y0.m9267h(C1935y0.s.m9341f()));
    }

    /* JADX INFO: renamed from: g */
    void m15871g(d dVar) {
        if (this.f15031b.contains(dVar)) {
            return;
        }
        this.f15031b.add(dVar);
        dVar.mo15857d(this.f15032c, this.f15033d);
        dVar.mo15858e(this.f15034e);
    }

    /* JADX INFO: renamed from: i */
    void m15872i() {
        this.f15030a.post(new Runnable() { // from class: androidx.core.view.insets.c
            @Override // java.lang.Runnable
            public final void run() {
                C3474d.m15862a(this.f15029n);
            }
        });
    }

    /* JADX INFO: renamed from: l */
    boolean m15873l() {
        return !this.f15031b.isEmpty();
    }

    /* JADX INFO: renamed from: m */
    void m15874m(d dVar) {
        this.f15031b.remove(dVar);
    }
}
