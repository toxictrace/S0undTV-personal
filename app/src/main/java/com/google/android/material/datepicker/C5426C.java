package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;
import p395q4.AbstractC6957g;

/* JADX INFO: renamed from: com.google.android.material.datepicker.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5426C extends RecyclerView.AbstractC4083h {

    /* JADX INFO: renamed from: d */
    private final C5437j f23416d;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.C$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a extends RecyclerView.AbstractC4075F {

        /* JADX INFO: renamed from: H */
        final TextView f23417H;

        a(TextView textView) {
            super(textView);
            this.f23417H = textView;
        }
    }

    C5426C(C5437j c5437j) {
        this.f23416d = c5437j;
    }

    /* JADX INFO: renamed from: N */
    int m26844N(int i8) {
        return i8 - this.f23416d.m26916k2().m26867m().f23541p;
    }

    /* JADX INFO: renamed from: O */
    int m26845O(int i8) {
        return this.f23416d.m26916k2().m26867m().f23541p + i8;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public void mo5148C(a aVar, int i8) {
        int iM26845O = m26845O(i8);
        aVar.f23417H.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(iM26845O)));
        TextView textView = aVar.f23417H;
        textView.setContentDescription(AbstractC5433f.m26884e(textView.getContext(), iM26845O));
        C5430c c5430cM26917l2 = this.f23416d.m26917l2();
        if (AbstractC5425B.m26838i().get(1) == iM26845O) {
            C5429b c5429b = c5430cM26917l2.f23447f;
        } else {
            C5429b c5429b2 = c5430cM26917l2.f23445d;
        }
        this.f23416d.m26919n2();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public a mo5149E(ViewGroup viewGroup, int i8) {
        return new a((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC6957g.f30220p, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4083h
    /* JADX INFO: renamed from: m */
    public int mo5153m() {
        return this.f23416d.m26916k2().m26868n();
    }
}
