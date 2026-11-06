package p145Q0;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p028D0.InterfaceC0279A;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1406L;
import p095K4.InterfaceC1405K;
import p181U0.InterfaceC2507b;
import p463y0.AbstractC7856N;
import p463y0.C7843A;

/* JADX INFO: renamed from: Q0.S */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2050S extends AbstractC2072h {

    /* JADX INFO: renamed from: x */
    private static final C7843A f8649x = new C7843A.c().m36601c("MergingMediaSource").m36599a();

    /* JADX INFO: renamed from: k */
    private final boolean f8650k;

    /* JADX INFO: renamed from: l */
    private final boolean f8651l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC2039G[] f8652m;

    /* JADX INFO: renamed from: n */
    private final List f8653n;

    /* JADX INFO: renamed from: o */
    private final AbstractC7856N[] f8654o;

    /* JADX INFO: renamed from: p */
    private final ArrayList f8655p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC2076j f8656q;

    /* JADX INFO: renamed from: r */
    private final Map f8657r;

    /* JADX INFO: renamed from: s */
    private final InterfaceC1405K f8658s;

    /* JADX INFO: renamed from: t */
    private int f8659t;

    /* JADX INFO: renamed from: u */
    private long[][] f8660u;

    /* JADX INFO: renamed from: v */
    private c f8661v;

    /* JADX INFO: renamed from: w */
    private boolean f8662w;

    /* JADX INFO: renamed from: Q0.S$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b extends AbstractC2100w {

        /* JADX INFO: renamed from: f */
        private final long[] f8663f;

        /* JADX INFO: renamed from: g */
        private final long[] f8664g;

        public b(AbstractC7856N abstractC7856N, Map map) {
            super(abstractC7856N);
            int iMo9640p = abstractC7856N.mo9640p();
            this.f8664g = new long[abstractC7856N.mo9640p()];
            AbstractC7856N.c cVar = new AbstractC7856N.c();
            for (int i8 = 0; i8 < iMo9640p; i8++) {
                this.f8664g[i8] = abstractC7856N.m36845n(i8, cVar).f34534m;
            }
            int iMo9639i = abstractC7856N.mo9639i();
            this.f8663f = new long[iMo9639i];
            AbstractC7856N.b bVar = new AbstractC7856N.b();
            for (int i9 = 0; i9 < iMo9639i; i9++) {
                abstractC7856N.mo2859g(i9, bVar, true);
                long jLongValue = ((Long) AbstractC1315o.m5662p((Long) map.get(bVar.f34500b))).longValue();
                long[] jArr = this.f8663f;
                jLongValue = jLongValue == Long.MIN_VALUE ? bVar.f34502d : jLongValue;
                jArr[i9] = jLongValue;
                long j8 = bVar.f34502d;
                if (j8 != -9223372036854775807L) {
                    long[] jArr2 = this.f8664g;
                    int i10 = bVar.f34501c;
                    jArr2[i10] = jArr2[i10] - (j8 - jLongValue);
                }
            }
        }

        @Override // p145Q0.AbstractC2100w, p463y0.AbstractC7856N
        /* JADX INFO: renamed from: g */
        public AbstractC7856N.b mo2859g(int i8, AbstractC7856N.b bVar, boolean z8) {
            super.mo2859g(i8, bVar, z8);
            bVar.f34502d = this.f8663f[i8];
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x001e  */
        @Override // p145Q0.AbstractC2100w, p463y0.AbstractC7856N
        /* JADX INFO: renamed from: o */
        public AbstractC7856N.c mo2863o(int i8, AbstractC7856N.c cVar, long j8) {
            long jMin;
            super.mo2863o(i8, cVar, j8);
            long j9 = this.f8664g[i8];
            cVar.f34534m = j9;
            if (j9 != -9223372036854775807L) {
                long j10 = cVar.f34533l;
                if (j10 == -9223372036854775807L) {
                    jMin = cVar.f34533l;
                } else {
                    jMin = Math.min(j10, j9);
                }
            } else {
                jMin = cVar.f34533l;
            }
            cVar.f34533l = jMin;
            return cVar;
        }
    }

    /* JADX INFO: renamed from: Q0.S$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c extends IOException {

        /* JADX INFO: renamed from: n */
        public final int f8665n;

        public c(int i8) {
            this.f8665n = i8;
        }
    }

    /* JADX INFO: renamed from: Q0.S$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d {

        /* JADX INFO: renamed from: a */
        private final InterfaceC2039G.b f8666a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC2036D f8667b;

        private d(InterfaceC2039G.b bVar, InterfaceC2036D interfaceC2036D) {
            this.f8666a = bVar;
            this.f8667b = interfaceC2036D;
        }
    }

    public C2050S(InterfaceC2039G... interfaceC2039GArr) {
        this(false, interfaceC2039GArr);
    }

    /* JADX INFO: renamed from: J */
    private void m9723J() {
        AbstractC7856N.b bVar = new AbstractC7856N.b();
        for (int i8 = 0; i8 < this.f8659t; i8++) {
            long j8 = -this.f8654o[0].m36842f(i8, bVar).m36862o();
            int i9 = 1;
            while (true) {
                AbstractC7856N[] abstractC7856NArr = this.f8654o;
                if (i9 < abstractC7856NArr.length) {
                    this.f8660u[i8][i9] = j8 - (-abstractC7856NArr[i9].m36842f(i8, bVar).m36862o());
                    i9++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: M */
    private void m9724M() {
        AbstractC7856N[] abstractC7856NArr;
        AbstractC7856N.b bVar = new AbstractC7856N.b();
        for (int i8 = 0; i8 < this.f8659t; i8++) {
            int i9 = 0;
            long j8 = Long.MIN_VALUE;
            while (true) {
                abstractC7856NArr = this.f8654o;
                if (i9 >= abstractC7856NArr.length) {
                    break;
                }
                long jM36858k = abstractC7856NArr[i9].m36842f(i8, bVar).m36858k();
                if (jM36858k != -9223372036854775807L) {
                    long j9 = jM36858k + this.f8660u[i8][i9];
                    if (j8 == Long.MIN_VALUE || j9 < j8) {
                        j8 = j9;
                    }
                }
                i9++;
            }
            Object objMo2862m = abstractC7856NArr[0].mo2862m(i8);
            this.f8657r.put(objMo2862m, Long.valueOf(j8));
            Iterator it = this.f8658s.get(objMo2862m).iterator();
            while (it.hasNext()) {
                ((C2066e) it.next()).m9871D(0L, j8);
            }
        }
    }

    @Override // p145Q0.AbstractC2072h, p145Q0.AbstractC2058a
    /* JADX INFO: renamed from: A */
    protected void mo9725A(InterfaceC0279A interfaceC0279A) {
        super.mo9725A(interfaceC0279A);
        for (int i8 = 0; i8 < this.f8652m.length; i8++) {
            m9947I(Integer.valueOf(i8), this.f8652m[i8]);
        }
    }

    @Override // p145Q0.AbstractC2072h, p145Q0.AbstractC2058a
    /* JADX INFO: renamed from: C */
    protected void mo9626C() {
        super.mo9626C();
        Arrays.fill(this.f8654o, (Object) null);
        this.f8659t = -1;
        this.f8661v = null;
        this.f8655p.clear();
        Collections.addAll(this.f8655p, this.f8652m);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p145Q0.AbstractC2072h
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public InterfaceC2039G.b mo9726E(Integer num, InterfaceC2039G.b bVar) {
        List list = (List) this.f8653n.get(num.intValue());
        for (int i8 = 0; i8 < list.size(); i8++) {
            if (((d) list.get(i8)).f8666a.equals(bVar)) {
                return ((d) ((List) this.f8653n.get(0)).get(i8)).f8666a;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p145Q0.AbstractC2072h
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void mo9727H(Integer num, InterfaceC2039G interfaceC2039G, AbstractC7856N abstractC7856N) {
        if (this.f8661v != null) {
            return;
        }
        if (this.f8659t == -1) {
            this.f8659t = abstractC7856N.mo9639i();
        } else if (abstractC7856N.mo9639i() != this.f8659t) {
            this.f8661v = new c(0);
            return;
        }
        if (this.f8660u.length == 0) {
            this.f8660u = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f8659t, this.f8654o.length);
        }
        this.f8655p.remove(interfaceC2039G);
        this.f8654o[num.intValue()] = abstractC7856N;
        if (this.f8655p.isEmpty()) {
            if (this.f8650k) {
                m9723J();
            }
            AbstractC7856N bVar = this.f8654o[0];
            if (this.f8651l) {
                m9724M();
                bVar = new b(bVar, this.f8657r);
            }
            m9820B(bVar);
        }
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: a */
    public void mo9632a(InterfaceC2036D interfaceC2036D) {
        if (this.f8651l) {
            C2066e c2066e = (C2066e) interfaceC2036D;
            for (Map.Entry entry : this.f8658s.mo6459a()) {
                if (((C2066e) entry.getValue()).equals(c2066e)) {
                    this.f8658s.remove(entry.getKey(), entry.getValue());
                    break;
                }
            }
            interfaceC2036D = c2066e.f8809n;
        }
        C2049Q c2049q = (C2049Q) interfaceC2036D;
        for (int i8 = 0; i8 < this.f8652m.length; i8++) {
            List list = (List) this.f8653n.get(i8);
            InterfaceC2036D interfaceC2036DM9718r = c2049q.m9718r(i8);
            for (int i9 = 0; i9 < list.size(); i9++) {
                if (((d) list.get(i9)).f8667b.equals(interfaceC2036DM9718r)) {
                    list.remove(i9);
                    break;
                }
            }
            this.f8652m[i8].mo9632a(c2049q.m9718r(i8));
        }
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: g */
    public C7843A mo9670g() {
        InterfaceC2039G[] interfaceC2039GArr = this.f8652m;
        return interfaceC2039GArr.length > 0 ? interfaceC2039GArr[0].mo9670g() : f8649x;
    }

    @Override // p145Q0.AbstractC2072h, p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: k */
    public void mo9673k() throws c {
        c cVar = this.f8661v;
        if (cVar != null) {
            throw cVar;
        }
        super.mo9673k();
    }

    @Override // p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: n */
    public InterfaceC2036D mo9633n(InterfaceC2039G.b bVar, InterfaceC2507b interfaceC2507b, long j8) {
        int length = this.f8652m.length;
        InterfaceC2036D[] interfaceC2036DArr = new InterfaceC2036D[length];
        int iMo2856b = this.f8654o[0].mo2856b(bVar.f8606a);
        for (int i8 = 0; i8 < length; i8++) {
            InterfaceC2039G.b bVarM9685a = bVar.m9685a(this.f8654o[i8].mo2862m(iMo2856b));
            interfaceC2036DArr[i8] = this.f8652m[i8].mo9633n(bVarM9685a, interfaceC2507b, j8 - this.f8660u[iMo2856b][i8]);
            ((List) this.f8653n.get(i8)).add(new d(bVarM9685a, interfaceC2036DArr[i8]));
        }
        C2049Q c2049q = new C2049Q(this.f8656q, this.f8660u[iMo2856b], interfaceC2036DArr);
        if (!this.f8651l) {
            return c2049q;
        }
        C2066e c2066e = new C2066e(c2049q, false, 0L, ((Long) AbstractC1315o.m5662p((Long) this.f8657r.get(bVar.f8606a))).longValue(), this.f8662w);
        this.f8658s.put(bVar.f8606a, c2066e);
        return c2066e;
    }

    @Override // p145Q0.AbstractC2058a, p145Q0.InterfaceC2039G
    /* JADX INFO: renamed from: o */
    public void mo9634o(C7843A c7843a) {
        this.f8652m[0].mo9634o(c7843a);
    }

    public C2050S(boolean z8, InterfaceC2039G... interfaceC2039GArr) {
        this(z8, false, interfaceC2039GArr);
    }

    public C2050S(boolean z8, boolean z9, InterfaceC2039G... interfaceC2039GArr) {
        this(z8, z9, new C2078k(), interfaceC2039GArr);
    }

    public C2050S(boolean z8, boolean z9, InterfaceC2076j interfaceC2076j, InterfaceC2039G... interfaceC2039GArr) {
        this.f8650k = z8;
        this.f8651l = z9;
        this.f8652m = interfaceC2039GArr;
        this.f8656q = interfaceC2076j;
        this.f8655p = new ArrayList(Arrays.asList(interfaceC2039GArr));
        this.f8659t = -1;
        this.f8653n = new ArrayList(interfaceC2039GArr.length);
        for (int i8 = 0; i8 < interfaceC2039GArr.length; i8++) {
            this.f8653n.add(new ArrayList());
        }
        this.f8654o = new AbstractC7856N[interfaceC2039GArr.length];
        this.f8660u = new long[0][];
        this.f8657r = new HashMap();
        this.f8658s = AbstractC1406L.m6462a().m6469a().mo6468e();
    }
}
