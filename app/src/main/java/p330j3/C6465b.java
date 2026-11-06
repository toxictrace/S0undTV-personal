package p330j3;

/* JADX INFO: renamed from: j3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6465b implements InterfaceC6468e, InterfaceC6467d {

    /* JADX INFO: renamed from: a */
    private final Object f28547a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6468e f28548b;

    /* JADX INFO: renamed from: c */
    private volatile InterfaceC6467d f28549c;

    /* JADX INFO: renamed from: d */
    private volatile InterfaceC6467d f28550d;

    /* JADX INFO: renamed from: e */
    private InterfaceC6468e.a f28551e;

    /* JADX INFO: renamed from: f */
    private InterfaceC6468e.a f28552f;

    public C6465b(Object obj, InterfaceC6468e interfaceC6468e) {
        InterfaceC6468e.a aVar = InterfaceC6468e.a.CLEARED;
        this.f28551e = aVar;
        this.f28552f = aVar;
        this.f28547a = obj;
        this.f28548b = interfaceC6468e;
    }

    /* JADX INFO: renamed from: k */
    private boolean m31711k(InterfaceC6467d interfaceC6467d) {
        InterfaceC6468e.a aVar = this.f28551e;
        InterfaceC6468e.a aVar2 = InterfaceC6468e.a.FAILED;
        if (aVar != aVar2) {
            return interfaceC6467d.equals(this.f28549c);
        }
        if (!interfaceC6467d.equals(this.f28550d)) {
            return false;
        }
        InterfaceC6468e.a aVar3 = this.f28552f;
        return aVar3 == InterfaceC6468e.a.SUCCESS || aVar3 == aVar2;
    }

    /* JADX INFO: renamed from: l */
    private boolean m31712l() {
        InterfaceC6468e interfaceC6468e = this.f28548b;
        return interfaceC6468e == null || interfaceC6468e.mo31719e(this);
    }

    /* JADX INFO: renamed from: m */
    private boolean m31713m() {
        InterfaceC6468e interfaceC6468e = this.f28548b;
        return interfaceC6468e == null || interfaceC6468e.mo31717c(this);
    }

    /* JADX INFO: renamed from: n */
    private boolean m31714n() {
        InterfaceC6468e interfaceC6468e = this.f28548b;
        return interfaceC6468e == null || interfaceC6468e.mo31721g(this);
    }

    @Override // p330j3.InterfaceC6468e, p330j3.InterfaceC6467d
    /* JADX INFO: renamed from: a */
    public boolean mo31715a() {
        boolean z8;
        synchronized (this.f28547a) {
            try {
                z8 = this.f28549c.mo31715a() || this.f28550d.mo31715a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z8;
    }

    @Override // p330j3.InterfaceC6468e
    /* JADX INFO: renamed from: b */
    public void mo31716b(InterfaceC6467d interfaceC6467d) {
        synchronized (this.f28547a) {
            try {
                if (interfaceC6467d.equals(this.f28550d)) {
                    this.f28552f = InterfaceC6468e.a.FAILED;
                    InterfaceC6468e interfaceC6468e = this.f28548b;
                    if (interfaceC6468e != null) {
                        interfaceC6468e.mo31716b(this);
                    }
                    return;
                }
                this.f28551e = InterfaceC6468e.a.FAILED;
                InterfaceC6468e.a aVar = this.f28552f;
                InterfaceC6468e.a aVar2 = InterfaceC6468e.a.RUNNING;
                if (aVar != aVar2) {
                    this.f28552f = aVar2;
                    this.f28550d.mo31722h();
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
        synchronized (this.f28547a) {
            try {
                z8 = m31713m() && m31711k(interfaceC6467d);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z8;
    }

    @Override // p330j3.InterfaceC6467d
    public void clear() {
        synchronized (this.f28547a) {
            try {
                InterfaceC6468e.a aVar = InterfaceC6468e.a.CLEARED;
                this.f28551e = aVar;
                this.f28549c.clear();
                if (this.f28552f != aVar) {
                    this.f28552f = aVar;
                    this.f28550d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p330j3.InterfaceC6467d
    /* JADX INFO: renamed from: d */
    public boolean mo31718d(InterfaceC6467d interfaceC6467d) {
        if (interfaceC6467d instanceof C6465b) {
            C6465b c6465b = (C6465b) interfaceC6467d;
            if (this.f28549c.mo31718d(c6465b.f28549c) && this.f28550d.mo31718d(c6465b.f28550d)) {
                return true;
            }
        }
        return false;
    }

    @Override // p330j3.InterfaceC6468e
    /* JADX INFO: renamed from: e */
    public boolean mo31719e(InterfaceC6467d interfaceC6467d) {
        boolean z8;
        synchronized (this.f28547a) {
            try {
                z8 = m31712l() && interfaceC6467d.equals(this.f28549c);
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
        synchronized (this.f28547a) {
            try {
                InterfaceC6468e.a aVar = this.f28551e;
                InterfaceC6468e.a aVar2 = InterfaceC6468e.a.CLEARED;
                z8 = aVar == aVar2 && this.f28552f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z8;
    }

    @Override // p330j3.InterfaceC6468e
    /* JADX INFO: renamed from: g */
    public boolean mo31721g(InterfaceC6467d interfaceC6467d) {
        boolean zM31714n;
        synchronized (this.f28547a) {
            zM31714n = m31714n();
        }
        return zM31714n;
    }

    @Override // p330j3.InterfaceC6468e
    public InterfaceC6468e getRoot() {
        InterfaceC6468e root;
        synchronized (this.f28547a) {
            try {
                InterfaceC6468e interfaceC6468e = this.f28548b;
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
        synchronized (this.f28547a) {
            try {
                InterfaceC6468e.a aVar = this.f28551e;
                InterfaceC6468e.a aVar2 = InterfaceC6468e.a.RUNNING;
                if (aVar != aVar2) {
                    this.f28551e = aVar2;
                    this.f28549c.mo31722h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p330j3.InterfaceC6467d
    /* JADX INFO: renamed from: i */
    public boolean mo31723i() {
        boolean z8;
        synchronized (this.f28547a) {
            try {
                InterfaceC6468e.a aVar = this.f28551e;
                InterfaceC6468e.a aVar2 = InterfaceC6468e.a.SUCCESS;
                z8 = aVar == aVar2 || this.f28552f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z8;
    }

    @Override // p330j3.InterfaceC6467d
    public boolean isRunning() {
        boolean z8;
        synchronized (this.f28547a) {
            try {
                InterfaceC6468e.a aVar = this.f28551e;
                InterfaceC6468e.a aVar2 = InterfaceC6468e.a.RUNNING;
                z8 = aVar == aVar2 || this.f28552f == aVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z8;
    }

    @Override // p330j3.InterfaceC6468e
    /* JADX INFO: renamed from: j */
    public void mo31724j(InterfaceC6467d interfaceC6467d) {
        synchronized (this.f28547a) {
            try {
                if (interfaceC6467d.equals(this.f28549c)) {
                    this.f28551e = InterfaceC6468e.a.SUCCESS;
                } else if (interfaceC6467d.equals(this.f28550d)) {
                    this.f28552f = InterfaceC6468e.a.SUCCESS;
                }
                InterfaceC6468e interfaceC6468e = this.f28548b;
                if (interfaceC6468e != null) {
                    interfaceC6468e.mo31724j(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public void m31725o(InterfaceC6467d interfaceC6467d, InterfaceC6467d interfaceC6467d2) {
        this.f28549c = interfaceC6467d;
        this.f28550d = interfaceC6467d2;
    }

    @Override // p330j3.InterfaceC6467d
    public void pause() {
        synchronized (this.f28547a) {
            try {
                InterfaceC6468e.a aVar = this.f28551e;
                InterfaceC6468e.a aVar2 = InterfaceC6468e.a.RUNNING;
                if (aVar == aVar2) {
                    this.f28551e = InterfaceC6468e.a.PAUSED;
                    this.f28549c.pause();
                }
                if (this.f28552f == aVar2) {
                    this.f28552f = InterfaceC6468e.a.PAUSED;
                    this.f28550d.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
