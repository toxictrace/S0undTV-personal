package p163S0;

import java.util.ArrayList;
import java.util.List;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1306f;
import p095K4.AbstractC1415V;
import p095K4.AbstractC1451w;
import p446w1.C7664e;

/* JADX INFO: renamed from: S0.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2316e implements InterfaceC2312a {

    /* JADX INFO: renamed from: b */
    private static final AbstractC1415V f9687b = AbstractC1415V.m6526d().m6530f(new InterfaceC1306f() { // from class: S0.c
        @Override // p086J4.InterfaceC1306f
        public final Object apply(Object obj) {
            return Long.valueOf(((C7664e) obj).f32935b);
        }
    }).m6527a(AbstractC1415V.m6526d().mo6493g().m6530f(new InterfaceC1306f() { // from class: S0.d
        @Override // p086J4.InterfaceC1306f
        public final Object apply(Object obj) {
            return Long.valueOf(((C7664e) obj).f32936c);
        }
    }));

    /* JADX INFO: renamed from: a */
    private final List f9688a = new ArrayList();

    @Override // p163S0.InterfaceC2312a
    /* JADX INFO: renamed from: a */
    public long mo10795a(long j8) {
        long jMin = -9223372036854775807L;
        for (int i8 = 0; i8 < this.f9688a.size(); i8++) {
            long j9 = ((C7664e) this.f9688a.get(i8)).f32935b;
            long j10 = ((C7664e) this.f9688a.get(i8)).f32937d;
            if (j8 < j9) {
                if (jMin != -9223372036854775807L) {
                    jMin = Math.min(jMin, j9);
                    break;
                }
                jMin = j9;
                break;
            }
            if (j8 < j10) {
                jMin = jMin == -9223372036854775807L ? j10 : Math.min(jMin, j10);
            }
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // p163S0.InterfaceC2312a
    /* JADX INFO: renamed from: b */
    public boolean mo10796b(C7664e c7664e, long j8) {
        AbstractC1315o.m5650d(c7664e.f32935b != -9223372036854775807L);
        AbstractC1315o.m5650d(c7664e.f32936c != -9223372036854775807L);
        boolean z8 = c7664e.f32935b <= j8 && j8 < c7664e.f32937d;
        for (int size = this.f9688a.size() - 1; size >= 0; size--) {
            if (c7664e.f32935b >= ((C7664e) this.f9688a.get(size)).f32935b) {
                this.f9688a.add(size + 1, c7664e);
                return z8;
            }
        }
        this.f9688a.add(0, c7664e);
        return z8;
    }

    @Override // p163S0.InterfaceC2312a
    /* JADX INFO: renamed from: c */
    public AbstractC1451w mo10797c(long j8) {
        if (!this.f9688a.isEmpty()) {
            if (j8 >= ((C7664e) this.f9688a.get(0)).f32935b) {
                ArrayList arrayList = new ArrayList();
                for (int i8 = 0; i8 < this.f9688a.size(); i8++) {
                    C7664e c7664e = (C7664e) this.f9688a.get(i8);
                    if (j8 >= c7664e.f32935b && j8 < c7664e.f32937d) {
                        arrayList.add(c7664e);
                    }
                    if (j8 < c7664e.f32935b) {
                        break;
                    }
                }
                AbstractC1451w abstractC1451wM6723J = AbstractC1451w.m6723J(f9687b, arrayList);
                AbstractC1451w.a aVarM6726u = AbstractC1451w.m6726u();
                for (int i9 = 0; i9 < abstractC1451wM6723J.size(); i9++) {
                    aVarM6726u.m6737j(((C7664e) abstractC1451wM6723J.get(i9)).f32934a);
                }
                return aVarM6726u.m6738k();
            }
        }
        return AbstractC1451w.m6715B();
    }

    @Override // p163S0.InterfaceC2312a
    public void clear() {
        this.f9688a.clear();
    }

    @Override // p163S0.InterfaceC2312a
    /* JADX INFO: renamed from: d */
    public long mo10798d(long j8) {
        if (this.f9688a.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j8 < ((C7664e) this.f9688a.get(0)).f32935b) {
            return -9223372036854775807L;
        }
        long jMax = ((C7664e) this.f9688a.get(0)).f32935b;
        for (int i8 = 0; i8 < this.f9688a.size(); i8++) {
            long j9 = ((C7664e) this.f9688a.get(i8)).f32935b;
            long j10 = ((C7664e) this.f9688a.get(i8)).f32937d;
            if (j10 > j8) {
                if (j9 > j8) {
                    break;
                }
                jMax = Math.max(jMax, j9);
            } else {
                jMax = Math.max(jMax, j10);
            }
        }
        return jMax;
    }

    @Override // p163S0.InterfaceC2312a
    /* JADX INFO: renamed from: e */
    public void mo10799e(long j8) {
        int i8 = 0;
        while (i8 < this.f9688a.size()) {
            long j9 = ((C7664e) this.f9688a.get(i8)).f32935b;
            if (j8 > j9 && j8 > ((C7664e) this.f9688a.get(i8)).f32937d) {
                this.f9688a.remove(i8);
                i8--;
            } else if (j8 < j9) {
                return;
            }
            i8++;
        }
    }
}
