package p030D2;

import java.util.List;
import p093K2.C1387a;
import p474z2.AbstractC7977a;
import p474z2.C7986j;
import p474z2.C7987k;

/* JADX INFO: renamed from: D2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0312e implements InterfaceC0322o {

    /* JADX INFO: renamed from: a */
    private final List f1184a;

    public C0312e(List list) {
        this.f1184a = list;
    }

    @Override // p030D2.InterfaceC0322o
    /* JADX INFO: renamed from: a */
    public AbstractC7977a mo1297a() {
        return ((C1387a) this.f1184a.get(0)).m6321i() ? new C7987k(this.f1184a) : new C7986j(this.f1184a);
    }

    @Override // p030D2.InterfaceC0322o
    /* JADX INFO: renamed from: b */
    public List mo1298b() {
        return this.f1184a;
    }

    @Override // p030D2.InterfaceC0322o
    /* JADX INFO: renamed from: c */
    public boolean mo1299c() {
        return this.f1184a.size() == 1 && ((C1387a) this.f1184a.get(0)).m6321i();
    }
}
