package p174T2;

import p156R2.InterfaceC2253f;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: T2.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C2447r implements InterfaceC2453x {

    /* JADX INFO: renamed from: n */
    private final boolean f10338n;

    /* JADX INFO: renamed from: o */
    private final boolean f10339o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC2453x f10340p;

    /* JADX INFO: renamed from: q */
    private final a f10341q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC2253f f10342r;

    /* JADX INFO: renamed from: s */
    private int f10343s;

    /* JADX INFO: renamed from: t */
    private boolean f10344t;

    /* JADX INFO: renamed from: T2.r$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo11487a(InterfaceC2253f interfaceC2253f, C2447r c2447r);
    }

    C2447r(InterfaceC2453x interfaceC2453x, boolean z8, boolean z9, InterfaceC2253f interfaceC2253f, a aVar) {
        this.f10340p = (InterfaceC2453x) AbstractC6725k.m32302e(interfaceC2453x);
        this.f10338n = z8;
        this.f10339o = z9;
        this.f10342r = interfaceC2253f;
        this.f10341q = (a) AbstractC6725k.m32302e(aVar);
    }

    /* JADX INFO: renamed from: a */
    synchronized void m11521a() {
        if (this.f10344t) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f10343s++;
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: b */
    public synchronized void mo10139b() {
        if (this.f10343s > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f10344t) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f10344t = true;
        if (this.f10339o) {
            this.f10340p.mo10139b();
        }
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: c */
    public int mo10140c() {
        return this.f10340p.mo10140c();
    }

    @Override // p174T2.InterfaceC2453x
    /* JADX INFO: renamed from: d */
    public Class mo10141d() {
        return this.f10340p.mo10141d();
    }

    /* JADX INFO: renamed from: e */
    InterfaceC2453x m11522e() {
        return this.f10340p;
    }

    /* JADX INFO: renamed from: f */
    boolean m11523f() {
        return this.f10338n;
    }

    /* JADX INFO: renamed from: g */
    void m11524g() {
        boolean z8;
        synchronized (this) {
            int i8 = this.f10343s;
            if (i8 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z8 = true;
            int i9 = i8 - 1;
            this.f10343s = i9;
            if (i9 != 0) {
                z8 = false;
            }
        }
        if (z8) {
            this.f10341q.mo11487a(this.f10342r, this);
        }
    }

    @Override // p174T2.InterfaceC2453x
    public Object get() {
        return this.f10340p.get();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f10338n + ", listener=" + this.f10341q + ", key=" + this.f10342r + ", acquired=" + this.f10343s + ", isRecycled=" + this.f10344t + ", resource=" + this.f10340p + '}';
    }
}
