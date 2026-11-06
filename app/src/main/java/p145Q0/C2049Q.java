package p145Q0;

import androidx.media3.exoplayer.C3916l0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import p055G0.C0623X;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1306f;
import p095K4.AbstractC1402H;
import p172T0.AbstractC2404u;
import p172T0.InterfaceC2402s;
import p463y0.C7857O;
import p463y0.C7889x;

/* JADX INFO: renamed from: Q0.Q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2049Q implements InterfaceC2036D, InterfaceC2036D.a {

    /* JADX INFO: renamed from: n */
    private final InterfaceC2036D[] f8638n;

    /* JADX INFO: renamed from: o */
    private final boolean[] f8639o;

    /* JADX INFO: renamed from: q */
    private final InterfaceC2076j f8641q;

    /* JADX INFO: renamed from: t */
    private InterfaceC2036D.a f8644t;

    /* JADX INFO: renamed from: u */
    private C2093r0 f8645u;

    /* JADX INFO: renamed from: w */
    private InterfaceC2073h0 f8647w;

    /* JADX INFO: renamed from: r */
    private final ArrayList f8642r = new ArrayList();

    /* JADX INFO: renamed from: s */
    private final HashMap f8643s = new HashMap();

    /* JADX INFO: renamed from: p */
    private final IdentityHashMap f8640p = new IdentityHashMap();

    /* JADX INFO: renamed from: v */
    private InterfaceC2036D[] f8646v = new InterfaceC2036D[0];

    /* JADX INFO: renamed from: Q0.Q$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a extends AbstractC2404u {

        /* JADX INFO: renamed from: b */
        private final C7857O f8648b;

        public a(InterfaceC2402s interfaceC2402s, C7857O c7857o) {
            super(interfaceC2402s);
            this.f8648b = c7857o;
        }

        @Override // p172T0.InterfaceC2406w
        /* JADX INFO: renamed from: a */
        public C7857O mo9720a() {
            return this.f8648b;
        }

        @Override // p172T0.InterfaceC2406w
        /* JADX INFO: renamed from: b */
        public C7889x mo9721b(int i8) {
            return this.f8648b.m36879a(m11290e().mo11145c(i8));
        }

        @Override // p172T0.AbstractC2404u
        public boolean equals(Object obj) {
            if (super.equals(obj) && (obj instanceof a)) {
                return this.f8648b.equals(((a) obj).f8648b);
            }
            return false;
        }

        @Override // p172T0.AbstractC2404u
        public int hashCode() {
            return (super.hashCode() * 31) + this.f8648b.hashCode();
        }

        @Override // p172T0.InterfaceC2402s
        /* JADX INFO: renamed from: q */
        public C7889x mo9722q() {
            return this.f8648b.m36879a(m11290e().mo11152p());
        }
    }

    public C2049Q(InterfaceC2076j interfaceC2076j, long[] jArr, InterfaceC2036D... interfaceC2036DArr) {
        this.f8641q = interfaceC2076j;
        this.f8638n = interfaceC2036DArr;
        this.f8647w = interfaceC2076j.empty();
        this.f8639o = new boolean[interfaceC2036DArr.length];
        for (int i8 = 0; i8 < interfaceC2036DArr.length; i8++) {
            long j8 = jArr[i8];
            if (j8 != 0) {
                this.f8639o[i8] = true;
                this.f8638n[i8] = new C2087o0(interfaceC2036DArr[i8], j8);
            }
        }
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: a */
    public boolean mo9643a(C3916l0 c3916l0) {
        if (this.f8642r.isEmpty()) {
            return this.f8647w.mo9643a(c3916l0);
        }
        int size = this.f8642r.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((InterfaceC2036D) this.f8642r.get(i8)).mo9643a(c3916l0);
        }
        return false;
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: b */
    public long mo9644b() {
        return this.f8647w.mo9644b();
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: c */
    public boolean mo9645c() {
        return this.f8647w.mo9645c();
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: d */
    public long mo9646d() {
        return this.f8647w.mo9646d();
    }

    @Override // p145Q0.InterfaceC2036D, p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: e */
    public void mo9647e(long j8) {
        this.f8647w.mo9647e(j8);
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: h */
    public long mo9648h(long j8) {
        boolean z8 = true;
        for (InterfaceC2036D interfaceC2036D : this.f8638n) {
            z8 &= interfaceC2036D.mo9648h(j8) == j8;
        }
        if (z8) {
            return j8;
        }
        return Long.MIN_VALUE;
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: i */
    public long mo9649i(long j8, C0623X c0623x) {
        InterfaceC2036D[] interfaceC2036DArr = this.f8646v;
        return (interfaceC2036DArr.length > 0 ? interfaceC2036DArr[0] : this.f8638n[0]).mo9649i(j8, c0623x);
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: j */
    public void mo9650j() {
        for (InterfaceC2036D interfaceC2036D : this.f8638n) {
            interfaceC2036D.mo9650j();
        }
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: k */
    public long mo9651k(InterfaceC2402s[] interfaceC2402sArr, boolean[] zArr, InterfaceC2071g0[] interfaceC2071g0Arr, boolean[] zArr2, long j8) {
        int[] iArr = new int[interfaceC2402sArr.length];
        int[] iArr2 = new int[interfaceC2402sArr.length];
        int i8 = 0;
        for (int i9 = 0; i9 < interfaceC2402sArr.length; i9++) {
            InterfaceC2071g0 interfaceC2071g0 = interfaceC2071g0Arr[i9];
            Integer num = interfaceC2071g0 == null ? null : (Integer) this.f8640p.get(interfaceC2071g0);
            iArr[i9] = num == null ? -1 : num.intValue();
            InterfaceC2402s interfaceC2402s = interfaceC2402sArr[i9];
            if (interfaceC2402s != null) {
                String str = interfaceC2402s.mo9720a().f34541b;
                iArr2[i9] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i9] = -1;
            }
        }
        this.f8640p.clear();
        int length = interfaceC2402sArr.length;
        InterfaceC2071g0[] interfaceC2071g0Arr2 = new InterfaceC2071g0[length];
        InterfaceC2071g0[] interfaceC2071g0Arr3 = new InterfaceC2071g0[interfaceC2402sArr.length];
        InterfaceC2402s[] interfaceC2402sArr2 = new InterfaceC2402s[interfaceC2402sArr.length];
        ArrayList arrayList = new ArrayList(this.f8638n.length);
        long j9 = j8;
        int i10 = 0;
        while (i10 < this.f8638n.length) {
            for (int i11 = i8; i11 < interfaceC2402sArr.length; i11++) {
                interfaceC2071g0Arr3[i11] = iArr[i11] == i10 ? interfaceC2071g0Arr[i11] : null;
                if (iArr2[i11] == i10) {
                    InterfaceC2402s interfaceC2402s2 = (InterfaceC2402s) AbstractC1315o.m5662p(interfaceC2402sArr[i11]);
                    interfaceC2402sArr2[i11] = new a(interfaceC2402s2, (C7857O) AbstractC1315o.m5662p((C7857O) this.f8643s.get(interfaceC2402s2.mo9720a())));
                } else {
                    interfaceC2402sArr2[i11] = null;
                }
            }
            int i12 = i10;
            long jMo9651k = this.f8638n[i10].mo9651k(interfaceC2402sArr2, zArr, interfaceC2071g0Arr3, zArr2, j9);
            if (i12 == 0) {
                j9 = jMo9651k;
            } else if (jMo9651k != j9) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z8 = false;
            for (int i13 = 0; i13 < interfaceC2402sArr.length; i13++) {
                if (iArr2[i13] == i12) {
                    InterfaceC2071g0 interfaceC2071g1 = (InterfaceC2071g0) AbstractC1315o.m5662p(interfaceC2071g0Arr3[i13]);
                    interfaceC2071g0Arr2[i13] = interfaceC2071g0Arr3[i13];
                    this.f8640p.put(interfaceC2071g1, Integer.valueOf(i12));
                    z8 = true;
                } else if (iArr[i13] == i12) {
                    AbstractC1315o.m5667u(interfaceC2071g0Arr3[i13] == null);
                }
            }
            if (z8) {
                arrayList.add(this.f8638n[i12]);
            }
            i10 = i12 + 1;
            i8 = 0;
        }
        int i14 = i8;
        System.arraycopy(interfaceC2071g0Arr2, i14, interfaceC2071g0Arr, i14, length);
        this.f8646v = (InterfaceC2036D[]) arrayList.toArray(new InterfaceC2036D[i14]);
        this.f8647w = this.f8641q.mo9952a(arrayList, AbstractC1402H.m6425i(arrayList, new InterfaceC1306f() { // from class: Q0.P
            @Override // p086J4.InterfaceC1306f
            public final Object apply(Object obj) {
                return ((InterfaceC2036D) obj).mo9656u().m10018c();
            }
        }));
        return j9;
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: l */
    public void mo9652l() {
        for (InterfaceC2036D interfaceC2036D : this.f8638n) {
            interfaceC2036D.mo9652l();
        }
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: m */
    public long mo9653m(long j8) {
        long jMo9653m = this.f8646v[0].mo9653m(j8);
        int i8 = 1;
        while (true) {
            InterfaceC2036D[] interfaceC2036DArr = this.f8646v;
            if (i8 >= interfaceC2036DArr.length) {
                return jMo9653m;
            }
            if (interfaceC2036DArr[i8].mo9653m(jMo9653m) != jMo9653m) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i8++;
        }
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: o */
    public void mo9654o(InterfaceC2036D.a aVar, long j8) {
        this.f8644t = aVar;
        Collections.addAll(this.f8642r, this.f8638n);
        for (InterfaceC2036D interfaceC2036D : this.f8638n) {
            interfaceC2036D.mo9654o(this, j8);
        }
    }

    @Override // p145Q0.InterfaceC2036D.a
    /* JADX INFO: renamed from: p */
    public void mo9658p(InterfaceC2036D interfaceC2036D) {
        this.f8642r.remove(interfaceC2036D);
        if (!this.f8642r.isEmpty()) {
            return;
        }
        int i8 = 0;
        for (InterfaceC2036D interfaceC2036D2 : this.f8638n) {
            i8 += interfaceC2036D2.mo9656u().f9000a;
        }
        C7857O[] c7857oArr = new C7857O[i8];
        int i9 = 0;
        int i10 = 0;
        while (true) {
            InterfaceC2036D[] interfaceC2036DArr = this.f8638n;
            if (i9 >= interfaceC2036DArr.length) {
                this.f8645u = new C2093r0(c7857oArr);
                ((InterfaceC2036D.a) AbstractC1315o.m5662p(this.f8644t)).mo9658p(this);
                return;
            }
            C2093r0 c2093r0Mo9656u = interfaceC2036DArr[i9].mo9656u();
            int i11 = c2093r0Mo9656u.f9000a;
            int i12 = 0;
            while (i12 < i11) {
                C7857O c7857oM10017b = c2093r0Mo9656u.m10017b(i12);
                C7889x[] c7889xArr = new C7889x[c7857oM10017b.f34540a];
                for (int i13 = 0; i13 < c7857oM10017b.f34540a; i13++) {
                    C7889x c7889xM36879a = c7857oM10017b.m36879a(i13);
                    C7889x.b bVarM37038b = c7889xM36879a.m37038b();
                    StringBuilder sb = new StringBuilder();
                    sb.append(i9);
                    sb.append(":");
                    String str = c7889xM36879a.f34877a;
                    if (str == null) {
                        str = "";
                    }
                    sb.append(str);
                    bVarM37038b.m37125p0(sb.toString());
                    if (c7889xM36879a.f34891o != null) {
                        bVarM37038b.m37091C0(i9 + ":" + c7889xM36879a.f34891o);
                    }
                    c7889xArr[i13] = bVarM37038b.m37104U();
                }
                C7857O c7857o = new C7857O(i9 + ":" + c7857oM10017b.f34541b, c7889xArr);
                this.f8643s.put(c7857o, c7857oM10017b);
                c7857oArr[i10] = c7857o;
                i12++;
                i10++;
            }
            i9++;
        }
    }

    /* JADX INFO: renamed from: r */
    public InterfaceC2036D m9718r(int i8) {
        return this.f8639o[i8] ? ((C2087o0) this.f8638n[i8]).m9982q() : this.f8638n[i8];
    }

    @Override // p145Q0.InterfaceC2073h0.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void mo9717f(InterfaceC2036D interfaceC2036D) {
        ((InterfaceC2036D.a) AbstractC1315o.m5662p(this.f8644t)).mo9717f(this);
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: t */
    public long mo9655t() {
        long j8 = -9223372036854775807L;
        for (InterfaceC2036D interfaceC2036D : this.f8646v) {
            long jMo9655t = interfaceC2036D.mo9655t();
            if (jMo9655t == -9223372036854775807L) {
                if (j8 != -9223372036854775807L && interfaceC2036D.mo9653m(j8) != j8) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j8 == -9223372036854775807L) {
                for (InterfaceC2036D interfaceC2036D2 : this.f8646v) {
                    if (interfaceC2036D2 == interfaceC2036D) {
                        break;
                    }
                    if (interfaceC2036D2.mo9653m(jMo9655t) != jMo9655t) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j8 = jMo9655t;
            } else if (jMo9655t != j8) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j8;
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: u */
    public C2093r0 mo9656u() {
        return (C2093r0) AbstractC1315o.m5662p(this.f8645u);
    }

    @Override // p145Q0.InterfaceC2036D
    /* JADX INFO: renamed from: x */
    public void mo9657x(long j8, boolean z8) {
        for (InterfaceC2036D interfaceC2036D : this.f8646v) {
            interfaceC2036D.mo9657x(j8, z8);
        }
    }
}
