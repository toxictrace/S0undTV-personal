package p455x1;

import java.util.Collections;
import java.util.List;
import p086J4.AbstractC1315o;
import p446w1.InterfaceC7670k;

/* JADX INFO: renamed from: x1.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7763f implements InterfaceC7670k {

    /* JADX INFO: renamed from: n */
    private final List f33657n;

    public C7763f(List list) {
        this.f33657n = list;
    }

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: b */
    public int mo1059b(long j8) {
        return j8 < 0 ? 0 : -1;
    }

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: f */
    public long mo1060f(int i8) {
        AbstractC1315o.m5650d(i8 == 0);
        return 0L;
    }

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: i */
    public List mo1061i(long j8) {
        return j8 >= 0 ? this.f33657n : Collections.EMPTY_LIST;
    }

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: j */
    public int mo1062j() {
        return 1;
    }
}
