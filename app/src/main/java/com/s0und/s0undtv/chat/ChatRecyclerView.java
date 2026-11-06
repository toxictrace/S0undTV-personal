package com.s0und.s0undtv.chat;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class ChatRecyclerView extends RecyclerView {

    /* JADX INFO: renamed from: c1 */
    private String f25369c1;

    /* JADX INFO: renamed from: d1 */
    private int f25370d1;

    public ChatRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25369c1 = getClass().getSimpleName();
        this.f25370d1 = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    /* JADX INFO: renamed from: w1 */
    public void mo18583w1(int i8) {
        super.mo18583w1(i8);
        this.f25370d1 = 0;
    }
}
