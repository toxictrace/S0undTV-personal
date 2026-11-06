package p020C1;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import p010B0.AbstractC0144e0;
import p446w1.InterfaceC7670k;

/* JADX INFO: renamed from: C1.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C0249h implements InterfaceC7670k {

    /* JADX INFO: renamed from: n */
    private final C0244c f969n;

    /* JADX INFO: renamed from: o */
    private final long[] f970o;

    /* JADX INFO: renamed from: p */
    private final Map f971p;

    /* JADX INFO: renamed from: q */
    private final Map f972q;

    /* JADX INFO: renamed from: r */
    private final Map f973r;

    public C0249h(C0244c c0244c, Map map, Map map2, Map map3) {
        this.f969n = c0244c;
        this.f972q = map2;
        this.f973r = map3;
        this.f971p = map != null ? Collections.unmodifiableMap(map) : Collections.EMPTY_MAP;
        this.f970o = c0244c.m992j();
    }

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: b */
    public int mo1059b(long j8) {
        int iM381d = AbstractC0144e0.m381d(this.f970o, j8, false, false);
        if (iM381d < this.f970o.length) {
            return iM381d;
        }
        return -1;
    }

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: f */
    public long mo1060f(int i8) {
        return this.f970o[i8];
    }

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: i */
    public List mo1061i(long j8) {
        return this.f969n.m991h(j8, this.f971p, this.f972q, this.f973r);
    }

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: j */
    public int mo1062j() {
        return this.f970o.length;
    }
}
