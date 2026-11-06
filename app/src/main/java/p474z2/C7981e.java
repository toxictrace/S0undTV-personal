package p474z2;

import java.util.List;
import p039E2.C0378d;
import p093K2.C1387a;

/* JADX INFO: renamed from: z2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7981e extends AbstractC7983g {

    /* JADX INFO: renamed from: i */
    private final C0378d f35374i;

    public C7981e(List list) {
        super(list);
        int iMax = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            C0378d c0378d = (C0378d) ((C1387a) list.get(i8)).f5779b;
            if (c0378d != null) {
                iMax = Math.max(iMax, c0378d.m1681f());
            }
        }
        this.f35374i = new C0378d(new float[iMax], new int[iMax]);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p474z2.AbstractC7977a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C0378d mo37431i(C1387a c1387a, float f9) {
        this.f35374i.m1682g((C0378d) c1387a.f5779b, (C0378d) c1387a.f5780c, f9);
        return this.f35374i;
    }
}
