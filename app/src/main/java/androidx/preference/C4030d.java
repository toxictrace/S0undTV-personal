package androidx.preference;

import android.R;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p101L1.AbstractC1540m;
import p135P.AbstractC1883a0;
import p317i.AbstractC6285a;

/* JADX INFO: renamed from: androidx.preference.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4030d extends RecyclerView.AbstractC4083h implements Preference.InterfaceC4014c {

    /* JADX INFO: renamed from: d */
    private PreferenceGroup f18645d;

    /* JADX INFO: renamed from: e */
    private List f18646e;

    /* JADX INFO: renamed from: f */
    private List f18647f;

    /* JADX INFO: renamed from: g */
    private List f18648g;

    /* JADX INFO: renamed from: i */
    private Runnable f18650i = new a();

    /* JADX INFO: renamed from: h */
    private Handler f18649h = new Handler();

    /* JADX INFO: renamed from: androidx.preference.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4030d.this.m20530U();
        }
    }

    /* JADX INFO: renamed from: androidx.preference.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements Preference.InterfaceC4015d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ PreferenceGroup f18652a;

        b(PreferenceGroup preferenceGroup) {
            this.f18652a = preferenceGroup;
        }

        @Override // androidx.preference.Preference.InterfaceC4015d
        /* JADX INFO: renamed from: a */
        public boolean mo20443a(Preference preference) {
            this.f18652a.m20455b1(Integer.MAX_VALUE);
            C4030d.this.mo20440c(preference);
            this.f18652a.m20449U0();
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.preference.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c {

        /* JADX INFO: renamed from: a */
        int f18654a;

        /* JADX INFO: renamed from: b */
        int f18655b;

        /* JADX INFO: renamed from: c */
        String f18656c;

        c(Preference preference) {
            this.f18656c = preference.getClass().getName();
            this.f18654a = preference.m20430w();
            this.f18655b = preference.m20385J();
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f18654a == cVar.f18654a && this.f18655b == cVar.f18655b && TextUtils.equals(this.f18656c, cVar.f18656c);
        }

        public int hashCode() {
            return ((((527 + this.f18654a) * 31) + this.f18655b) * 31) + this.f18656c.hashCode();
        }
    }

    public C4030d(PreferenceGroup preferenceGroup) {
        this.f18645d = preferenceGroup;
        this.f18645d.m20370A0(this);
        this.f18646e = new ArrayList();
        this.f18647f = new ArrayList();
        this.f18648g = new ArrayList();
        PreferenceGroup preferenceGroup2 = this.f18645d;
        if (preferenceGroup2 instanceof PreferenceScreen) {
            m21075L(((PreferenceScreen) preferenceGroup2).m20460e1());
        } else {
            m21075L(true);
        }
        m20530U();
    }

    /* JADX INFO: renamed from: N */
    private C4027a m20523N(PreferenceGroup preferenceGroup, List list) {
        C4027a c4027a = new C4027a(preferenceGroup.m20418p(), list, preferenceGroup.mo20425t());
        c4027a.m20372B0(new b(preferenceGroup));
        return c4027a;
    }

    /* JADX INFO: renamed from: O */
    private List m20524O(PreferenceGroup preferenceGroup) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iM20451W0 = preferenceGroup.m20451W0();
        int i8 = 0;
        for (int i9 = 0; i9 < iM20451W0; i9++) {
            Preference preferenceM20450V0 = preferenceGroup.m20450V0(i9);
            if (preferenceM20450V0.m20394P()) {
                if (!m20526R(preferenceGroup) || i8 < preferenceGroup.m20448T0()) {
                    arrayList.add(preferenceM20450V0);
                } else {
                    arrayList2.add(preferenceM20450V0);
                }
                if (preferenceM20450V0 instanceof PreferenceGroup) {
                    PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceM20450V0;
                    if (!preferenceGroup2.mo20452X0()) {
                        continue;
                    } else {
                        if (m20526R(preferenceGroup) && m20526R(preferenceGroup2)) {
                            throw new IllegalStateException("Nesting an expandable group inside of another expandable group is not supported!");
                        }
                        for (Preference preference : m20524O(preferenceGroup2)) {
                            if (!m20526R(preferenceGroup) || i8 < preferenceGroup.m20448T0()) {
                                arrayList.add(preference);
                            } else {
                                arrayList2.add(preference);
                            }
                            i8++;
                        }
                    }
                } else {
                    i8++;
                }
            }
        }
        if (m20526R(preferenceGroup) && i8 > preferenceGroup.m20448T0()) {
            arrayList.add(m20523N(preferenceGroup, arrayList2));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: P */
    private void m20525P(List list, PreferenceGroup preferenceGroup) {
        preferenceGroup.m20457d1();
        int iM20451W0 = preferenceGroup.m20451W0();
        for (int i8 = 0; i8 < iM20451W0; i8++) {
            Preference preferenceM20450V0 = preferenceGroup.m20450V0(i8);
            list.add(preferenceM20450V0);
            c cVar = new c(preferenceM20450V0);
            if (!this.f18648g.contains(cVar)) {
                this.f18648g.add(cVar);
            }
            if (preferenceM20450V0 instanceof PreferenceGroup) {
                PreferenceGroup preferenceGroup2 = (PreferenceGroup) preferenceM20450V0;
                if (preferenceGroup2.mo20452X0()) {
                    m20525P(list, preferenceGroup2);
                }
            }
            preferenceM20450V0.m20370A0(this);
        }
    }

    /* JADX INFO: renamed from: R */
    private boolean m20526R(PreferenceGroup preferenceGroup) {
        return preferenceGroup.m20448T0() != Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: Q */
    public Preference m20527Q(int i8) {
        if (i8 < 0 || i8 >= mo5153m()) {
            return null;
        }
        return (Preference) this.f18647f.get(i8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public void mo5148C(C4033g c4033g, int i8) {
        m20527Q(i8).mo20317W(c4033g);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public C4033g mo5149E(ViewGroup viewGroup, int i8) {
        c cVar = (c) this.f18648g.get(i8);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        TypedArray typedArrayObtainStyledAttributes = viewGroup.getContext().obtainStyledAttributes((AttributeSet) null, AbstractC1540m.f6615p);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC1540m.f6618q);
        if (drawable == null) {
            drawable = AbstractC6285a.m31210b(viewGroup.getContext(), R.drawable.list_selector_background);
        }
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = layoutInflaterFrom.inflate(cVar.f18654a, viewGroup, false);
        if (viewInflate.getBackground() == null) {
            AbstractC1883a0.m8997g0(viewInflate, drawable);
        }
        ViewGroup viewGroup2 = (ViewGroup) viewInflate.findViewById(R.id.widget_frame);
        if (viewGroup2 != null) {
            int i9 = cVar.f18655b;
            if (i9 != 0) {
                layoutInflaterFrom.inflate(i9, viewGroup2);
            } else {
                viewGroup2.setVisibility(8);
            }
        }
        return new C4033g(viewInflate);
    }

    /* JADX INFO: renamed from: U */
    void m20530U() {
        Iterator it = this.f18646e.iterator();
        while (it.hasNext()) {
            ((Preference) it.next()).m20370A0(null);
        }
        ArrayList arrayList = new ArrayList(this.f18646e.size());
        this.f18646e = arrayList;
        m20525P(arrayList, this.f18645d);
        this.f18647f = m20524O(this.f18645d);
        C4032f c4032fM20377E = this.f18645d.m20377E();
        if (c4032fM20377E != null) {
            c4032fM20377E.m20554j();
        }
        m21083r();
        Iterator it2 = this.f18646e.iterator();
        while (it2.hasNext()) {
            ((Preference) it2.next()).m20408i();
        }
    }

    @Override // androidx.preference.Preference.InterfaceC4014c
    /* JADX INFO: renamed from: c */
    public void mo20440c(Preference preference) {
        this.f18649h.removeCallbacks(this.f18650i);
        this.f18649h.post(this.f18650i);
    }

    @Override // androidx.preference.Preference.InterfaceC4014c
    /* JADX INFO: renamed from: e */
    public void mo20441e(Preference preference) {
        mo20440c(preference);
    }

    @Override // androidx.preference.Preference.InterfaceC4014c
    /* JADX INFO: renamed from: f */
    public void mo20442f(Preference preference) {
        int iIndexOf = this.f18647f.indexOf(preference);
        if (iIndexOf != -1) {
            m21085t(iIndexOf, preference);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: m */
    public int mo5153m() {
        return this.f18647f.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: n */
    public long mo18362n(int i8) {
        if (m21082q()) {
            return m20527Q(i8).mo20425t();
        }
        return -1L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: o */
    public int mo6825o(int i8) {
        c cVar = new c(m20527Q(i8));
        int iIndexOf = this.f18648g.indexOf(cVar);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        int size = this.f18648g.size();
        this.f18648g.add(cVar);
        return size;
    }
}
