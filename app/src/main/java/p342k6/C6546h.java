package p342k6;

import p141P5.C1992s;

/* JADX INFO: renamed from: k6.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6546h extends C6545g {

    /* JADX INFO: renamed from: c */
    private final boolean f28843c;

    C6546h(C6541c c6541c, boolean z8) {
        super(c6541c);
        this.f28843c = z8;
    }

    /* JADX INFO: renamed from: h */
    private void m31982h(C6539a c6539a) {
        C6541c c6541cM31976a = m31976a();
        C1992s c1992sM31939h = this.f28843c ? c6541cM31976a.m31939h() : c6541cM31976a.m31940i();
        C1992s c1992sM31933b = this.f28843c ? c6541cM31976a.m31933b() : c6541cM31976a.m31934c();
        int iM31980e = m31980e((int) c1992sM31933b.m9451d());
        C6542d[] c6542dArrM31979d = m31979d();
        int iM31943c = -1;
        int i8 = 0;
        int iMax = 1;
        for (int iM31980e2 = m31980e((int) c1992sM31939h.m9451d()); iM31980e2 < iM31980e; iM31980e2++) {
            C6542d c6542d = c6542dArrM31979d[iM31980e2];
            if (c6542d != null) {
                c6542d.m31950j();
                int iM31943c2 = c6542d.m31943c() - iM31943c;
                if (iM31943c2 == 0) {
                    i8++;
                } else {
                    if (iM31943c2 == 1) {
                        iMax = Math.max(iMax, i8);
                        iM31943c = c6542d.m31943c();
                    } else if (c6542d.m31943c() >= c6539a.m31926c()) {
                        c6542dArrM31979d[iM31980e2] = null;
                    } else {
                        iM31943c = c6542d.m31943c();
                    }
                    i8 = 1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m31983l(C6542d[] c6542dArr, C6539a c6539a) {
        for (int i8 = 0; i8 < c6542dArr.length; i8++) {
            C6542d c6542d = c6542dArr[i8];
            if (c6542d != null) {
                int iM31945e = c6542d.m31945e() % 30;
                int iM31943c = c6542d.m31943c();
                if (iM31943c > c6539a.m31926c()) {
                    c6542dArr[i8] = null;
                } else {
                    if (!this.f28843c) {
                        iM31943c += 2;
                    }
                    int i9 = iM31943c % 3;
                    if (i9 != 0) {
                        if (i9 != 1) {
                            if (i9 == 2 && iM31945e + 1 != c6539a.m31924a()) {
                                c6542dArr[i8] = null;
                            }
                        } else if (iM31945e / 3 != c6539a.m31925b() || iM31945e % 3 != c6539a.m31927d()) {
                            c6542dArr[i8] = null;
                        }
                    } else if ((iM31945e * 3) + 1 != c6539a.m31928e()) {
                        c6542dArr[i8] = null;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private void m31984m() {
        for (C6542d c6542d : m31979d()) {
            if (c6542d != null) {
                c6542d.m31950j();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    void m31985g(C6539a c6539a) {
        C6542d[] c6542dArrM31979d = m31979d();
        m31984m();
        m31983l(c6542dArrM31979d, c6539a);
        C6541c c6541cM31976a = m31976a();
        C1992s c1992sM31939h = this.f28843c ? c6541cM31976a.m31939h() : c6541cM31976a.m31940i();
        C1992s c1992sM31933b = this.f28843c ? c6541cM31976a.m31933b() : c6541cM31976a.m31934c();
        int iM31980e = m31980e((int) c1992sM31939h.m9451d());
        int iM31980e2 = m31980e((int) c1992sM31933b.m9451d());
        int iM31943c = -1;
        int i8 = 0;
        int iMax = 1;
        while (iM31980e < iM31980e2) {
            C6542d c6542d = c6542dArrM31979d[iM31980e];
            if (c6542d != null) {
                int iM31943c2 = c6542d.m31943c() - iM31943c;
                if (iM31943c2 == 0) {
                    i8++;
                } else {
                    if (iM31943c2 == 1) {
                        iMax = Math.max(iMax, i8);
                        iM31943c = c6542d.m31943c();
                    } else if (iM31943c2 < 0 || c6542d.m31943c() >= c6539a.m31926c() || iM31943c2 > iM31980e) {
                        c6542dArrM31979d[iM31980e] = null;
                    } else {
                        if (iMax > 2) {
                            iM31943c2 *= iMax - 2;
                        }
                        boolean z8 = iM31943c2 >= iM31980e;
                        for (int i9 = 1; i9 <= iM31943c2 && !z8; i9++) {
                            z8 = c6542dArrM31979d[iM31980e - i9] != null;
                        }
                        if (z8) {
                            c6542dArrM31979d[iM31980e] = null;
                        } else {
                            iM31943c = c6542d.m31943c();
                        }
                    }
                    i8 = 1;
                }
            }
            iM31980e++;
        }
    }

    /* JADX INFO: renamed from: i */
    C6539a m31986i() {
        C6542d[] c6542dArrM31979d = m31979d();
        C6540b c6540b = new C6540b();
        C6540b c6540b2 = new C6540b();
        C6540b c6540b3 = new C6540b();
        C6540b c6540b4 = new C6540b();
        for (C6542d c6542d : c6542dArrM31979d) {
            if (c6542d != null) {
                c6542d.m31950j();
                int iM31945e = c6542d.m31945e() % 30;
                int iM31943c = c6542d.m31943c();
                if (!this.f28843c) {
                    iM31943c += 2;
                }
                int i8 = iM31943c % 3;
                if (i8 == 0) {
                    c6540b2.m31930b((iM31945e * 3) + 1);
                } else if (i8 == 1) {
                    c6540b4.m31930b(iM31945e / 3);
                    c6540b3.m31930b(iM31945e % 3);
                } else if (i8 == 2) {
                    c6540b.m31930b(iM31945e + 1);
                }
            }
        }
        if (c6540b.m31929a().length == 0 || c6540b2.m31929a().length == 0 || c6540b3.m31929a().length == 0 || c6540b4.m31929a().length == 0 || c6540b.m31929a()[0] < 1 || c6540b2.m31929a()[0] + c6540b3.m31929a()[0] < 3 || c6540b2.m31929a()[0] + c6540b3.m31929a()[0] > 90) {
            return null;
        }
        C6539a c6539a = new C6539a(c6540b.m31929a()[0], c6540b2.m31929a()[0], c6540b3.m31929a()[0], c6540b4.m31929a()[0]);
        m31983l(c6542dArrM31979d, c6539a);
        return c6539a;
    }

    /* JADX INFO: renamed from: j */
    int[] m31987j() {
        int iM31943c;
        C6539a c6539aM31986i = m31986i();
        if (c6539aM31986i == null) {
            return null;
        }
        m31982h(c6539aM31986i);
        int iM31926c = c6539aM31986i.m31926c();
        int[] iArr = new int[iM31926c];
        for (C6542d c6542d : m31979d()) {
            if (c6542d != null && (iM31943c = c6542d.m31943c()) < iM31926c) {
                iArr[iM31943c] = iArr[iM31943c] + 1;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: k */
    boolean m31988k() {
        return this.f28843c;
    }

    @Override // p342k6.C6545g
    public String toString() {
        return "IsLeft: " + this.f28843c + '\n' + super.toString();
    }
}
