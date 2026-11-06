package p462y;

/* JADX INFO: renamed from: y.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C7833g extends C7832f {

    /* JADX INFO: renamed from: m */
    public int f34134m;

    C7833g(AbstractC7842p abstractC7842p) {
        super(abstractC7842p);
        if (abstractC7842p instanceof C7838l) {
            this.f34117e = C7832f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f34117e = C7832f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // p462y.C7832f
    /* JADX INFO: renamed from: d */
    public void mo36552d(int i8) {
        if (this.f34122j) {
            return;
        }
        this.f34122j = true;
        this.f34119g = i8;
        for (InterfaceC7830d interfaceC7830d : this.f34123k) {
            interfaceC7830d.mo36530a(interfaceC7830d);
        }
    }
}
