package p088J6;

import android.view.ContextThemeWrapper;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;

/* JADX INFO: renamed from: J6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1327a {

    /* JADX INFO: renamed from: a */
    PreferenceScreen f5218a;

    /* JADX INFO: renamed from: b */
    ContextThemeWrapper f5219b;

    public AbstractC1327a(ContextThemeWrapper contextThemeWrapper) {
        this.f5219b = contextThemeWrapper;
    }

    /* JADX INFO: renamed from: a */
    Preference m5706a(String str, String str2) {
        Preference preference = new Preference(this.f5219b);
        preference.m20386J0(str);
        preference.m20435y0(str2);
        preference.m20376D0(false);
        return preference;
    }
}
