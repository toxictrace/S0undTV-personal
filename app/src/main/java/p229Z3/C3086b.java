package p229Z3;

import p220Y3.C2954a;
import p239a4.AbstractC3259m;

/* JADX INFO: renamed from: Z3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3086b {

    /* JADX INFO: renamed from: a */
    private final int f12776a;

    /* JADX INFO: renamed from: b */
    private final C2954a f12777b;

    /* JADX INFO: renamed from: c */
    private final C2954a.d f12778c;

    /* JADX INFO: renamed from: d */
    private final String f12779d;

    private C3086b(C2954a c2954a, C2954a.d dVar, String str) {
        this.f12777b = c2954a;
        this.f12778c = dVar;
        this.f12779d = str;
        this.f12776a = AbstractC3259m.m14631b(c2954a, dVar, str);
    }

    /* JADX INFO: renamed from: a */
    public static C3086b m14095a(C2954a c2954a, C2954a.d dVar, String str) {
        return new C3086b(c2954a, dVar, str);
    }

    /* JADX INFO: renamed from: b */
    public final String m14096b() {
        return this.f12777b.m13701b();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3086b)) {
            return false;
        }
        C3086b c3086b = (C3086b) obj;
        return AbstractC3259m.m14630a(this.f12777b, c3086b.f12777b) && AbstractC3259m.m14630a(this.f12778c, c3086b.f12778c) && AbstractC3259m.m14630a(this.f12779d, c3086b.f12779d);
    }

    public final int hashCode() {
        return this.f12776a;
    }
}
