package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.AbstractC3816m;
import androidx.lifecycle.InterfaceC3799Y;
import com.s0und.s0undtv.model.AppRelease;
import p135P.AbstractC1883a0;
import p318i0.AbstractC6287b;
import p336k0.C6508c;

/* JADX INFO: renamed from: androidx.fragment.app.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3607v {

    /* JADX INFO: renamed from: a */
    private final C3601p f15863a;

    /* JADX INFO: renamed from: b */
    private final C3608w f15864b;

    /* JADX INFO: renamed from: c */
    private final ComponentCallbacksC3594i f15865c;

    /* JADX INFO: renamed from: d */
    private boolean f15866d = false;

    /* JADX INFO: renamed from: e */
    private int f15867e = -1;

    /* JADX INFO: renamed from: androidx.fragment.app.v$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f15870a;

        static {
            int[] iArr = new int[AbstractC3816m.b.values().length];
            f15870a = iArr;
            try {
                iArr[AbstractC3816m.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15870a[AbstractC3816m.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15870a[AbstractC3816m.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15870a[AbstractC3816m.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    C3607v(C3601p c3601p, C3608w c3608w, ComponentCallbacksC3594i componentCallbacksC3594i) {
        this.f15863a = c3601p;
        this.f15864b = c3608w;
        this.f15865c = componentCallbacksC3594i;
    }

    /* JADX INFO: renamed from: l */
    private boolean m17469l(View view) {
        if (view == this.f15865c.f15678V) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f15865c.f15678V) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    void m17470a() {
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f15865c);
        }
        Bundle bundle = this.f15865c.f15698o;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.f15865c.m17203a1(bundle2);
        this.f15863a.m17302a(this.f15865c, bundle2, false);
    }

    /* JADX INFO: renamed from: b */
    void m17471b() {
        ComponentCallbacksC3594i componentCallbacksC3594iM17339j0 = AbstractC3602q.m17339j0(this.f15865c.f15677U);
        ComponentCallbacksC3594i componentCallbacksC3594iM17178P = this.f15865c.m17178P();
        if (componentCallbacksC3594iM17339j0 != null && !componentCallbacksC3594iM17339j0.equals(componentCallbacksC3594iM17178P)) {
            ComponentCallbacksC3594i componentCallbacksC3594i = this.f15865c;
            C6508c.m31859j(componentCallbacksC3594i, componentCallbacksC3594iM17339j0, componentCallbacksC3594i.f15668L);
        }
        int iM17501j = this.f15864b.m17501j(this.f15865c);
        ComponentCallbacksC3594i componentCallbacksC3594i2 = this.f15865c;
        componentCallbacksC3594i2.f15677U.addView(componentCallbacksC3594i2.f15678V, iM17501j);
    }

    /* JADX INFO: renamed from: c */
    void m17472c() {
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f15865c);
        }
        ComponentCallbacksC3594i componentCallbacksC3594i = this.f15865c;
        ComponentCallbacksC3594i componentCallbacksC3594i2 = componentCallbacksC3594i.f15705u;
        C3607v c3607vM17505n = null;
        if (componentCallbacksC3594i2 != null) {
            C3607v c3607vM17505n2 = this.f15864b.m17505n(componentCallbacksC3594i2.f15703s);
            if (c3607vM17505n2 == null) {
                throw new IllegalStateException("Fragment " + this.f15865c + " declared target fragment " + this.f15865c.f15705u + " that does not belong to this FragmentManager!");
            }
            ComponentCallbacksC3594i componentCallbacksC3594i3 = this.f15865c;
            componentCallbacksC3594i3.f15706v = componentCallbacksC3594i3.f15705u.f15703s;
            componentCallbacksC3594i3.f15705u = null;
            c3607vM17505n = c3607vM17505n2;
        } else {
            String str = componentCallbacksC3594i.f15706v;
            if (str != null && (c3607vM17505n = this.f15864b.m17505n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f15865c + " declared target fragment " + this.f15865c.f15706v + " that does not belong to this FragmentManager!");
            }
        }
        if (c3607vM17505n != null) {
            c3607vM17505n.m17481m();
        }
        ComponentCallbacksC3594i componentCallbacksC3594i4 = this.f15865c;
        componentCallbacksC3594i4.f15664H = componentCallbacksC3594i4.f15663G.m17425u0();
        ComponentCallbacksC3594i componentCallbacksC3594i5 = this.f15865c;
        componentCallbacksC3594i5.f15666J = componentCallbacksC3594i5.f15663G.m17431x0();
        this.f15863a.m17308g(this.f15865c, false);
        this.f15865c.m17205b1();
        this.f15863a.m17303b(this.f15865c, false);
    }

    /* JADX INFO: renamed from: d */
    int m17473d() {
        ComponentCallbacksC3594i componentCallbacksC3594i = this.f15865c;
        if (componentCallbacksC3594i.f15663G == null) {
            return componentCallbacksC3594i.f15696n;
        }
        int iMin = this.f15867e;
        int i8 = b.f15870a[componentCallbacksC3594i.f15688f0.ordinal()];
        if (i8 != 1) {
            if (i8 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i8 != 3) {
                iMin = i8 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        ComponentCallbacksC3594i componentCallbacksC3594i2 = this.f15865c;
        if (componentCallbacksC3594i2.f15658B) {
            if (componentCallbacksC3594i2.f15659C) {
                iMin = Math.max(this.f15867e, 2);
                View view = this.f15865c.f15678V;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f15867e < 4 ? Math.min(iMin, componentCallbacksC3594i2.f15696n) : Math.min(iMin, 1);
            }
        }
        if (!this.f15865c.f15709y) {
            iMin = Math.min(iMin, 1);
        }
        ComponentCallbacksC3594i componentCallbacksC3594i3 = this.f15865c;
        ViewGroup viewGroup = componentCallbacksC3594i3.f15677U;
        AbstractC3582F.c.a aVarM17021p = viewGroup != null ? AbstractC3582F.m17010r(viewGroup, componentCallbacksC3594i3.m17181Q()).m17021p(this) : null;
        if (aVarM17021p == AbstractC3582F.c.a.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (aVarM17021p == AbstractC3582F.c.a.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            ComponentCallbacksC3594i componentCallbacksC3594i4 = this.f15865c;
            if (componentCallbacksC3594i4.f15710z) {
                iMin = componentCallbacksC3594i4.m17220l0() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        ComponentCallbacksC3594i componentCallbacksC3594i5 = this.f15865c;
        if (componentCallbacksC3594i5.f15679W && componentCallbacksC3594i5.f15696n < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (AbstractC3602q.m17317H0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f15865c);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: e */
    void m17474e() {
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f15865c);
        }
        Bundle bundle = this.f15865c.f15698o;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        ComponentCallbacksC3594i componentCallbacksC3594i = this.f15865c;
        if (componentCallbacksC3594i.f15686d0) {
            componentCallbacksC3594i.f15696n = 1;
            componentCallbacksC3594i.m17155F1();
        } else {
            this.f15863a.m17309h(componentCallbacksC3594i, bundle2, false);
            this.f15865c.m17210e1(bundle2);
            this.f15863a.m17304c(this.f15865c, bundle2, false);
        }
    }

    /* JADX INFO: renamed from: f */
    void m17475f() {
        String resourceName;
        if (this.f15865c.f15658B) {
            return;
        }
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f15865c);
        }
        Bundle bundle = this.f15865c.f15698o;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterM17219k1 = this.f15865c.m17219k1(bundle2);
        ComponentCallbacksC3594i componentCallbacksC3594i = this.f15865c;
        ViewGroup viewGroup2 = componentCallbacksC3594i.f15677U;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i8 = componentCallbacksC3594i.f15668L;
            if (i8 != 0) {
                if (i8 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f15865c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) componentCallbacksC3594i.f15663G.m17421q0().mo17129e(this.f15865c.f15668L);
                if (viewGroup == null) {
                    ComponentCallbacksC3594i componentCallbacksC3594i2 = this.f15865c;
                    if (!componentCallbacksC3594i2.f15660D) {
                        try {
                            resourceName = componentCallbacksC3594i2.m17197W().getResourceName(this.f15865c.f15668L);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f15865c.f15668L) + " (" + resourceName + ") for fragment " + this.f15865c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    C6508c.m31858i(this.f15865c, viewGroup);
                }
            }
        }
        ComponentCallbacksC3594i componentCallbacksC3594i3 = this.f15865c;
        componentCallbacksC3594i3.f15677U = viewGroup;
        componentCallbacksC3594i3.mo17120g1(layoutInflaterM17219k1, viewGroup, bundle2);
        if (this.f15865c.f15678V != null) {
            if (AbstractC3602q.m17317H0(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + this.f15865c);
            }
            this.f15865c.f15678V.setSaveFromParentEnabled(false);
            ComponentCallbacksC3594i componentCallbacksC3594i4 = this.f15865c;
            componentCallbacksC3594i4.f15678V.setTag(AbstractC6287b.f28047a, componentCallbacksC3594i4);
            if (viewGroup != null) {
                m17471b();
            }
            ComponentCallbacksC3594i componentCallbacksC3594i5 = this.f15865c;
            if (componentCallbacksC3594i5.f15670N) {
                componentCallbacksC3594i5.f15678V.setVisibility(8);
            }
            if (AbstractC1883a0.m8968K(this.f15865c.f15678V)) {
                AbstractC1883a0.m8985a0(this.f15865c.f15678V);
            } else {
                View view = this.f15865c.f15678V;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.f15865c.m17247x1();
            C3601p c3601p = this.f15863a;
            ComponentCallbacksC3594i componentCallbacksC3594i6 = this.f15865c;
            c3601p.m17314m(componentCallbacksC3594i6, componentCallbacksC3594i6.f15678V, bundle2, false);
            int visibility = this.f15865c.f15678V.getVisibility();
            this.f15865c.m17180P1(this.f15865c.f15678V.getAlpha());
            ComponentCallbacksC3594i componentCallbacksC3594i7 = this.f15865c;
            if (componentCallbacksC3594i7.f15677U != null && visibility == 0) {
                View viewFindFocus = componentCallbacksC3594i7.f15678V.findFocus();
                if (viewFindFocus != null) {
                    this.f15865c.m17172M1(viewFindFocus);
                    if (AbstractC3602q.m17317H0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f15865c);
                    }
                }
                this.f15865c.f15678V.setAlpha(0.0f);
            }
        }
        this.f15865c.f15696n = 2;
    }

    /* JADX INFO: renamed from: g */
    void m17476g() {
        ComponentCallbacksC3594i componentCallbacksC3594iM17497f;
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f15865c);
        }
        ComponentCallbacksC3594i componentCallbacksC3594i = this.f15865c;
        boolean zIsChangingConfigurations = true;
        boolean z8 = componentCallbacksC3594i.f15710z && !componentCallbacksC3594i.m17220l0();
        if (z8) {
            ComponentCallbacksC3594i componentCallbacksC3594i2 = this.f15865c;
            if (!componentCallbacksC3594i2.f15657A) {
                this.f15864b.m17491B(componentCallbacksC3594i2.f15703s, null);
            }
        }
        if (!z8 && !this.f15864b.m17507p().m17462q(this.f15865c)) {
            String str = this.f15865c.f15706v;
            if (str != null && (componentCallbacksC3594iM17497f = this.f15864b.m17497f(str)) != null && componentCallbacksC3594iM17497f.f15672P) {
                this.f15865c.f15705u = componentCallbacksC3594iM17497f;
            }
            this.f15865c.f15696n = 0;
            return;
        }
        AbstractC3599n abstractC3599n = this.f15865c.f15664H;
        if (abstractC3599n instanceof InterfaceC3799Y) {
            zIsChangingConfigurations = this.f15864b.m17507p().m17459n();
        } else if (abstractC3599n.m17299u() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) abstractC3599n.m17299u()).isChangingConfigurations();
        }
        if ((z8 && !this.f15865c.f15657A) || zIsChangingConfigurations) {
            this.f15864b.m17507p().m17453f(this.f15865c);
        }
        this.f15865c.m17214h1();
        this.f15863a.m17305d(this.f15865c, false);
        for (C3607v c3607v : this.f15864b.m17502k()) {
            if (c3607v != null) {
                ComponentCallbacksC3594i componentCallbacksC3594iM17480k = c3607v.m17480k();
                if (this.f15865c.f15703s.equals(componentCallbacksC3594iM17480k.f15706v)) {
                    componentCallbacksC3594iM17480k.f15705u = this.f15865c;
                    componentCallbacksC3594iM17480k.f15706v = null;
                }
            }
        }
        ComponentCallbacksC3594i componentCallbacksC3594i3 = this.f15865c;
        String str2 = componentCallbacksC3594i3.f15706v;
        if (str2 != null) {
            componentCallbacksC3594i3.f15705u = this.f15864b.m17497f(str2);
        }
        this.f15864b.m17510s(this);
    }

    /* JADX INFO: renamed from: h */
    void m17477h() {
        View view;
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f15865c);
        }
        ComponentCallbacksC3594i componentCallbacksC3594i = this.f15865c;
        ViewGroup viewGroup = componentCallbacksC3594i.f15677U;
        if (viewGroup != null && (view = componentCallbacksC3594i.f15678V) != null) {
            viewGroup.removeView(view);
        }
        this.f15865c.m17215i1();
        this.f15863a.m17315n(this.f15865c, false);
        ComponentCallbacksC3594i componentCallbacksC3594i2 = this.f15865c;
        componentCallbacksC3594i2.f15677U = null;
        componentCallbacksC3594i2.f15678V = null;
        componentCallbacksC3594i2.f15690h0 = null;
        componentCallbacksC3594i2.f15691i0.mo18898j(null);
        this.f15865c.f15659C = false;
    }

    /* JADX INFO: renamed from: i */
    void m17478i() {
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f15865c);
        }
        this.f15865c.m17217j1();
        this.f15863a.m17306e(this.f15865c, false);
        ComponentCallbacksC3594i componentCallbacksC3594i = this.f15865c;
        componentCallbacksC3594i.f15696n = -1;
        componentCallbacksC3594i.f15664H = null;
        componentCallbacksC3594i.f15666J = null;
        componentCallbacksC3594i.f15663G = null;
        if ((!componentCallbacksC3594i.f15710z || componentCallbacksC3594i.m17220l0()) && !this.f15864b.m17507p().m17462q(this.f15865c)) {
            return;
        }
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f15865c);
        }
        this.f15865c.m17213h0();
    }

    /* JADX INFO: renamed from: j */
    void m17479j() {
        ComponentCallbacksC3594i componentCallbacksC3594i = this.f15865c;
        if (componentCallbacksC3594i.f15658B && componentCallbacksC3594i.f15659C && !componentCallbacksC3594i.f15661E) {
            if (AbstractC3602q.m17317H0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f15865c);
            }
            Bundle bundle = this.f15865c.f15698o;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            ComponentCallbacksC3594i componentCallbacksC3594i2 = this.f15865c;
            componentCallbacksC3594i2.mo17120g1(componentCallbacksC3594i2.m17219k1(bundle2), null, bundle2);
            View view = this.f15865c.f15678V;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                ComponentCallbacksC3594i componentCallbacksC3594i3 = this.f15865c;
                componentCallbacksC3594i3.f15678V.setTag(AbstractC6287b.f28047a, componentCallbacksC3594i3);
                ComponentCallbacksC3594i componentCallbacksC3594i4 = this.f15865c;
                if (componentCallbacksC3594i4.f15670N) {
                    componentCallbacksC3594i4.f15678V.setVisibility(8);
                }
                this.f15865c.m17247x1();
                C3601p c3601p = this.f15863a;
                ComponentCallbacksC3594i componentCallbacksC3594i5 = this.f15865c;
                c3601p.m17314m(componentCallbacksC3594i5, componentCallbacksC3594i5.f15678V, bundle2, false);
                this.f15865c.f15696n = 2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    ComponentCallbacksC3594i m17480k() {
        return this.f15865c;
    }

    /* JADX INFO: renamed from: m */
    void m17481m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f15866d) {
            if (AbstractC3602q.m17317H0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + m17480k());
                return;
            }
            return;
        }
        try {
            this.f15866d = true;
            boolean z8 = false;
            while (true) {
                int iM17473d = m17473d();
                ComponentCallbacksC3594i componentCallbacksC3594i = this.f15865c;
                int i8 = componentCallbacksC3594i.f15696n;
                if (iM17473d == i8) {
                    if (!z8 && i8 == -1 && componentCallbacksC3594i.f15710z && !componentCallbacksC3594i.m17220l0() && !this.f15865c.f15657A) {
                        if (AbstractC3602q.m17317H0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f15865c);
                        }
                        this.f15864b.m17507p().m17453f(this.f15865c);
                        this.f15864b.m17510s(this);
                        if (AbstractC3602q.m17317H0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f15865c);
                        }
                        this.f15865c.m17213h0();
                    }
                    ComponentCallbacksC3594i componentCallbacksC3594i2 = this.f15865c;
                    if (componentCallbacksC3594i2.f15684b0) {
                        if (componentCallbacksC3594i2.f15678V != null && (viewGroup = componentCallbacksC3594i2.f15677U) != null) {
                            AbstractC3582F abstractC3582FM17010r = AbstractC3582F.m17010r(viewGroup, componentCallbacksC3594i2.m17181Q());
                            if (this.f15865c.f15670N) {
                                abstractC3582FM17010r.m17014g(this);
                            } else {
                                abstractC3582FM17010r.m17016i(this);
                            }
                        }
                        ComponentCallbacksC3594i componentCallbacksC3594i3 = this.f15865c;
                        AbstractC3602q abstractC3602q = componentCallbacksC3594i3.f15663G;
                        if (abstractC3602q != null) {
                            abstractC3602q.m17364F0(componentCallbacksC3594i3);
                        }
                        ComponentCallbacksC3594i componentCallbacksC3594i4 = this.f15865c;
                        componentCallbacksC3594i4.f15684b0 = false;
                        componentCallbacksC3594i4.m17162J0(componentCallbacksC3594i4.f15670N);
                        this.f15865c.f15665I.m17367H();
                    }
                    return;
                }
                if (iM17473d <= i8) {
                    switch (i8 - 1) {
                        case AppRelease.NO_UPDATE /* -1 */:
                            m17478i();
                            break;
                        case 0:
                            if (componentCallbacksC3594i.f15657A && this.f15864b.m17508q(componentCallbacksC3594i.f15703s) == null) {
                                this.f15864b.m17491B(this.f15865c.f15703s, m17485q());
                            }
                            m17476g();
                            break;
                        case 1:
                            m17477h();
                            this.f15865c.f15696n = 1;
                            break;
                        case 2:
                            componentCallbacksC3594i.f15659C = false;
                            componentCallbacksC3594i.f15696n = 2;
                            break;
                        case 3:
                            if (AbstractC3602q.m17317H0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f15865c);
                            }
                            ComponentCallbacksC3594i componentCallbacksC3594i5 = this.f15865c;
                            if (componentCallbacksC3594i5.f15657A) {
                                this.f15864b.m17491B(componentCallbacksC3594i5.f15703s, m17485q());
                            } else if (componentCallbacksC3594i5.f15678V != null && componentCallbacksC3594i5.f15700p == null) {
                                m17486r();
                            }
                            ComponentCallbacksC3594i componentCallbacksC3594i6 = this.f15865c;
                            if (componentCallbacksC3594i6.f15678V != null && (viewGroup2 = componentCallbacksC3594i6.f15677U) != null) {
                                AbstractC3582F.m17010r(viewGroup2, componentCallbacksC3594i6.m17181Q()).m17015h(this);
                            }
                            this.f15865c.f15696n = 3;
                            break;
                        case 4:
                            m17489u();
                            break;
                        case 5:
                            componentCallbacksC3594i.f15696n = 5;
                            break;
                        case 6:
                            m17482n();
                            break;
                    }
                } else {
                    switch (i8 + 1) {
                        case 0:
                            m17472c();
                            break;
                        case 1:
                            m17474e();
                            break;
                        case 2:
                            m17479j();
                            m17475f();
                            break;
                        case 3:
                            m17470a();
                            break;
                        case 4:
                            if (componentCallbacksC3594i.f15678V != null && (viewGroup3 = componentCallbacksC3594i.f15677U) != null) {
                                AbstractC3582F.m17010r(viewGroup3, componentCallbacksC3594i.m17181Q()).m17013f(AbstractC3582F.c.b.m17043i(this.f15865c.f15678V.getVisibility()), this);
                            }
                            this.f15865c.f15696n = 4;
                            break;
                        case 5:
                            m17488t();
                            break;
                        case 6:
                            componentCallbacksC3594i.f15696n = 6;
                            break;
                        case 7:
                            m17484p();
                            break;
                    }
                }
                z8 = true;
            }
        } finally {
            this.f15866d = false;
        }
    }

    /* JADX INFO: renamed from: n */
    void m17482n() {
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f15865c);
        }
        this.f15865c.m17230p1();
        this.f15863a.m17307f(this.f15865c, false);
    }

    /* JADX INFO: renamed from: o */
    void m17483o(ClassLoader classLoader) {
        Bundle bundle = this.f15865c.f15698o;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.f15865c.f15698o.getBundle("savedInstanceState") == null) {
            this.f15865c.f15698o.putBundle("savedInstanceState", new Bundle());
        }
        ComponentCallbacksC3594i componentCallbacksC3594i = this.f15865c;
        componentCallbacksC3594i.f15700p = componentCallbacksC3594i.f15698o.getSparseParcelableArray("viewState");
        ComponentCallbacksC3594i componentCallbacksC3594i2 = this.f15865c;
        componentCallbacksC3594i2.f15701q = componentCallbacksC3594i2.f15698o.getBundle("viewRegistryState");
        C3606u c3606u = (C3606u) this.f15865c.f15698o.getParcelable("state");
        if (c3606u != null) {
            ComponentCallbacksC3594i componentCallbacksC3594i3 = this.f15865c;
            componentCallbacksC3594i3.f15706v = c3606u.f15861y;
            componentCallbacksC3594i3.f15707w = c3606u.f15862z;
            Boolean bool = componentCallbacksC3594i3.f15702r;
            if (bool != null) {
                componentCallbacksC3594i3.f15680X = bool.booleanValue();
                this.f15865c.f15702r = null;
            } else {
                componentCallbacksC3594i3.f15680X = c3606u.f15849A;
            }
        }
        ComponentCallbacksC3594i componentCallbacksC3594i4 = this.f15865c;
        if (componentCallbacksC3594i4.f15680X) {
            return;
        }
        componentCallbacksC3594i4.f15679W = true;
    }

    /* JADX INFO: renamed from: p */
    void m17484p() {
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f15865c);
        }
        View viewM17161J = this.f15865c.m17161J();
        if (viewM17161J != null && m17469l(viewM17161J)) {
            boolean zRequestFocus = viewM17161J.requestFocus();
            if (AbstractC3602q.m17317H0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("requestFocus: Restoring focused view ");
                sb.append(viewM17161J);
                sb.append(" ");
                sb.append(zRequestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(this.f15865c);
                sb.append(" resulting in focused view ");
                sb.append(this.f15865c.f15678V.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        this.f15865c.m17172M1(null);
        this.f15865c.m17237t1();
        this.f15863a.m17310i(this.f15865c, false);
        this.f15864b.m17491B(this.f15865c.f15703s, null);
        ComponentCallbacksC3594i componentCallbacksC3594i = this.f15865c;
        componentCallbacksC3594i.f15698o = null;
        componentCallbacksC3594i.f15700p = null;
        componentCallbacksC3594i.f15701q = null;
    }

    /* JADX INFO: renamed from: q */
    Bundle m17485q() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        ComponentCallbacksC3594i componentCallbacksC3594i = this.f15865c;
        if (componentCallbacksC3594i.f15696n == -1 && (bundle = componentCallbacksC3594i.f15698o) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new C3606u(this.f15865c));
        if (this.f15865c.f15696n > -1) {
            Bundle bundle3 = new Bundle();
            this.f15865c.m17239u1(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f15863a.m17311j(this.f15865c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f15865c.f15693k0.m13193e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleM17404g1 = this.f15865c.f15665I.m17404g1();
            if (!bundleM17404g1.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleM17404g1);
            }
            if (this.f15865c.f15678V != null) {
                m17486r();
            }
            SparseArray<? extends Parcelable> sparseArray = this.f15865c.f15700p;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f15865c.f15701q;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f15865c.f15704t;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: r */
    void m17486r() {
        if (this.f15865c.f15678V == null) {
            return;
        }
        if (AbstractC3602q.m17317H0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f15865c + " with view " + this.f15865c.f15678V);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f15865c.f15678V.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f15865c.f15700p = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f15865c.f15690h0.m17000h(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f15865c.f15701q = bundle;
    }

    /* JADX INFO: renamed from: s */
    void m17487s(int i8) {
        this.f15867e = i8;
    }

    /* JADX INFO: renamed from: t */
    void m17488t() {
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f15865c);
        }
        this.f15865c.m17242v1();
        this.f15863a.m17312k(this.f15865c, false);
    }

    /* JADX INFO: renamed from: u */
    void m17489u() {
        if (AbstractC3602q.m17317H0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f15865c);
        }
        this.f15865c.m17244w1();
        this.f15863a.m17313l(this.f15865c, false);
    }

    C3607v(C3601p c3601p, C3608w c3608w, ClassLoader classLoader, AbstractC3598m abstractC3598m, Bundle bundle) {
        this.f15863a = c3601p;
        this.f15864b = c3608w;
        ComponentCallbacksC3594i componentCallbacksC3594iM17466a = ((C3606u) bundle.getParcelable("state")).m17466a(abstractC3598m, classLoader);
        this.f15865c = componentCallbacksC3594iM17466a;
        componentCallbacksC3594iM17466a.f15698o = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        componentCallbacksC3594iM17466a.m17163J1(bundle2);
        if (AbstractC3602q.m17317H0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + componentCallbacksC3594iM17466a);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.v$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ View f15868n;

        a(View view) {
            this.f15868n = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f15868n.removeOnAttachStateChangeListener(this);
            AbstractC1883a0.m8985a0(this.f15868n);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    C3607v(C3601p c3601p, C3608w c3608w, ComponentCallbacksC3594i componentCallbacksC3594i, Bundle bundle) {
        this.f15863a = c3601p;
        this.f15864b = c3608w;
        this.f15865c = componentCallbacksC3594i;
        componentCallbacksC3594i.f15700p = null;
        componentCallbacksC3594i.f15701q = null;
        componentCallbacksC3594i.f15662F = 0;
        componentCallbacksC3594i.f15659C = false;
        componentCallbacksC3594i.f15709y = false;
        ComponentCallbacksC3594i componentCallbacksC3594i2 = componentCallbacksC3594i.f15705u;
        componentCallbacksC3594i.f15706v = componentCallbacksC3594i2 != null ? componentCallbacksC3594i2.f15703s : null;
        componentCallbacksC3594i.f15705u = null;
        componentCallbacksC3594i.f15698o = bundle;
        componentCallbacksC3594i.f15704t = bundle.getBundle("arguments");
    }
}
