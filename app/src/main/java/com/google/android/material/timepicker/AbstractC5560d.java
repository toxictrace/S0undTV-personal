package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.C3450e;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p059G4.C0718h;
import p059G4.C0720j;
import p395q4.AbstractC6955e;
import p395q4.AbstractC6957g;
import p395q4.AbstractC6960j;

/* JADX INFO: renamed from: com.google.android.material.timepicker.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5560d extends ConstraintLayout {

    /* JADX INFO: renamed from: M */
    private final Runnable f24109M;

    /* JADX INFO: renamed from: N */
    private int f24110N;

    /* JADX INFO: renamed from: O */
    private C0718h f24111O;

    public AbstractC5560d(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        LayoutInflater.from(context).inflate(AbstractC6957g.f30211g, this);
        setBackground(m27718E());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6960j.f30542p3, i8, 0);
        this.f24110N = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC6960j.f30549q3, 0);
        this.f24109M = new Runnable() { // from class: com.google.android.material.timepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f24108n.mo27683J();
            }
        };
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: D */
    private void m27717D(List list, C3450e c3450e, int i8) {
        Iterator it = list.iterator();
        float size = 0.0f;
        while (it.hasNext()) {
            c3450e.m15696g(((View) it.next()).getId(), AbstractC6955e.f30179b, i8, size);
            size += 360.0f / list.size();
        }
    }

    /* JADX INFO: renamed from: E */
    private Drawable m27718E() {
        C0718h c0718h = new C0718h();
        this.f24111O = c0718h;
        c0718h.m3238a0(new C0720j(0.5f));
        this.f24111O.m3241d0(ColorStateList.valueOf(-1));
        return this.f24111O;
    }

    /* JADX INFO: renamed from: I */
    private static boolean m27719I(View view) {
        return "skip".equals(view.getTag());
    }

    /* JADX INFO: renamed from: K */
    private void m27720K() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f24109M);
            handler.post(this.f24109M);
        }
    }

    /* JADX INFO: renamed from: F */
    int m27721F(int i8) {
        return i8 == 2 ? Math.round(this.f24110N * 0.66f) : this.f24110N;
    }

    /* JADX INFO: renamed from: G */
    public int m27722G() {
        return this.f24110N;
    }

    /* JADX INFO: renamed from: H */
    public void mo27682H(int i8) {
        this.f24110N = i8;
        mo27683J();
    }

    /* JADX INFO: renamed from: J */
    protected void mo27683J() {
        C3450e c3450e = new C3450e();
        c3450e.m15695f(this);
        HashMap map = new HashMap();
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getId() != AbstractC6955e.f30179b && !m27719I(childAt)) {
                int i9 = (Integer) childAt.getTag(AbstractC6955e.f30186i);
                if (i9 == null) {
                    i9 = 1;
                }
                if (!map.containsKey(i9)) {
                    map.put(i9, new ArrayList());
                }
                ((List) map.get(i9)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            m27717D((List) entry.getValue(), c3450e, m27721F(((Integer) entry.getKey()).intValue()));
        }
        c3450e.m15692c(this);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i8, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i8, layoutParams);
        if (view.getId() == -1) {
            view.setId(View.generateViewId());
        }
        m27720K();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        mo27683J();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        m27720K();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i8) {
        this.f24111O.m3241d0(ColorStateList.valueOf(i8));
    }
}
