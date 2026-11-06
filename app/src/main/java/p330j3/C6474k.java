package p330j3;

/* JADX INFO: renamed from: j3.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6474k implements InterfaceC6468e, InterfaceC6467d {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6468e f28611a;

    /* JADX INFO: renamed from: b */
    private final Object f28612b;

    /* JADX INFO: renamed from: c */
    private volatile InterfaceC6467d f28613c;

    /* JADX INFO: renamed from: d */
    private volatile InterfaceC6467d f28614d;

    /* JADX INFO: renamed from: e */
    private InterfaceC6468e.a f28615e;

    /* JADX INFO: renamed from: f */
    private InterfaceC6468e.a f28616f;

    /* JADX INFO: renamed from: g */
    private boolean f28617g;

    public C6474k(Object obj, InterfaceC6468e interfaceC6468e) {
        InterfaceC6468e.a aVar = InterfaceC6468e.a.CLEARED;
        this.f28615e = aVar;
        this.f28616f = aVar;
        this.f28612b = obj;
        this.f28611a = interfaceC6468e;
    }

    /* JADX INFO: renamed from: k */
    private boolean m31762k() {
        InterfaceC6468e interfaceC6468e = this.f28611a;
        return interfaceC6468e == null || interfaceC6468e.mo31719e(this);
    }

    /* JADX INFO: renamed from: l */
    private boolean m31763l() {
        InterfaceC6468e interfaceC6468e = this.f28611a;
        return interfaceC6468e == null || interfaceC6468e.mo31717c(this);
    }

    /* JADX INFO: renamed from: m */
    private boolean m31764m() {
        InterfaceC6468e interfaceC6468e = this.f28611a;
        return interfaceC6468e == null || interfaceC6468e.mo31721g(this);
    }

    @Override // p330j3.InterfaceC6468e, p330j3.InterfaceC6467d
    /* JADX INFO: renamed from: a */
    public boolean mo31715a() {
        boolean z8;
        synchronized (this.f28612b) {
            try {
                z8 = this.f28614d.mo31715a() || this.f28613c.mo31715a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z8;
    }

    @Override // p330j3.InterfaceC6468e
    /* JADX INFO: renamed from: b */
    public void mo31716b(InterfaceC6467d interfaceC6467d) {
        synchronized (this.f28612b) {
            try {
                if (!interfaceC6467d.equals(this.f28613c)) {
                    this.f28616f = InterfaceC6468e.a.FAILED;
                    return;
                }
                this.f28615e = InterfaceC6468e.a.FAILED;
                InterfaceC6468e interfaceC6468e = this.f28611a;
                if (interfaceC6468e != null) {
                    interfaceC6468e.mo31716b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p330j3.InterfaceC6468e
    /* JADX INFO: renamed from: c */
    public boolean mo31717c(InterfaceC6467d interfaceC6467d) {
        boolean z8;
        synchronized (this.f28612b) {
            try {
                z8 = m31763l() && interfaceC6467d.equals(this.f28613c) && !mo31715a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z8;
    }

    @Override // p330j3.InterfaceC6467d
    public void clear() {
        synchronized (this.f28612b) {
            this.f28617g = false;
            InterfaceC6468e.a aVar = InterfaceC6468e.a.CLEARED;
            this.f28615e = aVar;
            this.f28616f = aVar;
            this.f28614d.clear();
            this.f28613c.clear();
        }
    }

    @Override // p330j3.InterfaceC6467d
    /* JADX INFO: renamed from: d */
    public boolean mo31718d(InterfaceC6467d interfaceC6467d) {
        if (interfaceC6467d instanceof C6474k) {
            C6474k c6474k = (C6474k) interfaceC6467d;
            if (this.f28613c != null ? this.f28613c.mo31718d(c6474k.f28613c) : c6474k.f28613c == null) {
                if (this.f28614d == null) {
                    if (c6474k.f28614d == null) {
                        return true;
                    }
                } else if (this.f28614d.mo31718d(c6474k.f28614d)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p330j3.InterfaceC6468e
    /* JADX INFO: renamed from: e */
    public boolean mo31719e(InterfaceC6467d interfaceC6467d) {
        boolean z8;
        synchronized (this.f28612b) {
            try {
                z8 = m31762k() && interfaceC6467d.equals(this.f28613c) && this.f28615e != InterfaceC6468e.a.PAUSED;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z8;
    }

    @Override // p330j3.InterfaceC6467d
    /* JADX INFO: renamed from: f */
    public boolean mo31720f() {
        boolean z8;
        synchronized (this.f28612b) {
            z8 = this.f28615e == InterfaceC6468e.a.CLEARED;
        }
        return z8;
    }

    @Override // p330j3.InterfaceC6468e
    /* JADX INFO: renamed from: g */
    public boolean mo31721g(InterfaceC6467d interfaceC6467d) {
        boolean z8;
        synchronized (this.f28612b) {
            try {
                z8 = m31764m() && (interfaceC6467d.equals(this.f28613c) || this.f28615e != InterfaceC6468e.a.SUCCESS);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z8;
    }

    @Override // p330j3.InterfaceC6468e
    public InterfaceC6468e getRoot() {
        InterfaceC6468e root;
        synchronized (this.f28612b) {
            try {
                InterfaceC6468e interfaceC6468e = this.f28611a;
                root = interfaceC6468e != null ? interfaceC6468e.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // p330j3.InterfaceC6467d
    /* JADX INFO: renamed from: h */
    public void mo31722h() {
        synchronized (this.f28612b) {
            try {
                this.f28617g = true;
                try {
                    if (this.f28615e != InterfaceC6468e.a.SUCCESS) {
                        InterfaceC6468e.a aVar = this.f28616f;
                        InterfaceC6468e.a aVar2 = InterfaceC6468e.a.RUNNING;
                        if (aVar != aVar2) {
                            this.f28616f = aVar2;
                            this.f28614d.mo31722h();
                        }
                    }
                    if (this.f28617g) {
                        InterfaceC6468e.a aVar3 = this.f28615e;
                        InterfaceC6468e.a aVar4 = InterfaceC6468e.a.RUNNING;
                        if (aVar3 != aVar4) {
                            this.f28615e = aVar4;
                            this.f28613c.mo31722h();
                        }
                    }
                    this.f28617g = false;
                } catch (Throwable th) {
                    this.f28617g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p330j3.InterfaceC6467d
    /* JADX INFO: renamed from: i */
    public boolean mo31723i() {
        boolean z8;
        synchronized (this.f28612b) {
            z8 = this.f28615e == InterfaceC6468e.a.SUCCESS;
        }
        return z8;
    }

    @Override // p330j3.InterfaceC6467d
    public boolean isRunning() {
        boolean z8;
        synchronized (this.f28612b) {
            z8 = this.f28615e == InterfaceC6468e.a.RUNNING;
        }
        return z8;
    }

    @Override // p330j3.InterfaceC6468e
    /* JADX INFO: renamed from: j */
    public void mo31724j(InterfaceC6467d interfaceC6467d) {
        synchronized (this.f28612b) {
            try {
                if (interfaceC6467d.equals(this.f28614d)) {
                    this.f28616f = InterfaceC6468e.a.SUCCESS;
                    return;
                }
                this.f28615e = InterfaceC6468e.a.SUCCESS;
                InterfaceC6468e interfaceC6468e = this.f28611a;
                if (interfaceC6468e != null) {
                    interfaceC6468e.mo31724j(this);
                }
                if (!this.f28616f.m31727f()) {
                    this.f28614d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m31765n(InterfaceC6467d interfaceC6467d, InterfaceC6467d interfaceC6467d2) {
        this.f28613c = interfaceC6467d;
        this.f28614d = interfaceC6467d2;
    }

    @Override // p330j3.InterfaceC6467d
    public void pause() {
        synchronized (this.f28612b) {
            try {
                if (!this.f28616f.m31727f()) {
                    this.f28616f = InterfaceC6468e.a.PAUSED;
                    this.f28614d.pause();
                }
                if (!this.f28615e.m31727f()) {
                    this.f28615e = InterfaceC6468e.a.PAUSED;
                    this.f28613c.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
