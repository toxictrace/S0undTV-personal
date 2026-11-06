package p040E3;

import p004A3.InterfaceC0019a;
import p013B3.InterfaceC0181a;
import p013B3.InterfaceC0182b;
import p049F3.C0486e;
import p049F3.C0488g;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;
import p439v3.C7489a;
import p457x3.AbstractC7772h;
import p457x3.C7773i;

/* JADX INFO: renamed from: E3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0397b extends AbstractC0399d {

    /* JADX INFO: renamed from: f */
    private final b f1626f;

    /* JADX INFO: renamed from: g */
    private final C0404i f1627g;

    /* JADX INFO: renamed from: h */
    private float f1628h;

    /* JADX INFO: renamed from: i */
    private final a f1629i;

    /* JADX INFO: renamed from: j */
    private float[] f1630j;

    /* JADX INFO: renamed from: E3.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class a implements InterfaceC0398c {

        /* JADX INFO: renamed from: a */
        private InterfaceC0181a f1631a;

        /* JADX INFO: renamed from: b */
        private int f1632b = -1;

        /* JADX INFO: renamed from: c */
        private C7773i f1633c;

        public a() {
        }

        /* JADX INFO: renamed from: f */
        private final C7773i m1806f(int i8) {
            C7773i c7773i = this.f1633c;
            if (c7773i != null && this.f1632b == i8) {
                return c7773i;
            }
            InterfaceC0181a interfaceC0181a = this.f1631a;
            if (interfaceC0181a == null) {
                AbstractC6232n.m31013o("dataSet");
                interfaceC0181a = null;
            }
            C7773i c7773iMo670C = interfaceC0181a.mo670C(i8);
            this.f1632b = i8;
            this.f1633c = c7773iMo670C;
            return c7773iMo670C;
        }

        @Override // p040E3.InterfaceC0398c
        /* JADX INFO: renamed from: a */
        public float mo1807a(int i8) {
            return m1806f(i8).m36072e();
        }

        @Override // p040E3.InterfaceC0398c
        /* JADX INFO: renamed from: b */
        public float mo1808b(int i8) {
            return AbstractC0397b.this.m1799r(m1806f(i8));
        }

        @Override // p040E3.InterfaceC0398c
        /* JADX INFO: renamed from: c */
        public float mo1809c(int i8) {
            return AbstractC0397b.this.m1804x(m1806f(i8));
        }

        @Override // p040E3.InterfaceC0398c
        /* JADX INFO: renamed from: d */
        public float mo1810d(int i8) {
            return AbstractC0397b.this.m1797p(m1806f(i8));
        }

        @Override // p040E3.InterfaceC0398c
        /* JADX INFO: renamed from: e */
        public boolean mo1811e() {
            return AbstractC0397b.this.m1793l();
        }

        /* JADX INFO: renamed from: g */
        public final void m1812g(InterfaceC0181a interfaceC0181a) {
            AbstractC6232n.m31003e(interfaceC0181a, "dataSet");
            this.f1631a = interfaceC0181a;
            this.f1632b = -1;
            this.f1633c = null;
        }
    }

    /* JADX INFO: renamed from: E3.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    protected final class b {

        /* JADX INFO: renamed from: a */
        private int f1635a;

        /* JADX INFO: renamed from: b */
        private int f1636b;

        /* JADX INFO: renamed from: c */
        private int f1637c;

        public b() {
        }

        /* JADX INFO: renamed from: a */
        public final int m1813a() {
            return this.f1635a;
        }

        /* JADX INFO: renamed from: b */
        public final int m1814b() {
            return this.f1637c;
        }

        /* JADX INFO: renamed from: c */
        public final void m1815c(InterfaceC0019a interfaceC0019a, InterfaceC0181a interfaceC0181a) {
            AbstractC6232n.m31003e(interfaceC0019a, "chart");
            AbstractC6232n.m31003e(interfaceC0181a, "dataSet");
            float fMax = Math.max(0.0f, Math.min(1.0f, AbstractC0397b.this.m1822h().m35166b()));
            float lowestVisibleX = interfaceC0019a.getLowestVisibleX();
            float highestVisibleX = interfaceC0019a.getHighestVisibleX();
            this.f1635a = AbstractC6584d.m32088b(interfaceC0181a.mo688b(lowestVisibleX, Float.NaN, AbstractC7772h.a.DOWN), 0);
            int iB = AbstractC6584d.m32088b(interfaceC0181a.mo688b(highestVisibleX, Float.NaN, AbstractC7772h.a.UP), 0);
            this.f1636b = iB;
            int i8 = this.f1635a;
            if (iB < i8) {
                this.f1636b = i8;
            }
            this.f1637c = (int) ((this.f1636b - i8) * fMax);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0397b(C7489a c7489a, C0488g c0488g) {
        super(c7489a, c0488g);
        AbstractC6232n.m31003e(c7489a, "animator");
        AbstractC6232n.m31003e(c0488g, "viewPortHandler");
        this.f1626f = new b();
        this.f1627g = new C0404i();
        this.f1629i = new a();
        this.f1630j = new float[0];
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m1792t(AbstractC0397b abstractC0397b, InterfaceC0019a interfaceC0019a, InterfaceC0181a interfaceC0181a, boolean z8, int i8, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reduceVisible");
        }
        if ((i8 & 4) != 0) {
            z8 = false;
        }
        abstractC0397b.m1800s(interfaceC0019a, interfaceC0181a, z8);
    }

    /* JADX INFO: renamed from: l */
    public boolean m1793l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final C0404i m1794m() {
        return this.f1627g;
    }

    /* JADX INFO: renamed from: n */
    protected float m1795n() {
        return m1863a().m2431o();
    }

    /* JADX INFO: renamed from: o */
    protected final b m1796o() {
        return this.f1626f;
    }

    /* JADX INFO: renamed from: p */
    public float m1797p(C7773i c7773i) {
        AbstractC6232n.m31003e(c7773i, "entry");
        return c7773i.m36040d();
    }

    /* JADX INFO: renamed from: q */
    protected final boolean m1798q(C7773i c7773i, InterfaceC0181a interfaceC0181a) {
        AbstractC6232n.m31003e(interfaceC0181a, "set");
        return c7773i != null && ((float) interfaceC0181a.mo691d(c7773i)) < ((float) interfaceC0181a.mo685X()) * m1822h().m35166b();
    }

    /* JADX INFO: renamed from: r */
    public float m1799r(C7773i c7773i) {
        AbstractC6232n.m31003e(c7773i, "entry");
        return c7773i.m36040d();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0035  */
    /* JADX INFO: renamed from: s */
    public final void m1800s(InterfaceC0019a interfaceC0019a, InterfaceC0181a interfaceC0181a, boolean z8) {
        boolean z9;
        AbstractC6232n.m31003e(interfaceC0019a, "chart");
        AbstractC6232n.m31003e(interfaceC0181a, "dataSet");
        int iM1813a = this.f1626f.m1813a();
        int iM1813a2 = this.f1626f.m1813a() + this.f1626f.m1814b();
        if (z8) {
            z9 = ((float) (this.f1626f.m1814b() + 1)) > ((float) 2) * m1795n();
        }
        if (!interfaceC0019a.mo71b() && !z9) {
            this.f1627g.m1862j(iM1813a, iM1813a2);
            this.f1628h = 0.0f;
            return;
        }
        this.f1629i.m1812g(interfaceC0181a);
        float fM1795n = m1795n();
        float highestVisibleX = (interfaceC0019a.getHighestVisibleX() - interfaceC0019a.getLowestVisibleX()) / Math.max(fM1795n, 1.0f);
        this.f1627g.m1861i(this.f1629i, iM1813a, iM1813a2, interfaceC0019a.getLowestVisibleX(), highestVisibleX, fM1795n);
        this.f1628h = highestVisibleX;
    }

    /* JADX INFO: renamed from: u */
    public final float[] m1801u(InterfaceC0181a interfaceC0181a, C0486e c0486e, float f9) {
        AbstractC6232n.m31003e(interfaceC0181a, "dataSet");
        AbstractC6232n.m31003e(c0486e, "trans");
        int iM1859f = this.f1627g.m1859f() * 2;
        if (this.f1630j.length < iM1859f) {
            this.f1630j = new float[iM1859f];
        }
        int iM1859f2 = this.f1627g.m1859f();
        for (int i8 = 0; i8 < iM1859f2; i8++) {
            C7773i c7773iMo670C = interfaceC0181a.mo670C(this.f1627g.m1860g()[i8]);
            int i9 = i8 * 2;
            this.f1630j[i9] = c7773iMo670C.m36072e();
            this.f1630j[i9 + 1] = m1797p(c7773iMo670C) * f9;
        }
        c0486e.m2369g(this.f1630j, iM1859f);
        return this.f1630j;
    }

    /* JADX INFO: renamed from: v */
    protected final boolean m1802v(InterfaceC0019a interfaceC0019a, InterfaceC0181a interfaceC0181a) {
        AbstractC6232n.m31003e(interfaceC0019a, "chart");
        AbstractC6232n.m31003e(interfaceC0181a, "set");
        return m1803w(interfaceC0181a) && m1805y(interfaceC0019a, interfaceC0181a) <= interfaceC0019a.getMaxVisibleCount();
    }

    /* JADX INFO: renamed from: w */
    protected final boolean m1803w(InterfaceC0182b interfaceC0182b) {
        AbstractC6232n.m31003e(interfaceC0182b, "set");
        if (interfaceC0182b.isVisible()) {
            return interfaceC0182b.mo680R() || interfaceC0182b.mo697p();
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public float m1804x(C7773i c7773i) {
        AbstractC6232n.m31003e(c7773i, "entry");
        return 0.0f;
    }

    /* JADX INFO: renamed from: y */
    protected final int m1805y(InterfaceC0019a interfaceC0019a, InterfaceC0181a interfaceC0181a) {
        AbstractC6232n.m31003e(interfaceC0019a, "chart");
        AbstractC6232n.m31003e(interfaceC0181a, "set");
        if (interfaceC0181a.mo685X() == 0) {
            return 0;
        }
        return Math.max(0, AbstractC6584d.m32088b(interfaceC0181a.mo688b(interfaceC0019a.getHighestVisibleX(), Float.NaN, AbstractC7772h.a.UP), 0) - AbstractC6584d.m32088b(interfaceC0181a.mo688b(interfaceC0019a.getLowestVisibleX(), Float.NaN, AbstractC7772h.a.DOWN), 0)) + 1;
    }
}
