package p030D2;

import java.util.Arrays;
import java.util.List;
import p093K2.C1387a;

/* JADX INFO: renamed from: D2.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0323p implements InterfaceC0322o {

    /* JADX INFO: renamed from: a */
    final List f1211a;

    AbstractC0323p(List list) {
        this.f1211a = list;
    }

    @Override // p030D2.InterfaceC0322o
    /* JADX INFO: renamed from: b */
    public List mo1298b() {
        return this.f1211a;
    }

    @Override // p030D2.InterfaceC0322o
    /* JADX INFO: renamed from: c */
    public boolean mo1299c() {
        return this.f1211a.isEmpty() || (this.f1211a.size() == 1 && ((C1387a) this.f1211a.get(0)).m6321i());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.f1211a.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.f1211a.toArray()));
        }
        return sb.toString();
    }
}
