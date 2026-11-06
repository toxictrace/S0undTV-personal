package p252b5;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.google.firebase.installations.AbstractC5613g;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import p221Y4.C2969g;
import p262c5.C4355i;
import p386p4.AbstractC6898o;
import p441v5.InterfaceC7497e;

/* JADX INFO: renamed from: b5.L */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4266L implements InterfaceC4267M {

    /* JADX INFO: renamed from: g */
    private static final Pattern f20000g = Pattern.compile("[^\\p{Alnum}]");

    /* JADX INFO: renamed from: h */
    private static final String f20001h = Pattern.quote("/");

    /* JADX INFO: renamed from: a */
    private final C4268N f20002a;

    /* JADX INFO: renamed from: b */
    private final Context f20003b;

    /* JADX INFO: renamed from: c */
    private final String f20004c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC7497e f20005d;

    /* JADX INFO: renamed from: e */
    private final C4261G f20006e;

    /* JADX INFO: renamed from: f */
    private InterfaceC4267M.a f20007f;

    public C4266L(Context context, String str, InterfaceC7497e interfaceC7497e, C4261G c4261g) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f20003b = context;
        this.f20004c = str;
        this.f20005d = interfaceC7497e;
        this.f20006e = c4261g;
        this.f20002a = new C4268N();
    }

    /* JADX INFO: renamed from: b */
    private synchronized String m22427b(String str, SharedPreferences sharedPreferences) {
        String strM22429e;
        strM22429e = m22429e(UUID.randomUUID().toString());
        C2969g.m13753f().m13760i("Created new Crashlytics installation ID: " + strM22429e + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", strM22429e).putString("firebase.installation.id", str).apply();
        return strM22429e;
    }

    /* JADX INFO: renamed from: c */
    static String m22428c() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    /* JADX INFO: renamed from: e */
    private static String m22429e(String str) {
        return f20000g.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    /* JADX INFO: renamed from: k */
    static boolean m22430k(String str) {
        return str != null && str.startsWith("SYN_");
    }

    /* JADX INFO: renamed from: l */
    private String m22431l(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    /* JADX INFO: renamed from: m */
    private String m22432m(String str) {
        return str.replaceAll(f20001h, "");
    }

    /* JADX INFO: renamed from: n */
    private boolean m22433n() {
        InterfaceC4267M.a aVar = this.f20007f;
        if (aVar != null) {
            return aVar.mo22445e() == null && this.f20006e.m22409d();
        }
        return true;
    }

    @Override // p252b5.InterfaceC4267M
    /* JADX INFO: renamed from: a */
    public synchronized InterfaceC4267M.a mo22434a() {
        if (!m22433n()) {
            return this.f20007f;
        }
        C2969g.m13753f().m13760i("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferencesM22526q = AbstractC4295j.m22526q(this.f20003b);
        String string = sharedPreferencesM22526q.getString("firebase.installation.id", null);
        C2969g.m13753f().m13760i("Cached Firebase Installation ID: " + string);
        if (this.f20006e.m22409d()) {
            C4265K c4265kM22435d = m22435d(false);
            C2969g.m13753f().m13760i("Fetched Firebase Installation ID: " + c4265kM22435d.m22426b());
            if (c4265kM22435d.m22426b() == null) {
                c4265kM22435d = new C4265K(string == null ? m22428c() : string, null);
            }
            if (Objects.equals(c4265kM22435d.m22426b(), string)) {
                this.f20007f = InterfaceC4267M.a.m22441a(m22431l(sharedPreferencesM22526q), c4265kM22435d);
            } else {
                this.f20007f = InterfaceC4267M.a.m22441a(m22427b(c4265kM22435d.m22426b(), sharedPreferencesM22526q), c4265kM22435d);
            }
        } else if (m22430k(string)) {
            this.f20007f = InterfaceC4267M.a.m22442b(m22431l(sharedPreferencesM22526q));
        } else {
            this.f20007f = InterfaceC4267M.a.m22442b(m22427b(m22428c(), sharedPreferencesM22526q));
        }
        C2969g.m13753f().m13760i("Install IDs: " + this.f20007f);
        return this.f20007f;
    }

    /* JADX INFO: renamed from: d */
    public C4265K m22435d(boolean z8) {
        String strMo27838b;
        C4355i.m22783e();
        String str = null;
        if (z8) {
            try {
                strMo27838b = ((AbstractC5613g) AbstractC6898o.m32788b(this.f20005d.mo27871a(false), 10000L, TimeUnit.MILLISECONDS)).mo27838b();
            } catch (Exception e9) {
                C2969g.m13753f().m13763l("Error getting Firebase authentication token.", e9);
                strMo27838b = null;
            }
        } else {
            strMo27838b = null;
        }
        try {
            str = (String) AbstractC6898o.m32788b(this.f20005d.getId(), 10000L, TimeUnit.MILLISECONDS);
        } catch (Exception e10) {
            C2969g.m13753f().m13763l("Error getting Firebase installation id.", e10);
        }
        return new C4265K(str, strMo27838b);
    }

    /* JADX INFO: renamed from: f */
    public String m22436f() {
        return this.f20004c;
    }

    /* JADX INFO: renamed from: g */
    public String m22437g() {
        return this.f20002a.m22447a(this.f20003b);
    }

    /* JADX INFO: renamed from: h */
    public String m22438h() {
        return String.format(Locale.US, "%s/%s", m22432m(Build.MANUFACTURER), m22432m(Build.MODEL));
    }

    /* JADX INFO: renamed from: i */
    public String m22439i() {
        return m22432m(Build.VERSION.INCREMENTAL);
    }

    /* JADX INFO: renamed from: j */
    public String m22440j() {
        return m22432m(Build.VERSION.RELEASE);
    }
}
