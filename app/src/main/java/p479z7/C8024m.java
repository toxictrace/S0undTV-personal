package p479z7;

import java.util.concurrent.atomic.AtomicReferenceArray;
import p205W6.InterfaceC2721i;
import p443v7.AbstractC7612B;

/* JADX INFO: renamed from: z7.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C8024m extends AbstractC7612B {

    /* JADX INFO: renamed from: e */
    private final /* synthetic */ AtomicReferenceArray f35526e;

    public C8024m(long j8, C8024m c8024m, int i8) {
        super(j8, c8024m, i8);
        this.f35526e = new AtomicReferenceArray(AbstractC8023l.f35525f);
    }

    @Override // p443v7.AbstractC7612B
    /* JADX INFO: renamed from: r */
    public int mo34278r() {
        return AbstractC8023l.f35525f;
    }

    @Override // p443v7.AbstractC7612B
    /* JADX INFO: renamed from: s */
    public void mo34279s(int i8, Throwable th, InterfaceC2721i interfaceC2721i) {
        m37622v().set(i8, AbstractC8023l.f35524e);
        m35177t();
    }

    public String toString() {
        return "SemaphoreSegment[id=" + this.f32847c + ", hashCode=" + hashCode() + ']';
    }

    /* JADX INFO: renamed from: v */
    public final /* synthetic */ AtomicReferenceArray m37622v() {
        return this.f35526e;
    }
}
