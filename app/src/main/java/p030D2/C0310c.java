package p030D2;

import java.util.Arrays;
import java.util.List;
import p039E2.C0378d;
import p093K2.C1387a;
import p474z2.AbstractC7977a;
import p474z2.C7981e;

/* JADX INFO: renamed from: D2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0310c extends AbstractC0323p {
    public C0310c(List list) {
        super(m1302e(list));
    }

    /* JADX INFO: renamed from: d */
    private static C1387a m1301d(C1387a c1387a) {
        C0378d c0378d = (C0378d) c1387a.f5779b;
        C0378d c0378d2 = (C0378d) c1387a.f5780c;
        if (c0378d == null || c0378d2 == null || c0378d.m1680e().length == c0378d2.m1680e().length) {
            return c1387a;
        }
        float[] fArrM1303f = m1303f(c0378d.m1680e(), c0378d2.m1680e());
        return c1387a.m6314b(c0378d.m1678b(fArrM1303f), c0378d2.m1678b(fArrM1303f));
    }

    /* JADX INFO: renamed from: e */
    private static List m1302e(List list) {
        for (int i8 = 0; i8 < list.size(); i8++) {
            list.set(i8, m1301d((C1387a) list.get(i8)));
        }
        return list;
    }

    /* JADX INFO: renamed from: f */
    static float[] m1303f(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f9 = Float.NaN;
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            float f10 = fArr3[i9];
            if (f10 != f9) {
                fArr3[i8] = f10;
                i8++;
                f9 = fArr3[i9];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i8);
    }

    @Override // p030D2.InterfaceC0322o
    /* JADX INFO: renamed from: a */
    public AbstractC7977a mo1297a() {
        return new C7981e(this.f1211a);
    }

    @Override // p030D2.AbstractC0323p, p030D2.InterfaceC0322o
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ List mo1298b() {
        return super.mo1298b();
    }

    @Override // p030D2.AbstractC0323p, p030D2.InterfaceC0322o
    /* JADX INFO: renamed from: c */
    public /* bridge */ /* synthetic */ boolean mo1299c() {
        return super.mo1299c();
    }

    @Override // p030D2.AbstractC0323p
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
