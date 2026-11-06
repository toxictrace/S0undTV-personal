package p145Q0;

import androidx.media3.exoplayer.C3916l0;
import java.util.List;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;

/* JADX INFO: renamed from: Q0.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2074i implements InterfaceC2073h0 {

    /* JADX INFO: renamed from: n */
    private final AbstractC1451w f8894n;

    /* JADX INFO: renamed from: o */
    private long f8895o;

    /* JADX INFO: renamed from: Q0.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements InterfaceC2073h0 {

        /* JADX INFO: renamed from: n */
        private final InterfaceC2073h0 f8896n;

        /* JADX INFO: renamed from: o */
        private final AbstractC1451w f8897o;

        public a(InterfaceC2073h0 interfaceC2073h0, List list) {
            this.f8896n = interfaceC2073h0;
            this.f8897o = AbstractC1451w.m6729x(list);
        }

        @Override // p145Q0.InterfaceC2073h0
        /* JADX INFO: renamed from: a */
        public boolean mo9643a(C3916l0 c3916l0) {
            return this.f8896n.mo9643a(c3916l0);
        }

        @Override // p145Q0.InterfaceC2073h0
        /* JADX INFO: renamed from: b */
        public long mo9644b() {
            return this.f8896n.mo9644b();
        }

        @Override // p145Q0.InterfaceC2073h0
        /* JADX INFO: renamed from: c */
        public boolean mo9645c() {
            return this.f8896n.mo9645c();
        }

        @Override // p145Q0.InterfaceC2073h0
        /* JADX INFO: renamed from: d */
        public long mo9646d() {
            return this.f8896n.mo9646d();
        }

        @Override // p145Q0.InterfaceC2073h0
        /* JADX INFO: renamed from: e */
        public void mo9647e(long j8) {
            this.f8896n.mo9647e(j8);
        }

        /* JADX INFO: renamed from: f */
        public AbstractC1451w m9950f() {
            return this.f8897o;
        }
    }

    public C2074i(List list, List list2) {
        AbstractC1451w.a aVarM6726u = AbstractC1451w.m6726u();
        AbstractC1315o.m5650d(list.size() == list2.size());
        for (int i8 = 0; i8 < list.size(); i8++) {
            aVarM6726u.mo6354a(new a((InterfaceC2073h0) list.get(i8), (List) list2.get(i8)));
        }
        this.f8894n = aVarM6726u.m6738k();
        this.f8895o = -9223372036854775807L;
    }

    @Override // p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: a */
    public boolean mo9643a(C3916l0 c3916l0) {
        boolean zMo9643a;
        boolean z8 = false;
        do {
            long jMo9644b = mo9644b();
            if (jMo9644b == Long.MIN_VALUE) {
                return z8;
            }
            zMo9643a = false;
            for (int i8 = 0; i8 < this.f8894n.size(); i8++) {
                long jMo9644b2 = ((a) this.f8894n.get(i8)).mo9644b();
                boolean z9 = jMo9644b2 != Long.MIN_VALUE && jMo9644b2 <= c3916l0.f18056a;
                if (jMo9644b2 == jMo9644b || z9) {
                    zMo9643a |= ((a) this.f8894n.get(i8)).mo9643a(c3916l0);
                }
            }
            z8 |= zMo9643a;
        } while (zMo9643a);
        return z8;
    }

    @Override // p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: b */
    public long mo9644b() {
        long jMin = Long.MAX_VALUE;
        for (int i8 = 0; i8 < this.f8894n.size(); i8++) {
            long jMo9644b = ((a) this.f8894n.get(i8)).mo9644b();
            if (jMo9644b != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jMo9644b);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: c */
    public boolean mo9645c() {
        for (int i8 = 0; i8 < this.f8894n.size(); i8++) {
            if (((a) this.f8894n.get(i8)).mo9645c()) {
                return true;
            }
        }
        return false;
    }

    @Override // p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: d */
    public long mo9646d() {
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        for (int i8 = 0; i8 < this.f8894n.size(); i8++) {
            a aVar = (a) this.f8894n.get(i8);
            long jMo9646d = aVar.mo9646d();
            if ((aVar.m9950f().contains(1) || aVar.m9950f().contains(2) || aVar.m9950f().contains(4)) && jMo9646d != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jMo9646d);
            }
            if (jMo9646d != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jMo9646d);
            }
        }
        if (jMin != Long.MAX_VALUE) {
            this.f8895o = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j8 = this.f8895o;
        return j8 != -9223372036854775807L ? j8 : jMin2;
    }

    @Override // p145Q0.InterfaceC2073h0
    /* JADX INFO: renamed from: e */
    public void mo9647e(long j8) {
        for (int i8 = 0; i8 < this.f8894n.size(); i8++) {
            ((a) this.f8894n.get(i8)).mo9647e(j8);
        }
    }
}
