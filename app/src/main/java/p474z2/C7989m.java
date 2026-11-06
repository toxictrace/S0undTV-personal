package p474z2;

import android.graphics.Path;
import java.util.List;
import p039E2.C0389o;
import p084J2.AbstractC1273l;
import p093K2.C1387a;
import p093K2.C1389c;
import p465y2.InterfaceC7911s;

/* JADX INFO: renamed from: z2.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7989m extends AbstractC7977a {

    /* JADX INFO: renamed from: i */
    private final C0389o f35387i;

    /* JADX INFO: renamed from: j */
    private final Path f35388j;

    /* JADX INFO: renamed from: k */
    private Path f35389k;

    /* JADX INFO: renamed from: l */
    private Path f35390l;

    /* JADX INFO: renamed from: m */
    private List f35391m;

    public C7989m(List list) {
        super(list);
        this.f35387i = new C0389o();
        this.f35388j = new Path();
    }

    @Override // p474z2.AbstractC7977a
    /* JADX INFO: renamed from: p */
    protected boolean mo37438p() {
        List list = this.f35391m;
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // p474z2.AbstractC7977a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Path mo37431i(C1387a c1387a, float f9) {
        C0389o c0389o = (C0389o) c1387a.f5779b;
        C0389o c0389o2 = (C0389o) c1387a.f5780c;
        this.f35387i.m1744c(c0389o, c0389o2 == null ? c0389o : c0389o2, f9);
        C0389o c0389oMo37187b = this.f35387i;
        List list = this.f35391m;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                c0389oMo37187b = ((InterfaceC7911s) this.f35391m.get(size)).mo37187b(c0389oMo37187b);
            }
        }
        AbstractC1273l.m5498h(c0389oMo37187b, this.f35388j);
        if (this.f35354e == null) {
            return this.f35388j;
        }
        if (this.f35389k == null) {
            this.f35389k = new Path();
            this.f35390l = new Path();
        }
        AbstractC1273l.m5498h(c0389o, this.f35389k);
        if (c0389o2 != null) {
            AbstractC1273l.m5498h(c0389o2, this.f35390l);
        }
        C1389c c1389c = this.f35354e;
        float f10 = c1387a.f5784g;
        float fFloatValue = c1387a.f5785h.floatValue();
        Path path = this.f35389k;
        return (Path) c1389c.m6331b(f10, fFloatValue, path, c0389o2 == null ? path : this.f35390l, f9, m37428e(), m37429f());
    }

    /* JADX INFO: renamed from: s */
    public void m37471s(List list) {
        this.f35391m = list;
    }
}
