package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4111d {

    /* JADX INFO: renamed from: a */
    final b f19092a;

    /* JADX INFO: renamed from: e */
    private View f19096e;

    /* JADX INFO: renamed from: d */
    private int f19095d = 0;

    /* JADX INFO: renamed from: b */
    final a f19093b = new a();

    /* JADX INFO: renamed from: c */
    final List f19094c = new ArrayList();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {

        /* JADX INFO: renamed from: a */
        long f19097a = 0;

        /* JADX INFO: renamed from: b */
        a f19098b;

        a() {
        }

        /* JADX INFO: renamed from: c */
        private void m21458c() {
            if (this.f19098b == null) {
                this.f19098b = new a();
            }
        }

        /* JADX INFO: renamed from: a */
        void m21459a(int i8) {
            if (i8 < 64) {
                this.f19097a &= ~(1 << i8);
                return;
            }
            a aVar = this.f19098b;
            if (aVar != null) {
                aVar.m21459a(i8 - 64);
            }
        }

        /* JADX INFO: renamed from: b */
        int m21460b(int i8) {
            a aVar = this.f19098b;
            if (aVar == null) {
                return i8 >= 64 ? Long.bitCount(this.f19097a) : Long.bitCount(this.f19097a & ((1 << i8) - 1));
            }
            return i8 < 64 ? Long.bitCount(this.f19097a & ((1 << i8) - 1)) : aVar.m21460b(i8 - 64) + Long.bitCount(this.f19097a);
        }

        /* JADX INFO: renamed from: d */
        boolean m21461d(int i8) {
            if (i8 < 64) {
                return (this.f19097a & (1 << i8)) != 0;
            }
            m21458c();
            return this.f19098b.m21461d(i8 - 64);
        }

        /* JADX INFO: renamed from: e */
        void m21462e(int i8, boolean z8) {
            if (i8 >= 64) {
                m21458c();
                this.f19098b.m21462e(i8 - 64, z8);
                return;
            }
            long j8 = this.f19097a;
            boolean z9 = (Long.MIN_VALUE & j8) != 0;
            long j9 = (1 << i8) - 1;
            this.f19097a = ((j8 & (~j9)) << 1) | (j8 & j9);
            if (z8) {
                m21465h(i8);
            } else {
                m21459a(i8);
            }
            if (z9 || this.f19098b != null) {
                m21458c();
                this.f19098b.m21462e(0, z9);
            }
        }

        /* JADX INFO: renamed from: f */
        boolean m21463f(int i8) {
            if (i8 >= 64) {
                m21458c();
                return this.f19098b.m21463f(i8 - 64);
            }
            long j8 = 1 << i8;
            long j9 = this.f19097a;
            boolean z8 = (j9 & j8) != 0;
            long j10 = j9 & (~j8);
            this.f19097a = j10;
            long j11 = j8 - 1;
            this.f19097a = (j10 & j11) | Long.rotateRight((~j11) & j10, 1);
            a aVar = this.f19098b;
            if (aVar != null) {
                if (aVar.m21461d(0)) {
                    m21465h(63);
                }
                this.f19098b.m21463f(0);
            }
            return z8;
        }

        /* JADX INFO: renamed from: g */
        void m21464g() {
            this.f19097a = 0L;
            a aVar = this.f19098b;
            if (aVar != null) {
                aVar.m21464g();
            }
        }

        /* JADX INFO: renamed from: h */
        void m21465h(int i8) {
            if (i8 < 64) {
                this.f19097a |= 1 << i8;
            } else {
                m21458c();
                this.f19098b.m21465h(i8 - 64);
            }
        }

        public String toString() {
            if (this.f19098b == null) {
                return Long.toBinaryString(this.f19097a);
            }
            return this.f19098b.toString() + "xx" + Long.toBinaryString(this.f19097a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface b {
        /* JADX INFO: renamed from: a */
        View mo21051a(int i8);

        /* JADX INFO: renamed from: b */
        void mo21052b(View view);

        /* JADX INFO: renamed from: c */
        int mo21053c();

        /* JADX INFO: renamed from: d */
        void mo21054d();

        /* JADX INFO: renamed from: e */
        int mo21055e(View view);

        /* JADX INFO: renamed from: f */
        RecyclerView.AbstractC4075F mo21056f(View view);

        /* JADX INFO: renamed from: g */
        void mo21057g(int i8);

        /* JADX INFO: renamed from: h */
        void mo21058h(View view);

        /* JADX INFO: renamed from: i */
        void mo21059i(View view, int i8);

        /* JADX INFO: renamed from: j */
        void mo21060j(int i8);

        /* JADX INFO: renamed from: k */
        void mo21061k(View view, int i8, ViewGroup.LayoutParams layoutParams);
    }

    C4111d(b bVar) {
        this.f19092a = bVar;
    }

    /* JADX INFO: renamed from: h */
    private int m21438h(int i8) {
        if (i8 < 0) {
            return -1;
        }
        int iMo21053c = this.f19092a.mo21053c();
        int i9 = i8;
        while (i9 < iMo21053c) {
            int iM21460b = i8 - (i9 - this.f19093b.m21460b(i9));
            if (iM21460b == 0) {
                while (this.f19093b.m21461d(i9)) {
                    i9++;
                }
                return i9;
            }
            i9 += iM21460b;
        }
        return -1;
    }

    /* JADX INFO: renamed from: l */
    private void m21439l(View view) {
        this.f19094c.add(view);
        this.f19092a.mo21052b(view);
    }

    /* JADX INFO: renamed from: t */
    private boolean m21440t(View view) {
        if (!this.f19094c.remove(view)) {
            return false;
        }
        this.f19092a.mo21058h(view);
        return true;
    }

    /* JADX INFO: renamed from: a */
    void m21441a(View view, int i8, boolean z8) {
        int iMo21053c = i8 < 0 ? this.f19092a.mo21053c() : m21438h(i8);
        this.f19093b.m21462e(iMo21053c, z8);
        if (z8) {
            m21439l(view);
        }
        this.f19092a.mo21059i(view, iMo21053c);
    }

    /* JADX INFO: renamed from: b */
    void m21442b(View view, boolean z8) {
        m21441a(view, -1, z8);
    }

    /* JADX INFO: renamed from: c */
    void m21443c(View view, int i8, ViewGroup.LayoutParams layoutParams, boolean z8) {
        int iMo21053c = i8 < 0 ? this.f19092a.mo21053c() : m21438h(i8);
        this.f19093b.m21462e(iMo21053c, z8);
        if (z8) {
            m21439l(view);
        }
        this.f19092a.mo21061k(view, iMo21053c, layoutParams);
    }

    /* JADX INFO: renamed from: d */
    void m21444d(int i8) {
        int iM21438h = m21438h(i8);
        this.f19093b.m21463f(iM21438h);
        this.f19092a.mo21057g(iM21438h);
    }

    /* JADX INFO: renamed from: e */
    View m21445e(int i8) {
        int size = this.f19094c.size();
        for (int i9 = 0; i9 < size; i9++) {
            View view = (View) this.f19094c.get(i9);
            RecyclerView.AbstractC4075F abstractC4075FMo21056f = this.f19092a.mo21056f(view);
            if (abstractC4075FMo21056f.m21035o() == i8 && !abstractC4075FMo21056f.m21042v() && !abstractC4075FMo21056f.m21044x()) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    View m21446f(int i8) {
        return this.f19092a.mo21051a(m21438h(i8));
    }

    /* JADX INFO: renamed from: g */
    int m21447g() {
        return this.f19092a.mo21053c() - this.f19094c.size();
    }

    /* JADX INFO: renamed from: i */
    View m21448i(int i8) {
        return this.f19092a.mo21051a(i8);
    }

    /* JADX INFO: renamed from: j */
    int m21449j() {
        return this.f19092a.mo21053c();
    }

    /* JADX INFO: renamed from: k */
    void m21450k(View view) {
        int iMo21055e = this.f19092a.mo21055e(view);
        if (iMo21055e >= 0) {
            this.f19093b.m21465h(iMo21055e);
            m21439l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* JADX INFO: renamed from: m */
    int m21451m(View view) {
        int iMo21055e = this.f19092a.mo21055e(view);
        if (iMo21055e == -1 || this.f19093b.m21461d(iMo21055e)) {
            return -1;
        }
        return iMo21055e - this.f19093b.m21460b(iMo21055e);
    }

    /* JADX INFO: renamed from: n */
    boolean m21452n(View view) {
        return this.f19094c.contains(view);
    }

    /* JADX INFO: renamed from: o */
    void m21453o() {
        this.f19093b.m21464g();
        for (int size = this.f19094c.size() - 1; size >= 0; size--) {
            this.f19092a.mo21058h((View) this.f19094c.get(size));
            this.f19094c.remove(size);
        }
        this.f19092a.mo21054d();
    }

    /* JADX INFO: renamed from: p */
    void m21454p(View view) {
        int i8 = this.f19095d;
        if (i8 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i8 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            this.f19095d = 1;
            this.f19096e = view;
            int iMo21055e = this.f19092a.mo21055e(view);
            if (iMo21055e >= 0) {
                if (this.f19093b.m21463f(iMo21055e)) {
                    m21440t(view);
                }
                this.f19092a.mo21060j(iMo21055e);
            }
        } finally {
            this.f19095d = 0;
            this.f19096e = null;
        }
    }

    /* JADX INFO: renamed from: q */
    void m21455q(int i8) {
        int i9 = this.f19095d;
        if (i9 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i9 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            int iM21438h = m21438h(i8);
            View viewMo21051a = this.f19092a.mo21051a(iM21438h);
            if (viewMo21051a != null) {
                this.f19095d = 1;
                this.f19096e = viewMo21051a;
                if (this.f19093b.m21463f(iM21438h)) {
                    m21440t(viewMo21051a);
                }
                this.f19092a.mo21060j(iM21438h);
            }
        } finally {
            this.f19095d = 0;
            this.f19096e = null;
        }
    }

    /* JADX INFO: renamed from: r */
    boolean m21456r(View view) {
        int i8 = this.f19095d;
        if (i8 == 1) {
            if (this.f19096e == view) {
                return false;
            }
            throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
        }
        if (i8 == 2) {
            throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
        }
        try {
            this.f19095d = 2;
            int iMo21055e = this.f19092a.mo21055e(view);
            if (iMo21055e == -1) {
                m21440t(view);
                return true;
            }
            if (!this.f19093b.m21461d(iMo21055e)) {
                return false;
            }
            this.f19093b.m21463f(iMo21055e);
            m21440t(view);
            this.f19092a.mo21060j(iMo21055e);
            return true;
        } finally {
            this.f19095d = 0;
        }
    }

    /* JADX INFO: renamed from: s */
    void m21457s(View view) {
        int iMo21055e = this.f19092a.mo21055e(view);
        if (iMo21055e < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f19093b.m21461d(iMo21055e)) {
            this.f19093b.m21459a(iMo21055e);
            m21440t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f19093b.toString() + ", hidden list:" + this.f19094c.size();
    }
}
