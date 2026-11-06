package p445w0;

import java.util.Map;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: w0.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7658b extends AbstractC7657a {
    /* JADX WARN: Multi-variable type inference failed */
    public C7658b() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // p445w0.AbstractC7657a
    /* JADX INFO: renamed from: a */
    public Object mo35325a(AbstractC7657a.c cVar) {
        AbstractC6232n.m31003e(cVar, "key");
        return m35326b().get(cVar);
    }

    /* JADX INFO: renamed from: c */
    public final void m35327c(AbstractC7657a.c cVar, Object obj) {
        AbstractC6232n.m31003e(cVar, "key");
        m35326b().put(cVar, obj);
    }

    public C7658b(Map map) {
        AbstractC6232n.m31003e(map, "initialExtras");
        m35326b().putAll(map);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7658b(AbstractC7657a abstractC7657a) {
        this(abstractC7657a.m35326b());
        AbstractC6232n.m31003e(abstractC7657a, "initialExtras");
    }

    public /* synthetic */ C7658b(AbstractC7657a abstractC7657a, int i8, AbstractC6226h abstractC6226h) {
        this((i8 & 1) != 0 ? AbstractC7657a.b.f32932c : abstractC7657a);
    }
}
