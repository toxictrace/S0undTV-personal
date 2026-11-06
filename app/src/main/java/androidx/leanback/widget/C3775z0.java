package androidx.leanback.widget;

/* JADX INFO: renamed from: androidx.leanback.widget.z0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3775z0 extends AbstractC3773y0 {
    C3775z0() {
    }

    /* JADX INFO: renamed from: R */
    private int m18894R(boolean z8) {
        boolean z9 = false;
        if (z8) {
            for (int i8 = this.f17138g; i8 >= this.f17137f; i8--) {
                int i9 = mo18814q(i8).f17141a;
                if (i9 == 0) {
                    z9 = true;
                } else if (z9 && i9 == this.f17136e - 1) {
                    return i8;
                }
            }
            return -1;
        }
        for (int i10 = this.f17137f; i10 <= this.f17138g; i10++) {
            int i11 = mo18814q(i10).f17141a;
            if (i11 == this.f17136e - 1) {
                z9 = true;
            } else if (z9 && i11 == 0) {
                return i10;
            }
        }
        return -1;
    }

    @Override // androidx.leanback.widget.AbstractC3773y0
    /* JADX INFO: renamed from: J */
    protected boolean mo18877J(int i8, boolean z8) {
        int i9;
        int i10;
        boolean z9;
        int iM18896T;
        int i11;
        int i12;
        int count = this.f17133b.getCount();
        int i13 = this.f17138g;
        if (i13 < 0) {
            int i14 = this.f17140i;
            i9 = i14 != -1 ? i14 : 0;
            i10 = (this.f17181j.m33819h() > 0 ? mo18814q(m18879M()).f17141a + 1 : i9) % this.f17136e;
            z9 = false;
            iM18896T = 0;
        } else {
            if (i13 < m18879M()) {
                return false;
            }
            int i15 = this.f17138g;
            i9 = i15 + 1;
            i10 = mo18814q(i15).f17141a;
            int iM18894R = m18894R(true);
            if (iM18894R < 0) {
                iM18896T = Integer.MIN_VALUE;
                for (int i16 = 0; i16 < this.f17136e; i16++) {
                    iM18896T = this.f17134c ? m18896T(i16) : m18895S(i16);
                    if (iM18896T != Integer.MIN_VALUE) {
                        break;
                    }
                }
            } else {
                iM18896T = this.f17134c ? mo18808k(false, iM18894R, null) : mo18806i(true, iM18894R, null);
            }
            if (!this.f17134c ? m18895S(i10) >= iM18896T : m18896T(i10) <= iM18896T) {
                i10++;
                if (i10 == this.f17136e) {
                    iM18896T = this.f17134c ? m18809l(false, null) : m18807j(true, null);
                    i10 = 0;
                }
            }
            z9 = true;
        }
        boolean z10 = false;
        while (true) {
            if (i10 < this.f17136e) {
                if (i9 == count || (!z8 && m18802d(i8))) {
                    break;
                }
                int iM18896T2 = this.f17134c ? m18896T(i10) : m18895S(i10);
                if (iM18896T2 != Integer.MAX_VALUE && iM18896T2 != Integer.MIN_VALUE) {
                    if (this.f17134c) {
                        i12 = this.f17135d;
                        i11 = -i12;
                    } else {
                        i11 = this.f17135d;
                    }
                    iM18896T2 += i11;
                } else if (i10 == 0) {
                    iM18896T2 = this.f17134c ? m18896T(this.f17136e - 1) : m18895S(this.f17136e - 1);
                    if (iM18896T2 != Integer.MAX_VALUE && iM18896T2 != Integer.MIN_VALUE) {
                        if (this.f17134c) {
                            i12 = this.f17135d;
                            i11 = -i12;
                        } else {
                            i11 = this.f17135d;
                        }
                        iM18896T2 += i11;
                    }
                } else {
                    iM18896T2 = this.f17134c ? m18895S(i10 - 1) : m18896T(i10 - 1);
                }
                int i17 = i9 + 1;
                int iM18876I = m18876I(i9, i10, iM18896T2);
                if (z9) {
                    while (true) {
                        if (!this.f17134c) {
                            if (iM18896T2 + iM18876I >= iM18896T) {
                                break;
                            }
                            if (i17 != count) {
                            }
                            return true;
                        }
                        if (iM18896T2 - iM18876I <= iM18896T) {
                            break;
                        }
                        if (i17 != count || (!z8 && m18802d(i8))) {
                            return true;
                        }
                        iM18896T2 += this.f17134c ? (-iM18876I) - this.f17135d : iM18876I + this.f17135d;
                        int i18 = i17 + 1;
                        int iM18876I2 = m18876I(i17, i10, iM18896T2);
                        i17 = i18;
                        iM18876I = iM18876I2;
                    }
                } else {
                    z9 = true;
                    iM18896T = this.f17134c ? m18896T(i10) : m18895S(i10);
                }
                i9 = i17;
                i10++;
                z10 = true;
            } else {
                if (z8) {
                    break;
                }
                iM18896T = this.f17134c ? m18809l(false, null) : m18807j(true, null);
                i10 = 0;
            }
        }
        return z10;
    }

    @Override // androidx.leanback.widget.AbstractC3773y0
    /* JADX INFO: renamed from: Q */
    protected boolean mo18883Q(int i8, boolean z8) {
        int i9;
        int i10;
        boolean z9;
        int iM18895S;
        int i11;
        int i12;
        int i13 = this.f17137f;
        if (i13 < 0) {
            int i14 = this.f17140i;
            i9 = i14 != -1 ? i14 : 0;
            i10 = (this.f17181j.m33819h() > 0 ? (mo18814q(m18878L()).f17141a + this.f17136e) - 1 : i9) % this.f17136e;
            z9 = false;
            iM18895S = 0;
        } else {
            if (i13 > m18878L()) {
                return false;
            }
            int i15 = this.f17137f;
            i9 = i15 - 1;
            i10 = mo18814q(i15).f17141a;
            int iM18894R = m18894R(false);
            if (iM18894R < 0) {
                i10--;
                iM18895S = Integer.MAX_VALUE;
                for (int i16 = this.f17136e - 1; i16 >= 0; i16--) {
                    iM18895S = this.f17134c ? m18895S(i16) : m18896T(i16);
                    if (iM18895S != Integer.MAX_VALUE) {
                        break;
                    }
                }
            } else {
                iM18895S = this.f17134c ? mo18806i(true, iM18894R, null) : mo18808k(false, iM18894R, null);
            }
            if (!this.f17134c ? m18896T(i10) <= iM18895S : m18895S(i10) >= iM18895S) {
                i10--;
                if (i10 < 0) {
                    i10 = this.f17136e - 1;
                    iM18895S = this.f17134c ? m18807j(true, null) : m18809l(false, null);
                }
            }
            z9 = true;
        }
        boolean z10 = false;
        while (true) {
            if (i10 >= 0) {
                if (i9 < 0 || (!z8 && m18803e(i8))) {
                    break;
                }
                int iM18895S2 = this.f17134c ? m18895S(i10) : m18896T(i10);
                if (iM18895S2 != Integer.MAX_VALUE && iM18895S2 != Integer.MIN_VALUE) {
                    if (this.f17134c) {
                        i12 = this.f17135d;
                    } else {
                        i11 = this.f17135d;
                        i12 = -i11;
                    }
                    iM18895S2 += i12;
                } else if (i10 == this.f17136e - 1) {
                    iM18895S2 = this.f17134c ? m18895S(0) : m18896T(0);
                    if (iM18895S2 != Integer.MAX_VALUE && iM18895S2 != Integer.MIN_VALUE) {
                        if (this.f17134c) {
                            i12 = this.f17135d;
                        } else {
                            i11 = this.f17135d;
                            i12 = -i11;
                        }
                        iM18895S2 += i12;
                    }
                } else {
                    iM18895S2 = this.f17134c ? m18896T(i10 + 1) : m18895S(i10 + 1);
                }
                int i17 = i9 - 1;
                int iM18882P = m18882P(i9, i10, iM18895S2);
                if (z9) {
                    while (true) {
                        if (!this.f17134c) {
                            if (iM18895S2 - iM18882P <= iM18895S) {
                                break;
                            }
                            if (i17 >= 0) {
                            }
                            return true;
                        }
                        if (iM18895S2 + iM18882P >= iM18895S) {
                            break;
                        }
                        if (i17 >= 0 || (!z8 && m18803e(i8))) {
                            return true;
                        }
                        iM18895S2 += this.f17134c ? iM18882P + this.f17135d : (-iM18882P) - this.f17135d;
                        int i18 = i17 - 1;
                        int iM18882P2 = m18882P(i17, i10, iM18895S2);
                        i17 = i18;
                        iM18882P = iM18882P2;
                    }
                } else {
                    z9 = true;
                    iM18895S = this.f17134c ? m18895S(i10) : m18896T(i10);
                }
                i9 = i17;
                i10--;
                z10 = true;
            } else {
                if (z8) {
                    break;
                }
                iM18895S = this.f17134c ? m18807j(true, null) : m18809l(false, null);
                i10 = this.f17136e - 1;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: S */
    int m18895S(int i8) {
        int i9;
        AbstractC3773y0.a aVarMo18814q;
        int i10 = this.f17137f;
        if (i10 < 0) {
            return Integer.MIN_VALUE;
        }
        if (this.f17134c) {
            int iMo18254c = this.f17133b.mo18254c(i10);
            if (mo18814q(this.f17137f).f17141a == i8) {
                return iMo18254c;
            }
            int i11 = this.f17137f;
            do {
                i11++;
                if (i11 <= m18879M()) {
                    aVarMo18814q = mo18814q(i11);
                    iMo18254c += aVarMo18814q.f17185b;
                }
            } while (aVarMo18814q.f17141a != i8);
            return iMo18254c;
        }
        int iMo18254c2 = this.f17133b.mo18254c(this.f17138g);
        AbstractC3773y0.a aVarMo18814q2 = mo18814q(this.f17138g);
        if (aVarMo18814q2.f17141a == i8) {
            i9 = aVarMo18814q2.f17186c;
        } else {
            int i12 = this.f17138g;
            do {
                i12--;
                if (i12 >= m18878L()) {
                    iMo18254c2 -= aVarMo18814q2.f17185b;
                    aVarMo18814q2 = mo18814q(i12);
                }
            } while (aVarMo18814q2.f17141a != i8);
            i9 = aVarMo18814q2.f17186c;
        }
        return iMo18254c2 + i9;
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: T */
    int m18896T(int i8) {
        AbstractC3773y0.a aVarMo18814q;
        int i9;
        int i10 = this.f17137f;
        if (i10 < 0) {
            return Integer.MAX_VALUE;
        }
        if (!this.f17134c) {
            int iMo18254c = this.f17133b.mo18254c(i10);
            if (mo18814q(this.f17137f).f17141a == i8) {
                return iMo18254c;
            }
            int i11 = this.f17137f;
            do {
                i11++;
                if (i11 <= m18879M()) {
                    aVarMo18814q = mo18814q(i11);
                    iMo18254c += aVarMo18814q.f17185b;
                }
            } while (aVarMo18814q.f17141a != i8);
            return iMo18254c;
        }
        int iMo18254c2 = this.f17133b.mo18254c(this.f17138g);
        AbstractC3773y0.a aVarMo18814q2 = mo18814q(this.f17138g);
        if (aVarMo18814q2.f17141a == i8) {
            i9 = aVarMo18814q2.f17186c;
        } else {
            int i12 = this.f17138g;
            do {
                i12--;
                if (i12 >= m18878L()) {
                    iMo18254c2 -= aVarMo18814q2.f17185b;
                    aVarMo18814q2 = mo18814q(i12);
                }
            } while (aVarMo18814q2.f17141a != i8);
            i9 = aVarMo18814q2.f17186c;
        }
        return iMo18254c2 - i9;
        return Integer.MAX_VALUE;
    }

    @Override // androidx.leanback.widget.AbstractC3768w
    /* JADX INFO: renamed from: i */
    public int mo18806i(boolean z8, int i8, int[] iArr) {
        int i9;
        int iMo18254c = this.f17133b.mo18254c(i8);
        AbstractC3773y0.a aVarMo18814q = mo18814q(i8);
        int i10 = aVarMo18814q.f17141a;
        if (this.f17134c) {
            i9 = i10;
            int i11 = i9;
            int i12 = 1;
            int i13 = iMo18254c;
            for (int i14 = i8 + 1; i12 < this.f17136e && i14 <= this.f17138g; i14++) {
                AbstractC3773y0.a aVarMo18814q2 = mo18814q(i14);
                i13 += aVarMo18814q2.f17185b;
                int i15 = aVarMo18814q2.f17141a;
                if (i15 != i11) {
                    i12++;
                    if (!z8 ? i13 >= iMo18254c : i13 <= iMo18254c) {
                        i11 = i15;
                    } else {
                        iMo18254c = i13;
                        i8 = i14;
                        i9 = i15;
                        i11 = i9;
                    }
                }
            }
        } else {
            int i16 = 1;
            int i17 = i10;
            AbstractC3773y0.a aVarMo18814q3 = aVarMo18814q;
            int i18 = iMo18254c;
            iMo18254c = this.f17133b.mo18253b(i8) + iMo18254c;
            i9 = i17;
            for (int i19 = i8 - 1; i16 < this.f17136e && i19 >= this.f17137f; i19--) {
                i18 -= aVarMo18814q3.f17185b;
                aVarMo18814q3 = mo18814q(i19);
                int i20 = aVarMo18814q3.f17141a;
                if (i20 != i17) {
                    i16++;
                    int iMo18253b = this.f17133b.mo18253b(i19) + i18;
                    if (!z8 ? iMo18253b >= iMo18254c : iMo18253b <= iMo18254c) {
                        i17 = i20;
                    } else {
                        iMo18254c = iMo18253b;
                        i8 = i19;
                        i9 = i20;
                        i17 = i9;
                    }
                }
            }
        }
        if (iArr != null) {
            iArr[0] = i9;
            iArr[1] = i8;
        }
        return iMo18254c;
    }

    @Override // androidx.leanback.widget.AbstractC3768w
    /* JADX INFO: renamed from: k */
    public int mo18808k(boolean z8, int i8, int[] iArr) {
        int iMo18253b;
        int iMo18254c = this.f17133b.mo18254c(i8);
        AbstractC3773y0.a aVarMo18814q = mo18814q(i8);
        int i9 = aVarMo18814q.f17141a;
        if (this.f17134c) {
            int i10 = 1;
            iMo18253b = iMo18254c - this.f17133b.mo18253b(i8);
            int i11 = i9;
            for (int i12 = i8 - 1; i10 < this.f17136e && i12 >= this.f17137f; i12--) {
                iMo18254c -= aVarMo18814q.f17185b;
                aVarMo18814q = mo18814q(i12);
                int i13 = aVarMo18814q.f17141a;
                if (i13 != i11) {
                    i10++;
                    int iMo18253b2 = iMo18254c - this.f17133b.mo18253b(i12);
                    if (!z8 ? iMo18253b2 >= iMo18253b : iMo18253b2 <= iMo18253b) {
                        i11 = i13;
                    } else {
                        iMo18253b = iMo18253b2;
                        i8 = i12;
                        i9 = i13;
                        i11 = i9;
                    }
                }
            }
        } else {
            int i14 = i9;
            int i15 = i14;
            int i16 = 1;
            int i17 = iMo18254c;
            for (int i18 = i8 + 1; i16 < this.f17136e && i18 <= this.f17138g; i18++) {
                AbstractC3773y0.a aVarMo18814q2 = mo18814q(i18);
                i17 += aVarMo18814q2.f17185b;
                int i19 = aVarMo18814q2.f17141a;
                if (i19 != i15) {
                    i16++;
                    if (!z8 ? i17 >= iMo18254c : i17 <= iMo18254c) {
                        i15 = i19;
                    } else {
                        iMo18254c = i17;
                        i8 = i18;
                        i14 = i19;
                        i15 = i14;
                    }
                }
            }
            iMo18253b = iMo18254c;
            i9 = i14;
        }
        if (iArr != null) {
            iArr[0] = i9;
            iArr[1] = i8;
        }
        return iMo18253b;
    }
}
