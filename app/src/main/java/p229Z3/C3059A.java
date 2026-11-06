package p229Z3;

import p211X3.C2837d;
import p239a4.AbstractC3259m;

/* JADX INFO: renamed from: Z3.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3059A {

    /* JADX INFO: renamed from: a */
    private final C3086b f12719a;

    /* JADX INFO: renamed from: b */
    private final C2837d f12720b;

    /* synthetic */ C3059A(C3086b c3086b, C2837d c2837d, AbstractC3112z abstractC3112z) {
        this.f12719a = c3086b;
        this.f12720b = c2837d;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C3059A)) {
            C3059A c3059a = (C3059A) obj;
            if (AbstractC3259m.m14630a(this.f12719a, c3059a.f12719a) && AbstractC3259m.m14630a(this.f12720b, c3059a.f12720b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC3259m.m14631b(this.f12719a, this.f12720b);
    }

    public final String toString() {
        return AbstractC3259m.m14632c(this).m14633a("key", this.f12719a).m14633a("feature", this.f12720b).toString();
    }
}
