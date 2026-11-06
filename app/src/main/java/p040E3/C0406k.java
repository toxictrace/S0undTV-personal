package p040E3;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.support.v4.media.session.AbstractC3307b;
import java.util.Iterator;
import java.util.List;
import p049F3.C0482a;
import p049F3.C0483b;
import p049F3.C0484c;
import p049F3.C0486e;
import p049F3.C0487f;
import p049F3.C0488g;
import p160R6.C2280l;
import p232Z6.AbstractC3123c;
import p305g7.AbstractC6232n;
import p315h7.AbstractC6281a;
import p448w3.C7723h;
import p448w3.EnumC7722g;

/* JADX INFO: renamed from: E3.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0406k extends AbstractC0396a {

    /* JADX INFO: renamed from: j */
    private final C7723h f1684j;

    /* JADX INFO: renamed from: k */
    private final Path f1685k;

    /* JADX INFO: renamed from: l */
    private float[] f1686l;

    /* JADX INFO: renamed from: m */
    private final RectF f1687m;

    /* JADX INFO: renamed from: n */
    private final float[] f1688n;

    /* JADX INFO: renamed from: o */
    private final RectF f1689o;

    /* JADX INFO: renamed from: p */
    private final float[] f1690p;

    /* JADX INFO: renamed from: q */
    private final Path f1691q;

    /* JADX INFO: renamed from: E3.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1692a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f1693b;

        static {
            int[] iArr = new int[C7723h.a.values().length];
            try {
                iArr[C7723h.a.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C7723h.a.TOP_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C7723h.a.BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C7723h.a.BOTTOM_INSIDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C7723h.a.BOTH_SIDED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f1692a = iArr;
            int[] iArr2 = new int[EnumC7722g.values().length];
            try {
                iArr2[EnumC7722g.RIGHT_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC7722g.RIGHT_BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC7722g.LEFT_TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC7722g.LEFT_BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            f1693b = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0406k(C0488g c0488g, C7723h c7723h, C0486e c0486e) {
        super(c0488g, c0486e, c7723h);
        AbstractC6232n.m31003e(c0488g, "viewPortHandler");
        AbstractC6232n.m31003e(c7723h, "xAxis");
        this.f1684j = c7723h;
        m1787g().setColor(-16777216);
        m1787g().setTextAlign(Paint.Align.CENTER);
        m1787g().setTextSize(C0487f.f2093a.m2378e(10.0f));
        this.f1685k = new Path();
        this.f1686l = new float[2];
        this.f1687m = new RectF();
        this.f1688n = new float[2];
        this.f1689o = new RectF();
        this.f1690p = new float[4];
        this.f1691q = new Path();
    }

    @Override // p040E3.AbstractC0396a
    /* JADX INFO: renamed from: b */
    public void mo1782b(float f9, float f10, boolean z8) {
        C0486e c0486eM1790j = m1790j();
        if (c0486eM1790j != null && m1863a().m2431o() > 10.0f && !m1863a().m2400F()) {
            C0483b c0483bM1785e = m1785e();
            C0483b c0483bM1786f = m1786f();
            c0486eM1790j.m2365c(m1863a().m2427k(), m1863a().m2430n(), c0483bM1785e);
            c0486eM1790j.m2365c(m1863a().m2429m(), m1863a().m2430n(), c0483bM1786f);
            if (z8) {
                float f11 = (float) c0483bM1786f.f2070p;
                f10 = (float) c0483bM1785e.f2070p;
                f9 = f11;
            } else {
                f9 = (float) c0483bM1785e.f2070p;
                f10 = (float) c0483bM1786f.f2070p;
            }
        }
        mo1783c(f9, f10);
    }

    @Override // p040E3.AbstractC0396a
    /* JADX INFO: renamed from: c */
    protected void mo1783c(float f9, float f10) {
        m1864l();
        super.mo1783c(f9, f10);
        m1864l();
    }

    @Override // p040E3.AbstractC0396a
    /* JADX INFO: renamed from: k */
    protected double mo1791k(double d9) {
        float fM2431o = m1863a().m2431o();
        if (fM2431o <= 0.0f) {
            return 0.0d;
        }
        return (((double) this.f1684j.m35550e0()) * d9) / ((double) fM2431o);
    }

    /* JADX INFO: renamed from: l */
    protected void m1864l() {
        String strM35453F = this.f1684j.m35453F();
        m1787g().setTypeface(this.f1684j.m35494c());
        Paint paintM1787g = m1787g();
        C0487f c0487f = C0487f.f2093a;
        paintM1787g.setTextSize(c0487f.m2378e(this.f1684j.m35493b()));
        C0482a c0482aM2375b = c0487f.m2375b(m1787g(), strM35453F);
        float f9 = c0482aM2375b.f2066p;
        float fM2374a = c0487f.m2374a(m1787g(), "Q");
        C0482a c0482aM2388q = c0487f.m2388q(f9, fM2374a, this.f1684j.m35551f0());
        this.f1684j.m35558m0(AbstractC6281a.m31207b(f9));
        this.f1684j.m35555j0(AbstractC6281a.m31207b(fM2374a));
        this.f1684j.m35557l0(AbstractC6281a.m31207b(c0482aM2388q.f2066p));
        this.f1684j.m35556k0(AbstractC6281a.m31207b(c0482aM2388q.f2067q));
        C0482a.a aVar = C0482a.f2064r;
        aVar.m2341b(c0482aM2388q);
        aVar.m2341b(c0482aM2375b);
    }

    /* JADX INFO: renamed from: m */
    protected void m1865m(Canvas canvas, float f9, float f10, Path path) {
        AbstractC6232n.m31003e(canvas, "c");
        AbstractC6232n.m31003e(path, "gridLinePath");
        path.moveTo(f9, m1863a().m2424h());
        path.lineTo(f9, m1863a().m2430n());
        canvas.drawPath(path, m1789i());
        path.reset();
    }

    /* JADX INFO: renamed from: n */
    protected void m1866n(Canvas canvas, String str, float f9, float f10, C0484c c0484c, float f11) {
        AbstractC6232n.m31003e(canvas, "c");
        AbstractC6232n.m31003e(str, "formattedLabel");
        AbstractC6232n.m31003e(c0484c, "anchor");
        C0487f.f2093a.m2381h(canvas, str, f9, f10, m1787g(), c0484c, f11);
    }

    /* JADX INFO: renamed from: o */
    protected void m1867o(Canvas canvas, float f9, C0484c c0484c) {
        Canvas canvas2;
        float f10;
        C0484c c0484c2;
        AbstractC6232n.m31003e(canvas, "c");
        AbstractC6232n.m31003e(c0484c, "anchor");
        float fM35551f0 = this.f1684j.m35551f0();
        boolean zM35457J = this.f1684j.m35457J();
        int iM35489x = this.f1684j.m35489x() * 2;
        float[] fArr = new float[iM35489x];
        int i8 = iM35489x - 1;
        int iM14228b = AbstractC3123c.m14228b(0, i8, 2);
        if (iM14228b >= 0) {
            int i9 = 0;
            while (true) {
                C7723h c7723h = this.f1684j;
                fArr[i9] = zM35457J ? c7723h.m35487v()[i9 / 2] : c7723h.m35488w()[i9 / 2];
                if (i9 == iM14228b) {
                    break;
                } else {
                    i9 += 2;
                }
            }
        }
        C0486e c0486eM1790j = m1790j();
        if (c0486eM1790j != null) {
            c0486eM1790j.m2368f(fArr);
        }
        int iM14228b2 = AbstractC3123c.m14228b(0, i8, 2);
        if (iM14228b2 < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            float fM2377d = fArr[i10];
            if (m1863a().m2406L(fM2377d)) {
                int i11 = i10 / 2;
                String strMo37197a = this.f1684j.m35454G().mo37197a(this.f1684j.m35488w()[i11], this.f1684j);
                if (this.f1684j.m35553h0()) {
                    if (i11 == this.f1684j.m35489x() - 1 && this.f1684j.m35489x() > 1) {
                        float fM2377d2 = C0487f.f2093a.m2377d(m1787g(), strMo37197a);
                        float f11 = 2;
                        if (fM2377d2 > m1863a().m2442z() * f11 && fM2377d + fM2377d2 > m1863a().m2423g()) {
                            fM2377d -= fM2377d2 / f11;
                        }
                    } else if (i10 == 0) {
                        fM2377d += C0487f.f2093a.m2377d(m1787g(), strMo37197a) / 2;
                    }
                }
                canvas2 = canvas;
                f10 = f9;
                c0484c2 = c0484c;
                m1866n(canvas2, strMo37197a, fM2377d, f10, c0484c2, fM35551f0);
            } else {
                canvas2 = canvas;
                f10 = f9;
                c0484c2 = c0484c;
            }
            if (i10 == iM14228b2) {
                return;
            }
            i10 += 2;
            canvas = canvas2;
            f9 = f10;
            c0484c = c0484c2;
        }
    }

    /* JADX INFO: renamed from: p */
    public RectF m1868p() {
        this.f1687m.set(m1863a().m2428l());
        this.f1687m.inset(-C0487f.f2093a.m2378e(m1784d().m35450C()), 0.0f);
        return this.f1687m;
    }

    /* JADX INFO: renamed from: q */
    public void m1869q(Canvas canvas) {
        AbstractC6232n.m31003e(canvas, "c");
        if (this.f1684j.m35497f() && this.f1684j.m35461N()) {
            C0487f c0487f = C0487f.f2093a;
            float fM2378e = c0487f.m2378e(this.f1684j.m35496e());
            m1787g().setTypeface(this.f1684j.m35494c());
            m1787g().setTextSize(c0487f.m2378e(this.f1684j.m35493b()));
            m1787g().setColor(this.f1684j.m35492a());
            C0484c.a aVar = C0484c.f2072r;
            C0484c c0484cM2347b = aVar.m2347b(0.0f, 0.0f);
            int i8 = a.f1692a[this.f1684j.m35552g0().ordinal()];
            if (i8 == 1) {
                c0484cM2347b.f2074p = 0.5f;
                c0484cM2347b.f2075q = 1.0f;
                m1867o(canvas, m1863a().m2430n() - fM2378e, c0484cM2347b);
            } else if (i8 == 2) {
                c0484cM2347b.f2074p = 0.5f;
                c0484cM2347b.f2075q = 1.0f;
                m1867o(canvas, m1863a().m2430n() + fM2378e + this.f1684j.m35549d0(), c0484cM2347b);
            } else if (i8 == 3) {
                c0484cM2347b.f2074p = 0.5f;
                c0484cM2347b.f2075q = 0.0f;
                m1867o(canvas, m1863a().m2424h() + fM2378e, c0484cM2347b);
            } else if (i8 == 4) {
                c0484cM2347b.f2074p = 0.5f;
                c0484cM2347b.f2075q = 0.0f;
                m1867o(canvas, (m1863a().m2424h() - fM2378e) - this.f1684j.m35549d0(), c0484cM2347b);
            } else {
                if (i8 != 5) {
                    throw new C2280l();
                }
                c0484cM2347b.f2074p = 0.5f;
                c0484cM2347b.f2075q = 1.0f;
                m1867o(canvas, m1863a().m2430n() - fM2378e, c0484cM2347b);
                c0484cM2347b.f2074p = 0.5f;
                c0484cM2347b.f2075q = 0.0f;
                m1867o(canvas, m1863a().m2424h() + fM2378e, c0484cM2347b);
            }
            aVar.m2349d(c0484cM2347b);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m1870r(Canvas canvas) {
        Canvas canvas2;
        AbstractC6232n.m31003e(canvas, "c");
        if (this.f1684j.m35458K() && this.f1684j.m35497f()) {
            m1788h().setColor(this.f1684j.m35481p());
            m1788h().setStrokeWidth(C0487f.f2093a.m2378e(this.f1684j.m35483r()));
            m1788h().setPathEffect(this.f1684j.m35482q());
            if (this.f1684j.m35552g0() == C7723h.a.TOP || this.f1684j.m35552g0() == C7723h.a.TOP_INSIDE || this.f1684j.m35552g0() == C7723h.a.BOTH_SIDED) {
                canvas2 = canvas;
                canvas2.drawLine(m1863a().m2427k(), m1863a().m2430n(), m1863a().m2429m(), m1863a().m2430n(), m1788h());
            } else {
                canvas2 = canvas;
            }
            if (this.f1684j.m35552g0() == C7723h.a.BOTTOM || this.f1684j.m35552g0() == C7723h.a.BOTTOM_INSIDE || this.f1684j.m35552g0() == C7723h.a.BOTH_SIDED) {
                canvas2.drawLine(m1863a().m2427k(), m1863a().m2424h(), m1863a().m2429m(), m1863a().m2424h(), m1788h());
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public void m1871s(Canvas canvas) {
        AbstractC6232n.m31003e(canvas, "c");
        if (this.f1684j.m35460M() && this.f1684j.m35497f()) {
            int iSave = canvas.save();
            canvas.clipRect(m1868p());
            if (this.f1686l.length != m1784d().m35489x() * 2) {
                this.f1686l = new float[this.f1684j.m35489x() * 2];
            }
            float[] fArr = this.f1686l;
            int i8 = 0;
            int iM14228b = AbstractC3123c.m14228b(0, fArr.length - 1, 2);
            if (iM14228b >= 0) {
                int i9 = 0;
                while (true) {
                    int i10 = i9 / 2;
                    fArr[i9] = this.f1684j.m35488w()[i10];
                    fArr[i9 + 1] = this.f1684j.m35488w()[i10];
                    if (i9 == iM14228b) {
                        break;
                    } else {
                        i9 += 2;
                    }
                }
            }
            C0486e c0486eM1790j = m1790j();
            if (c0486eM1790j != null) {
                c0486eM1790j.m2368f(fArr);
            }
            m1873u();
            Path path = this.f1685k;
            path.reset();
            int iM14228b2 = AbstractC3123c.m14228b(0, fArr.length - 1, 2);
            if (iM14228b2 >= 0) {
                while (true) {
                    m1865m(canvas, fArr[i8], fArr[i8 + 1], path);
                    if (i8 == iM14228b2) {
                        break;
                    } else {
                        i8 += 2;
                    }
                }
            }
            canvas.restoreToCount(iSave);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m1872t(Canvas canvas) {
        AbstractC6232n.m31003e(canvas, "c");
        List listM35452E = this.f1684j.m35452E();
        if (listM35452E.isEmpty()) {
            return;
        }
        float[] fArr = this.f1688n;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        Iterator it = listM35452E.iterator();
        if (it.hasNext()) {
            AbstractC3307b.m14783a(it.next());
            throw null;
        }
    }

    /* JADX INFO: renamed from: u */
    protected final void m1873u() {
        m1789i().setColor(this.f1684j.m35448A());
        m1789i().setStrokeWidth(C0487f.f2093a.m2378e(this.f1684j.m35450C()));
        m1789i().setPathEffect(this.f1684j.m35449B());
    }
}
