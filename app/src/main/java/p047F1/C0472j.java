package p047F1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p001A0.C0003a;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p446w1.InterfaceC7670k;

/* JADX INFO: renamed from: F1.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0472j implements InterfaceC7670k {

    /* JADX INFO: renamed from: n */
    private final List f1922n;

    /* JADX INFO: renamed from: o */
    private final long[] f1923o;

    /* JADX INFO: renamed from: p */
    private final long[] f1924p;

    public C0472j(List list) {
        this.f1922n = Collections.unmodifiableList(new ArrayList(list));
        this.f1923o = new long[list.size() * 2];
        for (int i8 = 0; i8 < list.size(); i8++) {
            C0466d c0466d = (C0466d) list.get(i8);
            int i9 = i8 * 2;
            long[] jArr = this.f1923o;
            jArr[i9] = c0466d.f1893b;
            jArr[i9 + 1] = c0466d.f1894c;
        }
        long[] jArr2 = this.f1923o;
        long[] jArrCopyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.f1924p = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
    }

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: b */
    public int mo1059b(long j8) {
        int iM381d = AbstractC0144e0.m381d(this.f1924p, j8, false, false);
        if (iM381d < this.f1924p.length) {
            return iM381d;
        }
        return -1;
    }

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: f */
    public long mo1060f(int i8) {
        AbstractC1315o.m5650d(i8 >= 0);
        AbstractC1315o.m5650d(i8 < this.f1924p.length);
        return this.f1924p[i8];
    }

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: i */
    public List mo1061i(long j8) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i8 = 0; i8 < this.f1922n.size(); i8++) {
            long[] jArr = this.f1923o;
            int i9 = i8 * 2;
            if (jArr[i9] <= j8 && j8 < jArr[i9 + 1]) {
                C0466d c0466d = (C0466d) this.f1922n.get(i8);
                C0003a c0003a = c0466d.f1892a;
                if (c0003a.f43e == -3.4028235E38f) {
                    arrayList2.add(c0466d);
                } else {
                    arrayList.add(c0003a);
                }
            }
        }
        Collections.sort(arrayList2, new Comparator() { // from class: F1.i
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((C0466d) obj).f1893b, ((C0466d) obj2).f1893b);
            }
        });
        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
            arrayList.add(((C0466d) arrayList2.get(i10)).f1892a.m2a().m11h((-1) - i10, 1).m4a());
        }
        return arrayList;
    }

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: j */
    public int mo1062j() {
        return this.f1924p.length;
    }
}
