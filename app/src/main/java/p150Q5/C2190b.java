package p150Q5;

import java.util.List;
import java.util.Map;
import p141P5.C1976c;
import p141P5.C1981h;
import p141P5.C1986m;
import p141P5.C1990q;
import p141P5.C1992s;
import p141P5.EnumC1974a;
import p141P5.EnumC1978e;
import p141P5.EnumC1991r;
import p141P5.InterfaceC1988o;
import p141P5.InterfaceC1993t;
import p159R5.C2266a;
import p168S5.C2338a;
import p204W5.C2701e;

/* JADX INFO: renamed from: Q5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2190b implements InterfaceC1988o {
    @Override // p141P5.InterfaceC1988o
    /* JADX INFO: renamed from: a */
    public C1990q mo9431a(C1976c c1976c) {
        return mo9432b(c1976c, null);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076 A[LOOP:0: B:38:0x0074->B:39:0x0076, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x009b  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a6  */
    @Override // p141P5.InterfaceC1988o
    /* JADX INFO: renamed from: b */
    public C1990q mo9432b(C1976c c1976c, Map map) throws C1986m, C1981h {
        C1992s[] c1992sArrM12743b;
        int iM10328c;
        C1986m c1986m;
        C1992s[] c1992sArrM12743b2;
        int iM10328c2;
        C1981h c1981h;
        C1992s[] c1992sArr;
        C1990q c1990q;
        List listM12724a;
        String strM12725b;
        InterfaceC1993t interfaceC1993t;
        C2338a c2338a = new C2338a(c1976c.m9411a());
        C2701e c2701eM10675c = null;
        try {
            C2189a c2189aM10892a = c2338a.m10892a(false);
            c1992sArrM12743b = c2189aM10892a.m12743b();
            try {
                iM10328c = c2189aM10892a.m10328c();
                try {
                    iM10328c2 = iM10328c;
                    c1981h = null;
                    c2701eM10675c = new C2266a().m10675c(c2189aM10892a);
                    c1992sArrM12743b2 = c1992sArrM12743b;
                    c1986m = null;
                } catch (C1981h e9) {
                    e = e9;
                    iM10328c2 = iM10328c;
                    c1981h = e;
                    c1992sArrM12743b2 = c1992sArrM12743b;
                    c1986m = null;
                } catch (C1986m e10) {
                    e = e10;
                    C1992s[] c1992sArr2 = c1992sArrM12743b;
                    c1986m = e;
                    c1992sArrM12743b2 = c1992sArr2;
                    iM10328c2 = iM10328c;
                    c1981h = null;
                }
            } catch (C1981h e11) {
                e = e11;
                iM10328c = 0;
                iM10328c2 = iM10328c;
                c1981h = e;
                c1992sArrM12743b2 = c1992sArrM12743b;
                c1986m = null;
                if (c2701eM10675c == null) {
                    try {
                        C2189a c2189aM10892a2 = c2338a.m10892a(true);
                        c1992sArrM12743b2 = c2189aM10892a2.m12743b();
                        iM10328c2 = c2189aM10892a2.m10328c();
                        c2701eM10675c = new C2266a().m10675c(c2189aM10892a2);
                    } catch (C1981h | C1986m e12) {
                        if (c1986m != null) {
                            throw c1986m;
                        }
                        if (c1981h != null) {
                            throw c1981h;
                        }
                        throw e12;
                    }
                }
                c1992sArr = c1992sArrM12743b2;
                int i8 = iM10328c2;
                if (map != null) {
                    for (C1992s c1992s : c1992sArr) {
                        interfaceC1993t.mo9452a(c1992s);
                    }
                }
                c1990q = new C1990q(c2701eM10675c.m12734k(), c2701eM10675c.m12730g(), c2701eM10675c.m12728e(), c1992sArr, EnumC1974a.AZTEC, System.currentTimeMillis());
                listM12724a = c2701eM10675c.m12724a();
                if (listM12724a != null) {
                    c1990q.m9445h(EnumC1991r.BYTE_SEGMENTS, listM12724a);
                }
                strM12725b = c2701eM10675c.m12725b();
                if (strM12725b != null) {
                    c1990q.m9445h(EnumC1991r.ERROR_CORRECTION_LEVEL, strM12725b);
                }
                c1990q.m9445h(EnumC1991r.ERRORS_CORRECTED, Integer.valueOf(i8 + c2701eM10675c.m12727d().intValue()));
                c1990q.m9445h(EnumC1991r.SYMBOLOGY_IDENTIFIER, "]z" + c2701eM10675c.m12733j());
                return c1990q;
            } catch (C1986m e13) {
                e = e13;
                iM10328c = 0;
                C1992s[] c1992sArr3 = c1992sArrM12743b;
                c1986m = e;
                c1992sArrM12743b2 = c1992sArr3;
                iM10328c2 = iM10328c;
                c1981h = null;
                if (c2701eM10675c == null) {
                    C2189a c2189aM10892a3 = c2338a.m10892a(true);
                    c1992sArrM12743b2 = c2189aM10892a3.m12743b();
                    iM10328c2 = c2189aM10892a3.m10328c();
                    c2701eM10675c = new C2266a().m10675c(c2189aM10892a3);
                }
                c1992sArr = c1992sArrM12743b2;
                int i9 = iM10328c2;
                if (map != null) {
                    while (i < r1) {
                        interfaceC1993t.mo9452a(c1992s);
                    }
                }
                c1990q = new C1990q(c2701eM10675c.m12734k(), c2701eM10675c.m12730g(), c2701eM10675c.m12728e(), c1992sArr, EnumC1974a.AZTEC, System.currentTimeMillis());
                listM12724a = c2701eM10675c.m12724a();
                if (listM12724a != null) {
                    c1990q.m9445h(EnumC1991r.BYTE_SEGMENTS, listM12724a);
                }
                strM12725b = c2701eM10675c.m12725b();
                if (strM12725b != null) {
                    c1990q.m9445h(EnumC1991r.ERROR_CORRECTION_LEVEL, strM12725b);
                }
                c1990q.m9445h(EnumC1991r.ERRORS_CORRECTED, Integer.valueOf(i9 + c2701eM10675c.m12727d().intValue()));
                c1990q.m9445h(EnumC1991r.SYMBOLOGY_IDENTIFIER, "]z" + c2701eM10675c.m12733j());
                return c1990q;
            }
        } catch (C1981h e14) {
            e = e14;
            c1992sArrM12743b = null;
        } catch (C1986m e15) {
            e = e15;
            c1992sArrM12743b = null;
        }
        if (c2701eM10675c == null) {
            C2189a c2189aM10892a4 = c2338a.m10892a(true);
            c1992sArrM12743b2 = c2189aM10892a4.m12743b();
            iM10328c2 = c2189aM10892a4.m10328c();
            c2701eM10675c = new C2266a().m10675c(c2189aM10892a4);
        }
        c1992sArr = c1992sArrM12743b2;
        int i10 = iM10328c2;
        if (map != null && (interfaceC1993t = (InterfaceC1993t) map.get(EnumC1978e.NEED_RESULT_POINT_CALLBACK)) != null) {
            while (i < r1) {
                interfaceC1993t.mo9452a(c1992s);
            }
        }
        c1990q = new C1990q(c2701eM10675c.m12734k(), c2701eM10675c.m12730g(), c2701eM10675c.m12728e(), c1992sArr, EnumC1974a.AZTEC, System.currentTimeMillis());
        listM12724a = c2701eM10675c.m12724a();
        if (listM12724a != null) {
            c1990q.m9445h(EnumC1991r.BYTE_SEGMENTS, listM12724a);
        }
        strM12725b = c2701eM10675c.m12725b();
        if (strM12725b != null) {
            c1990q.m9445h(EnumC1991r.ERROR_CORRECTION_LEVEL, strM12725b);
        }
        c1990q.m9445h(EnumC1991r.ERRORS_CORRECTED, Integer.valueOf(i10 + c2701eM10675c.m12727d().intValue()));
        c1990q.m9445h(EnumC1991r.SYMBOLOGY_IDENTIFIER, "]z" + c2701eM10675c.m12733j());
        return c1990q;
    }

    @Override // p141P5.InterfaceC1988o
    public void reset() {
    }
}
