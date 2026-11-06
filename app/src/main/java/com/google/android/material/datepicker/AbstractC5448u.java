package com.google.android.material.datepicker;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.C4117j;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.google.android.material.datepicker.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5448u extends LinearLayoutManager {

    /* JADX INFO: renamed from: com.google.android.material.datepicker.u$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends C4117j {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C4117j
        /* JADX INFO: renamed from: v */
        protected float mo18261v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }
    }

    AbstractC5448u(Context context, int i8, boolean z8) {
        super(context, i8, z8);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: Q1 */
    public void mo18146Q1(RecyclerView recyclerView, RecyclerView.C4071B c4071b, int i8) {
        a aVar = new a(recyclerView.getContext());
        aVar.m20983p(i8);
        mo18148R1(aVar);
    }
}
