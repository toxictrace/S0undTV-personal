package p139P3;

import java.util.Map;
import p166S3.InterfaceC2331a;

/* JADX INFO: renamed from: P3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C1949b extends AbstractC1953f {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2331a f8337a;

    /* JADX INFO: renamed from: b */
    private final Map f8338b;

    C1949b(InterfaceC2331a interfaceC2331a, Map map) {
        if (interfaceC2331a == null) {
            throw new NullPointerException("Null clock");
        }
        this.f8337a = interfaceC2331a;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f8338b = map;
    }

    @Override // p139P3.AbstractC1953f
    /* JADX INFO: renamed from: e */
    InterfaceC2331a mo9355e() {
        return this.f8337a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1953f) {
            AbstractC1953f abstractC1953f = (AbstractC1953f) obj;
            if (this.f8337a.equals(abstractC1953f.mo9355e()) && this.f8338b.equals(abstractC1953f.mo9356h())) {
                return true;
            }
        }
        return false;
    }

    @Override // p139P3.AbstractC1953f
    /* JADX INFO: renamed from: h */
    Map mo9356h() {
        return this.f8338b;
    }

    public int hashCode() {
        return ((this.f8337a.hashCode() ^ 1000003) * 1000003) ^ this.f8338b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f8337a + ", values=" + this.f8338b + "}";
    }
}
