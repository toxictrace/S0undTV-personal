package p466y3;

import p004A3.InterfaceC0021c;
import p013B3.InterfaceC0183c;
import p305g7.AbstractC6232n;
import p457x3.C7774j;

/* JADX INFO: renamed from: y3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7915b implements InterfaceC7919f {
    @Override // p466y3.InterfaceC7919f
    /* JADX INFO: renamed from: a */
    public float mo37199a(InterfaceC0183c interfaceC0183c, InterfaceC0021c interfaceC0021c) {
        AbstractC6232n.m31003e(interfaceC0183c, "dataSet");
        AbstractC6232n.m31003e(interfaceC0021c, "dataProvider");
        float yChartMax = interfaceC0021c.getYChartMax();
        float yChartMin = interfaceC0021c.getYChartMin();
        C7774j lineData = interfaceC0021c.getLineData();
        if (lineData == null) {
            return 0.0f;
        }
        if (interfaceC0183c.mo695k() > 0.0f && interfaceC0183c.mo700u() < 0.0f) {
            return 0.0f;
        }
        if (lineData.m36055o() > 0.0f) {
            yChartMax = 0.0f;
        }
        if (lineData.m36057q() < 0.0f) {
            yChartMin = 0.0f;
        }
        return interfaceC0183c.mo700u() >= 0.0f ? yChartMin : yChartMax;
    }
}
