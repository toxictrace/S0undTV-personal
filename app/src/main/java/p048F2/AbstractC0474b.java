package p048F2;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import com.airbnb.lottie.C4414o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p021C2.C0254e;
import p021C2.InterfaceC0255f;
import p039E2.C0375a;
import p039E2.C0383i;
import p039E2.EnumC0382h;
import p054G.AbstractC0579e;
import p066H2.C0911j;
import p084J2.AbstractC1268g;
import p084J2.AbstractC1287z;
import p084J2.C1265d;
import p093K2.C1389c;
import p447w2.AbstractC7694e;
import p447w2.C7698i;
import p456x2.C7764a;
import p465y2.InterfaceC7897e;
import p474z2.AbstractC7977a;
import p474z2.C7980d;
import p474z2.C7984h;
import p474z2.C7995s;

/* JADX INFO: renamed from: F2.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0474b implements InterfaceC7897e, AbstractC7977a.b, InterfaceC0255f {

    /* JADX INFO: renamed from: A */
    private Paint f1926A;

    /* JADX INFO: renamed from: B */
    float f1927B;

    /* JADX INFO: renamed from: C */
    BlurMaskFilter f1928C;

    /* JADX INFO: renamed from: D */
    C7764a f1929D;

    /* JADX INFO: renamed from: a */
    private final Path f1930a = new Path();

    /* JADX INFO: renamed from: b */
    private final Matrix f1931b = new Matrix();

    /* JADX INFO: renamed from: c */
    private final Matrix f1932c = new Matrix();

    /* JADX INFO: renamed from: d */
    private final Paint f1933d = new C7764a(1);

    /* JADX INFO: renamed from: e */
    private final Paint f1934e;

    /* JADX INFO: renamed from: f */
    private final Paint f1935f;

    /* JADX INFO: renamed from: g */
    private final Paint f1936g;

    /* JADX INFO: renamed from: h */
    private final Paint f1937h;

    /* JADX INFO: renamed from: i */
    private final RectF f1938i;

    /* JADX INFO: renamed from: j */
    private final RectF f1939j;

    /* JADX INFO: renamed from: k */
    private final RectF f1940k;

    /* JADX INFO: renamed from: l */
    private final RectF f1941l;

    /* JADX INFO: renamed from: m */
    private final RectF f1942m;

    /* JADX INFO: renamed from: n */
    private final String f1943n;

    /* JADX INFO: renamed from: o */
    protected final Matrix f1944o;

    /* JADX INFO: renamed from: p */
    final C4414o f1945p;

    /* JADX INFO: renamed from: q */
    final C0477e f1946q;

    /* JADX INFO: renamed from: r */
    private C7984h f1947r;

    /* JADX INFO: renamed from: s */
    private C7980d f1948s;

    /* JADX INFO: renamed from: t */
    private AbstractC0474b f1949t;

    /* JADX INFO: renamed from: u */
    private AbstractC0474b f1950u;

    /* JADX INFO: renamed from: v */
    private List f1951v;

    /* JADX INFO: renamed from: w */
    private final List f1952w;

    /* JADX INFO: renamed from: x */
    public final C7995s f1953x;

    /* JADX INFO: renamed from: y */
    private boolean f1954y;

    /* JADX INFO: renamed from: z */
    private boolean f1955z;

    /* JADX INFO: renamed from: F2.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f1956a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f1957b;

        static {
            int[] iArr = new int[C0383i.a.values().length];
            f1957b = iArr;
            try {
                iArr[C0383i.a.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1957b[C0383i.a.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1957b[C0383i.a.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1957b[C0383i.a.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[C0477e.a.values().length];
            f1956a = iArr2;
            try {
                iArr2[C0477e.a.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1956a[C0477e.a.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1956a[C0477e.a.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1956a[C0477e.a.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f1956a[C0477e.a.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f1956a[C0477e.a.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f1956a[C0477e.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    AbstractC0474b(C4414o c4414o, C0477e c0477e) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f1934e = new C7764a(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f1935f = new C7764a(1, mode2);
        C7764a c7764a = new C7764a(1);
        this.f1936g = c7764a;
        this.f1937h = new C7764a(PorterDuff.Mode.CLEAR);
        this.f1938i = new RectF();
        this.f1939j = new RectF();
        this.f1940k = new RectF();
        this.f1941l = new RectF();
        this.f1942m = new RectF();
        this.f1944o = new Matrix();
        this.f1952w = new ArrayList();
        this.f1954y = true;
        this.f1927B = 0.0f;
        this.f1945p = c4414o;
        this.f1946q = c0477e;
        this.f1943n = c0477e.m2297j() + "#draw";
        if (c0477e.m2296i() == C0477e.b.INVERT) {
            c7764a.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            c7764a.setXfermode(new PorterDuffXfermode(mode));
        }
        C7995s c7995sM1307b = c0477e.m2311x().m1307b();
        this.f1953x = c7995sM1307b;
        c7995sM1307b.m37484e(this);
        if (c0477e.m2295h() != null && !c0477e.m2295h().isEmpty()) {
            C7984h c7984h = new C7984h(c0477e.m2295h());
            this.f1947r = c7984h;
            Iterator it = c7984h.m37461a().iterator();
            while (it.hasNext()) {
                ((AbstractC7977a) it.next()).m37424a(this);
            }
            for (AbstractC7977a abstractC7977a : this.f1947r.m37463c()) {
                m2280k(abstractC7977a);
                abstractC7977a.m37424a(this);
            }
        }
        m2254P();
    }

    /* JADX INFO: renamed from: E */
    private void m2249E(RectF rectF, Matrix matrix) {
        this.f1940k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (m2269C()) {
            int size = this.f1947r.m37462b().size();
            for (int i8 = 0; i8 < size; i8++) {
                C0383i c0383i = (C0383i) this.f1947r.m37462b().get(i8);
                Path path = (Path) ((AbstractC7977a) this.f1947r.m37461a().get(i8)).mo37430h();
                if (path != null) {
                    this.f1930a.set(path);
                    this.f1930a.transform(matrix);
                    int i9 = a.f1957b[c0383i.m1707a().ordinal()];
                    if (i9 == 1 || i9 == 2) {
                        return;
                    }
                    if ((i9 == 3 || i9 == 4) && c0383i.m1710d()) {
                        return;
                    }
                    this.f1930a.computeBounds(this.f1942m, false);
                    if (i8 == 0) {
                        this.f1940k.set(this.f1942m);
                    } else {
                        RectF rectF2 = this.f1940k;
                        rectF2.set(Math.min(rectF2.left, this.f1942m.left), Math.min(this.f1940k.top, this.f1942m.top), Math.max(this.f1940k.right, this.f1942m.right), Math.max(this.f1940k.bottom, this.f1942m.bottom));
                    }
                }
            }
            if (rectF.intersect(this.f1940k)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: F */
    private void m2250F(RectF rectF, Matrix matrix) {
        if (m2270D() && this.f1946q.m2296i() != C0477e.b.INVERT) {
            this.f1941l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f1949t.mo2279f(this.f1941l, matrix, true);
            if (rectF.intersect(this.f1941l)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: G */
    private void m2251G() {
        this.f1945p.invalidateSelf();
    }

    /* JADX INFO: renamed from: H */
    private void m2252H(float f9) {
        this.f1945p.m23084H().m35393n().m35364a(this.f1946q.m2297j(), f9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public void m2253O(boolean z8) {
        if (z8 != this.f1954y) {
            this.f1954y = z8;
            m2251G();
        }
    }

    /* JADX INFO: renamed from: P */
    private void m2254P() {
        if (this.f1946q.m2293f().isEmpty()) {
            m2253O(true);
            return;
        }
        C7980d c7980d = new C7980d(this.f1946q.m2293f());
        this.f1948s = c7980d;
        c7980d.m37435m();
        this.f1948s.m37424a(new AbstractC7977a.b() { // from class: F2.a
            @Override // p474z2.AbstractC7977a.b
            /* JADX INFO: renamed from: a */
            public final void mo2248a() {
                AbstractC0474b abstractC0474b = this.f1925a;
                abstractC0474b.m2253O(abstractC0474b.f1948s.m37455r() == 1.0f);
            }
        });
        m2253O(((Float) this.f1948s.mo37430h()).floatValue() == 1.0f);
        m2280k(this.f1948s);
    }

    /* JADX INFO: renamed from: l */
    private void m2256l(Canvas canvas, Matrix matrix, AbstractC7977a abstractC7977a, AbstractC7977a abstractC7977a2) {
        this.f1930a.set((Path) abstractC7977a.mo37430h());
        this.f1930a.transform(matrix);
        this.f1933d.setAlpha((int) (((Integer) abstractC7977a2.mo37430h()).intValue() * 2.55f));
        canvas.drawPath(this.f1930a, this.f1933d);
    }

    /* JADX INFO: renamed from: m */
    private void m2257m(Canvas canvas, Matrix matrix, AbstractC7977a abstractC7977a, AbstractC7977a abstractC7977a2) {
        AbstractC1287z.m5547n(canvas, this.f1938i, this.f1934e);
        this.f1930a.set((Path) abstractC7977a.mo37430h());
        this.f1930a.transform(matrix);
        this.f1933d.setAlpha((int) (((Integer) abstractC7977a2.mo37430h()).intValue() * 2.55f));
        canvas.drawPath(this.f1930a, this.f1933d);
        canvas.restore();
    }

    /* JADX INFO: renamed from: n */
    private void m2258n(Canvas canvas, Matrix matrix, AbstractC7977a abstractC7977a, AbstractC7977a abstractC7977a2) {
        AbstractC1287z.m5547n(canvas, this.f1938i, this.f1933d);
        canvas.drawRect(this.f1938i, this.f1933d);
        this.f1930a.set((Path) abstractC7977a.mo37430h());
        this.f1930a.transform(matrix);
        this.f1933d.setAlpha((int) (((Integer) abstractC7977a2.mo37430h()).intValue() * 2.55f));
        canvas.drawPath(this.f1930a, this.f1935f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: o */
    private void m2259o(Canvas canvas, Matrix matrix, AbstractC7977a abstractC7977a, AbstractC7977a abstractC7977a2) {
        AbstractC1287z.m5547n(canvas, this.f1938i, this.f1934e);
        canvas.drawRect(this.f1938i, this.f1933d);
        this.f1935f.setAlpha((int) (((Integer) abstractC7977a2.mo37430h()).intValue() * 2.55f));
        this.f1930a.set((Path) abstractC7977a.mo37430h());
        this.f1930a.transform(matrix);
        canvas.drawPath(this.f1930a, this.f1935f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: p */
    private void m2260p(Canvas canvas, Matrix matrix, AbstractC7977a abstractC7977a, AbstractC7977a abstractC7977a2) {
        AbstractC1287z.m5547n(canvas, this.f1938i, this.f1935f);
        canvas.drawRect(this.f1938i, this.f1933d);
        this.f1935f.setAlpha((int) (((Integer) abstractC7977a2.mo37430h()).intValue() * 2.55f));
        this.f1930a.set((Path) abstractC7977a.mo37430h());
        this.f1930a.transform(matrix);
        canvas.drawPath(this.f1930a, this.f1935f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: q */
    private void m2261q(Canvas canvas, Matrix matrix) {
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35371b("Layer#saveLayer");
        }
        AbstractC1287z.m5548o(canvas, this.f1938i, this.f1934e, 19);
        if (Build.VERSION.SDK_INT < 28) {
            m2265u(canvas);
        }
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35372c("Layer#saveLayer");
        }
        for (int i8 = 0; i8 < this.f1947r.m37462b().size(); i8++) {
            C0383i c0383i = (C0383i) this.f1947r.m37462b().get(i8);
            AbstractC7977a abstractC7977a = (AbstractC7977a) this.f1947r.m37461a().get(i8);
            AbstractC7977a abstractC7977a2 = (AbstractC7977a) this.f1947r.m37463c().get(i8);
            int i9 = a.f1957b[c0383i.m1707a().ordinal()];
            if (i9 != 1) {
                if (i9 == 2) {
                    if (i8 == 0) {
                        this.f1933d.setColor(-16777216);
                        this.f1933d.setAlpha(255);
                        canvas.drawRect(this.f1938i, this.f1933d);
                    }
                    if (c0383i.m1710d()) {
                        m2260p(canvas, matrix, abstractC7977a, abstractC7977a2);
                    } else {
                        m2262r(canvas, matrix, abstractC7977a);
                    }
                } else if (i9 != 3) {
                    if (i9 == 4) {
                        if (c0383i.m1710d()) {
                            m2258n(canvas, matrix, abstractC7977a, abstractC7977a2);
                        } else {
                            m2256l(canvas, matrix, abstractC7977a, abstractC7977a2);
                        }
                    }
                } else if (c0383i.m1710d()) {
                    m2259o(canvas, matrix, abstractC7977a, abstractC7977a2);
                } else {
                    m2257m(canvas, matrix, abstractC7977a, abstractC7977a2);
                }
            } else if (m2263s()) {
                this.f1933d.setAlpha(255);
                canvas.drawRect(this.f1938i, this.f1933d);
            }
        }
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35371b("Layer#restoreLayer");
        }
        canvas.restore();
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35372c("Layer#restoreLayer");
        }
    }

    /* JADX INFO: renamed from: r */
    private void m2262r(Canvas canvas, Matrix matrix, AbstractC7977a abstractC7977a) {
        this.f1930a.set((Path) abstractC7977a.mo37430h());
        this.f1930a.transform(matrix);
        canvas.drawPath(this.f1930a, this.f1935f);
    }

    /* JADX INFO: renamed from: s */
    private boolean m2263s() {
        if (this.f1947r.m37461a().isEmpty()) {
            return false;
        }
        for (int i8 = 0; i8 < this.f1947r.m37462b().size(); i8++) {
            if (((C0383i) this.f1947r.m37462b().get(i8)).m1707a() != C0383i.a.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    private void m2264t() {
        if (this.f1951v != null) {
            return;
        }
        if (this.f1950u == null) {
            this.f1951v = Collections.EMPTY_LIST;
            return;
        }
        this.f1951v = new ArrayList();
        for (AbstractC0474b abstractC0474b = this.f1950u; abstractC0474b != null; abstractC0474b = abstractC0474b.f1950u) {
            this.f1951v.add(abstractC0474b);
        }
    }

    /* JADX INFO: renamed from: u */
    private void m2265u(Canvas canvas) {
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35371b("Layer#clearLayer");
        }
        RectF rectF = this.f1938i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f1937h);
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35372c("Layer#clearLayer");
        }
    }

    /* JADX INFO: renamed from: w */
    static AbstractC0474b m2266w(C0475c c0475c, C0477e c0477e, C4414o c4414o, C7698i c7698i) {
        switch (a.f1956a[c0477e.m2294g().ordinal()]) {
            case 1:
                return new C0479g(c4414o, c0477e, c0475c, c7698i);
            case 2:
                return new C0475c(c4414o, c0477e, c7698i.m35394o(c0477e.m2301n()), c7698i);
            case 3:
                return new C0480h(c4414o, c0477e);
            case 4:
                return new C0476d(c4414o, c0477e);
            case 5:
                return new C0478f(c4414o, c0477e);
            case 6:
                return new C0481i(c4414o, c0477e);
            default:
                AbstractC1268g.m5461c("Unknown layer type " + c0477e.m2294g());
                return null;
        }
    }

    /* JADX INFO: renamed from: A */
    public C0911j m2267A() {
        return this.f1946q.m2291d();
    }

    /* JADX INFO: renamed from: B */
    C0477e m2268B() {
        return this.f1946q;
    }

    /* JADX INFO: renamed from: C */
    boolean m2269C() {
        C7984h c7984h = this.f1947r;
        return (c7984h == null || c7984h.m37461a().isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: D */
    boolean m2270D() {
        return this.f1949t != null;
    }

    /* JADX INFO: renamed from: I */
    public void m2271I(AbstractC7977a abstractC7977a) {
        this.f1952w.remove(abstractC7977a);
    }

    /* JADX INFO: renamed from: K */
    void m2273K(AbstractC0474b abstractC0474b) {
        this.f1949t = abstractC0474b;
    }

    /* JADX INFO: renamed from: L */
    void mo2274L(boolean z8) {
        if (z8 && this.f1926A == null) {
            this.f1926A = new C7764a();
        }
        this.f1955z = z8;
    }

    /* JADX INFO: renamed from: M */
    void m2275M(AbstractC0474b abstractC0474b) {
        this.f1950u = abstractC0474b;
    }

    /* JADX INFO: renamed from: N */
    void mo2276N(float f9) {
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35371b("BaseLayer#setProgress");
            AbstractC7694e.m35371b("BaseLayer#setProgress.transform");
        }
        this.f1953x.m37491m(f9);
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35372c("BaseLayer#setProgress.transform");
        }
        if (this.f1947r != null) {
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35371b("BaseLayer#setProgress.mask");
            }
            for (int i8 = 0; i8 < this.f1947r.m37461a().size(); i8++) {
                ((AbstractC7977a) this.f1947r.m37461a().get(i8)).mo37436n(f9);
            }
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35372c("BaseLayer#setProgress.mask");
            }
        }
        if (this.f1948s != null) {
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35371b("BaseLayer#setProgress.inout");
            }
            this.f1948s.mo37436n(f9);
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35372c("BaseLayer#setProgress.inout");
            }
        }
        if (this.f1949t != null) {
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35371b("BaseLayer#setProgress.matte");
            }
            this.f1949t.mo2276N(f9);
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35372c("BaseLayer#setProgress.matte");
            }
        }
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35371b("BaseLayer#setProgress.animations." + this.f1952w.size());
        }
        for (int i9 = 0; i9 < this.f1952w.size(); i9++) {
            ((AbstractC7977a) this.f1952w.get(i9)).mo37436n(f9);
        }
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35372c("BaseLayer#setProgress.animations." + this.f1952w.size());
            AbstractC7694e.m35372c("BaseLayer#setProgress");
        }
    }

    @Override // p474z2.AbstractC7977a.b
    /* JADX INFO: renamed from: a */
    public void mo2248a() {
        m2251G();
    }

    @Override // p465y2.InterfaceC7897e
    /* JADX INFO: renamed from: d */
    public void mo2278d(Canvas canvas, Matrix matrix, int i8, C1265d c1265d) {
        Paint paint;
        Integer num;
        AbstractC7694e.m35371b(this.f1943n);
        if (!this.f1954y || this.f1946q.m2312y()) {
            AbstractC7694e.m35372c(this.f1943n);
            return;
        }
        m2264t();
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35371b("Layer#parentMatrix");
        }
        this.f1931b.reset();
        this.f1931b.set(matrix);
        for (int size = this.f1951v.size() - 1; size >= 0; size--) {
            this.f1931b.preConcat(((AbstractC0474b) this.f1951v.get(size)).f1953x.m37487i());
        }
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35372c("Layer#parentMatrix");
        }
        AbstractC7977a abstractC7977aM37489k = this.f1953x.m37489k();
        int iIntValue = (int) ((((i8 / 255.0f) * ((abstractC7977aM37489k == null || (num = (Integer) abstractC7977aM37489k.mo37430h()) == null) ? 100 : num.intValue())) / 100.0f) * 255.0f);
        if (!m2270D() && !m2269C() && m2282x() == EnumC0382h.NORMAL) {
            this.f1931b.preConcat(this.f1953x.m37487i());
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35371b("Layer#drawLayer");
            }
            mo2281v(canvas, this.f1931b, iIntValue, c1265d);
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35372c("Layer#drawLayer");
            }
            m2252H(AbstractC7694e.m35372c(this.f1943n));
            return;
        }
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35371b("Layer#computeBounds");
        }
        mo2279f(this.f1938i, this.f1931b, false);
        m2250F(this.f1938i, matrix);
        this.f1931b.preConcat(this.f1953x.m37487i());
        m2249E(this.f1938i, this.f1931b);
        this.f1939j.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.f1932c);
        if (!this.f1932c.isIdentity()) {
            Matrix matrix2 = this.f1932c;
            matrix2.invert(matrix2);
            this.f1932c.mapRect(this.f1939j);
        }
        if (!this.f1938i.intersect(this.f1939j)) {
            this.f1938i.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        if (AbstractC7694e.m35377h()) {
            AbstractC7694e.m35372c("Layer#computeBounds");
        }
        if (this.f1938i.width() >= 1.0f && this.f1938i.height() >= 1.0f) {
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35371b("Layer#saveLayer");
            }
            this.f1933d.setAlpha(255);
            AbstractC0579e.m2726b(this.f1933d, m2282x().m1706f());
            AbstractC1287z.m5547n(canvas, this.f1938i, this.f1933d);
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35372c("Layer#saveLayer");
            }
            if (m2282x() != EnumC0382h.MULTIPLY) {
                m2265u(canvas);
            } else if (Build.VERSION.SDK_INT < 29) {
                if (this.f1929D == null) {
                    C7764a c7764a = new C7764a();
                    this.f1929D = c7764a;
                    c7764a.setColor(-1);
                }
                RectF rectF = this.f1938i;
                canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f1929D);
            }
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35371b("Layer#drawLayer");
            }
            mo2281v(canvas, this.f1931b, iIntValue, c1265d);
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35372c("Layer#drawLayer");
            }
            if (m2269C()) {
                m2261q(canvas, this.f1931b);
            }
            if (m2270D()) {
                if (AbstractC7694e.m35377h()) {
                    AbstractC7694e.m35371b("Layer#drawMatte");
                    AbstractC7694e.m35371b("Layer#saveLayer");
                }
                AbstractC1287z.m5548o(canvas, this.f1938i, this.f1936g, 19);
                if (AbstractC7694e.m35377h()) {
                    AbstractC7694e.m35372c("Layer#saveLayer");
                }
                m2265u(canvas);
                this.f1949t.mo2278d(canvas, matrix, i8, null);
                if (AbstractC7694e.m35377h()) {
                    AbstractC7694e.m35371b("Layer#restoreLayer");
                }
                canvas.restore();
                if (AbstractC7694e.m35377h()) {
                    AbstractC7694e.m35372c("Layer#restoreLayer");
                    AbstractC7694e.m35372c("Layer#drawMatte");
                }
            }
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35371b("Layer#restoreLayer");
            }
            canvas.restore();
            if (AbstractC7694e.m35377h()) {
                AbstractC7694e.m35372c("Layer#restoreLayer");
            }
        }
        if (this.f1955z && (paint = this.f1926A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.f1926A.setColor(-251901);
            this.f1926A.setStrokeWidth(4.0f);
            canvas.drawRect(this.f1938i, this.f1926A);
            this.f1926A.setStyle(Paint.Style.FILL);
            this.f1926A.setColor(1357638635);
            canvas.drawRect(this.f1938i, this.f1926A);
        }
        m2252H(AbstractC7694e.m35372c(this.f1943n));
    }

    @Override // p021C2.InterfaceC0255f
    /* JADX INFO: renamed from: e */
    public void mo1088e(C0254e c0254e, int i8, List list, C0254e c0254e2) {
        AbstractC0474b abstractC0474b = this.f1949t;
        if (abstractC0474b != null) {
            C0254e c0254eM1081a = c0254e2.m1081a(abstractC0474b.getName());
            if (c0254e.m1082c(this.f1949t.getName(), i8)) {
                list.add(c0254eM1081a.m1087i(this.f1949t));
            }
            if (c0254e.m1085g(this.f1949t.getName(), i8) && c0254e.m1086h(getName(), i8)) {
                this.f1949t.mo2272J(c0254e, c0254e.m1084e(this.f1949t.getName(), i8) + i8, list, c0254eM1081a);
            }
        }
        if (c0254e.m1085g(getName(), i8)) {
            if (!"__container".equals(getName())) {
                c0254e2 = c0254e2.m1081a(getName());
                if (c0254e.m1082c(getName(), i8)) {
                    list.add(c0254e2.m1087i(this));
                }
            }
            if (c0254e.m1086h(getName(), i8)) {
                mo2272J(c0254e, i8 + c0254e.m1084e(getName(), i8), list, c0254e2);
            }
        }
    }

    @Override // p465y2.InterfaceC7897e
    /* JADX INFO: renamed from: f */
    public void mo2279f(RectF rectF, Matrix matrix, boolean z8) {
        this.f1938i.set(0.0f, 0.0f, 0.0f, 0.0f);
        m2264t();
        this.f1944o.set(matrix);
        if (z8) {
            List list = this.f1951v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f1944o.preConcat(((AbstractC0474b) this.f1951v.get(size)).f1953x.m37487i());
                }
            } else {
                AbstractC0474b abstractC0474b = this.f1950u;
                if (abstractC0474b != null) {
                    this.f1944o.preConcat(abstractC0474b.f1953x.m37487i());
                }
            }
        }
        this.f1944o.preConcat(this.f1953x.m37487i());
    }

    @Override // p465y2.InterfaceC7895c
    public String getName() {
        return this.f1946q.m2297j();
    }

    @Override // p021C2.InterfaceC0255f
    /* JADX INFO: renamed from: j */
    public void mo1089j(Object obj, C1389c c1389c) {
        this.f1953x.m37485f(obj, c1389c);
    }

    /* JADX INFO: renamed from: k */
    public void m2280k(AbstractC7977a abstractC7977a) {
        if (abstractC7977a == null) {
            return;
        }
        this.f1952w.add(abstractC7977a);
    }

    /* JADX INFO: renamed from: v */
    abstract void mo2281v(Canvas canvas, Matrix matrix, int i8, C1265d c1265d);

    /* JADX INFO: renamed from: x */
    public EnumC0382h m2282x() {
        return this.f1946q.m2288a();
    }

    /* JADX INFO: renamed from: y */
    public C0375a mo2283y() {
        return this.f1946q.m2289b();
    }

    /* JADX INFO: renamed from: z */
    public BlurMaskFilter m2284z(float f9) {
        if (this.f1927B == f9) {
            return this.f1928C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f9 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.f1928C = blurMaskFilter;
        this.f1927B = f9;
        return blurMaskFilter;
    }

    @Override // p465y2.InterfaceC7895c
    /* JADX INFO: renamed from: c */
    public void mo2277c(List list, List list2) {
    }

    /* JADX INFO: renamed from: J */
    void mo2272J(C0254e c0254e, int i8, List list, C0254e c0254e2) {
    }
}
