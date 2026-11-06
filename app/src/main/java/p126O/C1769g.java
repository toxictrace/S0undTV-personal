package p126O;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: O.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1769g extends C1768f {

    /* JADX INFO: renamed from: c */
    private final Object f7810c;

    public C1769g(int i8) {
        super(i8);
        this.f7810c = new Object();
    }

    @Override // p126O.C1768f, p126O.InterfaceC1767e
    /* JADX INFO: renamed from: a */
    public boolean mo8434a(Object obj) {
        boolean zMo8434a;
        AbstractC6232n.m31003e(obj, "instance");
        synchronized (this.f7810c) {
            zMo8434a = super.mo8434a(obj);
        }
        return zMo8434a;
    }

    @Override // p126O.C1768f, p126O.InterfaceC1767e
    /* JADX INFO: renamed from: b */
    public Object mo8435b() {
        Object objMo8435b;
        synchronized (this.f7810c) {
            objMo8435b = super.mo8435b();
        }
        return objMo8435b;
    }
}
