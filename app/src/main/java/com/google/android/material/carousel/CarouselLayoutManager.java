package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.C4117j;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p054G.AbstractC0577c;
import p081J.AbstractC1182a;
import p126O.AbstractC1770h;
import p146Q1.AbstractC2106c;
import p395q4.AbstractC6953c;
import p395q4.AbstractC6960j;
import p404r4.AbstractC7133a;
import p440v4.InterfaceC7490a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class CarouselLayoutManager extends RecyclerView.AbstractC4092q implements InterfaceC7490a, RecyclerView.AbstractC4070A.b {

    /* JADX INFO: renamed from: A */
    private int f23252A;

    /* JADX INFO: renamed from: B */
    private Map f23253B;

    /* JADX INFO: renamed from: C */
    private AbstractC5414b f23254C;

    /* JADX INFO: renamed from: D */
    private final View.OnLayoutChangeListener f23255D;

    /* JADX INFO: renamed from: E */
    private int f23256E;

    /* JADX INFO: renamed from: F */
    private int f23257F;

    /* JADX INFO: renamed from: G */
    private int f23258G;

    /* JADX INFO: renamed from: s */
    int f23259s;

    /* JADX INFO: renamed from: t */
    int f23260t;

    /* JADX INFO: renamed from: u */
    int f23261u;

    /* JADX INFO: renamed from: v */
    private boolean f23262v;

    /* JADX INFO: renamed from: w */
    private final C5411c f23263w;

    /* JADX INFO: renamed from: x */
    private AbstractC5415c f23264x;

    /* JADX INFO: renamed from: y */
    private C5418f f23265y;

    /* JADX INFO: renamed from: z */
    private C5417e f23266z;

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5409a extends C4117j {
        C5409a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4070A
        /* JADX INFO: renamed from: a */
        public PointF mo18257a(int i8) {
            return CarouselLayoutManager.this.mo20797c(i8);
        }

        @Override // androidx.recyclerview.widget.C4117j
        /* JADX INFO: renamed from: t */
        public int mo21547t(View view, int i8) {
            if (CarouselLayoutManager.this.f23265y == null || !CarouselLayoutManager.this.mo26562f()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.m26563k2(carouselLayoutManager.m21200m0(view));
        }

        @Override // androidx.recyclerview.widget.C4117j
        /* JADX INFO: renamed from: u */
        public int mo21548u(View view, int i8) {
            if (CarouselLayoutManager.this.f23265y == null || CarouselLayoutManager.this.mo26562f()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.m26563k2(carouselLayoutManager.m21200m0(view));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class C5410b {

        /* JADX INFO: renamed from: a */
        final View f23268a;

        /* JADX INFO: renamed from: b */
        final float f23269b;

        /* JADX INFO: renamed from: c */
        final float f23270c;

        /* JADX INFO: renamed from: d */
        final C5412d f23271d;

        C5410b(View view, float f9, float f10, C5412d c5412d) {
            this.f23268a = view;
            this.f23269b = f9;
            this.f23270c = f10;
            this.f23271d = c5412d;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class C5411c extends RecyclerView.AbstractC4091p {

        /* JADX INFO: renamed from: a */
        private final Paint f23272a;

        /* JADX INFO: renamed from: b */
        private List f23273b;

        C5411c() {
            Paint paint = new Paint();
            this.f23272a = paint;
            this.f23273b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4091p
        /* JADX INFO: renamed from: i */
        public void mo20516i(Canvas canvas, RecyclerView recyclerView, RecyclerView.C4071B c4071b) {
            super.mo20516i(canvas, recyclerView, c4071b);
            this.f23272a.setStrokeWidth(recyclerView.getResources().getDimension(AbstractC6953c.f30143l));
            for (C5417e.c cVar : this.f23273b) {
                this.f23272a.setColor(AbstractC0577c.m2705d(-65281, -16776961, cVar.f23309c));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).mo26562f()) {
                    canvas.drawLine(cVar.f23308b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m26506E2(), cVar.f23308b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m26502A2(), this.f23272a);
                } else {
                    canvas.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).m26503B2(), cVar.f23308b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m26504C2(), cVar.f23308b, this.f23272a);
                }
            }
        }

        /* JADX INFO: renamed from: j */
        void m26566j(List list) {
            this.f23273b = Collections.unmodifiableList(list);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class C5412d {

        /* JADX INFO: renamed from: a */
        final C5417e.c f23274a;

        /* JADX INFO: renamed from: b */
        final C5417e.c f23275b;

        C5412d(C5417e.c cVar, C5417e.c cVar2) {
            AbstractC1770h.m8437a(cVar.f23307a <= cVar2.f23307a);
            this.f23274a = cVar;
            this.f23275b = cVar2;
        }
    }

    public CarouselLayoutManager() {
        this(new C5419g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A2 */
    public int m26502A2() {
        return this.f23254C.mo26577d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B2 */
    public int m26503B2() {
        return this.f23254C.mo26578e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C2 */
    public int m26504C2() {
        return this.f23254C.mo26579f();
    }

    /* JADX INFO: renamed from: D2 */
    private int m26505D2() {
        return this.f23254C.mo26580g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E2 */
    public int m26506E2() {
        return this.f23254C.mo26581h();
    }

    /* JADX INFO: renamed from: F2 */
    private int m26507F2() {
        if (m21174S()) {
            return 0;
        }
        return m26565z2() == 1 ? m21193i0() : m21196k0();
    }

    /* JADX INFO: renamed from: G2 */
    private int m26508G2(int i8, C5417e c5417e) {
        return m26555J2() ? (int) (((m26548r2() - c5417e.m26615i().f23307a) - (i8 * c5417e.m26613g())) - (c5417e.m26613g() / 2.0f)) : (int) (((i8 * c5417e.m26613g()) - c5417e.m26608b().f23307a) + (c5417e.m26613g() / 2.0f));
    }

    /* JADX INFO: renamed from: H2 */
    private int m26509H2(int i8, C5417e c5417e) {
        int i9 = Integer.MAX_VALUE;
        for (C5417e.c cVar : c5417e.m26612f()) {
            float fM26613g = (i8 * c5417e.m26613g()) + (c5417e.m26613g() / 2.0f);
            int iM26548r2 = (m26555J2() ? (int) ((m26548r2() - cVar.f23307a) - fM26613g) : (int) (fM26613g - cVar.f23307a)) - this.f23259s;
            if (Math.abs(i9) > Math.abs(iM26548r2)) {
                i9 = iM26548r2;
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: I2 */
    private static C5412d m26510I2(List list, float f9, boolean z8) {
        float f10 = Float.MAX_VALUE;
        int i8 = -1;
        int i9 = -1;
        int i10 = -1;
        int i11 = -1;
        float f11 = -3.4028235E38f;
        float f12 = Float.MAX_VALUE;
        float f13 = Float.MAX_VALUE;
        for (int i12 = 0; i12 < list.size(); i12++) {
            C5417e.c cVar = (C5417e.c) list.get(i12);
            float f14 = z8 ? cVar.f23308b : cVar.f23307a;
            float fAbs = Math.abs(f14 - f9);
            if (f14 <= f9 && fAbs <= f10) {
                i8 = i12;
                f10 = fAbs;
            }
            if (f14 > f9 && fAbs <= f12) {
                i10 = i12;
                f12 = fAbs;
            }
            if (f14 <= f13) {
                i9 = i12;
                f13 = f14;
            }
            if (f14 > f11) {
                i11 = i12;
                f11 = f14;
            }
        }
        if (i8 == -1) {
            i8 = i9;
        }
        if (i10 == -1) {
            i10 = i11;
        }
        return new C5412d((C5417e.c) list.get(i8), (C5417e.c) list.get(i10));
    }

    /* JADX INFO: renamed from: K2 */
    private boolean m26511K2(float f9, C5412d c5412d) {
        float fM26535d2 = m26535d2(f9, m26554x2(f9, c5412d) / 2.0f);
        if (m26555J2()) {
            return fM26535d2 < 0.0f;
        }
        return fM26535d2 > ((float) m26548r2());
    }

    /* JADX INFO: renamed from: L2 */
    private boolean m26512L2(float f9, C5412d c5412d) {
        float fM26534c2 = m26534c2(f9, m26554x2(f9, c5412d) / 2.0f);
        if (m26555J2()) {
            return fM26534c2 > ((float) m26548r2());
        }
        return fM26534c2 < 0.0f;
    }

    /* JADX INFO: renamed from: M2 */
    private void m26513M2() {
        if (this.f23262v && Log.isLoggable("CarouselLayoutManager", 3)) {
            Log.d("CarouselLayoutManager", "internal representation of views on the screen");
            for (int i8 = 0; i8 < m21172P(); i8++) {
                View viewM21170O = m21170O(i8);
                Log.d("CarouselLayoutManager", "item position " + m21200m0(viewM21170O) + ", center:" + m26549s2(viewM21170O) + ", child index:" + i8);
            }
            Log.d("CarouselLayoutManager", "==============");
        }
    }

    /* JADX INFO: renamed from: N2 */
    private C5410b m26514N2(RecyclerView.C4098w c4098w, float f9, int i8) {
        View viewM21288o = c4098w.m21288o(i8);
        mo21157H0(viewM21288o, 0, 0);
        float fM26534c2 = m26534c2(f9, this.f23266z.m26613g() / 2.0f);
        C5412d c5412dM26510I2 = m26510I2(this.f23266z.m26614h(), fM26534c2, false);
        return new C5410b(viewM21288o, fM26534c2, m26539h2(fM26534c2, c5412dM26510I2), c5412dM26510I2);
    }

    /* JADX INFO: renamed from: O2 */
    private float m26515O2(View view, float f9, float f10, Rect rect) {
        float fM26534c2 = m26534c2(f9, f10);
        C5412d c5412dM26510I2 = m26510I2(this.f23266z.m26614h(), fM26534c2, false);
        float fM26539h2 = m26539h2(fM26534c2, c5412dM26510I2);
        super.mo18159V(view, rect);
        m26527Y2(view, fM26534c2, c5412dM26510I2);
        this.f23254C.mo26583j(view, rect, f10, fM26539h2);
        return fM26539h2;
    }

    /* JADX INFO: renamed from: P2 */
    private void m26516P2(RecyclerView.C4098w c4098w) {
        View viewM21288o = c4098w.m21288o(0);
        mo21157H0(viewM21288o, 0, 0);
        C5417e c5417eMo26592g = this.f23264x.mo26592g(this, viewM21288o);
        if (m26555J2()) {
            c5417eMo26592g = C5417e.m26606p(c5417eMo26592g, m26548r2());
        }
        this.f23265y = C5418f.m26637f(this, c5417eMo26592g, m26550t2(), m26553w2(), m26507F2(), this.f23264x.m26590e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q2 */
    public void m26517Q2() {
        this.f23265y = null;
        m21144A1();
    }

    /* JADX INFO: renamed from: R2 */
    private void m26518R2(RecyclerView.C4098w c4098w) {
        while (m21172P() > 0) {
            View viewM21170O = m21170O(0);
            float fM26549s2 = m26549s2(viewM21170O);
            if (!m26512L2(fM26549s2, m26510I2(this.f23266z.m26614h(), fM26549s2, true))) {
                break;
            } else {
                m21212t1(viewM21170O, c4098w);
            }
        }
        while (m21172P() - 1 >= 0) {
            View viewM21170O2 = m21170O(m21172P() - 1);
            float fM26549s3 = m26549s2(viewM21170O2);
            if (!m26511K2(fM26549s3, m26510I2(this.f23266z.m26614h(), fM26549s3, true))) {
                return;
            } else {
                m21212t1(viewM21170O2, c4098w);
            }
        }
    }

    /* JADX INFO: renamed from: S2 */
    private int m26519S2(int i8, RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        if (m21172P() == 0 || i8 == 0) {
            return 0;
        }
        if (this.f23265y == null) {
            m26516P2(c4098w);
        }
        if (m21184e() <= m26551u2(this.f23265y).m26620n()) {
            return 0;
        }
        int iM26542l2 = m26542l2(i8, this.f23259s, this.f23260t, this.f23261u);
        this.f23259s += iM26542l2;
        m26529Z2(this.f23265y);
        float fM26613g = this.f23266z.m26613g() / 2.0f;
        float fM26540i2 = m26540i2(m21200m0(m21170O(0)));
        Rect rect = new Rect();
        float f9 = m26555J2() ? this.f23266z.m26615i().f23308b : this.f23266z.m26608b().f23308b;
        float f10 = Float.MAX_VALUE;
        for (int i9 = 0; i9 < m21172P(); i9++) {
            View viewM21170O = m21170O(i9);
            float fAbs = Math.abs(f9 - m26515O2(viewM21170O, fM26540i2, fM26613g, rect));
            if (viewM21170O != null && fAbs < f10) {
                this.f23257F = m21200m0(viewM21170O);
                f10 = fAbs;
            }
            fM26540i2 = m26534c2(fM26540i2, this.f23266z.m26613g());
        }
        m26545o2(c4098w, c4071b);
        return iM26542l2;
    }

    /* JADX INFO: renamed from: T2 */
    private void m26520T2(RecyclerView recyclerView, int i8) {
        if (mo26562f()) {
            recyclerView.scrollBy(i8, 0);
        } else {
            recyclerView.scrollBy(0, i8);
        }
    }

    /* JADX INFO: renamed from: V1 */
    public static /* synthetic */ void m26522V1(final CarouselLayoutManager carouselLayoutManager, View view, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        carouselLayoutManager.getClass();
        if (i10 - i8 == i14 - i12 && i11 - i9 == i15 - i13) {
            return;
        }
        view.post(new Runnable() { // from class: v4.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f32621n.m26517Q2();
            }
        });
    }

    /* JADX INFO: renamed from: V2 */
    private void m26523V2(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6960j.f30323I);
            m26556U2(typedArrayObtainStyledAttributes.getInt(AbstractC6960j.f30330J, 0));
            m26558X2(typedArrayObtainStyledAttributes.getInt(AbstractC2106c.f9058b, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: Z2 */
    private void m26529Z2(C5418f c5418f) {
        int i8 = this.f23261u;
        int i9 = this.f23260t;
        if (i8 <= i9) {
            this.f23266z = m26551u2(c5418f);
        } else {
            this.f23266z = c5418f.m26653j(this.f23259s, i9, i8);
        }
        this.f23263w.m26566j(this.f23266z.m26614h());
    }

    /* JADX INFO: renamed from: a3 */
    private void m26531a3() {
        int iM21184e = m21184e();
        int i8 = this.f23256E;
        if (iM21184e == i8 || this.f23265y == null) {
            return;
        }
        if (this.f23264x.mo26593h(this, i8)) {
            m26517Q2();
        }
        this.f23256E = iM21184e;
    }

    /* JADX INFO: renamed from: b2 */
    private void m26532b2(View view, int i8, C5410b c5410b) {
        float fM26613g = this.f23266z.m26613g() / 2.0f;
        m21194j(view, i8);
        mo21157H0(view, 0, 0);
        float f9 = c5410b.f23270c;
        this.f23254C.mo26582i(view, (int) (f9 - fM26613g), (int) (f9 + fM26613g));
        m26527Y2(view, c5410b.f23269b, c5410b.f23271d);
    }

    /* JADX INFO: renamed from: b3 */
    private void m26533b3() {
        if (!this.f23262v || m21172P() < 1) {
            return;
        }
        int i8 = 0;
        while (i8 < m21172P() - 1) {
            int iM21200m0 = m21200m0(m21170O(i8));
            int i9 = i8 + 1;
            int iM21200m1 = m21200m0(m21170O(i9));
            if (iM21200m0 > iM21200m1) {
                m26513M2();
                throw new IllegalStateException("Detected invalid child order. Child at index [" + i8 + "] had adapter position [" + iM21200m0 + "] and child at index [" + i9 + "] had adapter position [" + iM21200m1 + "].");
            }
            i8 = i9;
        }
    }

    /* JADX INFO: renamed from: c2 */
    private float m26534c2(float f9, float f10) {
        return m26555J2() ? f9 - f10 : f9 + f10;
    }

    /* JADX INFO: renamed from: d2 */
    private float m26535d2(float f9, float f10) {
        return m26555J2() ? f9 + f10 : f9 - f10;
    }

    /* JADX INFO: renamed from: e2 */
    private void m26536e2(RecyclerView.C4098w c4098w, int i8, int i9) {
        if (i8 < 0 || i8 >= m21184e()) {
            return;
        }
        C5410b c5410bM26514N2 = m26514N2(c4098w, m26540i2(i8), i8);
        m26532b2(c5410bM26514N2.f23268a, i9, c5410bM26514N2);
    }

    /* JADX INFO: renamed from: f2 */
    private void m26537f2(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, int i8) {
        float fM26540i2 = m26540i2(i8);
        while (i8 < c4071b.m20993c()) {
            float fM26534c2 = m26534c2(fM26540i2, this.f23266z.m26613g() / 2.0f);
            C5412d c5412dM26510I2 = m26510I2(this.f23266z.m26614h(), fM26534c2, false);
            float fM26539h2 = m26539h2(fM26534c2, c5412dM26510I2);
            if (m26511K2(fM26539h2, c5412dM26510I2)) {
                return;
            }
            fM26540i2 = m26534c2(fM26540i2, this.f23266z.m26613g());
            if (!m26512L2(fM26539h2, c5412dM26510I2)) {
                View viewM21288o = c4098w.m21288o(i8);
                m26532b2(viewM21288o, -1, new C5410b(viewM21288o, fM26534c2, fM26539h2, c5412dM26510I2));
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: g2 */
    private void m26538g2(RecyclerView.C4098w c4098w, int i8) {
        float fM26540i2 = m26540i2(i8);
        while (i8 >= 0) {
            float fM26534c2 = m26534c2(fM26540i2, this.f23266z.m26613g() / 2.0f);
            C5412d c5412dM26510I2 = m26510I2(this.f23266z.m26614h(), fM26534c2, false);
            float fM26539h2 = m26539h2(fM26534c2, c5412dM26510I2);
            if (m26512L2(fM26539h2, c5412dM26510I2)) {
                return;
            }
            fM26540i2 = m26535d2(fM26540i2, this.f23266z.m26613g());
            if (!m26511K2(fM26539h2, c5412dM26510I2)) {
                View viewM21288o = c4098w.m21288o(i8);
                m26532b2(viewM21288o, 0, new C5410b(viewM21288o, fM26534c2, fM26539h2, c5412dM26510I2));
            }
            i8--;
        }
    }

    /* JADX INFO: renamed from: h2 */
    private float m26539h2(float f9, C5412d c5412d) {
        C5417e.c cVar = c5412d.f23274a;
        float f10 = cVar.f23308b;
        C5417e.c cVar2 = c5412d.f23275b;
        float fM33630b = AbstractC7133a.m33630b(f10, cVar2.f23308b, cVar.f23307a, cVar2.f23307a, f9);
        if (c5412d.f23275b != this.f23266z.m26610d() && c5412d.f23274a != this.f23266z.m26617k()) {
            return fM33630b;
        }
        C5417e.c cVar3 = c5412d.f23275b;
        return fM33630b + ((f9 - cVar3.f23307a) * (1.0f - cVar3.f23309c));
    }

    /* JADX INFO: renamed from: i2 */
    private float m26540i2(int i8) {
        return m26534c2(m26505D2() - this.f23259s, this.f23266z.m26613g() * i8);
    }

    /* JADX INFO: renamed from: j2 */
    private int m26541j2(RecyclerView.C4071B c4071b, C5418f c5418f) {
        boolean zM26555J2 = m26555J2();
        C5417e c5417eM26655l = zM26555J2 ? c5418f.m26655l() : c5418f.m26651h();
        C5417e.c cVarM26608b = zM26555J2 ? c5417eM26655l.m26608b() : c5417eM26655l.m26615i();
        int iM20993c = (int) (((((c4071b.m20993c() - 1) * c5417eM26655l.m26613g()) * (zM26555J2 ? -1.0f : 1.0f)) - (cVarM26608b.f23307a - m26505D2())) + (((zM26555J2 ? -1 : 1) * cVarM26608b.f23310d) / 2.0f));
        return zM26555J2 ? Math.min(0, iM20993c) : Math.max(0, iM20993c);
    }

    /* JADX INFO: renamed from: l2 */
    private static int m26542l2(int i8, int i9, int i10, int i11) {
        int i12 = i9 + i8;
        if (i12 < i10) {
            return i10 - i9;
        }
        return i12 > i11 ? i11 - i9 : i8;
    }

    /* JADX INFO: renamed from: m2 */
    private int m26543m2(C5418f c5418f) {
        boolean zM26555J2 = m26555J2();
        C5417e c5417eM26651h = zM26555J2 ? c5418f.m26651h() : c5418f.m26655l();
        return (int) (m26505D2() - m26535d2((zM26555J2 ? c5417eM26651h.m26615i() : c5417eM26651h.m26608b()).f23307a, c5417eM26651h.m26613g() / 2.0f));
    }

    /* JADX INFO: renamed from: n2 */
    private int m26544n2(int i8) {
        int iM26565z2 = m26565z2();
        if (i8 == 1) {
            return -1;
        }
        if (i8 == 2) {
            return 1;
        }
        if (i8 == 17) {
            if (iM26565z2 == 0) {
                return m26555J2() ? 1 : -1;
            }
            return Integer.MIN_VALUE;
        }
        if (i8 == 33) {
            return iM26565z2 == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i8 == 66) {
            if (iM26565z2 == 0) {
                return m26555J2() ? -1 : 1;
            }
            return Integer.MIN_VALUE;
        }
        if (i8 == 130) {
            return iM26565z2 == 1 ? 1 : Integer.MIN_VALUE;
        }
        Log.d("CarouselLayoutManager", "Unknown focus request:" + i8);
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: o2 */
    private void m26545o2(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        m26518R2(c4098w);
        if (m21172P() == 0) {
            m26538g2(c4098w, this.f23252A - 1);
            m26537f2(c4098w, c4071b, this.f23252A);
        } else {
            int iM21200m0 = m21200m0(m21170O(0));
            int iM21200m1 = m21200m0(m21170O(m21172P() - 1));
            m26538g2(c4098w, iM21200m0 - 1);
            m26537f2(c4098w, c4071b, iM21200m1 + 1);
        }
        m26533b3();
    }

    /* JADX INFO: renamed from: p2 */
    private View m26546p2() {
        return m21170O(m26555J2() ? 0 : m21172P() - 1);
    }

    /* JADX INFO: renamed from: q2 */
    private View m26547q2() {
        return m21170O(m26555J2() ? m21172P() - 1 : 0);
    }

    /* JADX INFO: renamed from: r2 */
    private int m26548r2() {
        return mo26562f() ? mo26559a() : mo26560b();
    }

    /* JADX INFO: renamed from: s2 */
    private float m26549s2(View view) {
        Rect rect = new Rect();
        super.mo18159V(view, rect);
        return mo26562f() ? rect.centerX() : rect.centerY();
    }

    /* JADX INFO: renamed from: t2 */
    private int m26550t2() {
        int i8;
        int i9;
        if (m21172P() <= 0) {
            return 0;
        }
        RecyclerView.C4093r c4093r = (RecyclerView.C4093r) m21170O(0).getLayoutParams();
        if (this.f23254C.f23284a == 0) {
            i8 = ((ViewGroup.MarginLayoutParams) c4093r).leftMargin;
            i9 = ((ViewGroup.MarginLayoutParams) c4093r).rightMargin;
        } else {
            i8 = ((ViewGroup.MarginLayoutParams) c4093r).topMargin;
            i9 = ((ViewGroup.MarginLayoutParams) c4093r).bottomMargin;
        }
        return i8 + i9;
    }

    /* JADX INFO: renamed from: u2 */
    private C5417e m26551u2(C5418f c5418f) {
        return m26555J2() ? c5418f.m26651h() : c5418f.m26655l();
    }

    /* JADX INFO: renamed from: v2 */
    private C5417e m26552v2(int i8) {
        C5417e c5417e;
        Map map = this.f23253B;
        return (map == null || (c5417e = (C5417e) map.get(Integer.valueOf(AbstractC1182a.m5229b(i8, 0, Math.max(0, m21184e() + (-1)))))) == null) ? this.f23265y.m26650g() : c5417e;
    }

    /* JADX INFO: renamed from: w2 */
    private int m26553w2() {
        if (m21174S()) {
            return 0;
        }
        return m26565z2() == 1 ? m21197l0() : m21195j0();
    }

    /* JADX INFO: renamed from: x2 */
    private float m26554x2(float f9, C5412d c5412d) {
        C5417e.c cVar = c5412d.f23274a;
        float f10 = cVar.f23310d;
        C5417e.c cVar2 = c5412d.f23275b;
        return AbstractC7133a.m33630b(f10, cVar2.f23310d, cVar.f23308b, cVar2.f23308b, f9);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: A */
    public int mo20730A(RecyclerView.C4071B c4071b) {
        return this.f23261u - this.f23260t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: D1 */
    public int mo18123D1(int i8, RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        if (mo18220p()) {
            return m26519S2(i8, c4098w, c4071b);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: E1 */
    public void mo18126E1(int i8) {
        this.f23257F = i8;
        if (this.f23265y == null) {
            return;
        }
        this.f23259s = m26508G2(i8, m26552v2(i8));
        this.f23252A = AbstractC1182a.m5229b(i8, 0, Math.max(0, m21184e() - 1));
        m26529Z2(this.f23265y);
        m21144A1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: F1 */
    public int mo18127F1(int i8, RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        if (mo18225q()) {
            return m26519S2(i8, c4098w, c4071b);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: H0 */
    public void mo21157H0(View view, int i8, int i9) {
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: J */
    public RecyclerView.C4093r mo18132J() {
        return new RecyclerView.C4093r(-2, -2);
    }

    /* JADX INFO: renamed from: J2 */
    boolean m26555J2() {
        return mo26562f() && m21185e0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: N0 */
    public void mo21168N0(RecyclerView recyclerView) {
        super.mo21168N0(recyclerView);
        this.f23264x.m26591f(recyclerView.getContext());
        m26517Q2();
        recyclerView.addOnLayoutChangeListener(this.f23255D);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: P0 */
    public void mo20791P0(RecyclerView recyclerView, RecyclerView.C4098w c4098w) {
        super.mo20791P0(recyclerView, c4098w);
        recyclerView.removeOnLayoutChangeListener(this.f23255D);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: Q0 */
    public View mo20733Q0(View view, int i8, RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        int iM26544n2;
        if (m21172P() == 0 || (iM26544n2 = m26544n2(i8)) == Integer.MIN_VALUE) {
            return null;
        }
        if (iM26544n2 == -1) {
            if (m21200m0(view) == 0) {
                return null;
            }
            m26536e2(c4098w, m21200m0(m21170O(0)) - 1, 0);
            return m26547q2();
        }
        if (m21200m0(view) == m21184e() - 1) {
            return null;
        }
        m26536e2(c4098w, m21200m0(m21170O(m21172P() - 1)) + 1, -1);
        return m26546p2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: Q1 */
    public void mo18146Q1(RecyclerView recyclerView, RecyclerView.C4071B c4071b, int i8) {
        C5409a c5409a = new C5409a(recyclerView.getContext());
        c5409a.m20983p(i8);
        mo18148R1(c5409a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: R0 */
    public void mo20792R0(AccessibilityEvent accessibilityEvent) {
        super.mo20792R0(accessibilityEvent);
        if (m21172P() > 0) {
            accessibilityEvent.setFromIndex(m21200m0(m21170O(0)));
            accessibilityEvent.setToIndex(m21200m0(m21170O(m21172P() - 1)));
        }
    }

    /* JADX INFO: renamed from: U2 */
    public void m26556U2(int i8) {
        this.f23258G = i8;
        m26517Q2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: V */
    public void mo18159V(View view, Rect rect) {
        super.mo18159V(view, rect);
        float fCenterY = rect.centerY();
        if (mo26562f()) {
            fCenterY = rect.centerX();
        }
        float fM26554x2 = m26554x2(fCenterY, m26510I2(this.f23266z.m26614h(), fCenterY, true));
        float fWidth = mo26562f() ? (rect.width() - fM26554x2) / 2.0f : 0.0f;
        float fHeight = mo26562f() ? 0.0f : (rect.height() - fM26554x2) / 2.0f;
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    /* JADX INFO: renamed from: W2 */
    public void m26557W2(AbstractC5415c abstractC5415c) {
        this.f23264x = abstractC5415c;
        m26517Q2();
    }

    /* JADX INFO: renamed from: X2 */
    public void m26558X2(int i8) {
        if (i8 != 0 && i8 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i8);
        }
        mo20805l(null);
        AbstractC5414b abstractC5414b = this.f23254C;
        if (abstractC5414b == null || i8 != abstractC5414b.f23284a) {
            this.f23254C = AbstractC5414b.m26575b(this, i8);
            m26517Q2();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: Y0 */
    public void mo18170Y0(RecyclerView recyclerView, int i8, int i9) {
        super.mo18170Y0(recyclerView, i8, i9);
        m26531a3();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: Z0 */
    public void mo18174Z0(RecyclerView recyclerView) {
        super.mo18174Z0(recyclerView);
        m26531a3();
    }

    @Override // p440v4.InterfaceC7490a
    /* JADX INFO: renamed from: a */
    public int mo26559a() {
        return m21211t0();
    }

    @Override // p440v4.InterfaceC7490a
    /* JADX INFO: renamed from: b */
    public int mo26560b() {
        return m21182c0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: b1 */
    public void mo18182b1(RecyclerView recyclerView, int i8, int i9) {
        super.mo18182b1(recyclerView, i8, i9);
        m26531a3();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4070A.b
    /* JADX INFO: renamed from: c */
    public PointF mo20797c(int i8) {
        if (this.f23265y == null) {
            return null;
        }
        int iM26564y2 = m26564y2(i8, m26552v2(i8));
        return mo26562f() ? new PointF(iM26564y2, 0.0f) : new PointF(0.0f, iM26564y2);
    }

    @Override // p440v4.InterfaceC7490a
    /* JADX INFO: renamed from: d */
    public int mo26561d() {
        return this.f23258G;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: e1 */
    public void mo18190e1(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        if (c4071b.m20993c() <= 0 || m26548r2() <= 0.0f) {
            mo18229r1(c4098w);
            this.f23252A = 0;
            return;
        }
        boolean zM26555J2 = m26555J2();
        C5418f c5418f = this.f23265y;
        boolean z8 = c5418f == null;
        if (z8 || c5418f.m26650g().m26607a() != m26548r2()) {
            m26516P2(c4098w);
        }
        int iM26543m2 = m26543m2(this.f23265y);
        int iM26541j2 = m26541j2(c4071b, this.f23265y);
        this.f23260t = zM26555J2 ? iM26541j2 : iM26543m2;
        if (zM26555J2) {
            iM26541j2 = iM26543m2;
        }
        this.f23261u = iM26541j2;
        if (z8) {
            this.f23259s = iM26543m2;
            this.f23253B = this.f23265y.m26652i(m21184e(), this.f23260t, this.f23261u, m26555J2());
            int i8 = this.f23257F;
            if (i8 != -1) {
                this.f23259s = m26508G2(i8, m26552v2(i8));
            }
        }
        int i9 = this.f23259s;
        this.f23259s = i9 + m26542l2(0, i9, this.f23260t, this.f23261u);
        this.f23252A = AbstractC1182a.m5229b(this.f23252A, 0, c4071b.m20993c());
        m26529Z2(this.f23265y);
        m21145B(c4098w);
        m26545o2(c4098w, c4071b);
        this.f23256E = m21184e();
    }

    @Override // p440v4.InterfaceC7490a
    /* JADX INFO: renamed from: f */
    public boolean mo26562f() {
        return this.f23254C.f23284a == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: f1 */
    public void mo18194f1(RecyclerView.C4071B c4071b) {
        super.mo18194f1(c4071b);
        if (m21172P() == 0) {
            this.f23252A = 0;
        } else {
            this.f23252A = m21200m0(m21170O(0));
        }
        m26533b3();
    }

    /* JADX INFO: renamed from: k2 */
    int m26563k2(int i8) {
        return (int) (this.f23259s - m26508G2(i8, m26552v2(i8)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: p */
    public boolean mo18220p() {
        return mo26562f();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: q */
    public boolean mo18225q() {
        return !mo26562f();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: v */
    public int mo20809v(RecyclerView.C4071B c4071b) {
        if (m21172P() == 0 || this.f23265y == null || m21184e() <= 1) {
            return 0;
        }
        return (int) (m21211t0() * (this.f23265y.m26650g().m26613g() / mo20744x(c4071b)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: w */
    public int mo20742w(RecyclerView.C4071B c4071b) {
        return this.f23259s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: x */
    public int mo20744x(RecyclerView.C4071B c4071b) {
        return this.f23261u - this.f23260t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: y */
    public int mo20811y(RecyclerView.C4071B c4071b) {
        if (m21172P() == 0 || this.f23265y == null || m21184e() <= 1) {
            return 0;
        }
        return (int) (m21182c0() * (this.f23265y.m26650g().m26613g() / mo20730A(c4071b)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: y0 */
    public boolean mo20812y0() {
        return true;
    }

    /* JADX INFO: renamed from: y2 */
    int m26564y2(int i8, C5417e c5417e) {
        return m26508G2(i8, c5417e) - this.f23259s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: z */
    public int mo20746z(RecyclerView.C4071B c4071b) {
        return this.f23259s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: z1 */
    public boolean mo21221z1(RecyclerView recyclerView, View view, Rect rect, boolean z8, boolean z9) {
        int iM26509H2;
        if (this.f23265y == null || (iM26509H2 = m26509H2(m21200m0(view), m26552v2(m21200m0(view)))) == 0) {
            return false;
        }
        m26520T2(recyclerView, m26509H2(m21200m0(view), this.f23265y.m26653j(this.f23259s + m26542l2(iM26509H2, this.f23259s, this.f23260t, this.f23261u), this.f23260t, this.f23261u)));
        return true;
    }

    /* JADX INFO: renamed from: z2 */
    public int m26565z2() {
        return this.f23254C.f23284a;
    }

    public CarouselLayoutManager(AbstractC5415c abstractC5415c) {
        this(abstractC5415c, 0);
    }

    public CarouselLayoutManager(AbstractC5415c abstractC5415c, int i8) {
        this.f23262v = false;
        this.f23263w = new C5411c();
        this.f23252A = 0;
        this.f23255D = new View.OnLayoutChangeListener() { // from class: v4.b
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
                CarouselLayoutManager.m26522V1(this.f32620a, view, i9, i10, i11, i12, i13, i14, i15, i16);
            }
        };
        this.f23257F = -1;
        this.f23258G = 0;
        m26557W2(abstractC5415c);
        m26558X2(i8);
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i8, int i9) {
        this.f23262v = false;
        this.f23263w = new C5411c();
        this.f23252A = 0;
        this.f23255D = new View.OnLayoutChangeListener() { // from class: v4.b
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                CarouselLayoutManager.m26522V1(this.f32620a, view, i10, i11, i12, i13, i14, i15, i16, i17);
            }
        };
        this.f23257F = -1;
        this.f23258G = 0;
        m26557W2(new C5419g());
        m26523V2(context, attributeSet);
    }

    /* JADX INFO: renamed from: Y2 */
    private void m26527Y2(View view, float f9, C5412d c5412d) {
    }
}
