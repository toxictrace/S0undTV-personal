package androidx.leanback.app;

import androidx.leanback.widget.AbstractC3712T;
import androidx.leanback.widget.AbstractC3741k0;

/* JADX INFO: renamed from: androidx.leanback.app.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3623l extends AbstractC3712T {

    /* JADX INFO: renamed from: d */
    private final AbstractC3712T f16195d;

    /* JADX INFO: renamed from: e */
    int f16196e;

    /* JADX INFO: renamed from: f */
    final AbstractC3712T.b f16197f;

    /* JADX INFO: renamed from: androidx.leanback.app.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class a extends AbstractC3712T.b {
        a() {
        }

        @Override // androidx.leanback.widget.AbstractC3712T.b
        /* JADX INFO: renamed from: a */
        public void mo17812a() {
            C3623l.this.m17811v();
            C3623l.this.m18479g();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.app.l$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class b extends AbstractC3712T.b {
        b() {
        }

        @Override // androidx.leanback.widget.AbstractC3712T.b
        /* JADX INFO: renamed from: a */
        public void mo17812a() {
            C3623l.this.m17811v();
            m17816g(16, -1, -1);
        }

        @Override // androidx.leanback.widget.AbstractC3712T.b
        /* JADX INFO: renamed from: c */
        public void mo17813c(int i8, int i9) {
            int i10 = C3623l.this.f16196e;
            if (i8 <= i10) {
                m17816g(2, i8, Math.min(i9, (i10 - i8) + 1));
            }
        }

        @Override // androidx.leanback.widget.AbstractC3712T.b
        /* JADX INFO: renamed from: e */
        public void mo17814e(int i8, int i9) {
            C3623l c3623l = C3623l.this;
            int i10 = c3623l.f16196e;
            if (i8 <= i10) {
                c3623l.f16196e = i10 + i9;
                m17816g(4, i8, i9);
                return;
            }
            c3623l.m17811v();
            int i11 = C3623l.this.f16196e;
            if (i11 > i10) {
                m17816g(4, i10 + 1, i11 - i10);
            }
        }

        @Override // androidx.leanback.widget.AbstractC3712T.b
        /* JADX INFO: renamed from: f */
        public void mo17815f(int i8, int i9) {
            int i10 = (i8 + i9) - 1;
            C3623l c3623l = C3623l.this;
            int i11 = c3623l.f16196e;
            if (i10 < i11) {
                c3623l.f16196e = i11 - i9;
                m17816g(8, i8, i9);
                return;
            }
            c3623l.m17811v();
            int i12 = C3623l.this.f16196e;
            int i13 = i11 - i12;
            if (i13 > 0) {
                m17816g(8, Math.min(i12 + 1, i8), i13);
            }
        }

        /* JADX INFO: renamed from: g */
        protected void m17816g(int i8, int i9, int i10) {
            C3623l.this.m17810u(i8, i9, i10);
        }
    }

    public C3623l(AbstractC3712T abstractC3712T) {
        super(abstractC3712T.m18477d());
        this.f16195d = abstractC3712T;
        m17811v();
        if (abstractC3712T.mo5193f()) {
            this.f16197f = new b();
        } else {
            this.f16197f = new a();
        }
        m17808s();
    }

    @Override // androidx.leanback.widget.AbstractC3712T
    /* JADX INFO: renamed from: a */
    public Object mo5191a(int i8) {
        return this.f16195d.mo5191a(i8);
    }

    @Override // androidx.leanback.widget.AbstractC3712T
    /* JADX INFO: renamed from: p */
    public int mo5194p() {
        return this.f16196e + 1;
    }

    /* JADX INFO: renamed from: s */
    void m17808s() {
        m17811v();
        this.f16195d.m18486n(this.f16197f);
    }

    /* JADX INFO: renamed from: t */
    void m17809t() {
        this.f16195d.m18488q(this.f16197f);
    }

    /* JADX INFO: renamed from: u */
    void m17810u(int i8, int i9, int i10) {
        if (i8 == 2) {
            m18481i(i9, i10);
            return;
        }
        if (i8 == 4) {
            m18483k(i9, i10);
            return;
        }
        if (i8 == 8) {
            m18484l(i9, i10);
        } else {
            if (i8 == 16) {
                m18479g();
                return;
            }
            throw new IllegalArgumentException("Invalid event type " + i8);
        }
    }

    /* JADX INFO: renamed from: v */
    void m17811v() {
        this.f16196e = -1;
        for (int iMo5194p = this.f16195d.mo5194p() - 1; iMo5194p >= 0; iMo5194p--) {
            if (((AbstractC3741k0) this.f16195d.mo5191a(iMo5194p)).m18625c()) {
                this.f16196e = iMo5194p;
                return;
            }
        }
    }
}
