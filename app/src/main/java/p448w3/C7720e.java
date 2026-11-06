package p448w3;

import android.graphics.DashPathEffect;
import android.graphics.Paint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p049F3.C0482a;
import p049F3.C0487f;
import p049F3.C0488g;
import p160R6.C2280l;
import p169S6.AbstractC2370p;
import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: w3.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7720e extends AbstractC7717b {

    /* JADX INFO: renamed from: A */
    private float f33179A;

    /* JADX INFO: renamed from: B */
    private float f33180B;

    /* JADX INFO: renamed from: i */
    private boolean f33186i;

    /* JADX INFO: renamed from: m */
    private boolean f33190m;

    /* JADX INFO: renamed from: r */
    private DashPathEffect f33195r;

    /* JADX INFO: renamed from: t */
    private float f33197t;

    /* JADX INFO: renamed from: x */
    private boolean f33201x;

    /* JADX INFO: renamed from: y */
    private float f33202y;

    /* JADX INFO: renamed from: z */
    private float f33203z;

    /* JADX INFO: renamed from: g */
    private List f33184g = AbstractC2370p.m11036j();

    /* JADX INFO: renamed from: h */
    private List f33185h = AbstractC2370p.m11036j();

    /* JADX INFO: renamed from: j */
    private c f33187j = c.LEFT;

    /* JADX INFO: renamed from: k */
    private e f33188k = e.BOTTOM;

    /* JADX INFO: renamed from: l */
    private d f33189l = d.HORIZONTAL;

    /* JADX INFO: renamed from: n */
    private a f33191n = a.LEFT_TO_RIGHT;

    /* JADX INFO: renamed from: o */
    private b f33192o = b.SQUARE;

    /* JADX INFO: renamed from: p */
    private float f33193p = 8.0f;

    /* JADX INFO: renamed from: q */
    private float f33194q = 3.0f;

    /* JADX INFO: renamed from: s */
    private float f33196s = 6.0f;

    /* JADX INFO: renamed from: u */
    private float f33198u = 5.0f;

    /* JADX INFO: renamed from: v */
    private float f33199v = 3.0f;

    /* JADX INFO: renamed from: w */
    private float f33200w = 0.95f;

    /* JADX INFO: renamed from: C */
    private final List f33181C = new ArrayList(16);

    /* JADX INFO: renamed from: D */
    private final List f33182D = new ArrayList(16);

    /* JADX INFO: renamed from: E */
    private final List f33183E = new ArrayList(16);

    /* JADX INFO: renamed from: w3.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT;


        /* JADX INFO: renamed from: q */
        private static final /* synthetic */ InterfaceC2980a f33207q = AbstractC2981b.m13799a(m35537b());
    }

    /* JADX INFO: renamed from: w3.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum b {
        NONE,
        EMPTY,
        DEFAULT,
        SQUARE,
        CIRCLE,
        LINE;


        /* JADX INFO: renamed from: u */
        private static final /* synthetic */ InterfaceC2980a f33215u = AbstractC2981b.m13799a(m35538b());
    }

    /* JADX INFO: renamed from: w3.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum c {
        LEFT,
        CENTER,
        RIGHT;


        /* JADX INFO: renamed from: r */
        private static final /* synthetic */ InterfaceC2980a f33220r = AbstractC2981b.m13799a(m35539b());
    }

    /* JADX INFO: renamed from: w3.e$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum d {
        HORIZONTAL,
        VERTICAL;


        /* JADX INFO: renamed from: q */
        private static final /* synthetic */ InterfaceC2980a f33224q = AbstractC2981b.m13799a(m35540b());
    }

    /* JADX INFO: renamed from: w3.e$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum e {
        TOP,
        CENTER,
        BOTTOM;


        /* JADX INFO: renamed from: r */
        private static final /* synthetic */ InterfaceC2980a f33229r = AbstractC2981b.m13799a(m35541b());
    }

    /* JADX INFO: renamed from: w3.e$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final /* synthetic */ class f {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33230a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.VERTICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f33230a = iArr;
        }
    }

    public C7720e() {
        m35500i(10.0f);
        m35501j(5.0f);
        m35502k(3.0f);
    }

    /* JADX INFO: renamed from: A */
    public final float m35506A(Paint paint) {
        AbstractC6232n.m31003e(paint, "p");
        float fM2378e = C0487f.f2093a.m2378e(this.f33198u);
        float f9 = 0.0f;
        float f10 = 0.0f;
        for (C7721f c7721f : this.f33184g) {
            C0487f c0487f = C0487f.f2093a;
            float fM2378e2 = c0487f.m2378e(Float.isNaN(c7721f.m35546e()) ? this.f33193p : c7721f.m35546e());
            if (fM2378e2 > f10) {
                f10 = fM2378e2;
            }
            String strM35547f = c7721f.m35547f();
            if (strM35547f != null) {
                float fM2377d = c0487f.m2377d(paint, strM35547f);
                if (fM2377d > f9) {
                    f9 = fM2377d;
                }
            }
        }
        return f9 + f10 + fM2378e;
    }

    /* JADX INFO: renamed from: B */
    public final float m35507B() {
        return this.f33203z;
    }

    /* JADX INFO: renamed from: C */
    public final float m35508C() {
        return this.f33202y;
    }

    /* JADX INFO: renamed from: D */
    public final d m35509D() {
        return this.f33189l;
    }

    /* JADX INFO: renamed from: E */
    public final float m35510E() {
        return this.f33199v;
    }

    /* JADX INFO: renamed from: F */
    public final e m35511F() {
        return this.f33188k;
    }

    /* JADX INFO: renamed from: G */
    public final float m35512G() {
        return this.f33196s;
    }

    /* JADX INFO: renamed from: H */
    public final float m35513H() {
        return this.f33197t;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m35514I() {
        return this.f33190m;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m35515J() {
        return this.f33186i;
    }

    /* JADX INFO: renamed from: K */
    public final void m35516K(List list) {
        AbstractC6232n.m31003e(list, "computed");
        boolean z8 = this.f33186i;
        m35517L(list);
        this.f33186i = z8;
    }

    /* JADX INFO: renamed from: L */
    public final void m35517L(List list) {
        AbstractC6232n.m31003e(list, "value");
        this.f33184g = list;
        this.f33186i = true;
    }

    /* JADX INFO: renamed from: M */
    public final void m35518M(float f9) {
        this.f33193p = f9;
    }

    /* JADX INFO: renamed from: N */
    public final void m35519N(float f9) {
        this.f33198u = f9;
    }

    /* JADX INFO: renamed from: O */
    public final void m35520O(c cVar) {
        AbstractC6232n.m31003e(cVar, "<set-?>");
        this.f33187j = cVar;
    }

    /* JADX INFO: renamed from: P */
    public final void m35521P(e eVar) {
        AbstractC6232n.m31003e(eVar, "<set-?>");
        this.f33188k = eVar;
    }

    /* JADX INFO: renamed from: l */
    public final void m35522l(Paint paint, C0488g c0488g) {
        float f9;
        float f10;
        float f11;
        float f12;
        AbstractC6232n.m31003e(paint, "labelPaint");
        AbstractC6232n.m31003e(c0488g, "viewPortHandler");
        C0487f c0487f = C0487f.f2093a;
        float fM2378e = c0487f.m2378e(this.f33193p);
        float fM2378e2 = c0487f.m2378e(this.f33199v);
        float fM2378e3 = c0487f.m2378e(this.f33198u);
        float fM2378e4 = c0487f.m2378e(this.f33196s);
        float fM2378e5 = c0487f.m2378e(this.f33197t);
        boolean z8 = this.f33201x;
        List list = this.f33184g;
        int size = list.size();
        this.f33180B = m35506A(paint);
        this.f33179A = m35536z(paint);
        int i8 = f.f33230a[this.f33189l.ordinal()];
        if (i8 == 1) {
            float fM2372l = C0487f.m2372l(c0487f, paint, null, 2, null);
            float fMax = 0.0f;
            float f13 = 0.0f;
            float fM2377d = 0.0f;
            boolean z9 = false;
            for (int i9 = 0; i9 < size; i9++) {
                C7721f c7721f = (C7721f) list.get(i9);
                boolean z10 = c7721f.m35542a() != b.NONE;
                float fM2378e6 = Float.isNaN(c7721f.m35546e()) ? fM2378e : C0487f.f2093a.m2378e(c7721f.m35546e());
                String strM35547f = c7721f.m35547f();
                if (!z9) {
                    fM2377d = 0.0f;
                }
                if (z10) {
                    if (z9) {
                        fM2377d += fM2378e2;
                    }
                    fM2377d += fM2378e6;
                }
                if (strM35547f != null) {
                    if (!z10 || z9) {
                        if (z9) {
                            float fMax2 = Math.max(fMax, fM2377d);
                            f9 = f13 + fM2372l + fM2378e5;
                            z9 = false;
                            f10 = fMax2;
                            f11 = 0.0f;
                        }
                        float f14 = f9 + fM2372l + fM2378e5;
                        fM2377d = f11 + C0487f.f2093a.m2377d(paint, strM35547f);
                        fMax = f10;
                        f13 = f14;
                    } else {
                        fM2377d += fM2378e3;
                    }
                    float f15 = f13;
                    f10 = fMax;
                    f11 = fM2377d;
                    f9 = f15;
                    float f16 = f9 + fM2372l + fM2378e5;
                    fM2377d = f11 + C0487f.f2093a.m2377d(paint, strM35547f);
                    fMax = f10;
                    f13 = f16;
                } else {
                    fM2377d += fM2378e6;
                    if (i9 < size - 1) {
                        fM2377d += fM2378e2;
                    }
                    z9 = true;
                }
                fMax = Math.max(fMax, fM2377d);
            }
            this.f33202y = fMax;
            this.f33203z = f13;
        } else {
            if (i8 != 2) {
                throw new C2280l();
            }
            float fM2372l2 = C0487f.m2372l(c0487f, paint, null, 2, null);
            float fM2373n = C0487f.m2373n(c0487f, paint, null, 2, null) + fM2378e5;
            float fM2431o = c0488g.m2431o() * this.f33200w;
            this.f33182D.clear();
            this.f33181C.clear();
            this.f33183E.clear();
            int i10 = -1;
            float f17 = 0.0f;
            int i11 = 0;
            float fMax3 = 0.0f;
            float f18 = 0.0f;
            while (i11 < size) {
                C7721f c7721f2 = (C7721f) list.get(i11);
                float f19 = fM2431o;
                boolean z11 = c7721f2.m35542a() != b.NONE;
                float fM2378e7 = Float.isNaN(c7721f2.m35546e()) ? fM2378e : C0487f.f2093a.m2378e(c7721f2.m35546e());
                String strM35547f2 = c7721f2.m35547f();
                float f20 = fM2378e7;
                float f21 = fM2378e;
                this.f33182D.add(Boolean.FALSE);
                float f22 = i10 == -1 ? 0.0f : f17 + fM2378e2;
                if (strM35547f2 != null) {
                    this.f33181C.add(C0487f.f2093a.m2375b(paint, strM35547f2));
                    f17 = f22 + (z11 ? fM2378e3 + f20 : 0.0f) + ((C0482a) this.f33181C.get(i11)).f2066p;
                } else {
                    float f23 = f22;
                    this.f33181C.add(C0482a.f2064r.m2340a(0.0f, 0.0f));
                    f17 = f23 + (z11 != 0 ? f20 : 0.0f);
                    if (i10 == -1) {
                        i10 = i11;
                    }
                }
                if (strM35547f2 != null || i11 == size - 1) {
                    float f24 = f18;
                    float f25 = f24 == 0.0f ? 0.0f : fM2378e4;
                    if (!z8 || f24 == 0.0f || f19 - f24 >= f25 + f17) {
                        f12 = f24 + f25 + f17;
                    } else {
                        this.f33183E.add(C0482a.f2064r.m2340a(f24, fM2372l2));
                        fMax3 = Math.max(fMax3, f24);
                        this.f33182D.set(i10 > -1 ? i10 : i11, Boolean.TRUE);
                        f12 = f17;
                    }
                    if (i11 == size - 1) {
                        this.f33183E.add(C0482a.f2064r.m2340a(f12, fM2372l2));
                        fMax3 = Math.max(fMax3, f12);
                    }
                    f18 = f12;
                } else {
                    fM2378e2 = fM2378e2;
                }
                if (strM35547f2 != null) {
                    i10 = -1;
                }
                i11++;
                fM2378e2 = fM2378e2;
                fM2431o = f19;
                fM2378e = f21;
            }
            this.f33202y = fMax3;
            this.f33203z = fM2372l2 + ((fM2372l2 + fM2373n) * (this.f33183E.isEmpty() ? 0 : this.f33183E.size() - 1));
        }
        float f26 = this.f33203z;
        C0487f c0487f2 = C0487f.f2093a;
        this.f33203z = f26 + c0487f2.m2378e(m35496e());
        this.f33202y += c0487f2.m2378e(m35495d());
    }

    /* JADX INFO: renamed from: m */
    public final List m35523m() {
        return this.f33182D;
    }

    /* JADX INFO: renamed from: n */
    public final List m35524n() {
        return this.f33181C;
    }

    /* JADX INFO: renamed from: o */
    public final List m35525o() {
        return this.f33183E;
    }

    /* JADX INFO: renamed from: p */
    public final a m35526p() {
        return this.f33191n;
    }

    /* JADX INFO: renamed from: q */
    public final List m35527q() {
        return this.f33184g;
    }

    /* JADX INFO: renamed from: r */
    public final List m35528r() {
        return this.f33185h;
    }

    /* JADX INFO: renamed from: s */
    public final b m35529s() {
        return this.f33192o;
    }

    /* JADX INFO: renamed from: t */
    public final DashPathEffect m35530t() {
        return this.f33195r;
    }

    /* JADX INFO: renamed from: u */
    public final float m35531u() {
        return this.f33194q;
    }

    /* JADX INFO: renamed from: v */
    public final float m35532v() {
        return this.f33193p;
    }

    /* JADX INFO: renamed from: w */
    public final float m35533w() {
        return this.f33198u;
    }

    /* JADX INFO: renamed from: x */
    public final c m35534x() {
        return this.f33187j;
    }

    /* JADX INFO: renamed from: y */
    public final float m35535y() {
        return this.f33200w;
    }

    /* JADX INFO: renamed from: z */
    public final float m35536z(Paint paint) {
        AbstractC6232n.m31003e(paint, "p");
        Iterator it = this.f33184g.iterator();
        float f9 = 0.0f;
        while (it.hasNext()) {
            String strM35547f = ((C7721f) it.next()).m35547f();
            if (strM35547f != null) {
                float fM2374a = C0487f.f2093a.m2374a(paint, strM35547f);
                if (fM2374a > f9) {
                    f9 = fM2374a;
                }
            }
        }
        return f9;
    }
}
