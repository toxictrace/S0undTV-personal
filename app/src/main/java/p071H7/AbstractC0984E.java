package p071H7;

import p035D7.AbstractC0365a;
import p035D7.AbstractC0366b;
import p035D7.AbstractC0367c;
import p035D7.AbstractC0370f;
import p035D7.AbstractC0371g;
import p035D7.InterfaceC0368d;
import p062G7.AbstractC0739b;
import p080I7.AbstractC1179b;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: H7.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0984E {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC0368d m4269a(InterfaceC0368d interfaceC0368d, AbstractC1179b abstractC1179b) {
        InterfaceC0368d interfaceC0368dM4269a;
        AbstractC6232n.m31003e(interfaceC0368d, "<this>");
        AbstractC6232n.m31003e(abstractC1179b, "module");
        if (!AbstractC6232n.m30999a(interfaceC0368d.mo1627e(), AbstractC0370f.a.f1427a)) {
            return interfaceC0368d.mo1630h() ? m4269a(interfaceC0368d.mo1632j(0), abstractC1179b) : interfaceC0368d;
        }
        InterfaceC0368d interfaceC0368dM1623b = AbstractC0365a.m1623b(abstractC1179b, interfaceC0368d);
        return (interfaceC0368dM1623b == null || (interfaceC0368dM4269a = m4269a(interfaceC0368dM1623b, abstractC1179b)) == null) ? interfaceC0368d : interfaceC0368dM4269a;
    }

    /* JADX INFO: renamed from: b */
    public static final EnumC0983D m4270b(AbstractC0739b abstractC0739b, InterfaceC0368d interfaceC0368d) {
        AbstractC6232n.m31003e(abstractC0739b, "<this>");
        AbstractC6232n.m31003e(interfaceC0368d, "desc");
        AbstractC0370f abstractC0370fMo1627e = interfaceC0368d.mo1627e();
        if (abstractC0370fMo1627e instanceof AbstractC0366b) {
            return EnumC0983D.POLY_OBJ;
        }
        if (AbstractC6232n.m30999a(abstractC0370fMo1627e, AbstractC0371g.b.f1430a)) {
            return EnumC0983D.LIST;
        }
        if (!AbstractC6232n.m30999a(abstractC0370fMo1627e, AbstractC0371g.c.f1431a)) {
            return EnumC0983D.OBJ;
        }
        InterfaceC0368d interfaceC0368dM4269a = m4269a(interfaceC0368d.mo1632j(0), abstractC0739b.m3488d());
        AbstractC0370f abstractC0370fMo1627e2 = interfaceC0368dM4269a.mo1627e();
        if ((abstractC0370fMo1627e2 instanceof AbstractC0367c) || AbstractC6232n.m30999a(abstractC0370fMo1627e2, AbstractC0370f.b.f1428a)) {
            return EnumC0983D.MAP;
        }
        if (abstractC0739b.m3487c().m3492c()) {
            return EnumC0983D.LIST;
        }
        throw AbstractC1001q.m4349b(interfaceC0368dM4269a);
    }
}
