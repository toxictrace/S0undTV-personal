package androidx.leanback.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import p354m0.AbstractC6591b;
import p354m0.AbstractC6592c;
import p354m0.AbstractC6593d;
import p372o0.C6760c;

/* JADX INFO: renamed from: androidx.leanback.widget.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3742l extends C6760c {

    /* JADX INFO: renamed from: p */
    private Drawable f16955p;

    public C3742l(Context context, C3740k c3740k, Drawable drawable, Drawable drawable2, AbstractC3723b0 abstractC3723b0) {
        m18633i(context, c3740k, drawable, drawable2, abstractC3723b0);
    }

    /* JADX INFO: renamed from: h */
    private static int m18629h(Context context) {
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(AbstractC6591b.f28970d, typedValue, true) ? context.getResources().getColor(typedValue.resourceId) : context.getResources().getColor(AbstractC6592c.f28988a);
    }

    /* JADX INFO: renamed from: e */
    void m18630e(Context context, C3740k c3740k, AbstractC3723b0 abstractC3723b0) {
        AbstractC3719Z.a aVarM18622p = c3740k.m18622p();
        AbstractC3719Z.a aVarM18621o = c3740k.m18621o();
        c3740k.m18505a(aVarM18622p.m18517a(context.getResources().getDimensionPixelSize(AbstractC6593d.f29043o)), aVarM18622p.m18517a(context.getResources().getDimensionPixelSize(AbstractC6593d.f29044p))).m18539f(abstractC3723b0);
        c3740k.m18505a(aVarM18621o.m18519c(), aVarM18621o.m18520d()).m18540g(m32412b(1), C6760c.a.f29594e);
        c3740k.m18505a(aVarM18622p.m18519c(), aVarM18622p.m18520d()).m18540g(m32412b(0), C6760c.a.f29595f);
    }

    /* JADX INFO: renamed from: f */
    public Drawable m18631f() {
        return this.f16955p;
    }

    /* JADX INFO: renamed from: g */
    public Drawable m18632g() {
        return m32412b(0).m32416b();
    }

    /* JADX INFO: renamed from: i */
    void m18633i(Context context, C3740k c3740k, Drawable drawable, Drawable drawable2, AbstractC3723b0 abstractC3723b0) {
        if (drawable2 instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) drawable2;
            if (colorDrawable.getColor() == 0) {
                colorDrawable.setColor(m18629h(context));
            }
        }
        m32411a(drawable);
        this.f16955p = drawable2;
        m32411a(drawable2);
        m18630e(context, c3740k, abstractC3723b0);
    }
}
