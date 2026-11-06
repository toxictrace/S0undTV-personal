package p453x;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import p426u.AbstractC7410e;
import p426u.C7409d;
import p426u.C7414i;
import p462y.AbstractC7834h;
import p462y.AbstractC7835i;
import p462y.C7828b;
import p462y.C7831e;

/* JADX INFO: renamed from: x.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7742f extends AbstractC7749m {

    /* JADX INFO: renamed from: O0 */
    private int f33452O0;

    /* JADX INFO: renamed from: S0 */
    int f33456S0;

    /* JADX INFO: renamed from: T0 */
    int f33457T0;

    /* JADX INFO: renamed from: U0 */
    int f33458U0;

    /* JADX INFO: renamed from: V0 */
    int f33459V0;

    /* JADX INFO: renamed from: M0 */
    C7828b f33450M0 = new C7828b(this);

    /* JADX INFO: renamed from: N0 */
    public C7831e f33451N0 = new C7831e(this);

    /* JADX INFO: renamed from: P0 */
    protected C7828b.b f33453P0 = null;

    /* JADX INFO: renamed from: Q0 */
    private boolean f33454Q0 = false;

    /* JADX INFO: renamed from: R0 */
    protected C7409d f33455R0 = new C7409d();

    /* JADX INFO: renamed from: W0 */
    public int f33460W0 = 0;

    /* JADX INFO: renamed from: X0 */
    public int f33461X0 = 0;

    /* JADX INFO: renamed from: Y0 */
    C7739c[] f33462Y0 = new C7739c[4];

    /* JADX INFO: renamed from: Z0 */
    C7739c[] f33463Z0 = new C7739c[4];

    /* JADX INFO: renamed from: a1 */
    public boolean f33464a1 = false;

    /* JADX INFO: renamed from: b1 */
    public boolean f33465b1 = false;

    /* JADX INFO: renamed from: c1 */
    public boolean f33466c1 = false;

    /* JADX INFO: renamed from: d1 */
    public int f33467d1 = 0;

    /* JADX INFO: renamed from: e1 */
    public int f33468e1 = 0;

    /* JADX INFO: renamed from: f1 */
    private int f33469f1 = 257;

    /* JADX INFO: renamed from: g1 */
    public boolean f33470g1 = false;

    /* JADX INFO: renamed from: h1 */
    private boolean f33471h1 = false;

    /* JADX INFO: renamed from: i1 */
    private boolean f33472i1 = false;

    /* JADX INFO: renamed from: j1 */
    int f33473j1 = 0;

    /* JADX INFO: renamed from: k1 */
    private WeakReference f33474k1 = null;

    /* JADX INFO: renamed from: l1 */
    private WeakReference f33475l1 = null;

    /* JADX INFO: renamed from: m1 */
    private WeakReference f33476m1 = null;

    /* JADX INFO: renamed from: n1 */
    private WeakReference f33477n1 = null;

    /* JADX INFO: renamed from: o1 */
    HashSet f33478o1 = new HashSet();

    /* JADX INFO: renamed from: p1 */
    public C7828b.a f33479p1 = new C7828b.a();

    /* JADX INFO: renamed from: B1 */
    private void m35786B1(C7740d c7740d, C7414i c7414i) {
        this.f33455R0.m34893h(c7414i, this.f33455R0.m34900q(c7740d), 0, 5);
    }

    /* JADX INFO: renamed from: C1 */
    private void m35787C1(C7740d c7740d, C7414i c7414i) {
        this.f33455R0.m34893h(this.f33455R0.m34900q(c7740d), c7414i, 0, 5);
    }

    /* JADX INFO: renamed from: D1 */
    private void m35788D1(C7741e c7741e) {
        int i8 = this.f33461X0 + 1;
        C7739c[] c7739cArr = this.f33462Y0;
        if (i8 >= c7739cArr.length) {
            this.f33462Y0 = (C7739c[]) Arrays.copyOf(c7739cArr, c7739cArr.length * 2);
        }
        this.f33462Y0[this.f33461X0] = new C7739c(c7741e, 1, m35806R1());
        this.f33461X0++;
    }

    /* JADX INFO: renamed from: U1 */
    public static boolean m35789U1(int i8, C7741e c7741e, C7828b.b bVar, C7828b.a aVar, int i9) {
        int i10;
        int i11;
        if (bVar == null) {
            return false;
        }
        if (c7741e.m35718V() == 8 || (c7741e instanceof C7744h) || (c7741e instanceof C7737a)) {
            aVar.f34096e = 0;
            aVar.f34097f = 0;
            return false;
        }
        aVar.f34092a = c7741e.m35679A();
        aVar.f34093b = c7741e.m35714T();
        aVar.f34094c = c7741e.m35720W();
        aVar.f34095d = c7741e.m35782x();
        aVar.f34100i = false;
        aVar.f34101j = i9;
        C7741e.b bVar2 = aVar.f34092a;
        C7741e.b bVar3 = C7741e.b.MATCH_CONSTRAINT;
        boolean z8 = bVar2 == bVar3;
        boolean z9 = aVar.f34093b == bVar3;
        boolean z10 = z8 && c7741e.f33399d0 > 0.0f;
        boolean z11 = z9 && c7741e.f33399d0 > 0.0f;
        if (z8 && c7741e.m35728a0(0) && c7741e.f33436w == 0 && !z10) {
            aVar.f34092a = C7741e.b.WRAP_CONTENT;
            if (z9 && c7741e.f33438x == 0) {
                aVar.f34092a = C7741e.b.FIXED;
            }
            z8 = false;
        }
        if (z9 && c7741e.m35728a0(1) && c7741e.f33438x == 0 && !z11) {
            aVar.f34093b = C7741e.b.WRAP_CONTENT;
            if (z8 && c7741e.f33436w == 0) {
                aVar.f34093b = C7741e.b.FIXED;
            }
            z9 = false;
        }
        if (c7741e.mo35635n0()) {
            aVar.f34092a = C7741e.b.FIXED;
            z8 = false;
        }
        if (c7741e.mo35636o0()) {
            aVar.f34093b = C7741e.b.FIXED;
            z9 = false;
        }
        if (z10) {
            if (c7741e.f33440y[0] == 4) {
                aVar.f34092a = C7741e.b.FIXED;
            } else if (!z9) {
                C7741e.b bVar4 = aVar.f34093b;
                C7741e.b bVar5 = C7741e.b.FIXED;
                if (bVar4 == bVar5) {
                    i11 = aVar.f34095d;
                } else {
                    aVar.f34092a = C7741e.b.WRAP_CONTENT;
                    bVar.mo15656b(c7741e, aVar);
                    i11 = aVar.f34097f;
                }
                aVar.f34092a = bVar5;
                aVar.f34094c = (int) (c7741e.m35778v() * i11);
            }
        }
        if (z11) {
            if (c7741e.f33440y[1] == 4) {
                aVar.f34093b = C7741e.b.FIXED;
            } else if (!z8) {
                C7741e.b bVar6 = aVar.f34092a;
                C7741e.b bVar7 = C7741e.b.FIXED;
                if (bVar6 == bVar7) {
                    i10 = aVar.f34094c;
                } else {
                    aVar.f34093b = C7741e.b.WRAP_CONTENT;
                    bVar.mo15656b(c7741e, aVar);
                    i10 = aVar.f34096e;
                }
                aVar.f34093b = bVar7;
                if (c7741e.m35780w() == -1) {
                    aVar.f34095d = (int) (i10 / c7741e.m35778v());
                } else {
                    aVar.f34095d = (int) (c7741e.m35778v() * i10);
                }
            }
        }
        bVar.mo15656b(c7741e, aVar);
        c7741e.m35755l1(aVar.f34096e);
        c7741e.m35703M0(aVar.f34097f);
        c7741e.m35701L0(aVar.f34099h);
        c7741e.m35681B0(aVar.f34098g);
        aVar.f34101j = C7828b.a.f34089k;
        return aVar.f34100i;
    }

    /* JADX INFO: renamed from: W1 */
    private void m35790W1() {
        this.f33460W0 = 0;
        this.f33461X0 = 0;
    }

    /* JADX INFO: renamed from: y1 */
    private void m35791y1(C7741e c7741e) {
        int i8 = this.f33460W0 + 1;
        C7739c[] c7739cArr = this.f33463Z0;
        if (i8 >= c7739cArr.length) {
            this.f33463Z0 = (C7739c[]) Arrays.copyOf(c7739cArr, c7739cArr.length * 2);
        }
        this.f33463Z0[this.f33460W0] = new C7739c(c7741e, 0, m35806R1());
        this.f33460W0++;
    }

    /* JADX INFO: renamed from: A1 */
    public void m35792A1(C7740d c7740d) {
        WeakReference weakReference = this.f33475l1;
        if (weakReference == null || weakReference.get() == null || c7740d.m35652e() > ((C7740d) this.f33475l1.get()).m35652e()) {
            this.f33475l1 = new WeakReference(c7740d);
        }
    }

    /* JADX INFO: renamed from: E1 */
    void m35793E1(C7740d c7740d) {
        WeakReference weakReference = this.f33476m1;
        if (weakReference == null || weakReference.get() == null || c7740d.m35652e() > ((C7740d) this.f33476m1.get()).m35652e()) {
            this.f33476m1 = new WeakReference(c7740d);
        }
    }

    /* JADX INFO: renamed from: F1 */
    void m35794F1(C7740d c7740d) {
        WeakReference weakReference = this.f33474k1;
        if (weakReference == null || weakReference.get() == null || c7740d.m35652e() > ((C7740d) this.f33474k1.get()).m35652e()) {
            this.f33474k1 = new WeakReference(c7740d);
        }
    }

    /* JADX INFO: renamed from: G1 */
    public boolean m35795G1(boolean z8) {
        return this.f33451N0.m36543f(z8);
    }

    /* JADX INFO: renamed from: H1 */
    public boolean m35796H1(boolean z8) {
        return this.f33451N0.m36544g(z8);
    }

    /* JADX INFO: renamed from: I1 */
    public boolean m35797I1(boolean z8, int i8) {
        return this.f33451N0.m36545h(z8, i8);
    }

    /* JADX INFO: renamed from: J1 */
    public void m35798J1(AbstractC7410e abstractC7410e) {
        this.f33455R0.m34903v(abstractC7410e);
    }

    /* JADX INFO: renamed from: K1 */
    public C7828b.b m35799K1() {
        return this.f33453P0;
    }

    /* JADX INFO: renamed from: L1 */
    public int m35800L1() {
        return this.f33469f1;
    }

    /* JADX INFO: renamed from: M1 */
    public C7409d m35801M1() {
        return this.f33455R0;
    }

    /* JADX INFO: renamed from: N1 */
    public boolean m35802N1() {
        return false;
    }

    @Override // p453x.C7741e
    /* JADX INFO: renamed from: O */
    public void mo35706O(StringBuilder sb) {
        sb.append(this.f33420o + ":{\n");
        sb.append("  actualWidth:" + this.f33395b0);
        sb.append("\n");
        sb.append("  actualHeight:" + this.f33397c0);
        sb.append("\n");
        ArrayList arrayListM35916s1 = m35916s1();
        int size = arrayListM35916s1.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayListM35916s1.get(i8);
            i8++;
            ((C7741e) obj).mo35706O(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }

    /* JADX INFO: renamed from: O1 */
    public void m35803O1() {
        this.f33451N0.m36546j();
    }

    /* JADX INFO: renamed from: P1 */
    public void m35804P1() {
        this.f33451N0.m36547k();
    }

    /* JADX INFO: renamed from: Q1 */
    public boolean m35805Q1() {
        return this.f33472i1;
    }

    /* JADX INFO: renamed from: R1 */
    public boolean m35806R1() {
        return this.f33454Q0;
    }

    /* JADX INFO: renamed from: S1 */
    public boolean m35807S1() {
        return this.f33471h1;
    }

    /* JADX INFO: renamed from: T1 */
    public long m35808T1(int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f33456S0 = i15;
        this.f33457T0 = i16;
        return this.f33450M0.m36525d(this, i8, i15, i16, i9, i10, i11, i12, i13, i14);
    }

    /* JADX INFO: renamed from: V1 */
    public boolean m35809V1(int i8) {
        return (this.f33469f1 & i8) == i8;
    }

    /* JADX INFO: renamed from: X1 */
    public void m35810X1(C7828b.b bVar) {
        this.f33453P0 = bVar;
        this.f33451N0.m36549n(bVar);
    }

    /* JADX INFO: renamed from: Y1 */
    public void m35811Y1(int i8) {
        this.f33469f1 = i8;
        C7409d.f32082s = m35809V1(512);
    }

    /* JADX INFO: renamed from: Z1 */
    public void m35812Z1(int i8) {
        this.f33452O0 = i8;
    }

    /* JADX INFO: renamed from: a2 */
    public void m35813a2(boolean z8) {
        this.f33454Q0 = z8;
    }

    /* JADX INFO: renamed from: b2 */
    public boolean m35814b2(C7409d c7409d, boolean[] zArr) {
        zArr[2] = false;
        boolean zM35809V1 = m35809V1(64);
        mo35771r1(c7409d, zM35809V1);
        int size = this.f33548L0.size();
        boolean z8 = false;
        for (int i8 = 0; i8 < size; i8++) {
            C7741e c7741e = (C7741e) this.f33548L0.get(i8);
            c7741e.mo35771r1(c7409d, zM35809V1);
            if (c7741e.m35732c0()) {
                z8 = true;
            }
        }
        return z8;
    }

    /* JADX INFO: renamed from: c2 */
    public void m35815c2() {
        this.f33450M0.m36526e(this);
    }

    @Override // p453x.C7741e
    /* JADX INFO: renamed from: q1 */
    public void mo35768q1(boolean z8, boolean z9) {
        super.mo35768q1(z8, z9);
        int size = this.f33548L0.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((C7741e) this.f33548L0.get(i8)).mo35768q1(z8, z9);
        }
    }

    @Override // p453x.AbstractC7749m, p453x.C7741e
    /* JADX INFO: renamed from: t0 */
    public void mo35775t0() {
        this.f33455R0.m34886E();
        this.f33456S0 = 0;
        this.f33458U0 = 0;
        this.f33457T0 = 0;
        this.f33459V0 = 0;
        this.f33470g1 = false;
        super.mo35775t0();
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0214  */
    /* JADX WARN: Code duplicated, block: B:122:0x021d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0226 A[LOOP:5: B:123:0x0224->B:124:0x0226, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:143:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:146:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:149:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:151:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:157:0x0308  */
    /* JADX WARN: Code duplicated, block: B:164:0x0329 A[PHI: r13 r19
      0x0329: PHI (r13v9 ??) = (r13v8 ??), (r13v11 ??), (r13v11 ??), (r13v11 ??) binds: [B:150:0x02e5, B:159:0x030e, B:160:0x0310, B:162:0x0316] A[DONT_GENERATE, DONT_INLINE]
      0x0329: PHI (r19v4 ??) = (r19v3 ??), (r19v6 ??), (r19v6 ??), (r19v6 ??) binds: [B:150:0x02e5, B:159:0x030e, B:160:0x0310, B:162:0x0316] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:166:0x032d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0330  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6, types: [boolean] */
    @Override // p453x.AbstractC7749m
    /* JADX INFO: renamed from: t1 */
    public void mo35816t1() {
        int i8;
        int i9;
        boolean z8;
        int i10;
        int r18;
        char c9;
        boolean M35818x1;
        int i11;
        boolean M35814b2;
        int r19;
        int iMax;
        int r110;
        int r13;
        int iMax2;
        int r111;
        int r14;
        int i12;
        int r112;
        int r15;
        int r16;
        C7741e.b bVar;
        C7741e.b bVar2;
        int r8;
        int r17;
        int r9;
        C7741e.b bVar3;
        int i13 = 0;
        this.f33403f0 = 0;
        this.f33405g0 = 0;
        this.f33471h1 = false;
        this.f33472i1 = false;
        int size = this.f33548L0.size();
        int iMax3 = Math.max(0, m35720W());
        int iMax4 = Math.max(0, m35782x());
        C7741e.b[] bVarArr = this.f33391Z;
        boolean z9 = true;
        C7741e.b bVar4 = bVarArr[1];
        C7741e.b bVar5 = bVarArr[0];
        if (this.f33452O0 == 0 && AbstractC7747k.m35893b(this.f33469f1, 1)) {
            AbstractC7834h.m36561h(this, m35799K1());
            for (int i14 = 0; i14 < size; i14++) {
                C7741e c7741e = (C7741e) this.f33548L0.get(i14);
                if (c7741e.m35757m0() && !(c7741e instanceof C7744h) && !(c7741e instanceof C7737a) && !(c7741e instanceof AbstractC7748l) && !c7741e.m35754l0()) {
                    C7741e.b bVarM35776u = c7741e.m35776u(0);
                    C7741e.b bVarM35776u2 = c7741e.m35776u(1);
                    C7741e.b bVar6 = C7741e.b.MATCH_CONSTRAINT;
                    if (bVarM35776u != bVar6 || c7741e.f33436w == 1 || bVarM35776u2 != bVar6 || c7741e.f33438x == 1) {
                        m35789U1(0, c7741e, this.f33453P0, new C7828b.a(), C7828b.a.f34089k);
                    }
                }
            }
        }
        char c10 = 2;
        if (size <= 2 || !((bVar5 == (bVar3 = C7741e.b.WRAP_CONTENT) || bVar4 == bVar3) && AbstractC7747k.m35893b(this.f33469f1, 1024) && AbstractC7835i.m36565c(this, m35799K1()))) {
            i8 = iMax4;
            i9 = iMax3;
            z8 = false;
        } else {
            if (bVar5 == bVar3) {
                if (iMax3 >= m35720W() || iMax3 <= 0) {
                    iMax3 = m35720W();
                } else {
                    m35755l1(iMax3);
                    this.f33471h1 = true;
                }
            }
            if (bVar4 == bVar3) {
                if (iMax4 >= m35782x() || iMax4 <= 0) {
                    iMax4 = m35782x();
                } else {
                    m35703M0(iMax4);
                    this.f33472i1 = true;
                }
            }
            i8 = iMax4;
            i9 = iMax3;
            z8 = true;
        }
        boolean z10 = m35809V1(64) || m35809V1(128);
        C7409d c7409d = this.f33455R0;
        c7409d.f32097i = false;
        c7409d.f32098j = false;
        if (this.f33469f1 != 0 && z10) {
            c7409d.f32098j = true;
        }
        ArrayList arrayList = this.f33548L0;
        C7741e.b bVarM35679A = m35679A();
        C7741e.b bVar7 = C7741e.b.WRAP_CONTENT;
        boolean z11 = bVarM35679A == bVar7 || m35714T() == bVar7;
        m35790W1();
        for (int i15 = 0; i15 < size; i15++) {
            C7741e c7741e2 = (C7741e) this.f33548L0.get(i15);
            if (c7741e2 instanceof AbstractC7749m) {
                ((AbstractC7749m) c7741e2).mo35816t1();
            }
        }
        boolean zM35809V1 = m35809V1(64);
        int r113 = z8 ? 1 : 0;
        int i16 = 0;
        int r114 = 1;
        while (r114 != 0) {
            int i17 = i16 + 1;
            try {
                this.f33455R0.m34886E();
                m35790W1();
                m35756m(this.f33455R0);
                int i18 = i13;
                while (i18 < size) {
                    i10 = i13;
                    try {
                        c9 = c10;
                        try {
                            ((C7741e) this.f33548L0.get(i18)).m35756m(this.f33455R0);
                            i18++;
                            i13 = i10;
                            c10 = c9;
                        } catch (Exception e9) {
                            e = e9;
                            r18 = z9 ? 1 : 0;
                            M35818x1 = r114 != 0;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                            if (M35818x1) {
                                M35814b2 = m35814b2(this.f33455R0, AbstractC7747k.f33534a);
                            } else {
                                mo35771r1(this.f33455R0, zM35809V1);
                                for (i11 = i10; i11 < size; i11++) {
                                    ((C7741e) this.f33548L0.get(i11)).mo35771r1(this.f33455R0, zM35809V1);
                                }
                                M35814b2 = i10 != 0;
                            }
                            if (z11) {
                                r19 = M35814b2 == true ? 1 : 0;
                            } else {
                                r19 = M35814b2 == true ? 1 : 0;
                            }
                            iMax = Math.max(this.f33417m0, m35720W());
                            r13 = r113;
                            r110 = r19;
                            if (iMax > m35720W()) {
                                m35755l1(iMax);
                                this.f33391Z[i10] = C7741e.b.FIXED;
                                int r115 = r18;
                                r110 = r115 != 0 ? 1 : 0;
                                r13 = r115;
                            }
                            iMax2 = Math.max(this.f33419n0, m35782x());
                            r14 = r13;
                            r111 = r110;
                            if (iMax2 > m35782x()) {
                                m35703M0(iMax2);
                                this.f33391Z[r18] = C7741e.b.FIXED;
                                r17 = r18;
                                r111 = r17 != 0 ? 1 : 0;
                            }
                            if (r14 == 0) {
                                bVar = this.f33391Z[i10];
                                bVar2 = C7741e.b.WRAP_CONTENT;
                                if (bVar == bVar2) {
                                    r14 = r17;
                                    r8 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                } else {
                                    r14 = r17;
                                    r8 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                }
                                if (this.f33391Z[r8] == bVar2) {
                                    r14 = r17;
                                    i12 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                } else {
                                    r14 = r17;
                                    i12 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                }
                            } else {
                                r14 = r17;
                                i12 = 8;
                                r15 = r14;
                                r112 = r111;
                            }
                            if (i17 > i12) {
                                r16 = i10;
                            } else {
                                r16 = r112;
                            }
                            i16 = i17;
                            i13 = i10;
                            c10 = c9;
                            z9 = true;
                            r113 = r15;
                            r114 = r16;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        c9 = c10;
                    }
                }
                i10 = i13;
                c9 = c10;
                M35818x1 = m35818x1(this.f33455R0);
                WeakReference weakReference = this.f33474k1;
                if (weakReference == null || weakReference.get() == null) {
                    r18 = z9 ? 1 : 0;
                } else {
                    boolean z12 = z9;
                    try {
                        m35787C1((C7740d) this.f33474k1.get(), this.f33455R0.m34900q(this.f33381P));
                        this.f33474k1 = null;
                        r18 = z12 ? 1 : 0;
                    } catch (Exception e11) {
                        e = e11;
                        M35818x1 = M35818x1;
                        r18 = z12 ? 1 : 0;
                        e.printStackTrace();
                        System.out.println("EXCEPTION : " + e);
                    }
                }
                WeakReference weakReference2 = this.f33476m1;
                if (weakReference2 != null && weakReference2.get() != null) {
                    m35786B1((C7740d) this.f33476m1.get(), this.f33455R0.m34900q(this.f33383R));
                    this.f33476m1 = null;
                }
                WeakReference weakReference3 = this.f33475l1;
                if (weakReference3 != null && weakReference3.get() != null) {
                    m35787C1((C7740d) this.f33475l1.get(), this.f33455R0.m34900q(this.f33380O));
                    this.f33475l1 = null;
                }
                WeakReference weakReference4 = this.f33477n1;
                if (weakReference4 != null && weakReference4.get() != null) {
                    m35786B1((C7740d) this.f33477n1.get(), this.f33455R0.m34900q(this.f33382Q));
                    this.f33477n1 = null;
                }
                if (M35818x1) {
                    this.f33455R0.m34884A();
                }
            } catch (Exception e12) {
                e = e12;
                i10 = i13;
                r18 = z9 ? 1 : 0;
                c9 = c10;
                M35818x1 = r114 != 0;
            }
            if (M35818x1) {
                M35814b2 = m35814b2(this.f33455R0, AbstractC7747k.f33534a);
            } else {
                mo35771r1(this.f33455R0, zM35809V1);
                while (i11 < size) {
                    ((C7741e) this.f33548L0.get(i11)).mo35771r1(this.f33455R0, zM35809V1);
                }
                M35814b2 = i10 != 0;
            }
            if (z11 || i17 >= 8 || !AbstractC7747k.f33534a[c9]) {
                r19 = M35814b2 == true ? 1 : 0;
            } else {
                int i19 = i10;
                int iMax5 = i19;
                int iMax6 = iMax5;
                while (i19 < size) {
                    r9 = M35814b2 ? 1 : 0;
                    C7741e c7741e3 = (C7741e) this.f33548L0.get(i19);
                    iMax5 = Math.max(iMax5, c7741e3.f33403f0 + c7741e3.m35720W());
                    iMax6 = Math.max(iMax6, c7741e3.f33405g0 + c7741e3.m35782x());
                    i19++;
                    r9 = r9 != 0 ? 1 : 0;
                }
                r9 = M35814b2 ? 1 : 0;
                int r116 = r9;
                int iMax7 = Math.max(this.f33417m0, iMax5);
                int iMax8 = Math.max(this.f33419n0, iMax6);
                C7741e.b bVar8 = C7741e.b.WRAP_CONTENT;
                r113 = r113;
                r19 = r116;
                if (bVar5 == bVar8 && m35720W() < iMax7) {
                    r113 = r113;
                    r19 = r116;
                    m35755l1(iMax7);
                    this.f33391Z[i10] = bVar8;
                    int r117 = r18;
                    r19 = r117 != 0 ? 1 : 0;
                    r113 = r117;
                }
                if (bVar4 == bVar8 && m35782x() < iMax8) {
                    m35703M0(iMax8);
                    this.f33391Z[r18] = bVar8;
                    r113 = r18;
                    r19 = r113 != 0 ? 1 : 0;
                }
            }
            iMax = Math.max(this.f33417m0, m35720W());
            r13 = r113;
            r110 = r19;
            if (iMax > m35720W()) {
                m35755l1(iMax);
                this.f33391Z[i10] = C7741e.b.FIXED;
                int r118 = r18;
                r110 = r118 != 0 ? 1 : 0;
                r13 = r118;
            }
            iMax2 = Math.max(this.f33419n0, m35782x());
            r14 = r13;
            r111 = r110;
            if (iMax2 > m35782x()) {
                m35703M0(iMax2);
                this.f33391Z[r18] = C7741e.b.FIXED;
                r17 = r18;
                r111 = r17 != 0 ? 1 : 0;
            }
            if (r14 == 0) {
                bVar = this.f33391Z[i10];
                bVar2 = C7741e.b.WRAP_CONTENT;
                if (bVar == bVar2 || i9 <= 0 || m35720W() <= i9) {
                    r14 = r17;
                    r8 = r18;
                    r14 = r14;
                    r111 = r111;
                } else {
                    int r10 = r18;
                    this.f33471h1 = r10 != 0;
                    this.f33391Z[i10] = C7741e.b.FIXED;
                    m35755l1(i9);
                    boolean z13 = r10 != 0;
                    r111 = z13 ? 1 : 0;
                    r8 = r10;
                    r14 = z13 ? 1 : 0;
                }
                if (this.f33391Z[r8] == bVar2 || i8 <= 0 || m35782x() <= i8) {
                    r14 = r17;
                    i12 = 8;
                    r15 = r14;
                    r112 = r111;
                } else {
                    this.f33472i1 = r8 != 0;
                    this.f33391Z[r8] = C7741e.b.FIXED;
                    m35703M0(i8);
                    i12 = 8;
                    r15 = 1;
                    r112 = 1;
                }
            } else {
                r14 = r17;
                i12 = 8;
                r15 = r14;
                r112 = r111;
            }
            if (i17 > i12) {
                r16 = i10;
            } else {
                r16 = r112;
            }
            i16 = i17;
            i13 = i10;
            c10 = c9;
            z9 = true;
            r113 = r15;
            r114 = r16;
        }
        int i20 = i13;
        this.f33548L0 = arrayList;
        if (r113 != 0) {
            C7741e.b[] bVarArr2 = this.f33391Z;
            bVarArr2[i20] = bVar5;
            bVarArr2[1] = bVar4;
        }
        mo35781w0(this.f33455R0.m34904w());
    }

    /* JADX INFO: renamed from: w1 */
    void m35817w1(C7741e c7741e, int i8) {
        if (i8 == 0) {
            m35791y1(c7741e);
        } else if (i8 == 1) {
            m35788D1(c7741e);
        }
    }

    /* JADX INFO: renamed from: x1 */
    public boolean m35818x1(C7409d c7409d) {
        C7742f c7742f;
        C7409d c7409d2;
        boolean zM35809V1 = m35809V1(64);
        mo35633g(c7409d, zM35809V1);
        int size = this.f33548L0.size();
        boolean z8 = false;
        for (int i8 = 0; i8 < size; i8++) {
            C7741e c7741e = (C7741e) this.f33548L0.get(i8);
            c7741e.m35715T0(0, false);
            c7741e.m35715T0(1, false);
            if (c7741e instanceof C7737a) {
                z8 = true;
            }
        }
        if (z8) {
            for (int i9 = 0; i9 < size; i9++) {
                C7741e c7741e2 = (C7741e) this.f33548L0.get(i9);
                if (c7741e2 instanceof C7737a) {
                    ((C7737a) c7741e2).m35642z1();
                }
            }
        }
        this.f33478o1.clear();
        for (int i10 = 0; i10 < size; i10++) {
            C7741e c7741e3 = (C7741e) this.f33548L0.get(i10);
            if (c7741e3.m35739f()) {
                if (c7741e3 instanceof AbstractC7748l) {
                    this.f33478o1.add(c7741e3);
                } else {
                    c7741e3.mo35633g(c7409d, zM35809V1);
                }
            }
        }
        while (this.f33478o1.size() > 0) {
            int size2 = this.f33478o1.size();
            Iterator it = this.f33478o1.iterator();
            while (it.hasNext()) {
                AbstractC7748l abstractC7748l = (AbstractC7748l) ((C7741e) it.next());
                if (abstractC7748l.m35911w1(this.f33478o1)) {
                    abstractC7748l.mo35633g(c7409d, zM35809V1);
                    this.f33478o1.remove(abstractC7748l);
                    break;
                }
            }
            if (size2 == this.f33478o1.size()) {
                Iterator it2 = this.f33478o1.iterator();
                while (it2.hasNext()) {
                    ((C7741e) it2.next()).mo35633g(c7409d, zM35809V1);
                }
                this.f33478o1.clear();
            }
        }
        if (C7409d.f32082s) {
            HashSet<C7741e> hashSet = new HashSet();
            for (int i11 = 0; i11 < size; i11++) {
                C7741e c7741e4 = (C7741e) this.f33548L0.get(i11);
                if (!c7741e4.m35739f()) {
                    hashSet.add(c7741e4);
                }
            }
            c7742f = this;
            c7409d2 = c7409d;
            c7742f.m35736e(this, c7409d2, hashSet, m35679A() == C7741e.b.WRAP_CONTENT ? 0 : 1, false);
            for (C7741e c7741e5 : hashSet) {
                AbstractC7747k.m35892a(this, c7409d2, c7741e5);
                c7741e5.mo35633g(c7409d2, zM35809V1);
            }
        } else {
            c7742f = this;
            c7409d2 = c7409d;
            for (int i12 = 0; i12 < size; i12++) {
                C7741e c7741e6 = (C7741e) c7742f.f33548L0.get(i12);
                if (c7741e6 instanceof C7742f) {
                    C7741e.b[] bVarArr = c7741e6.f33391Z;
                    C7741e.b bVar = bVarArr[0];
                    C7741e.b bVar2 = bVarArr[1];
                    C7741e.b bVar3 = C7741e.b.WRAP_CONTENT;
                    if (bVar == bVar3) {
                        c7741e6.m35709Q0(C7741e.b.FIXED);
                    }
                    if (bVar2 == bVar3) {
                        c7741e6.m35744h1(C7741e.b.FIXED);
                    }
                    c7741e6.mo35633g(c7409d2, zM35809V1);
                    if (bVar == bVar3) {
                        c7741e6.m35709Q0(bVar);
                    }
                    if (bVar2 == bVar3) {
                        c7741e6.m35744h1(bVar2);
                    }
                } else {
                    AbstractC7747k.m35892a(this, c7409d2, c7741e6);
                    if (!c7741e6.m35739f()) {
                        c7741e6.mo35633g(c7409d2, zM35809V1);
                    }
                }
            }
        }
        if (c7742f.f33460W0 > 0) {
            AbstractC7738b.m35644b(this, c7409d2, null, 0);
        }
        if (c7742f.f33461X0 > 0) {
            AbstractC7738b.m35644b(this, c7409d2, null, 1);
        }
        return true;
    }

    /* JADX INFO: renamed from: z1 */
    public void m35819z1(C7740d c7740d) {
        WeakReference weakReference = this.f33477n1;
        if (weakReference == null || weakReference.get() == null || c7740d.m35652e() > ((C7740d) this.f33477n1.get()).m35652e()) {
            this.f33477n1 = new WeakReference(c7740d);
        }
    }
}
