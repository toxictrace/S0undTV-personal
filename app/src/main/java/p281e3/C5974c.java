package p281e3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.support.v4.media.session.AbstractC3307b;
import android.view.Gravity;
import com.bumptech.glide.ComponentCallbacks2C4420d;
import java.nio.ByteBuffer;
import java.util.List;
import p129O2.InterfaceC1777a;
import p156R2.InterfaceC2260m;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: e3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5974c extends Drawable implements C5978g.b, Animatable {

    /* JADX INFO: renamed from: n */
    private final a f26615n;

    /* JADX INFO: renamed from: o */
    private boolean f26616o;

    /* JADX INFO: renamed from: p */
    private boolean f26617p;

    /* JADX INFO: renamed from: q */
    private boolean f26618q;

    /* JADX INFO: renamed from: r */
    private boolean f26619r;

    /* JADX INFO: renamed from: s */
    private int f26620s;

    /* JADX INFO: renamed from: t */
    private int f26621t;

    /* JADX INFO: renamed from: u */
    private boolean f26622u;

    /* JADX INFO: renamed from: v */
    private Paint f26623v;

    /* JADX INFO: renamed from: w */
    private Rect f26624w;

    /* JADX INFO: renamed from: x */
    private List f26625x;

    /* JADX INFO: renamed from: e3.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        final C5978g f26626a;

        a(C5978g c5978g) {
            this.f26626a = c5978g;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C5974c(this);
        }
    }

    public C5974c(Context context, InterfaceC1777a interfaceC1777a, InterfaceC2260m interfaceC2260m, int i8, int i9, Bitmap bitmap) {
        this(new a(new C5978g(ComponentCallbacks2C4420d.m23165d(context), interfaceC1777a, i8, i9, interfaceC2260m, bitmap)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    private Drawable.Callback m29987b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    /* JADX INFO: renamed from: d */
    private Rect m29988d() {
        if (this.f26624w == null) {
            this.f26624w = new Rect();
        }
        return this.f26624w;
    }

    /* JADX INFO: renamed from: h */
    private Paint m29989h() {
        if (this.f26623v == null) {
            this.f26623v = new Paint(2);
        }
        return this.f26623v;
    }

    /* JADX INFO: renamed from: j */
    private void m29990j() {
        List list = this.f26625x;
        if (list == null || list.size() <= 0) {
            return;
        }
        AbstractC3307b.m14783a(this.f26625x.get(0));
        throw null;
    }

    /* JADX INFO: renamed from: l */
    private void m29991l() {
        this.f26620s = 0;
    }

    /* JADX INFO: renamed from: n */
    private void m29992n() {
        AbstractC6725k.m32299b(!this.f26618q, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f26615n.f26626a.m30014f() == 1) {
            invalidateSelf();
        } else {
            if (this.f26616o) {
                return;
            }
            this.f26616o = true;
            this.f26615n.f26626a.m30020r(this);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: o */
    private void m29993o() {
        this.f26616o = false;
        this.f26615n.f26626a.m30021s(this);
    }

    @Override // p281e3.C5978g.b
    /* JADX INFO: renamed from: a */
    public void mo29994a() {
        if (m29987b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (m29998g() == m29997f() - 1) {
            this.f26620s++;
        }
        int i8 = this.f26621t;
        if (i8 == -1 || this.f26620s < i8) {
            return;
        }
        stop();
        m29990j();
    }

    /* JADX INFO: renamed from: c */
    public ByteBuffer m29995c() {
        return this.f26615n.f26626a.m30010b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f26618q) {
            return;
        }
        if (this.f26622u) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m29988d());
            this.f26622u = false;
        }
        canvas.drawBitmap(this.f26615n.f26626a.m30011c(), (Rect) null, m29988d(), m29989h());
    }

    /* JADX INFO: renamed from: e */
    public Bitmap m29996e() {
        return this.f26615n.f26626a.m30013e();
    }

    /* JADX INFO: renamed from: f */
    public int m29997f() {
        return this.f26615n.f26626a.m30014f();
    }

    /* JADX INFO: renamed from: g */
    public int m29998g() {
        return this.f26615n.f26626a.m30012d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f26615n;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f26615n.f26626a.m30015h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f26615n.f26626a.m30017k();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    /* JADX INFO: renamed from: i */
    public int m29999i() {
        return this.f26615n.f26626a.m30016j();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f26616o;
    }

    /* JADX INFO: renamed from: k */
    public void m30000k() {
        this.f26618q = true;
        this.f26615n.f26626a.m30009a();
    }

    /* JADX INFO: renamed from: m */
    public void m30001m(InterfaceC2260m interfaceC2260m, Bitmap bitmap) {
        this.f26615n.f26626a.m30019o(interfaceC2260m, bitmap);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f26622u = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        m29989h().setAlpha(i8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m29989h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z8, boolean z9) {
        AbstractC6725k.m32299b(!this.f26618q, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f26619r = z8;
        if (!z8) {
            m29993o();
        } else if (this.f26617p) {
            m29992n();
        }
        return super.setVisible(z8, z9);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f26617p = true;
        m29991l();
        if (this.f26619r) {
            m29992n();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f26617p = false;
        m29993o();
    }

    C5974c(a aVar) {
        this.f26619r = true;
        this.f26621t = -1;
        this.f26615n = (a) AbstractC6725k.m32302e(aVar);
    }
}
