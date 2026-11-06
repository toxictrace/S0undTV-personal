package p276d8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6215C;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5933m extends AbstractC5932l {

    /* JADX INFO: renamed from: r */
    private final AbstractC5932l f26472r;

    public AbstractC5933m(AbstractC5932l abstractC5932l) {
        AbstractC6232n.m31003e(abstractC5932l, "delegate");
        this.f26472r = abstractC5932l;
    }

    /* JADX INFO: renamed from: A0 */
    public C5906U m29845A0(C5906U c5906u, String str, String str2) {
        AbstractC6232n.m31003e(c5906u, "path");
        AbstractC6232n.m31003e(str, "functionName");
        AbstractC6232n.m31003e(str2, "parameterName");
        return c5906u;
    }

    /* JADX INFO: renamed from: D0 */
    public C5906U m29846D0(C5906U c5906u, String str) {
        AbstractC6232n.m31003e(c5906u, "path");
        AbstractC6232n.m31003e(str, "functionName");
        return c5906u;
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: J */
    public void mo29803J(C5906U c5906u, boolean z8) {
        AbstractC6232n.m31003e(c5906u, "path");
        this.f26472r.mo29803J(m29845A0(c5906u, "delete", "path"), z8);
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: V */
    public List mo29804V(C5906U c5906u) {
        AbstractC6232n.m31003e(c5906u, "dir");
        List listMo29804V = this.f26472r.mo29804V(m29845A0(c5906u, "list", "dir"));
        ArrayList arrayList = new ArrayList();
        Iterator it = listMo29804V.iterator();
        while (it.hasNext()) {
            arrayList.add(m29846D0((C5906U) it.next(), "list"));
        }
        AbstractC2370p.m11049w(arrayList);
        return arrayList;
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: Y */
    public C5931k mo29559Y(C5906U c5906u) {
        AbstractC6232n.m31003e(c5906u, "path");
        C5931k c5931kMo29559Y = this.f26472r.mo29559Y(m29845A0(c5906u, "metadataOrNull", "path"));
        if (c5931kMo29559Y == null) {
            return null;
        }
        return c5931kMo29559Y.m29834d() == null ? c5931kMo29559Y : C5931k.m29831b(c5931kMo29559Y, false, false, m29846D0(c5931kMo29559Y.m29834d(), "metadataOrNull"), null, null, null, null, null, 251, null);
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: Z */
    public AbstractC5930j mo29805Z(C5906U c5906u) {
        AbstractC6232n.m31003e(c5906u, "file");
        return this.f26472r.mo29805Z(m29845A0(c5906u, "openReadOnly", "file"));
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: b */
    public InterfaceC5917c0 mo29806b(C5906U c5906u, boolean z8) {
        AbstractC6232n.m31003e(c5906u, "file");
        return this.f26472r.mo29806b(m29845A0(c5906u, "appendingSink", "file"), z8);
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: c */
    public void mo29560c(C5906U c5906u, C5906U c5906u2) {
        AbstractC6232n.m31003e(c5906u, "source");
        AbstractC6232n.m31003e(c5906u2, "target");
        this.f26472r.mo29560c(m29845A0(c5906u, "atomicMove", "source"), m29845A0(c5906u2, "atomicMove", "target"));
    }

    @Override // p276d8.AbstractC5932l, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f26472r.close();
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: d0 */
    public AbstractC5930j mo29807d0(C5906U c5906u, boolean z8, boolean z9) {
        AbstractC6232n.m31003e(c5906u, "file");
        return this.f26472r.mo29807d0(m29845A0(c5906u, "openReadWrite", "file"), z8, z9);
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: n */
    public void mo29808n(C5906U c5906u, boolean z8) {
        AbstractC6232n.m31003e(c5906u, "dir");
        this.f26472r.mo29808n(m29845A0(c5906u, "createDirectory", "dir"), z8);
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: n0 */
    public InterfaceC5917c0 mo7942n0(C5906U c5906u, boolean z8) {
        AbstractC6232n.m31003e(c5906u, "file");
        return this.f26472r.mo7942n0(m29845A0(c5906u, "sink", "file"), z8);
    }

    public String toString() {
        return AbstractC6215C.m30953b(getClass()).mo30987b() + '(' + this.f26472r + ')';
    }

    @Override // p276d8.AbstractC5932l
    /* JADX INFO: renamed from: y0 */
    public InterfaceC5921e0 mo29809y0(C5906U c5906u) {
        AbstractC6232n.m31003e(c5906u, "file");
        return this.f26472r.mo29809y0(m29845A0(c5906u, "source", "file"));
    }
}
