package p053F7;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p017B7.InterfaceC0207b;
import p035D7.InterfaceC0368d;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: F7.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0554i extends AbstractC0557l {

    /* JADX INFO: renamed from: c */
    private final InterfaceC0368d f2375c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0554i(InterfaceC0207b interfaceC0207b, InterfaceC0207b interfaceC0207b2) {
        super(interfaceC0207b, interfaceC0207b2, null);
        AbstractC6232n.m31003e(interfaceC0207b, "kSerializer");
        AbstractC6232n.m31003e(interfaceC0207b2, "vSerializer");
        this.f2375c = new C0553h(interfaceC0207b.mo758a(), interfaceC0207b2.mo758a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p053F7.AbstractC0546a
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public LinkedHashMap mo2627p(Map map) {
        AbstractC6232n.m31003e(map, "<this>");
        LinkedHashMap linkedHashMap = map instanceof LinkedHashMap ? (LinkedHashMap) map : null;
        return linkedHashMap == null ? new LinkedHashMap(map) : linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p053F7.AbstractC0546a
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public Map mo2628q(LinkedHashMap linkedHashMap) {
        AbstractC6232n.m31003e(linkedHashMap, "<this>");
        return linkedHashMap;
    }

    @Override // p053F7.AbstractC0557l, p017B7.InterfaceC0207b, p017B7.InterfaceC0210e, p017B7.InterfaceC0206a
    /* JADX INFO: renamed from: a */
    public InterfaceC0368d mo758a() {
        return this.f2375c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p053F7.AbstractC0546a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public LinkedHashMap mo2619f() {
        return new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p053F7.AbstractC0546a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public int mo2620g(LinkedHashMap linkedHashMap) {
        AbstractC6232n.m31003e(linkedHashMap, "<this>");
        return linkedHashMap.size() * 2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p053F7.AbstractC0546a
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void mo2621h(LinkedHashMap linkedHashMap, int i8) {
        AbstractC6232n.m31003e(linkedHashMap, "<this>");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p053F7.AbstractC0546a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Iterator mo2622i(Map map) {
        AbstractC6232n.m31003e(map, "<this>");
        return map.entrySet().iterator();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p053F7.AbstractC0546a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public int mo2623j(Map map) {
        AbstractC6232n.m31003e(map, "<this>");
        return map.size();
    }
}
