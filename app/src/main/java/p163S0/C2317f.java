package p163S0;

import java.util.ArrayList;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1399E;
import p095K4.AbstractC1451w;
import p446w1.C7664e;

/* JADX INFO: renamed from: S0.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2317f implements InterfaceC2312a {

    /* JADX INFO: renamed from: a */
    private final ArrayList f9689a = new ArrayList();

    /* JADX INFO: renamed from: f */
    private int m10803f(long j8) {
        for (int i8 = 0; i8 < this.f9689a.size(); i8++) {
            if (j8 < ((C7664e) this.f9689a.get(i8)).f32935b) {
                return i8;
            }
        }
        return this.f9689a.size();
    }

    @Override // p163S0.InterfaceC2312a
    /* JADX INFO: renamed from: a */
    public long mo10795a(long j8) {
        if (this.f9689a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j8 < ((C7664e) this.f9689a.get(0)).f32935b) {
            return ((C7664e) this.f9689a.get(0)).f32935b;
        }
        for (int i8 = 1; i8 < this.f9689a.size(); i8++) {
            C7664e c7664e = (C7664e) this.f9689a.get(i8);
            if (j8 < c7664e.f32935b) {
                long j9 = ((C7664e) this.f9689a.get(i8 - 1)).f32937d;
                return (j9 == -9223372036854775807L || j9 <= j8 || j9 >= c7664e.f32935b) ? c7664e.f32935b : j9;
            }
        }
        long j10 = ((C7664e) AbstractC1399E.m6385d(this.f9689a)).f32937d;
        if (j10 == -9223372036854775807L || j8 >= j10) {
            return Long.MIN_VALUE;
        }
        return j10;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // p163S0.InterfaceC2312a
    /* JADX INFO: renamed from: b */
    public boolean mo10796b(C7664e c7664e, long j8) {
        boolean z8;
        AbstractC1315o.m5650d(c7664e.f32935b != -9223372036854775807L);
        if (c7664e.f32935b <= j8) {
            long j9 = c7664e.f32937d;
            if (j9 == -9223372036854775807L || j8 < j9) {
                z8 = true;
            } else {
                z8 = false;
            }
        } else {
            z8 = false;
        }
        for (int size = this.f9689a.size() - 1; size >= 0; size--) {
            if (c7664e.f32935b >= ((C7664e) this.f9689a.get(size)).f32935b) {
                this.f9689a.add(size + 1, c7664e);
                return z8;
            }
            if (((C7664e) this.f9689a.get(size)).f32935b <= j8) {
                z8 = false;
            }
        }
        this.f9689a.add(0, c7664e);
        return z8;
    }

    @Override // p163S0.InterfaceC2312a
    /* JADX INFO: renamed from: c */
    public AbstractC1451w mo10797c(long j8) {
        int iM10803f = m10803f(j8);
        if (iM10803f == 0) {
            return AbstractC1451w.m6715B();
        }
        C7664e c7664e = (C7664e) this.f9689a.get(iM10803f - 1);
        long j9 = c7664e.f32937d;
        return (j9 == -9223372036854775807L || j8 < j9) ? c7664e.f32934a : AbstractC1451w.m6715B();
    }

    @Override // p163S0.InterfaceC2312a
    public void clear() {
        this.f9689a.clear();
    }

    @Override // p163S0.InterfaceC2312a
    /* JADX INFO: renamed from: d */
    public long mo10798d(long j8) {
        if (this.f9689a.isEmpty() || j8 < ((C7664e) this.f9689a.get(0)).f32935b) {
            return -9223372036854775807L;
        }
        for (int i8 = 1; i8 < this.f9689a.size(); i8++) {
            long j9 = ((C7664e) this.f9689a.get(i8)).f32935b;
            if (j8 == j9) {
                return j9;
            }
            if (j8 < j9) {
                C7664e c7664e = (C7664e) this.f9689a.get(i8 - 1);
                long j10 = c7664e.f32937d;
                return (j10 == -9223372036854775807L || j10 > j8) ? c7664e.f32935b : j10;
            }
        }
        C7664e c7664e2 = (C7664e) AbstractC1399E.m6385d(this.f9689a);
        long j11 = c7664e2.f32937d;
        return (j11 == -9223372036854775807L || j8 < j11) ? c7664e2.f32935b : j11;
    }

    @Override // p163S0.InterfaceC2312a
    /* JADX INFO: renamed from: e */
    public void mo10799e(long j8) {
        int iM10803f = m10803f(j8);
        if (iM10803f == 0) {
            return;
        }
        long j9 = ((C7664e) this.f9689a.get(iM10803f - 1)).f32937d;
        if (j9 == -9223372036854775807L || j9 >= j8) {
            iM10803f--;
        }
        this.f9689a.subList(0, iM10803f).clear();
    }
}
