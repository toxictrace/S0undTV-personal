package p329j2;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6232n;
import p402r2.C7114n;
import p402r2.C7123w;

/* JADX INFO: renamed from: j2.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6412B implements InterfaceC6411A {

    /* JADX INFO: renamed from: b */
    private final Map f28360b = new LinkedHashMap();

    @Override // p329j2.InterfaceC6411A
    /* JADX INFO: renamed from: a */
    public /* synthetic */ C6462y mo31520a(C7123w c7123w) {
        return AbstractC6463z.m31669a(this, c7123w);
    }

    @Override // p329j2.InterfaceC6411A
    /* JADX INFO: renamed from: b */
    public boolean mo31521b(C7114n c7114n) {
        AbstractC6232n.m31003e(c7114n, "id");
        return this.f28360b.containsKey(c7114n);
    }

    @Override // p329j2.InterfaceC6411A
    /* JADX INFO: renamed from: c */
    public C6462y mo31522c(C7114n c7114n) {
        AbstractC6232n.m31003e(c7114n, "id");
        Map map = this.f28360b;
        Object c6462y = map.get(c7114n);
        if (c6462y == null) {
            c6462y = new C6462y(c7114n);
            map.put(c7114n, c6462y);
        }
        return (C6462y) c6462y;
    }

    @Override // p329j2.InterfaceC6411A
    /* JADX INFO: renamed from: d */
    public C6462y mo31523d(C7114n c7114n) {
        AbstractC6232n.m31003e(c7114n, "id");
        return (C6462y) this.f28360b.remove(c7114n);
    }

    @Override // p329j2.InterfaceC6411A
    public List remove(String str) {
        AbstractC6232n.m31003e(str, "workSpecId");
        Map map = this.f28360b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (AbstractC6232n.m30999a(((C7114n) entry.getKey()).m33541b(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            this.f28360b.remove((C7114n) it.next());
        }
        return AbstractC2370p.m11089k0(linkedHashMap.values());
    }
}
