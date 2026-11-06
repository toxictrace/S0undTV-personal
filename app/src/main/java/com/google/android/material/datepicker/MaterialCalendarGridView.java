package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.google.android.material.focus.FocusRingDrawable;
import com.google.android.material.internal.AbstractC5483n;
import java.util.Calendar;
import p135P.AbstractC1883a0;
import p135P.C1882a;
import p144Q.C2031y;
import p395q4.AbstractC6955e;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class MaterialCalendarGridView extends GridView {

    /* JADX INFO: renamed from: n */
    private final Calendar f23418n;

    /* JADX INFO: renamed from: o */
    private final boolean f23419o;

    /* JADX INFO: renamed from: p */
    private C5437j.o f23420p;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.MaterialCalendarGridView$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5427a extends C1882a {
        C5427a() {
        }

        @Override // p135P.C1882a
        /* JADX INFO: renamed from: g */
        public void mo7233g(View view, C2031y c2031y) {
            super.mo7233g(view, c2031y);
            c2031y.m9578s0(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m26849b(C5443p c5443p) {
        Drawable selector = getSelector();
        if (selector instanceof FocusRingDrawable) {
            return;
        }
        Drawable drawableM27032K = FocusRingDrawable.m27032K(getContext(), selector);
        if (drawableM27032K instanceof FocusRingDrawable) {
            FocusRingDrawable focusRingDrawable = (FocusRingDrawable) drawableM27032K;
            C5430c c5430c = c5443p.f23550c;
            if (c5430c != null) {
                focusRingDrawable.m27058A(c5430c.f23442a.m26875b());
            }
            setDrawSelectorOnTop(true);
            setSelector(focusRingDrawable);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m26850c(int i8, Rect rect) {
        int iM26969c;
        if (i8 == 33 || i8 == 1) {
            iM26969c = getAdapter().m26969c();
        } else {
            iM26969c = (i8 == 130 || i8 == 2) ? getAdapter().m26968b() : -1;
        }
        if (iM26969c != -1) {
            setSelection(iM26969c);
        } else {
            super.onFocusChanged(true, i8, rect);
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m26851e(int i8, boolean z8) {
        C5437j.o oVar;
        C5437j.o oVar2;
        int iM26971e = z8 ? getAdapter().m26971e(i8) : getAdapter().m26972f(i8);
        if (iM26971e != -1) {
            setSelection(iM26971e);
            return true;
        }
        if (!z8 && (oVar2 = this.f23420p) != null) {
            return oVar2.mo26926b();
        }
        if (!z8 || (oVar = this.f23420p) == null) {
            return true;
        }
        return oVar.mo26925a();
    }

    /* JADX INFO: renamed from: f */
    private boolean m26852f(int i8, KeyEvent keyEvent) {
        int iM26972f = keyEvent.isShiftPressed() ? getAdapter().m26972f(i8) : getAdapter().m26971e(i8);
        if (iM26972f == -1) {
            return false;
        }
        setSelection(iM26972f);
        return true;
    }

    /* JADX INFO: renamed from: i */
    private boolean m26853i(int i8) {
        int iM26970d = getAdapter().m26970d(i8);
        if (iM26970d == -1) {
            return false;
        }
        setSelection(iM26970d);
        return true;
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C5443p getAdapter() {
        return (C5443p) super.getAdapter();
    }

    /* JADX INFO: renamed from: g */
    boolean m26855g(int i8, int i9) {
        C5443p adapter = getAdapter();
        if (m26853i(i9)) {
            return true;
        }
        if (19 == i8) {
            int numColumns = getNumColumns();
            while (true) {
                i9 -= numColumns;
                if (i9 < adapter.m26973g()) {
                    return false;
                }
                if (m26853i(i9)) {
                    return true;
                }
                numColumns = getNumColumns();
            }
        } else {
            if (i8 != 20) {
                return false;
            }
            int numColumns2 = getNumColumns();
            while (true) {
                i9 += numColumns2;
                if (i9 > adapter.m26979q()) {
                    return false;
                }
                if (m26853i(i9)) {
                    return true;
                }
                numColumns2 = getNumColumns();
            }
        }
    }

    /* JADX INFO: renamed from: h */
    void m26856h(C5437j.o oVar) {
        this.f23420p = oVar;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
        post(new Runnable() { // from class: com.google.android.material.datepicker.k
            @Override // java.lang.Runnable
            public final void run() {
                MaterialCalendarGridView materialCalendarGridView = this.f23496n;
                materialCalendarGridView.m26849b(materialCalendarGridView.getAdapter());
            }
        });
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C5443p adapter = getAdapter();
        adapter.getClass();
        int iMax = Math.max(adapter.m26973g(), getFirstVisiblePosition());
        int iMin = Math.min(adapter.m26979q(), getLastVisiblePosition());
        adapter.getItem(iMax);
        adapter.getItem(iMin);
        throw null;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onFocusChanged(boolean z8, int i8, Rect rect) {
        if (z8) {
            m26850c(i8, rect);
        } else {
            super.onFocusChanged(false, i8, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i8, KeyEvent keyEvent) {
        int selectedItemPosition = getSelectedItemPosition();
        if (selectedItemPosition == -1) {
            return super.onKeyDown(i8, keyEvent);
        }
        boolean zM27247g = AbstractC5483n.m27247g(this);
        if (i8 == 21) {
            return m26851e(selectedItemPosition, zM27247g);
        }
        if (i8 == 22) {
            return m26851e(selectedItemPosition, !zM27247g);
        }
        if (i8 == 61) {
            return m26852f(selectedItemPosition, keyEvent);
        }
        if (!super.onKeyDown(i8, keyEvent)) {
            return false;
        }
        C5443p adapter = getAdapter();
        int selectedItemPosition2 = getSelectedItemPosition();
        if (selectedItemPosition2 == -1 || adapter.m26976l(selectedItemPosition2)) {
            return true;
        }
        return m26855g(i8, selectedItemPosition2);
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i8, int i9) {
        if (!this.f23419o) {
            super.onMeasure(i8, i9);
            return;
        }
        super.onMeasure(i8, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i8) {
        super.setSelection(Math.max(i8, getAdapter().m26968b()));
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f23418n = AbstractC5425B.m26840k();
        if (C5440m.m26940u2(getContext())) {
            setNextFocusLeftId(AbstractC6955e.f30178a);
            setNextFocusRightId(AbstractC6955e.f30180c);
        }
        this.f23419o = C5440m.m26942w2(getContext());
        AbstractC1883a0.m8991d0(this, new C5427a());
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof C5443p)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), C5443p.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
