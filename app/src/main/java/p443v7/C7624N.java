package p443v7;

import p205W6.InterfaceC2721i;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: v7.N */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7624N implements InterfaceC2721i.c {

    /* JADX INFO: renamed from: n */
    private final ThreadLocal f32860n;

    public C7624N(ThreadLocal threadLocal) {
        this.f32860n = threadLocal;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7624N) && AbstractC6232n.m30999a(this.f32860n, ((C7624N) obj).f32860n);
    }

    public int hashCode() {
        return this.f32860n.hashCode();
    }

    public String toString() {
        return "ThreadLocalKey(threadLocal=" + this.f32860n + ')';
    }
}
