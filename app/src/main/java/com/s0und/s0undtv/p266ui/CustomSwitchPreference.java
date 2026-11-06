package com.s0und.s0undtv.p266ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.preference.C4033g;
import androidx.preference.SwitchPreference;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class CustomSwitchPreference extends SwitchPreference {
    public CustomSwitchPreference(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
    }

    /* JADX INFO: renamed from: d1 */
    private void m29379d1() {
        if (m20479Q0()) {
            mo20345G0(m20472Y0());
        } else {
            mo20345G0(m20471X0());
        }
    }

    @Override // androidx.preference.SwitchPreference, androidx.preference.Preference
    /* JADX INFO: renamed from: W */
    public void mo20317W(C4033g c4033g) {
        super.mo20317W(c4033g);
    }

    @Override // androidx.preference.TwoStatePreference, androidx.preference.Preference
    /* JADX INFO: renamed from: X */
    protected void mo20325X() {
        super.mo20325X();
        m29379d1();
    }

    @Override // androidx.preference.TwoStatePreference, androidx.preference.Preference
    /* JADX INFO: renamed from: g0 */
    protected void mo20337g0(Object obj) {
        super.mo20337g0(obj);
        m29379d1();
    }

    public CustomSwitchPreference(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
    }

    public CustomSwitchPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CustomSwitchPreference(Context context) {
        super(context);
    }
}
