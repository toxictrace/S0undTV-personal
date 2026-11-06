package androidx.leanback.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.leanback.widget.M */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3685M extends RecyclerView.AbstractC4083h implements InterfaceC3756q {

    /* JADX INFO: renamed from: d */
    private AbstractC3712T f16600d;

    /* JADX INFO: renamed from: e */
    e f16601e;

    /* JADX INFO: renamed from: f */
    private AbstractC3729e0 f16602f;

    /* JADX INFO: renamed from: g */
    InterfaceC3758r f16603g;

    /* JADX INFO: renamed from: h */
    private b f16604h;

    /* JADX INFO: renamed from: i */
    private ArrayList f16605i = new ArrayList();

    /* JADX INFO: renamed from: j */
    private AbstractC3712T.b f16606j = new a();

    /* JADX INFO: renamed from: androidx.leanback.widget.M$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC3712T.b {
        a() {
        }

        @Override // androidx.leanback.widget.AbstractC3712T.b
        /* JADX INFO: renamed from: a */
        public void mo17812a() {
            C3685M.this.m21083r();
        }

        @Override // androidx.leanback.widget.AbstractC3712T.b
        /* JADX INFO: renamed from: b */
        public void mo18363b(int i8, int i9) {
            C3685M.this.m21087v(i8, i9);
        }

        @Override // androidx.leanback.widget.AbstractC3712T.b
        /* JADX INFO: renamed from: c */
        public void mo17813c(int i8, int i9) {
            C3685M.this.m21088w(i8, i9);
        }

        @Override // androidx.leanback.widget.AbstractC3712T.b
        /* JADX INFO: renamed from: d */
        public void mo18364d(int i8, int i9, Object obj) {
            C3685M.this.m21089x(i8, i9, obj);
        }

        @Override // androidx.leanback.widget.AbstractC3712T.b
        /* JADX INFO: renamed from: e */
        public void mo17814e(int i8, int i9) {
            C3685M.this.m21090y(i8, i9);
        }

        @Override // androidx.leanback.widget.AbstractC3712T.b
        /* JADX INFO: renamed from: f */
        public void mo17815f(int i8, int i9) {
            C3685M.this.m21091z(i8, i9);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.M$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c implements View.OnFocusChangeListener {

        /* JADX INFO: renamed from: a */
        final View.OnFocusChangeListener f16608a;

        /* JADX INFO: renamed from: b */
        boolean f16609b;

        /* JADX INFO: renamed from: c */
        InterfaceC3758r f16610c;

        c(View.OnFocusChangeListener onFocusChangeListener, boolean z8, InterfaceC3758r interfaceC3758r) {
            this.f16608a = onFocusChangeListener;
            this.f16609b = z8;
            this.f16610c = interfaceC3758r;
        }

        /* JADX INFO: renamed from: a */
        void m18366a(boolean z8, InterfaceC3758r interfaceC3758r) {
            this.f16609b = z8;
            this.f16610c = interfaceC3758r;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z8) {
            if (this.f16609b) {
                view = (View) view.getParent();
            }
            this.f16610c.mo18712a(view, z8);
            View.OnFocusChangeListener onFocusChangeListener = this.f16608a;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(view, z8);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.M$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class d extends RecyclerView.AbstractC4075F implements InterfaceC3750p {

        /* JADX INFO: renamed from: H */
        final AbstractC3727d0 f16611H;

        /* JADX INFO: renamed from: I */
        final AbstractC3727d0.a f16612I;

        /* JADX INFO: renamed from: J */
        Object f16613J;

        /* JADX INFO: renamed from: K */
        Object f16614K;

        d(AbstractC3727d0 abstractC3727d0, View view, AbstractC3727d0.a aVar) {
            super(view);
            this.f16611H = abstractC3727d0;
            this.f16612I = aVar;
        }

        /* JADX INFO: renamed from: O */
        public final Object m18367O() {
            return this.f16614K;
        }

        /* JADX INFO: renamed from: P */
        public final Object m18368P() {
            return this.f16613J;
        }

        /* JADX INFO: renamed from: Q */
        public final AbstractC3727d0 m18369Q() {
            return this.f16611H;
        }

        /* JADX INFO: renamed from: R */
        public final AbstractC3727d0.a m18370R() {
            return this.f16612I;
        }

        /* JADX INFO: renamed from: S */
        public void m18371S(Object obj) {
            this.f16614K = obj;
        }

        @Override // androidx.leanback.widget.InterfaceC3750p
        /* JADX INFO: renamed from: a */
        public Object mo18037a(Class cls) {
            return this.f16612I.mo18037a(cls);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.M$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class e {
        /* JADX INFO: renamed from: a */
        public abstract View mo17805a(View view);

        /* JADX INFO: renamed from: b */
        public abstract void mo17806b(View view, View view2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: C */
    public final void mo5148C(RecyclerView.AbstractC4075F abstractC4075F, int i8) {
        d dVar = (d) abstractC4075F;
        Object objMo5191a = this.f16600d.mo5191a(i8);
        dVar.f16613J = objMo5191a;
        dVar.f16611H.mo4192c(dVar.f16612I, objMo5191a);
        mo18351R(dVar);
        b bVar = this.f16604h;
        if (bVar != null) {
            bVar.mo17866c(dVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: D */
    public final void mo18344D(RecyclerView.AbstractC4075F abstractC4075F, int i8, List list) {
        d dVar = (d) abstractC4075F;
        Object objMo5191a = this.f16600d.mo5191a(i8);
        dVar.f16613J = objMo5191a;
        dVar.f16611H.mo4193d(dVar.f16612I, objMo5191a, list);
        mo18351R(dVar);
        b bVar = this.f16604h;
        if (bVar != null) {
            bVar.m18365d(dVar, list);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: E */
    public final RecyclerView.AbstractC4075F mo5149E(ViewGroup viewGroup, int i8) {
        AbstractC3727d0.a aVarMo4194e;
        View viewMo17805a;
        AbstractC3727d0 abstractC3727d0 = (AbstractC3727d0) this.f16605i.get(i8);
        e eVar = this.f16601e;
        if (eVar != null) {
            viewMo17805a = eVar.mo17805a(viewGroup);
            aVarMo4194e = abstractC3727d0.mo4194e(viewGroup);
            this.f16601e.mo17806b(viewMo17805a, aVarMo4194e.f16892n);
        } else {
            aVarMo4194e = abstractC3727d0.mo4194e(viewGroup);
            viewMo17805a = aVarMo4194e.f16892n;
        }
        d dVar = new d(abstractC3727d0, viewMo17805a, aVarMo4194e);
        mo18352S(dVar);
        b bVar = this.f16604h;
        if (bVar != null) {
            bVar.mo17745e(dVar);
        }
        View view = dVar.f16612I.f16892n;
        View.OnFocusChangeListener onFocusChangeListener = view.getOnFocusChangeListener();
        InterfaceC3758r interfaceC3758r = this.f16603g;
        if (interfaceC3758r == null) {
            if (onFocusChangeListener instanceof c) {
                view.setOnFocusChangeListener(((c) onFocusChangeListener).f16608a);
            }
            return dVar;
        }
        if (onFocusChangeListener instanceof c) {
            ((c) onFocusChangeListener).m18366a(this.f16601e != null, interfaceC3758r);
        } else {
            view.setOnFocusChangeListener(new c(onFocusChangeListener, this.f16601e != null, interfaceC3758r));
        }
        this.f16603g.mo18713b(viewMo17805a);
        return dVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: G */
    public final boolean mo18345G(RecyclerView.AbstractC4075F abstractC4075F) {
        mo6817J(abstractC4075F);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: H */
    public final void mo6816H(RecyclerView.AbstractC4075F abstractC4075F) {
        d dVar = (d) abstractC4075F;
        mo18350Q(dVar);
        b bVar = this.f16604h;
        if (bVar != null) {
            bVar.mo17865b(dVar);
        }
        dVar.f16611H.mo4218g(dVar.f16612I);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: I */
    public final void mo18346I(RecyclerView.AbstractC4075F abstractC4075F) {
        d dVar = (d) abstractC4075F;
        dVar.f16611H.mo18569h(dVar.f16612I);
        mo18353T(dVar);
        b bVar = this.f16604h;
        if (bVar != null) {
            bVar.mo17867f(dVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: J */
    public final void mo6817J(RecyclerView.AbstractC4075F abstractC4075F) {
        d dVar = (d) abstractC4075F;
        dVar.f16611H.mo4195f(dVar.f16612I);
        mo18354U(dVar);
        b bVar = this.f16604h;
        if (bVar != null) {
            bVar.mo17889g(dVar);
        }
        dVar.f16613J = null;
    }

    /* JADX INFO: renamed from: N */
    public void m18347N() {
        m18355V(null);
    }

    /* JADX INFO: renamed from: O */
    public ArrayList m18348O() {
        return this.f16605i;
    }

    /* JADX INFO: renamed from: V */
    public void m18355V(AbstractC3712T abstractC3712T) {
        AbstractC3712T abstractC3712T2 = this.f16600d;
        if (abstractC3712T == abstractC3712T2) {
            return;
        }
        if (abstractC3712T2 != null) {
            abstractC3712T2.m18488q(this.f16606j);
        }
        this.f16600d = abstractC3712T;
        if (abstractC3712T == null) {
            m21083r();
            return;
        }
        abstractC3712T.m18486n(this.f16606j);
        if (m21082q() != this.f16600d.m18478e()) {
            m21075L(this.f16600d.m18478e());
        }
        m21083r();
    }

    /* JADX INFO: renamed from: W */
    public void m18356W(b bVar) {
        this.f16604h = bVar;
    }

    /* JADX INFO: renamed from: X */
    void m18357X(InterfaceC3758r interfaceC3758r) {
        this.f16603g = interfaceC3758r;
    }

    /* JADX INFO: renamed from: Y */
    public void m18358Y(AbstractC3729e0 abstractC3729e0) {
        this.f16602f = abstractC3729e0;
        m21083r();
    }

    /* JADX INFO: renamed from: Z */
    public void m18359Z(ArrayList arrayList) {
        this.f16605i = arrayList;
    }

    @Override // androidx.leanback.widget.InterfaceC3756q
    /* JADX INFO: renamed from: a */
    public InterfaceC3750p mo18360a(int i8) {
        return (InterfaceC3750p) this.f16605i.get(i8);
    }

    /* JADX INFO: renamed from: a0 */
    public void m18361a0(e eVar) {
        this.f16601e = eVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: m */
    public int mo5153m() {
        AbstractC3712T abstractC3712T = this.f16600d;
        if (abstractC3712T != null) {
            return abstractC3712T.mo5194p();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: n */
    public long mo18362n(int i8) {
        return this.f16600d.m18475b(i8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: o */
    public int mo6825o(int i8) {
        AbstractC3729e0 abstractC3729e0M18477d = this.f16602f;
        if (abstractC3729e0M18477d == null) {
            abstractC3729e0M18477d = this.f16600d.m18477d();
        }
        AbstractC3727d0 abstractC3727d0Mo17673a = abstractC3729e0M18477d.mo17673a(this.f16600d.mo5191a(i8));
        int iIndexOf = this.f16605i.indexOf(abstractC3727d0Mo17673a);
        if (iIndexOf < 0) {
            this.f16605i.add(abstractC3727d0Mo17673a);
            iIndexOf = this.f16605i.indexOf(abstractC3727d0Mo17673a);
            mo18349P(abstractC3727d0Mo17673a, iIndexOf);
            b bVar = this.f16604h;
            if (bVar != null) {
                bVar.mo17888a(abstractC3727d0Mo17673a, iIndexOf);
            }
        }
        return iIndexOf;
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.M$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b {
        /* JADX INFO: renamed from: d */
        public void m18365d(d dVar, List list) {
            mo17866c(dVar);
        }

        /* JADX INFO: renamed from: e */
        public abstract void mo17745e(d dVar);

        /* JADX INFO: renamed from: b */
        public void mo17865b(d dVar) {
        }

        /* JADX INFO: renamed from: c */
        public void mo17866c(d dVar) {
        }

        /* JADX INFO: renamed from: f */
        public void mo17867f(d dVar) {
        }

        /* JADX INFO: renamed from: g */
        public void mo17889g(d dVar) {
        }

        /* JADX INFO: renamed from: a */
        public void mo17888a(AbstractC3727d0 abstractC3727d0, int i8) {
        }
    }

    /* JADX INFO: renamed from: Q */
    protected void mo18350Q(d dVar) {
    }

    /* JADX INFO: renamed from: R */
    protected void mo18351R(d dVar) {
    }

    /* JADX INFO: renamed from: S */
    protected void mo18352S(d dVar) {
    }

    /* JADX INFO: renamed from: T */
    protected void mo18353T(d dVar) {
    }

    /* JADX INFO: renamed from: U */
    protected void mo18354U(d dVar) {
    }

    /* JADX INFO: renamed from: P */
    protected void mo18349P(AbstractC3727d0 abstractC3727d0, int i8) {
    }
}
