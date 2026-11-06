package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;
import p395q4.AbstractC6957g;
import p395q4.AbstractC6958h;

/* JADX INFO: renamed from: com.google.android.material.datepicker.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5436i extends BaseAdapter {

    /* JADX INFO: renamed from: d */
    private static final int f23451d;

    /* JADX INFO: renamed from: a */
    private final Calendar f23452a;

    /* JADX INFO: renamed from: b */
    private final int f23453b;

    /* JADX INFO: renamed from: c */
    private final int f23454c;

    static {
        f23451d = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public C5436i() {
        Calendar calendarM26840k = AbstractC5425B.m26840k();
        this.f23452a = calendarM26840k;
        this.f23453b = calendarM26840k.getMaximum(7);
        this.f23454c = calendarM26840k.getFirstDayOfWeek();
    }

    /* JADX INFO: renamed from: b */
    private int m26892b(int i8) {
        int i9 = i8 + this.f23454c;
        int i10 = this.f23453b;
        return i9 > i10 ? i9 - i10 : i9;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i8) {
        if (i8 >= this.f23453b) {
            return null;
        }
        return Integer.valueOf(m26892b(i8));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f23453b;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i8) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i8, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC6957g.f30216l, viewGroup, false);
        }
        this.f23452a.set(7, m26892b(i8));
        textView.setText(this.f23452a.getDisplayName(7, f23451d, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(AbstractC6958h.f30239m), this.f23452a.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public C5436i(int i8) {
        Calendar calendarM26840k = AbstractC5425B.m26840k();
        this.f23452a = calendarM26840k;
        this.f23453b = calendarM26840k.getMaximum(7);
        this.f23454c = i8;
    }
}
