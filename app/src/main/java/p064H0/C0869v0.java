package p064H0;

import android.util.Base64;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1321u;
import p145Q0.InterfaceC2039G;
import p463y0.AbstractC7856N;

/* JADX INFO: renamed from: H0.v0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0869v0 implements InterfaceC0758D1 {

    /* JADX INFO: renamed from: i */
    public static final InterfaceC1321u f3454i = new InterfaceC1321u() { // from class: H0.u0
        @Override // p086J4.InterfaceC1321u
        public final Object get() {
            return C0869v0.m3908m();
        }
    };

    /* JADX INFO: renamed from: j */
    private static final Random f3455j = new Random();

    /* JADX INFO: renamed from: a */
    private final AbstractC7856N.c f3456a;

    /* JADX INFO: renamed from: b */
    private final AbstractC7856N.b f3457b;

    /* JADX INFO: renamed from: c */
    private final HashMap f3458c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1321u f3459d;

    /* JADX INFO: renamed from: e */
    private InterfaceC0758D1.a f3460e;

    /* JADX INFO: renamed from: f */
    private AbstractC7856N f3461f;

    /* JADX INFO: renamed from: g */
    private String f3462g;

    /* JADX INFO: renamed from: h */
    private long f3463h;

    /* JADX INFO: renamed from: H0.v0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class a {

        /* JADX INFO: renamed from: a */
        private final String f3464a;

        /* JADX INFO: renamed from: b */
        private int f3465b;

        /* JADX INFO: renamed from: c */
        private long f3466c;

        /* JADX INFO: renamed from: d */
        private InterfaceC2039G.b f3467d;

        /* JADX INFO: renamed from: e */
        private boolean f3468e;

        /* JADX INFO: renamed from: f */
        private boolean f3469f;

        public a(String str, int i8, InterfaceC2039G.b bVar) {
            this.f3464a = str;
            this.f3465b = i8;
            this.f3466c = bVar == null ? -1L : bVar.f8609d;
            if (bVar == null || !bVar.m9687c()) {
                return;
            }
            this.f3467d = bVar;
        }

        /* JADX INFO: renamed from: l */
        private int m3920l(AbstractC7856N abstractC7856N, AbstractC7856N abstractC7856N2, int i8) {
            if (i8 >= abstractC7856N.mo9640p()) {
                if (i8 < abstractC7856N2.mo9640p()) {
                    return i8;
                }
                return -1;
            }
            abstractC7856N.m36845n(i8, C0869v0.this.f3456a);
            for (int i9 = C0869v0.this.f3456a.f34535n; i9 <= C0869v0.this.f3456a.f34536o; i9++) {
                int iMo2856b = abstractC7856N2.mo2856b(abstractC7856N.mo2862m(i9));
                if (iMo2856b != -1) {
                    return abstractC7856N2.m36842f(iMo2856b, C0869v0.this.f3457b).f34501c;
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: i */
        public boolean m3921i(int i8, InterfaceC2039G.b bVar) {
            if (bVar != null) {
                long j8 = bVar.f8609d;
                if (j8 != -1) {
                    InterfaceC2039G.b bVar2 = this.f3467d;
                    if (bVar2 == null) {
                        return !bVar.m9687c() && bVar.f8609d == this.f3466c;
                    }
                    return j8 == bVar2.f8609d && bVar.f8607b == bVar2.f8607b && bVar.f8608c == bVar2.f8608c;
                }
            }
            return i8 == this.f3465b;
        }

        /* JADX INFO: renamed from: j */
        public boolean m3922j(InterfaceC0811c.a aVar) {
            InterfaceC2039G.b bVar = aVar.f3346d;
            if (bVar == null) {
                return this.f3465b != aVar.f3345c;
            }
            long j8 = this.f3466c;
            if (j8 == -1) {
                return false;
            }
            if (bVar.f8609d > j8) {
                return true;
            }
            if (this.f3467d == null) {
                return false;
            }
            int iMo2856b = aVar.f3344b.mo2856b(bVar.f8606a);
            int iMo2856b2 = aVar.f3344b.mo2856b(this.f3467d.f8606a);
            InterfaceC2039G.b bVar2 = aVar.f3346d;
            if (bVar2.f8609d < this.f3467d.f8609d || iMo2856b < iMo2856b2) {
                return false;
            }
            if (iMo2856b > iMo2856b2) {
                return true;
            }
            if (!bVar2.m9687c()) {
                int i8 = aVar.f3346d.f8610e;
                return i8 == -1 || i8 > this.f3467d.f8607b;
            }
            InterfaceC2039G.b bVar3 = aVar.f3346d;
            int i9 = bVar3.f8607b;
            int i10 = bVar3.f8608c;
            InterfaceC2039G.b bVar4 = this.f3467d;
            int i11 = bVar4.f8607b;
            return i9 > i11 || (i9 == i11 && i10 > bVar4.f8608c);
        }

        /* JADX INFO: renamed from: k */
        public void m3923k(int i8, InterfaceC2039G.b bVar) {
            if (this.f3466c != -1 || i8 != this.f3465b || bVar == null || bVar.f8609d < C0869v0.this.m3909n()) {
                return;
            }
            this.f3466c = bVar.f8609d;
        }

        /* JADX INFO: renamed from: m */
        public boolean m3924m(AbstractC7856N abstractC7856N, AbstractC7856N abstractC7856N2) {
            int iM3920l = m3920l(abstractC7856N, abstractC7856N2, this.f3465b);
            this.f3465b = iM3920l;
            if (iM3920l == -1) {
                return false;
            }
            InterfaceC2039G.b bVar = this.f3467d;
            return bVar == null || abstractC7856N2.mo2856b(bVar.f8606a) != -1;
        }
    }

    public C0869v0() {
        this(f3454i);
    }

    /* JADX INFO: renamed from: l */
    private void m3907l(a aVar) {
        if (aVar.f3466c != -1 && aVar.f3468e) {
            this.f3463h = aVar.f3466c;
        }
        this.f3462g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static String m3908m() {
        byte[] bArr = new byte[12];
        f3455j.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public long m3909n() {
        a aVar = (a) this.f3458c.get(this.f3462g);
        return (aVar == null || aVar.f3466c == -1) ? this.f3463h + 1 : aVar.f3466c;
    }

    /* JADX INFO: renamed from: o */
    private a m3910o(int i8, InterfaceC2039G.b bVar) {
        a aVar = null;
        long j8 = Long.MAX_VALUE;
        for (a aVar2 : this.f3458c.values()) {
            aVar2.m3923k(i8, bVar);
            if (aVar2.m3921i(i8, bVar)) {
                long j9 = aVar2.f3466c;
                if (j9 == -1 || j9 < j8) {
                    aVar = aVar2;
                    j8 = j9;
                } else if (j9 == j8 && ((a) AbstractC0144e0.m396i(aVar)).f3467d != null && aVar2.f3467d != null) {
                    aVar = aVar2;
                }
            }
        }
        if (aVar != null) {
            return aVar;
        }
        String str = (String) this.f3459d.get();
        a aVar3 = new a(str, i8, bVar);
        this.f3458c.put(str, aVar3);
        return aVar3;
    }

    /* JADX INFO: renamed from: p */
    private void m3911p(InterfaceC0811c.a aVar) {
        if (aVar.f3344b.m36846q()) {
            String str = this.f3462g;
            if (str != null) {
                m3907l((a) AbstractC1315o.m5662p((a) this.f3458c.get(str)));
                return;
            }
            return;
        }
        a aVar2 = (a) this.f3458c.get(this.f3462g);
        a aVarM3910o = m3910o(aVar.f3345c, aVar.f3346d);
        this.f3462g = aVarM3910o.f3464a;
        mo3640c(aVar);
        InterfaceC2039G.b bVar = aVar.f3346d;
        if (bVar == null || !bVar.m9687c()) {
            return;
        }
        if (aVar2 != null && aVar2.f3466c == aVar.f3346d.f8609d && aVar2.f3467d != null && aVar2.f3467d.f8607b == aVar.f3346d.f8607b && aVar2.f3467d.f8608c == aVar.f3346d.f8608c) {
            return;
        }
        InterfaceC2039G.b bVar2 = aVar.f3346d;
        this.f3460e.mo3621s(aVar, m3910o(aVar.f3345c, new InterfaceC2039G.b(bVar2.f8606a, bVar2.f8609d)).f3464a, aVarM3910o.f3464a);
    }

    @Override // p064H0.InterfaceC0758D1
    /* JADX INFO: renamed from: a */
    public synchronized String mo3638a() {
        return this.f3462g;
    }

    @Override // p064H0.InterfaceC0758D1
    /* JADX INFO: renamed from: b */
    public synchronized void mo3639b(InterfaceC0811c.a aVar, int i8) {
        try {
            AbstractC1315o.m5662p(this.f3460e);
            boolean z8 = i8 == 0;
            Iterator it = this.f3458c.values().iterator();
            while (it.hasNext()) {
                a aVar2 = (a) it.next();
                if (aVar2.m3922j(aVar)) {
                    it.remove();
                    boolean zEquals = aVar2.f3464a.equals(this.f3462g);
                    if (zEquals) {
                        m3907l(aVar2);
                    }
                    if (aVar2.f3468e) {
                        this.f3460e.mo3617q(aVar, aVar2.f3464a, z8 && zEquals && aVar2.f3469f);
                    }
                }
            }
            m3911p(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p064H0.InterfaceC0758D1
    /* JADX INFO: renamed from: c */
    public synchronized void mo3640c(InterfaceC0811c.a aVar) {
        AbstractC1315o.m5662p(this.f3460e);
        if (aVar.f3344b.m36846q()) {
            return;
        }
        InterfaceC2039G.b bVar = aVar.f3346d;
        if (bVar != null) {
            long j8 = bVar.f8609d;
            if (j8 != -1 && j8 < m3909n()) {
                return;
            }
            a aVar2 = (a) this.f3458c.get(this.f3462g);
            if (aVar2 != null && aVar2.f3466c == -1 && aVar2.f3465b != aVar.f3345c) {
                return;
            }
        }
        a aVarM3910o = m3910o(aVar.f3345c, aVar.f3346d);
        if (this.f3462g == null) {
            this.f3462g = aVarM3910o.f3464a;
        }
        InterfaceC2039G.b bVar2 = aVar.f3346d;
        if (bVar2 != null && bVar2.m9687c()) {
            InterfaceC2039G.b bVar3 = aVar.f3346d;
            InterfaceC2039G.b bVar4 = new InterfaceC2039G.b(bVar3.f8606a, bVar3.f8609d, bVar3.f8607b);
            a aVarM3910o2 = m3910o(aVar.f3345c, bVar4);
            if (!aVarM3910o2.f3468e) {
                aVarM3910o2.f3468e = true;
                aVar.f3344b.mo2860h(aVar.f3346d.f8606a, this.f3457b);
                this.f3460e.mo3588b0(new InterfaceC0811c.a(aVar.f3343a, aVar.f3344b, aVar.f3345c, bVar4, Math.max(0L, AbstractC0144e0.m323B1(this.f3457b.m36853f(aVar.f3346d.f8607b)) + this.f3457b.m36861n()), aVar.f3348f, aVar.f3349g, aVar.f3350h, aVar.f3351i, aVar.f3352j), aVarM3910o2.f3464a);
            }
        }
        if (!aVarM3910o.f3468e) {
            aVarM3910o.f3468e = true;
            this.f3460e.mo3588b0(aVar, aVarM3910o.f3464a);
        }
        if (aVarM3910o.f3464a.equals(this.f3462g) && !aVarM3910o.f3469f) {
            aVarM3910o.f3469f = true;
            this.f3460e.mo3573O(aVar, aVarM3910o.f3464a);
        }
    }

    @Override // p064H0.InterfaceC0758D1
    /* JADX INFO: renamed from: d */
    public synchronized void mo3641d(InterfaceC0811c.a aVar) {
        InterfaceC0758D1.a aVar2;
        try {
            String str = this.f3462g;
            if (str != null) {
                m3907l((a) AbstractC1315o.m5662p((a) this.f3458c.get(str)));
            }
            Iterator it = this.f3458c.values().iterator();
            while (it.hasNext()) {
                a aVar3 = (a) it.next();
                it.remove();
                if (aVar3.f3468e && (aVar2 = this.f3460e) != null) {
                    aVar2.mo3617q(aVar, aVar3.f3464a, false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p064H0.InterfaceC0758D1
    /* JADX INFO: renamed from: e */
    public synchronized String mo3642e(AbstractC7856N abstractC7856N, InterfaceC2039G.b bVar) {
        return m3910o(abstractC7856N.mo2860h(bVar.f8606a, this.f3457b).f34501c, bVar).f3464a;
    }

    @Override // p064H0.InterfaceC0758D1
    /* JADX INFO: renamed from: f */
    public void mo3643f(InterfaceC0758D1.a aVar) {
        this.f3460e = aVar;
    }

    @Override // p064H0.InterfaceC0758D1
    /* JADX INFO: renamed from: g */
    public synchronized void mo3644g(InterfaceC0811c.a aVar) {
        try {
            AbstractC1315o.m5662p(this.f3460e);
            AbstractC7856N abstractC7856N = this.f3461f;
            this.f3461f = aVar.f3344b;
            Iterator it = this.f3458c.values().iterator();
            while (it.hasNext()) {
                a aVar2 = (a) it.next();
                if (!aVar2.m3924m(abstractC7856N, this.f3461f) || aVar2.m3922j(aVar)) {
                    it.remove();
                    if (aVar2.f3464a.equals(this.f3462g)) {
                        m3907l(aVar2);
                    }
                    if (aVar2.f3468e) {
                        this.f3460e.mo3617q(aVar, aVar2.f3464a, false);
                    }
                }
            }
            m3911p(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public C0869v0(InterfaceC1321u interfaceC1321u) {
        this.f3459d = interfaceC1321u;
        this.f3456a = new AbstractC7856N.c();
        this.f3457b = new AbstractC7856N.b();
        this.f3458c = new HashMap();
        this.f3461f = AbstractC7856N.f34488a;
        this.f3463h = -1L;
    }
}
