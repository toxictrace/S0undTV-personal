package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import p059G4.C0718h;
import p059G4.C0723m;

/* JADX INFO: renamed from: com.google.android.material.textfield.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5526h extends C0718h {

    /* JADX INFO: renamed from: W */
    b f23955W;

    /* JADX INFO: renamed from: com.google.android.material.textfield.h$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c extends AbstractC5526h {
        c(b bVar) {
            super(bVar);
        }

        @Override // p059G4.C0718h
        /* JADX INFO: renamed from: x */
        protected void mo3255x(Canvas canvas) {
            if (this.f23955W.f23956w.isEmpty()) {
                super.mo3255x(canvas);
                return;
            }
            canvas.save();
            if (Build.VERSION.SDK_INT >= 26) {
                canvas.clipOutRect(this.f23955W.f23956w);
            } else {
                canvas.clipRect(this.f23955W.f23956w, Region.Op.DIFFERENCE);
            }
            super.mo3255x(canvas);
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: w0 */
    static AbstractC5526h m27496w0(C0723m c0723m) {
        if (c0723m == null) {
            c0723m = new C0723m();
        }
        return m27497x0(new b(c0723m, new RectF()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public static AbstractC5526h m27497x0(b bVar) {
        return new c(bVar);
    }

    /* JADX INFO: renamed from: A0 */
    void m27498A0(float f9, float f10, float f11, float f12) {
        if (f9 == this.f23955W.f23956w.left && f10 == this.f23955W.f23956w.top && f11 == this.f23955W.f23956w.right && f12 == this.f23955W.f23956w.bottom) {
            return;
        }
        this.f23955W.f23956w.set(f9, f10, f11, f12);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: B0 */
    void m27499B0(RectF rectF) {
        m27498A0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // p059G4.C0718h, android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f23955W = new b(this.f23955W);
        return this;
    }

    /* JADX INFO: renamed from: y0 */
    boolean m27500y0() {
        return !this.f23955W.f23956w.isEmpty();
    }

    /* JADX INFO: renamed from: z0 */
    void m27501z0() {
        m27498A0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b extends C0718h.c {

        /* JADX INFO: renamed from: w */
        private final RectF f23956w;

        @Override // p059G4.C0718h.c, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            AbstractC5526h abstractC5526hM27497x0 = AbstractC5526h.m27497x0(this);
            abstractC5526hM27497x0.invalidateSelf();
            return abstractC5526hM27497x0;
        }

        private b(C0723m c0723m, RectF rectF) {
            super(c0723m, null);
            this.f23956w = rectF;
        }

        private b(b bVar) {
            super(bVar);
            this.f23956w = bVar.f23956w;
        }
    }

    private AbstractC5526h(b bVar) {
        super(bVar);
        this.f23955W = bVar;
    }
}
