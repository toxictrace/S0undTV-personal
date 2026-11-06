package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Collection;
import java.util.Iterator;
import p395q4.AbstractC6957g;

/* JADX INFO: renamed from: com.google.android.material.datepicker.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5443p extends BaseAdapter {

    /* JADX INFO: renamed from: e */
    static final int f23546e = AbstractC5425B.m26840k().getMaximum(4);

    /* JADX INFO: renamed from: f */
    private static final int f23547f = (AbstractC5425B.m26840k().getMaximum(5) + AbstractC5425B.m26840k().getMaximum(7)) - 1;

    /* JADX INFO: renamed from: a */
    final C5442o f23548a;

    /* JADX INFO: renamed from: b */
    private Collection f23549b;

    /* JADX INFO: renamed from: c */
    C5430c f23550c;

    /* JADX INFO: renamed from: d */
    final C5428a f23551d;

    C5443p(C5442o c5442o, InterfaceC5431d interfaceC5431d, C5428a c5428a, AbstractC5435h abstractC5435h) {
        this.f23548a = c5442o;
        this.f23551d = c5428a;
        this.f23549b = interfaceC5431d.m26878f();
    }

    /* JADX INFO: renamed from: h */
    private String m26961h(Context context, long j8) {
        return AbstractC5433f.m26880a(context, j8, m26964p(j8), m26978o(j8), m26977m(j8));
    }

    /* JADX INFO: renamed from: k */
    private void m26962k(Context context) {
        if (this.f23550c == null) {
            this.f23550c = new C5430c(context);
        }
    }

    /* JADX INFO: renamed from: n */
    private boolean m26963n(long j8) {
        throw null;
    }

    /* JADX INFO: renamed from: p */
    private boolean m26964p(long j8) {
        return AbstractC5425B.m26838i().getTimeInMillis() == j8;
    }

    /* JADX INFO: renamed from: s */
    private void m26965s(TextView textView, long j8, int i8) {
        C5429b c5429b;
        if (textView == null) {
            return;
        }
        textView.setContentDescription(m26961h(textView.getContext(), j8));
        if (this.f23551d.m26862h().mo26873b(j8)) {
            textView.setEnabled(true);
            boolean zM26963n = m26963n(j8);
            textView.setSelected(zM26963n);
            if (zM26963n) {
                c5429b = this.f23550c.f23443b;
            } else {
                c5429b = m26964p(j8) ? this.f23550c.f23444c : this.f23550c.f23442a;
            }
        } else {
            textView.setEnabled(false);
            c5429b = this.f23550c.f23448g;
        }
        c5429b.m26876c(textView);
    }

    /* JADX INFO: renamed from: t */
    private void m26966t(MaterialCalendarGridView materialCalendarGridView, long j8) {
        if (C5442o.m26949k(j8).equals(this.f23548a)) {
            int iM26954p = this.f23548a.m26954p(j8);
            m26965s((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().m26967a(iM26954p) - materialCalendarGridView.getFirstVisiblePosition()), j8, iM26954p);
        }
    }

    /* JADX INFO: renamed from: a */
    int m26967a(int i8) {
        return m26973g() + (i8 - 1);
    }

    /* JADX INFO: renamed from: b */
    int m26968b() {
        return m26971e(m26973g() - 1);
    }

    /* JADX INFO: renamed from: c */
    int m26969c() {
        return m26972f(m26979q() + 1);
    }

    /* JADX INFO: renamed from: d */
    int m26970d(int i8) {
        if (m26976l(i8)) {
            return i8;
        }
        long itemId = getItemId(i8);
        for (int i9 = 1; i9 < this.f23548a.f23542q; i9++) {
            int i10 = i8 + i9;
            if (i10 < getCount() && getItemId(i10) == itemId && m26976l(i10)) {
                return i10;
            }
            int i11 = i8 - i9;
            if (i11 >= 0 && getItemId(i11) == itemId && m26976l(i11)) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    int m26971e(int i8) {
        do {
            i8++;
            if (i8 > m26979q()) {
                return -1;
            }
        } while (!m26976l(i8));
        return i8;
    }

    /* JADX INFO: renamed from: f */
    int m26972f(int i8) {
        do {
            i8--;
            if (i8 < m26973g()) {
                return -1;
            }
        } while (!m26976l(i8));
        return i8;
    }

    /* JADX INFO: renamed from: g */
    int m26973g() {
        return this.f23548a.m26952n(this.f23551d.m26864j());
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return f23547f;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i8) {
        return i8 / this.f23548a.f23542q;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i8) {
        if (i8 < m26973g() || i8 > m26979q()) {
            return null;
        }
        return Long.valueOf(this.f23548a.m26953o(m26980r(i8)));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public TextView getView(int i8, View view, ViewGroup viewGroup) {
        int i9;
        m26962k(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC6957g.f30215k, viewGroup, false);
        }
        int iM26973g = i8 - m26973g();
        if (iM26973g >= 0) {
            C5442o c5442o = this.f23548a;
            if (iM26973g >= c5442o.f23543r) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i9 = -1;
            } else {
                i9 = iM26973g + 1;
                textView.setTag(c5442o);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i9)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i9 = -1;
        }
        Long item = getItem(i8);
        if (item == null) {
            return textView;
        }
        m26965s(textView, item.longValue(), i9);
        return textView;
    }

    /* JADX INFO: renamed from: l */
    boolean m26976l(int i8) {
        Long item = getItem(i8);
        return item != null && this.f23551d.m26862h().mo26873b(item.longValue());
    }

    /* JADX INFO: renamed from: m */
    boolean m26977m(long j8) {
        throw null;
    }

    /* JADX INFO: renamed from: o */
    boolean m26978o(long j8) {
        throw null;
    }

    /* JADX INFO: renamed from: q */
    int m26979q() {
        return (m26973g() + this.f23548a.f23543r) - 1;
    }

    /* JADX INFO: renamed from: r */
    int m26980r(int i8) {
        return (i8 - m26973g()) + 1;
    }

    /* JADX INFO: renamed from: u */
    public void m26981u(MaterialCalendarGridView materialCalendarGridView) {
        Iterator it = this.f23549b.iterator();
        while (it.hasNext()) {
            m26966t(materialCalendarGridView, ((Long) it.next()).longValue());
        }
    }

    /* JADX INFO: renamed from: v */
    boolean m26982v(int i8) {
        return i8 >= m26973g() && i8 <= m26979q();
    }
}
