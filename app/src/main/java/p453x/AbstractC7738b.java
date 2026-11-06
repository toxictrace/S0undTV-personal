package p453x;

import java.util.ArrayList;
import p426u.C7407b;
import p426u.C7409d;
import p426u.C7414i;

/* JADX INFO: renamed from: x.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7738b {
    /* JADX WARN: Code duplicated, block: B:100:0x016d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0173  */
    /* JADX WARN: Code duplicated, block: B:104:0x0194  */
    /* JADX WARN: Code duplicated, block: B:16:0x0033 A[PHI: r15 r16
      0x0033: PHI (r15v26 boolean) = (r15v1 boolean), (r15v28 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r16v5 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[PHI: r15 r16
      0x0035: PHI (r15v3 boolean) = (r15v1 boolean), (r15v28 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r16v3 boolean) = (r16v1 boolean), (r16v7 boolean) binds: [B:26:0x0047, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:218:0x038a  */
    /* JADX WARN: Code duplicated, block: B:289:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:292:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:293:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:296:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:297:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:299:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:301:0x04da  */
    /* JADX WARN: Code duplicated, block: B:304:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:317:0x038b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x016a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [u.d] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [u.d] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [x.e] */
    /* JADX WARN: Type inference failed for: r14v24 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r5v17, types: [u.i] */
    /* JADX INFO: renamed from: a */
    static void m35643a(C7742f c7742f, C7409d c7409d, int i8, int i9, C7739c c7739c) {
        boolean z8;
        boolean z9;
        boolean z10;
        float f9;
        C7409d r8;
        C7409d c7409d2;
        C7740d c7740d;
        C7414i c7414i;
        C7414i c7414i2;
        int i10;
        C7740d c7740d2;
        C7414i c7414i3;
        int i11;
        C7740d[] c7740dArr;
        int i12;
        C7740d c7740d3;
        C7740d c7740d4;
        C7414i c7414i4;
        C7740d c7740d5;
        Object obj;
        int size;
        C7740d c7740d6;
        int i13;
        int i14 = i8;
        C7741e c7741e = c7739c.f33314a;
        C7741e c7741e2 = c7739c.f33316c;
        C7741e c7741e3 = c7739c.f33315b;
        C7741e c7741e4 = c7739c.f33317d;
        C7741e c7741e5 = c7739c.f33318e;
        float f10 = c7739c.f33324k;
        boolean z11 = c7742f.f33391Z[i14] == C7741e.b.WRAP_CONTENT;
        if (i14 == 0) {
            int i15 = c7741e5.f33443z0;
            z8 = i15 == 0;
            z9 = i15 == 1;
            if (i15 == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            int i16 = c7741e5.f33357A0;
            z8 = i16 == 0;
            z9 = i16 == 1;
            if (i16 == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        C7741e r14 = c7741e;
        boolean z12 = false;
        while (true) {
            f9 = f10;
            Object obj2 = null;
            if (z12) {
                break;
            }
            C7740d c7740d7 = r14.f33388W[i9];
            int i17 = z10 ? 1 : 4;
            int iM35653f = c7740d7.m35653f();
            C7741e.b bVar = r14.f33391Z[i14];
            boolean z13 = z11;
            C7741e.b bVar2 = C7741e.b.MATCH_CONSTRAINT;
            boolean z14 = bVar == bVar2 && r14.f33440y[i14] == 0;
            boolean z15 = z10;
            C7740d c7740d8 = c7740d7.f33341f;
            if (c7740d8 != null && r14 != c7741e) {
                iM35653f += c7740d8.m35653f();
            }
            int i18 = iM35653f;
            if (z15 && r14 != c7741e && r14 != c7741e3) {
                i17 = 8;
            }
            boolean z16 = z14;
            C7740d c7740d9 = c7740d7.f33341f;
            if (c7740d9 != null) {
                if (r14 == c7741e3) {
                    c7409d.m34893h(c7740d7.f33344i, c7740d9.f33344i, i18, 6);
                } else {
                    c7409d.m34893h(c7740d7.f33344i, c7740d9.f33344i, i18, 8);
                }
                if (z16 && !z15) {
                    i17 = 5;
                }
                c7409d.m34890e(c7740d7.f33344i, c7740d7.f33341f.f33344i, i18, (r14 == c7741e3 && z15 && r14.m35743h0(i14)) ? 5 : i17);
            } else {
                z12 = z12;
                z8 = z8;
            }
            if (z13) {
                if (r14.m35718V() == 8 || r14.f33391Z[i14] != bVar2) {
                    i13 = 0;
                } else {
                    C7740d[] c7740dArr2 = r14.f33388W;
                    i13 = 0;
                    c7409d.m34893h(c7740dArr2[i9 + 1].f33344i, c7740dArr2[i9].f33344i, 0, 5);
                }
                c7409d.m34893h(r14.f33388W[i9].f33344i, c7742f.f33388W[i9].f33344i, i13, 8);
            }
            C7740d c7740d10 = r14.f33388W[i9 + 1].f33341f;
            if (c7740d10 != null) {
                C7741e c7741e6 = c7740d10.f33339d;
                C7740d c7740d11 = c7741e6.f33388W[i9].f33341f;
                if (c7740d11 != null && c7740d11.f33339d == r14) {
                    obj2 = c7741e6;
                }
            }
            if (obj2 != null) {
                r14 = obj2;
                z12 = z12;
            } else {
                z12 = true;
            }
            f10 = f9;
            z11 = z13;
            z10 = z15;
            z8 = z8;
            r14 = r14;
        }
        boolean z17 = z11;
        boolean z18 = z10;
        boolean z19 = z8;
        if (c7741e4 != null) {
            int i19 = i9 + 1;
            if (c7741e2.f33388W[i19].f33341f != null) {
                C7740d c7740d12 = c7741e4.f33388W[i19];
                if (c7741e4.f33391Z[i14] == C7741e.b.MATCH_CONSTRAINT && c7741e4.f33440y[i14] == 0 && !z18) {
                    C7740d c7740d13 = c7740d12.f33341f;
                    if (c7740d13.f33339d == c7742f) {
                        c7409d.m34890e(c7740d12.f33344i, c7740d13.f33344i, -c7740d12.m35653f(), 5);
                    } else if (z18) {
                        c7740d6 = c7740d12.f33341f;
                        if (c7740d6.f33339d == c7742f) {
                            c7409d.m34890e(c7740d12.f33344i, c7740d6.f33344i, -c7740d12.m35653f(), 4);
                        }
                    }
                } else if (z18) {
                    c7740d6 = c7740d12.f33341f;
                    if (c7740d6.f33339d == c7742f) {
                        c7409d.m34890e(c7740d12.f33344i, c7740d6.f33344i, -c7740d12.m35653f(), 4);
                    }
                }
                c7409d.m34895j(c7740d12.f33344i, c7741e2.f33388W[i19].f33341f.f33344i, -c7740d12.m35653f(), 6);
            }
        }
        if (z17) {
            int i20 = i9 + 1;
            C7414i c7414i5 = c7742f.f33388W[i20].f33344i;
            C7740d c7740d14 = c7741e2.f33388W[i20];
            c7409d.m34893h(c7414i5, c7740d14.f33344i, c7740d14.m35653f(), 8);
        }
        ArrayList arrayList = c7739c.f33321h;
        if (arrayList != null && (size = arrayList.size()) > 1) {
            float f11 = (!c7739c.f33331r || c7739c.f33333t) ? f9 : c7739c.f33323j;
            float f12 = 0.0f;
            float f13 = 0.0f;
            C7741e c7741e7 = null;
            int i21 = 0;
            while (i21 < size) {
                C7741e c7741e8 = (C7741e) arrayList.get(i21);
                float f14 = c7741e8.f33363D0[i14];
                if (f14 < f12) {
                    if (c7739c.f33333t) {
                        C7740d[] c7740dArr3 = c7741e8.f33388W;
                        f12 = f12;
                        c7409d.m34890e(c7740dArr3[i9 + 1].f33344i, c7740dArr3[i9].f33344i, 0, 4);
                    } else {
                        f14 = 1.0f;
                    }
                    arrayList = arrayList;
                    i21++;
                    f12 = f12;
                    arrayList = arrayList;
                }
                float f15 = f14;
                if (f15 == f12) {
                    C7740d[] c7740dArr4 = c7741e8.f33388W;
                    c7409d.m34890e(c7740dArr4[i9 + 1].f33344i, c7740dArr4[i9].f33344i, 0, 8);
                    arrayList = arrayList;
                } else {
                    if (c7741e7 != null) {
                        C7740d[] c7740dArr5 = c7741e7.f33388W;
                        C7414i c7414i6 = c7740dArr5[i9].f33344i;
                        int i22 = i9 + 1;
                        C7414i c7414i7 = c7740dArr5[i22].f33344i;
                        C7740d[] c7740dArr6 = c7741e8.f33388W;
                        C7414i c7414i8 = c7740dArr6[i9].f33344i;
                        C7414i c7414i9 = c7740dArr6[i22].f33344i;
                        C7407b c7407bM34901r = c7409d.m34901r();
                        c7407bM34901r.m34862l(f13, f11, f15, c7414i6, c7414i7, c7414i8, c7414i9);
                        c7409d.m34889d(c7407bM34901r);
                    }
                    c7741e7 = c7741e8;
                    f13 = f15;
                }
                i21++;
                f12 = f12;
                arrayList = arrayList;
            }
        }
        if (c7741e3 != null && (c7741e3 == c7741e4 || z18)) {
            C7740d c7740d15 = c7741e.f33388W[i9];
            int i23 = i9 + 1;
            C7740d c7740d16 = c7741e2.f33388W[i23];
            C7740d c7740d17 = c7740d15.f33341f;
            C7414i c7414i10 = c7740d17 != null ? c7740d17.f33344i : null;
            C7740d c7740d18 = c7740d16.f33341f;
            C7414i c7414i11 = c7740d18 != null ? c7740d18.f33344i : null;
            C7740d c7740d19 = c7741e3.f33388W[i9];
            if (c7741e4 != null) {
                c7740d16 = c7741e4.f33388W[i23];
            }
            if (c7414i10 != null && c7414i11 != null) {
                c7409d.m34888c(c7740d19.f33344i, c7414i10, c7740d19.m35653f(), i14 == 0 ? c7741e5.f33421o0 : c7741e5.f33423p0, c7414i11, c7740d16.f33344i, c7740d16.m35653f(), 7);
            }
        } else {
            if (!z19 || c7741e3 == null) {
                if (z9 && c7741e3 != null) {
                    int i24 = c7739c.f33323j;
                    boolean z20 = i24 > 0 && c7739c.f33322i == i24;
                    C7741e c7741e9 = c7741e3;
                    C7741e c7741e10 = c7741e9;
                    while (c7741e9 != null) {
                        C7741e c7741e11 = c7741e9.f33367F0[i8];
                        while (c7741e11 != null && c7741e11.m35718V() == 8) {
                            c7741e11 = c7741e11.f33367F0[i8];
                        }
                        if (c7741e9 != c7741e3 && c7741e9 != c7741e4 && c7741e11 != null) {
                            if (c7741e11 == c7741e4) {
                                c7741e11 = null;
                            }
                            C7740d c7740d20 = c7741e9.f33388W[i9];
                            C7414i c7414i12 = c7740d20.f33344i;
                            C7740d c7740d21 = c7740d20.f33341f;
                            if (c7740d21 != null) {
                                C7414i c7414i13 = c7740d21.f33344i;
                            }
                            int i25 = i9 + 1;
                            C7414i c7414i14 = c7741e10.f33388W[i25].f33344i;
                            int iM35653f2 = c7740d20.m35653f();
                            int iM35653f3 = c7741e9.f33388W[i25].m35653f();
                            if (c7741e11 != null) {
                                c7740d = c7741e11.f33388W[i9];
                                c7414i = c7740d.f33344i;
                                C7740d c7740d22 = c7740d.f33341f;
                                c7414i2 = c7740d22 != null ? c7740d22.f33344i : null;
                            } else {
                                c7740d = c7741e4.f33388W[i9];
                                c7414i = c7740d != null ? c7740d.f33344i : null;
                                c7414i2 = c7741e9.f33388W[i25].f33344i;
                            }
                            if (c7740d != null) {
                                iM35653f3 += c7740d.m35653f();
                            }
                            int iM35653f4 = iM35653f2 + c7741e10.f33388W[i25].m35653f();
                            int i26 = z20 ? 8 : 4;
                            if (c7414i12 != null && c7414i14 != null && c7414i != null && c7414i2 != null) {
                                c7409d.m34888c(c7414i12, c7414i14, iM35653f4, 0.5f, c7414i, c7414i2, iM35653f3, i26);
                            }
                            c7741e11 = c7741e11;
                        }
                        if (c7741e9.m35718V() != 8) {
                            c7741e10 = c7741e9;
                        }
                        c7741e9 = c7741e11;
                    }
                    C7740d c7740d23 = c7741e3.f33388W[i9];
                    C7740d c7740d24 = c7741e.f33388W[i9].f33341f;
                    int i27 = i9 + 1;
                    C7740d c7740d25 = c7741e4.f33388W[i27];
                    C7740d c7740d26 = c7741e2.f33388W[i27].f33341f;
                    if (c7740d24 == null) {
                        r8 = c7409d;
                    } else {
                        if (c7741e3 != c7741e4) {
                            c7409d.m34890e(c7740d23.f33344i, c7740d24.f33344i, c7740d23.m35653f(), 5);
                        } else if (c7740d26 != null) {
                            c7409d2 = c7409d;
                            c7409d2.m34888c(c7740d23.f33344i, c7740d24.f33344i, c7740d23.m35653f(), 0.5f, c7740d25.f33344i, c7740d26.f33344i, c7740d25.m35653f(), 5);
                        }
                        r8 = c7409d;
                    }
                    if (c7740d26 != null && c7741e3 != c7741e4) {
                        r8.m34890e(c7740d25.f33344i, c7740d26.f33344i, -c7740d25.m35653f(), 5);
                    }
                }
                if ((z19 && !z9) || c7741e3 == null || c7741e3 == c7741e4) {
                    return;
                }
                c7740dArr = c7741e3.f33388W;
                C7740d c7740d27 = c7740dArr[i9];
                if (c7741e4 == null) {
                    c7741e4 = c7741e3;
                }
                i12 = i9 + 1;
                c7740d3 = c7741e4.f33388W[i12];
                c7740d4 = c7740d27.f33341f;
                if (c7740d4 != null) {
                    c7414i4 = c7740d4.f33344i;
                } else {
                    c7414i4 = null;
                }
                c7740d5 = c7740d3.f33341f;
                if (c7740d5 != null) {
                    obj = c7740d5.f33344i;
                } else {
                    obj = null;
                }
                if (c7741e2 != c7741e4) {
                    C7740d c7740d28 = c7741e2.f33388W[i12].f33341f;
                    obj = c7740d28 != null ? c7740d28.f33344i : null;
                }
                if (c7741e3 == c7741e4) {
                    c7740d3 = c7740dArr[i12];
                }
                if (c7414i4 != null || obj == null) {
                }
                r8.m34888c(c7740d27.f33344i, c7414i4, c7740d27.m35653f(), 0.5f, obj, c7740d3.f33344i, c7741e4.f33388W[i12].m35653f(), 5);
                return;
            }
            int i28 = c7739c.f33323j;
            boolean z21 = i28 > 0 && c7739c.f33322i == i28;
            C7741e c7741e12 = c7741e3;
            C7741e c7741e13 = c7741e12;
            while (c7741e12 != null) {
                C7741e c7741e14 = c7741e12.f33367F0[i14];
                while (true) {
                    if (c7741e14 == null) {
                        i10 = 8;
                        break;
                    }
                    i10 = 8;
                    if (c7741e14.m35718V() != 8) {
                        break;
                    } else {
                        c7741e14 = c7741e14.f33367F0[i14];
                    }
                }
                if (c7741e14 != null || c7741e12 == c7741e4) {
                    C7740d c7740d29 = c7741e12.f33388W[i9];
                    C7414i c7414i15 = c7740d29.f33344i;
                    C7740d c7740d30 = c7740d29.f33341f;
                    C7414i c7414i16 = c7740d30 != null ? c7740d30.f33344i : null;
                    if (c7741e13 != c7741e12) {
                        c7414i16 = c7741e13.f33388W[i9 + 1].f33344i;
                    } else if (c7741e12 == c7741e3) {
                        C7740d c7740d31 = c7741e.f33388W[i9].f33341f;
                        c7414i16 = c7740d31 != null ? c7740d31.f33344i : null;
                    }
                    int iM35653f5 = c7740d29.m35653f();
                    int i29 = i9 + 1;
                    int iM35653f6 = c7741e12.f33388W[i29].m35653f();
                    if (c7741e14 != null) {
                        c7740d2 = c7741e14.f33388W[i9];
                        c7414i3 = c7740d2.f33344i;
                    } else {
                        c7740d2 = c7741e2.f33388W[i29].f33341f;
                        c7414i3 = c7740d2 != null ? c7740d2.f33344i : null;
                    }
                    C7414i c7414i17 = c7741e12.f33388W[i29].f33344i;
                    if (c7740d2 != null) {
                        iM35653f6 += c7740d2.m35653f();
                    }
                    int iM35653f7 = iM35653f5 + c7741e13.f33388W[i29].m35653f();
                    if (c7414i15 == null || c7414i16 == null || c7414i3 == null || c7414i17 == null) {
                        i11 = 8;
                    } else {
                        if (c7741e12 == c7741e3) {
                            iM35653f7 = c7741e3.f33388W[i9].m35653f();
                        }
                        if (c7741e12 == c7741e4) {
                            iM35653f6 = c7741e4.f33388W[i29].m35653f();
                        }
                        c7741e14 = c7741e14;
                        i11 = 8;
                        c7409d.m34888c(c7414i15, c7414i16, iM35653f7, 0.5f, c7414i3, c7414i17, iM35653f6, z21 ? 8 : 5);
                    }
                    if (c7741e12.m35718V() != i11) {
                        c7741e13 = c7741e12;
                    }
                    i14 = i8;
                    c7741e12 = c7741e14;
                } else {
                    i11 = i10;
                }
                if (c7741e12.m35718V() != i11) {
                    c7741e13 = c7741e12;
                }
                i14 = i8;
                c7741e12 = c7741e14;
            }
        }
        r8 = c7409d;
        if (z19) {
        }
        c7740dArr = c7741e3.f33388W;
        C7740d c7740d210 = c7740dArr[i9];
        if (c7741e4 == null) {
            c7741e4 = c7741e3;
        }
        i12 = i9 + 1;
        c7740d3 = c7741e4.f33388W[i12];
        c7740d4 = c7740d210.f33341f;
        if (c7740d4 != null) {
            c7414i4 = c7740d4.f33344i;
        } else {
            c7414i4 = null;
        }
        c7740d5 = c7740d3.f33341f;
        if (c7740d5 != null) {
            obj = c7740d5.f33344i;
        } else {
            obj = null;
        }
        if (c7741e2 != c7741e4) {
            C7740d c7740d211 = c7741e2.f33388W[i12].f33341f;
            obj = c7740d211 != null ? c7740d211.f33344i : null;
        }
        if (c7741e3 == c7741e4) {
            c7740d3 = c7740dArr[i12];
        }
        if (c7414i4 != null) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m35644b(C7742f c7742f, C7409d c7409d, ArrayList arrayList, int i8) {
        int i9;
        C7739c[] c7739cArr;
        int i10;
        if (i8 == 0) {
            i9 = c7742f.f33460W0;
            c7739cArr = c7742f.f33463Z0;
            i10 = 0;
        } else {
            i9 = c7742f.f33461X0;
            c7739cArr = c7742f.f33462Y0;
            i10 = 2;
        }
        for (int i11 = 0; i11 < i9; i11++) {
            C7739c c7739c = c7739cArr[i11];
            c7739c.m35647a();
            if (arrayList == null || arrayList.contains(c7739c.f33314a)) {
                m35643a(c7742f, c7409d, i8, i10, c7739c);
            }
        }
    }
}
