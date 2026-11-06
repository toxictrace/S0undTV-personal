package p066H2;

import java.util.ArrayList;
import java.util.List;
import p075I2.AbstractC1111c;
import p093K2.C1387a;
import p447w2.C7698i;
import p474z2.C7985i;

/* JADX INFO: renamed from: H2.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0922u {

    /* JADX INFO: renamed from: a */
    static AbstractC1111c.a f3589a = AbstractC1111c.a.m4974a("k");

    /* JADX INFO: renamed from: a */
    static List m4035a(AbstractC1111c abstractC1111c, C7698i c7698i, float f9, InterfaceC0901N interfaceC0901N, boolean z8) {
        AbstractC1111c abstractC1111c2;
        C7698i c7698i2;
        float f10;
        InterfaceC0901N interfaceC0901N2;
        boolean z9;
        ArrayList arrayList = new ArrayList();
        if (abstractC1111c.mo4960Y() == AbstractC1111c.b.STRING) {
            c7698i.m35380a("Lottie doesn't support expressions.");
            return arrayList;
        }
        abstractC1111c.mo4963c();
        while (abstractC1111c.mo4970n()) {
            if (abstractC1111c.mo4964c0(f3589a) != 0) {
                abstractC1111c.mo4968k0();
            } else if (abstractC1111c.mo4960Y() == AbstractC1111c.b.BEGIN_ARRAY) {
                abstractC1111c.mo4962b();
                if (abstractC1111c.mo4960Y() == AbstractC1111c.b.NUMBER) {
                    AbstractC1111c abstractC1111c3 = abstractC1111c;
                    C7698i c7698i3 = c7698i;
                    float f11 = f9;
                    InterfaceC0901N interfaceC0901N3 = interfaceC0901N;
                    boolean z10 = z8;
                    C1387a c1387aM4029c = AbstractC0921t.m4029c(abstractC1111c3, c7698i3, f11, interfaceC0901N3, false, z10);
                    abstractC1111c2 = abstractC1111c3;
                    c7698i2 = c7698i3;
                    f10 = f11;
                    interfaceC0901N2 = interfaceC0901N3;
                    z9 = z10;
                    arrayList.add(c1387aM4029c);
                } else {
                    abstractC1111c2 = abstractC1111c;
                    c7698i2 = c7698i;
                    f10 = f9;
                    interfaceC0901N2 = interfaceC0901N;
                    z9 = z8;
                    while (abstractC1111c2.mo4970n()) {
                        arrayList.add(AbstractC0921t.m4029c(abstractC1111c2, c7698i2, f10, interfaceC0901N2, true, z9));
                    }
                }
                abstractC1111c2.mo4967k();
                abstractC1111c = abstractC1111c2;
                c7698i = c7698i2;
                f9 = f10;
                interfaceC0901N = interfaceC0901N2;
                z8 = z9;
            } else {
                AbstractC1111c abstractC1111c4 = abstractC1111c;
                arrayList.add(AbstractC0921t.m4029c(abstractC1111c4, c7698i, f9, interfaceC0901N, false, z8));
                abstractC1111c = abstractC1111c4;
            }
        }
        abstractC1111c.mo4969m();
        m4036b(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static void m4036b(List list) {
        int i8;
        Object obj;
        int size = list.size();
        int i9 = 0;
        while (true) {
            i8 = size - 1;
            if (i9 >= i8) {
                break;
            }
            C1387a c1387a = (C1387a) list.get(i9);
            i9++;
            C1387a c1387a2 = (C1387a) list.get(i9);
            c1387a.f5785h = Float.valueOf(c1387a2.f5784g);
            if (c1387a.f5780c == null && (obj = c1387a2.f5779b) != null) {
                c1387a.f5780c = obj;
                if (c1387a instanceof C7985i) {
                    ((C7985i) c1387a).m37464j();
                }
            }
        }
        C1387a c1387a3 = (C1387a) list.get(i8);
        if ((c1387a3.f5779b == null || c1387a3.f5780c == null) && list.size() > 1) {
            list.remove(c1387a3);
        }
    }
}
