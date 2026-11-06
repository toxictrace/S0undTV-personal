package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4119l {

    /* JADX INFO: renamed from: a */
    final a f19243a;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo21418a(C4108a.b bVar);

        /* JADX INFO: renamed from: b */
        C4108a.b mo21419b(int i8, int i9, int i10, Object obj);
    }

    C4119l(a aVar) {
        this.f19243a = aVar;
    }

    /* JADX INFO: renamed from: a */
    private int m21551a(List list) {
        boolean z8 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((C4108a.b) list.get(size)).f19082a != 8) {
                z8 = true;
            } else if (z8) {
                return size;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    private void m21552c(List list, int i8, C4108a.b bVar, int i9, C4108a.b bVar2) {
        int i10 = bVar.f19085d;
        int i11 = bVar2.f19083b;
        int i12 = i10 < i11 ? -1 : 0;
        int i13 = bVar.f19083b;
        if (i13 < i11) {
            i12++;
        }
        if (i11 <= i13) {
            bVar.f19083b = i13 + bVar2.f19085d;
        }
        int i14 = bVar2.f19083b;
        if (i14 <= i10) {
            bVar.f19085d = i10 + bVar2.f19085d;
        }
        bVar2.f19083b = i14 + i12;
        list.set(i8, bVar2);
        list.set(i9, bVar);
    }

    /* JADX INFO: renamed from: d */
    private void m21553d(List list, int i8, int i9) {
        C4108a.b bVar = (C4108a.b) list.get(i8);
        C4108a.b bVar2 = (C4108a.b) list.get(i9);
        int i10 = bVar2.f19082a;
        if (i10 == 1) {
            m21552c(list, i8, bVar, i9, bVar2);
        } else if (i10 == 2) {
            m21555e(list, i8, bVar, i9, bVar2);
        } else {
            if (i10 != 4) {
                return;
            }
            m21556f(list, i8, bVar, i9, bVar2);
        }
    }

    /* JADX INFO: renamed from: b */
    void m21554b(List list) {
        while (true) {
            int iM21551a = m21551a(list);
            if (iM21551a == -1) {
                return;
            } else {
                m21553d(list, iM21551a, iM21551a + 1);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    void m21555e(List list, int i8, C4108a.b bVar, int i9, C4108a.b bVar2) {
        boolean z8;
        int i10 = bVar.f19083b;
        int i11 = bVar.f19085d;
        boolean z9 = false;
        if (i10 < i11) {
            if (bVar2.f19083b == i10 && bVar2.f19085d == i11 - i10) {
                z8 = false;
                z9 = true;
            } else {
                z8 = false;
            }
        } else if (bVar2.f19083b == i11 + 1 && bVar2.f19085d == i10 - i11) {
            z8 = true;
            z9 = true;
        } else {
            z8 = true;
        }
        int i12 = bVar2.f19083b;
        if (i11 < i12) {
            bVar2.f19083b = i12 - 1;
        } else {
            int i13 = bVar2.f19085d;
            if (i11 < i12 + i13) {
                bVar2.f19085d = i13 - 1;
                bVar.f19082a = 2;
                bVar.f19085d = 1;
                if (bVar2.f19085d == 0) {
                    list.remove(i9);
                    this.f19243a.mo21418a(bVar2);
                    return;
                }
                return;
            }
        }
        int i14 = bVar.f19083b;
        int i15 = bVar2.f19083b;
        C4108a.b bVarMo21419b = null;
        if (i14 <= i15) {
            bVar2.f19083b = i15 + 1;
        } else {
            int i16 = bVar2.f19085d;
            if (i14 < i15 + i16) {
                bVarMo21419b = this.f19243a.mo21419b(2, i14 + 1, (i15 + i16) - i14, null);
                bVar2.f19085d = bVar.f19083b - bVar2.f19083b;
            }
        }
        if (z9) {
            list.set(i8, bVar2);
            list.remove(i9);
            this.f19243a.mo21418a(bVar);
            return;
        }
        if (z8) {
            if (bVarMo21419b != null) {
                int i17 = bVar.f19083b;
                if (i17 > bVarMo21419b.f19083b) {
                    bVar.f19083b = i17 - bVarMo21419b.f19085d;
                }
                int i18 = bVar.f19085d;
                if (i18 > bVarMo21419b.f19083b) {
                    bVar.f19085d = i18 - bVarMo21419b.f19085d;
                }
            }
            int i19 = bVar.f19083b;
            if (i19 > bVar2.f19083b) {
                bVar.f19083b = i19 - bVar2.f19085d;
            }
            int i20 = bVar.f19085d;
            if (i20 > bVar2.f19083b) {
                bVar.f19085d = i20 - bVar2.f19085d;
            }
        } else {
            if (bVarMo21419b != null) {
                int i21 = bVar.f19083b;
                if (i21 >= bVarMo21419b.f19083b) {
                    bVar.f19083b = i21 - bVarMo21419b.f19085d;
                }
                int i22 = bVar.f19085d;
                if (i22 >= bVarMo21419b.f19083b) {
                    bVar.f19085d = i22 - bVarMo21419b.f19085d;
                }
            }
            int i23 = bVar.f19083b;
            if (i23 >= bVar2.f19083b) {
                bVar.f19083b = i23 - bVar2.f19085d;
            }
            int i24 = bVar.f19085d;
            if (i24 >= bVar2.f19083b) {
                bVar.f19085d = i24 - bVar2.f19085d;
            }
        }
        list.set(i8, bVar2);
        if (bVar.f19083b != bVar.f19085d) {
            list.set(i9, bVar);
        } else {
            list.remove(i9);
        }
        if (bVarMo21419b != null) {
            list.add(i8, bVarMo21419b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    void m21556f(List list, int i8, C4108a.b bVar, int i9, C4108a.b bVar2) {
        C4108a.b bVarMo21419b;
        int i10;
        int i11;
        int i12;
        int i13 = bVar.f19085d;
        int i14 = bVar2.f19083b;
        C4108a.b bVarMo21419b2 = null;
        if (i13 >= i14) {
            int i15 = bVar2.f19085d;
            if (i13 < i14 + i15) {
                bVar2.f19085d = i15 - 1;
                bVarMo21419b = this.f19243a.mo21419b(4, bVar.f19083b, 1, bVar2.f19084c);
            }
            i10 = bVar.f19083b;
            i11 = bVar2.f19083b;
            if (i10 <= i11) {
                bVar2.f19083b = i11 + 1;
            } else {
                i12 = bVar2.f19085d;
                if (i10 < i11 + i12) {
                    int i16 = (i11 + i12) - i10;
                    bVarMo21419b2 = this.f19243a.mo21419b(4, i10 + 1, i16, bVar2.f19084c);
                    bVar2.f19085d -= i16;
                }
            }
            list.set(i9, bVar);
            if (bVar2.f19085d > 0) {
                list.set(i8, bVar2);
            } else {
                list.remove(i8);
                this.f19243a.mo21418a(bVar2);
            }
            if (bVarMo21419b != null) {
                list.add(i8, bVarMo21419b);
            }
            if (bVarMo21419b2 != null) {
                list.add(i8, bVarMo21419b2);
            }
        }
        bVar2.f19083b = i14 - 1;
        bVarMo21419b = null;
        i10 = bVar.f19083b;
        i11 = bVar2.f19083b;
        if (i10 <= i11) {
            bVar2.f19083b = i11 + 1;
        } else {
            i12 = bVar2.f19085d;
            if (i10 < i11 + i12) {
                int i17 = (i11 + i12) - i10;
                bVarMo21419b2 = this.f19243a.mo21419b(4, i10 + 1, i17, bVar2.f19084c);
                bVar2.f19085d -= i17;
            }
        }
        list.set(i9, bVar);
        if (bVar2.f19085d > 0) {
            list.set(i8, bVar2);
        } else {
            list.remove(i8);
            this.f19243a.mo21418a(bVar2);
        }
        if (bVarMo21419b != null) {
            list.add(i8, bVarMo21419b);
        }
        if (bVarMo21419b2 != null) {
            list.add(i8, bVarMo21419b2);
        }
    }
}
