package com.s0und.s0undtv.helpers;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.C4032f;
import com.s0und.s0undtv.model.AppRelease;
import p115M6.AbstractC1642e;

/* JADX INFO: renamed from: com.s0und.s0undtv.helpers.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C5829a extends UpdateHelper {
    public C5829a(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: f */
    public static String m29330f(AppRelease appRelease) {
        int i8 = appRelease.ReleaseType;
        if (i8 != 0) {
            if (i8 != 1) {
                return null;
            }
            return "https://github.com/S0und/S0undTV/releases/download/beta/" + appRelease.APK;
        }
        return "https://github.com/S0und/S0undTV/releases/download/" + appRelease.VersionName + "/" + appRelease.APK;
    }

    /* JADX INFO: renamed from: g */
    private int m29331g() {
        try {
            SharedPreferences sharedPreferencesM20542c = C4032f.m20542c((Context) this.f25645a.get());
            if (sharedPreferencesM20542c == null) {
                return -1;
            }
            return Integer.parseInt(sharedPreferencesM20542c.getString("pref_update_channel", "0"));
        } catch (NumberFormatException e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return -1;
        }
    }

    /* JADX INFO: renamed from: h */
    private boolean m29332h() {
        try {
            SharedPreferences sharedPreferencesM20542c = C4032f.m20542c((Context) this.f25645a.get());
            if (sharedPreferencesM20542c == null) {
                return true;
            }
            return sharedPreferencesM20542c.getBoolean("pref_check_for_updates", true);
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return true;
        }
    }

    @Override // com.s0und.s0undtv.helpers.UpdateHelper
    /* JADX INFO: renamed from: b */
    void mo29328b() {
        AppRelease appRelease;
        AppRelease appRelease2;
        if (m29332h()) {
            int iM29331g = m29331g();
            if (iM29331g == 0) {
                AppRelease appRelease3 = this.f25646b;
                if (appRelease3 != null && appRelease3.VersionCode > 147) {
                    m29329d(appRelease3);
                    return;
                }
                return;
            }
            if (iM29331g != 1 || (appRelease = this.f25646b) == null || (appRelease2 = this.f25647c) == null) {
                return;
            }
            int i8 = appRelease2.VersionCode;
            if (i8 > 147 && i8 > appRelease.VersionCode) {
                m29329d(appRelease2);
            } else if (appRelease.VersionCode > 147) {
                m29329d(appRelease);
            }
        }
    }
}
