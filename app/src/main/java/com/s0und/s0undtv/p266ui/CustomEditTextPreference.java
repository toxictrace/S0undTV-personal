package com.s0und.s0undtv.p266ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.preference.EditTextPreference;
import com.s0und.s0undtv.AbstractC5844p;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class CustomEditTextPreference extends EditTextPreference {
    public CustomEditTextPreference(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: G */
    public CharSequence mo20344G() {
        return TextUtils.isEmpty(m20332W0()) ? "" : m20332W0();
    }

    @Override // androidx.preference.EditTextPreference
    /* JADX INFO: renamed from: X0 */
    public void mo20333X0(String str) {
        super.mo20333X0(str);
        if (!TextUtils.isEmpty(str)) {
            mo20345G0(str);
            return;
        }
        if (m20428v().equals("pref_filter_users")) {
            m20380F0(AbstractC5844p.f26169v0);
        } else if (m20428v().equals("pref_filter_words")) {
            m20380F0(AbstractC5844p.f26172w0);
        } else {
            mo20345G0("");
        }
    }

    public CustomEditTextPreference(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
    }

    public CustomEditTextPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CustomEditTextPreference(Context context) {
        super(context);
    }
}
