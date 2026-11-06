package p332j5;

import android.text.TextUtils;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p221Y4.C2969g;
import p252b5.C4255A;
import p262c5.C4355i;
import p303g5.C6204a;
import p303g5.C6205b;
import p303g5.C6206c;

/* JADX INFO: renamed from: j5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C6485c implements InterfaceC6494l {

    /* JADX INFO: renamed from: a */
    private final String f28623a;

    /* JADX INFO: renamed from: b */
    private final C6205b f28624b;

    /* JADX INFO: renamed from: c */
    private final C2969g f28625c;

    public C6485c(String str, C6205b c6205b) {
        this(str, c6205b, C2969g.m13753f());
    }

    /* JADX INFO: renamed from: b */
    private C6204a m31781b(C6204a c6204a, C6493k c6493k) {
        m31782c(c6204a, "X-CRASHLYTICS-GOOGLE-APP-ID", c6493k.f28656a);
        m31782c(c6204a, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        m31782c(c6204a, "X-CRASHLYTICS-API-CLIENT-VERSION", C4255A.m22353n());
        m31782c(c6204a, "Accept", "application/json");
        m31782c(c6204a, "X-CRASHLYTICS-DEVICE-MODEL", c6493k.f28657b);
        m31782c(c6204a, "X-CRASHLYTICS-OS-BUILD-VERSION", c6493k.f28658c);
        m31782c(c6204a, "X-CRASHLYTICS-OS-DISPLAY-VERSION", c6493k.f28659d);
        m31782c(c6204a, "X-CRASHLYTICS-INSTALLATION-ID", c6493k.f28660e.mo22434a().mo22443c());
        return c6204a;
    }

    /* JADX INFO: renamed from: c */
    private void m31782c(C6204a c6204a, String str, String str2) {
        if (str2 != null) {
            c6204a.m30920d(str, str2);
        }
    }

    /* JADX INFO: renamed from: e */
    private JSONObject m31783e(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e9) {
            this.f28625c.m13763l("Failed to parse settings JSON from " + this.f28623a, e9);
            this.f28625c.m13762k("Settings response " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    private Map m31784f(C6493k c6493k) {
        HashMap map = new HashMap();
        map.put("build_version", c6493k.f28663h);
        map.put("display_version", c6493k.f28662g);
        map.put("source", Integer.toString(c6493k.f28664i));
        String str = c6493k.f28661f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    @Override // p332j5.InterfaceC6494l
    /* JADX INFO: renamed from: a */
    public JSONObject mo31785a(C6493k c6493k, boolean z8) {
        C4355i.m22782d();
        if (!z8) {
            throw new RuntimeException("An invalid data collection token was used.");
        }
        try {
            Map mapM31784f = m31784f(c6493k);
            C6204a c6204aM31781b = m31781b(m31786d(mapM31784f), c6493k);
            this.f28625c.m13754b("Requesting settings from " + this.f28623a);
            this.f28625c.m13760i("Settings query params were: " + mapM31784f);
            return m31787g(c6204aM31781b.m30919c());
        } catch (IOException e9) {
            this.f28625c.m13757e("Settings request failed.", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    protected C6204a m31786d(Map map) {
        return this.f28624b.m30921a(this.f28623a, map).m30920d("User-Agent", "Crashlytics Android SDK/" + C4255A.m22353n()).m30920d("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
    }

    /* JADX INFO: renamed from: g */
    JSONObject m31787g(C6206c c6206c) {
        int iM30923b = c6206c.m30923b();
        this.f28625c.m13760i("Settings response code was: " + iM30923b);
        if (m31788h(iM30923b)) {
            return m31783e(c6206c.m30922a());
        }
        this.f28625c.m13756d("Settings request failed; (status: " + iM30923b + ") from " + this.f28623a);
        return null;
    }

    /* JADX INFO: renamed from: h */
    boolean m31788h(int i8) {
        return i8 == 200 || i8 == 201 || i8 == 202 || i8 == 203;
    }

    C6485c(String str, C6205b c6205b, C2969g c2969g) {
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.f28625c = c2969g;
        this.f28624b = c6205b;
        this.f28623a = str;
    }
}
