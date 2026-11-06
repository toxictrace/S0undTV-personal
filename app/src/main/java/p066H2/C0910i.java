package p066H2;

import android.graphics.PointF;
import org.joda.time.DateTimeConstants;
import p021C2.C0251b;
import p075I2.AbstractC1111c;

/* JADX INFO: renamed from: H2.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0910i implements InterfaceC0901N {

    /* JADX INFO: renamed from: a */
    public static final C0910i f3558a = new C0910i();

    /* JADX INFO: renamed from: b */
    private static final AbstractC1111c.a f3559b = AbstractC1111c.a.m4974a("t", "f", "s", "j", "tr", "lh", "ls", "fc", "sc", "sw", "of", "ps", "sz");

    private C0910i() {
    }

    @Override // p066H2.InterfaceC0901N
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C0251b mo3958a(AbstractC1111c abstractC1111c, float f9) {
        C0251b.a aVar = C0251b.a.CENTER;
        abstractC1111c.mo4963c();
        C0251b.a aVar2 = aVar;
        String strMo4959V = null;
        String strMo4959V2 = null;
        PointF pointF = null;
        PointF pointF2 = null;
        float fMo4972v = 0.0f;
        float fMo4972v2 = 0.0f;
        float fMo4972v3 = 0.0f;
        float fMo4972v4 = 0.0f;
        int iMo4957J = 0;
        int iM4023d = 0;
        int iM4023d2 = 0;
        boolean zMo4971r = true;
        while (abstractC1111c.mo4970n()) {
            switch (abstractC1111c.mo4964c0(f3559b)) {
                case 0:
                    strMo4959V = abstractC1111c.mo4959V();
                    break;
                case 1:
                    strMo4959V2 = abstractC1111c.mo4959V();
                    break;
                case 2:
                    fMo4972v = (float) abstractC1111c.mo4972v();
                    break;
                case 3:
                    int iMo4957J2 = abstractC1111c.mo4957J();
                    aVar2 = C0251b.a.CENTER;
                    if (iMo4957J2 <= aVar2.ordinal() && iMo4957J2 >= 0) {
                        aVar2 = C0251b.a.values()[iMo4957J2];
                    }
                    break;
                case 4:
                    iMo4957J = abstractC1111c.mo4957J();
                    break;
                case 5:
                    fMo4972v2 = (float) abstractC1111c.mo4972v();
                    break;
                case 6:
                    fMo4972v3 = (float) abstractC1111c.mo4972v();
                    break;
                case 7:
                    iM4023d = AbstractC0920s.m4023d(abstractC1111c);
                    break;
                case 8:
                    iM4023d2 = AbstractC0920s.m4023d(abstractC1111c);
                    break;
                case DateTimeConstants.SEPTEMBER /* 9 */:
                    fMo4972v4 = (float) abstractC1111c.mo4972v();
                    break;
                case DateTimeConstants.OCTOBER /* 10 */:
                    zMo4971r = abstractC1111c.mo4971r();
                    break;
                case DateTimeConstants.NOVEMBER /* 11 */:
                    abstractC1111c.mo4962b();
                    PointF pointF3 = new PointF(((float) abstractC1111c.mo4972v()) * f9, ((float) abstractC1111c.mo4972v()) * f9);
                    abstractC1111c.mo4967k();
                    pointF = pointF3;
                    break;
                case DateTimeConstants.DECEMBER /* 12 */:
                    abstractC1111c.mo4962b();
                    PointF pointF4 = new PointF(((float) abstractC1111c.mo4972v()) * f9, ((float) abstractC1111c.mo4972v()) * f9);
                    abstractC1111c.mo4967k();
                    pointF2 = pointF4;
                    break;
                default:
                    abstractC1111c.mo4965d0();
                    abstractC1111c.mo4968k0();
                    break;
            }
        }
        abstractC1111c.mo4969m();
        return new C0251b(strMo4959V, strMo4959V2, fMo4972v, aVar2, iMo4957J, fMo4972v2, fMo4972v3, iM4023d, iM4023d2, fMo4972v4, zMo4971r, pointF, pointF2);
    }
}
