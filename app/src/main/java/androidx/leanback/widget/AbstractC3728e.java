package androidx.leanback.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.AbstractC4124q;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: androidx.leanback.widget.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3728e extends RecyclerView {

    /* JADX INFO: renamed from: c1 */
    GridLayoutManager f16894c1;

    /* JADX INFO: renamed from: d1 */
    private boolean f16895d1;

    /* JADX INFO: renamed from: e1 */
    private boolean f16896e1;

    /* JADX INFO: renamed from: f1 */
    private RecyclerView.AbstractC4089n f16897f1;

    /* JADX INFO: renamed from: g1 */
    private e f16898g1;

    /* JADX INFO: renamed from: h1 */
    private c f16899h1;

    /* JADX INFO: renamed from: i1 */
    private f f16900i1;

    /* JADX INFO: renamed from: j1 */
    int f16901j1;

    /* JADX INFO: renamed from: k1 */
    private int f16902k1;

    /* JADX INFO: renamed from: androidx.leanback.widget.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements RecyclerView.InterfaceC4099x {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC4099x
        /* JADX INFO: renamed from: a */
        public void mo18584a(RecyclerView.AbstractC4075F abstractC4075F) {
            AbstractC3728e.this.f16894c1.m18236t3(abstractC4075F);
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractC3716W {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f16904a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC3666F0 f16905b;

        b(int i8, InterfaceC3666F0 interfaceC3666F0) {
            this.f16904a = i8;
            this.f16905b = interfaceC3666F0;
        }

        @Override // androidx.leanback.widget.AbstractC3716W
        /* JADX INFO: renamed from: b */
        public void mo18504b(RecyclerView recyclerView, RecyclerView.AbstractC4075F abstractC4075F, int i8, int i9) {
            if (i8 == this.f16904a) {
                AbstractC3728e.this.m18581W1(this);
                this.f16905b.mo18023a(abstractC4075F);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: a */
        boolean mo17870a(KeyEvent keyEvent);
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.e$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface d {
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.e$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface e {
        /* JADX INFO: renamed from: a */
        boolean mo17869a(MotionEvent motionEvent);
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.e$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface f {
        /* JADX INFO: renamed from: a */
        boolean mo18409a(KeyEvent keyEvent);
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.e$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface g {
    }

    AbstractC3728e(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f16895d1 = true;
        this.f16896e1 = true;
        this.f16901j1 = 4;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this);
        this.f16894c1 = gridLayoutManager;
        setLayoutManager(gridLayoutManager);
        setPreserveFocusAfterLayout(false);
        setDescendantFocusability(262144);
        setHasFixedSize(true);
        setChildrenDrawingOrderEnabled(true);
        setWillNotDraw(true);
        setOverScrollMode(2);
        ((AbstractC4124q) getItemAnimator()).m21609Q(false);
        super.m20948m(new a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    /* JADX INFO: renamed from: B1 */
    public void mo18572B1(int i8, int i9) {
        m20886D1(i8, i9, null, Integer.MIN_VALUE);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    /* JADX INFO: renamed from: C1 */
    public void mo18573C1(int i8, int i9, Interpolator interpolator) {
        m20886D1(i8, i9, interpolator, Integer.MIN_VALUE);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    /* JADX INFO: renamed from: F1 */
    public void mo18574F1(int i8) {
        if (this.f16894c1.m18212l3()) {
            this.f16894c1.m18219o4(i8, 0, 0);
        } else {
            super.mo18574F1(i8);
        }
    }

    /* JADX INFO: renamed from: Q1 */
    public void m18575Q1(AbstractC3716W abstractC3716W) {
        this.f16894c1.m18164W1(abstractC3716W);
    }

    /* JADX INFO: renamed from: R1 */
    public void m18576R1() {
        this.f16894c1.m18241u4();
    }

    /* JADX INFO: renamed from: S1 */
    public void m18577S1() {
        this.f16894c1.m18244v4();
    }

    /* JADX INFO: renamed from: T1 */
    public void m18578T1(View view, int[] iArr) {
        this.f16894c1.m18168X2(view, iArr);
    }

    /* JADX INFO: renamed from: U1 */
    void m18579U1(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3733g0.f16911a);
        this.f16894c1.m18147Q3(typedArrayObtainStyledAttributes.getBoolean(AbstractC3733g0.f16916f, false), typedArrayObtainStyledAttributes.getBoolean(AbstractC3733g0.f16915e, false));
        this.f16894c1.m18149R3(typedArrayObtainStyledAttributes.getBoolean(AbstractC3733g0.f16918h, true), typedArrayObtainStyledAttributes.getBoolean(AbstractC3733g0.f16917g, true));
        this.f16894c1.m18224p4(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC3733g0.f16914d, typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC3733g0.f16920j, 0)));
        this.f16894c1.m18166W3(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC3733g0.f16913c, typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC3733g0.f16919i, 0)));
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC3733g0.f16912b)) {
            setGravity(typedArrayObtainStyledAttributes.getInt(AbstractC3733g0.f16912b, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: V1 */
    final boolean m18580V1() {
        return isChildrenDrawingOrderEnabled();
    }

    /* JADX INFO: renamed from: W1 */
    public void m18581W1(AbstractC3716W abstractC3716W) {
        this.f16894c1.m18124D3(abstractC3716W);
    }

    /* JADX INFO: renamed from: X1 */
    public void m18582X1(int i8, InterfaceC3666F0 interfaceC3666F0) {
        if (interfaceC3666F0 != null) {
            RecyclerView.AbstractC4075F abstractC4075FM20933e0 = m20933e0(i8);
            if (abstractC4075FM20933e0 == null || m20966w0()) {
                m18575Q1(new b(i8, interfaceC3666F0));
            } else {
                interfaceC3666F0.mo18023a(abstractC4075FM20933e0);
            }
        }
        setSelectedPosition(i8);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected boolean dispatchGenericFocusedEvent(MotionEvent motionEvent) {
        return super.dispatchGenericFocusedEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        c cVar = this.f16899h1;
        if ((cVar != null && cVar.mo17870a(keyEvent)) || super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        f fVar = this.f16900i1;
        return fVar != null && fVar.mo18409a(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e eVar = this.f16898g1;
        if (eVar == null || !eVar.mo17869a(motionEvent)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public View focusSearch(int i8) {
        if (isFocused()) {
            GridLayoutManager gridLayoutManager = this.f16894c1;
            View viewMo20788I = gridLayoutManager.mo20788I(gridLayoutManager.m18130I2());
            if (viewMo20788I != null) {
                return focusSearch(viewMo20788I, i8);
            }
        }
        return super.focusSearch(i8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public int getChildDrawingOrder(int i8, int i9) {
        return this.f16894c1.m18222p2(this, i8, i9);
    }

    public int getExtraLayoutSpace() {
        return this.f16894c1.m18232s2();
    }

    public int getFocusScrollStrategy() {
        return this.f16894c1.m18239u2();
    }

    @Deprecated
    public int getHorizontalMargin() {
        return this.f16894c1.m18242v2();
    }

    public int getHorizontalSpacing() {
        return this.f16894c1.m18242v2();
    }

    public int getInitialPrefetchItemCount() {
        return this.f16901j1;
    }

    public int getItemAlignmentOffset() {
        return this.f16894c1.m18245w2();
    }

    public float getItemAlignmentOffsetPercent() {
        return this.f16894c1.m18247x2();
    }

    public int getItemAlignmentViewId() {
        return this.f16894c1.m18249y2();
    }

    public f getOnUnhandledKeyListener() {
        return this.f16900i1;
    }

    public final int getSaveChildrenLimitNumber() {
        return this.f16894c1.f16517j0.m18061c();
    }

    public final int getSaveChildrenPolicy() {
        return this.f16894c1.f16517j0.m18062d();
    }

    public int getSelectedPosition() {
        return this.f16894c1.m18130I2();
    }

    public int getSelectedSubPosition() {
        return this.f16894c1.m18140M2();
    }

    public g getSmoothScrollByBehavior() {
        return null;
    }

    public final int getSmoothScrollMaxPendingMoves() {
        return this.f16894c1.f16522t;
    }

    public final float getSmoothScrollSpeedFactor() {
        return this.f16894c1.f16521s;
    }

    @Deprecated
    public int getVerticalMargin() {
        return this.f16894c1.m18143O2();
    }

    public int getVerticalSpacing() {
        return this.f16894c1.m18143O2();
    }

    public int getWindowAlignment() {
        return this.f16894c1.m18171Y2();
    }

    public int getWindowAlignmentOffset() {
        return this.f16894c1.m18176Z2();
    }

    public float getWindowAlignmentOffsetPercent() {
        return this.f16894c1.m18180a3();
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.f16896e1;
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z8, int i8, Rect rect) {
        super.onFocusChanged(z8, i8, rect);
        this.f16894c1.m18240u3(z8, i8, rect);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i8, Rect rect) {
        if ((this.f16902k1 & 1) == 1) {
            return false;
        }
        return this.f16894c1.m18184b3(this, i8, rect);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i8) {
        GridLayoutManager gridLayoutManager = this.f16894c1;
        if (gridLayoutManager != null) {
            gridLayoutManager.m18243v3(i8);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        boolean z8 = view.hasFocus() && isFocusable();
        if (z8) {
            this.f16902k1 = 1 | this.f16902k1;
            requestFocus();
        }
        super.removeView(view);
        if (z8) {
            this.f16902k1 ^= -2;
        }
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i8) {
        boolean zHasFocus = getChildAt(i8).hasFocus();
        if (zHasFocus) {
            this.f16902k1 |= 1;
            requestFocus();
        }
        super.removeViewAt(i8);
        if (zHasFocus) {
            this.f16902k1 ^= -2;
        }
    }

    public void setAnimateChildLayout(boolean z8) {
        if (this.f16895d1 != z8) {
            this.f16895d1 = z8;
            if (z8) {
                super.setItemAnimator(this.f16897f1);
            } else {
                this.f16897f1 = getItemAnimator();
                super.setItemAnimator(null);
            }
        }
    }

    public void setChildrenVisibility(int i8) {
        this.f16894c1.m18144O3(i8);
    }

    public void setExtraLayoutSpace(int i8) {
        this.f16894c1.m18145P3(i8);
    }

    public void setFocusDrawingOrderEnabled(boolean z8) {
        super.setChildrenDrawingOrderEnabled(z8);
    }

    public void setFocusScrollStrategy(int i8) {
        if (i8 != 0 && i8 != 1 && i8 != 2) {
            throw new IllegalArgumentException("Invalid scrollStrategy");
        }
        this.f16894c1.m18150S3(i8);
        requestLayout();
    }

    public final void setFocusSearchDisabled(boolean z8) {
        setDescendantFocusability(z8 ? 393216 : 262144);
        this.f16894c1.m18154T3(z8);
    }

    public void setGravity(int i8) {
        this.f16894c1.m18158U3(i8);
        requestLayout();
    }

    public void setHasOverlappingRendering(boolean z8) {
        this.f16896e1 = z8;
    }

    @Deprecated
    public void setHorizontalMargin(int i8) {
        setHorizontalSpacing(i8);
    }

    public void setHorizontalSpacing(int i8) {
        this.f16894c1.m18166W3(i8);
        requestLayout();
    }

    public void setInitialPrefetchItemCount(int i8) {
        this.f16901j1 = i8;
    }

    public void setItemAlignmentOffset(int i8) {
        this.f16894c1.m18169X3(i8);
        requestLayout();
    }

    public void setItemAlignmentOffsetPercent(float f9) {
        this.f16894c1.m18172Y3(f9);
        requestLayout();
    }

    public void setItemAlignmentOffsetWithPadding(boolean z8) {
        this.f16894c1.m18177Z3(z8);
        requestLayout();
    }

    public void setItemAlignmentViewId(int i8) {
        this.f16894c1.m18181a4(i8);
    }

    @Deprecated
    public void setItemMargin(int i8) {
        setItemSpacing(i8);
    }

    public void setItemSpacing(int i8) {
        this.f16894c1.m18185b4(i8);
        requestLayout();
    }

    public void setLayoutEnabled(boolean z8) {
        this.f16894c1.m18188c4(z8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.AbstractC4092q abstractC4092q) {
        if (abstractC4092q != null) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) abstractC4092q;
            this.f16894c1 = gridLayoutManager;
            gridLayoutManager.m18161V3(this);
            super.setLayoutManager(abstractC4092q);
            return;
        }
        super.setLayoutManager(null);
        GridLayoutManager gridLayoutManager2 = this.f16894c1;
        if (gridLayoutManager2 != null) {
            gridLayoutManager2.m18161V3(null);
        }
        this.f16894c1 = null;
    }

    public void setOnChildLaidOutListener(InterfaceC3714U interfaceC3714U) {
        this.f16894c1.m18193e4(interfaceC3714U);
    }

    @SuppressLint({"ReferencesDeprecated"})
    public void setOnChildSelectedListener(InterfaceC3715V interfaceC3715V) {
        this.f16894c1.m18196f4(interfaceC3715V);
    }

    public void setOnChildViewHolderSelectedListener(AbstractC3716W abstractC3716W) {
        this.f16894c1.m18200g4(abstractC3716W);
    }

    public void setOnKeyInterceptListener(c cVar) {
        this.f16899h1 = cVar;
    }

    public void setOnTouchInterceptListener(e eVar) {
        this.f16898g1 = eVar;
    }

    public void setOnUnhandledKeyListener(f fVar) {
        this.f16900i1 = fVar;
    }

    public void setPruneChild(boolean z8) {
        this.f16894c1.m18205i4(z8);
    }

    public final void setSaveChildrenLimitNumber(int i8) {
        this.f16894c1.f16517j0.m18069m(i8);
    }

    public final void setSaveChildrenPolicy(int i8) {
        this.f16894c1.f16517j0.m18070n(i8);
    }

    public void setScrollEnabled(boolean z8) {
        this.f16894c1.m18211k4(z8);
    }

    public void setSelectedPosition(int i8) {
        this.f16894c1.m18213l4(i8, 0);
    }

    public void setSelectedPositionSmooth(int i8) {
        this.f16894c1.m18216n4(i8);
    }

    public final void setSmoothScrollMaxPendingMoves(int i8) {
        this.f16894c1.f16522t = i8;
    }

    public final void setSmoothScrollSpeedFactor(float f9) {
        this.f16894c1.f16521s = f9;
    }

    @Deprecated
    public void setVerticalMargin(int i8) {
        setVerticalSpacing(i8);
    }

    public void setVerticalSpacing(int i8) {
        this.f16894c1.m18224p4(i8);
        requestLayout();
    }

    public void setWindowAlignment(int i8) {
        this.f16894c1.m18227q4(i8);
        requestLayout();
    }

    public void setWindowAlignmentOffset(int i8) {
        this.f16894c1.m18231r4(i8);
        requestLayout();
    }

    public void setWindowAlignmentOffsetPercent(float f9) {
        this.f16894c1.m18233s4(f9);
        requestLayout();
    }

    public void setWindowAlignmentPreferKeyLineOverHighEdge(boolean z8) {
        this.f16894c1.f16512e0.m18290a().m18316u(z8);
        requestLayout();
    }

    public void setWindowAlignmentPreferKeyLineOverLowEdge(boolean z8) {
        this.f16894c1.f16512e0.m18290a().m18317v(z8);
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    /* JADX INFO: renamed from: w1 */
    public void mo18583w1(int i8) {
        if (this.f16894c1.m18212l3()) {
            this.f16894c1.m18219o4(i8, 0, 0);
        } else {
            super.mo18583w1(i8);
        }
    }

    public void setOnMotionInterceptListener(d dVar) {
    }

    public final void setSmoothScrollByBehavior(g gVar) {
    }
}
