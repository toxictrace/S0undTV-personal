package p329j2;

import java.util.List;
import p305g7.AbstractC6232n;
import p402r2.C7114n;
import p402r2.C7123w;

/* JADX INFO: renamed from: j2.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6413C implements InterfaceC6411A {

    /* JADX INFO: renamed from: b */
    private final InterfaceC6411A f28361b;

    /* JADX INFO: renamed from: c */
    private final Object f28362c;

    public C6413C(InterfaceC6411A interfaceC6411A) {
        AbstractC6232n.m31003e(interfaceC6411A, "delegate");
        this.f28361b = interfaceC6411A;
        this.f28362c = new Object();
    }

    @Override // p329j2.InterfaceC6411A
    /* JADX INFO: renamed from: a */
    public /* synthetic */ C6462y mo31520a(C7123w c7123w) {
        return AbstractC6463z.m31669a(this, c7123w);
    }

    @Override // p329j2.InterfaceC6411A
    /* JADX INFO: renamed from: b */
    public boolean mo31521b(C7114n c7114n) {
        boolean zMo31521b;
        AbstractC6232n.m31003e(c7114n, "id");
        synchronized (this.f28362c) {
            zMo31521b = this.f28361b.mo31521b(c7114n);
        }
        return zMo31521b;
    }

    @Override // p329j2.InterfaceC6411A
    /* JADX INFO: renamed from: c */
    public C6462y mo31522c(C7114n c7114n) {
        C6462y c6462yMo31522c;
        AbstractC6232n.m31003e(c7114n, "id");
        synchronized (this.f28362c) {
            c6462yMo31522c = this.f28361b.mo31522c(c7114n);
        }
        return c6462yMo31522c;
    }

    @Override // p329j2.InterfaceC6411A
    /* JADX INFO: renamed from: d */
    public C6462y mo31523d(C7114n c7114n) {
        C6462y c6462yMo31523d;
        AbstractC6232n.m31003e(c7114n, "id");
        synchronized (this.f28362c) {
            c6462yMo31523d = this.f28361b.mo31523d(c7114n);
        }
        return c6462yMo31523d;
    }

    @Override // p329j2.InterfaceC6411A
    public List remove(String str) {
        List listRemove;
        AbstractC6232n.m31003e(str, "workSpecId");
        synchronized (this.f28362c) {
            listRemove = this.f28361b.remove(str);
        }
        return listRemove;
    }
}
