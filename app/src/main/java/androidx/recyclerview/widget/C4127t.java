package androidx.recyclerview.widget;

import p126O.C1768f;
import p126O.InterfaceC1767e;
import p408s.C7169i;
import p408s.C7176p;

/* JADX INFO: renamed from: androidx.recyclerview.widget.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4127t {

    /* JADX INFO: renamed from: a */
    final C7176p f19267a = new C7176p();

    /* JADX INFO: renamed from: b */
    final C7169i f19268b = new C7169i();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {

        /* JADX INFO: renamed from: d */
        static InterfaceC1767e f19269d = new C1768f(20);

        /* JADX INFO: renamed from: a */
        int f19270a;

        /* JADX INFO: renamed from: b */
        RecyclerView.AbstractC4089n.b f19271b;

        /* JADX INFO: renamed from: c */
        RecyclerView.AbstractC4089n.b f19272c;

        private a() {
        }

        /* JADX INFO: renamed from: a */
        static void m21639a() {
            while (f19269d.mo8435b() != null) {
            }
        }

        /* JADX INFO: renamed from: b */
        static a m21640b() {
            a aVar = (a) f19269d.mo8435b();
            return aVar == null ? new a() : aVar;
        }

        /* JADX INFO: renamed from: c */
        static void m21641c(a aVar) {
            aVar.f19270a = 0;
            aVar.f19271b = null;
            aVar.f19272c = null;
            f19269d.mo8434a(aVar);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.t$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface b {
        /* JADX INFO: renamed from: a */
        void mo21047a(RecyclerView.AbstractC4075F abstractC4075F);

        /* JADX INFO: renamed from: b */
        void mo21048b(RecyclerView.AbstractC4075F abstractC4075F, RecyclerView.AbstractC4089n.b bVar, RecyclerView.AbstractC4089n.b bVar2);

        /* JADX INFO: renamed from: c */
        void mo21049c(RecyclerView.AbstractC4075F abstractC4075F, RecyclerView.AbstractC4089n.b bVar, RecyclerView.AbstractC4089n.b bVar2);

        /* JADX INFO: renamed from: d */
        void mo21050d(RecyclerView.AbstractC4075F abstractC4075F, RecyclerView.AbstractC4089n.b bVar, RecyclerView.AbstractC4089n.b bVar2);
    }

    C4127t() {
    }

    /* JADX INFO: renamed from: l */
    private RecyclerView.AbstractC4089n.b m21622l(RecyclerView.AbstractC4075F abstractC4075F, int i8) {
        a aVar;
        RecyclerView.AbstractC4089n.b bVar;
        int iM33876d = this.f19267a.m33876d(abstractC4075F);
        if (iM33876d >= 0 && (aVar = (a) this.f19267a.m33878j(iM33876d)) != null) {
            int i9 = aVar.f19270a;
            if ((i9 & i8) != 0) {
                int i10 = (~i8) & i9;
                aVar.f19270a = i10;
                if (i8 == 4) {
                    bVar = aVar.f19271b;
                } else {
                    if (i8 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    bVar = aVar.f19272c;
                }
                if ((i10 & 12) == 0) {
                    this.f19267a.mo32274h(iM33876d);
                    a.m21641c(aVar);
                }
                return bVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    void m21623a(RecyclerView.AbstractC4075F abstractC4075F, RecyclerView.AbstractC4089n.b bVar) {
        a aVarM21640b = (a) this.f19267a.get(abstractC4075F);
        if (aVarM21640b == null) {
            aVarM21640b = a.m21640b();
            this.f19267a.put(abstractC4075F, aVarM21640b);
        }
        aVarM21640b.f19270a |= 2;
        aVarM21640b.f19271b = bVar;
    }

    /* JADX INFO: renamed from: b */
    void m21624b(RecyclerView.AbstractC4075F abstractC4075F) {
        a aVarM21640b = (a) this.f19267a.get(abstractC4075F);
        if (aVarM21640b == null) {
            aVarM21640b = a.m21640b();
            this.f19267a.put(abstractC4075F, aVarM21640b);
        }
        aVarM21640b.f19270a |= 1;
    }

    /* JADX INFO: renamed from: c */
    void m21625c(long j8, RecyclerView.AbstractC4075F abstractC4075F) {
        this.f19268b.m33835j(j8, abstractC4075F);
    }

    /* JADX INFO: renamed from: d */
    void m21626d(RecyclerView.AbstractC4075F abstractC4075F, RecyclerView.AbstractC4089n.b bVar) {
        a aVarM21640b = (a) this.f19267a.get(abstractC4075F);
        if (aVarM21640b == null) {
            aVarM21640b = a.m21640b();
            this.f19267a.put(abstractC4075F, aVarM21640b);
        }
        aVarM21640b.f19272c = bVar;
        aVarM21640b.f19270a |= 8;
    }

    /* JADX INFO: renamed from: e */
    void m21627e(RecyclerView.AbstractC4075F abstractC4075F, RecyclerView.AbstractC4089n.b bVar) {
        a aVarM21640b = (a) this.f19267a.get(abstractC4075F);
        if (aVarM21640b == null) {
            aVarM21640b = a.m21640b();
            this.f19267a.put(abstractC4075F, aVarM21640b);
        }
        aVarM21640b.f19271b = bVar;
        aVarM21640b.f19270a |= 4;
    }

    /* JADX INFO: renamed from: f */
    void m21628f() {
        this.f19267a.clear();
        this.f19268b.m33828b();
    }

    /* JADX INFO: renamed from: g */
    RecyclerView.AbstractC4075F m21629g(long j8) {
        return (RecyclerView.AbstractC4075F) this.f19268b.m33831e(j8);
    }

    /* JADX INFO: renamed from: h */
    boolean m21630h(RecyclerView.AbstractC4075F abstractC4075F) {
        a aVar = (a) this.f19267a.get(abstractC4075F);
        return (aVar == null || (aVar.f19270a & 1) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    boolean m21631i(RecyclerView.AbstractC4075F abstractC4075F) {
        a aVar = (a) this.f19267a.get(abstractC4075F);
        return (aVar == null || (aVar.f19270a & 4) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    void m21632j() {
        a.m21639a();
    }

    /* JADX INFO: renamed from: k */
    public void m21633k(RecyclerView.AbstractC4075F abstractC4075F) {
        m21637p(abstractC4075F);
    }

    /* JADX INFO: renamed from: m */
    RecyclerView.AbstractC4089n.b m21634m(RecyclerView.AbstractC4075F abstractC4075F) {
        return m21622l(abstractC4075F, 8);
    }

    /* JADX INFO: renamed from: n */
    RecyclerView.AbstractC4089n.b m21635n(RecyclerView.AbstractC4075F abstractC4075F) {
        return m21622l(abstractC4075F, 4);
    }

    /* JADX INFO: renamed from: o */
    void m21636o(b bVar) {
        for (int size = this.f19267a.size() - 1; size >= 0; size--) {
            RecyclerView.AbstractC4075F abstractC4075F = (RecyclerView.AbstractC4075F) this.f19267a.m33877f(size);
            a aVar = (a) this.f19267a.mo32274h(size);
            int i8 = aVar.f19270a;
            if ((i8 & 3) == 3) {
                bVar.mo21047a(abstractC4075F);
            } else if ((i8 & 1) != 0) {
                RecyclerView.AbstractC4089n.b bVar2 = aVar.f19271b;
                if (bVar2 == null) {
                    bVar.mo21047a(abstractC4075F);
                } else {
                    bVar.mo21049c(abstractC4075F, bVar2, aVar.f19272c);
                }
            } else if ((i8 & 14) == 14) {
                bVar.mo21048b(abstractC4075F, aVar.f19271b, aVar.f19272c);
            } else if ((i8 & 12) == 12) {
                bVar.mo21050d(abstractC4075F, aVar.f19271b, aVar.f19272c);
            } else if ((i8 & 4) != 0) {
                bVar.mo21049c(abstractC4075F, aVar.f19271b, null);
            } else if ((i8 & 8) != 0) {
                bVar.mo21048b(abstractC4075F, aVar.f19271b, aVar.f19272c);
            }
            a.m21641c(aVar);
        }
    }

    /* JADX INFO: renamed from: p */
    void m21637p(RecyclerView.AbstractC4075F abstractC4075F) {
        a aVar = (a) this.f19267a.get(abstractC4075F);
        if (aVar == null) {
            return;
        }
        aVar.f19270a &= -2;
    }

    /* JADX INFO: renamed from: q */
    void m21638q(RecyclerView.AbstractC4075F abstractC4075F) {
        for (int iM33838p = this.f19268b.m33838p() - 1; iM33838p >= 0; iM33838p--) {
            if (abstractC4075F == this.f19268b.m33839q(iM33838p)) {
                this.f19268b.m33837o(iM33838p);
                break;
            }
        }
        a aVar = (a) this.f19267a.remove(abstractC4075F);
        if (aVar != null) {
            a.m21641c(aVar);
        }
    }
}
