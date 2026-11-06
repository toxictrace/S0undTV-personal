package p330j3;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.EnumC4429j;
import java.util.Map;
import p156R2.C2255h;
import p156R2.C2256i;
import p156R2.InterfaceC2253f;
import p156R2.InterfaceC2260m;
import p174T2.AbstractC2441l;
import p238a3.AbstractC3199p;
import p238a3.C3195l;
import p238a3.C3196m;
import p238a3.C3197n;
import p238a3.C3207x;
import p238a3.C3209z;
import p281e3.C5974c;
import p281e3.C5977f;
import p357m3.C6625a;
import p366n3.AbstractC6725k;
import p366n3.AbstractC6726l;
import p366n3.C6716b;

/* JADX INFO: renamed from: j3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6464a implements Cloneable {

    /* JADX INFO: renamed from: B */
    private Drawable f28522B;

    /* JADX INFO: renamed from: C */
    private int f28523C;

    /* JADX INFO: renamed from: G */
    private boolean f28527G;

    /* JADX INFO: renamed from: H */
    private Resources.Theme f28528H;

    /* JADX INFO: renamed from: I */
    private boolean f28529I;

    /* JADX INFO: renamed from: J */
    private boolean f28530J;

    /* JADX INFO: renamed from: K */
    private boolean f28531K;

    /* JADX INFO: renamed from: M */
    private boolean f28533M;

    /* JADX INFO: renamed from: n */
    private int f28534n;

    /* JADX INFO: renamed from: r */
    private Drawable f28538r;

    /* JADX INFO: renamed from: s */
    private int f28539s;

    /* JADX INFO: renamed from: t */
    private Drawable f28540t;

    /* JADX INFO: renamed from: u */
    private int f28541u;

    /* JADX INFO: renamed from: z */
    private boolean f28546z;

    /* JADX INFO: renamed from: o */
    private float f28535o = 1.0f;

    /* JADX INFO: renamed from: p */
    private AbstractC2441l f28536p = AbstractC2441l.f10269e;

    /* JADX INFO: renamed from: q */
    private EnumC4429j f28537q = EnumC4429j.NORMAL;

    /* JADX INFO: renamed from: v */
    private boolean f28542v = true;

    /* JADX INFO: renamed from: w */
    private int f28543w = -1;

    /* JADX INFO: renamed from: x */
    private int f28544x = -1;

    /* JADX INFO: renamed from: y */
    private InterfaceC2253f f28545y = C6625a.m32151c();

    /* JADX INFO: renamed from: A */
    private boolean f28521A = true;

    /* JADX INFO: renamed from: D */
    private C2256i f28524D = new C2256i();

    /* JADX INFO: renamed from: E */
    private Map f28525E = new C6716b();

    /* JADX INFO: renamed from: F */
    private Class f28526F = Object.class;

    /* JADX INFO: renamed from: L */
    private boolean f28532L = true;

    /* JADX INFO: renamed from: N */
    private boolean m31672N(int i8) {
        return m31673O(this.f28534n, i8);
    }

    /* JADX INFO: renamed from: O */
    private static boolean m31673O(int i8, int i9) {
        return (i8 & i9) != 0;
    }

    /* JADX INFO: renamed from: X */
    private AbstractC6464a m31674X(AbstractC3199p abstractC3199p, InterfaceC2260m interfaceC2260m) {
        return m31676e0(abstractC3199p, interfaceC2260m, false);
    }

    /* JADX INFO: renamed from: d0 */
    private AbstractC6464a m31675d0(AbstractC3199p abstractC3199p, InterfaceC2260m interfaceC2260m) {
        return m31676e0(abstractC3199p, interfaceC2260m, true);
    }

    /* JADX INFO: renamed from: e0 */
    private AbstractC6464a m31676e0(AbstractC3199p abstractC3199p, InterfaceC2260m interfaceC2260m, boolean z8) {
        AbstractC6464a abstractC6464aM31699n0 = z8 ? m31699n0(abstractC3199p, interfaceC2260m) : m31695Y(abstractC3199p, interfaceC2260m);
        abstractC6464aM31699n0.f28532L = true;
        return abstractC6464aM31699n0;
    }

    /* JADX INFO: renamed from: A */
    public final EnumC4429j m31678A() {
        return this.f28537q;
    }

    /* JADX INFO: renamed from: B */
    public final Class m31679B() {
        return this.f28526F;
    }

    /* JADX INFO: renamed from: C */
    public final InterfaceC2253f m31680C() {
        return this.f28545y;
    }

    /* JADX INFO: renamed from: D */
    public final float m31681D() {
        return this.f28535o;
    }

    /* JADX INFO: renamed from: E */
    public final Resources.Theme m31682E() {
        return this.f28528H;
    }

    /* JADX INFO: renamed from: F */
    public final Map m31683F() {
        return this.f28525E;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m31684G() {
        return this.f28533M;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m31685H() {
        return this.f28530J;
    }

    /* JADX INFO: renamed from: I */
    protected final boolean m31686I() {
        return this.f28529I;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m31687J(AbstractC6464a abstractC6464a) {
        return Float.compare(abstractC6464a.f28535o, this.f28535o) == 0 && this.f28539s == abstractC6464a.f28539s && AbstractC6726l.m32308e(this.f28538r, abstractC6464a.f28538r) && this.f28541u == abstractC6464a.f28541u && AbstractC6726l.m32308e(this.f28540t, abstractC6464a.f28540t) && this.f28523C == abstractC6464a.f28523C && AbstractC6726l.m32308e(this.f28522B, abstractC6464a.f28522B) && this.f28542v == abstractC6464a.f28542v && this.f28543w == abstractC6464a.f28543w && this.f28544x == abstractC6464a.f28544x && this.f28546z == abstractC6464a.f28546z && this.f28521A == abstractC6464a.f28521A && this.f28530J == abstractC6464a.f28530J && this.f28531K == abstractC6464a.f28531K && this.f28536p.equals(abstractC6464a.f28536p) && this.f28537q == abstractC6464a.f28537q && this.f28524D.equals(abstractC6464a.f28524D) && this.f28525E.equals(abstractC6464a.f28525E) && this.f28526F.equals(abstractC6464a.f28526F) && AbstractC6726l.m32308e(this.f28545y, abstractC6464a.f28545y) && AbstractC6726l.m32308e(this.f28528H, abstractC6464a.f28528H);
    }

    /* JADX INFO: renamed from: K */
    public final boolean m31688K() {
        return this.f28542v;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m31689L() {
        return m31672N(8);
    }

    /* JADX INFO: renamed from: M */
    boolean m31690M() {
        return this.f28532L;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m31691P() {
        return this.f28521A;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m31692Q() {
        return this.f28546z;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m31693R() {
        return m31672N(2048);
    }

    /* JADX INFO: renamed from: S */
    public final boolean m31694S() {
        return AbstractC6726l.m32324u(this.f28544x, this.f28543w);
    }

    /* JADX INFO: renamed from: T */
    public AbstractC6464a mo7779T() {
        this.f28527G = true;
        return m31677f0();
    }

    /* JADX INFO: renamed from: U */
    public AbstractC6464a mo7781U() {
        return m31695Y(AbstractC3199p.f13046e, new C3195l());
    }

    /* JADX INFO: renamed from: V */
    public AbstractC6464a mo7782V() {
        return m31674X(AbstractC3199p.f13045d, new C3196m());
    }

    /* JADX INFO: renamed from: W */
    public AbstractC6464a mo7783W() {
        return m31674X(AbstractC3199p.f13044c, new C3209z());
    }

    /* JADX INFO: renamed from: Y */
    final AbstractC6464a m31695Y(AbstractC3199p abstractC3199p, InterfaceC2260m interfaceC2260m) {
        if (this.f28529I) {
            return clone().m31695Y(abstractC3199p, interfaceC2260m);
        }
        mo7796i(abstractC3199p);
        return m31698m0(interfaceC2260m, false);
    }

    /* JADX INFO: renamed from: Z */
    public AbstractC6464a mo7784Z(int i8, int i9) {
        if (this.f28529I) {
            return clone().mo7784Z(i8, i9);
        }
        this.f28544x = i8;
        this.f28543w = i9;
        this.f28534n |= 512;
        return m31696g0();
    }

    /* JADX INFO: renamed from: a */
    public AbstractC6464a mo7785a(AbstractC6464a abstractC6464a) {
        if (this.f28529I) {
            return clone().mo7785a(abstractC6464a);
        }
        if (m31673O(abstractC6464a.f28534n, 2)) {
            this.f28535o = abstractC6464a.f28535o;
        }
        if (m31673O(abstractC6464a.f28534n, 262144)) {
            this.f28530J = abstractC6464a.f28530J;
        }
        if (m31673O(abstractC6464a.f28534n, 1048576)) {
            this.f28533M = abstractC6464a.f28533M;
        }
        if (m31673O(abstractC6464a.f28534n, 4)) {
            this.f28536p = abstractC6464a.f28536p;
        }
        if (m31673O(abstractC6464a.f28534n, 8)) {
            this.f28537q = abstractC6464a.f28537q;
        }
        if (m31673O(abstractC6464a.f28534n, 16)) {
            this.f28538r = abstractC6464a.f28538r;
            this.f28539s = 0;
            this.f28534n &= -33;
        }
        if (m31673O(abstractC6464a.f28534n, 32)) {
            this.f28539s = abstractC6464a.f28539s;
            this.f28538r = null;
            this.f28534n &= -17;
        }
        if (m31673O(abstractC6464a.f28534n, 64)) {
            this.f28540t = abstractC6464a.f28540t;
            this.f28541u = 0;
            this.f28534n &= -129;
        }
        if (m31673O(abstractC6464a.f28534n, 128)) {
            this.f28541u = abstractC6464a.f28541u;
            this.f28540t = null;
            this.f28534n &= -65;
        }
        if (m31673O(abstractC6464a.f28534n, 256)) {
            this.f28542v = abstractC6464a.f28542v;
        }
        if (m31673O(abstractC6464a.f28534n, 512)) {
            this.f28544x = abstractC6464a.f28544x;
            this.f28543w = abstractC6464a.f28543w;
        }
        if (m31673O(abstractC6464a.f28534n, 1024)) {
            this.f28545y = abstractC6464a.f28545y;
        }
        if (m31673O(abstractC6464a.f28534n, 4096)) {
            this.f28526F = abstractC6464a.f28526F;
        }
        if (m31673O(abstractC6464a.f28534n, 8192)) {
            this.f28522B = abstractC6464a.f28522B;
            this.f28523C = 0;
            this.f28534n &= -16385;
        }
        if (m31673O(abstractC6464a.f28534n, 16384)) {
            this.f28523C = abstractC6464a.f28523C;
            this.f28522B = null;
            this.f28534n &= -8193;
        }
        if (m31673O(abstractC6464a.f28534n, 32768)) {
            this.f28528H = abstractC6464a.f28528H;
        }
        if (m31673O(abstractC6464a.f28534n, 65536)) {
            this.f28521A = abstractC6464a.f28521A;
        }
        if (m31673O(abstractC6464a.f28534n, 131072)) {
            this.f28546z = abstractC6464a.f28546z;
        }
        if (m31673O(abstractC6464a.f28534n, 2048)) {
            this.f28525E.putAll(abstractC6464a.f28525E);
            this.f28532L = abstractC6464a.f28532L;
        }
        if (m31673O(abstractC6464a.f28534n, 524288)) {
            this.f28531K = abstractC6464a.f28531K;
        }
        if (!this.f28521A) {
            this.f28525E.clear();
            int i8 = this.f28534n;
            this.f28546z = false;
            this.f28534n = i8 & (-133121);
            this.f28532L = true;
        }
        this.f28534n |= abstractC6464a.f28534n;
        this.f28524D.m10641d(abstractC6464a.f28524D);
        return m31696g0();
    }

    /* JADX INFO: renamed from: a0 */
    public AbstractC6464a mo7786a0(int i8) {
        if (this.f28529I) {
            return clone().mo7786a0(i8);
        }
        this.f28541u = i8;
        int i9 = this.f28534n | 128;
        this.f28540t = null;
        this.f28534n = i9 & (-65);
        return m31696g0();
    }

    /* JADX INFO: renamed from: b */
    public AbstractC6464a mo7787b() {
        if (this.f28527G && !this.f28529I) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f28529I = true;
        return mo7779T();
    }

    /* JADX INFO: renamed from: b0 */
    public AbstractC6464a mo7788b0(Drawable drawable) {
        if (this.f28529I) {
            return clone().mo7788b0(drawable);
        }
        this.f28540t = drawable;
        int i8 = this.f28534n | 64;
        this.f28541u = 0;
        this.f28534n = i8 & (-129);
        return m31696g0();
    }

    /* JADX INFO: renamed from: c */
    public AbstractC6464a mo7789c() {
        return m31699n0(AbstractC3199p.f13046e, new C3195l());
    }

    /* JADX INFO: renamed from: c0 */
    public AbstractC6464a mo7790c0(EnumC4429j enumC4429j) {
        if (this.f28529I) {
            return clone().mo7790c0(enumC4429j);
        }
        this.f28537q = (EnumC4429j) AbstractC6725k.m32302e(enumC4429j);
        this.f28534n |= 8;
        return m31696g0();
    }

    /* JADX INFO: renamed from: d */
    public AbstractC6464a mo7791d() {
        return m31699n0(AbstractC3199p.f13045d, new C3197n());
    }

    @Override // 
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC6464a clone() {
        try {
            AbstractC6464a abstractC6464a = (AbstractC6464a) super.clone();
            C2256i c2256i = new C2256i();
            abstractC6464a.f28524D = c2256i;
            c2256i.m10641d(this.f28524D);
            C6716b c6716b = new C6716b();
            abstractC6464a.f28525E = c6716b;
            c6716b.putAll(this.f28525E);
            abstractC6464a.f28527G = false;
            abstractC6464a.f28529I = false;
            return abstractC6464a;
        } catch (CloneNotSupportedException e9) {
            throw new RuntimeException(e9);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC6464a) {
            return m31687J((AbstractC6464a) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public AbstractC6464a mo7793g(Class cls) {
        if (this.f28529I) {
            return clone().mo7793g(cls);
        }
        this.f28526F = (Class) AbstractC6725k.m32302e(cls);
        this.f28534n |= 4096;
        return m31696g0();
    }

    /* JADX INFO: renamed from: g0 */
    protected final AbstractC6464a m31696g0() {
        if (this.f28527G) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return m31677f0();
    }

    /* JADX INFO: renamed from: h */
    public AbstractC6464a mo7794h(AbstractC2441l abstractC2441l) {
        if (this.f28529I) {
            return clone().mo7794h(abstractC2441l);
        }
        this.f28536p = (AbstractC2441l) AbstractC6725k.m32302e(abstractC2441l);
        this.f28534n |= 4;
        return m31696g0();
    }

    /* JADX INFO: renamed from: h0 */
    public AbstractC6464a mo7795h0(C2255h c2255h, Object obj) {
        if (this.f28529I) {
            return clone().mo7795h0(c2255h, obj);
        }
        AbstractC6725k.m32302e(c2255h);
        AbstractC6725k.m32302e(obj);
        this.f28524D.m10642e(c2255h, obj);
        return m31696g0();
    }

    public int hashCode() {
        return AbstractC6726l.m32319p(this.f28528H, AbstractC6726l.m32319p(this.f28545y, AbstractC6726l.m32319p(this.f28526F, AbstractC6726l.m32319p(this.f28525E, AbstractC6726l.m32319p(this.f28524D, AbstractC6726l.m32319p(this.f28537q, AbstractC6726l.m32319p(this.f28536p, AbstractC6726l.m32320q(this.f28531K, AbstractC6726l.m32320q(this.f28530J, AbstractC6726l.m32320q(this.f28521A, AbstractC6726l.m32320q(this.f28546z, AbstractC6726l.m32318o(this.f28544x, AbstractC6726l.m32318o(this.f28543w, AbstractC6726l.m32320q(this.f28542v, AbstractC6726l.m32319p(this.f28522B, AbstractC6726l.m32318o(this.f28523C, AbstractC6726l.m32319p(this.f28540t, AbstractC6726l.m32318o(this.f28541u, AbstractC6726l.m32319p(this.f28538r, AbstractC6726l.m32318o(this.f28539s, AbstractC6726l.m32316m(this.f28535o)))))))))))))))))))));
    }

    /* JADX INFO: renamed from: i */
    public AbstractC6464a mo7796i(AbstractC3199p abstractC3199p) {
        return mo7795h0(AbstractC3199p.f13049h, (AbstractC3199p) AbstractC6725k.m32302e(abstractC3199p));
    }

    /* JADX INFO: renamed from: i0 */
    public AbstractC6464a mo7797i0(InterfaceC2253f interfaceC2253f) {
        if (this.f28529I) {
            return clone().mo7797i0(interfaceC2253f);
        }
        this.f28545y = (InterfaceC2253f) AbstractC6725k.m32302e(interfaceC2253f);
        this.f28534n |= 1024;
        return m31696g0();
    }

    /* JADX INFO: renamed from: j */
    public AbstractC6464a mo7798j() {
        return m31675d0(AbstractC3199p.f13044c, new C3209z());
    }

    /* JADX INFO: renamed from: j0 */
    public AbstractC6464a mo7799j0(float f9) {
        if (this.f28529I) {
            return clone().mo7799j0(f9);
        }
        if (f9 < 0.0f || f9 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f28535o = f9;
        this.f28534n |= 2;
        return m31696g0();
    }

    /* JADX INFO: renamed from: k0 */
    public AbstractC6464a mo7800k0(boolean z8) {
        if (this.f28529I) {
            return clone().mo7800k0(true);
        }
        this.f28542v = !z8;
        this.f28534n |= 256;
        return m31696g0();
    }

    /* JADX INFO: renamed from: l */
    public final AbstractC2441l m31697l() {
        return this.f28536p;
    }

    /* JADX INFO: renamed from: l0 */
    public AbstractC6464a mo7801l0(InterfaceC2260m interfaceC2260m) {
        return m31698m0(interfaceC2260m, true);
    }

    /* JADX INFO: renamed from: m0 */
    AbstractC6464a m31698m0(InterfaceC2260m interfaceC2260m, boolean z8) {
        if (this.f28529I) {
            return clone().m31698m0(interfaceC2260m, z8);
        }
        C3207x c3207x = new C3207x(interfaceC2260m, z8);
        m31701o0(Bitmap.class, interfaceC2260m, z8);
        m31701o0(Drawable.class, c3207x, z8);
        m31701o0(BitmapDrawable.class, c3207x.m14490c(), z8);
        m31701o0(C5974c.class, new C5977f(interfaceC2260m), z8);
        return m31696g0();
    }

    /* JADX INFO: renamed from: n0 */
    final AbstractC6464a m31699n0(AbstractC3199p abstractC3199p, InterfaceC2260m interfaceC2260m) {
        if (this.f28529I) {
            return clone().m31699n0(abstractC3199p, interfaceC2260m);
        }
        mo7796i(abstractC3199p);
        return mo7801l0(interfaceC2260m);
    }

    /* JADX INFO: renamed from: o */
    public final int m31700o() {
        return this.f28539s;
    }

    /* JADX INFO: renamed from: o0 */
    AbstractC6464a m31701o0(Class cls, InterfaceC2260m interfaceC2260m, boolean z8) {
        if (this.f28529I) {
            return clone().m31701o0(cls, interfaceC2260m, z8);
        }
        AbstractC6725k.m32302e(cls);
        AbstractC6725k.m32302e(interfaceC2260m);
        this.f28525E.put(cls, interfaceC2260m);
        int i8 = this.f28534n;
        this.f28521A = true;
        this.f28534n = 67584 | i8;
        this.f28532L = false;
        if (z8) {
            this.f28534n = i8 | 198656;
            this.f28546z = true;
        }
        return m31696g0();
    }

    /* JADX INFO: renamed from: p */
    public final Drawable m31702p() {
        return this.f28538r;
    }

    /* JADX INFO: renamed from: p0 */
    public AbstractC6464a mo7802p0(boolean z8) {
        if (this.f28529I) {
            return clone().mo7802p0(z8);
        }
        this.f28533M = z8;
        this.f28534n |= 1048576;
        return m31696g0();
    }

    /* JADX INFO: renamed from: q */
    public final Drawable m31703q() {
        return this.f28522B;
    }

    /* JADX INFO: renamed from: s */
    public final int m31704s() {
        return this.f28523C;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m31705t() {
        return this.f28531K;
    }

    /* JADX INFO: renamed from: u */
    public final C2256i m31706u() {
        return this.f28524D;
    }

    /* JADX INFO: renamed from: w */
    public final int m31707w() {
        return this.f28543w;
    }

    /* JADX INFO: renamed from: x */
    public final int m31708x() {
        return this.f28544x;
    }

    /* JADX INFO: renamed from: y */
    public final Drawable m31709y() {
        return this.f28540t;
    }

    /* JADX INFO: renamed from: z */
    public final int m31710z() {
        return this.f28541u;
    }

    /* JADX INFO: renamed from: f0 */
    private AbstractC6464a m31677f0() {
        return this;
    }
}
