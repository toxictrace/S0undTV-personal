package p448w3;

import android.graphics.DashPathEffect;
import java.util.ArrayList;
import java.util.List;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;
import p466y3.C7914a;
import p466y3.InterfaceC7918e;

/* JADX INFO: renamed from: w3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7716a extends AbstractC7717b {

    /* JADX INFO: renamed from: A */
    private boolean f33139A;

    /* JADX INFO: renamed from: C */
    private float f33141C;

    /* JADX INFO: renamed from: D */
    private float f33142D;

    /* JADX INFO: renamed from: E */
    private float f33143E;

    /* JADX INFO: renamed from: F */
    private float f33144F;

    /* JADX INFO: renamed from: G */
    private float f33145G;

    /* JADX INFO: renamed from: H */
    private boolean f33146H;

    /* JADX INFO: renamed from: I */
    private boolean f33147I;

    /* JADX INFO: renamed from: g */
    private InterfaceC7918e f33150g;

    /* JADX INFO: renamed from: n */
    private int f33157n;

    /* JADX INFO: renamed from: o */
    private int f33158o;

    /* JADX INFO: renamed from: q */
    private boolean f33160q;

    /* JADX INFO: renamed from: s */
    private boolean f33162s;

    /* JADX INFO: renamed from: w */
    private boolean f33166w;

    /* JADX INFO: renamed from: x */
    private DashPathEffect f33167x;

    /* JADX INFO: renamed from: y */
    private DashPathEffect f33168y;

    /* JADX INFO: renamed from: h */
    private int f33151h = -7829368;

    /* JADX INFO: renamed from: i */
    private float f33152i = 0.5f;

    /* JADX INFO: renamed from: j */
    private int f33153j = -7829368;

    /* JADX INFO: renamed from: k */
    private float f33154k = 0.5f;

    /* JADX INFO: renamed from: l */
    private float[] f33155l = new float[0];

    /* JADX INFO: renamed from: m */
    private float[] f33156m = new float[0];

    /* JADX INFO: renamed from: p */
    private int f33159p = 6;

    /* JADX INFO: renamed from: r */
    private float f33161r = 1.0f;

    /* JADX INFO: renamed from: t */
    private boolean f33163t = true;

    /* JADX INFO: renamed from: u */
    private boolean f33164u = true;

    /* JADX INFO: renamed from: v */
    private boolean f33165v = true;

    /* JADX INFO: renamed from: z */
    private final List f33169z = new ArrayList();

    /* JADX INFO: renamed from: B */
    private boolean f33140B = true;

    /* JADX INFO: renamed from: J */
    private int f33148J = 2;

    /* JADX INFO: renamed from: K */
    private int f33149K = 25;

    /* JADX INFO: renamed from: A */
    public final int m35448A() {
        return this.f33151h;
    }

    /* JADX INFO: renamed from: B */
    public final DashPathEffect m35449B() {
        return this.f33168y;
    }

    /* JADX INFO: renamed from: C */
    public final float m35450C() {
        return this.f33152i;
    }

    /* JADX INFO: renamed from: D */
    public final int m35451D() {
        return this.f33159p;
    }

    /* JADX INFO: renamed from: E */
    public final List m35452E() {
        return this.f33169z;
    }

    /* JADX INFO: renamed from: F */
    public final String m35453F() {
        int i8 = this.f33157n;
        String str = "";
        for (int i9 = 0; i9 < i8; i9++) {
            String strM35490y = m35490y(i9);
            if (str.length() < strM35490y.length()) {
                str = strM35490y;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: G */
    public final InterfaceC7918e m35454G() {
        InterfaceC7918e interfaceC7918e = this.f33150g;
        if (interfaceC7918e != null && (!(interfaceC7918e instanceof C7914a) || ((C7914a) interfaceC7918e).m37198b() == this.f33158o)) {
            return interfaceC7918e;
        }
        C7914a c7914a = new C7914a(this.f33158o);
        this.f33150g = c7914a;
        return c7914a;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m35455H() {
        return this.f33147I;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m35456I() {
        return this.f33146H;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m35457J() {
        return this.f33166w && this.f33157n > 0;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m35458K() {
        return this.f33164u;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m35459L() {
        return this.f33140B;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m35460M() {
        return this.f33163t;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m35461N() {
        return this.f33165v;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m35462O() {
        return this.f33139A;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m35463P() {
        return this.f33160q;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m35464Q() {
        return this.f33162s;
    }

    /* JADX INFO: renamed from: R */
    public final void m35465R(float f9) {
        this.f33147I = true;
        this.f33144F = f9;
        this.f33145G = Math.abs(f9 - this.f33143E);
    }

    /* JADX INFO: renamed from: S */
    public final void m35466S(float f9) {
        this.f33146H = true;
        this.f33143E = f9;
        this.f33145G = Math.abs(this.f33144F - f9);
    }

    /* JADX INFO: renamed from: T */
    public final void m35467T(float[] fArr) {
        AbstractC6232n.m31003e(fArr, "<set-?>");
        this.f33156m = fArr;
    }

    /* JADX INFO: renamed from: U */
    public final void m35468U(int i8) {
        this.f33158o = i8;
    }

    /* JADX INFO: renamed from: V */
    public final void m35469V(boolean z8) {
        this.f33164u = z8;
    }

    /* JADX INFO: renamed from: W */
    public final void m35470W(boolean z8) {
        this.f33163t = z8;
    }

    /* JADX INFO: renamed from: X */
    public final void m35471X(boolean z8) {
        this.f33165v = z8;
    }

    /* JADX INFO: renamed from: Y */
    public final void m35472Y(float[] fArr) {
        AbstractC6232n.m31003e(fArr, "<set-?>");
        this.f33155l = fArr;
    }

    /* JADX INFO: renamed from: Z */
    public final void m35473Z(int i8) {
        this.f33157n = i8;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m35474a0(int i8) {
        this.f33151h = i8;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m35475b0(float f9) {
        this.f33152i = f9;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m35476c0(int i8) {
        this.f33159p = AbstractC6584d.m32090d(AbstractC6584d.m32088b(i8, this.f33148J), this.f33149K);
    }

    /* JADX INFO: renamed from: l */
    public final void m35477l(float f9, float f10) {
        this.f33143E = f9;
        this.f33144F = f10;
        this.f33145G = Math.abs(f10 - f9);
    }

    /* JADX INFO: renamed from: m */
    public void mo35478m(float f9, float f10) {
        float f11 = this.f33146H ? this.f33143E : f9 - this.f33141C;
        float f12 = this.f33147I ? this.f33144F : f10 + this.f33142D;
        if (Math.abs(f12 - f11) == 0.0f) {
            float fM35479n = m35479n(f12);
            f12 += fM35479n;
            f11 -= fM35479n;
        }
        m35477l(f11, f12);
    }

    /* JADX INFO: renamed from: n */
    protected final float m35479n(float f9) {
        return Math.max(1.0f, Math.abs(f9) / 100.0f);
    }

    /* JADX INFO: renamed from: o */
    public final void m35480o(float f9, float f10, float f11) {
        this.f33168y = new DashPathEffect(new float[]{f9, f10}, f11);
    }

    /* JADX INFO: renamed from: p */
    public final int m35481p() {
        return this.f33153j;
    }

    /* JADX INFO: renamed from: q */
    public final DashPathEffect m35482q() {
        return this.f33167x;
    }

    /* JADX INFO: renamed from: r */
    public final float m35483r() {
        return this.f33154k;
    }

    /* JADX INFO: renamed from: s */
    public final float m35484s() {
        return this.f33144F;
    }

    /* JADX INFO: renamed from: t */
    public final float m35485t() {
        return this.f33143E;
    }

    /* JADX INFO: renamed from: u */
    public final float m35486u() {
        return this.f33145G;
    }

    /* JADX INFO: renamed from: v */
    public final float[] m35487v() {
        return this.f33156m;
    }

    /* JADX INFO: renamed from: w */
    public final float[] m35488w() {
        return this.f33155l;
    }

    /* JADX INFO: renamed from: x */
    public final int m35489x() {
        return this.f33157n;
    }

    /* JADX INFO: renamed from: y */
    public final String m35490y(int i8) {
        return (i8 < 0 || i8 >= this.f33157n) ? "" : m35454G().mo37197a(this.f33155l[i8], this);
    }

    /* JADX INFO: renamed from: z */
    public final float m35491z() {
        return this.f33161r;
    }
}
