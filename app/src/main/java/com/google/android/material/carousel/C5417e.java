package com.google.android.material.carousel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p404r4.AbstractC7133a;

/* JADX INFO: renamed from: com.google.android.material.carousel.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5417e {

    /* JADX INFO: renamed from: a */
    private final float f23292a;

    /* JADX INFO: renamed from: b */
    private int f23293b;

    /* JADX INFO: renamed from: c */
    private final List f23294c;

    /* JADX INFO: renamed from: d */
    private final int f23295d;

    /* JADX INFO: renamed from: e */
    private final int f23296e;

    /* JADX INFO: renamed from: f */
    private final int f23297f;

    /* JADX INFO: renamed from: com.google.android.material.carousel.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final float f23298a;

        /* JADX INFO: renamed from: b */
        private final int f23299b;

        /* JADX INFO: renamed from: d */
        private c f23301d;

        /* JADX INFO: renamed from: e */
        private c f23302e;

        /* JADX INFO: renamed from: c */
        private final List f23300c = new ArrayList();

        /* JADX INFO: renamed from: f */
        private int f23303f = -1;

        /* JADX INFO: renamed from: g */
        private int f23304g = -1;

        /* JADX INFO: renamed from: h */
        private float f23305h = 0.0f;

        /* JADX INFO: renamed from: i */
        private int f23306i = -1;

        public b(float f9, int i8) {
            this.f23298a = f9;
            this.f23299b = i8;
        }

        /* JADX INFO: renamed from: j */
        private static float m26621j(float f9, float f10, int i8, int i9) {
            return (f9 - (i8 * f10)) + (i9 * f10);
        }

        /* JADX INFO: renamed from: a */
        public b m26622a(float f9, float f10, float f11) {
            return m26625d(f9, f10, f11, false, true);
        }

        /* JADX INFO: renamed from: b */
        public b m26623b(float f9, float f10, float f11) {
            return m26624c(f9, f10, f11, false);
        }

        /* JADX INFO: renamed from: c */
        public b m26624c(float f9, float f10, float f11, boolean z8) {
            return m26625d(f9, f10, f11, z8, false);
        }

        /* JADX INFO: renamed from: d */
        public b m26625d(float f9, float f10, float f11, boolean z8, boolean z9) {
            float fAbs;
            float f12 = f11 / 2.0f;
            float f13 = f9 - f12;
            float f14 = f12 + f9;
            int i8 = this.f23299b;
            if (f14 > i8) {
                fAbs = Math.abs(f14 - Math.max(f14 - f11, i8));
            } else {
                fAbs = 0.0f;
                if (f13 < 0.0f) {
                    fAbs = Math.abs(f13 - Math.min(f13 + f11, 0.0f));
                }
            }
            return m26626e(f9, f10, f11, z8, z9, fAbs);
        }

        /* JADX INFO: renamed from: e */
        public b m26626e(float f9, float f10, float f11, boolean z8, boolean z9, float f12) {
            return m26627f(f9, f10, f11, z8, z9, f12, 0.0f, 0.0f);
        }

        /* JADX INFO: renamed from: f */
        public b m26627f(float f9, float f10, float f11, boolean z8, boolean z9, float f12, float f13, float f14) {
            if (f11 <= 0.0f) {
                return this;
            }
            if (z9) {
                if (z8) {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i8 = this.f23306i;
                if (i8 != -1 && i8 != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.f23306i = this.f23300c.size();
            }
            c cVar = new c(Float.MIN_VALUE, f9, f10, f11, z9, f12, f13, f14);
            if (z8) {
                if (this.f23301d == null) {
                    this.f23301d = cVar;
                    this.f23303f = this.f23300c.size();
                }
                if (this.f23304g != -1 && this.f23300c.size() - this.f23304g > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f11 != this.f23301d.f23310d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f23302e = cVar;
                this.f23304g = this.f23300c.size();
            } else {
                if (this.f23301d == null && cVar.f23310d < this.f23305h) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f23302e != null && cVar.f23310d > this.f23305h) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f23305h = cVar.f23310d;
            this.f23300c.add(cVar);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m26628g(float f9, float f10, float f11, int i8) {
            return m26629h(f9, f10, f11, i8, false);
        }

        /* JADX INFO: renamed from: h */
        public b m26629h(float f9, float f10, float f11, int i8, boolean z8) {
            if (i8 > 0 && f11 > 0.0f) {
                for (int i9 = 0; i9 < i8; i9++) {
                    m26624c((i9 * f11) + f9, f10, f11, z8);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: i */
        public C5417e m26630i() {
            if (this.f23301d == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i8 = 0; i8 < this.f23300c.size(); i8++) {
                c cVar = (c) this.f23300c.get(i8);
                arrayList.add(new c(m26621j(this.f23301d.f23308b, this.f23298a, this.f23303f, i8), cVar.f23308b, cVar.f23309c, cVar.f23310d, cVar.f23311e, cVar.f23312f, cVar.f23313g, cVar.f23314h));
            }
            return new C5417e(this.f23298a, arrayList, this.f23303f, this.f23304g, this.f23299b);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c {

        /* JADX INFO: renamed from: a */
        final float f23307a;

        /* JADX INFO: renamed from: b */
        final float f23308b;

        /* JADX INFO: renamed from: c */
        final float f23309c;

        /* JADX INFO: renamed from: d */
        final float f23310d;

        /* JADX INFO: renamed from: e */
        final boolean f23311e;

        /* JADX INFO: renamed from: f */
        final float f23312f;

        /* JADX INFO: renamed from: g */
        final float f23313g;

        /* JADX INFO: renamed from: h */
        final float f23314h;

        c(float f9, float f10, float f11, float f12) {
            this(f9, f10, f11, f12, false, 0.0f, 0.0f, 0.0f);
        }

        /* JADX INFO: renamed from: a */
        static c m26631a(c cVar, c cVar2, float f9) {
            return new c(AbstractC7133a.m33629a(cVar.f23307a, cVar2.f23307a, f9), AbstractC7133a.m33629a(cVar.f23308b, cVar2.f23308b, f9), AbstractC7133a.m33629a(cVar.f23309c, cVar2.f23309c, f9), AbstractC7133a.m33629a(cVar.f23310d, cVar2.f23310d, f9));
        }

        c(float f9, float f10, float f11, float f12, boolean z8, float f13, float f14, float f15) {
            this.f23307a = f9;
            this.f23308b = f10;
            this.f23309c = f11;
            this.f23310d = f12;
            this.f23311e = z8;
            this.f23312f = f13;
            this.f23313g = f14;
            this.f23314h = f15;
        }
    }

    /* JADX INFO: renamed from: o */
    static C5417e m26605o(C5417e c5417e, C5417e c5417e2, float f9) {
        if (c5417e.m26613g() != c5417e2.m26613g()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List listM26614h = c5417e.m26614h();
        List listM26614h2 = c5417e2.m26614h();
        if (listM26614h.size() != listM26614h2.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i8 = 0; i8 < c5417e.m26614h().size(); i8++) {
            arrayList.add(c.m26631a((c) listM26614h.get(i8), (c) listM26614h2.get(i8), f9));
        }
        return new C5417e(c5417e.m26613g(), arrayList, AbstractC7133a.m33631c(c5417e.m26609c(), c5417e2.m26609c(), f9), AbstractC7133a.m33631c(c5417e.m26616j(), c5417e2.m26616j(), f9), c5417e.f23297f);
    }

    /* JADX INFO: renamed from: p */
    static C5417e m26606p(C5417e c5417e, int i8) {
        b bVar = new b(c5417e.m26613g(), i8);
        float f9 = (i8 - c5417e.m26617k().f23308b) - (c5417e.m26617k().f23310d / 2.0f);
        int size = c5417e.m26614h().size() - 1;
        while (size >= 0) {
            c cVar = (c) c5417e.m26614h().get(size);
            bVar.m26625d((cVar.f23310d / 2.0f) + f9, cVar.f23309c, cVar.f23310d, size >= c5417e.m26609c() && size <= c5417e.m26616j(), cVar.f23311e);
            f9 += cVar.f23310d;
            size--;
        }
        return bVar.m26630i();
    }

    /* JADX INFO: renamed from: a */
    int m26607a() {
        return this.f23297f;
    }

    /* JADX INFO: renamed from: b */
    c m26608b() {
        return (c) this.f23294c.get(this.f23295d);
    }

    /* JADX INFO: renamed from: c */
    int m26609c() {
        return this.f23295d;
    }

    /* JADX INFO: renamed from: d */
    c m26610d() {
        return (c) this.f23294c.get(0);
    }

    /* JADX INFO: renamed from: e */
    c m26611e() {
        for (int i8 = 0; i8 < this.f23294c.size(); i8++) {
            c cVar = (c) this.f23294c.get(i8);
            if (!cVar.f23311e) {
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    List m26612f() {
        return this.f23294c.subList(this.f23295d, this.f23296e + 1);
    }

    /* JADX INFO: renamed from: g */
    float m26613g() {
        return this.f23292a;
    }

    /* JADX INFO: renamed from: h */
    List m26614h() {
        return this.f23294c;
    }

    /* JADX INFO: renamed from: i */
    c m26615i() {
        return (c) this.f23294c.get(this.f23296e);
    }

    /* JADX INFO: renamed from: j */
    int m26616j() {
        return this.f23296e;
    }

    /* JADX INFO: renamed from: k */
    c m26617k() {
        List list = this.f23294c;
        return (c) list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: l */
    c m26618l() {
        for (int size = this.f23294c.size() - 1; size >= 0; size--) {
            c cVar = (c) this.f23294c.get(size);
            if (!cVar.f23311e) {
                return cVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    int m26619m() {
        Iterator it = this.f23294c.iterator();
        int i8 = 0;
        while (it.hasNext()) {
            if (((c) it.next()).f23311e) {
                i8++;
            }
        }
        return this.f23294c.size() - i8;
    }

    /* JADX INFO: renamed from: n */
    int m26620n() {
        return this.f23293b;
    }

    private C5417e(float f9, List list, int i8, int i9, int i10) {
        this.f23292a = f9;
        this.f23294c = Collections.unmodifiableList(list);
        this.f23295d = i8;
        this.f23296e = i9;
        while (i8 <= i9) {
            if (((c) list.get(i8)).f23312f == 0.0f) {
                this.f23293b++;
            }
            i8++;
        }
        this.f23297f = i10;
    }
}
