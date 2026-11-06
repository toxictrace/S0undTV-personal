package androidx.recyclerview.widget;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import p099L.AbstractC1512t;

/* JADX INFO: renamed from: androidx.recyclerview.widget.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC4115h implements Runnable {

    /* JADX INFO: renamed from: r */
    static final ThreadLocal f19211r = new ThreadLocal();

    /* JADX INFO: renamed from: s */
    static Comparator f19212s = new a();

    /* JADX INFO: renamed from: o */
    long f19214o;

    /* JADX INFO: renamed from: p */
    long f19215p;

    /* JADX INFO: renamed from: n */
    ArrayList f19213n = new ArrayList();

    /* JADX INFO: renamed from: q */
    private final ArrayList f19216q = new ArrayList();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f19224d;
            if ((recyclerView == null) != (cVar2.f19224d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z8 = cVar.f19221a;
            if (z8 != cVar2.f19221a) {
                return z8 ? -1 : 1;
            }
            int i8 = cVar2.f19222b - cVar.f19222b;
            if (i8 != 0) {
                return i8;
            }
            int i9 = cVar.f19223c - cVar2.f19223c;
            if (i9 != 0) {
                return i9;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b implements RecyclerView.AbstractC4092q.c {

        /* JADX INFO: renamed from: a */
        int f19217a;

        /* JADX INFO: renamed from: b */
        int f19218b;

        /* JADX INFO: renamed from: c */
        int[] f19219c;

        /* JADX INFO: renamed from: d */
        int f19220d;

        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q.c
        /* JADX INFO: renamed from: a */
        public void mo21227a(int i8, int i9) {
            if (i8 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i9 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i10 = this.f19220d;
            int i11 = i10 * 2;
            int[] iArr = this.f19219c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f19219c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i11 >= iArr.length) {
                int[] iArr3 = new int[i10 * 4];
                this.f19219c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f19219c;
            iArr4[i11] = i8;
            iArr4[i11 + 1] = i9;
            this.f19220d++;
        }

        /* JADX INFO: renamed from: b */
        void m21535b() {
            int[] iArr = this.f19219c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f19220d = 0;
        }

        /* JADX INFO: renamed from: c */
        void m21536c(RecyclerView recyclerView, boolean z8) {
            this.f19220d = 0;
            int[] iArr = this.f19219c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.AbstractC4092q abstractC4092q = recyclerView.f18810A;
            if (recyclerView.f18888z == null || abstractC4092q == null || !abstractC4092q.m21143A0()) {
                return;
            }
            if (z8) {
                if (!recyclerView.f18872r.m21427p()) {
                    abstractC4092q.mo18238u(recyclerView.f18888z.mo5153m(), this);
                }
            } else if (!recyclerView.m20966w0()) {
                abstractC4092q.mo18234t(this.f19217a, this.f19218b, recyclerView.f18883w0, this);
            }
            int i8 = this.f19220d;
            if (i8 > abstractC4092q.f18985m) {
                abstractC4092q.f18985m = i8;
                abstractC4092q.f18986n = z8;
                recyclerView.f18868p.m21272P();
            }
        }

        /* JADX INFO: renamed from: d */
        boolean m21537d(int i8) {
            if (this.f19219c != null) {
                int i9 = this.f19220d * 2;
                for (int i10 = 0; i10 < i9; i10 += 2) {
                    if (this.f19219c[i10] == i8) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: e */
        void m21538e(int i8, int i9) {
            this.f19217a = i8;
            this.f19218b = i9;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.h$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c {

        /* JADX INFO: renamed from: a */
        public boolean f19221a;

        /* JADX INFO: renamed from: b */
        public int f19222b;

        /* JADX INFO: renamed from: c */
        public int f19223c;

        /* JADX INFO: renamed from: d */
        public RecyclerView f19224d;

        /* JADX INFO: renamed from: e */
        public int f19225e;

        c() {
        }

        /* JADX INFO: renamed from: a */
        public void m21539a() {
            this.f19221a = false;
            this.f19222b = 0;
            this.f19223c = 0;
            this.f19224d = null;
            this.f19225e = 0;
        }
    }

    RunnableC4115h() {
    }

    /* JADX INFO: renamed from: b */
    private void m21524b() {
        c cVar;
        int size = this.f19213n.size();
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            RecyclerView recyclerView = (RecyclerView) this.f19213n.get(i9);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f18881v0.m21536c(recyclerView, false);
                i8 += recyclerView.f18881v0.f19220d;
            }
        }
        this.f19216q.ensureCapacity(i8);
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView2 = (RecyclerView) this.f19213n.get(i11);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.f18881v0;
                int iAbs = Math.abs(bVar.f19217a) + Math.abs(bVar.f19218b);
                for (int i12 = 0; i12 < bVar.f19220d * 2; i12 += 2) {
                    if (i10 >= this.f19216q.size()) {
                        cVar = new c();
                        this.f19216q.add(cVar);
                    } else {
                        cVar = (c) this.f19216q.get(i10);
                    }
                    int[] iArr = bVar.f19219c;
                    int i13 = iArr[i12 + 1];
                    cVar.f19221a = i13 <= iAbs;
                    cVar.f19222b = iAbs;
                    cVar.f19223c = i13;
                    cVar.f19224d = recyclerView2;
                    cVar.f19225e = iArr[i12];
                    i10++;
                }
            }
        }
        Collections.sort(this.f19216q, f19212s);
    }

    /* JADX INFO: renamed from: c */
    private void m21525c(c cVar, long j8) {
        RecyclerView.AbstractC4075F abstractC4075FM21529i = m21529i(cVar.f19224d, cVar.f19225e, cVar.f19221a ? Long.MAX_VALUE : j8);
        if (abstractC4075FM21529i == null || abstractC4075FM21529i.f18937o == null || !abstractC4075FM21529i.m21041u() || abstractC4075FM21529i.m21042v()) {
            return;
        }
        m21528h((RecyclerView) abstractC4075FM21529i.f18937o.get(), j8);
    }

    /* JADX INFO: renamed from: d */
    private void m21526d(long j8) {
        for (int i8 = 0; i8 < this.f19216q.size(); i8++) {
            c cVar = (c) this.f19216q.get(i8);
            if (cVar.f19224d == null) {
                return;
            }
            m21525c(cVar, j8);
            cVar.m21539a();
        }
    }

    /* JADX INFO: renamed from: e */
    static boolean m21527e(RecyclerView recyclerView, int i8) {
        int iM21449j = recyclerView.f18874s.m21449j();
        for (int i9 = 0; i9 < iM21449j; i9++) {
            RecyclerView.AbstractC4075F abstractC4075FM20863o0 = RecyclerView.m20863o0(recyclerView.f18874s.m21448i(i9));
            if (abstractC4075FM20863o0.f18938p == i8 && !abstractC4075FM20863o0.m21042v()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private void m21528h(RecyclerView recyclerView, long j8) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.f18846S && recyclerView.f18874s.m21449j() != 0) {
            recyclerView.m20941j1();
        }
        b bVar = recyclerView.f18881v0;
        bVar.m21536c(recyclerView, true);
        if (bVar.f19220d != 0) {
            try {
                Trace.beginSection(j8 == Long.MAX_VALUE ? "RV Nested Prefetch" : "RV Nested Prefetch forced - needed next frame");
                recyclerView.f18883w0.m20999i(recyclerView.f18888z);
                for (int i8 = 0; i8 < bVar.f19220d * 2; i8 += 2) {
                    m21529i(recyclerView, bVar.f19219c[i8], j8);
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private RecyclerView.AbstractC4075F m21529i(RecyclerView recyclerView, int i8, long j8) {
        if (m21527e(recyclerView, i8)) {
            return null;
        }
        RecyclerView.C4098w c4098w = recyclerView.f18868p;
        if (j8 == Long.MAX_VALUE) {
            try {
                if (AbstractC1512t.m7000c()) {
                    Trace.beginSection("RV Prefetch forced - needed next frame");
                }
            } finally {
                recyclerView.m20923V0(false);
                Trace.endSection();
            }
        }
        recyclerView.m20919T0();
        RecyclerView.AbstractC4075F abstractC4075FM21270N = c4098w.m21270N(i8, false, j8);
        if (abstractC4075FM21270N != null) {
            if (!abstractC4075FM21270N.m21041u() || abstractC4075FM21270N.m21042v()) {
                c4098w.m21275a(abstractC4075FM21270N, false);
            } else {
                c4098w.m21264G(abstractC4075FM21270N.f18936n);
            }
        }
        return abstractC4075FM21270N;
    }

    /* JADX INFO: renamed from: a */
    public void m21530a(RecyclerView recyclerView) {
        if (RecyclerView.f18800S0 && this.f19213n.contains(recyclerView)) {
            throw new IllegalStateException("RecyclerView already present in worker list!");
        }
        this.f19213n.add(recyclerView);
    }

    /* JADX INFO: renamed from: f */
    void m21531f(RecyclerView recyclerView, int i8, int i9) {
        if (recyclerView.isAttachedToWindow()) {
            if (RecyclerView.f18800S0 && !this.f19213n.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            }
            if (this.f19214o == 0) {
                this.f19214o = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        recyclerView.f18881v0.m21538e(i8, i9);
    }

    /* JADX INFO: renamed from: g */
    void m21532g(long j8) {
        m21524b();
        m21526d(j8);
    }

    /* JADX INFO: renamed from: j */
    public void m21533j(RecyclerView recyclerView) {
        boolean zRemove = this.f19213n.remove(recyclerView);
        if (RecyclerView.f18800S0 && !zRemove) {
            throw new IllegalStateException("RecyclerView removal failed!");
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Trace.beginSection("RV Prefetch");
            if (!this.f19213n.isEmpty()) {
                int size = this.f19213n.size();
                long jMax = 0;
                for (int i8 = 0; i8 < size; i8++) {
                    RecyclerView recyclerView = (RecyclerView) this.f19213n.get(i8);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    m21532g(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f19215p);
                }
            }
        } finally {
            this.f19214o = 0L;
            Trace.endSection();
        }
    }
}
