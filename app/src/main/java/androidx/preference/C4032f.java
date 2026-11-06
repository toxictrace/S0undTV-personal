package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import p027D.AbstractC0274b;
import p101L1.AbstractC1532e;

/* JADX INFO: renamed from: androidx.preference.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4032f {

    /* JADX INFO: renamed from: a */
    private Context f18663a;

    /* JADX INFO: renamed from: c */
    private SharedPreferences f18665c;

    /* JADX INFO: renamed from: d */
    private SharedPreferences.Editor f18666d;

    /* JADX INFO: renamed from: e */
    private boolean f18667e;

    /* JADX INFO: renamed from: f */
    private String f18668f;

    /* JADX INFO: renamed from: g */
    private int f18669g;

    /* JADX INFO: renamed from: i */
    private PreferenceScreen f18671i;

    /* JADX INFO: renamed from: j */
    private c f18672j;

    /* JADX INFO: renamed from: k */
    private a f18673k;

    /* JADX INFO: renamed from: l */
    private b f18674l;

    /* JADX INFO: renamed from: b */
    private long f18664b = 0;

    /* JADX INFO: renamed from: h */
    private int f18670h = 0;

    /* JADX INFO: renamed from: androidx.preference.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo20496b(Preference preference);
    }

    /* JADX INFO: renamed from: androidx.preference.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: c */
        void mo20497c(PreferenceScreen preferenceScreen);
    }

    /* JADX INFO: renamed from: androidx.preference.f$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: d */
        boolean mo20498d(Preference preference);
    }

    /* JADX INFO: renamed from: androidx.preference.f$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class d {
    }

    public C4032f(Context context) {
        this.f18663a = context;
        m20564w(m20544e(context));
    }

    /* JADX INFO: renamed from: c */
    public static SharedPreferences m20542c(Context context) {
        return context.getSharedPreferences(m20544e(context), m20543d());
    }

    /* JADX INFO: renamed from: d */
    private static int m20543d() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    private static String m20544e(Context context) {
        return context.getPackageName() + "_preferences";
    }

    /* JADX INFO: renamed from: o */
    public static void m20545o(Context context, int i8, boolean z8) {
        m20546p(context, m20544e(context), m20543d(), i8, z8);
    }

    /* JADX INFO: renamed from: p */
    public static void m20546p(Context context, String str, int i8, int i9, boolean z8) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("_has_set_default_values", 0);
        if (z8 || !sharedPreferences.getBoolean("_has_set_default_values", false)) {
            C4032f c4032f = new C4032f(context);
            c4032f.m20564w(str);
            c4032f.m20563v(i8);
            c4032f.m20558n(context, i9, null);
            sharedPreferences.edit().putBoolean("_has_set_default_values", true).apply();
        }
    }

    /* JADX INFO: renamed from: q */
    private void m20547q(boolean z8) {
        SharedPreferences.Editor editor;
        if (!z8 && (editor = this.f18666d) != null) {
            editor.apply();
        }
        this.f18667e = z8;
    }

    /* JADX INFO: renamed from: a */
    public PreferenceScreen m20548a(Context context) {
        PreferenceScreen preferenceScreen = new PreferenceScreen(context, null);
        preferenceScreen.m20398U(this);
        return preferenceScreen;
    }

    /* JADX INFO: renamed from: b */
    public Preference m20549b(CharSequence charSequence) {
        PreferenceScreen preferenceScreen = this.f18671i;
        if (preferenceScreen == null) {
            return null;
        }
        return preferenceScreen.m20447S0(charSequence);
    }

    /* JADX INFO: renamed from: f */
    SharedPreferences.Editor m20550f() {
        if (!this.f18667e) {
            return m20557m().edit();
        }
        if (this.f18666d == null) {
            this.f18666d = m20557m().edit();
        }
        return this.f18666d;
    }

    /* JADX INFO: renamed from: g */
    long m20551g() {
        long j8;
        synchronized (this) {
            j8 = this.f18664b;
            this.f18664b = 1 + j8;
        }
        return j8;
    }

    /* JADX INFO: renamed from: h */
    public b m20552h() {
        return this.f18674l;
    }

    /* JADX INFO: renamed from: i */
    public c m20553i() {
        return this.f18672j;
    }

    /* JADX INFO: renamed from: j */
    public d m20554j() {
        return null;
    }

    /* JADX INFO: renamed from: k */
    public AbstractC1532e m20555k() {
        return null;
    }

    /* JADX INFO: renamed from: l */
    public PreferenceScreen m20556l() {
        return this.f18671i;
    }

    /* JADX INFO: renamed from: m */
    public SharedPreferences m20557m() {
        m20555k();
        if (this.f18665c == null) {
            this.f18665c = (this.f18670h != 1 ? this.f18663a : AbstractC0274b.m1179b(this.f18663a)).getSharedPreferences(this.f18668f, this.f18669g);
        }
        return this.f18665c;
    }

    /* JADX INFO: renamed from: n */
    public PreferenceScreen m20558n(Context context, int i8, PreferenceScreen preferenceScreen) {
        m20547q(true);
        PreferenceScreen preferenceScreen2 = (PreferenceScreen) new C4031e(context, this).m20538d(i8, preferenceScreen);
        preferenceScreen2.m20398U(this);
        m20547q(false);
        return preferenceScreen2;
    }

    /* JADX INFO: renamed from: r */
    public void m20559r(a aVar) {
        this.f18673k = aVar;
    }

    /* JADX INFO: renamed from: s */
    public void m20560s(b bVar) {
        this.f18674l = bVar;
    }

    /* JADX INFO: renamed from: t */
    public void m20561t(c cVar) {
        this.f18672j = cVar;
    }

    /* JADX INFO: renamed from: u */
    public boolean m20562u(PreferenceScreen preferenceScreen) {
        PreferenceScreen preferenceScreen2 = this.f18671i;
        if (preferenceScreen == preferenceScreen2) {
            return false;
        }
        if (preferenceScreen2 != null) {
            preferenceScreen2.mo20401Z();
        }
        this.f18671i = preferenceScreen;
        return true;
    }

    /* JADX INFO: renamed from: v */
    public void m20563v(int i8) {
        this.f18669g = i8;
        this.f18665c = null;
    }

    /* JADX INFO: renamed from: w */
    public void m20564w(String str) {
        this.f18668f = str;
        this.f18665c = null;
    }

    /* JADX INFO: renamed from: x */
    boolean m20565x() {
        return !this.f18667e;
    }

    /* JADX INFO: renamed from: y */
    public void m20566y(Preference preference) {
        a aVar = this.f18673k;
        if (aVar != null) {
            aVar.mo20496b(preference);
        }
    }
}
