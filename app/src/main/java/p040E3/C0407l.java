package p040E3;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.support.v4.media.session.AbstractC3307b;
import java.util.Iterator;
import java.util.List;
import p049F3.C0483b;
import p049F3.C0484c;
import p049F3.C0486e;
import p049F3.C0487f;
import p049F3.C0488g;
import p232Z6.AbstractC3123c;
import p305g7.AbstractC6232n;
import p448w3.C7724i;
import p448w3.EnumC7722g;

/* JADX INFO: renamed from: E3.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0407l extends AbstractC0396a {

    /* JADX INFO: renamed from: j */
    private final C7724i f1694j;

    /* JADX INFO: renamed from: k */
    private final Paint f1695k;

    /* JADX INFO: renamed from: l */
    private final Path f1696l;

    /* JADX INFO: renamed from: m */
    private final RectF f1697m;

    /* JADX INFO: renamed from: n */
    private float[] f1698n;

    /* JADX INFO: renamed from: o */
    private final Path f1699o;

    /* JADX INFO: renamed from: p */
    private final RectF f1700p;

    /* JADX INFO: renamed from: q */
    private final Path f1701q;

    /* JADX INFO: renamed from: r */
    private final float[] f1702r;

    /* JADX INFO: renamed from: s */
    private final RectF f1703s;

    /* JADX INFO: renamed from: E3.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1704a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f1705b;

        static {
            int[] iArr = new int[Paint.Align.values().length];
            try {
                iArr[Paint.Align.RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Paint.Align.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f1704a = iArr;
            int[] iArr2 = new int[EnumC7722g.values().length];
            try {
                iArr2[EnumC7722g.RIGHT_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC7722g.LEFT_TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC7722g.RIGHT_BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC7722g.LEFT_BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f1705b = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0407l(C0488g c0488g, C7724i c7724i, C0486e c0486e) {
        super(c0488g, c0486e, c7724i);
        AbstractC6232n.m31003e(c0488g, "viewPortHandler");
        AbstractC6232n.m31003e(c7724i, "yAxis");
        this.f1694j = c7724i;
        Paint paint = new Paint(1);
        paint.setColor(-7829368);
        paint.setStrokeWidth(1.0f);
        paint.setStyle(Paint.Style.STROKE);
        this.f1695k = paint;
        m1787g().setColor(-16777216);
        m1787g().setTextSize(C0487f.f2093a.m2378e(10.0f));
        this.f1696l = new Path();
        this.f1697m = new RectF();
        this.f1698n = new float[2];
        this.f1699o = new Path();
        this.f1700p = new RectF();
        this.f1701q = new Path();
        this.f1702r = new float[2];
        this.f1703s = new RectF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r1v6, types: [w3.a, w3.i] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: l */
    protected void m1874l(Canvas canvas, float f9, float[] fArr, float f10) {
        Canvas canvas2 = canvas;
        AbstractC6232n.m31003e(canvas2, "c");
        AbstractC6232n.m31003e(fArr, "positions");
        boolean z8 = !this.f1694j.m35569l0();
        int iMin = Math.min(this.f1694j.m35570m0() ? this.f1694j.m35489x() : this.f1694j.m35489x() - 1, fArr.length / 2);
        C0487f c0487f = C0487f.f2093a;
        float fM2378e = c0487f.m2378e(this.f1694j.m35564g0());
        float fM35563f0 = this.f1694j.m35563f0();
        Paint.Align textAlign = m1787g().getTextAlign();
        int i8 = textAlign == null ? -1 : a.f1704a[textAlign.ordinal()];
        C0484c c0484cM2347b = C0484c.f2072r.m2347b(i8 != 1 ? i8 != 2 ? 0.0f : 0.5f : 1.0f, 0.5f);
        float fM2378e2 = c0487f.m2378e(this.f1694j.m35496e());
        for (?? r15 = z8; r15 < iMin; r15++) {
            String strM35490y = this.f1694j.m35490y(r15);
            if (fM35563f0 == 0.0f) {
                canvas2.drawText(strM35490y, f9 + fM2378e, fArr[(r15 * 2) + 1] + f10, m1787g());
            } else {
                C0487f.f2093a.m2381h(canvas2, strM35490y, f9 + fM2378e, fArr[(r15 * 2) + 1] + fM2378e2, m1787g(), c0484cM2347b, fM35563f0);
            }
            canvas2 = canvas;
        }
        C0484c.f2072r.m2349d(c0484cM2347b);
    }

    /* JADX INFO: renamed from: m */
    protected void m1875m(Canvas canvas) {
        AbstractC6232n.m31003e(canvas, "c");
        C0486e c0486eM1790j = m1790j();
        if (c0486eM1790j == null) {
            return;
        }
        int iSave = canvas.save();
        this.f1700p.set(m1863a().m2428l());
        RectF rectF = this.f1700p;
        C0487f c0487f = C0487f.f2093a;
        rectF.inset(0.0f, -c0487f.m2378e(this.f1694j.m35568k0()));
        canvas.clipRect(this.f1700p);
        C0483b c0483bM2363a = c0486eM1790j.m2363a(0.0f, 0.0f);
        this.f1695k.setColor(this.f1694j.m35567j0());
        this.f1695k.setStrokeWidth(c0487f.m2378e(this.f1694j.m35568k0()));
        Path path = this.f1699o;
        path.reset();
        path.moveTo(m1863a().m2427k(), (float) c0483bM2363a.f2071q);
        path.lineTo(m1863a().m2429m(), (float) c0483bM2363a.f2071q);
        canvas.drawPath(path, this.f1695k);
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: n */
    public RectF m1876n() {
        this.f1697m.set(m1863a().m2428l());
        this.f1697m.inset(0.0f, -C0487f.f2093a.m2378e(m1784d().m35450C()));
        return this.f1697m;
    }

    /* JADX INFO: renamed from: o */
    protected float[] m1877o() {
        if (this.f1698n.length != this.f1694j.m35489x() * 2) {
            this.f1698n = new float[this.f1694j.m35489x() * 2];
        }
        float[] fArr = this.f1698n;
        int i8 = 0;
        int iM14228b = AbstractC3123c.m14228b(0, fArr.length - 1, 2);
        if (iM14228b >= 0) {
            while (true) {
                fArr[i8 + 1] = this.f1694j.m35488w()[i8 / 2];
                if (i8 == iM14228b) {
                    break;
                }
                i8 += 2;
            }
        }
        C0486e c0486eM1790j = m1790j();
        if (c0486eM1790j != null) {
            c0486eM1790j.m2368f(fArr);
        }
        return fArr;
    }

    /* JADX INFO: renamed from: p */
    protected Path m1878p(Path path, int i8, float[] fArr) {
        AbstractC6232n.m31003e(path, "p");
        AbstractC6232n.m31003e(fArr, "positions");
        int i9 = i8 + 1;
        path.moveTo(m1863a().m2441y(), fArr[i9]);
        path.lineTo(m1863a().m2429m(), fArr[i9]);
        return path;
    }

    /* JADX INFO: renamed from: q */
    public void m1879q(Canvas canvas) {
        float fM2429m;
        float fM2429m2;
        float f9;
        AbstractC6232n.m31003e(canvas, "c");
        if (this.f1694j.m35497f() && this.f1694j.m35461N()) {
            float[] fArrM1877o = m1877o();
            m1787g().setTypeface(this.f1694j.m35494c());
            Paint paintM1787g = m1787g();
            C0487f c0487f = C0487f.f2093a;
            paintM1787g.setTextSize(c0487f.m2378e(this.f1694j.m35493b()));
            m1787g().setColor(this.f1694j.m35492a());
            float fM2378e = c0487f.m2378e(this.f1694j.m35495d());
            float fM2374a = (c0487f.m2374a(m1787g(), "A") / 2.5f) + c0487f.m2378e(this.f1694j.m35496e());
            C7724i.a aVarM35561d0 = this.f1694j.m35561d0();
            C7724i.b bVarM35562e0 = this.f1694j.m35562e0();
            if (aVarM35561d0 == C7724i.a.LEFT) {
                if (bVarM35562e0 == C7724i.b.OUTSIDE_CHART) {
                    m1787g().setTextAlign(Paint.Align.RIGHT);
                    fM2429m = m1863a().m2441y();
                    f9 = fM2429m - fM2378e;
                } else {
                    m1787g().setTextAlign(Paint.Align.LEFT);
                    fM2429m2 = m1863a().m2441y();
                    f9 = fM2429m2 + fM2378e;
                }
            } else if (bVarM35562e0 == C7724i.b.OUTSIDE_CHART) {
                m1787g().setTextAlign(Paint.Align.LEFT);
                fM2429m2 = m1863a().m2429m();
                f9 = fM2429m2 + fM2378e;
            } else {
                m1787g().setTextAlign(Paint.Align.RIGHT);
                fM2429m = m1863a().m2429m();
                f9 = fM2429m - fM2378e;
            }
            m1874l(canvas, f9, fArrM1877o, fM2374a);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m1880r(Canvas canvas) {
        AbstractC6232n.m31003e(canvas, "c");
        if (this.f1694j.m35497f() && this.f1694j.m35458K()) {
            m1788h().setColor(this.f1694j.m35481p());
            m1788h().setStrokeWidth(C0487f.f2093a.m2378e(this.f1694j.m35483r()));
            if (this.f1694j.m35561d0() == C7724i.a.LEFT) {
                canvas.drawLine(m1863a().m2427k(), m1863a().m2430n(), m1863a().m2427k(), m1863a().m2424h(), m1788h());
            } else {
                canvas.drawLine(m1863a().m2429m(), m1863a().m2430n(), m1863a().m2429m(), m1863a().m2424h(), m1788h());
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public void m1881s(Canvas canvas) {
        AbstractC6232n.m31003e(canvas, "c");
        if (this.f1694j.m35497f()) {
            if (this.f1694j.m35460M()) {
                int iSave = canvas.save();
                canvas.clipRect(m1876n());
                float[] fArrM1877o = m1877o();
                m1789i().setColor(this.f1694j.m35448A());
                m1789i().setStrokeWidth(C0487f.f2093a.m2378e(this.f1694j.m35450C()));
                m1789i().setPathEffect(this.f1694j.m35449B());
                Path path = this.f1696l;
                path.reset();
                int i8 = 0;
                int iM14228b = AbstractC3123c.m14228b(0, fArrM1877o.length - 1, 2);
                if (iM14228b >= 0) {
                    while (true) {
                        canvas.drawPath(m1878p(path, i8, fArrM1877o), m1789i());
                        path.reset();
                        if (i8 == iM14228b) {
                            break;
                        } else {
                            i8 += 2;
                        }
                    }
                }
                canvas.restoreToCount(iSave);
            }
            if (this.f1694j.m35571n0()) {
                m1875m(canvas);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void m1882t(Canvas canvas) {
        AbstractC6232n.m31003e(canvas, "c");
        List listM35452E = this.f1694j.m35452E();
        if (listM35452E.isEmpty()) {
            return;
        }
        float[] fArr = this.f1702r;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        this.f1701q.reset();
        Iterator it = listM35452E.iterator();
        if (it.hasNext()) {
            AbstractC3307b.m14783a(it.next());
            throw null;
        }
    }
}
