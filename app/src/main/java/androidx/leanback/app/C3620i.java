package androidx.leanback.app;

import android.animation.PropertyValuesHolder;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.leanback.widget.AbstractC3723b0;
import androidx.leanback.widget.C3742l;
import p354m0.AbstractC6593d;
import p372o0.C6761d;

/* JADX INFO: renamed from: androidx.leanback.app.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3620i {

    /* JADX INFO: renamed from: a */
    final C3619h f16158a;

    /* JADX INFO: renamed from: b */
    C3742l f16159b;

    /* JADX INFO: renamed from: c */
    int f16160c;

    /* JADX INFO: renamed from: d */
    C3618g f16161d;

    /* JADX INFO: renamed from: e */
    Bitmap f16162e;

    /* JADX INFO: renamed from: f */
    int f16163f;

    /* JADX INFO: renamed from: g */
    boolean f16164g = false;

    /* JADX INFO: renamed from: h */
    boolean f16165h = false;

    public C3620i(C3619h c3619h) {
        if (c3619h.f16134o1 != null) {
            throw new IllegalStateException("Each DetailsSupportFragment is allowed to initialize DetailsSupportFragmentBackgroundController once");
        }
        c3619h.f16134o1 = this;
        this.f16158a = c3619h;
    }

    /* JADX INFO: renamed from: a */
    public boolean m17747a() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    boolean m17748b() {
        C3618g c3618g = this.f16161d;
        if (c3618g == null) {
            return false;
        }
        c3618g.m17722f();
        return this.f16161d.m17720d();
    }

    /* JADX INFO: renamed from: c */
    public void m17749c() {
        int dimensionPixelSize = this.f16160c;
        if (dimensionPixelSize == 0) {
            dimensionPixelSize = this.f16158a.m17145C().getResources().getDimensionPixelSize(AbstractC6593d.f29039k);
        }
        C6761d c6761d = new C6761d();
        m17750d(c6761d, new ColorDrawable(), new AbstractC3723b0.b(c6761d, PropertyValuesHolder.ofInt((Property<?, Integer>) C6761d.f29607d, 0, -dimensionPixelSize)));
    }

    /* JADX INFO: renamed from: d */
    public void m17750d(Drawable drawable, Drawable drawable2, AbstractC3723b0.b bVar) {
        if (this.f16159b != null) {
            return;
        }
        Bitmap bitmap = this.f16162e;
        if (bitmap != null && (drawable instanceof C6761d)) {
            ((C6761d) drawable).m32438c(bitmap);
        }
        int i8 = this.f16163f;
        if (i8 != 0 && (drawable2 instanceof ColorDrawable)) {
            ((ColorDrawable) drawable2).setColor(i8);
        }
        C3742l c3742l = new C3742l(this.f16158a.m17145C(), this.f16158a.m17739u2(), drawable, drawable2, bVar);
        this.f16159b = c3742l;
        this.f16158a.m17729D2(c3742l);
        this.f16161d = new C3618g(null, this.f16158a.m17739u2(), this.f16159b.m18632g());
    }

    /* JADX INFO: renamed from: e */
    public final Drawable m17751e() {
        C3742l c3742l = this.f16159b;
        if (c3742l == null) {
            return null;
        }
        return c3742l.m18631f();
    }

    /* JADX INFO: renamed from: f */
    public final Drawable m17752f() {
        C3742l c3742l = this.f16159b;
        if (c3742l == null) {
            return null;
        }
        return c3742l.m18632g();
    }

    /* JADX INFO: renamed from: g */
    void m17753g() {
        if (this.f16164g) {
            return;
        }
        this.f16164g = true;
    }

    /* JADX INFO: renamed from: i */
    public final void m17755i(Bitmap bitmap) {
        this.f16162e = bitmap;
        Drawable drawableM17752f = m17752f();
        if (drawableM17752f instanceof C6761d) {
            ((C6761d) drawableM17752f).m32438c(this.f16162e);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m17756j(int i8) {
        this.f16163f = i8;
        Drawable drawableM17751e = m17751e();
        if (drawableM17751e instanceof ColorDrawable) {
            ((ColorDrawable) drawableM17751e).setColor(i8);
        }
    }

    /* JADX INFO: renamed from: k */
    void m17757k() {
        this.f16161d.m17719c(true, true);
        this.f16165h = true;
    }

    /* JADX INFO: renamed from: h */
    void m17754h() {
    }
}
