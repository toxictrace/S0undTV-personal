package p088J6;

import android.view.ContextThemeWrapper;
import androidx.preference.PreferenceScreen;
import com.s0und.s0undtv.AbstractC5844p;

/* JADX INFO: renamed from: J6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C1328b extends AbstractC1327a {

    /* JADX INFO: renamed from: c */
    private String f5220c;

    public C1328b(ContextThemeWrapper contextThemeWrapper, PreferenceScreen preferenceScreen, String str) {
        super(contextThemeWrapper);
        this.f5220c = str;
        this.f5218a = preferenceScreen;
    }

    /* JADX INFO: renamed from: b */
    public void m5707b() {
        this.f5218a.m20386J0(this.f5219b.getString(AbstractC5844p.f26027H, this.f5220c));
        this.f5218a.m20446R0(m5706a(this.f5219b.getString(AbstractC5844p.f26023F1), "key_unfollow_no"));
        this.f5218a.m20446R0(m5706a(this.f5219b.getString(AbstractC5844p.f26026G1), "key_unfollow_yes"));
    }
}
