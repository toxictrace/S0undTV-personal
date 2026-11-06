package androidx.leanback.widget;

import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC4113f;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.leanback.widget.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3774z extends RecyclerView.AbstractC4083h {

    /* JADX INFO: renamed from: d */
    final RecyclerView f17187d;

    /* JADX INFO: renamed from: e */
    private final boolean f17188e;

    /* JADX INFO: renamed from: f */
    private final f f17189f;

    /* JADX INFO: renamed from: g */
    private final e f17190g;

    /* JADX INFO: renamed from: h */
    private final d f17191h;

    /* JADX INFO: renamed from: i */
    private final c f17192i;

    /* JADX INFO: renamed from: j */
    final List f17193j;

    /* JADX INFO: renamed from: k */
    private g f17194k;

    /* JADX INFO: renamed from: l */
    final C3661D f17195l;

    /* JADX INFO: renamed from: m */
    C3653A f17196m;

    /* JADX INFO: renamed from: n */
    AbstractC3744m f17197n;

    /* JADX INFO: renamed from: o */
    private final View.OnClickListener f17198o = new a();

    /* JADX INFO: renamed from: androidx.leanback.widget.z$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view == null || view.getWindowToken() == null || !C3774z.this.f17187d.isAttachedToWindow()) {
                return;
            }
            C3661D.h hVar = (C3661D.h) C3774z.this.f17187d.m20952n0(view);
            C3772y c3772yM18026O = hVar.m18026O();
            if (c3772yM18026O.m18866x()) {
                C3774z c3774z = C3774z.this;
                c3774z.f17196m.m17948g(c3774z, hVar);
            } else {
                if (c3772yM18026O.m18862t()) {
                    C3774z.this.m18891T(hVar);
                    return;
                }
                C3774z.this.m18889R(hVar);
                if (!c3772yM18026O.m18840D() || c3772yM18026O.m18867y()) {
                    return;
                }
                C3774z.this.m18891T(hVar);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.z$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractC4113f.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f17200a;

        b(List list) {
            this.f17200a = list;
        }

        @Override // androidx.recyclerview.widget.AbstractC4113f.b
        /* JADX INFO: renamed from: a */
        public boolean mo5195a(int i8, int i9) {
            return C3774z.this.f17197n.mo17966a((C3772y) this.f17200a.get(i8), (C3772y) C3774z.this.f17193j.get(i9));
        }

        @Override // androidx.recyclerview.widget.AbstractC4113f.b
        /* JADX INFO: renamed from: b */
        public boolean mo5196b(int i8, int i9) {
            return C3774z.this.f17197n.mo17967b((C3772y) this.f17200a.get(i8), (C3772y) C3774z.this.f17193j.get(i9));
        }

        @Override // androidx.recyclerview.widget.AbstractC4113f.b
        /* JADX INFO: renamed from: c */
        public Object mo5197c(int i8, int i9) {
            return C3774z.this.f17197n.m18638c((C3772y) this.f17200a.get(i8), (C3772y) C3774z.this.f17193j.get(i9));
        }

        @Override // androidx.recyclerview.widget.AbstractC4113f.b
        /* JADX INFO: renamed from: d */
        public int mo5198d() {
            return C3774z.this.f17193j.size();
        }

        @Override // androidx.recyclerview.widget.AbstractC4113f.b
        /* JADX INFO: renamed from: e */
        public int mo5199e() {
            return this.f17200a.size();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.z$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class c implements InterfaceC3655B.a {
        c() {
        }

        @Override // androidx.leanback.widget.InterfaceC3655B.a
        /* JADX INFO: renamed from: a */
        public void mo17954a(View view) {
            C3774z c3774z = C3774z.this;
            c3774z.f17196m.m17944c(c3774z, (EditText) view);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.z$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class d implements TextView.OnEditorActionListener, InterfaceC3679H.a {
        d() {
        }

        @Override // androidx.leanback.widget.InterfaceC3679H.a
        /* JADX INFO: renamed from: a */
        public boolean mo18289a(EditText editText, int i8, KeyEvent keyEvent) {
            if (i8 == 4 && keyEvent.getAction() == 1) {
                C3774z c3774z = C3774z.this;
                c3774z.f17196m.m17945d(c3774z, editText);
                return true;
            }
            if (i8 != 66 || keyEvent.getAction() != 1) {
                return false;
            }
            C3774z c3774z2 = C3774z.this;
            c3774z2.f17196m.m17944c(c3774z2, editText);
            return true;
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i8, KeyEvent keyEvent) {
            if (i8 == 5 || i8 == 6) {
                C3774z c3774z = C3774z.this;
                c3774z.f17196m.m17944c(c3774z, textView);
                return true;
            }
            if (i8 != 1) {
                return false;
            }
            C3774z c3774z2 = C3774z.this;
            c3774z2.f17196m.m17945d(c3774z2, textView);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.z$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class e implements View.OnFocusChangeListener {

        /* JADX INFO: renamed from: a */
        private i f17204a;

        /* JADX INFO: renamed from: b */
        private View f17205b;

        e(i iVar) {
            this.f17204a = iVar;
        }

        /* JADX INFO: renamed from: a */
        public void m18893a() {
            if (this.f17205b == null || !C3774z.this.f17187d.isAttachedToWindow()) {
                return;
            }
            RecyclerView.AbstractC4075F abstractC4075FM20952n0 = C3774z.this.f17187d.m20952n0(this.f17205b);
            if (abstractC4075FM20952n0 == null) {
                Log.w("GuidedActionAdapter", "RecyclerView returned null view holder", new Throwable());
            } else {
                C3774z.this.f17195l.m18013r((C3661D.h) abstractC4075FM20952n0, false);
            }
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z8) {
            if (C3774z.this.f17187d.isAttachedToWindow()) {
                C3661D.h hVar = (C3661D.h) C3774z.this.f17187d.m20952n0(view);
                if (z8) {
                    this.f17205b = view;
                    i iVar = this.f17204a;
                    if (iVar != null) {
                        iVar.mo17777j(hVar.m18026O());
                    }
                } else if (this.f17205b == view) {
                    C3774z.this.f17195l.m18015t(hVar);
                    this.f17205b = null;
                }
                C3774z.this.f17195l.m18013r(hVar, z8);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.z$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class f implements View.OnKeyListener {

        /* JADX INFO: renamed from: n */
        private boolean f17207n = false;

        f() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i8, KeyEvent keyEvent) {
            if (view == null || keyEvent == null || !C3774z.this.f17187d.isAttachedToWindow()) {
                return false;
            }
            if (i8 == 23 || i8 == 66 || i8 == 160 || i8 == 99 || i8 == 100) {
                C3661D.h hVar = (C3661D.h) C3774z.this.f17187d.m20952n0(view);
                C3772y c3772yM18026O = hVar.m18026O();
                if (!c3772yM18026O.m18840D() || c3772yM18026O.m18867y()) {
                    keyEvent.getAction();
                    return true;
                }
                int action = keyEvent.getAction();
                if (action != 0) {
                    if (action == 1 && this.f17207n) {
                        this.f17207n = false;
                        C3774z.this.f17195l.m18014s(hVar, false);
                        return false;
                    }
                } else if (!this.f17207n) {
                    this.f17207n = true;
                    C3774z.this.f17195l.m18014s(hVar, true);
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.z$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface g {
        /* JADX INFO: renamed from: a */
        void mo17796a(C3772y c3772y);
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.z$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface h {
        /* JADX INFO: renamed from: a */
        long mo17792a(C3772y c3772y);

        /* JADX INFO: renamed from: b */
        void mo17793b();

        /* JADX INFO: renamed from: c */
        void mo17794c(C3772y c3772y);

        /* JADX INFO: renamed from: d */
        void mo17795d();
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.z$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface i {
        /* JADX INFO: renamed from: j */
        void mo17777j(C3772y c3772y);
    }

    public C3774z(List list, g gVar, i iVar, C3661D c3661d, boolean z8) {
        this.f17193j = list == null ? new ArrayList() : new ArrayList(list);
        this.f17194k = gVar;
        this.f17195l = c3661d;
        this.f17189f = new f();
        this.f17190g = new e(iVar);
        this.f17191h = new d();
        this.f17192i = new c();
        this.f17188e = z8;
        if (!z8) {
            this.f17197n = C3659C.m17965f();
        }
        this.f17187d = z8 ? c3661d.m18006k() : c3661d.m18003c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: V */
    private void m18884V(EditText editText) {
        if (editText != 0) {
            editText.setPrivateImeOptions("escapeNorth");
            editText.setOnEditorActionListener(this.f17191h);
            if (editText instanceof InterfaceC3679H) {
                ((InterfaceC3679H) editText).setImeKeyListener(this.f17191h);
            }
            if (editText instanceof InterfaceC3655B) {
                ((InterfaceC3655B) editText).setOnAutofillListener(this.f17192i);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: C */
    public void mo5148C(RecyclerView.AbstractC4075F abstractC4075F, int i8) {
        if (i8 >= this.f17193j.size()) {
            return;
        }
        C3772y c3772y = (C3772y) this.f17193j.get(i8);
        this.f17195l.m18019x((C3661D.h) abstractC4075F, c3772y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: E */
    public RecyclerView.AbstractC4075F mo5149E(ViewGroup viewGroup, int i8) {
        C3661D.h hVarM17982A = this.f17195l.m17982A(viewGroup, i8);
        View view = hVarM17982A.f18936n;
        view.setOnKeyListener(this.f17189f);
        view.setOnClickListener(this.f17198o);
        view.setOnFocusChangeListener(this.f17190g);
        m18884V(hVarM17982A.m18029R());
        m18884V(hVarM17982A.m18028Q());
        return hVarM17982A;
    }

    /* JADX INFO: renamed from: N */
    public C3661D.h m18885N(View view) {
        RecyclerView recyclerView;
        if (!this.f17187d.isAttachedToWindow()) {
            return null;
        }
        ViewParent parent = view.getParent();
        while (true) {
            recyclerView = this.f17187d;
            if (parent == recyclerView || parent == null) {
                break;
            }
            view = parent;
            parent = parent.getParent();
        }
        if (parent != null) {
            return (C3661D.h) recyclerView.m20952n0(view);
        }
        return null;
    }

    /* JADX INFO: renamed from: O */
    public int m18886O() {
        return this.f17193j.size();
    }

    /* JADX INFO: renamed from: P */
    public C3661D m18887P() {
        return this.f17195l;
    }

    /* JADX INFO: renamed from: Q */
    public C3772y m18888Q(int i8) {
        return (C3772y) this.f17193j.get(i8);
    }

    /* JADX INFO: renamed from: R */
    public void m18889R(C3661D.h hVar) {
        C3772y c3772yM18026O = hVar.m18026O();
        int iM18852j = c3772yM18026O.m18852j();
        if (!this.f17187d.isAttachedToWindow() || iM18852j == 0) {
            return;
        }
        if (iM18852j != -1) {
            int size = this.f17193j.size();
            for (int i8 = 0; i8 < size; i8++) {
                C3772y c3772y = (C3772y) this.f17193j.get(i8);
                if (c3772y != c3772yM18026O && c3772y.m18852j() == iM18852j && c3772y.m18837A()) {
                    c3772y.m18846K(false);
                    C3661D.h hVar2 = (C3661D.h) this.f17187d.m20933e0(i8);
                    if (hVar2 != null) {
                        this.f17195l.m18012q(hVar2, false);
                    }
                }
            }
        }
        if (!c3772yM18026O.m18837A()) {
            c3772yM18026O.m18846K(true);
            this.f17195l.m18012q(hVar, true);
        } else if (iM18852j == -1) {
            c3772yM18026O.m18846K(false);
            this.f17195l.m18012q(hVar, false);
        }
    }

    /* JADX INFO: renamed from: S */
    public int m18890S(C3772y c3772y) {
        return this.f17193j.indexOf(c3772y);
    }

    /* JADX INFO: renamed from: T */
    public void m18891T(C3661D.h hVar) {
        g gVar = this.f17194k;
        if (gVar != null) {
            gVar.mo17796a(hVar.m18026O());
        }
    }

    /* JADX INFO: renamed from: U */
    public void m18892U(List list) {
        if (!this.f17188e) {
            this.f17195l.m18001a(false);
        }
        this.f17190g.m18893a();
        if (this.f17197n == null) {
            this.f17193j.clear();
            this.f17193j.addAll(list);
            m21083r();
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f17193j);
            this.f17193j.clear();
            this.f17193j.addAll(list);
            AbstractC4113f.m21481b(new b(arrayList)).m21497c(this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: m */
    public int mo5153m() {
        return this.f17193j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: o */
    public int mo6825o(int i8) {
        return this.f17195l.m18004i((C3772y) this.f17193j.get(i8));
    }
}
