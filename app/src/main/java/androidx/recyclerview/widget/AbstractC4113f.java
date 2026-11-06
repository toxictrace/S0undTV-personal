package androidx.recyclerview.widget;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4113f {

    /* JADX INFO: renamed from: a */
    private static final Comparator f19150a = new a();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            return dVar.f19153a - dVar2.f19153a;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public abstract boolean mo5195a(int i8, int i9);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo5196b(int i8, int i9);

        /* JADX INFO: renamed from: c */
        public abstract Object mo5197c(int i8, int i9);

        /* JADX INFO: renamed from: d */
        public abstract int mo5198d();

        /* JADX INFO: renamed from: e */
        public abstract int mo5199e();
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c {

        /* JADX INFO: renamed from: a */
        private final int[] f19151a;

        /* JADX INFO: renamed from: b */
        private final int f19152b;

        c(int i8) {
            int[] iArr = new int[i8];
            this.f19151a = iArr;
            this.f19152b = iArr.length / 2;
        }

        /* JADX INFO: renamed from: a */
        int[] m21486a() {
            return this.f19151a;
        }

        /* JADX INFO: renamed from: b */
        int m21487b(int i8) {
            return this.f19151a[i8 + this.f19152b];
        }

        /* JADX INFO: renamed from: c */
        void m21488c(int i8, int i9) {
            this.f19151a[i8 + this.f19152b] = i9;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class d {

        /* JADX INFO: renamed from: a */
        public final int f19153a;

        /* JADX INFO: renamed from: b */
        public final int f19154b;

        /* JADX INFO: renamed from: c */
        public final int f19155c;

        d(int i8, int i9, int i10) {
            this.f19153a = i8;
            this.f19154b = i9;
            this.f19155c = i10;
        }

        /* JADX INFO: renamed from: a */
        int m21489a() {
            return this.f19153a + this.f19155c;
        }

        /* JADX INFO: renamed from: b */
        int m21490b() {
            return this.f19154b + this.f19155c;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class e {

        /* JADX INFO: renamed from: a */
        private final List f19156a;

        /* JADX INFO: renamed from: b */
        private final int[] f19157b;

        /* JADX INFO: renamed from: c */
        private final int[] f19158c;

        /* JADX INFO: renamed from: d */
        private final b f19159d;

        /* JADX INFO: renamed from: e */
        private final int f19160e;

        /* JADX INFO: renamed from: f */
        private final int f19161f;

        /* JADX INFO: renamed from: g */
        private final boolean f19162g;

        e(b bVar, List list, int[] iArr, int[] iArr2, boolean z8) {
            this.f19156a = list;
            this.f19157b = iArr;
            this.f19158c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f19159d = bVar;
            this.f19160e = bVar.mo5199e();
            this.f19161f = bVar.mo5198d();
            this.f19162g = z8;
            m21491a();
            m21493e();
        }

        /* JADX INFO: renamed from: a */
        private void m21491a() {
            d dVar = this.f19156a.isEmpty() ? null : (d) this.f19156a.get(0);
            if (dVar == null || dVar.f19153a != 0 || dVar.f19154b != 0) {
                this.f19156a.add(0, new d(0, 0, 0));
            }
            this.f19156a.add(new d(this.f19160e, this.f19161f, 0));
        }

        /* JADX INFO: renamed from: d */
        private void m21492d(int i8) {
            int size = this.f19156a.size();
            int iM21490b = 0;
            for (int i9 = 0; i9 < size; i9++) {
                d dVar = (d) this.f19156a.get(i9);
                while (iM21490b < dVar.f19154b) {
                    if (this.f19158c[iM21490b] == 0 && this.f19159d.mo5196b(i8, iM21490b)) {
                        int i10 = this.f19159d.mo5195a(i8, iM21490b) ? 8 : 4;
                        this.f19157b[i8] = (iM21490b << 4) | i10;
                        this.f19158c[iM21490b] = (i8 << 4) | i10;
                        return;
                    }
                    iM21490b++;
                }
                iM21490b = dVar.m21490b();
            }
        }

        /* JADX INFO: renamed from: e */
        private void m21493e() {
            for (d dVar : this.f19156a) {
                for (int i8 = 0; i8 < dVar.f19155c; i8++) {
                    int i9 = dVar.f19153a + i8;
                    int i10 = dVar.f19154b + i8;
                    int i11 = this.f19159d.mo5195a(i9, i10) ? 1 : 2;
                    this.f19157b[i9] = (i10 << 4) | i11;
                    this.f19158c[i10] = (i9 << 4) | i11;
                }
            }
            if (this.f19162g) {
                m21494f();
            }
        }

        /* JADX INFO: renamed from: f */
        private void m21494f() {
            int iM21489a = 0;
            for (d dVar : this.f19156a) {
                while (iM21489a < dVar.f19153a) {
                    if (this.f19157b[iM21489a] == 0) {
                        m21492d(iM21489a);
                    }
                    iM21489a++;
                }
                iM21489a = dVar.m21489a();
            }
        }

        /* JADX INFO: renamed from: g */
        private static f m21495g(Collection collection, int i8, boolean z8) {
            f fVar;
            Iterator it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    fVar = null;
                    break;
                }
                fVar = (f) it.next();
                if (fVar.f19163a == i8 && fVar.f19165c == z8) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                f fVar2 = (f) it.next();
                if (z8) {
                    fVar2.f19164b--;
                } else {
                    fVar2.f19164b++;
                }
            }
            return fVar;
        }

        /* JADX INFO: renamed from: b */
        public void m21496b(InterfaceC4118k interfaceC4118k) {
            int i8;
            C4110c c4110c = interfaceC4118k instanceof C4110c ? (C4110c) interfaceC4118k : new C4110c(interfaceC4118k);
            int i9 = this.f19160e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i10 = this.f19160e;
            int i11 = this.f19161f;
            for (int size = this.f19156a.size() - 1; size >= 0; size--) {
                d dVar = (d) this.f19156a.get(size);
                int iM21489a = dVar.m21489a();
                int iM21490b = dVar.m21490b();
                while (true) {
                    if (i10 <= iM21489a) {
                        break;
                    }
                    i10--;
                    int i12 = this.f19157b[i10];
                    if ((i12 & 12) != 0) {
                        int i13 = i12 >> 4;
                        f fVarM21495g = m21495g(arrayDeque, i13, false);
                        if (fVarM21495g != null) {
                            int i14 = (i9 - fVarM21495g.f19164b) - 1;
                            c4110c.mo5200a(i10, i14);
                            if ((i12 & 4) != 0) {
                                c4110c.mo5203d(i14, 1, this.f19159d.mo5197c(i10, i13));
                            }
                        } else {
                            arrayDeque.add(new f(i10, (i9 - i10) - 1, true));
                        }
                    } else {
                        c4110c.mo5202c(i10, 1);
                        i9--;
                    }
                }
                while (i11 > iM21490b) {
                    i11--;
                    int i15 = this.f19158c[i11];
                    if ((i15 & 12) != 0) {
                        int i16 = i15 >> 4;
                        f fVarM21495g2 = m21495g(arrayDeque, i16, true);
                        if (fVarM21495g2 == null) {
                            arrayDeque.add(new f(i11, i9 - i10, false));
                        } else {
                            c4110c.mo5200a((i9 - fVarM21495g2.f19164b) - 1, i10);
                            if ((i15 & 4) != 0) {
                                c4110c.mo5203d(i10, 1, this.f19159d.mo5197c(i16, i11));
                            }
                        }
                    } else {
                        c4110c.mo5201b(i10, 1);
                        i9++;
                    }
                }
                int i17 = dVar.f19153a;
                int i18 = dVar.f19154b;
                for (i8 = 0; i8 < dVar.f19155c; i8++) {
                    if ((this.f19157b[i17] & 15) == 2) {
                        c4110c.mo5203d(i17, 1, this.f19159d.mo5197c(i17, i18));
                    }
                    i17++;
                    i18++;
                }
                i10 = dVar.f19153a;
                i11 = dVar.f19154b;
            }
            c4110c.m21437e();
        }

        /* JADX INFO: renamed from: c */
        public void m21497c(RecyclerView.AbstractC4083h abstractC4083h) {
            m21496b(new C4109b(abstractC4083h));
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class f {

        /* JADX INFO: renamed from: a */
        int f19163a;

        /* JADX INFO: renamed from: b */
        int f19164b;

        /* JADX INFO: renamed from: c */
        boolean f19165c;

        f(int i8, int i9, boolean z8) {
            this.f19163a = i8;
            this.f19164b = i9;
            this.f19165c = z8;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class g {

        /* JADX INFO: renamed from: a */
        int f19166a;

        /* JADX INFO: renamed from: b */
        int f19167b;

        /* JADX INFO: renamed from: c */
        int f19168c;

        /* JADX INFO: renamed from: d */
        int f19169d;

        public g() {
        }

        /* JADX INFO: renamed from: a */
        int m21498a() {
            return this.f19169d - this.f19168c;
        }

        /* JADX INFO: renamed from: b */
        int m21499b() {
            return this.f19167b - this.f19166a;
        }

        public g(int i8, int i9, int i10, int i11) {
            this.f19166a = i8;
            this.f19167b = i9;
            this.f19168c = i10;
            this.f19169d = i11;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class h {

        /* JADX INFO: renamed from: a */
        public int f19170a;

        /* JADX INFO: renamed from: b */
        public int f19171b;

        /* JADX INFO: renamed from: c */
        public int f19172c;

        /* JADX INFO: renamed from: d */
        public int f19173d;

        /* JADX INFO: renamed from: e */
        public boolean f19174e;

        h() {
        }

        /* JADX INFO: renamed from: a */
        int m21500a() {
            return Math.min(this.f19172c - this.f19170a, this.f19173d - this.f19171b);
        }

        /* JADX INFO: renamed from: b */
        boolean m21501b() {
            return this.f19173d - this.f19171b != this.f19172c - this.f19170a;
        }

        /* JADX INFO: renamed from: c */
        boolean m21502c() {
            return this.f19173d - this.f19171b > this.f19172c - this.f19170a;
        }

        /* JADX INFO: renamed from: d */
        d m21503d() {
            if (!m21501b()) {
                int i8 = this.f19170a;
                return new d(i8, this.f19171b, this.f19172c - i8);
            }
            if (this.f19174e) {
                return new d(this.f19170a, this.f19171b, m21500a());
            }
            return m21502c() ? new d(this.f19170a, this.f19171b + 1, m21500a()) : new d(this.f19170a + 1, this.f19171b, m21500a());
        }
    }

    /* JADX INFO: renamed from: a */
    private static h m21480a(g gVar, b bVar, c cVar, c cVar2, int i8) {
        int iM21487b;
        int i9;
        int i10;
        boolean z8 = (gVar.m21499b() - gVar.m21498a()) % 2 == 0;
        int iM21499b = gVar.m21499b() - gVar.m21498a();
        int i11 = -i8;
        for (int i12 = i11; i12 <= i8; i12 += 2) {
            if (i12 == i11 || (i12 != i8 && cVar2.m21487b(i12 + 1) < cVar2.m21487b(i12 - 1))) {
                iM21487b = cVar2.m21487b(i12 + 1);
                i9 = iM21487b;
            } else {
                iM21487b = cVar2.m21487b(i12 - 1);
                i9 = iM21487b - 1;
            }
            int i13 = gVar.f19169d - ((gVar.f19167b - i9) - i12);
            int i14 = (i8 == 0 || i9 != iM21487b) ? i13 : i13 + 1;
            while (i9 > gVar.f19166a && i13 > gVar.f19168c && bVar.mo5196b(i9 - 1, i13 - 1)) {
                i9--;
                i13--;
            }
            cVar2.m21488c(i12, i9);
            if (z8 && (i10 = iM21499b - i12) >= i11 && i10 <= i8 && cVar.m21487b(i10) >= i9) {
                h hVar = new h();
                hVar.f19170a = i9;
                hVar.f19171b = i13;
                hVar.f19172c = iM21487b;
                hVar.f19173d = i14;
                hVar.f19174e = true;
                return hVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static e m21481b(b bVar) {
        return m21482c(bVar, true);
    }

    /* JADX INFO: renamed from: c */
    public static e m21482c(b bVar, boolean z8) {
        int iMo5199e = bVar.mo5199e();
        int iMo5198d = bVar.mo5198d();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new g(0, iMo5199e, 0, iMo5198d));
        int i8 = ((((iMo5199e + iMo5198d) + 1) / 2) * 2) + 1;
        c cVar = new c(i8);
        c cVar2 = new c(i8);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            g gVar = (g) arrayList2.remove(arrayList2.size() - 1);
            h hVarM21484e = m21484e(gVar, bVar, cVar, cVar2);
            if (hVarM21484e != null) {
                if (hVarM21484e.m21500a() > 0) {
                    arrayList.add(hVarM21484e.m21503d());
                }
                g gVar2 = arrayList3.isEmpty() ? new g() : (g) arrayList3.remove(arrayList3.size() - 1);
                gVar2.f19166a = gVar.f19166a;
                gVar2.f19168c = gVar.f19168c;
                gVar2.f19167b = hVarM21484e.f19170a;
                gVar2.f19169d = hVarM21484e.f19171b;
                arrayList2.add(gVar2);
                gVar.f19167b = gVar.f19167b;
                gVar.f19169d = gVar.f19169d;
                gVar.f19166a = hVarM21484e.f19172c;
                gVar.f19168c = hVarM21484e.f19173d;
                arrayList2.add(gVar);
            } else {
                arrayList3.add(gVar);
            }
        }
        Collections.sort(arrayList, f19150a);
        return new e(bVar, arrayList, cVar.m21486a(), cVar2.m21486a(), z8);
    }

    /* JADX INFO: renamed from: d */
    private static h m21483d(g gVar, b bVar, c cVar, c cVar2, int i8) {
        int iM21487b;
        int i9;
        int i10;
        boolean z8 = Math.abs(gVar.m21499b() - gVar.m21498a()) % 2 == 1;
        int iM21499b = gVar.m21499b() - gVar.m21498a();
        int i11 = -i8;
        for (int i12 = i11; i12 <= i8; i12 += 2) {
            if (i12 == i11 || (i12 != i8 && cVar.m21487b(i12 + 1) > cVar.m21487b(i12 - 1))) {
                iM21487b = cVar.m21487b(i12 + 1);
                i9 = iM21487b;
            } else {
                iM21487b = cVar.m21487b(i12 - 1);
                i9 = iM21487b + 1;
            }
            int i13 = (gVar.f19168c + (i9 - gVar.f19166a)) - i12;
            int i14 = (i8 == 0 || i9 != iM21487b) ? i13 : i13 - 1;
            while (i9 < gVar.f19167b && i13 < gVar.f19169d && bVar.mo5196b(i9, i13)) {
                i9++;
                i13++;
            }
            cVar.m21488c(i12, i9);
            if (z8 && (i10 = iM21499b - i12) >= i11 + 1 && i10 <= i8 - 1 && cVar2.m21487b(i10) <= i9) {
                h hVar = new h();
                hVar.f19170a = iM21487b;
                hVar.f19171b = i14;
                hVar.f19172c = i9;
                hVar.f19173d = i13;
                hVar.f19174e = false;
                return hVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static h m21484e(g gVar, b bVar, c cVar, c cVar2) {
        if (gVar.m21499b() >= 1 && gVar.m21498a() >= 1) {
            int iM21499b = ((gVar.m21499b() + gVar.m21498a()) + 1) / 2;
            cVar.m21488c(1, gVar.f19166a);
            cVar2.m21488c(1, gVar.f19167b);
            for (int i8 = 0; i8 < iM21499b; i8++) {
                h hVarM21483d = m21483d(gVar, bVar, cVar, cVar2, i8);
                if (hVarM21483d != null) {
                    return hVarM21483d;
                }
                h hVarM21480a = m21480a(gVar, bVar, cVar, cVar2, i8);
                if (hVarM21480a != null) {
                    return hVarM21480a;
                }
            }
        }
        return null;
    }
}
