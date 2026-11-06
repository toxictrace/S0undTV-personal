package androidx.media3.p245ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p001A0.C0003a;
import p083J1.C1236a;

/* JADX INFO: renamed from: androidx.media3.ui.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3979b extends View implements SubtitleView.InterfaceC3974a {

    /* JADX INFO: renamed from: n */
    private final List f18424n;

    /* JADX INFO: renamed from: o */
    private List f18425o;

    /* JADX INFO: renamed from: p */
    private int f18426p;

    /* JADX INFO: renamed from: q */
    private float f18427q;

    /* JADX INFO: renamed from: r */
    private C1236a f18428r;

    /* JADX INFO: renamed from: s */
    private float f18429s;

    public C3979b(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: b */
    private static C0003a m20244b(C0003a c0003a) {
        C0003a.b bVarM19p = c0003a.m2a().m14k(-3.4028235E38f).m15l(Integer.MIN_VALUE).m19p(null);
        if (c0003a.f44f == 0) {
            bVarM19p.m11h(1.0f - c0003a.f43e, 0);
        } else {
            bVarM19p.m11h((-c0003a.f43e) - 1.0f, 1);
        }
        int i8 = c0003a.f45g;
        if (i8 == 0) {
            bVarM19p.m12i(2);
        } else if (i8 == 2) {
            bVarM19p.m12i(0);
        }
        return bVarM19p.m4a();
    }

    @Override // androidx.media3.p245ui.SubtitleView.InterfaceC3974a
    /* JADX INFO: renamed from: a */
    public void mo20040a(List list, C1236a c1236a, float f9, int i8, float f10) {
        this.f18425o = list;
        this.f18428r = c1236a;
        this.f18427q = f9;
        this.f18426p = i8;
        this.f18429s = f10;
        while (this.f18424n.size() < list.size()) {
            this.f18424n.add(new C3949B(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List list = this.f18425o;
        if (list.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i8 = paddingBottom - paddingTop;
        float fM20029f = AbstractC3952E.m20029f(this.f18426p, this.f18427q, height, i8);
        if (fM20029f <= 0.0f) {
            return;
        }
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            C0003a c0003aM20244b = (C0003a) list.get(i9);
            if (c0003aM20244b.f54p != Integer.MIN_VALUE) {
                c0003aM20244b = m20244b(c0003aM20244b);
            }
            ((C3949B) this.f18424n.get(i9)).m20001b(c0003aM20244b, this.f18428r, fM20029f, AbstractC3952E.m20029f(c0003aM20244b.f52n, c0003aM20244b.f53o, height, i8), this.f18429s, canvas, paddingLeft, paddingTop, width, paddingBottom);
        }
    }

    public C3979b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18424n = new ArrayList();
        this.f18425o = Collections.EMPTY_LIST;
        this.f18426p = 0;
        this.f18427q = 0.0533f;
        this.f18428r = C1236a.f4951g;
        this.f18429s = 0.08f;
    }
}
