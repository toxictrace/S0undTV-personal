package p294f6;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;
import p141P5.AbstractC1989p;
import p141P5.C1976c;
import p141P5.C1986m;
import p141P5.C1990q;
import p141P5.C1992s;
import p141P5.EnumC1978e;
import p141P5.EnumC1991r;
import p141P5.InterfaceC1988o;
import p204W5.C2697a;

/* JADX INFO: renamed from: f6.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6103r implements InterfaceC1988o {
    /* JADX INFO: renamed from: d */
    private C1990q m30688d(C1976c c1976c, Map map) throws C1986m {
        Map map2;
        int i8;
        Map map3 = map;
        int iM9414d = c1976c.m9414d();
        int iM9413c = c1976c.m9413c();
        C2697a c2697a = new C2697a(iM9414d);
        int i9 = 1;
        boolean z8 = map3 != null && map3.containsKey(EnumC1978e.TRY_HARDER);
        int iMax = Math.max(1, iM9413c >> (z8 ? 8 : 5));
        int i10 = z8 ? iM9413c : 15;
        int i11 = iM9413c / 2;
        int i12 = 0;
        while (i12 < i10) {
            int i13 = i12 + 1;
            int i14 = i13 / 2;
            if ((i12 & 1) != 0) {
                i14 = -i14;
            }
            int i15 = (i14 * iMax) + i11;
            if (i15 < 0 || i15 >= iM9413c) {
                break;
            }
            try {
                c2697a = c1976c.m9412b(i15, c2697a);
                int i16 = 0;
                while (i16 < 2) {
                    if (i16 == i9) {
                        c2697a.m12690t();
                        if (map3 != null) {
                            EnumC1978e enumC1978e = EnumC1978e.NEED_RESULT_POINT_CALLBACK;
                            if (map3.containsKey(enumC1978e)) {
                                EnumMap enumMap = new EnumMap(EnumC1978e.class);
                                enumMap.putAll(map3);
                                enumMap.remove(enumC1978e);
                                map3 = enumMap;
                            }
                        }
                    }
                    try {
                        C1990q c1990qMo30644c = mo30644c(i15, c2697a, map3);
                        if (i16 == i9) {
                            try {
                                c1990qMo30644c.m9445h(EnumC1991r.ORIENTATION, 180);
                                C1992s[] c1992sArrM9442e = c1990qMo30644c.m9442e();
                                if (c1992sArrM9442e != null) {
                                    i8 = i9;
                                    float f9 = iM9414d;
                                    try {
                                        map2 = map3;
                                        try {
                                            try {
                                                c1992sArrM9442e[0] = new C1992s((f9 - c1992sArrM9442e[0].m9450c()) - 1.0f, c1992sArrM9442e[0].m9451d());
                                                c1992sArrM9442e[i8] = new C1992s((f9 - c1992sArrM9442e[i8].m9450c()) - 1.0f, c1992sArrM9442e[i8].m9451d());
                                            } catch (AbstractC1989p unused) {
                                                continue;
                                                i16++;
                                                map3 = map2;
                                                i9 = i8;
                                                iM9414d = iM9414d;
                                            }
                                        } catch (AbstractC1989p unused2) {
                                            i16++;
                                            map3 = map2;
                                            i9 = i8;
                                            iM9414d = iM9414d;
                                        }
                                    } catch (AbstractC1989p unused3) {
                                        map2 = map3;
                                    }
                                }
                            } catch (AbstractC1989p unused4) {
                                map2 = map3;
                                i8 = i9;
                            }
                        }
                        return c1990qMo30644c;
                    } catch (AbstractC1989p unused5) {
                        map2 = map3;
                        i8 = i9;
                    }
                }
            } catch (C1986m unused6) {
            }
            i12 = i13;
            i9 = i9;
            iM9414d = iM9414d;
        }
        throw C1986m.m9436a();
    }

    /* JADX INFO: renamed from: e */
    protected static float m30689e(int[] iArr, int[] iArr2, float f9) {
        int length = iArr.length;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            i8 += iArr[i10];
            i9 += iArr2[i10];
        }
        if (i8 < i9) {
            return Float.POSITIVE_INFINITY;
        }
        float f10 = i8;
        float f11 = f10 / i9;
        float f12 = f9 * f11;
        float f13 = 0.0f;
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = iArr[i11];
            float f14 = iArr2[i11] * f11;
            float f15 = i12;
            float f16 = f15 > f14 ? f15 - f14 : f14 - f15;
            if (f16 > f12) {
                return Float.POSITIVE_INFINITY;
            }
            f13 += f16;
        }
        return f13 / f10;
    }

    /* JADX INFO: renamed from: f */
    protected static void m30690f(C2697a c2697a, int i8, int[] iArr) throws C1986m {
        int length = iArr.length;
        int i9 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int iM12687o = c2697a.m12687o();
        if (i8 >= iM12687o) {
            throw C1986m.m9436a();
        }
        boolean z8 = !c2697a.m12683h(i8);
        while (i8 < iM12687o) {
            if (c2697a.m12683h(i8) != z8) {
                iArr[i9] = iArr[i9] + 1;
            } else {
                i9++;
                if (i9 == length) {
                    break;
                }
                iArr[i9] = 1;
                z8 = !z8;
            }
            i8++;
        }
        if (i9 != length) {
            if (i9 != length - 1 || i8 != iM12687o) {
                throw C1986m.m9436a();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    protected static void m30691g(C2697a c2697a, int i8, int[] iArr) throws C1986m {
        int length = iArr.length;
        boolean zM12683h = c2697a.m12683h(i8);
        while (i8 > 0 && length >= 0) {
            i8--;
            if (c2697a.m12683h(i8) != zM12683h) {
                length--;
                zM12683h = !zM12683h;
            }
        }
        if (length >= 0) {
            throw C1986m.m9436a();
        }
        m30690f(c2697a, i8 + 1, iArr);
    }

    @Override // p141P5.InterfaceC1988o
    /* JADX INFO: renamed from: a */
    public C1990q mo9431a(C1976c c1976c) {
        return mo9432b(c1976c, null);
    }

    @Override // p141P5.InterfaceC1988o
    /* JADX INFO: renamed from: b */
    public C1990q mo9432b(C1976c c1976c, Map map) throws C1986m {
        try {
            return m30688d(c1976c, map);
        } catch (C1986m e9) {
            if (map == null || !map.containsKey(EnumC1978e.TRY_HARDER) || !c1976c.m9415e()) {
                throw e9;
            }
            C1976c c1976cM9416f = c1976c.m9416f();
            C1990q c1990qM30688d = m30688d(c1976cM9416f, map);
            Map mapM9441d = c1990qM30688d.m9441d();
            int iIntValue = 270;
            if (mapM9441d != null) {
                EnumC1991r enumC1991r = EnumC1991r.ORIENTATION;
                if (mapM9441d.containsKey(enumC1991r)) {
                    iIntValue = (((Integer) mapM9441d.get(enumC1991r)).intValue() + 270) % 360;
                }
            }
            c1990qM30688d.m9445h(EnumC1991r.ORIENTATION, Integer.valueOf(iIntValue));
            C1992s[] c1992sArrM9442e = c1990qM30688d.m9442e();
            if (c1992sArrM9442e != null) {
                int iM9413c = c1976cM9416f.m9413c();
                for (int i8 = 0; i8 < c1992sArrM9442e.length; i8++) {
                    c1992sArrM9442e[i8] = new C1992s((iM9413c - c1992sArrM9442e[i8].m9451d()) - 1.0f, c1992sArrM9442e[i8].m9450c());
                }
            }
            return c1990qM30688d;
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract C1990q mo30644c(int i8, C2697a c2697a, Map map);

    @Override // p141P5.InterfaceC1988o
    public void reset() {
    }
}
