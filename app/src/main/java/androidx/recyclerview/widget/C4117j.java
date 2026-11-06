package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4117j extends RecyclerView.AbstractC4070A {

    /* JADX INFO: renamed from: k */
    protected PointF f19237k;

    /* JADX INFO: renamed from: l */
    private final DisplayMetrics f19238l;

    /* JADX INFO: renamed from: n */
    private float f19240n;

    /* JADX INFO: renamed from: i */
    protected final LinearInterpolator f19235i = new LinearInterpolator();

    /* JADX INFO: renamed from: j */
    protected final DecelerateInterpolator f19236j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: m */
    private boolean f19239m = false;

    /* JADX INFO: renamed from: o */
    protected int f19241o = 0;

    /* JADX INFO: renamed from: p */
    protected int f19242p = 0;

    public C4117j(Context context) {
        this.f19238l = context.getResources().getDisplayMetrics();
    }

    /* JADX INFO: renamed from: A */
    private float m21542A() {
        if (!this.f19239m) {
            this.f19240n = mo18261v(this.f19238l);
            this.f19239m = true;
        }
        return this.f19240n;
    }

    /* JADX INFO: renamed from: y */
    private int m21543y(int i8, int i9) {
        int i10 = i8 - i9;
        if (i8 * i10 <= 0) {
            return 0;
        }
        return i10;
    }

    /* JADX INFO: renamed from: B */
    protected int m21544B() {
        PointF pointF = this.f19237k;
        if (pointF == null) {
            return 0;
        }
        float f9 = pointF.y;
        if (f9 == 0.0f) {
            return 0;
        }
        return f9 > 0.0f ? 1 : -1;
    }

    /* JADX INFO: renamed from: C */
    protected void m21545C(RecyclerView.AbstractC4070A.a aVar) {
        PointF pointFMo18257a = mo18257a(m20975f());
        if (pointFMo18257a == null || (pointFMo18257a.x == 0.0f && pointFMo18257a.y == 0.0f)) {
            aVar.m20988b(m20975f());
            m20985r();
            return;
        }
        m20978i(pointFMo18257a);
        this.f19237k = pointFMo18257a;
        this.f19241o = (int) (pointFMo18257a.x * 10000.0f);
        this.f19242p = (int) (pointFMo18257a.y * 10000.0f);
        aVar.m20990d((int) (this.f19241o * 1.2f), (int) (this.f19242p * 1.2f), (int) (mo18262x(10000) * 1.2f), this.f19235i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4070A
    /* JADX INFO: renamed from: l */
    protected void mo20981l(int i8, int i9, RecyclerView.C4071B c4071b, RecyclerView.AbstractC4070A.a aVar) {
        if (m20972c() == 0) {
            m20985r();
            return;
        }
        this.f19241o = m21543y(this.f19241o, i8);
        int iM21543y = m21543y(this.f19242p, i9);
        this.f19242p = iM21543y;
        if (this.f19241o == 0 && iM21543y == 0) {
            m21545C(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4070A
    /* JADX INFO: renamed from: n */
    protected void mo18259n() {
        this.f19242p = 0;
        this.f19241o = 0;
        this.f19237k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4070A
    /* JADX INFO: renamed from: o */
    protected void mo18260o(View view, RecyclerView.C4071B c4071b, RecyclerView.AbstractC4070A.a aVar) {
        int iMo21547t = mo21547t(view, m21550z());
        int iMo21548u = mo21548u(view, m21544B());
        int iM21549w = m21549w((int) Math.sqrt((iMo21547t * iMo21547t) + (iMo21548u * iMo21548u)));
        if (iM21549w > 0) {
            aVar.m20990d(-iMo21547t, -iMo21548u, iM21549w, this.f19236j);
        }
    }

    /* JADX INFO: renamed from: s */
    public int m21546s(int i8, int i9, int i10, int i11, int i12) {
        if (i12 == -1) {
            return i10 - i8;
        }
        if (i12 != 0) {
            if (i12 == 1) {
                return i11 - i9;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i13 = i10 - i8;
        if (i13 > 0) {
            return i13;
        }
        int i14 = i11 - i9;
        if (i14 < 0) {
            return i14;
        }
        return 0;
    }

    /* JADX INFO: renamed from: t */
    public int mo21547t(View view, int i8) {
        RecyclerView.AbstractC4092q abstractC4092qM20974e = m20974e();
        if (abstractC4092qM20974e == null || !abstractC4092qM20974e.mo18220p()) {
            return 0;
        }
        RecyclerView.C4093r c4093r = (RecyclerView.C4093r) view.getLayoutParams();
        return m21546s(abstractC4092qM20974e.mo18162W(view) - ((ViewGroup.MarginLayoutParams) c4093r).leftMargin, abstractC4092qM20974e.mo18173Z(view) + ((ViewGroup.MarginLayoutParams) c4093r).rightMargin, abstractC4092qM20974e.m21195j0(), abstractC4092qM20974e.m21211t0() - abstractC4092qM20974e.m21196k0(), i8);
    }

    /* JADX INFO: renamed from: u */
    public int mo21548u(View view, int i8) {
        RecyclerView.AbstractC4092q abstractC4092qM20974e = m20974e();
        if (abstractC4092qM20974e == null || !abstractC4092qM20974e.mo18225q()) {
            return 0;
        }
        RecyclerView.C4093r c4093r = (RecyclerView.C4093r) view.getLayoutParams();
        return m21546s(abstractC4092qM20974e.mo18178a0(view) - ((ViewGroup.MarginLayoutParams) c4093r).topMargin, abstractC4092qM20974e.mo18155U(view) + ((ViewGroup.MarginLayoutParams) c4093r).bottomMargin, abstractC4092qM20974e.m21197l0(), abstractC4092qM20974e.m21182c0() - abstractC4092qM20974e.m21193i0(), i8);
    }

    /* JADX INFO: renamed from: v */
    protected float mo18261v(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* JADX INFO: renamed from: w */
    protected int m21549w(int i8) {
        return (int) Math.ceil(((double) mo18262x(i8)) / 0.3356d);
    }

    /* JADX INFO: renamed from: x */
    protected int mo18262x(int i8) {
        return (int) Math.ceil(Math.abs(i8) * m21542A());
    }

    /* JADX INFO: renamed from: z */
    protected int m21550z() {
        PointF pointF = this.f19237k;
        if (pointF == null) {
            return 0;
        }
        float f9 = pointF.x;
        if (f9 == 0.0f) {
            return 0;
        }
        return f9 > 0.0f ? 1 : -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4070A
    /* JADX INFO: renamed from: m */
    protected void mo20982m() {
    }
}
