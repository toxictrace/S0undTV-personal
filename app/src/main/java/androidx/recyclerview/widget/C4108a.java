package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.List;
import p126O.C1768f;
import p126O.InterfaceC1767e;

/* JADX INFO: renamed from: androidx.recyclerview.widget.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4108a implements C4119l.a {

    /* JADX INFO: renamed from: a */
    private InterfaceC1767e f19074a;

    /* JADX INFO: renamed from: b */
    final ArrayList f19075b;

    /* JADX INFO: renamed from: c */
    final ArrayList f19076c;

    /* JADX INFO: renamed from: d */
    final a f19077d;

    /* JADX INFO: renamed from: e */
    Runnable f19078e;

    /* JADX INFO: renamed from: f */
    final boolean f19079f;

    /* JADX INFO: renamed from: g */
    final C4119l f19080g;

    /* JADX INFO: renamed from: h */
    private int f19081h;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo21062a(int i8, int i9);

        /* JADX INFO: renamed from: b */
        void mo21063b(b bVar);

        /* JADX INFO: renamed from: c */
        void mo21064c(int i8, int i9, Object obj);

        /* JADX INFO: renamed from: d */
        void mo21065d(b bVar);

        /* JADX INFO: renamed from: e */
        RecyclerView.AbstractC4075F mo21066e(int i8);

        /* JADX INFO: renamed from: f */
        void mo21067f(int i8, int i9);

        /* JADX INFO: renamed from: g */
        void mo21068g(int i8, int i9);

        /* JADX INFO: renamed from: h */
        void mo21069h(int i8, int i9);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b {

        /* JADX INFO: renamed from: a */
        int f19082a;

        /* JADX INFO: renamed from: b */
        int f19083b;

        /* JADX INFO: renamed from: c */
        Object f19084c;

        /* JADX INFO: renamed from: d */
        int f19085d;

        b(int i8, int i9, int i10, Object obj) {
            this.f19082a = i8;
            this.f19083b = i9;
            this.f19085d = i10;
            this.f19084c = obj;
        }

        /* JADX INFO: renamed from: a */
        String m21436a() {
            int i8 = this.f19082a;
            if (i8 == 1) {
                return "add";
            }
            if (i8 == 2) {
                return "rm";
            }
            if (i8 != 4) {
                return i8 != 8 ? "??" : "mv";
            }
            return "up";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i8 = this.f19082a;
            if (i8 != bVar.f19082a) {
                return false;
            }
            if (i8 == 8 && Math.abs(this.f19085d - this.f19083b) == 1 && this.f19085d == bVar.f19083b && this.f19083b == bVar.f19085d) {
                return true;
            }
            if (this.f19085d != bVar.f19085d || this.f19083b != bVar.f19083b) {
                return false;
            }
            Object obj2 = this.f19084c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f19084c)) {
                    return false;
                }
            } else if (bVar.f19084c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f19082a * 31) + this.f19083b) * 31) + this.f19085d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + m21436a() + ",s:" + this.f19083b + "c:" + this.f19085d + ",p:" + this.f19084c + "]";
        }
    }

    C4108a(a aVar) {
        this(aVar, false);
    }

    /* JADX INFO: renamed from: c */
    private void m21410c(b bVar) {
        m21416v(bVar);
    }

    /* JADX INFO: renamed from: d */
    private void m21411d(b bVar) {
        m21416v(bVar);
    }

    /* JADX INFO: renamed from: f */
    private void m21412f(b bVar) {
        boolean z8;
        byte b9;
        int i8 = bVar.f19083b;
        int i9 = bVar.f19085d + i8;
        byte b10 = -1;
        int i10 = i8;
        int i11 = 0;
        while (i10 < i9) {
            if (this.f19077d.mo21066e(i10) != null || m21414h(i10)) {
                if (b10 == 0) {
                    m21415k(mo21419b(2, i8, i11, null));
                    z8 = true;
                } else {
                    z8 = false;
                }
                b9 = 1;
            } else {
                if (b10 == 1) {
                    m21416v(mo21419b(2, i8, i11, null));
                    z8 = true;
                } else {
                    z8 = false;
                }
                b9 = 0;
            }
            if (z8) {
                i10 -= i11;
                i9 -= i11;
                i11 = 1;
            } else {
                i11++;
            }
            i10++;
            b10 = b9;
        }
        if (i11 != bVar.f19085d) {
            mo21418a(bVar);
            bVar = mo21419b(2, i8, i11, null);
        }
        if (b10 == 0) {
            m21415k(bVar);
        } else {
            m21416v(bVar);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m21413g(b bVar) {
        int i8 = bVar.f19083b;
        int i9 = bVar.f19085d + i8;
        int i10 = 0;
        byte b9 = -1;
        int i11 = i8;
        while (i8 < i9) {
            if (this.f19077d.mo21066e(i8) != null || m21414h(i8)) {
                if (b9 == 0) {
                    m21415k(mo21419b(4, i11, i10, bVar.f19084c));
                    i11 = i8;
                    i10 = 0;
                }
                b9 = 1;
            } else {
                if (b9 == 1) {
                    m21416v(mo21419b(4, i11, i10, bVar.f19084c));
                    i11 = i8;
                    i10 = 0;
                }
                b9 = 0;
            }
            i10++;
            i8++;
        }
        if (i10 != bVar.f19085d) {
            Object obj = bVar.f19084c;
            mo21418a(bVar);
            bVar = mo21419b(4, i11, i10, obj);
        }
        if (b9 == 0) {
            m21415k(bVar);
        } else {
            m21416v(bVar);
        }
    }

    /* JADX INFO: renamed from: h */
    private boolean m21414h(int i8) {
        int size = this.f19076c.size();
        for (int i9 = 0; i9 < size; i9++) {
            b bVar = (b) this.f19076c.get(i9);
            int i10 = bVar.f19082a;
            if (i10 == 8) {
                if (m21425n(bVar.f19085d, i9 + 1) == i8) {
                    return true;
                }
            } else if (i10 == 1) {
                int i11 = bVar.f19083b;
                int i12 = bVar.f19085d + i11;
                while (i11 < i12) {
                    if (m21425n(i11, i9 + 1) == i8) {
                        return true;
                    }
                    i11++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    private void m21415k(b bVar) {
        int i8;
        int i9 = bVar.f19082a;
        if (i9 == 1 || i9 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM21417z = m21417z(bVar.f19083b, i9);
        int i10 = bVar.f19083b;
        int i11 = bVar.f19082a;
        if (i11 == 2) {
            i8 = 0;
        } else {
            if (i11 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i8 = 1;
        }
        int i12 = 1;
        for (int i13 = 1; i13 < bVar.f19085d; i13++) {
            int iM21417z2 = m21417z(bVar.f19083b + (i8 * i13), bVar.f19082a);
            int i14 = bVar.f19082a;
            if (i14 == 2 ? iM21417z2 != iM21417z : !(i14 == 4 && iM21417z2 == iM21417z + 1)) {
                b bVarMo21419b = mo21419b(i14, iM21417z, i12, bVar.f19084c);
                m21423l(bVarMo21419b, i10);
                mo21418a(bVarMo21419b);
                if (bVar.f19082a == 4) {
                    i10 += i12;
                }
                i12 = 1;
                iM21417z = iM21417z2;
            } else {
                i12++;
            }
        }
        Object obj = bVar.f19084c;
        mo21418a(bVar);
        if (i12 > 0) {
            b bVarMo21419b2 = mo21419b(bVar.f19082a, iM21417z, i12, obj);
            m21423l(bVarMo21419b2, i10);
            mo21418a(bVarMo21419b2);
        }
    }

    /* JADX INFO: renamed from: v */
    private void m21416v(b bVar) {
        this.f19076c.add(bVar);
        int i8 = bVar.f19082a;
        if (i8 == 1) {
            this.f19077d.mo21068g(bVar.f19083b, bVar.f19085d);
            return;
        }
        if (i8 == 2) {
            this.f19077d.mo21067f(bVar.f19083b, bVar.f19085d);
            return;
        }
        if (i8 == 4) {
            this.f19077d.mo21064c(bVar.f19083b, bVar.f19085d, bVar.f19084c);
        } else {
            if (i8 == 8) {
                this.f19077d.mo21062a(bVar.f19083b, bVar.f19085d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    /* JADX INFO: renamed from: z */
    private int m21417z(int i8, int i9) {
        int i10;
        int i11;
        for (int size = this.f19076c.size() - 1; size >= 0; size--) {
            b bVar = (b) this.f19076c.get(size);
            int i12 = bVar.f19082a;
            if (i12 == 8) {
                int i13 = bVar.f19083b;
                int i14 = bVar.f19085d;
                if (i13 < i14) {
                    i11 = i13;
                    i10 = i14;
                } else {
                    i10 = i13;
                    i11 = i14;
                }
                if (i8 < i11 || i8 > i10) {
                    if (i8 < i13) {
                        if (i9 == 1) {
                            bVar.f19083b = i13 + 1;
                            bVar.f19085d = i14 + 1;
                        } else if (i9 == 2) {
                            bVar.f19083b = i13 - 1;
                            bVar.f19085d = i14 - 1;
                        }
                    }
                } else if (i11 == i13) {
                    if (i9 == 1) {
                        bVar.f19085d = i14 + 1;
                    } else if (i9 == 2) {
                        bVar.f19085d = i14 - 1;
                    }
                    i8++;
                } else {
                    if (i9 == 1) {
                        bVar.f19083b = i13 + 1;
                    } else if (i9 == 2) {
                        bVar.f19083b = i13 - 1;
                    }
                    i8--;
                }
            } else {
                int i15 = bVar.f19083b;
                if (i15 <= i8) {
                    if (i12 == 1) {
                        i8 -= bVar.f19085d;
                    } else if (i12 == 2) {
                        i8 += bVar.f19085d;
                    }
                } else if (i9 == 1) {
                    bVar.f19083b = i15 + 1;
                } else if (i9 == 2) {
                    bVar.f19083b = i15 - 1;
                }
            }
        }
        for (int size2 = this.f19076c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = (b) this.f19076c.get(size2);
            if (bVar2.f19082a == 8) {
                int i16 = bVar2.f19085d;
                if (i16 == bVar2.f19083b || i16 < 0) {
                    this.f19076c.remove(size2);
                    mo21418a(bVar2);
                }
            } else if (bVar2.f19085d <= 0) {
                this.f19076c.remove(size2);
                mo21418a(bVar2);
            }
        }
        return i8;
    }

    @Override // androidx.recyclerview.widget.C4119l.a
    /* JADX INFO: renamed from: a */
    public void mo21418a(b bVar) {
        if (this.f19079f) {
            return;
        }
        bVar.f19084c = null;
        this.f19074a.mo8434a(bVar);
    }

    @Override // androidx.recyclerview.widget.C4119l.a
    /* JADX INFO: renamed from: b */
    public b mo21419b(int i8, int i9, int i10, Object obj) {
        b bVar = (b) this.f19074a.mo8435b();
        if (bVar == null) {
            return new b(i8, i9, i10, obj);
        }
        bVar.f19082a = i8;
        bVar.f19083b = i9;
        bVar.f19085d = i10;
        bVar.f19084c = obj;
        return bVar;
    }

    /* JADX INFO: renamed from: e */
    public int m21420e(int i8) {
        int size = this.f19075b.size();
        for (int i9 = 0; i9 < size; i9++) {
            b bVar = (b) this.f19075b.get(i9);
            int i10 = bVar.f19082a;
            if (i10 != 1) {
                if (i10 == 2) {
                    int i11 = bVar.f19083b;
                    if (i11 <= i8) {
                        int i12 = bVar.f19085d;
                        if (i11 + i12 > i8) {
                            return -1;
                        }
                        i8 -= i12;
                    } else {
                        continue;
                    }
                } else if (i10 == 8) {
                    int i13 = bVar.f19083b;
                    if (i13 == i8) {
                        i8 = bVar.f19085d;
                    } else {
                        if (i13 < i8) {
                            i8--;
                        }
                        if (bVar.f19085d <= i8) {
                            i8++;
                        }
                    }
                }
            } else if (bVar.f19083b <= i8) {
                i8 += bVar.f19085d;
            }
        }
        return i8;
    }

    /* JADX INFO: renamed from: i */
    void m21421i() {
        int size = this.f19076c.size();
        for (int i8 = 0; i8 < size; i8++) {
            this.f19077d.mo21065d((b) this.f19076c.get(i8));
        }
        m21434x(this.f19076c);
        this.f19081h = 0;
    }

    /* JADX INFO: renamed from: j */
    void m21422j() {
        m21421i();
        int size = this.f19075b.size();
        for (int i8 = 0; i8 < size; i8++) {
            b bVar = (b) this.f19075b.get(i8);
            int i9 = bVar.f19082a;
            if (i9 == 1) {
                this.f19077d.mo21065d(bVar);
                this.f19077d.mo21068g(bVar.f19083b, bVar.f19085d);
            } else if (i9 == 2) {
                this.f19077d.mo21065d(bVar);
                this.f19077d.mo21069h(bVar.f19083b, bVar.f19085d);
            } else if (i9 == 4) {
                this.f19077d.mo21065d(bVar);
                this.f19077d.mo21064c(bVar.f19083b, bVar.f19085d, bVar.f19084c);
            } else if (i9 == 8) {
                this.f19077d.mo21065d(bVar);
                this.f19077d.mo21062a(bVar.f19083b, bVar.f19085d);
            }
            Runnable runnable = this.f19078e;
            if (runnable != null) {
                runnable.run();
            }
        }
        m21434x(this.f19075b);
        this.f19081h = 0;
    }

    /* JADX INFO: renamed from: l */
    void m21423l(b bVar, int i8) {
        this.f19077d.mo21063b(bVar);
        int i9 = bVar.f19082a;
        if (i9 == 2) {
            this.f19077d.mo21069h(i8, bVar.f19085d);
        } else {
            if (i9 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f19077d.mo21064c(i8, bVar.f19085d, bVar.f19084c);
        }
    }

    /* JADX INFO: renamed from: m */
    int m21424m(int i8) {
        return m21425n(i8, 0);
    }

    /* JADX INFO: renamed from: n */
    int m21425n(int i8, int i9) {
        int size = this.f19076c.size();
        while (i9 < size) {
            b bVar = (b) this.f19076c.get(i9);
            int i10 = bVar.f19082a;
            if (i10 == 8) {
                int i11 = bVar.f19083b;
                if (i11 == i8) {
                    i8 = bVar.f19085d;
                } else {
                    if (i11 < i8) {
                        i8--;
                    }
                    if (bVar.f19085d <= i8) {
                        i8++;
                    }
                }
            } else {
                int i12 = bVar.f19083b;
                if (i12 > i8) {
                    continue;
                } else if (i10 == 2) {
                    int i13 = bVar.f19085d;
                    if (i8 < i12 + i13) {
                        return -1;
                    }
                    i8 -= i13;
                } else if (i10 == 1) {
                    i8 += bVar.f19085d;
                }
            }
            i9++;
        }
        return i8;
    }

    /* JADX INFO: renamed from: o */
    boolean m21426o(int i8) {
        return (i8 & this.f19081h) != 0;
    }

    /* JADX INFO: renamed from: p */
    boolean m21427p() {
        return this.f19075b.size() > 0;
    }

    /* JADX INFO: renamed from: q */
    boolean m21428q() {
        return (this.f19076c.isEmpty() || this.f19075b.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: r */
    boolean m21429r(int i8, int i9, Object obj) {
        if (i9 < 1) {
            return false;
        }
        this.f19075b.add(mo21419b(4, i8, i9, obj));
        this.f19081h |= 4;
        return this.f19075b.size() == 1;
    }

    /* JADX INFO: renamed from: s */
    boolean m21430s(int i8, int i9) {
        if (i9 < 1) {
            return false;
        }
        this.f19075b.add(mo21419b(1, i8, i9, null));
        this.f19081h |= 1;
        return this.f19075b.size() == 1;
    }

    /* JADX INFO: renamed from: t */
    boolean m21431t(int i8, int i9, int i10) {
        if (i8 == i9) {
            return false;
        }
        if (i10 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f19075b.add(mo21419b(8, i8, i9, null));
        this.f19081h |= 8;
        return this.f19075b.size() == 1;
    }

    /* JADX INFO: renamed from: u */
    boolean m21432u(int i8, int i9) {
        if (i9 < 1) {
            return false;
        }
        this.f19075b.add(mo21419b(2, i8, i9, null));
        this.f19081h |= 2;
        return this.f19075b.size() == 1;
    }

    /* JADX INFO: renamed from: w */
    void m21433w() {
        this.f19080g.m21554b(this.f19075b);
        int size = this.f19075b.size();
        for (int i8 = 0; i8 < size; i8++) {
            b bVar = (b) this.f19075b.get(i8);
            int i9 = bVar.f19082a;
            if (i9 == 1) {
                m21410c(bVar);
            } else if (i9 == 2) {
                m21412f(bVar);
            } else if (i9 == 4) {
                m21413g(bVar);
            } else if (i9 == 8) {
                m21411d(bVar);
            }
            Runnable runnable = this.f19078e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f19075b.clear();
    }

    /* JADX INFO: renamed from: x */
    void m21434x(List list) {
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            mo21418a((b) list.get(i8));
        }
        list.clear();
    }

    /* JADX INFO: renamed from: y */
    void m21435y() {
        m21434x(this.f19075b);
        m21434x(this.f19076c);
        this.f19081h = 0;
    }

    C4108a(a aVar, boolean z8) {
        this.f19074a = new C1768f(30);
        this.f19075b = new ArrayList();
        this.f19076c = new ArrayList();
        this.f19081h = 0;
        this.f19077d = aVar;
        this.f19079f = z8;
        this.f19080g = new C4119l(this);
    }
}
