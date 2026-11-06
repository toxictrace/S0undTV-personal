package p326j;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.SparseArray;
import p063H.AbstractC0746a;

/* JADX INFO: renamed from: j.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6387c extends Drawable implements Drawable.Callback {

    /* JADX INFO: renamed from: n */
    private c f28279n;

    /* JADX INFO: renamed from: o */
    private Rect f28280o;

    /* JADX INFO: renamed from: p */
    private Drawable f28281p;

    /* JADX INFO: renamed from: q */
    private Drawable f28282q;

    /* JADX INFO: renamed from: s */
    private boolean f28284s;

    /* JADX INFO: renamed from: u */
    private boolean f28286u;

    /* JADX INFO: renamed from: v */
    private Runnable f28287v;

    /* JADX INFO: renamed from: w */
    private long f28288w;

    /* JADX INFO: renamed from: x */
    private long f28289x;

    /* JADX INFO: renamed from: y */
    private b f28290y;

    /* JADX INFO: renamed from: r */
    private int f28283r = 255;

    /* JADX INFO: renamed from: t */
    private int f28285t = -1;

    /* JADX INFO: renamed from: j.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC6387c.this.m31482a(true);
            AbstractC6387c.this.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: j.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: A */
        int f28293A;

        /* JADX INFO: renamed from: B */
        int f28294B;

        /* JADX INFO: renamed from: C */
        boolean f28295C;

        /* JADX INFO: renamed from: D */
        ColorFilter f28296D;

        /* JADX INFO: renamed from: E */
        boolean f28297E;

        /* JADX INFO: renamed from: F */
        ColorStateList f28298F;

        /* JADX INFO: renamed from: G */
        PorterDuff.Mode f28299G;

        /* JADX INFO: renamed from: H */
        boolean f28300H;

        /* JADX INFO: renamed from: I */
        boolean f28301I;

        /* JADX INFO: renamed from: a */
        final AbstractC6387c f28302a;

        /* JADX INFO: renamed from: b */
        Resources f28303b;

        /* JADX INFO: renamed from: c */
        int f28304c;

        /* JADX INFO: renamed from: d */
        int f28305d;

        /* JADX INFO: renamed from: e */
        int f28306e;

        /* JADX INFO: renamed from: f */
        SparseArray f28307f;

        /* JADX INFO: renamed from: g */
        Drawable[] f28308g;

        /* JADX INFO: renamed from: h */
        int f28309h;

        /* JADX INFO: renamed from: i */
        boolean f28310i;

        /* JADX INFO: renamed from: j */
        boolean f28311j;

        /* JADX INFO: renamed from: k */
        Rect f28312k;

        /* JADX INFO: renamed from: l */
        boolean f28313l;

        /* JADX INFO: renamed from: m */
        boolean f28314m;

        /* JADX INFO: renamed from: n */
        int f28315n;

        /* JADX INFO: renamed from: o */
        int f28316o;

        /* JADX INFO: renamed from: p */
        int f28317p;

        /* JADX INFO: renamed from: q */
        int f28318q;

        /* JADX INFO: renamed from: r */
        boolean f28319r;

        /* JADX INFO: renamed from: s */
        int f28320s;

        /* JADX INFO: renamed from: t */
        boolean f28321t;

        /* JADX INFO: renamed from: u */
        boolean f28322u;

        /* JADX INFO: renamed from: v */
        boolean f28323v;

        /* JADX INFO: renamed from: w */
        boolean f28324w;

        /* JADX INFO: renamed from: x */
        boolean f28325x;

        /* JADX INFO: renamed from: y */
        boolean f28326y;

        /* JADX INFO: renamed from: z */
        int f28327z;

        c(c cVar, AbstractC6387c abstractC6387c, Resources resources) {
            this.f28310i = false;
            this.f28313l = false;
            this.f28325x = true;
            this.f28293A = 0;
            this.f28294B = 0;
            this.f28302a = abstractC6387c;
            this.f28303b = resources != null ? resources : cVar != null ? cVar.f28303b : null;
            int iM31481f = AbstractC6387c.m31481f(resources, cVar != null ? cVar.f28304c : 0);
            this.f28304c = iM31481f;
            if (cVar == null) {
                this.f28308g = new Drawable[10];
                this.f28309h = 0;
                return;
            }
            this.f28305d = cVar.f28305d;
            this.f28306e = cVar.f28306e;
            this.f28323v = true;
            this.f28324w = true;
            this.f28310i = cVar.f28310i;
            this.f28313l = cVar.f28313l;
            this.f28325x = cVar.f28325x;
            this.f28326y = cVar.f28326y;
            this.f28327z = cVar.f28327z;
            this.f28293A = cVar.f28293A;
            this.f28294B = cVar.f28294B;
            this.f28295C = cVar.f28295C;
            this.f28296D = cVar.f28296D;
            this.f28297E = cVar.f28297E;
            this.f28298F = cVar.f28298F;
            this.f28299G = cVar.f28299G;
            this.f28300H = cVar.f28300H;
            this.f28301I = cVar.f28301I;
            if (cVar.f28304c == iM31481f) {
                if (cVar.f28311j) {
                    this.f28312k = cVar.f28312k != null ? new Rect(cVar.f28312k) : null;
                    this.f28311j = true;
                }
                if (cVar.f28314m) {
                    this.f28315n = cVar.f28315n;
                    this.f28316o = cVar.f28316o;
                    this.f28317p = cVar.f28317p;
                    this.f28318q = cVar.f28318q;
                    this.f28314m = true;
                }
            }
            if (cVar.f28319r) {
                this.f28320s = cVar.f28320s;
                this.f28319r = true;
            }
            if (cVar.f28321t) {
                this.f28322u = cVar.f28322u;
                this.f28321t = true;
            }
            Drawable[] drawableArr = cVar.f28308g;
            this.f28308g = new Drawable[drawableArr.length];
            this.f28309h = cVar.f28309h;
            SparseArray sparseArray = cVar.f28307f;
            if (sparseArray != null) {
                this.f28307f = sparseArray.clone();
            } else {
                this.f28307f = new SparseArray(this.f28309h);
            }
            int i8 = this.f28309h;
            for (int i9 = 0; i9 < i8; i9++) {
                Drawable drawable = drawableArr[i9];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f28307f.put(i9, constantState);
                    } else {
                        this.f28308g[i9] = drawableArr[i9];
                    }
                }
            }
        }

        /* JADX INFO: renamed from: e */
        private void m31488e() {
            SparseArray sparseArray = this.f28307f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i8 = 0; i8 < size; i8++) {
                    this.f28308g[this.f28307f.keyAt(i8)] = m31489s(((Drawable.ConstantState) this.f28307f.valueAt(i8)).newDrawable(this.f28303b));
                }
                this.f28307f = null;
            }
        }

        /* JADX INFO: renamed from: s */
        private Drawable m31489s(Drawable drawable) {
            drawable.setLayoutDirection(this.f28327z);
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setCallback(this.f28302a);
            return drawableMutate;
        }

        /* JADX INFO: renamed from: a */
        public final int m31490a(Drawable drawable) {
            int i8 = this.f28309h;
            if (i8 >= this.f28308g.length) {
                mo31503o(i8, i8 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f28302a);
            this.f28308g[i8] = drawable;
            this.f28309h++;
            this.f28306e = drawable.getChangingConfigurations() | this.f28306e;
            m31504p();
            this.f28312k = null;
            this.f28311j = false;
            this.f28314m = false;
            this.f28323v = false;
            return i8;
        }

        /* JADX INFO: renamed from: b */
        final void m31491b(Resources.Theme theme) {
            if (theme != null) {
                m31488e();
                int i8 = this.f28309h;
                Drawable[] drawableArr = this.f28308g;
                for (int i9 = 0; i9 < i8; i9++) {
                    Drawable drawable = drawableArr[i9];
                    if (drawable != null && AbstractC0746a.m3510b(drawable)) {
                        AbstractC0746a.m3509a(drawableArr[i9], theme);
                        this.f28306e |= drawableArr[i9].getChangingConfigurations();
                    }
                }
                m31511y(theme.getResources());
            }
        }

        /* JADX INFO: renamed from: c */
        public boolean m31492c() {
            if (this.f28323v) {
                return this.f28324w;
            }
            m31488e();
            this.f28323v = true;
            int i8 = this.f28309h;
            Drawable[] drawableArr = this.f28308g;
            for (int i9 = 0; i9 < i8; i9++) {
                if (drawableArr[i9].getConstantState() == null) {
                    this.f28324w = false;
                    return false;
                }
            }
            this.f28324w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i8 = this.f28309h;
            Drawable[] drawableArr = this.f28308g;
            for (int i9 = 0; i9 < i8; i9++) {
                Drawable drawable = drawableArr[i9];
                if (drawable == null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) this.f28307f.get(i9);
                    if (constantState != null && constantState.canApplyTheme()) {
                        return true;
                    }
                } else if (AbstractC0746a.m3510b(drawable)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: d */
        protected void m31493d() {
            this.f28314m = true;
            m31488e();
            int i8 = this.f28309h;
            Drawable[] drawableArr = this.f28308g;
            this.f28316o = -1;
            this.f28315n = -1;
            this.f28318q = 0;
            this.f28317p = 0;
            for (int i9 = 0; i9 < i8; i9++) {
                Drawable drawable = drawableArr[i9];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f28315n) {
                    this.f28315n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f28316o) {
                    this.f28316o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f28317p) {
                    this.f28317p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f28318q) {
                    this.f28318q = minimumHeight;
                }
            }
        }

        /* JADX INFO: renamed from: f */
        final int m31494f() {
            return this.f28308g.length;
        }

        /* JADX INFO: renamed from: g */
        public final Drawable m31495g(int i8) {
            int iIndexOfKey;
            Drawable drawable = this.f28308g[i8];
            if (drawable != null) {
                return drawable;
            }
            SparseArray sparseArray = this.f28307f;
            if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i8)) < 0) {
                return null;
            }
            Drawable drawableM31489s = m31489s(((Drawable.ConstantState) this.f28307f.valueAt(iIndexOfKey)).newDrawable(this.f28303b));
            this.f28308g[i8] = drawableM31489s;
            this.f28307f.removeAt(iIndexOfKey);
            if (this.f28307f.size() == 0) {
                this.f28307f = null;
            }
            return drawableM31489s;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f28305d | this.f28306e;
        }

        /* JADX INFO: renamed from: h */
        public final int m31496h() {
            return this.f28309h;
        }

        /* JADX INFO: renamed from: i */
        public final int m31497i() {
            if (!this.f28314m) {
                m31493d();
            }
            return this.f28316o;
        }

        /* JADX INFO: renamed from: j */
        public final int m31498j() {
            if (!this.f28314m) {
                m31493d();
            }
            return this.f28318q;
        }

        /* JADX INFO: renamed from: k */
        public final int m31499k() {
            if (!this.f28314m) {
                m31493d();
            }
            return this.f28317p;
        }

        /* JADX INFO: renamed from: l */
        public final Rect m31500l() {
            Rect rect = null;
            if (this.f28310i) {
                return null;
            }
            Rect rect2 = this.f28312k;
            if (rect2 != null || this.f28311j) {
                return rect2;
            }
            m31488e();
            Rect rect3 = new Rect();
            int i8 = this.f28309h;
            Drawable[] drawableArr = this.f28308g;
            for (int i9 = 0; i9 < i8; i9++) {
                if (drawableArr[i9].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i10 = rect3.left;
                    if (i10 > rect.left) {
                        rect.left = i10;
                    }
                    int i11 = rect3.top;
                    if (i11 > rect.top) {
                        rect.top = i11;
                    }
                    int i12 = rect3.right;
                    if (i12 > rect.right) {
                        rect.right = i12;
                    }
                    int i13 = rect3.bottom;
                    if (i13 > rect.bottom) {
                        rect.bottom = i13;
                    }
                }
            }
            this.f28311j = true;
            this.f28312k = rect;
            return rect;
        }

        /* JADX INFO: renamed from: m */
        public final int m31501m() {
            if (!this.f28314m) {
                m31493d();
            }
            return this.f28315n;
        }

        /* JADX INFO: renamed from: n */
        public final int m31502n() {
            if (this.f28319r) {
                return this.f28320s;
            }
            m31488e();
            int i8 = this.f28309h;
            Drawable[] drawableArr = this.f28308g;
            int opacity = i8 > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i9 = 1; i9 < i8; i9++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i9].getOpacity());
            }
            this.f28320s = opacity;
            this.f28319r = true;
            return opacity;
        }

        /* JADX INFO: renamed from: o */
        public void mo31503o(int i8, int i9) {
            Drawable[] drawableArr = new Drawable[i9];
            Drawable[] drawableArr2 = this.f28308g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i8);
            }
            this.f28308g = drawableArr;
        }

        /* JADX INFO: renamed from: p */
        void m31504p() {
            this.f28319r = false;
            this.f28321t = false;
        }

        /* JADX INFO: renamed from: q */
        public final boolean m31505q() {
            return this.f28313l;
        }

        /* JADX INFO: renamed from: r */
        abstract void mo31474r();

        /* JADX INFO: renamed from: t */
        public final void m31506t(boolean z8) {
            this.f28313l = z8;
        }

        /* JADX INFO: renamed from: u */
        public final void m31507u(int i8) {
            this.f28293A = i8;
        }

        /* JADX INFO: renamed from: v */
        public final void m31508v(int i8) {
            this.f28294B = i8;
        }

        /* JADX INFO: renamed from: w */
        final boolean m31509w(int i8, int i9) {
            int i10 = this.f28309h;
            Drawable[] drawableArr = this.f28308g;
            boolean z8 = false;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                if (drawable != null) {
                    boolean layoutDirection = drawable.setLayoutDirection(i8);
                    if (i11 == i9) {
                        z8 = layoutDirection;
                    }
                }
            }
            this.f28327z = i8;
            return z8;
        }

        /* JADX INFO: renamed from: x */
        public final void m31510x(boolean z8) {
            this.f28310i = z8;
        }

        /* JADX INFO: renamed from: y */
        final void m31511y(Resources resources) {
            if (resources != null) {
                this.f28303b = resources;
                int iM31481f = AbstractC6387c.m31481f(resources, this.f28304c);
                int i8 = this.f28304c;
                this.f28304c = iM31481f;
                if (i8 != iM31481f) {
                    this.f28314m = false;
                    this.f28311j = false;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m31479d(Drawable drawable) {
        if (this.f28290y == null) {
            this.f28290y = new b();
        }
        drawable.setCallback(this.f28290y.m31487b(drawable.getCallback()));
        try {
            if (this.f28279n.f28293A <= 0 && this.f28284s) {
                drawable.setAlpha(this.f28283r);
            }
            c cVar = this.f28279n;
            if (cVar.f28297E) {
                drawable.setColorFilter(cVar.f28296D);
            } else {
                if (cVar.f28300H) {
                    AbstractC0746a.m3523o(drawable, cVar.f28298F);
                }
                c cVar2 = this.f28279n;
                if (cVar2.f28301I) {
                    AbstractC0746a.m3524p(drawable, cVar2.f28299G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f28279n.f28325x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            drawable.setLayoutDirection(getLayoutDirection());
            AbstractC0746a.m3518j(drawable, this.f28279n.f28295C);
            Rect rect = this.f28280o;
            if (rect != null) {
                drawable.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.f28290y.m31486a());
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m31480e() {
        return isAutoMirrored() && AbstractC0746a.m3514f(this) == 1;
    }

    /* JADX INFO: renamed from: f */
    static int m31481f(Resources resources, int i8) {
        if (resources != null) {
            i8 = resources.getDisplayMetrics().densityDpi;
        }
        if (i8 == 0) {
            return 160;
        }
        return i8;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:20:0x0061  */
    /* JADX WARN: Code duplicated, block: B:23:0x0066 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:26:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    void m31482a(boolean z8) {
        boolean z9;
        Drawable drawable;
        long j8;
        boolean z10 = true;
        this.f28284s = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable2 = this.f28281p;
        if (drawable2 != null) {
            long j9 = this.f28288w;
            if (j9 != 0) {
                if (j9 <= jUptimeMillis) {
                    drawable2.setAlpha(this.f28283r);
                    this.f28288w = 0L;
                } else {
                    drawable2.setAlpha(((255 - (((int) ((j9 - jUptimeMillis) * 255)) / this.f28279n.f28293A)) * this.f28283r) / 255);
                    z9 = true;
                }
            }
            drawable = this.f28282q;
            if (drawable != null) {
                j8 = this.f28289x;
                if (j8 == 0) {
                    if (j8 <= jUptimeMillis) {
                        drawable.setVisible(false, false);
                        this.f28282q = null;
                        this.f28289x = 0L;
                    } else {
                        drawable.setAlpha(((((int) ((j8 - jUptimeMillis) * 255)) / this.f28279n.f28294B) * this.f28283r) / 255);
                    }
                }
                if (z8 || !z10) {
                }
                scheduleSelf(this.f28287v, jUptimeMillis + 16);
                return;
            }
            this.f28289x = 0L;
            z10 = z9;
            if (z8) {
            }
        }
        this.f28288w = 0L;
        z9 = false;
        drawable = this.f28282q;
        if (drawable != null) {
            j8 = this.f28289x;
            if (j8 == 0) {
                if (j8 <= jUptimeMillis) {
                    drawable.setVisible(false, false);
                    this.f28282q = null;
                    this.f28289x = 0L;
                } else {
                    drawable.setAlpha(((((int) ((j8 - jUptimeMillis) * 255)) / this.f28279n.f28294B) * this.f28283r) / 255);
                }
            }
            if (z8) {
            }
        }
        this.f28289x = 0L;
        z10 = z9;
        if (z8) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f28279n.m31491b(theme);
    }

    /* JADX INFO: renamed from: b */
    abstract c mo31460b();

    /* JADX INFO: renamed from: c */
    int m31483c() {
        return this.f28285t;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f28279n.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f28281p;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f28282q;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX INFO: renamed from: g */
    boolean m31484g(int i8) {
        if (i8 == this.f28285t) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f28279n.f28294B > 0) {
            Drawable drawable = this.f28282q;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f28281p;
            if (drawable2 != null) {
                this.f28282q = drawable2;
                this.f28289x = ((long) this.f28279n.f28294B) + jUptimeMillis;
            } else {
                this.f28282q = null;
                this.f28289x = 0L;
            }
        } else {
            Drawable drawable3 = this.f28281p;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i8 >= 0) {
            c cVar = this.f28279n;
            if (i8 < cVar.f28309h) {
                Drawable drawableM31495g = cVar.m31495g(i8);
                this.f28281p = drawableM31495g;
                this.f28285t = i8;
                if (drawableM31495g != null) {
                    int i9 = this.f28279n.f28293A;
                    if (i9 > 0) {
                        this.f28288w = jUptimeMillis + ((long) i9);
                    }
                    m31479d(drawableM31495g);
                }
            } else {
                this.f28281p = null;
                this.f28285t = -1;
            }
        } else {
            this.f28281p = null;
            this.f28285t = -1;
        }
        if (this.f28288w != 0 || this.f28289x != 0) {
            Runnable runnable = this.f28287v;
            if (runnable == null) {
                this.f28287v = new a();
            } else {
                unscheduleSelf(runnable);
            }
            m31482a(true);
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f28283r;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f28279n.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f28279n.m31492c()) {
            return null;
        }
        this.f28279n.f28305d = getChangingConfigurations();
        return this.f28279n;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f28281p;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f28280o;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f28279n.m31505q()) {
            return this.f28279n.m31497i();
        }
        Drawable drawable = this.f28281p;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f28279n.m31505q()) {
            return this.f28279n.m31501m();
        }
        Drawable drawable = this.f28281p;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f28279n.m31505q()) {
            return this.f28279n.m31498j();
        }
        Drawable drawable = this.f28281p;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f28279n.m31505q()) {
            return this.f28279n.m31499k();
        }
        Drawable drawable = this.f28281p;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f28281p;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f28279n.m31502n();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f28281p;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect rectM31500l = this.f28279n.m31500l();
        if (rectM31500l != null) {
            rect.set(rectM31500l);
            padding = (rectM31500l.right | ((rectM31500l.left | rectM31500l.top) | rectM31500l.bottom)) != 0;
        } else {
            Drawable drawable = this.f28281p;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (m31480e()) {
            int i8 = rect.left;
            rect.left = rect.right;
            rect.right = i8;
        }
        return padding;
    }

    /* JADX INFO: renamed from: h */
    void mo31461h(c cVar) {
        this.f28279n = cVar;
        int i8 = this.f28285t;
        if (i8 >= 0) {
            Drawable drawableM31495g = cVar.m31495g(i8);
            this.f28281p = drawableM31495g;
            if (drawableM31495g != null) {
                m31479d(drawableM31495g);
            }
        }
        this.f28282q = null;
    }

    /* JADX INFO: renamed from: i */
    final void m31485i(Resources resources) {
        this.f28279n.m31511y(resources);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        c cVar = this.f28279n;
        if (cVar != null) {
            cVar.m31504p();
        }
        if (drawable != this.f28281p || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f28279n.f28295C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z8;
        Drawable drawable = this.f28282q;
        boolean z9 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f28282q = null;
            z8 = true;
        } else {
            z8 = false;
        }
        Drawable drawable2 = this.f28281p;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f28284s) {
                this.f28281p.setAlpha(this.f28283r);
            }
        }
        if (this.f28289x != 0) {
            this.f28289x = 0L;
            z8 = true;
        }
        if (this.f28288w != 0) {
            this.f28288w = 0L;
        } else {
            z9 = z8;
        }
        if (z9) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f28286u && super.mutate() == this) {
            c cVarMo31460b = mo31460b();
            cVarMo31460b.mo31474r();
            mo31461h(cVarMo31460b);
            this.f28286u = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f28282q;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f28281p;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i8) {
        return this.f28279n.m31509w(i8, m31483c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i8) {
        Drawable drawable = this.f28282q;
        if (drawable != null) {
            return drawable.setLevel(i8);
        }
        Drawable drawable2 = this.f28281p;
        if (drawable2 != null) {
            return drawable2.setLevel(i8);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j8) {
        if (drawable != this.f28281p || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        if (this.f28284s && this.f28283r == i8) {
            return;
        }
        this.f28284s = true;
        this.f28283r = i8;
        Drawable drawable = this.f28281p;
        if (drawable != null) {
            if (this.f28288w == 0) {
                drawable.setAlpha(i8);
            } else {
                m31482a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z8) {
        c cVar = this.f28279n;
        if (cVar.f28295C != z8) {
            cVar.f28295C = z8;
            Drawable drawable = this.f28281p;
            if (drawable != null) {
                AbstractC0746a.m3518j(drawable, z8);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        c cVar = this.f28279n;
        cVar.f28297E = true;
        if (cVar.f28296D != colorFilter) {
            cVar.f28296D = colorFilter;
            Drawable drawable = this.f28281p;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z8) {
        c cVar = this.f28279n;
        if (cVar.f28325x != z8) {
            cVar.f28325x = z8;
            Drawable drawable = this.f28281p;
            if (drawable != null) {
                drawable.setDither(z8);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f9, float f10) {
        Drawable drawable = this.f28281p;
        if (drawable != null) {
            AbstractC0746a.m3519k(drawable, f9, f10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i8, int i9, int i10, int i11) {
        Rect rect = this.f28280o;
        if (rect == null) {
            this.f28280o = new Rect(i8, i9, i10, i11);
        } else {
            rect.set(i8, i9, i10, i11);
        }
        Drawable drawable = this.f28281p;
        if (drawable != null) {
            AbstractC0746a.m3520l(drawable, i8, i9, i10, i11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i8) {
        setTintList(ColorStateList.valueOf(i8));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        c cVar = this.f28279n;
        cVar.f28300H = true;
        if (cVar.f28298F != colorStateList) {
            cVar.f28298F = colorStateList;
            AbstractC0746a.m3523o(this.f28281p, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f28279n;
        cVar.f28301I = true;
        if (cVar.f28299G != mode) {
            cVar.f28299G = mode;
            AbstractC0746a.m3524p(this.f28281p, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z8, boolean z9) {
        boolean visible = super.setVisible(z8, z9);
        Drawable drawable = this.f28282q;
        if (drawable != null) {
            drawable.setVisible(z8, z9);
        }
        Drawable drawable2 = this.f28281p;
        if (drawable2 != null) {
            drawable2.setVisible(z8, z9);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f28281p || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }

    /* JADX INFO: renamed from: j.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b implements Drawable.Callback {

        /* JADX INFO: renamed from: n */
        private Drawable.Callback f28292n;

        b() {
        }

        /* JADX INFO: renamed from: a */
        public Drawable.Callback m31486a() {
            Drawable.Callback callback = this.f28292n;
            this.f28292n = null;
            return callback;
        }

        /* JADX INFO: renamed from: b */
        public b m31487b(Drawable.Callback callback) {
            this.f28292n = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j8) {
            Drawable.Callback callback = this.f28292n;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j8);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f28292n;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }
    }
}
