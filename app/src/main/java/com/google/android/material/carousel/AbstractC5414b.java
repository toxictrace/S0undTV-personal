package com.google.android.material.carousel;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.google.android.material.carousel.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5414b {

    /* JADX INFO: renamed from: a */
    final int f23284a;

    /* JADX INFO: renamed from: com.google.android.material.carousel.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC5414b {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CarouselLayoutManager f23285b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i8, CarouselLayoutManager carouselLayoutManager) {
            super(i8, null);
            this.f23285b = carouselLayoutManager;
        }

        @Override // com.google.android.material.carousel.AbstractC5414b
        /* JADX INFO: renamed from: d */
        int mo26577d() {
            return this.f23285b.m21182c0();
        }

        @Override // com.google.android.material.carousel.AbstractC5414b
        /* JADX INFO: renamed from: e */
        int mo26578e() {
            return this.f23285b.m21195j0();
        }

        @Override // com.google.android.material.carousel.AbstractC5414b
        /* JADX INFO: renamed from: f */
        int mo26579f() {
            return this.f23285b.m21211t0() - this.f23285b.m21196k0();
        }

        @Override // com.google.android.material.carousel.AbstractC5414b
        /* JADX INFO: renamed from: g */
        int mo26580g() {
            return mo26581h();
        }

        @Override // com.google.android.material.carousel.AbstractC5414b
        /* JADX INFO: renamed from: h */
        int mo26581h() {
            return 0;
        }

        @Override // com.google.android.material.carousel.AbstractC5414b
        /* JADX INFO: renamed from: i */
        public void mo26582i(View view, int i8, int i9) {
            int iMo26578e = mo26578e();
            this.f23285b.m21154G0(view, iMo26578e, i8, iMo26578e + m26584k(view), i9);
        }

        @Override // com.google.android.material.carousel.AbstractC5414b
        /* JADX INFO: renamed from: j */
        public void mo26583j(View view, Rect rect, float f9, float f10) {
            view.offsetTopAndBottom((int) (f10 - (rect.top + f9)));
        }

        /* JADX INFO: renamed from: k */
        int m26584k(View view) {
            RecyclerView.C4093r c4093r = (RecyclerView.C4093r) view.getLayoutParams();
            return this.f23285b.m21180Y(view) + ((ViewGroup.MarginLayoutParams) c4093r).leftMargin + ((ViewGroup.MarginLayoutParams) c4093r).rightMargin;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractC5414b {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CarouselLayoutManager f23286b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i8, CarouselLayoutManager carouselLayoutManager) {
            super(i8, null);
            this.f23286b = carouselLayoutManager;
        }

        @Override // com.google.android.material.carousel.AbstractC5414b
        /* JADX INFO: renamed from: d */
        int mo26577d() {
            return this.f23286b.m21182c0() - this.f23286b.m21193i0();
        }

        @Override // com.google.android.material.carousel.AbstractC5414b
        /* JADX INFO: renamed from: e */
        int mo26578e() {
            return 0;
        }

        @Override // com.google.android.material.carousel.AbstractC5414b
        /* JADX INFO: renamed from: f */
        int mo26579f() {
            return this.f23286b.m21211t0();
        }

        @Override // com.google.android.material.carousel.AbstractC5414b
        /* JADX INFO: renamed from: g */
        int mo26580g() {
            return this.f23286b.m26555J2() ? mo26579f() : mo26578e();
        }

        @Override // com.google.android.material.carousel.AbstractC5414b
        /* JADX INFO: renamed from: h */
        int mo26581h() {
            return this.f23286b.m21197l0();
        }

        @Override // com.google.android.material.carousel.AbstractC5414b
        /* JADX INFO: renamed from: i */
        public void mo26582i(View view, int i8, int i9) {
            int iMo26581h = mo26581h();
            this.f23286b.m21154G0(view, i8, iMo26581h, i9, iMo26581h + m26585k(view));
        }

        @Override // com.google.android.material.carousel.AbstractC5414b
        /* JADX INFO: renamed from: j */
        public void mo26583j(View view, Rect rect, float f9, float f10) {
            view.offsetLeftAndRight((int) (f10 - (rect.left + f9)));
        }

        /* JADX INFO: renamed from: k */
        int m26585k(View view) {
            RecyclerView.C4093r c4093r = (RecyclerView.C4093r) view.getLayoutParams();
            return this.f23286b.m21179X(view) + ((ViewGroup.MarginLayoutParams) c4093r).topMargin + ((ViewGroup.MarginLayoutParams) c4093r).bottomMargin;
        }
    }

    /* synthetic */ AbstractC5414b(int i8, a aVar) {
        this(i8);
    }

    /* JADX INFO: renamed from: a */
    private static AbstractC5414b m26574a(CarouselLayoutManager carouselLayoutManager) {
        return new b(0, carouselLayoutManager);
    }

    /* JADX INFO: renamed from: b */
    static AbstractC5414b m26575b(CarouselLayoutManager carouselLayoutManager, int i8) {
        if (i8 == 0) {
            return m26574a(carouselLayoutManager);
        }
        if (i8 == 1) {
            return m26576c(carouselLayoutManager);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* JADX INFO: renamed from: c */
    private static AbstractC5414b m26576c(CarouselLayoutManager carouselLayoutManager) {
        return new a(1, carouselLayoutManager);
    }

    /* JADX INFO: renamed from: d */
    abstract int mo26577d();

    /* JADX INFO: renamed from: e */
    abstract int mo26578e();

    /* JADX INFO: renamed from: f */
    abstract int mo26579f();

    /* JADX INFO: renamed from: g */
    abstract int mo26580g();

    /* JADX INFO: renamed from: h */
    abstract int mo26581h();

    /* JADX INFO: renamed from: i */
    abstract void mo26582i(View view, int i8, int i9);

    /* JADX INFO: renamed from: j */
    abstract void mo26583j(View view, Rect rect, float f9, float f10);

    private AbstractC5414b(int i8) {
        this.f23284a = i8;
    }
}
