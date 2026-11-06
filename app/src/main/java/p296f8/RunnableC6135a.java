package p296f8;

/* JADX INFO: renamed from: f8.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
class RunnableC6135a implements Runnable, InterfaceC6146l {

    /* JADX INFO: renamed from: n */
    private final C6145k f27290n = new C6145k();

    /* JADX INFO: renamed from: o */
    private final C6137c f27291o;

    RunnableC6135a(C6137c c6137c) {
        this.f27291o = c6137c;
    }

    @Override // p296f8.InterfaceC6146l
    /* JADX INFO: renamed from: a */
    public void mo30714a(C6151q c6151q, Object obj) {
        this.f27290n.m30745a(C6144j.m30743a(c6151q, obj));
        this.f27291o.m30726d().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        C6144j c6144jM30746b = this.f27290n.m30746b();
        if (c6144jM30746b == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.f27291o.m30728g(c6144jM30746b);
    }
}
