package p147Q2;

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
import p156R2.InterfaceC2260m;
import p183U2.InterfaceC2531d;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: Q2.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2119m extends Drawable implements C2123q.b, Animatable {

    /* JADX INFO: renamed from: n */
    private final a f9108n;

    /* JADX INFO: renamed from: o */
    private boolean f9109o;

    /* JADX INFO: renamed from: p */
    private boolean f9110p;

    /* JADX INFO: renamed from: q */
    private boolean f9111q;

    /* JADX INFO: renamed from: r */
    private boolean f9112r;

    /* JADX INFO: renamed from: s */
    private int f9113s;

    /* JADX INFO: renamed from: t */
    private int f9114t;

    /* JADX INFO: renamed from: u */
    private boolean f9115u;

    /* JADX INFO: renamed from: v */
    private Paint f9116v;

    /* JADX INFO: renamed from: w */
    private Rect f9117w;

    /* JADX INFO: renamed from: x */
    private List f9118x;

    /* JADX INFO: renamed from: Q2.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        final InterfaceC2531d f9119a;

        /* JADX INFO: renamed from: b */
        final C2123q f9120b;

        public a(InterfaceC2531d interfaceC2531d, C2123q c2123q) {
            this.f9119a = interfaceC2531d;
            this.f9120b = c2123q;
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
            return new C2119m(this);
        }
    }

    public C2119m(Context context, C2116j c2116j, InterfaceC2531d interfaceC2531d, InterfaceC2260m interfaceC2260m, int i8, int i9, Bitmap bitmap) {
        this(new a(interfaceC2531d, new C2123q(ComponentCallbacks2C4420d.m23165d(context), c2116j, i8, i9, interfaceC2260m, bitmap)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    private Drawable.Callback m10119b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    /* JADX INFO: renamed from: d */
    private Rect m10120d() {
        if (this.f9117w == null) {
            this.f9117w = new Rect();
        }
        return this.f9117w;
    }

    /* JADX INFO: renamed from: h */
    private Paint m10121h() {
        if (this.f9116v == null) {
            this.f9116v = new Paint(2);
        }
        return this.f9116v;
    }

    /* JADX INFO: renamed from: k */
    private void m10122k() {
        List list = this.f9118x;
        if (list == null || list.size() <= 0) {
            return;
        }
        AbstractC3307b.m14783a(this.f9118x.get(0));
        throw null;
    }

    /* JADX INFO: renamed from: m */
    private void m10123m() {
        this.f9113s = 0;
    }

    /* JADX INFO: renamed from: o */
    private void m10124o() {
        AbstractC6725k.m32299b(!this.f9111q, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f9108n.f9120b.m10162f() == 1) {
            invalidateSelf();
        } else {
            if (this.f9109o) {
                return;
            }
            this.f9109o = true;
            this.f9108n.f9120b.m10169s(this);
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: p */
    private void m10125p() {
        this.f9109o = false;
        this.f9108n.f9120b.m10170t(this);
    }

    @Override // p147Q2.C2123q.b
    /* JADX INFO: renamed from: a */
    public void mo10126a() {
        if (m10119b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (m10130g() == m10129f() - 1) {
            this.f9113s++;
        }
        int i8 = this.f9114t;
        if (i8 == -1 || this.f9113s < i8) {
            return;
        }
        stop();
        m10122k();
    }

    /* JADX INFO: renamed from: c */
    public ByteBuffer m10127c() {
        return this.f9108n.f9120b.m10158b();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (m10132j()) {
            return;
        }
        if (this.f9115u) {
            Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), m10120d());
            this.f9115u = false;
        }
        canvas.drawBitmap(this.f9108n.f9120b.m10159c(), (Rect) null, m10120d(), m10121h());
    }

    /* JADX INFO: renamed from: e */
    public Bitmap m10128e() {
        return this.f9108n.f9120b.m10161e();
    }

    /* JADX INFO: renamed from: f */
    public int m10129f() {
        return this.f9108n.f9120b.m10162f();
    }

    /* JADX INFO: renamed from: g */
    public int m10130g() {
        return this.f9108n.f9120b.m10160d();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f9108n;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f9108n.f9120b.m10163h();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f9108n.f9120b.m10166l();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    /* JADX INFO: renamed from: i */
    public int m10131i() {
        return this.f9108n.f9120b.m10165k();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f9109o;
    }

    /* JADX INFO: renamed from: j */
    boolean m10132j() {
        return this.f9111q;
    }

    /* JADX INFO: renamed from: l */
    public void m10133l() {
        this.f9111q = true;
        this.f9108n.f9120b.m10157a();
    }

    /* JADX INFO: renamed from: n */
    public void m10134n(int i8) {
        if (i8 <= 0 && i8 != -1 && i8 != 0) {
            throw new IllegalArgumentException("Loop count must be greater than 0, or equal to LOOP_FOREVER, or equal to LOOP_INTRINSIC");
        }
        if (i8 != 0) {
            this.f9114t = i8;
        } else {
            int iM10164i = this.f9108n.f9120b.m10164i();
            this.f9114t = iM10164i != 0 ? iM10164i : -1;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f9115u = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i8) {
        m10121h().setAlpha(i8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        m10121h().setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z8, boolean z9) {
        AbstractC6725k.m32299b(!this.f9111q, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f9112r = z8;
        if (!z8) {
            m10125p();
        } else if (this.f9110p) {
            m10124o();
        }
        return super.setVisible(z8, z9);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f9110p = true;
        m10123m();
        if (this.f9112r) {
            m10124o();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f9110p = false;
        m10125p();
    }

    C2119m(a aVar) {
        this.f9114t = -1;
        this.f9112r = true;
        this.f9108n = (a) AbstractC6725k.m32302e(aVar);
        m10134n(0);
    }
}
