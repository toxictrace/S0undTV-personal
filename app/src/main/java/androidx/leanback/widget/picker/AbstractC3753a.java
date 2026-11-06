package androidx.leanback.widget.picker;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.support.v4.media.session.AbstractC3307b;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.leanback.widget.AbstractC3716W;
import androidx.leanback.widget.VerticalGridView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p135P.AbstractC1883a0;
import p354m0.AbstractC6593d;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6598i;
import p354m0.AbstractC6602m;

/* JADX INFO: renamed from: androidx.leanback.widget.picker.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3753a extends FrameLayout {

    /* JADX INFO: renamed from: A */
    private List f17004A;

    /* JADX INFO: renamed from: B */
    private int f17005B;

    /* JADX INFO: renamed from: C */
    private int f17006C;

    /* JADX INFO: renamed from: D */
    private final AbstractC3716W f17007D;

    /* JADX INFO: renamed from: n */
    private ViewGroup f17008n;

    /* JADX INFO: renamed from: o */
    final List f17009o;

    /* JADX INFO: renamed from: p */
    ArrayList f17010p;

    /* JADX INFO: renamed from: q */
    private float f17011q;

    /* JADX INFO: renamed from: r */
    private float f17012r;

    /* JADX INFO: renamed from: s */
    private float f17013s;

    /* JADX INFO: renamed from: t */
    private float f17014t;

    /* JADX INFO: renamed from: u */
    private int f17015u;

    /* JADX INFO: renamed from: v */
    private Interpolator f17016v;

    /* JADX INFO: renamed from: w */
    private ArrayList f17017w;

    /* JADX INFO: renamed from: x */
    private float f17018x;

    /* JADX INFO: renamed from: y */
    private float f17019y;

    /* JADX INFO: renamed from: z */
    private int f17020z;

    /* JADX INFO: renamed from: androidx.leanback.widget.picker.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC3716W {
        a() {
        }

        @Override // androidx.leanback.widget.AbstractC3716W
        /* JADX INFO: renamed from: a */
        public void mo17597a(RecyclerView recyclerView, RecyclerView.AbstractC4075F abstractC4075F, int i8, int i9) {
            int iIndexOf = AbstractC3753a.this.f17009o.indexOf((VerticalGridView) recyclerView);
            AbstractC3753a.this.m18695h(iIndexOf, true);
            if (abstractC4075F != null) {
                AbstractC3753a.this.mo18681c(iIndexOf, ((C3754b) AbstractC3753a.this.f17010p.get(iIndexOf)).m18703e() + i8);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.picker.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends RecyclerView.AbstractC4083h {

        /* JADX INFO: renamed from: d */
        private final int f17022d;

        /* JADX INFO: renamed from: e */
        private final int f17023e;

        /* JADX INFO: renamed from: f */
        private final int f17024f;

        /* JADX INFO: renamed from: g */
        private C3754b f17025g;

        b(int i8, int i9, int i10) {
            this.f17022d = i8;
            this.f17023e = i10;
            this.f17024f = i9;
            this.f17025g = (C3754b) AbstractC3753a.this.f17010p.get(i10);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public void mo5148C(c cVar, int i8) {
            C3754b c3754b;
            TextView textView = cVar.f17027H;
            if (textView != null && (c3754b = this.f17025g) != null) {
                textView.setText(c3754b.m18701c(c3754b.m18703e() + i8));
            }
            AbstractC3753a abstractC3753a = AbstractC3753a.this;
            abstractC3753a.m18694g(cVar.f18936n, ((VerticalGridView) abstractC3753a.f17009o.get(this.f17023e)).getSelectedPosition() == i8, this.f17023e, false);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public c mo5149E(ViewGroup viewGroup, int i8) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(this.f17022d, viewGroup, false);
            int i9 = this.f17024f;
            return new c(viewInflate, i9 != 0 ? (TextView) viewInflate.findViewById(i9) : (TextView) viewInflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public void mo6816H(c cVar) {
            cVar.f18936n.setFocusable(AbstractC3753a.this.isActivated());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
        /* JADX INFO: renamed from: m */
        public int mo5153m() {
            C3754b c3754b = this.f17025g;
            if (c3754b == null) {
                return 0;
            }
            return c3754b.m18699a();
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.picker.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c extends RecyclerView.AbstractC4075F {

        /* JADX INFO: renamed from: H */
        final TextView f17027H;

        c(View view, TextView textView) {
            super(view);
            this.f17027H = textView;
        }
    }

    public AbstractC3753a(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f17009o = new ArrayList();
        this.f17018x = 3.0f;
        this.f17019y = 1.0f;
        this.f17020z = 0;
        this.f17004A = new ArrayList();
        this.f17007D = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6602m.f29227K, i8, 0);
        AbstractC1883a0.m8987b0(this, context, AbstractC6602m.f29227K, attributeSet, typedArrayObtainStyledAttributes, i8, 0);
        this.f17005B = typedArrayObtainStyledAttributes.getResourceId(AbstractC6602m.f29228L, AbstractC6598i.f29165A);
        this.f17006C = typedArrayObtainStyledAttributes.getResourceId(AbstractC6602m.f29229M, 0);
        typedArrayObtainStyledAttributes.recycle();
        setEnabled(true);
        setDescendantFocusability(262144);
        this.f17012r = 1.0f;
        this.f17011q = 1.0f;
        this.f17013s = 0.5f;
        this.f17014t = 0.0f;
        this.f17015u = 200;
        this.f17016v = new DecelerateInterpolator(2.5f);
        this.f17008n = (ViewGroup) ((ViewGroup) LayoutInflater.from(getContext()).inflate(AbstractC6598i.f29203y, (ViewGroup) this, true)).findViewById(AbstractC6596g.f29142s0);
    }

    /* JADX INFO: renamed from: b */
    private void m18686b(int i8) {
        int size;
        ArrayList arrayList = this.f17017w;
        if (arrayList == null || (size = arrayList.size() - 1) < 0) {
            return;
        }
        AbstractC3307b.m14783a(this.f17017w.get(size));
        throw null;
    }

    /* JADX INFO: renamed from: f */
    private void m18687f(View view, boolean z8, float f9, float f10, Interpolator interpolator) {
        view.animate().cancel();
        if (!z8) {
            view.setAlpha(f9);
            return;
        }
        if (f10 >= 0.0f) {
            view.setAlpha(f10);
        }
        view.animate().alpha(f9).setDuration(this.f17015u).setInterpolator(interpolator).start();
    }

    /* JADX INFO: renamed from: i */
    private void m18688i() {
        for (int i8 = 0; i8 < getColumnsCount(); i8++) {
            m18689j((VerticalGridView) this.f17009o.get(i8));
        }
    }

    /* JADX INFO: renamed from: j */
    private void m18689j(VerticalGridView verticalGridView) {
        ViewGroup.LayoutParams layoutParams = verticalGridView.getLayoutParams();
        float activatedVisibleItemCount = isActivated() ? getActivatedVisibleItemCount() : getVisibleItemCount();
        layoutParams.height = (int) ((getPickerItemHeightPixels() * activatedVisibleItemCount) + (verticalGridView.getVerticalSpacing() * (activatedVisibleItemCount - 1.0f)));
        verticalGridView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: k */
    private void m18690k() {
        boolean zIsActivated = isActivated();
        for (int i8 = 0; i8 < getColumnsCount(); i8++) {
            VerticalGridView verticalGridView = (VerticalGridView) this.f17009o.get(i8);
            for (int i9 = 0; i9 < verticalGridView.getChildCount(); i9++) {
                verticalGridView.getChildAt(i9).setFocusable(zIsActivated);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public C3754b m18691a(int i8) {
        ArrayList arrayList = this.f17010p;
        if (arrayList == null) {
            return null;
        }
        return (C3754b) arrayList.get(i8);
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo18681c(int i8, int i9);

    /* JADX INFO: renamed from: d */
    public void m18692d(int i8, C3754b c3754b) {
        this.f17010p.set(i8, c3754b);
        VerticalGridView verticalGridView = (VerticalGridView) this.f17009o.get(i8);
        b bVar = (b) verticalGridView.getAdapter();
        if (bVar != null) {
            bVar.m21083r();
        }
        verticalGridView.setSelectedPosition(c3754b.m18700b() - c3754b.m18703e());
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isActivated()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 23 && keyCode != 66) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 1) {
            performClick();
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public void m18693e(int i8, int i9, boolean z8) {
        C3754b c3754b = (C3754b) this.f17010p.get(i8);
        if (c3754b.m18700b() != i9) {
            c3754b.m18704f(i9);
            m18686b(i8);
            VerticalGridView verticalGridView = (VerticalGridView) this.f17009o.get(i8);
            if (verticalGridView != null) {
                int iM18703e = i9 - ((C3754b) this.f17010p.get(i8)).m18703e();
                if (z8) {
                    verticalGridView.setSelectedPositionSmooth(iM18703e);
                } else {
                    verticalGridView.setSelectedPosition(iM18703e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    void m18694g(View view, boolean z8, int i8, boolean z9) {
        boolean z10 = i8 == this.f17020z || !hasFocus();
        if (z8) {
            if (z10) {
                m18687f(view, z9, this.f17012r, -1.0f, this.f17016v);
                return;
            } else {
                m18687f(view, z9, this.f17011q, -1.0f, this.f17016v);
                return;
            }
        }
        if (z10) {
            m18687f(view, z9, this.f17013s, -1.0f, this.f17016v);
        } else {
            m18687f(view, z9, this.f17014t, -1.0f, this.f17016v);
        }
    }

    public float getActivatedVisibleItemCount() {
        return this.f17018x;
    }

    public int getColumnsCount() {
        ArrayList arrayList = this.f17010p;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    protected int getPickerItemHeightPixels() {
        return getContext().getResources().getDimensionPixelSize(AbstractC6593d.f29028X);
    }

    public final int getPickerItemLayoutId() {
        return this.f17005B;
    }

    public final int getPickerItemTextViewId() {
        return this.f17006C;
    }

    public int getSelectedColumn() {
        return this.f17020z;
    }

    @Deprecated
    public final CharSequence getSeparator() {
        return (CharSequence) this.f17004A.get(0);
    }

    public final List<CharSequence> getSeparators() {
        return this.f17004A;
    }

    public float getVisibleItemCount() {
        return 1.0f;
    }

    /* JADX INFO: renamed from: h */
    void m18695h(int i8, boolean z8) {
        VerticalGridView verticalGridView = (VerticalGridView) this.f17009o.get(i8);
        int selectedPosition = verticalGridView.getSelectedPosition();
        int i9 = 0;
        while (i9 < verticalGridView.getAdapter().mo5153m()) {
            View viewMo20788I = verticalGridView.getLayoutManager().mo20788I(i9);
            if (viewMo20788I != null) {
                m18694g(viewMo20788I, selectedPosition == i9, i8, z8);
            }
            i9++;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i8, Rect rect) {
        int selectedColumn = getSelectedColumn();
        if (selectedColumn < 0 || selectedColumn >= this.f17009o.size()) {
            return false;
        }
        return ((VerticalGridView) this.f17009o.get(selectedColumn)).requestFocus(i8, rect);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        for (int i8 = 0; i8 < this.f17009o.size(); i8++) {
            if (((VerticalGridView) this.f17009o.get(i8)).hasFocus()) {
                setSelectedColumn(i8);
            }
        }
    }

    @Override // android.view.View
    public void setActivated(boolean z8) {
        if (z8 == isActivated()) {
            super.setActivated(z8);
            return;
        }
        super.setActivated(z8);
        boolean zHasFocus = hasFocus();
        int selectedColumn = getSelectedColumn();
        setDescendantFocusability(131072);
        if (!z8 && zHasFocus && isFocusable()) {
            requestFocus();
        }
        for (int i8 = 0; i8 < getColumnsCount(); i8++) {
            ((VerticalGridView) this.f17009o.get(i8)).setFocusable(z8);
        }
        m18688i();
        m18690k();
        if (z8 && zHasFocus && selectedColumn >= 0) {
            ((VerticalGridView) this.f17009o.get(selectedColumn)).requestFocus();
        }
        setDescendantFocusability(262144);
    }

    public void setActivatedVisibleItemCount(float f9) {
        if (f9 <= 0.0f) {
            throw new IllegalArgumentException();
        }
        if (this.f17018x != f9) {
            this.f17018x = f9;
            if (isActivated()) {
                m18688i();
            }
        }
    }

    public void setColumns(List<C3754b> list) {
        if (this.f17004A.size() == 0) {
            throw new IllegalStateException("Separators size is: " + this.f17004A.size() + ". At least one separator must be provided");
        }
        if (this.f17004A.size() == 1) {
            CharSequence charSequence = (CharSequence) this.f17004A.get(0);
            this.f17004A.clear();
            this.f17004A.add("");
            for (int i8 = 0; i8 < list.size() - 1; i8++) {
                this.f17004A.add(charSequence);
            }
            this.f17004A.add("");
        } else if (this.f17004A.size() != list.size() + 1) {
            throw new IllegalStateException("Separators size: " + this.f17004A.size() + " mustequal the size of columns: " + list.size() + " + 1");
        }
        this.f17009o.clear();
        this.f17008n.removeAllViews();
        ArrayList arrayList = new ArrayList(list);
        this.f17010p = arrayList;
        if (this.f17020z > arrayList.size() - 1) {
            this.f17020z = this.f17010p.size() - 1;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int columnsCount = getColumnsCount();
        if (!TextUtils.isEmpty((CharSequence) this.f17004A.get(0))) {
            TextView textView = (TextView) layoutInflaterFrom.inflate(AbstractC6598i.f29166B, this.f17008n, false);
            textView.setText((CharSequence) this.f17004A.get(0));
            this.f17008n.addView(textView);
        }
        int i9 = 0;
        while (i9 < columnsCount) {
            VerticalGridView verticalGridView = (VerticalGridView) layoutInflaterFrom.inflate(AbstractC6598i.f29204z, this.f17008n, false);
            m18689j(verticalGridView);
            verticalGridView.setWindowAlignment(0);
            verticalGridView.setHasFixedSize(false);
            verticalGridView.setFocusable(isActivated());
            verticalGridView.setItemViewCacheSize(0);
            this.f17009o.add(verticalGridView);
            this.f17008n.addView(verticalGridView);
            int i10 = i9 + 1;
            if (!TextUtils.isEmpty((CharSequence) this.f17004A.get(i10))) {
                TextView textView2 = (TextView) layoutInflaterFrom.inflate(AbstractC6598i.f29166B, this.f17008n, false);
                textView2.setText((CharSequence) this.f17004A.get(i10));
                this.f17008n.addView(textView2);
            }
            verticalGridView.setAdapter(new b(getPickerItemLayoutId(), getPickerItemTextViewId(), i9));
            verticalGridView.setOnChildViewHolderSelectedListener(this.f17007D);
            i9 = i10;
        }
    }

    public final void setPickerItemLayoutId(int i8) {
        this.f17005B = i8;
    }

    public final void setPickerItemTextViewId(int i8) {
        this.f17006C = i8;
    }

    public void setSelectedColumn(int i8) {
        if (this.f17020z != i8) {
            this.f17020z = i8;
            for (int i9 = 0; i9 < this.f17009o.size(); i9++) {
                m18695h(i9, true);
            }
        }
        VerticalGridView verticalGridView = (VerticalGridView) this.f17009o.get(i8);
        if (!hasFocus() || verticalGridView.hasFocus()) {
            return;
        }
        verticalGridView.requestFocus();
    }

    public final void setSeparator(CharSequence charSequence) {
        setSeparators(Arrays.asList(charSequence));
    }

    public final void setSeparators(List<CharSequence> list) {
        this.f17004A.clear();
        this.f17004A.addAll(list);
    }

    public void setVisibleItemCount(float f9) {
        if (f9 <= 0.0f) {
            throw new IllegalArgumentException();
        }
        if (this.f17019y != f9) {
            this.f17019y = f9;
            if (isActivated()) {
                return;
            }
            m18688i();
        }
    }
}
