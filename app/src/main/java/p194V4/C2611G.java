package p194V4;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p414s5.InterfaceC7248c;
import p432u5.InterfaceC7432a;
import p432u5.InterfaceC7433b;

/* JADX INFO: renamed from: V4.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2611G implements InterfaceC2616e {

    /* JADX INFO: renamed from: a */
    private final Set f11058a;

    /* JADX INFO: renamed from: b */
    private final Set f11059b;

    /* JADX INFO: renamed from: c */
    private final Set f11060c;

    /* JADX INFO: renamed from: d */
    private final Set f11061d;

    /* JADX INFO: renamed from: e */
    private final Set f11062e;

    /* JADX INFO: renamed from: f */
    private final Set f11063f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC2616e f11064g;

    /* JADX INFO: renamed from: V4.G$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a implements InterfaceC7248c {

        /* JADX INFO: renamed from: a */
        private final Set f11065a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC7248c f11066b;

        public a(Set set, InterfaceC7248c interfaceC7248c) {
            this.f11065a = set;
            this.f11066b = interfaceC7248c;
        }
    }

    C2611G(C2614c c2614c, InterfaceC2616e interfaceC2616e) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (C2629r c2629r : c2614c.m12332g()) {
            if (c2629r.m12402e()) {
                if (c2629r.m12404g()) {
                    hashSet4.add(c2629r.m12400c());
                } else {
                    hashSet.add(c2629r.m12400c());
                }
            } else if (c2629r.m12401d()) {
                hashSet3.add(c2629r.m12400c());
            } else if (c2629r.m12404g()) {
                hashSet5.add(c2629r.m12400c());
            } else {
                hashSet2.add(c2629r.m12400c());
            }
        }
        if (!c2614c.m12336k().isEmpty()) {
            hashSet.add(C2610F.m12313b(InterfaceC7248c.class));
        }
        this.f11058a = Collections.unmodifiableSet(hashSet);
        this.f11059b = Collections.unmodifiableSet(hashSet2);
        this.f11060c = Collections.unmodifiableSet(hashSet3);
        this.f11061d = Collections.unmodifiableSet(hashSet4);
        this.f11062e = Collections.unmodifiableSet(hashSet5);
        this.f11063f = c2614c.m12336k();
        this.f11064g = interfaceC2616e;
    }

    @Override // p194V4.InterfaceC2616e
    /* JADX INFO: renamed from: a */
    public Object mo12314a(Class cls) {
        if (!this.f11058a.contains(C2610F.m12313b(cls))) {
            throw new C2631t(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        Object objMo12314a = this.f11064g.mo12314a(cls);
        return !cls.equals(InterfaceC7248c.class) ? objMo12314a : new a(this.f11063f, (InterfaceC7248c) objMo12314a);
    }

    @Override // p194V4.InterfaceC2616e
    /* JADX INFO: renamed from: b */
    public Set mo12315b(C2610F c2610f) {
        if (this.f11061d.contains(c2610f)) {
            return this.f11064g.mo12315b(c2610f);
        }
        throw new C2631t(String.format("Attempting to request an undeclared dependency Set<%s>.", c2610f));
    }

    @Override // p194V4.InterfaceC2616e
    /* JADX INFO: renamed from: c */
    public InterfaceC7433b mo12316c(C2610F c2610f) {
        if (this.f11059b.contains(c2610f)) {
            return this.f11064g.mo12316c(c2610f);
        }
        throw new C2631t(String.format("Attempting to request an undeclared dependency Provider<%s>.", c2610f));
    }

    @Override // p194V4.InterfaceC2616e
    /* JADX INFO: renamed from: d */
    public InterfaceC7433b mo12317d(Class cls) {
        return mo12316c(C2610F.m12313b(cls));
    }

    @Override // p194V4.InterfaceC2616e
    /* JADX INFO: renamed from: e */
    public InterfaceC7432a mo12318e(C2610F c2610f) {
        if (this.f11060c.contains(c2610f)) {
            return this.f11064g.mo12318e(c2610f);
        }
        throw new C2631t(String.format("Attempting to request an undeclared dependency Deferred<%s>.", c2610f));
    }

    @Override // p194V4.InterfaceC2616e
    /* JADX INFO: renamed from: f */
    public InterfaceC7433b mo12319f(C2610F c2610f) {
        if (this.f11062e.contains(c2610f)) {
            return this.f11064g.mo12319f(c2610f);
        }
        throw new C2631t(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", c2610f));
    }

    @Override // p194V4.InterfaceC2616e
    /* JADX INFO: renamed from: g */
    public /* synthetic */ Set mo12320g(Class cls) {
        return AbstractC2615d.m12355f(this, cls);
    }

    @Override // p194V4.InterfaceC2616e
    /* JADX INFO: renamed from: h */
    public Object mo12321h(C2610F c2610f) {
        if (this.f11058a.contains(c2610f)) {
            return this.f11064g.mo12321h(c2610f);
        }
        throw new C2631t(String.format("Attempting to request an undeclared dependency %s.", c2610f));
    }

    @Override // p194V4.InterfaceC2616e
    /* JADX INFO: renamed from: i */
    public InterfaceC7432a mo12322i(Class cls) {
        return mo12318e(C2610F.m12313b(cls));
    }
}
