package p276d8;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.V */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5907V implements InterfaceC5921e0 {

    /* JADX INFO: renamed from: n */
    private final InterfaceC5924g f26377n;

    /* JADX INFO: renamed from: o */
    private final C5920e f26378o;

    /* JADX INFO: renamed from: p */
    private C5911Z f26379p;

    /* JADX INFO: renamed from: q */
    private int f26380q;

    /* JADX INFO: renamed from: r */
    private boolean f26381r;

    /* JADX INFO: renamed from: s */
    private long f26382s;

    public C5907V(InterfaceC5924g interfaceC5924g) {
        AbstractC6232n.m31003e(interfaceC5924g, "upstream");
        this.f26377n = interfaceC5924g;
        C5920e c5920eMo29650d = interfaceC5924g.mo29650d();
        this.f26378o = c5920eMo29650d;
        C5911Z c5911z = c5920eMo29650d.f26420n;
        this.f26379p = c5911z;
        this.f26380q = c5911z != null ? c5911z.f26395b : -1;
    }

    @Override // p276d8.InterfaceC5921e0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f26381r = true;
    }

    @Override // p276d8.InterfaceC5921e0
    /* JADX INFO: renamed from: e */
    public C5923f0 mo6869e() {
        return this.f26377n.mo6869e();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r4.f26395b) goto L15;
     */
    @Override // p276d8.InterfaceC5921e0
    /* JADX INFO: renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long mo6870p(p276d8.C5920e r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            p305g7.AbstractC6232n.m31003e(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L74
            boolean r3 = r8.f26381r
            if (r3 != 0) goto L6c
            d8.Z r3 = r8.f26379p
            if (r3 == 0) goto L2b
            d8.e r4 = r8.f26378o
            d8.Z r4 = r4.f26420n
            if (r3 != r4) goto L23
            int r3 = r8.f26380q
            p305g7.AbstractC6232n.m31000b(r4)
            int r4 = r4.f26395b
            if (r3 != r4) goto L23
            goto L2b
        L23:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            r9.<init>(r10)
            throw r9
        L2b:
            if (r2 != 0) goto L2e
            return r0
        L2e:
            d8.g r0 = r8.f26377n
            long r1 = r8.f26382s
            r3 = 1
            long r1 = r1 + r3
            boolean r0 = r0.mo29632B0(r1)
            if (r0 != 0) goto L3e
            r9 = -1
            return r9
        L3e:
            d8.Z r0 = r8.f26379p
            if (r0 != 0) goto L51
            d8.e r0 = r8.f26378o
            d8.Z r0 = r0.f26420n
            if (r0 == 0) goto L51
            r8.f26379p = r0
            p305g7.AbstractC6232n.m31000b(r0)
            int r0 = r0.f26395b
            r8.f26380q = r0
        L51:
            d8.e r0 = r8.f26378o
            long r0 = r0.size()
            long r2 = r8.f26382s
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r10, r0)
            d8.e r2 = r8.f26378o
            long r4 = r8.f26382s
            r3 = r9
            r2.m29727O(r3, r4, r6)
            long r9 = r8.f26382s
            long r9 = r9 + r6
            r8.f26382s = r9
            return r6
        L6c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            r9.<init>(r10)
            throw r9
        L74:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "byteCount < 0: "
            r9.append(r0)
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p276d8.C5907V.mo6870p(d8.e, long):long");
    }
}
