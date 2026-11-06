package p415s6;

import java.util.ArrayList;
import java.util.List;
import p141P5.AbstractC1983j;
import p141P5.C1976c;
import p141P5.C1984k;
import p141P5.C1990q;
import p141P5.C1992s;
import p141P5.InterfaceC1988o;
import p141P5.InterfaceC1993t;
import p204W5.C2709m;

/* JADX INFO: renamed from: s6.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7256g implements InterfaceC1993t {

    /* JADX INFO: renamed from: a */
    private InterfaceC1988o f31410a;

    /* JADX INFO: renamed from: b */
    private List f31411b = new ArrayList();

    public C7256g(InterfaceC1988o interfaceC1988o) {
        this.f31410a = interfaceC1988o;
    }

    @Override // p141P5.InterfaceC1993t
    /* JADX INFO: renamed from: a */
    public void mo9452a(C1992s c1992s) {
        this.f31411b.add(c1992s);
    }

    /* JADX INFO: renamed from: b */
    protected C1990q m34046b(C1976c c1976c) {
        this.f31411b.clear();
        try {
            InterfaceC1988o interfaceC1988o = this.f31410a;
            return interfaceC1988o instanceof C1984k ? ((C1984k) interfaceC1988o).m9433d(c1976c) : interfaceC1988o.mo9431a(c1976c);
        } catch (Exception unused) {
            return null;
        } finally {
            this.f31410a.reset();
        }
    }

    /* JADX INFO: renamed from: c */
    public C1990q m34047c(AbstractC1983j abstractC1983j) {
        return m34046b(mo34049e(abstractC1983j));
    }

    /* JADX INFO: renamed from: d */
    public List m34048d() {
        return new ArrayList(this.f31411b);
    }

    /* JADX INFO: renamed from: e */
    protected C1976c mo34049e(AbstractC1983j abstractC1983j) {
        return new C1976c(new C2709m(abstractC1983j));
    }
}
