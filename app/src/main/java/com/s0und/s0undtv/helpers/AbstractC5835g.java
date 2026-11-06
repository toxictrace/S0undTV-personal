package com.s0und.s0undtv.helpers;

import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.s0und.s0undtv.AbstractC5841m;
import com.s0und.s0undtv.p266ui.ImagePreference;

/* JADX INFO: renamed from: com.s0und.s0undtv.helpers.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5835g {
    /* JADX INFO: renamed from: a */
    public static void m29351a(PreferenceScreen preferenceScreen) {
        preferenceScreen.m20386J0("Donation");
        Preference preferenceM20447S0 = preferenceScreen.m20447S0("pref_extra_1");
        if (preferenceM20447S0 != null) {
            preferenceM20447S0.mo20345G0("If you like my work and would like to support the development, you can do that through my Paypal account.");
        }
        Preference preferenceM20447S1 = preferenceScreen.m20447S0("pref_extra_2");
        if (preferenceM20447S1 != null) {
            preferenceM20447S1.m20386J0("a) https://www.paypal.me/S0undTV");
        }
        Preference preferenceM20447S2 = preferenceScreen.m20447S0("pref_extra_3");
        if (preferenceM20447S2 != null) {
            preferenceM20447S2.m20386J0("b) Or scanning this in the PayPal app");
        }
        ImagePreference imagePreference = (ImagePreference) preferenceScreen.m20447S0("pref_extra_4");
        if (imagePreference != null) {
            imagePreference.m29380Q0(AbstractC5841m.f25733D);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m29352b(PreferenceScreen preferenceScreen) {
        preferenceScreen.m20386J0("Donation");
    }
}
