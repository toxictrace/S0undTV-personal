package com.s0und.s0undtv.p266ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.preference.C4033g;
import androidx.preference.Preference;
import com.s0und.s0undtv.AbstractC5842n;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class ImagePreference extends Preference {

    /* JADX INFO: renamed from: c0 */
    private ImageView f26266c0;

    /* JADX INFO: renamed from: d0 */
    private int f26267d0;

    public ImagePreference(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        this.f26267d0 = -1;
    }

    /* JADX INFO: renamed from: Q0 */
    public void m29380Q0(int i8) {
        this.f26267d0 = i8;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: W */
    public void mo20317W(C4033g c4033g) {
        super.mo20317W(c4033g);
        ImageView imageView = (ImageView) c4033g.m20567O(AbstractC5842n.f25914p1);
        this.f26266c0 = imageView;
        imageView.setBackgroundResource(this.f26267d0);
    }

    public ImagePreference(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f26267d0 = -1;
    }

    public ImagePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26267d0 = -1;
    }

    public ImagePreference(Context context) {
        super(context);
        this.f26267d0 = -1;
    }
}
