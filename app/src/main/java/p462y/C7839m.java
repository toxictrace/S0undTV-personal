package p462y;

import java.util.ArrayList;
import p453x.C7742f;

/* JADX INFO: renamed from: y.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C7839m {

    /* JADX INFO: renamed from: h */
    public static int f34140h;

    /* JADX INFO: renamed from: c */
    AbstractC7842p f34143c;

    /* JADX INFO: renamed from: d */
    AbstractC7842p f34144d;

    /* JADX INFO: renamed from: f */
    int f34146f;

    /* JADX INFO: renamed from: g */
    int f34147g;

    /* JADX INFO: renamed from: a */
    public int f34141a = 0;

    /* JADX INFO: renamed from: b */
    public boolean f34142b = false;

    /* JADX INFO: renamed from: e */
    ArrayList f34145e = new ArrayList();

    C7839m(AbstractC7842p abstractC7842p, int i8) {
        this.f34143c = null;
        this.f34144d = null;
        int i9 = f34140h;
        this.f34146f = i9;
        f34140h = i9 + 1;
        this.f34143c = abstractC7842p;
        this.f34144d = abstractC7842p;
        this.f34147g = i8;
    }

    /* JADX INFO: renamed from: c */
    private long m36571c(C7832f c7832f, long j8) {
        AbstractC7842p abstractC7842p = c7832f.f34116d;
        if (abstractC7842p instanceof C7837k) {
            return j8;
        }
        int size = c7832f.f34123k.size();
        long jMin = j8;
        for (int i8 = 0; i8 < size; i8++) {
            InterfaceC7830d interfaceC7830d = (InterfaceC7830d) c7832f.f34123k.get(i8);
            if (interfaceC7830d instanceof C7832f) {
                C7832f c7832f2 = (C7832f) interfaceC7830d;
                if (c7832f2.f34116d != abstractC7842p) {
                    jMin = Math.min(jMin, m36571c(c7832f2, ((long) c7832f2.f34118f) + j8));
                }
            }
        }
        if (c7832f != abstractC7842p.f34173i) {
            return jMin;
        }
        long jMo36534j = j8 - abstractC7842p.mo36534j();
        return Math.min(Math.min(jMin, m36571c(abstractC7842p.f34172h, jMo36534j)), jMo36534j - ((long) abstractC7842p.f34172h.f34118f));
    }

    /* JADX INFO: renamed from: d */
    private long m36572d(C7832f c7832f, long j8) {
        AbstractC7842p abstractC7842p = c7832f.f34116d;
        if (abstractC7842p instanceof C7837k) {
            return j8;
        }
        int size = c7832f.f34123k.size();
        long jMax = j8;
        for (int i8 = 0; i8 < size; i8++) {
            InterfaceC7830d interfaceC7830d = (InterfaceC7830d) c7832f.f34123k.get(i8);
            if (interfaceC7830d instanceof C7832f) {
                C7832f c7832f2 = (C7832f) interfaceC7830d;
                if (c7832f2.f34116d != abstractC7842p) {
                    jMax = Math.max(jMax, m36572d(c7832f2, ((long) c7832f2.f34118f) + j8));
                }
            }
        }
        if (c7832f != abstractC7842p.f34172h) {
            return jMax;
        }
        long jMo36534j = j8 + abstractC7842p.mo36534j();
        return Math.max(Math.max(jMax, m36572d(abstractC7842p.f34173i, jMo36534j)), jMo36534j - ((long) abstractC7842p.f34173i.f34118f));
    }

    /* JADX INFO: renamed from: a */
    public void m36573a(AbstractC7842p abstractC7842p) {
        this.f34145e.add(abstractC7842p);
        this.f34144d = abstractC7842p;
    }

    /* JADX INFO: renamed from: b */
    public long m36574b(C7742f c7742f, int i8) {
        long jMo36534j;
        int i9;
        AbstractC7842p abstractC7842p = this.f34143c;
        if (abstractC7842p instanceof C7829c) {
            if (((C7829c) abstractC7842p).f34170f != i8) {
                return 0L;
            }
        } else if (i8 == 0) {
            if (!(abstractC7842p instanceof C7838l)) {
                return 0L;
            }
        } else if (!(abstractC7842p instanceof C7840n)) {
            return 0L;
        }
        C7832f c7832f = (i8 == 0 ? c7742f.f33400e : c7742f.f33402f).f34172h;
        C7832f c7832f2 = (i8 == 0 ? c7742f.f33400e : c7742f.f33402f).f34173i;
        boolean zContains = abstractC7842p.f34172h.f34124l.contains(c7832f);
        boolean zContains2 = this.f34143c.f34173i.f34124l.contains(c7832f2);
        long jMo36534j2 = this.f34143c.mo36534j();
        if (zContains && zContains2) {
            long jM36572d = m36572d(this.f34143c.f34172h, 0L);
            long jM36571c = m36571c(this.f34143c.f34173i, 0L);
            long j8 = jM36572d - jMo36534j2;
            AbstractC7842p abstractC7842p2 = this.f34143c;
            int i10 = abstractC7842p2.f34173i.f34118f;
            if (j8 >= (-i10)) {
                j8 += (long) i10;
            }
            int i11 = abstractC7842p2.f34172h.f34118f;
            long j9 = ((-jM36571c) - jMo36534j2) - ((long) i11);
            if (j9 >= i11) {
                j9 -= (long) i11;
            }
            float fM35766q = abstractC7842p2.f34166b.m35766q(i8);
            float f9 = fM35766q > 0.0f ? (long) ((j9 / fM35766q) + (j8 / (1.0f - fM35766q))) : 0L;
            long j10 = ((long) ((f9 * fM35766q) + 0.5f)) + jMo36534j2 + ((long) ((f9 * (1.0f - fM35766q)) + 0.5f));
            AbstractC7842p abstractC7842p3 = this.f34143c;
            jMo36534j = ((long) abstractC7842p3.f34172h.f34118f) + j10;
            i9 = abstractC7842p3.f34173i.f34118f;
        } else {
            if (zContains) {
                C7832f c7832f3 = this.f34143c.f34172h;
                return Math.max(m36572d(c7832f3, c7832f3.f34118f), ((long) this.f34143c.f34172h.f34118f) + jMo36534j2);
            }
            if (zContains2) {
                C7832f c7832f4 = this.f34143c.f34173i;
                return Math.max(-m36571c(c7832f4, c7832f4.f34118f), ((long) (-this.f34143c.f34173i.f34118f)) + jMo36534j2);
            }
            AbstractC7842p abstractC7842p4 = this.f34143c;
            jMo36534j = ((long) abstractC7842p4.f34172h.f34118f) + abstractC7842p4.mo36534j();
            i9 = this.f34143c.f34173i.f34118f;
        }
        return jMo36534j - ((long) i9);
    }
}
