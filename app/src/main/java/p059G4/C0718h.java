package p059G4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import com.google.android.material.drawable.AbstractC5457d;
import java.util.BitSet;
import p014B4.AbstractC0186a;
import p050F4.C0489a;
import p126O.AbstractC1765c;
import p278e0.AbstractC5961i;
import p278e0.C5963k;
import p278e0.C5964l;
import p395q4.AbstractC6951a;
import p458x4.AbstractC7778a;
import p476z4.C8001a;

/* JADX INFO: renamed from: G4.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0718h extends Drawable implements InterfaceC0726p {

    /* JADX INFO: renamed from: S */
    private static final String f3008S = "h";

    /* JADX INFO: renamed from: T */
    static final C0723m f3009T = C0723m.m3278f().m3329q(0, 0.0f).m3326m();

    /* JADX INFO: renamed from: U */
    private static final Paint f3010U;

    /* JADX INFO: renamed from: V */
    private static final e[] f3011V;

    /* JADX INFO: renamed from: A */
    private final Region f3012A;

    /* JADX INFO: renamed from: B */
    private final Paint f3013B;

    /* JADX INFO: renamed from: C */
    private final Paint f3014C;

    /* JADX INFO: renamed from: D */
    private final C0489a f3015D;

    /* JADX INFO: renamed from: E */
    private final C0724n.b f3016E;

    /* JADX INFO: renamed from: F */
    private final C0724n f3017F;

    /* JADX INFO: renamed from: G */
    private PorterDuffColorFilter f3018G;

    /* JADX INFO: renamed from: H */
    private PorterDuffColorFilter f3019H;

    /* JADX INFO: renamed from: I */
    private int f3020I;

    /* JADX INFO: renamed from: J */
    private final RectF f3021J;

    /* JADX INFO: renamed from: K */
    private boolean f3022K;

    /* JADX INFO: renamed from: L */
    private boolean f3023L;

    /* JADX INFO: renamed from: M */
    private C0723m f3024M;

    /* JADX INFO: renamed from: N */
    private C5964l f3025N;

    /* JADX INFO: renamed from: O */
    C5963k[] f3026O;

    /* JADX INFO: renamed from: P */
    private float[] f3027P;

    /* JADX INFO: renamed from: Q */
    private float[] f3028Q;

    /* JADX INFO: renamed from: R */
    private d f3029R;

    /* JADX INFO: renamed from: n */
    private final C0723m.c f3030n;

    /* JADX INFO: renamed from: o */
    private c f3031o;

    /* JADX INFO: renamed from: p */
    private final C0725o.g[] f3032p;

    /* JADX INFO: renamed from: q */
    private final C0725o.g[] f3033q;

    /* JADX INFO: renamed from: r */
    private final BitSet f3034r;

    /* JADX INFO: renamed from: s */
    private boolean f3035s;

    /* JADX INFO: renamed from: t */
    private boolean f3036t;

    /* JADX INFO: renamed from: u */
    private final Matrix f3037u;

    /* JADX INFO: renamed from: v */
    private final Path f3038v;

    /* JADX INFO: renamed from: w */
    private final Path f3039w;

    /* JADX INFO: renamed from: x */
    private final RectF f3040x;

    /* JADX INFO: renamed from: y */
    private final RectF f3041y;

    /* JADX INFO: renamed from: z */
    private final Region f3042z;

    /* JADX INFO: renamed from: G4.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements C0723m.c {
        a() {
        }

        @Override // p059G4.C0723m.c
        /* JADX INFO: renamed from: a */
        public InterfaceC0714d mo3257a(InterfaceC0714d interfaceC0714d) {
            return interfaceC0714d instanceof C0720j ? interfaceC0714d : new C0712b(-C0718h.this.m3185J(), interfaceC0714d);
        }
    }

    /* JADX INFO: renamed from: G4.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements C0724n.b {
        b() {
        }

        @Override // p059G4.C0724n.b
        /* JADX INFO: renamed from: a */
        public void mo3258a(C0725o c0725o, Matrix matrix, int i8) {
            C0718h.this.f3034r.set(i8, c0725o.m3365e());
            C0718h.this.f3032p[i8] = c0725o.m3366f(matrix);
        }

        @Override // p059G4.C0724n.b
        /* JADX INFO: renamed from: b */
        public void mo3259b(C0725o c0725o, Matrix matrix, int i8) {
            C0718h.this.f3034r.set(i8 + 4, c0725o.m3365e());
            C0718h.this.f3033q[i8] = c0725o.m3366f(matrix);
        }
    }

    /* JADX INFO: renamed from: G4.h$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo3260a(float f9);
    }

    /* JADX INFO: renamed from: G4.h$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class e extends AbstractC5961i {

        /* JADX INFO: renamed from: b */
        private final int f3067b;

        e(int i8) {
            super("cornerSizeAtIndex" + i8);
            this.f3067b = i8;
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo3261a(C0718h c0718h) {
            if (c0718h.f3027P != null) {
                return c0718h.f3027P[this.f3067b];
            }
            return 0.0f;
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo3262b(C0718h c0718h, float f9) {
            if (c0718h.f3027P == null || c0718h.f3027P[this.f3067b] == f9) {
                return;
            }
            c0718h.f3027P[this.f3067b] = f9;
            if (c0718h.f3029R != null) {
                c0718h.f3029R.mo3260a(c0718h.m3221A());
            }
            c0718h.invalidateSelf();
        }
    }

    static {
        int i8 = 0;
        Paint paint = new Paint(1);
        f3010U = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        f3011V = new e[4];
        while (true) {
            e[] eVarArr = f3011V;
            if (i8 >= eVarArr.length) {
                return;
            }
            eVarArr[i8] = new e(i8);
            i8++;
        }
    }

    public C0718h() {
        this(new C0723m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public float m3185J() {
        if (m3188Q()) {
            return this.f3014C.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: O */
    private boolean m3186O() {
        c cVar = this.f3031o;
        int i8 = cVar.f3061q;
        if (i8 == 1 || cVar.f3062r <= 0) {
            return false;
        }
        return i8 == 2 || m3237Z();
    }

    /* JADX INFO: renamed from: P */
    private boolean m3187P() {
        Paint.Style style = this.f3031o.f3066v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    /* JADX INFO: renamed from: Q */
    private boolean m3188Q() {
        Paint.Style style = this.f3031o.f3066v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f3014C.getStrokeWidth() > 0.0f;
    }

    /* JADX INFO: renamed from: S */
    private void m3189S() {
        super.invalidateSelf();
    }

    /* JADX INFO: renamed from: T */
    private boolean m3190T() {
        for (C5963k c5963k : this.f3026O) {
            if (c5963k != null && c5963k.m29921f()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: W */
    private void m3191W(Canvas canvas) {
        if (m3186O()) {
            canvas.save();
            m3193Y(canvas);
            if (!this.f3022K) {
                m3215t(canvas);
                canvas.restore();
                return;
            }
            Rect bounds = getBounds();
            int iWidth = (int) (this.f3021J.width() - bounds.width());
            int iHeight = (int) (this.f3021J.height() - bounds.height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path. extra width: " + iWidth + " extra height: " + iHeight + " path bounds: " + this.f3021J);
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.f3021J.width()) + (this.f3031o.f3062r * 2) + iWidth, ((int) this.f3021J.height()) + (this.f3031o.f3062r * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            int i8 = bounds.left;
            int i9 = this.f3031o.f3062r;
            float f9 = (i8 - i9) - iWidth;
            float f10 = (bounds.top - i9) - iHeight;
            canvas2.translate(-f9, -f10);
            m3215t(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f9, f10, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: X */
    private static int m3192X(int i8, int i9) {
        return (i8 * (i9 + (i9 >>> 7))) >>> 8;
    }

    /* JADX INFO: renamed from: Y */
    private void m3193Y(Canvas canvas) {
        canvas.translate(m3227G(), m3228H());
    }

    /* JADX INFO: renamed from: j */
    private PorterDuffColorFilter m3202j(Paint paint, boolean z8) {
        if (!z8) {
            return null;
        }
        int color = paint.getColor();
        int iM3253r = m3253r(color);
        this.f3020I = iM3253r;
        if (iM3253r != color) {
            return new PorterDuffColorFilter(iM3253r, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    /* JADX INFO: renamed from: j0 */
    private void m3203j0(C0728r c0728r) {
        c cVar = this.f3031o;
        if (cVar.f3045a != c0728r) {
            cVar.f3045a = c0728r;
            m3212r0(getState(), true);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: k */
    private void m3204k(RectF rectF, Path path) {
        m3248l(rectF, path);
        if (this.f3031o.f3054j != 1.0f) {
            this.f3037u.reset();
            Matrix matrix = this.f3037u;
            float f9 = this.f3031o.f3054j;
            matrix.setScale(f9, f9, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f3037u);
        }
        path.computeBounds(this.f3021J, true);
    }

    /* JADX INFO: renamed from: n */
    private float m3205n(RectF rectF, C0723m c0723m, float[] fArr) {
        if (fArr == null) {
            if (c0723m.m3292D(rectF)) {
                return c0723m.m3304z().mo3178a(rectF);
            }
            return -1.0f;
        }
        if (this.f3023L) {
            return fArr[0];
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: o */
    private void m3206o() {
        this.f3017F.m3351d(this.f3024M, this.f3028Q, this.f3031o.f3055k, m3220z(), null, this.f3039w);
    }

    /* JADX INFO: renamed from: o0 */
    private boolean m3207o0() {
        return m3186O() || !m3236V();
    }

    /* JADX INFO: renamed from: p */
    private PorterDuffColorFilter m3208p(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z8) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z8) {
            colorForState = m3253r(colorForState);
        }
        this.f3020I = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    /* JADX INFO: renamed from: p0 */
    private boolean m3209p0(int[] iArr) {
        boolean z8;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f3031o.f3048d == null || color2 == (colorForState2 = this.f3031o.f3048d.getColorForState(iArr, (color2 = this.f3013B.getColor())))) {
            z8 = false;
        } else {
            this.f3013B.setColor(colorForState2);
            z8 = true;
        }
        if (this.f3031o.f3049e == null || color == (colorForState = this.f3031o.f3049e.getColorForState(iArr, (color = this.f3014C.getColor())))) {
            return z8;
        }
        this.f3014C.setColor(colorForState);
        return true;
    }

    /* JADX INFO: renamed from: q */
    private PorterDuffColorFilter m3210q(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z8) {
        return (colorStateList == null || mode == null) ? m3202j(paint, z8) : m3208p(colorStateList, mode, z8);
    }

    /* JADX INFO: renamed from: q0 */
    private void m3211q0(int[] iArr) {
        m3212r0(iArr, false);
    }

    /* JADX INFO: renamed from: r0 */
    private void m3212r0(int[] iArr, boolean z8) {
        RectF rectFM3256y = m3256y();
        if (!this.f3031o.f3045a.mo3277e() || rectFM3256y.isEmpty()) {
            return;
        }
        boolean z9 = z8 | (this.f3025N == null);
        if (this.f3027P == null) {
            this.f3027P = new float[4];
        }
        C0723m c0723mMo3274b = this.f3031o.f3045a.mo3274b(iArr);
        boolean z10 = AbstractC0186a.m729a(this.f3027P) && c0723mMo3274b.m3292D(m3256y());
        this.f3023L = z10;
        if (!z10) {
            this.f3035s = true;
            this.f3036t = true;
        }
        for (int i8 = 0; i8 < 4; i8++) {
            float fMo3178a = this.f3017F.m3352f(i8, c0723mMo3274b).mo3178a(rectFM3256y);
            if (z9) {
                this.f3027P[i8] = fMo3178a;
            }
            C5963k c5963k = this.f3026O[i8];
            if (c5963k != null) {
                c5963k.m29954l(fMo3178a);
                if (z9) {
                    this.f3026O[i8].m29958q();
                }
            }
        }
        if (z9) {
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: s */
    public static C0718h m3213s(Context context, float f9, ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(AbstractC7778a.m36083c(context, AbstractC6951a.f30074e, C0718h.class.getSimpleName()));
        }
        C0718h c0718h = new C0718h();
        c0718h.m3234R(context);
        c0718h.m3241d0(colorStateList);
        c0718h.m3240c0(f9);
        return c0718h;
    }

    /* JADX INFO: renamed from: s0 */
    private void m3214s0() {
        this.f3024M = m3229I().m3294F(this.f3030n);
        float[] fArr = this.f3027P;
        if (fArr == null) {
            this.f3028Q = null;
            return;
        }
        if (this.f3028Q == null) {
            this.f3028Q = new float[fArr.length];
        }
        float fM3185J = m3185J();
        int i8 = 0;
        while (true) {
            float[] fArr2 = this.f3027P;
            if (i8 >= fArr2.length) {
                return;
            }
            this.f3028Q[i8] = Math.max(0.0f, fArr2[i8] - fM3185J);
            i8++;
        }
    }

    /* JADX INFO: renamed from: t */
    private void m3215t(Canvas canvas) {
        if (this.f3034r.cardinality() > 0) {
            Log.w(f3008S, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f3031o.f3063s != 0) {
            canvas.drawPath(this.f3038v, this.f3015D.m2445c());
        }
        for (int i8 = 0; i8 < 4; i8++) {
            this.f3032p[i8].m3401a(this.f3015D, this.f3031o.f3062r, canvas);
            this.f3033q[i8].m3401a(this.f3015D, this.f3031o.f3062r, canvas);
        }
        if (this.f3022K) {
            int iM3227G = m3227G();
            int iM3228H = m3228H();
            canvas.translate(-iM3227G, -iM3228H);
            canvas.drawPath(this.f3038v, f3010U);
            canvas.translate(iM3227G, iM3228H);
        }
    }

    /* JADX INFO: renamed from: t0 */
    private boolean m3216t0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f3018G;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f3019H;
        c cVar = this.f3031o;
        this.f3018G = m3210q(cVar.f3051g, cVar.f3052h, this.f3013B, true);
        c cVar2 = this.f3031o;
        this.f3019H = m3210q(cVar2.f3050f, cVar2.f3052h, this.f3014C, false);
        c cVar3 = this.f3031o;
        if (cVar3.f3065u) {
            this.f3015D.m2446d(cVar3.f3051g.getColorForState(getState(), 0));
        }
        return (AbstractC1765c.m8430a(porterDuffColorFilter, this.f3018G) && AbstractC1765c.m8430a(porterDuffColorFilter2, this.f3019H)) ? false : true;
    }

    /* JADX INFO: renamed from: u */
    private void m3217u(Canvas canvas) {
        m3219v(canvas, this.f3013B, this.f3038v, this.f3031o.f3045a.mo3276d(), this.f3027P, m3256y());
    }

    /* JADX INFO: renamed from: u0 */
    private void m3218u0() {
        float fM3233N = m3233N();
        this.f3031o.f3062r = (int) Math.ceil(0.75f * fM3233N);
        this.f3031o.f3063s = (int) Math.ceil(fM3233N * 0.25f);
        m3216t0();
        if (m3207o0()) {
            invalidateSelf();
        } else {
            m3189S();
        }
    }

    /* JADX INFO: renamed from: v */
    private void m3219v(Canvas canvas, Paint paint, Path path, C0723m c0723m, float[] fArr, RectF rectF) {
        float fM3205n = m3205n(rectF, c0723m, fArr);
        if (fM3205n < 0.0f) {
            canvas.drawPath(path, paint);
        } else {
            float f9 = fM3205n * this.f3031o.f3055k;
            canvas.drawRoundRect(rectF, f9, f9, paint);
        }
    }

    /* JADX INFO: renamed from: z */
    private RectF m3220z() {
        this.f3041y.set(m3256y());
        float fM3185J = m3185J();
        this.f3041y.inset(fM3185J, fM3185J);
        return this.f3041y;
    }

    /* JADX INFO: renamed from: A */
    public float m3221A() {
        float fMo3178a;
        float fMo3178a2;
        float[] fArr = this.f3027P;
        if (fArr != null) {
            fMo3178a = (fArr[3] + fArr[2]) - fArr[1];
            fMo3178a2 = fArr[0];
        } else {
            RectF rectFM3256y = m3256y();
            fMo3178a = (this.f3017F.m3352f(3, m3229I()).mo3178a(rectFM3256y) + this.f3017F.m3352f(2, m3229I()).mo3178a(rectFM3256y)) - this.f3017F.m3352f(1, m3229I()).mo3178a(rectFM3256y);
            fMo3178a2 = this.f3017F.m3352f(0, m3229I()).mo3178a(rectFM3256y);
        }
        return (fMo3178a - fMo3178a2) / 2.0f;
    }

    /* JADX INFO: renamed from: B */
    public float m3222B() {
        return this.f3031o.f3059o;
    }

    /* JADX INFO: renamed from: C */
    public ColorStateList m3223C() {
        return this.f3031o.f3048d;
    }

    /* JADX INFO: renamed from: D */
    public float m3224D() {
        return this.f3031o.f3055k;
    }

    /* JADX INFO: renamed from: E */
    public float m3225E() {
        return this.f3031o.f3058n;
    }

    /* JADX INFO: renamed from: F */
    public Path m3226F() {
        return this.f3038v;
    }

    /* JADX INFO: renamed from: G */
    public int m3227G() {
        c cVar = this.f3031o;
        return (int) (((double) cVar.f3063s) * Math.sin(Math.toRadians(cVar.f3064t)));
    }

    /* JADX INFO: renamed from: H */
    public int m3228H() {
        c cVar = this.f3031o;
        return (int) (((double) cVar.f3063s) * Math.cos(Math.toRadians(cVar.f3064t)));
    }

    /* JADX INFO: renamed from: I */
    public C0723m m3229I() {
        return this.f3031o.f3045a.mo3276d();
    }

    /* JADX INFO: renamed from: K */
    public float m3230K() {
        float[] fArr = this.f3027P;
        return fArr != null ? fArr[3] : this.f3031o.f3045a.mo3276d().m3304z().mo3178a(m3256y());
    }

    /* JADX INFO: renamed from: L */
    public float m3231L() {
        float[] fArr = this.f3027P;
        return fArr != null ? fArr[0] : this.f3031o.f3045a.mo3276d().m3290B().mo3178a(m3256y());
    }

    /* JADX INFO: renamed from: M */
    public float m3232M() {
        return this.f3031o.f3060p;
    }

    /* JADX INFO: renamed from: N */
    public float m3233N() {
        return m3222B() + m3232M();
    }

    /* JADX INFO: renamed from: R */
    public void m3234R(Context context) {
        this.f3031o.f3046b = new C8001a(context);
        m3218u0();
    }

    /* JADX INFO: renamed from: U */
    public boolean m3235U() {
        C8001a c8001a = this.f3031o.f3046b;
        return c8001a != null && c8001a.m37515d();
    }

    /* JADX INFO: renamed from: V */
    public boolean m3236V() {
        if (this.f3031o.f3045a.mo3274b(getState()).m3292D(m3256y())) {
            return this.f3027P == null || this.f3023L;
        }
        return false;
    }

    /* JADX INFO: renamed from: Z */
    public boolean m3237Z() {
        return (m3236V() || this.f3038v.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    /* JADX INFO: renamed from: a0 */
    public void m3238a0(InterfaceC0714d interfaceC0714d) {
        setShapeAppearanceModel(this.f3031o.f3045a.mo3275c(interfaceC0714d));
    }

    /* JADX INFO: renamed from: b0 */
    public void m3239b0(C5964l c5964l) {
        if (this.f3025N == c5964l) {
            return;
        }
        this.f3025N = c5964l;
        int i8 = 0;
        while (true) {
            C5963k[] c5963kArr = this.f3026O;
            if (i8 >= c5963kArr.length) {
                m3212r0(getState(), true);
                invalidateSelf();
                return;
            } else {
                if (c5963kArr[i8] == null) {
                    c5963kArr[i8] = new C5963k(this, f3011V[i8]);
                }
                this.f3026O[i8].m29957p(new C5964l().m29964f(c5964l.m29960a()).m29966h(c5964l.m29962c()));
                i8++;
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public void m3240c0(float f9) {
        c cVar = this.f3031o;
        if (cVar.f3059o != f9) {
            cVar.f3059o = f9;
            m3218u0();
        }
    }

    /* JADX INFO: renamed from: d0 */
    public void m3241d0(ColorStateList colorStateList) {
        c cVar = this.f3031o;
        if (cVar.f3048d != colorStateList) {
            cVar.f3048d = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f3013B.setColorFilter(this.f3018G);
        int alpha = this.f3013B.getAlpha();
        this.f3013B.setAlpha(m3192X(alpha, this.f3031o.f3057m));
        this.f3014C.setColorFilter(this.f3019H);
        this.f3014C.setStrokeWidth(this.f3031o.f3056l);
        int alpha2 = this.f3014C.getAlpha();
        this.f3014C.setAlpha(m3192X(alpha2, this.f3031o.f3057m));
        boolean zM3207o0 = m3207o0();
        if (m3187P()) {
            if (this.f3035s) {
                if (zM3207o0) {
                    m3204k(m3256y(), this.f3038v);
                }
                this.f3035s = false;
            }
            m3191W(canvas);
            m3217u(canvas);
        }
        if (m3188Q()) {
            if (this.f3036t) {
                m3214s0();
                if (zM3207o0) {
                    m3206o();
                }
                this.f3036t = false;
            }
            mo3255x(canvas);
        }
        this.f3013B.setAlpha(alpha);
        this.f3014C.setAlpha(alpha2);
    }

    /* JADX INFO: renamed from: e0 */
    public void m3242e0(float f9) {
        c cVar = this.f3031o;
        if (cVar.f3055k != f9) {
            cVar.f3055k = f9;
            this.f3035s = true;
            this.f3036t = true;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: f0 */
    public void m3243f0(d dVar) {
        this.f3029R = dVar;
    }

    /* JADX INFO: renamed from: g0 */
    public void m3244g0(int i8, int i9, int i10, int i11) {
        c cVar = this.f3031o;
        if (cVar.f3053i == null) {
            cVar.f3053i = new Rect();
        }
        this.f3031o.f3053i.set(i8, i9, i10, i11);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f3031o.f3057m;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f3031o;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f3031o.f3061q == 2) {
            return;
        }
        RectF rectFM3256y = m3256y();
        if (rectFM3256y.isEmpty()) {
            return;
        }
        float fM3205n = m3205n(rectFM3256y, this.f3031o.f3045a.mo3276d(), this.f3027P);
        if (fM3205n >= 0.0f) {
            outline.setRoundRect(getBounds(), fM3205n * this.f3031o.f3055k);
            return;
        }
        if (this.f3035s) {
            m3204k(rectFM3256y, this.f3038v);
            this.f3035s = false;
        }
        AbstractC5457d.m27006b(outline, this.f3038v);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f3031o.f3053i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f3042z.set(getBounds());
        m3204k(m3256y(), this.f3038v);
        this.f3012A.setPath(this.f3038v, this.f3042z);
        this.f3042z.op(this.f3012A, Region.Op.DIFFERENCE);
        return this.f3042z;
    }

    /* JADX INFO: renamed from: h0 */
    public void m3245h0(float f9) {
        c cVar = this.f3031o;
        if (cVar.f3058n != f9) {
            cVar.f3058n = f9;
            m3218u0();
        }
    }

    /* JADX INFO: renamed from: i0 */
    public void m3246i0(InterfaceC0722l interfaceC0722l) {
        if (interfaceC0722l instanceof C0723m) {
            setShapeAppearanceModel((C0723m) interfaceC0722l);
        } else {
            m3203j0((C0728r) interfaceC0722l);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f3035s = true;
        this.f3036t = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f3031o.f3051g;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f3031o.f3050f;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f3031o.f3049e;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.f3031o.f3048d;
        return (colorStateList4 != null && colorStateList4.isStateful()) || this.f3031o.f3045a.mo3277e();
    }

    /* JADX INFO: renamed from: k0 */
    public void m3247k0(float f9, int i8) {
        m3252n0(f9);
        m3251m0(ColorStateList.valueOf(i8));
    }

    /* JADX INFO: renamed from: l */
    protected final void m3248l(RectF rectF, Path path) {
        this.f3017F.m3351d(this.f3031o.f3045a.mo3276d(), this.f3027P, this.f3031o.f3055k, rectF, this.f3016E, path);
    }

    /* JADX INFO: renamed from: l0 */
    public void m3249l0(float f9, ColorStateList colorStateList) {
        m3252n0(f9);
        m3251m0(colorStateList);
    }

    /* JADX INFO: renamed from: m */
    public float m3250m() {
        float fM3205n = m3205n(m3256y(), this.f3031o.f3045a.mo3276d(), this.f3027P);
        return fM3205n >= 0.0f ? fM3205n * this.f3031o.f3055k : fM3205n;
    }

    /* JADX INFO: renamed from: m0 */
    public void m3251m0(ColorStateList colorStateList) {
        c cVar = this.f3031o;
        if (cVar.f3049e != colorStateList) {
            cVar.f3049e = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f3031o = new c(this.f3031o);
        return this;
    }

    /* JADX INFO: renamed from: n0 */
    public void m3252n0(float f9) {
        this.f3031o.f3056l = f9;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f3035s = true;
        this.f3036t = true;
        super.onBoundsChange(rect);
        if (!this.f3031o.f3045a.mo3277e() || rect.isEmpty()) {
            return;
        }
        m3212r0(getState(), true ^ m3190T());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        if (this.f3031o.f3045a.mo3277e()) {
            m3211q0(iArr);
        }
        boolean z8 = m3209p0(iArr) || m3216t0();
        if (z8) {
            invalidateSelf();
        }
        return z8;
    }

    /* JADX INFO: renamed from: r */
    protected int m3253r(int i8) {
        float fM3233N = m3233N() + m3225E();
        C8001a c8001a = this.f3031o.f3046b;
        return c8001a != null ? c8001a.m37514c(i8, fM3233N) : i8;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        c cVar = this.f3031o;
        if (cVar.f3057m != i8) {
            cVar.f3057m = i8;
            m3189S();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f3031o.f3047c = colorFilter;
        m3189S();
    }

    @Override // p059G4.InterfaceC0726p
    public void setShapeAppearanceModel(C0723m c0723m) {
        this.f3031o.f3045a = c0723m;
        this.f3027P = null;
        this.f3028Q = null;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i8) {
        setTintList(ColorStateList.valueOf(i8));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f3031o.f3051g = colorStateList;
        m3216t0();
        m3189S();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f3031o;
        if (cVar.f3052h != mode) {
            cVar.f3052h = mode;
            m3216t0();
            m3189S();
        }
    }

    /* JADX INFO: renamed from: w */
    protected void m3254w(Canvas canvas, Paint paint, Path path, RectF rectF) {
        m3219v(canvas, paint, path, this.f3031o.f3045a.mo3276d(), this.f3027P, rectF);
    }

    /* JADX INFO: renamed from: x */
    protected void mo3255x(Canvas canvas) {
        m3219v(canvas, this.f3014C, this.f3039w, this.f3024M, this.f3028Q, m3220z());
    }

    /* JADX INFO: renamed from: y */
    protected RectF m3256y() {
        this.f3040x.set(getBounds());
        return this.f3040x;
    }

    public C0718h(Context context, AttributeSet attributeSet, int i8, int i9) {
        this(C0723m.m3282j(context, attributeSet, i8, i9).m3326m());
    }

    public C0718h(C0723m c0723m) {
        this(new c(c0723m, null));
    }

    public C0718h(InterfaceC0722l interfaceC0722l) {
        this(new c(interfaceC0722l, null));
    }

    protected C0718h(c cVar) {
        this.f3030n = new a();
        this.f3032p = new C0725o.g[4];
        this.f3033q = new C0725o.g[4];
        this.f3034r = new BitSet(8);
        this.f3037u = new Matrix();
        this.f3038v = new Path();
        this.f3039w = new Path();
        this.f3040x = new RectF();
        this.f3041y = new RectF();
        this.f3042z = new Region();
        this.f3012A = new Region();
        Paint paint = new Paint(1);
        this.f3013B = paint;
        Paint paint2 = new Paint(1);
        this.f3014C = paint2;
        this.f3015D = new C0489a();
        this.f3017F = C0724n.m3347k();
        this.f3021J = new RectF();
        this.f3022K = true;
        this.f3023L = true;
        this.f3026O = new C5963k[4];
        this.f3031o = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m3216t0();
        m3209p0(getState());
        this.f3016E = new b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: G4.h$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        InterfaceC0722l f3045a;

        /* JADX INFO: renamed from: b */
        C8001a f3046b;

        /* JADX INFO: renamed from: c */
        ColorFilter f3047c;

        /* JADX INFO: renamed from: d */
        ColorStateList f3048d;

        /* JADX INFO: renamed from: e */
        ColorStateList f3049e;

        /* JADX INFO: renamed from: f */
        ColorStateList f3050f;

        /* JADX INFO: renamed from: g */
        ColorStateList f3051g;

        /* JADX INFO: renamed from: h */
        PorterDuff.Mode f3052h;

        /* JADX INFO: renamed from: i */
        Rect f3053i;

        /* JADX INFO: renamed from: j */
        float f3054j;

        /* JADX INFO: renamed from: k */
        float f3055k;

        /* JADX INFO: renamed from: l */
        float f3056l;

        /* JADX INFO: renamed from: m */
        int f3057m;

        /* JADX INFO: renamed from: n */
        float f3058n;

        /* JADX INFO: renamed from: o */
        float f3059o;

        /* JADX INFO: renamed from: p */
        float f3060p;

        /* JADX INFO: renamed from: q */
        int f3061q;

        /* JADX INFO: renamed from: r */
        int f3062r;

        /* JADX INFO: renamed from: s */
        int f3063s;

        /* JADX INFO: renamed from: t */
        int f3064t;

        /* JADX INFO: renamed from: u */
        boolean f3065u;

        /* JADX INFO: renamed from: v */
        Paint.Style f3066v;

        public c(InterfaceC0722l interfaceC0722l, C8001a c8001a) {
            this.f3048d = null;
            this.f3049e = null;
            this.f3050f = null;
            this.f3051g = null;
            this.f3052h = PorterDuff.Mode.SRC_IN;
            this.f3053i = null;
            this.f3054j = 1.0f;
            this.f3055k = 1.0f;
            this.f3057m = 255;
            this.f3058n = 0.0f;
            this.f3059o = 0.0f;
            this.f3060p = 0.0f;
            this.f3061q = 0;
            this.f3062r = 0;
            this.f3063s = 0;
            this.f3064t = 0;
            this.f3065u = false;
            this.f3066v = Paint.Style.FILL_AND_STROKE;
            this.f3045a = interfaceC0722l;
            this.f3046b = c8001a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            C0718h c0718h = new C0718h(this);
            c0718h.f3035s = true;
            c0718h.f3036t = true;
            return c0718h;
        }

        public c(c cVar) {
            this.f3048d = null;
            this.f3049e = null;
            this.f3050f = null;
            this.f3051g = null;
            this.f3052h = PorterDuff.Mode.SRC_IN;
            this.f3053i = null;
            this.f3054j = 1.0f;
            this.f3055k = 1.0f;
            this.f3057m = 255;
            this.f3058n = 0.0f;
            this.f3059o = 0.0f;
            this.f3060p = 0.0f;
            this.f3061q = 0;
            this.f3062r = 0;
            this.f3063s = 0;
            this.f3064t = 0;
            this.f3065u = false;
            this.f3066v = Paint.Style.FILL_AND_STROKE;
            this.f3045a = cVar.f3045a;
            this.f3046b = cVar.f3046b;
            this.f3056l = cVar.f3056l;
            this.f3047c = cVar.f3047c;
            this.f3048d = cVar.f3048d;
            this.f3049e = cVar.f3049e;
            this.f3052h = cVar.f3052h;
            this.f3051g = cVar.f3051g;
            this.f3057m = cVar.f3057m;
            this.f3054j = cVar.f3054j;
            this.f3063s = cVar.f3063s;
            this.f3061q = cVar.f3061q;
            this.f3065u = cVar.f3065u;
            this.f3055k = cVar.f3055k;
            this.f3058n = cVar.f3058n;
            this.f3059o = cVar.f3059o;
            this.f3060p = cVar.f3060p;
            this.f3062r = cVar.f3062r;
            this.f3064t = cVar.f3064t;
            this.f3050f = cVar.f3050f;
            this.f3066v = cVar.f3066v;
            if (cVar.f3053i != null) {
                this.f3053i = new Rect(cVar.f3053i);
            }
        }
    }
}
