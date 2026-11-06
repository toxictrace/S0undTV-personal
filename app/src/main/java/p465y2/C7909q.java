package p465y2;

import android.graphics.PointF;
import com.airbnb.lottie.C4414o;
import java.util.ArrayList;
import java.util.List;
import p021C2.C0250a;
import p039E2.C0388n;
import p039E2.C0389o;
import p048F2.AbstractC0474b;
import p474z2.AbstractC7977a;

/* JADX INFO: renamed from: y2.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7909q implements InterfaceC7911s, AbstractC7977a.b {

    /* JADX INFO: renamed from: a */
    private final C4414o f35141a;

    /* JADX INFO: renamed from: b */
    private final String f35142b;

    /* JADX INFO: renamed from: c */
    private final AbstractC7977a f35143c;

    /* JADX INFO: renamed from: d */
    private C0389o f35144d;

    public C7909q(C4414o c4414o, AbstractC0474b abstractC0474b, C0388n c0388n) {
        this.f35141a = c4414o;
        this.f35142b = c0388n.m1741c();
        AbstractC7977a abstractC7977aMo1297a = c0388n.m1740b().mo1297a();
        this.f35143c = abstractC7977aMo1297a;
        abstractC0474b.m2280k(abstractC7977aMo1297a);
        abstractC7977aMo1297a.m37424a(this);
    }

    /* JADX INFO: renamed from: e */
    private static int m37184e(int i8, int i9) {
        int i10 = i8 / i9;
        return ((i8 ^ i9) >= 0 || i9 * i10 == i8) ? i10 : i10 - 1;
    }

    /* JADX INFO: renamed from: g */
    private static int m37185g(int i8, int i9) {
        return i8 - (m37184e(i8, i9) * i9);
    }

    /* JADX INFO: renamed from: k */
    private C0389o m37186k(C0389o c0389o) {
        List listM1742a = c0389o.m1742a();
        boolean zM1745d = c0389o.m1745d();
        int size = listM1742a.size() - 1;
        int i8 = 0;
        while (size >= 0) {
            C0250a c0250a = (C0250a) listM1742a.get(size);
            C0250a c0250a2 = (C0250a) listM1742a.get(m37185g(size - 1, listM1742a.size()));
            PointF pointFM1065c = (size != 0 || zM1745d) ? c0250a2.m1065c() : c0389o.m1743b();
            i8 = (((size != 0 || zM1745d) ? c0250a2.m1064b() : pointFM1065c).equals(pointFM1065c) && c0250a.m1063a().equals(pointFM1065c) && !(!c0389o.m1745d() && (size == 0 || size == listM1742a.size() - 1))) ? i8 + 2 : i8 + 1;
            size--;
        }
        C0389o c0389o2 = this.f35144d;
        if (c0389o2 == null || c0389o2.m1742a().size() != i8) {
            ArrayList arrayList = new ArrayList(i8);
            for (int i9 = 0; i9 < i8; i9++) {
                arrayList.add(new C0250a());
            }
            this.f35144d = new C0389o(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.f35144d.m1746e(zM1745d);
        return this.f35144d;
    }

    @Override // p474z2.AbstractC7977a.b
    /* JADX INFO: renamed from: a */
    public void mo2248a() {
        this.f35141a.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a1  */
    @Override // p465y2.InterfaceC7911s
    /* JADX INFO: renamed from: b */
    public C0389o mo37187b(C0389o c0389o) {
        boolean z8;
        List listM1742a = c0389o.m1742a();
        if (listM1742a.size() > 2) {
            float fFloatValue = ((Float) this.f35143c.mo37430h()).floatValue();
            if (fFloatValue != 0.0f) {
                C0389o c0389oM37186k = m37186k(c0389o);
                c0389oM37186k.m1747f(c0389o.m1743b().x, c0389o.m1743b().y);
                List listM1742a2 = c0389oM37186k.m1742a();
                boolean zM1745d = c0389o.m1745d();
                int i8 = 0;
                int i9 = 0;
                while (i8 < listM1742a.size()) {
                    C0250a c0250a = (C0250a) listM1742a.get(i8);
                    C0250a c0250a2 = (C0250a) listM1742a.get(m37185g(i8 - 1, listM1742a.size()));
                    C0250a c0250a3 = (C0250a) listM1742a.get(m37185g(i8 - 2, listM1742a.size()));
                    PointF pointFM1065c = (i8 != 0 || zM1745d) ? c0250a2.m1065c() : c0389o.m1743b();
                    PointF pointFM1064b = (i8 != 0 || zM1745d) ? c0250a2.m1064b() : pointFM1065c;
                    PointF pointFM1063a = c0250a.m1063a();
                    PointF pointFM1065c2 = c0250a3.m1065c();
                    PointF pointFM1065c3 = c0250a.m1065c();
                    if (c0389o.m1745d()) {
                        z8 = false;
                    } else {
                        z8 = true;
                        if (i8 != 0 && i8 != listM1742a.size() - 1) {
                            z8 = false;
                        }
                    }
                    if (pointFM1064b.equals(pointFM1065c) && pointFM1063a.equals(pointFM1065c) && !z8) {
                        float f9 = pointFM1065c.x;
                        float f10 = f9 - pointFM1065c2.x;
                        float f11 = pointFM1065c.y;
                        float f12 = f11 - pointFM1065c2.y;
                        float f13 = pointFM1065c3.x - f9;
                        float f14 = pointFM1065c3.y - f11;
                        float fHypot = (float) Math.hypot(f10, f12);
                        float fHypot2 = (float) Math.hypot(f13, f14);
                        float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                        float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                        float f15 = pointFM1065c.x;
                        float f16 = ((pointFM1065c2.x - f15) * fMin) + f15;
                        float f17 = pointFM1065c.y;
                        float f18 = ((pointFM1065c2.y - f17) * fMin) + f17;
                        float f19 = ((pointFM1065c3.x - f15) * fMin2) + f15;
                        float f20 = ((pointFM1065c3.y - f17) * fMin2) + f17;
                        float f21 = f16 - ((f16 - f15) * 0.5519f);
                        float f22 = f18 - ((f18 - f17) * 0.5519f);
                        float f23 = f19 - ((f19 - f15) * 0.5519f);
                        float f24 = f20 - ((f20 - f17) * 0.5519f);
                        C0250a c0250a4 = (C0250a) listM1742a2.get(m37185g(i9 - 1, listM1742a2.size()));
                        C0250a c0250a5 = (C0250a) listM1742a2.get(i9);
                        c0250a4.m1067e(f16, f18);
                        c0250a4.m1068f(f16, f18);
                        if (i8 == 0) {
                            c0389oM37186k.m1747f(f16, f18);
                        }
                        c0250a5.m1066d(f21, f22);
                        C0250a c0250a6 = (C0250a) listM1742a2.get(i9 + 1);
                        c0250a5.m1067e(f23, f24);
                        c0250a5.m1068f(f19, f20);
                        c0250a6.m1066d(f19, f20);
                        i9 += 2;
                    } else {
                        C0250a c0250a7 = (C0250a) listM1742a2.get(m37185g(i9 - 1, listM1742a2.size()));
                        C0250a c0250a8 = (C0250a) listM1742a2.get(i9);
                        c0250a7.m1067e(c0250a2.m1064b().x, c0250a2.m1064b().y);
                        c0250a7.m1068f(c0250a2.m1065c().x, c0250a2.m1065c().y);
                        c0250a8.m1066d(c0250a.m1063a().x, c0250a.m1063a().y);
                        i9++;
                    }
                    i8++;
                    listM1742a = listM1742a;
                }
                return c0389oM37186k;
            }
        }
        return c0389o;
    }

    @Override // p465y2.InterfaceC7911s
    /* JADX INFO: renamed from: h */
    public void mo37188h(AbstractC7977a.b bVar) {
        this.f35143c.m37424a(bVar);
    }

    /* JADX INFO: renamed from: j */
    public AbstractC7977a m37189j() {
        return this.f35143c;
    }

    @Override // p465y2.InterfaceC7895c
    /* JADX INFO: renamed from: c */
    public void mo2277c(List list, List list2) {
    }
}
