package p053F7;

import java.util.Iterator;
import java.util.Map;
import p017B7.InterfaceC0207b;
import p035D7.AbstractC0367c;
import p035D7.InterfaceC0368d;
import p044E7.InterfaceC0432c;
import p044E7.InterfaceC0433d;
import p044E7.InterfaceC0435f;
import p169S6.AbstractC2345G;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;
import p352l7.C6581a;

/* JADX INFO: renamed from: F7.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0557l extends AbstractC0546a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0207b f2382a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0207b f2383b;

    public /* synthetic */ AbstractC0557l(InterfaceC0207b interfaceC0207b, InterfaceC0207b interfaceC0207b2, AbstractC6226h abstractC6226h) {
        this(interfaceC0207b, interfaceC0207b2);
    }

    @Override // p017B7.InterfaceC0207b, p017B7.InterfaceC0210e, p017B7.InterfaceC0206a
    /* JADX INFO: renamed from: a */
    public abstract InterfaceC0368d mo758a();

    @Override // p017B7.InterfaceC0210e
    /* JADX INFO: renamed from: b */
    public void mo761b(InterfaceC0435f interfaceC0435f, Object obj) {
        AbstractC6232n.m31003e(interfaceC0435f, "encoder");
        int iMo2623j = mo2623j(obj);
        InterfaceC0368d interfaceC0368dMo758a = mo758a();
        InterfaceC0433d interfaceC0433dMo1955d = interfaceC0435f.mo1955d(interfaceC0368dMo758a, iMo2623j);
        Iterator itMo2622i = mo2622i(obj);
        int i8 = 0;
        while (itMo2622i.hasNext()) {
            Map.Entry entry = (Map.Entry) itMo2622i.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i9 = i8 + 1;
            interfaceC0433dMo1955d.mo1960l(mo758a(), i8, m2651r(), key);
            i8 += 2;
            interfaceC0433dMo1955d.mo1960l(mo758a(), i9, m2652s(), value);
        }
        interfaceC0433dMo1955d.mo1973b(interfaceC0368dMo758a);
    }

    /* JADX INFO: renamed from: r */
    public final InterfaceC0207b m2651r() {
        return this.f2382a;
    }

    /* JADX INFO: renamed from: s */
    public final InterfaceC0207b m2652s() {
        return this.f2383b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p053F7.AbstractC0546a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final void mo2625l(InterfaceC0432c interfaceC0432c, Map map, int i8, int i9) {
        AbstractC6232n.m31003e(interfaceC0432c, "decoder");
        AbstractC6232n.m31003e(map, "builder");
        if (i9 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        C6581a c6581aJ = AbstractC6584d.m32096j(AbstractC6584d.m32097k(0, i9 * 2), 2);
        int iM32078b = c6581aJ.m32078b();
        int iM32079d = c6581aJ.m32079d();
        int iM32080e = c6581aJ.m32080e();
        if ((iM32080e <= 0 || iM32078b > iM32079d) && (iM32080e >= 0 || iM32079d > iM32078b)) {
            return;
        }
        while (true) {
            mo2626m(interfaceC0432c, i8 + iM32078b, map, false);
            if (iM32078b == iM32079d) {
                return;
            } else {
                iM32078b += iM32080e;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p053F7.AbstractC0546a
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final void mo2626m(InterfaceC0432c interfaceC0432c, int i8, Map map, boolean z8) {
        int iMo1969p;
        AbstractC6232n.m31003e(interfaceC0432c, "decoder");
        AbstractC6232n.m31003e(map, "builder");
        Object objM1972c = InterfaceC0432c.a.m1972c(interfaceC0432c, mo758a(), i8, this.f2382a, null, 8, null);
        if (z8) {
            iMo1969p = interfaceC0432c.mo1969p(mo758a());
            if (iMo1969p != i8 + 1) {
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + i8 + ", returned index for value: " + iMo1969p).toString());
            }
        } else {
            iMo1969p = i8 + 1;
        }
        int i9 = iMo1969p;
        map.put(objM1972c, (!map.containsKey(objM1972c) || (this.f2383b.mo758a().mo1627e() instanceof AbstractC0367c)) ? InterfaceC0432c.a.m1972c(interfaceC0432c, mo758a(), i9, this.f2383b, null, 8, null) : interfaceC0432c.mo1953q(mo758a(), i9, this.f2383b, AbstractC2345G.m10925j(map, objM1972c)));
    }

    private AbstractC0557l(InterfaceC0207b interfaceC0207b, InterfaceC0207b interfaceC0207b2) {
        super(null);
        this.f2382a = interfaceC0207b;
        this.f2383b = interfaceC0207b2;
    }
}
