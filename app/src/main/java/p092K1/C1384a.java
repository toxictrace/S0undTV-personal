package p092K1;

import android.graphics.Color;
import android.util.TimingLogger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import p054G.AbstractC0577c;

/* JADX INFO: renamed from: K1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1384a {

    /* JADX INFO: renamed from: g */
    private static final Comparator f5728g = new a();

    /* JADX INFO: renamed from: a */
    final int[] f5729a;

    /* JADX INFO: renamed from: b */
    final int[] f5730b;

    /* JADX INFO: renamed from: c */
    final List f5731c;

    /* JADX INFO: renamed from: e */
    final C1385b.c[] f5733e;

    /* JADX INFO: renamed from: f */
    private final float[] f5734f = new float[3];

    /* JADX INFO: renamed from: d */
    final TimingLogger f5732d = null;

    /* JADX INFO: renamed from: K1.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            return bVar2.m6267g() - bVar.m6267g();
        }
    }

    /* JADX INFO: renamed from: K1.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class b {

        /* JADX INFO: renamed from: a */
        private int f5735a;

        /* JADX INFO: renamed from: b */
        private int f5736b;

        /* JADX INFO: renamed from: c */
        private int f5737c;

        /* JADX INFO: renamed from: d */
        private int f5738d;

        /* JADX INFO: renamed from: e */
        private int f5739e;

        /* JADX INFO: renamed from: f */
        private int f5740f;

        /* JADX INFO: renamed from: g */
        private int f5741g;

        /* JADX INFO: renamed from: h */
        private int f5742h;

        /* JADX INFO: renamed from: i */
        private int f5743i;

        b(int i8, int i9) {
            this.f5735a = i8;
            this.f5736b = i9;
            m6263c();
        }

        /* JADX INFO: renamed from: a */
        final boolean m6261a() {
            return m6265e() > 1;
        }

        /* JADX INFO: renamed from: b */
        final int m6262b() {
            int iM6266f = m6266f();
            C1384a c1384a = C1384a.this;
            int[] iArr = c1384a.f5729a;
            int[] iArr2 = c1384a.f5730b;
            C1384a.m6248e(iArr, iM6266f, this.f5735a, this.f5736b);
            Arrays.sort(iArr, this.f5735a, this.f5736b + 1);
            C1384a.m6248e(iArr, iM6266f, this.f5735a, this.f5736b);
            int i8 = this.f5737c / 2;
            int i9 = this.f5735a;
            int i10 = 0;
            while (true) {
                int i11 = this.f5736b;
                if (i9 > i11) {
                    return this.f5735a;
                }
                i10 += iArr2[iArr[i9]];
                if (i10 >= i8) {
                    return Math.min(i11 - 1, i9);
                }
                i9++;
            }
        }

        /* JADX INFO: renamed from: c */
        final void m6263c() {
            C1384a c1384a = C1384a.this;
            int[] iArr = c1384a.f5729a;
            int[] iArr2 = c1384a.f5730b;
            int i8 = Integer.MAX_VALUE;
            int i9 = Integer.MIN_VALUE;
            int i10 = Integer.MIN_VALUE;
            int i11 = Integer.MIN_VALUE;
            int i12 = 0;
            int i13 = Integer.MAX_VALUE;
            int i14 = Integer.MAX_VALUE;
            for (int i15 = this.f5735a; i15 <= this.f5736b; i15++) {
                int i16 = iArr[i15];
                i12 += iArr2[i16];
                int iM6254k = C1384a.m6254k(i16);
                int iM6253j = C1384a.m6253j(i16);
                int iM6252i = C1384a.m6252i(i16);
                if (iM6254k > i9) {
                    i9 = iM6254k;
                }
                if (iM6254k < i8) {
                    i8 = iM6254k;
                }
                if (iM6253j > i10) {
                    i10 = iM6253j;
                }
                if (iM6253j < i13) {
                    i13 = iM6253j;
                }
                if (iM6252i > i11) {
                    i11 = iM6252i;
                }
                if (iM6252i < i14) {
                    i14 = iM6252i;
                }
            }
            this.f5738d = i8;
            this.f5739e = i9;
            this.f5740f = i13;
            this.f5741g = i10;
            this.f5742h = i14;
            this.f5743i = i11;
            this.f5737c = i12;
        }

        /* JADX INFO: renamed from: d */
        final C1385b.d m6264d() {
            C1384a c1384a = C1384a.this;
            int[] iArr = c1384a.f5729a;
            int[] iArr2 = c1384a.f5730b;
            int iM6254k = 0;
            int i8 = 0;
            int iM6253j = 0;
            int iM6252i = 0;
            for (int i9 = this.f5735a; i9 <= this.f5736b; i9++) {
                int i10 = iArr[i9];
                int i11 = iArr2[i10];
                i8 += i11;
                iM6254k += C1384a.m6254k(i10) * i11;
                iM6253j += C1384a.m6253j(i10) * i11;
                iM6252i += i11 * C1384a.m6252i(i10);
            }
            float f9 = i8;
            return new C1385b.d(C1384a.m6246b(Math.round(iM6254k / f9), Math.round(iM6253j / f9), Math.round(iM6252i / f9)), i8);
        }

        /* JADX INFO: renamed from: e */
        final int m6265e() {
            return (this.f5736b + 1) - this.f5735a;
        }

        /* JADX INFO: renamed from: f */
        final int m6266f() {
            int i8 = this.f5739e - this.f5738d;
            int i9 = this.f5741g - this.f5740f;
            int i10 = this.f5743i - this.f5742h;
            if (i8 < i9 || i8 < i10) {
                return (i9 < i8 || i9 < i10) ? -1 : -2;
            }
            return -3;
        }

        /* JADX INFO: renamed from: g */
        final int m6267g() {
            return ((this.f5739e - this.f5738d) + 1) * ((this.f5741g - this.f5740f) + 1) * ((this.f5743i - this.f5742h) + 1);
        }

        /* JADX INFO: renamed from: h */
        final b m6268h() {
            if (!m6261a()) {
                throw new IllegalStateException("Can not split a box with only 1 color");
            }
            int iM6262b = m6262b();
            b bVar = C1384a.this.new b(iM6262b + 1, this.f5736b);
            this.f5736b = iM6262b;
            m6263c();
            return bVar;
        }
    }

    C1384a(int[] iArr, int i8, C1385b.c[] cVarArr) {
        this.f5733e = cVarArr;
        int[] iArr2 = new int[32768];
        this.f5730b = iArr2;
        for (int i9 = 0; i9 < iArr.length; i9++) {
            int iM6250g = m6250g(iArr[i9]);
            iArr[i9] = iM6250g;
            iArr2[iM6250g] = iArr2[iM6250g] + 1;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < 32768; i11++) {
            if (iArr2[i11] > 0 && m6255l(i11)) {
                iArr2[i11] = 0;
            }
            if (iArr2[i11] > 0) {
                i10++;
            }
        }
        int[] iArr3 = new int[i10];
        this.f5729a = iArr3;
        int i12 = 0;
        for (int i13 = 0; i13 < 32768; i13++) {
            if (iArr2[i13] > 0) {
                iArr3[i12] = i13;
                i12++;
            }
        }
        if (i10 > i8) {
            this.f5731c = m6251h(i8);
            return;
        }
        this.f5731c = new ArrayList();
        for (int i14 = 0; i14 < i10; i14++) {
            int i15 = iArr3[i14];
            this.f5731c.add(new C1385b.d(m6245a(i15), iArr2[i15]));
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m6245a(int i8) {
        return m6246b(m6254k(i8), m6253j(i8), m6252i(i8));
    }

    /* JADX INFO: renamed from: b */
    static int m6246b(int i8, int i9, int i10) {
        return Color.rgb(m6249f(i8, 5, 8), m6249f(i9, 5, 8), m6249f(i10, 5, 8));
    }

    /* JADX INFO: renamed from: c */
    private List m6247c(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            C1385b.d dVarM6264d = ((b) it.next()).m6264d();
            if (!m6257n(dVarM6264d)) {
                arrayList.add(dVarM6264d);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    static void m6248e(int[] iArr, int i8, int i9, int i10) {
        if (i8 == -2) {
            while (i9 <= i10) {
                int i11 = iArr[i9];
                iArr[i9] = m6252i(i11) | (m6253j(i11) << 10) | (m6254k(i11) << 5);
                i9++;
            }
            return;
        }
        if (i8 != -1) {
            return;
        }
        while (i9 <= i10) {
            int i12 = iArr[i9];
            iArr[i9] = m6254k(i12) | (m6252i(i12) << 10) | (m6253j(i12) << 5);
            i9++;
        }
    }

    /* JADX INFO: renamed from: f */
    private static int m6249f(int i8, int i9, int i10) {
        return (i10 > i9 ? i8 << (i10 - i9) : i8 >> (i9 - i10)) & ((1 << i10) - 1);
    }

    /* JADX INFO: renamed from: g */
    private static int m6250g(int i8) {
        return m6249f(Color.blue(i8), 8, 5) | (m6249f(Color.red(i8), 8, 5) << 10) | (m6249f(Color.green(i8), 8, 5) << 5);
    }

    /* JADX INFO: renamed from: h */
    private List m6251h(int i8) {
        PriorityQueue priorityQueue = new PriorityQueue(i8, f5728g);
        priorityQueue.offer(new b(0, this.f5729a.length - 1));
        m6258o(priorityQueue, i8);
        return m6247c(priorityQueue);
    }

    /* JADX INFO: renamed from: i */
    static int m6252i(int i8) {
        return i8 & 31;
    }

    /* JADX INFO: renamed from: j */
    static int m6253j(int i8) {
        return (i8 >> 5) & 31;
    }

    /* JADX INFO: renamed from: k */
    static int m6254k(int i8) {
        return (i8 >> 10) & 31;
    }

    /* JADX INFO: renamed from: l */
    private boolean m6255l(int i8) {
        int iM6245a = m6245a(i8);
        AbstractC0577c.m2709h(iM6245a, this.f5734f);
        return m6256m(iM6245a, this.f5734f);
    }

    /* JADX INFO: renamed from: m */
    private boolean m6256m(int i8, float[] fArr) {
        C1385b.c[] cVarArr = this.f5733e;
        if (cVarArr != null && cVarArr.length > 0) {
            int length = cVarArr.length;
            for (int i9 = 0; i9 < length; i9++) {
                if (!this.f5733e[i9].mo6285a(i8, fArr)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    private boolean m6257n(C1385b.d dVar) {
        return m6256m(dVar.m6293e(), dVar.m6291c());
    }

    /* JADX INFO: renamed from: o */
    private void m6258o(PriorityQueue priorityQueue, int i8) {
        b bVar;
        while (priorityQueue.size() < i8 && (bVar = (b) priorityQueue.poll()) != null && bVar.m6261a()) {
            priorityQueue.offer(bVar.m6268h());
            priorityQueue.offer(bVar);
        }
    }

    /* JADX INFO: renamed from: d */
    List m6259d() {
        return this.f5731c;
    }
}
