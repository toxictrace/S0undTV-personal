package p462y;

import java.util.ArrayList;
import p426u.C7409d;
import p453x.AbstractC7747k;
import p453x.AbstractC7748l;
import p453x.C7737a;
import p453x.C7740d;
import p453x.C7741e;
import p453x.C7742f;
import p453x.C7744h;
import p453x.InterfaceC7745i;

/* JADX INFO: renamed from: y.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7828b {

    /* JADX INFO: renamed from: a */
    private final ArrayList f34086a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private a f34087b = new a();

    /* JADX INFO: renamed from: c */
    private C7742f f34088c;

    /* JADX INFO: renamed from: y.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: k */
        public static int f34089k = 0;

        /* JADX INFO: renamed from: l */
        public static int f34090l = 1;

        /* JADX INFO: renamed from: m */
        public static int f34091m = 2;

        /* JADX INFO: renamed from: a */
        public C7741e.b f34092a;

        /* JADX INFO: renamed from: b */
        public C7741e.b f34093b;

        /* JADX INFO: renamed from: c */
        public int f34094c;

        /* JADX INFO: renamed from: d */
        public int f34095d;

        /* JADX INFO: renamed from: e */
        public int f34096e;

        /* JADX INFO: renamed from: f */
        public int f34097f;

        /* JADX INFO: renamed from: g */
        public int f34098g;

        /* JADX INFO: renamed from: h */
        public boolean f34099h;

        /* JADX INFO: renamed from: i */
        public boolean f34100i;

        /* JADX INFO: renamed from: j */
        public int f34101j;
    }

    /* JADX INFO: renamed from: y.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo15655a();

        /* JADX INFO: renamed from: b */
        void mo15656b(C7741e c7741e, a aVar);
    }

    public C7828b(C7742f c7742f) {
        this.f34088c = c7742f;
    }

    /* JADX INFO: renamed from: a */
    private boolean m36522a(b bVar, C7741e c7741e, int i8) {
        this.f34087b.f34092a = c7741e.m35679A();
        this.f34087b.f34093b = c7741e.m35714T();
        this.f34087b.f34094c = c7741e.m35720W();
        this.f34087b.f34095d = c7741e.m35782x();
        a aVar = this.f34087b;
        aVar.f34100i = false;
        aVar.f34101j = i8;
        C7741e.b bVar2 = aVar.f34092a;
        C7741e.b bVar3 = C7741e.b.MATCH_CONSTRAINT;
        boolean z8 = bVar2 == bVar3;
        boolean z9 = aVar.f34093b == bVar3;
        boolean z10 = z8 && c7741e.f33399d0 > 0.0f;
        boolean z11 = z9 && c7741e.f33399d0 > 0.0f;
        if (z10 && c7741e.f33440y[0] == 4) {
            aVar.f34092a = C7741e.b.FIXED;
        }
        if (z11 && c7741e.f33440y[1] == 4) {
            aVar.f34093b = C7741e.b.FIXED;
        }
        bVar.mo15656b(c7741e, aVar);
        c7741e.m35755l1(this.f34087b.f34096e);
        c7741e.m35703M0(this.f34087b.f34097f);
        c7741e.m35701L0(this.f34087b.f34099h);
        c7741e.m35681B0(this.f34087b.f34098g);
        a aVar2 = this.f34087b;
        aVar2.f34101j = a.f34089k;
        return aVar2.f34100i;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0097 A[PHI: r10
      0x0097: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0061, B:34:0x0067, B:36:0x006b, B:54:0x0094, B:52:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: b */
    private void m36523b(C7742f c7742f) {
        boolean z8;
        C7838l c7838l;
        C7840n c7840n;
        int size = c7742f.f33548L0.size();
        boolean zM35809V1 = c7742f.m35809V1(64);
        b bVarM35799K1 = c7742f.m35799K1();
        for (int i8 = 0; i8 < size; i8++) {
            C7741e c7741e = (C7741e) c7742f.f33548L0.get(i8);
            if (!(c7741e instanceof C7744h) && !(c7741e instanceof C7737a) && !c7741e.m35754l0() && (!zM35809V1 || (c7838l = c7741e.f33400e) == null || (c7840n = c7741e.f33402f) == null || !c7838l.f34169e.f34122j || !c7840n.f34169e.f34122j)) {
                C7741e.b bVarM35776u = c7741e.m35776u(0);
                C7741e.b bVarM35776u2 = c7741e.m35776u(1);
                C7741e.b bVar = C7741e.b.MATCH_CONSTRAINT;
                boolean z9 = bVarM35776u == bVar && c7741e.f33436w != 1 && bVarM35776u2 == bVar && c7741e.f33438x != 1;
                if (!z9 && c7742f.m35809V1(1) && !(c7741e instanceof AbstractC7748l)) {
                    if (bVarM35776u == bVar && c7741e.f33436w == 0 && bVarM35776u2 != bVar && !c7741e.m35745i0()) {
                        z9 = true;
                    }
                    if (bVarM35776u2 == bVar && c7741e.f33438x == 0 && bVarM35776u != bVar && !c7741e.m35745i0()) {
                        z9 = true;
                    }
                    z8 = (!(bVarM35776u == bVar || bVarM35776u2 == bVar) || c7741e.f33399d0 <= 0.0f) ? z9 : true;
                }
                if (!z8) {
                    m36522a(bVarM35799K1, c7741e, a.f34089k);
                }
            }
        }
        bVarM35799K1.mo15655a();
    }

    /* JADX INFO: renamed from: c */
    private void m36524c(C7742f c7742f, String str, int i8, int i9, int i10) {
        c7742f.getClass();
        int iM35694I = c7742f.m35694I();
        int iM35692H = c7742f.m35692H();
        c7742f.m35731b1(0);
        c7742f.m35729a1(0);
        c7742f.m35755l1(i9);
        c7742f.m35703M0(i10);
        c7742f.m35731b1(iM35694I);
        c7742f.m35729a1(iM35692H);
        this.f34088c.m35812Z1(i8);
        this.f34088c.mo35816t1();
    }

    /* JADX INFO: renamed from: d */
    public long m36525d(C7742f c7742f, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        boolean zM35797I1;
        int i17;
        int i18;
        int i19;
        boolean z8;
        int i20;
        boolean z9;
        C7828b c7828b = this;
        b bVarM35799K1 = c7742f.m35799K1();
        int size = c7742f.f33548L0.size();
        int iM35720W = c7742f.m35720W();
        int iM35782x = c7742f.m35782x();
        boolean zM35893b = AbstractC7747k.m35893b(i8, 128);
        boolean z10 = zM35893b || AbstractC7747k.m35893b(i8, 64);
        if (z10) {
            for (int i21 = 0; i21 < size; i21++) {
                C7741e c7741e = (C7741e) c7742f.f33548L0.get(i21);
                C7741e.b bVarM35679A = c7741e.m35679A();
                C7741e.b bVar = C7741e.b.MATCH_CONSTRAINT;
                boolean z11 = (bVarM35679A == bVar) && (c7741e.m35714T() == bVar) && c7741e.m35778v() > 0.0f;
                if ((c7741e.m35745i0() && z11) || ((c7741e.m35751k0() && z11) || (c7741e instanceof AbstractC7748l) || c7741e.m35745i0() || c7741e.m35751k0())) {
                    z10 = false;
                    break;
                }
            }
        }
        if (z10) {
            boolean z12 = C7409d.f32082s;
        }
        boolean z13 = z10 & ((i11 == 1073741824 && i13 == 1073741824) || zM35893b);
        int i22 = 2;
        if (z13) {
            int iMin = Math.min(c7742f.m35690G(), i12);
            int iMin2 = Math.min(c7742f.m35688F(), i14);
            if (i11 == 1073741824 && c7742f.m35720W() != iMin) {
                c7742f.m35755l1(iMin);
                c7742f.m35803O1();
            }
            if (i13 == 1073741824 && c7742f.m35782x() != iMin2) {
                c7742f.m35703M0(iMin2);
                c7742f.m35803O1();
            }
            if (i11 == 1073741824 && i13 == 1073741824) {
                zM35797I1 = c7742f.m35795G1(zM35893b);
                i17 = 2;
            } else {
                boolean zM35796H1 = c7742f.m35796H1(zM35893b);
                if (i11 == 1073741824) {
                    zM35796H1 &= c7742f.m35797I1(zM35893b, 0);
                    i17 = 1;
                } else {
                    i17 = 0;
                }
                if (i13 == 1073741824) {
                    zM35797I1 = c7742f.m35797I1(zM35893b, 1) & zM35796H1;
                    i17++;
                } else {
                    zM35797I1 = zM35796H1;
                }
            }
            if (zM35797I1) {
                c7742f.mo35768q1(i11 == 1073741824, i13 == 1073741824);
            }
        } else {
            zM35797I1 = false;
            i17 = 0;
        }
        if (zM35797I1 && i17 == 2) {
            return 0L;
        }
        int iM35800L1 = c7742f.m35800L1();
        if (size > 0) {
            m36523b(c7742f);
        }
        m36526e(c7742f);
        int size2 = c7828b.f34086a.size();
        if (size > 0) {
            c7828b.m36524c(c7742f, "First pass", 0, iM35720W, iM35782x);
            i18 = iM35720W;
            i19 = iM35782x;
        } else {
            i18 = iM35720W;
            i19 = iM35782x;
        }
        if (size2 > 0) {
            C7741e.b bVarM35679A2 = c7742f.m35679A();
            C7741e.b bVar2 = C7741e.b.WRAP_CONTENT;
            boolean z14 = bVarM35679A2 == bVar2;
            boolean z15 = c7742f.m35714T() == bVar2;
            int iMax = Math.max(c7742f.m35720W(), c7828b.f34088c.m35694I());
            int iMax2 = Math.max(c7742f.m35782x(), c7828b.f34088c.m35692H());
            int i23 = 0;
            boolean zM35899G1 = false;
            while (i23 < size2) {
                C7741e c7741e2 = (C7741e) c7828b.f34086a.get(i23);
                if (c7741e2 instanceof AbstractC7748l) {
                    int iM35720W2 = c7741e2.m35720W();
                    int iM35782x2 = c7741e2.m35782x();
                    boolean zM36522a = c7828b.m36522a(bVarM35799K1, c7741e2, a.f34090l) | zM35899G1;
                    int iM35720W3 = c7741e2.m35720W();
                    int iM35782x3 = c7741e2.m35782x();
                    if (iM35720W3 != iM35720W2) {
                        c7741e2.m35755l1(iM35720W3);
                        if (z14 && c7741e2.m35702M() > iMax) {
                            iMax = Math.max(iMax, c7741e2.m35702M() + c7741e2.mo35761o(C7740d.a.RIGHT).m35653f());
                        }
                        z9 = true;
                    } else {
                        z9 = zM36522a;
                    }
                    if (iM35782x3 != iM35782x2) {
                        c7741e2.m35703M0(iM35782x3);
                        if (z15 && c7741e2.m35769r() > iMax2) {
                            iMax2 = Math.max(iMax2, c7741e2.m35769r() + c7741e2.mo35761o(C7740d.a.BOTTOM).m35653f());
                        }
                        z9 = true;
                    }
                    zM35899G1 = z9 | ((AbstractC7748l) c7741e2).m35899G1();
                }
                i23++;
                i18 = i18;
                i22 = 2;
            }
            int i24 = i18;
            int i25 = i22;
            int i26 = 0;
            while (i26 < i25) {
                int i27 = 0;
                while (i27 < size2) {
                    C7741e c7741e3 = (C7741e) c7828b.f34086a.get(i27);
                    if (((c7741e3 instanceof InterfaceC7745i) && !(c7741e3 instanceof AbstractC7748l)) || (c7741e3 instanceof C7744h) || c7741e3.m35718V() == 8 || ((z13 && c7741e3.f33400e.f34169e.f34122j && c7741e3.f33402f.f34169e.f34122j) || (c7741e3 instanceof AbstractC7748l))) {
                        z8 = z13;
                        i20 = size2;
                    } else {
                        int iM35720W4 = c7741e3.m35720W();
                        int iM35782x4 = c7741e3.m35782x();
                        z8 = z13;
                        int iM35763p = c7741e3.m35763p();
                        int i28 = a.f34090l;
                        i20 = size2;
                        if (i26 == 1) {
                            i28 = a.f34091m;
                        }
                        boolean zM36522a2 = c7828b.m36522a(bVarM35799K1, c7741e3, i28) | zM35899G1;
                        int iM35720W5 = c7741e3.m35720W();
                        int iM35782x5 = c7741e3.m35782x();
                        if (iM35720W5 != iM35720W4) {
                            c7741e3.m35755l1(iM35720W5);
                            if (z14 && c7741e3.m35702M() > iMax) {
                                iMax = Math.max(iMax, c7741e3.m35702M() + c7741e3.mo35761o(C7740d.a.RIGHT).m35653f());
                            }
                            zM36522a2 = true;
                        }
                        if (iM35782x5 != iM35782x4) {
                            c7741e3.m35703M0(iM35782x5);
                            if (z15 && c7741e3.m35769r() > iMax2) {
                                iMax2 = Math.max(iMax2, c7741e3.m35769r() + c7741e3.mo35761o(C7740d.a.BOTTOM).m35653f());
                            }
                            zM36522a2 = true;
                        }
                        zM35899G1 = (!c7741e3.m35726Z() || iM35763p == c7741e3.m35763p()) ? zM36522a2 : true;
                    }
                    i27++;
                    c7828b = this;
                    size2 = i20;
                    z13 = z8;
                }
                boolean z16 = z13;
                int i29 = size2;
                if (!zM35899G1) {
                    break;
                }
                i26++;
                m36524c(c7742f, "intermediate pass", i26, i24, i19);
                c7828b = this;
                size2 = i29;
                z13 = z16;
                i25 = 2;
                zM35899G1 = false;
            }
        }
        c7742f.m35811Y1(iM35800L1);
        return 0L;
    }

    /* JADX INFO: renamed from: e */
    public void m36526e(C7742f c7742f) {
        this.f34086a.clear();
        int size = c7742f.f33548L0.size();
        for (int i8 = 0; i8 < size; i8++) {
            C7741e c7741e = (C7741e) c7742f.f33548L0.get(i8);
            C7741e.b bVarM35679A = c7741e.m35679A();
            C7741e.b bVar = C7741e.b.MATCH_CONSTRAINT;
            if (bVarM35679A == bVar || c7741e.m35714T() == bVar) {
                this.f34086a.add(c7741e);
            }
        }
        c7742f.m35803O1();
    }
}
