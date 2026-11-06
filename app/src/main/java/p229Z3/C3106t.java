package p229Z3;

/* JADX INFO: renamed from: Z3.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3106t implements ComponentCallbacks2C3088c.a {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C3091e f12826a;

    C3106t(C3091e c3091e) {
        this.f12826a = c3091e;
    }

    @Override // p229Z3.ComponentCallbacks2C3088c.a
    /* JADX INFO: renamed from: a */
    public final void mo10315a(boolean z8) {
        C3091e c3091e = this.f12826a;
        c3091e.f12794A.sendMessage(c3091e.f12794A.obtainMessage(1, Boolean.valueOf(z8)));
    }
}
