package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: renamed from: androidx.appcompat.widget.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3421r extends ImageView {

    /* JADX INFO: renamed from: n */
    private final C3403e f14129n;

    /* JADX INFO: renamed from: o */
    private final C3420q f14130o;

    /* JADX INFO: renamed from: p */
    private boolean f14131p;

    public C3421r(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C3403e c3403e = this.f14129n;
        if (c3403e != null) {
            c3403e.m15403b();
        }
        C3420q c3420q = this.f14130o;
        if (c3420q != null) {
            c3420q.m15474c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C3403e c3403e = this.f14129n;
        if (c3403e != null) {
            return c3403e.m15404c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3403e c3403e = this.f14129n;
        if (c3403e != null) {
            return c3403e.m15405d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C3420q c3420q = this.f14130o;
        if (c3420q != null) {
            return c3420q.m15475d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C3420q c3420q = this.f14130o;
        if (c3420q != null) {
            return c3420q.m15476e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.f14130o.m15477f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3403e c3403e = this.f14129n;
        if (c3403e != null) {
            c3403e.m15407f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i8) {
        super.setBackgroundResource(i8);
        C3403e c3403e = this.f14129n;
        if (c3403e != null) {
            c3403e.m15408g(i8);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C3420q c3420q = this.f14130o;
        if (c3420q != null) {
            c3420q.m15474c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C3420q c3420q = this.f14130o;
        if (c3420q != null && drawable != null && !this.f14131p) {
            c3420q.m15479h(drawable);
        }
        super.setImageDrawable(drawable);
        C3420q c3420q2 = this.f14130o;
        if (c3420q2 != null) {
            c3420q2.m15474c();
            if (this.f14131p) {
                return;
            }
            this.f14130o.m15473b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i8) {
        super.setImageLevel(i8);
        this.f14131p = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i8) {
        C3420q c3420q = this.f14130o;
        if (c3420q != null) {
            c3420q.m15480i(i8);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C3420q c3420q = this.f14130o;
        if (c3420q != null) {
            c3420q.m15474c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C3403e c3403e = this.f14129n;
        if (c3403e != null) {
            c3403e.m15410i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C3403e c3403e = this.f14129n;
        if (c3403e != null) {
            c3403e.m15411j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C3420q c3420q = this.f14130o;
        if (c3420q != null) {
            c3420q.m15481j(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C3420q c3420q = this.f14130o;
        if (c3420q != null) {
            c3420q.m15482k(mode);
        }
    }

    public C3421r(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C3421r(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f14131p = false;
        AbstractC3391W.m15331a(this, getContext());
        C3403e c3403e = new C3403e(this);
        this.f14129n = c3403e;
        c3403e.m15406e(attributeSet, i8);
        C3420q c3420q = new C3420q(this);
        this.f14130o = c3420q;
        c3420q.m15478g(attributeSet, i8);
    }
}
