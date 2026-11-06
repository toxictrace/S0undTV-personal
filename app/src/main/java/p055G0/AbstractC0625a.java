package p055G0;

import android.util.Pair;
import p086J4.AbstractC1315o;
import p145Q0.InterfaceC2077j0;
import p463y0.AbstractC7856N;

/* JADX INFO: renamed from: G0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0625a extends AbstractC7856N {

    /* JADX INFO: renamed from: e */
    private final int f2520e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC2077j0 f2521f;

    /* JADX INFO: renamed from: g */
    private final boolean f2522g;

    public AbstractC0625a(boolean z8, InterfaceC2077j0 interfaceC2077j0) {
        this.f2522g = z8;
        this.f2521f = interfaceC2077j0;
        this.f2520e = interfaceC2077j0.mo9953b();
    }

    /* JADX INFO: renamed from: B */
    private int m2848B(int i8, boolean z8) {
        if (z8) {
            return this.f2521f.mo9958g(i8);
        }
        if (i8 < this.f2520e - 1) {
            return i8 + 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: C */
    private int m2849C(int i8, boolean z8) {
        if (z8) {
            return this.f2521f.mo9957f(i8);
        }
        if (i8 > 0) {
            return i8 - 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: v */
    public static Object m2850v(Object obj) {
        return ((Pair) obj).second;
    }

    /* JADX INFO: renamed from: w */
    public static Object m2851w(Object obj) {
        return ((Pair) obj).first;
    }

    /* JADX INFO: renamed from: y */
    public static Object m2852y(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    /* JADX INFO: renamed from: A */
    protected abstract int mo2853A(int i8);

    /* JADX INFO: renamed from: D */
    protected abstract AbstractC7856N mo2854D(int i8);

    @Override // p463y0.AbstractC7856N
    /* JADX INFO: renamed from: a */
    public int mo2855a(boolean z8) {
        if (this.f2520e == 0) {
            return -1;
        }
        if (this.f2522g) {
            z8 = false;
        }
        int iMo9956e = z8 ? this.f2521f.mo9956e() : 0;
        while (mo2854D(iMo9956e).m36846q()) {
            iMo9956e = m2848B(iMo9956e, z8);
            if (iMo9956e == -1) {
                return -1;
            }
        }
        return mo2853A(iMo9956e) + mo2854D(iMo9956e).mo2855a(z8);
    }

    @Override // p463y0.AbstractC7856N
    /* JADX INFO: renamed from: b */
    public final int mo2856b(Object obj) {
        int iMo2856b;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object objM2851w = m2851w(obj);
        Object objM2850v = m2850v(obj);
        int iMo2864s = mo2864s(objM2851w);
        if (iMo2864s == -1 || (iMo2856b = mo2854D(iMo2864s).mo2856b(objM2850v)) == -1) {
            return -1;
        }
        return mo2868z(iMo2864s) + iMo2856b;
    }

    @Override // p463y0.AbstractC7856N
    /* JADX INFO: renamed from: c */
    public int mo2857c(boolean z8) {
        int i8 = this.f2520e;
        if (i8 == 0) {
            return -1;
        }
        if (this.f2522g) {
            z8 = false;
        }
        int iMo9960i = z8 ? this.f2521f.mo9960i() : i8 - 1;
        while (mo2854D(iMo9960i).m36846q()) {
            iMo9960i = m2849C(iMo9960i, z8);
            if (iMo9960i == -1) {
                return -1;
            }
        }
        return mo2853A(iMo9960i) + mo2854D(iMo9960i).mo2857c(z8);
    }

    @Override // p463y0.AbstractC7856N
    /* JADX INFO: renamed from: e */
    public int mo2858e(int i8, int i9, boolean z8) {
        if (this.f2522g) {
            if (i9 == 1) {
                i9 = 2;
            }
            z8 = false;
        }
        int iMo2866u = mo2866u(i8);
        int iMo2853A = mo2853A(iMo2866u);
        int iMo2858e = mo2854D(iMo2866u).mo2858e(i8 - iMo2853A, i9 != 2 ? i9 : 0, z8);
        if (iMo2858e != -1) {
            return iMo2853A + iMo2858e;
        }
        int iM2848B = m2848B(iMo2866u, z8);
        while (iM2848B != -1 && mo2854D(iM2848B).m36846q()) {
            iM2848B = m2848B(iM2848B, z8);
        }
        if (iM2848B != -1) {
            return mo2853A(iM2848B) + mo2854D(iM2848B).mo2855a(z8);
        }
        if (i9 == 2) {
            return mo2855a(z8);
        }
        return -1;
    }

    @Override // p463y0.AbstractC7856N
    /* JADX INFO: renamed from: g */
    public final AbstractC7856N.b mo2859g(int i8, AbstractC7856N.b bVar, boolean z8) {
        int iMo2865t = mo2865t(i8);
        int iMo2853A = mo2853A(iMo2865t);
        mo2854D(iMo2865t).mo2859g(i8 - mo2868z(iMo2865t), bVar, z8);
        bVar.f34501c += iMo2853A;
        if (z8) {
            bVar.f34500b = m2852y(mo2867x(iMo2865t), AbstractC1315o.m5662p(bVar.f34500b));
        }
        return bVar;
    }

    @Override // p463y0.AbstractC7856N
    /* JADX INFO: renamed from: h */
    public final AbstractC7856N.b mo2860h(Object obj, AbstractC7856N.b bVar) {
        Object objM2851w = m2851w(obj);
        Object objM2850v = m2850v(obj);
        int iMo2864s = mo2864s(objM2851w);
        int iMo2853A = mo2853A(iMo2864s);
        mo2854D(iMo2864s).mo2860h(objM2850v, bVar);
        bVar.f34501c += iMo2853A;
        bVar.f34500b = obj;
        return bVar;
    }

    @Override // p463y0.AbstractC7856N
    /* JADX INFO: renamed from: l */
    public int mo2861l(int i8, int i9, boolean z8) {
        if (this.f2522g) {
            if (i9 == 1) {
                i9 = 2;
            }
            z8 = false;
        }
        int iMo2866u = mo2866u(i8);
        int iMo2853A = mo2853A(iMo2866u);
        int iMo2861l = mo2854D(iMo2866u).mo2861l(i8 - iMo2853A, i9 != 2 ? i9 : 0, z8);
        if (iMo2861l != -1) {
            return iMo2853A + iMo2861l;
        }
        int iM2849C = m2849C(iMo2866u, z8);
        while (iM2849C != -1 && mo2854D(iM2849C).m36846q()) {
            iM2849C = m2849C(iM2849C, z8);
        }
        if (iM2849C != -1) {
            return mo2853A(iM2849C) + mo2854D(iM2849C).mo2857c(z8);
        }
        if (i9 == 2) {
            return mo2857c(z8);
        }
        return -1;
    }

    @Override // p463y0.AbstractC7856N
    /* JADX INFO: renamed from: m */
    public final Object mo2862m(int i8) {
        int iMo2865t = mo2865t(i8);
        return m2852y(mo2867x(iMo2865t), mo2854D(iMo2865t).mo2862m(i8 - mo2868z(iMo2865t)));
    }

    @Override // p463y0.AbstractC7856N
    /* JADX INFO: renamed from: o */
    public final AbstractC7856N.c mo2863o(int i8, AbstractC7856N.c cVar, long j8) {
        int iMo2866u = mo2866u(i8);
        int iMo2853A = mo2853A(iMo2866u);
        int iMo2868z = mo2868z(iMo2866u);
        mo2854D(iMo2866u).mo2863o(i8 - iMo2853A, cVar, j8);
        Object objMo2867x = mo2867x(iMo2866u);
        if (!AbstractC7856N.c.f34512q.equals(cVar.f34522a)) {
            objMo2867x = m2852y(objMo2867x, cVar.f34522a);
        }
        cVar.f34522a = objMo2867x;
        cVar.f34535n += iMo2868z;
        cVar.f34536o += iMo2868z;
        return cVar;
    }

    /* JADX INFO: renamed from: s */
    protected abstract int mo2864s(Object obj);

    /* JADX INFO: renamed from: t */
    protected abstract int mo2865t(int i8);

    /* JADX INFO: renamed from: u */
    protected abstract int mo2866u(int i8);

    /* JADX INFO: renamed from: x */
    protected abstract Object mo2867x(int i8);

    /* JADX INFO: renamed from: z */
    protected abstract int mo2868z(int i8);
}
