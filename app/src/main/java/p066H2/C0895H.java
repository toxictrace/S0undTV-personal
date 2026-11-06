package p066H2;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p021C2.C0250a;
import p039E2.C0389o;
import p075I2.AbstractC1111c;
import p084J2.AbstractC1273l;

/* JADX INFO: renamed from: H2.H */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0895H implements InterfaceC0901N {

    /* JADX INFO: renamed from: a */
    public static final C0895H f3539a = new C0895H();

    /* JADX INFO: renamed from: b */
    private static final AbstractC1111c.a f3540b = AbstractC1111c.a.m4974a("c", "v", "i", "o");

    private C0895H() {
    }

    @Override // p066H2.InterfaceC0901N
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0389o mo3958a(AbstractC1111c abstractC1111c, float f9) {
        if (abstractC1111c.mo4960Y() == AbstractC1111c.b.BEGIN_ARRAY) {
            abstractC1111c.mo4962b();
        }
        abstractC1111c.mo4963c();
        List listM4025f = null;
        List listM4025f2 = null;
        List listM4025f3 = null;
        boolean zMo4971r = false;
        while (abstractC1111c.mo4970n()) {
            int iMo4964c0 = abstractC1111c.mo4964c0(f3540b);
            if (iMo4964c0 == 0) {
                zMo4971r = abstractC1111c.mo4971r();
            } else if (iMo4964c0 == 1) {
                listM4025f = AbstractC0920s.m4025f(abstractC1111c, f9);
            } else if (iMo4964c0 == 2) {
                listM4025f2 = AbstractC0920s.m4025f(abstractC1111c, f9);
            } else if (iMo4964c0 != 3) {
                abstractC1111c.mo4965d0();
                abstractC1111c.mo4968k0();
            } else {
                listM4025f3 = AbstractC0920s.m4025f(abstractC1111c, f9);
            }
        }
        abstractC1111c.mo4969m();
        if (abstractC1111c.mo4960Y() == AbstractC1111c.b.END_ARRAY) {
            abstractC1111c.mo4967k();
        }
        if (listM4025f == null || listM4025f2 == null || listM4025f3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        }
        if (listM4025f.isEmpty()) {
            return new C0389o(new PointF(), false, Collections.EMPTY_LIST);
        }
        int size = listM4025f.size();
        PointF pointF = (PointF) listM4025f.get(0);
        ArrayList arrayList = new ArrayList(size);
        for (int i8 = 1; i8 < size; i8++) {
            PointF pointF2 = (PointF) listM4025f.get(i8);
            int i9 = i8 - 1;
            arrayList.add(new C0250a(AbstractC1273l.m5491a((PointF) listM4025f.get(i9), (PointF) listM4025f3.get(i9)), AbstractC1273l.m5491a(pointF2, (PointF) listM4025f2.get(i8)), pointF2));
        }
        if (zMo4971r) {
            PointF pointF3 = (PointF) listM4025f.get(0);
            int i10 = size - 1;
            arrayList.add(new C0250a(AbstractC1273l.m5491a((PointF) listM4025f.get(i10), (PointF) listM4025f3.get(i10)), AbstractC1273l.m5491a(pointF3, (PointF) listM4025f2.get(0)), pointF3));
        }
        return new C0389o(pointF, zMo4971r, arrayList);
    }
}
