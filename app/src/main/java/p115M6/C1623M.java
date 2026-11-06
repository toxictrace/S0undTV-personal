package p115M6;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.C4032f;
import com.google.gson.C5675j;

/* JADX INFO: renamed from: M6.M */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C1623M {

    /* JADX INFO: renamed from: a */
    private String f6989a;

    /* JADX INFO: renamed from: b */
    private String f6990b;

    /* JADX INFO: renamed from: c */
    private String f6991c;

    /* JADX INFO: renamed from: d */
    private String f6992d;

    /* JADX INFO: renamed from: e */
    private String f6993e;

    /* JADX INFO: renamed from: f */
    private boolean f6994f;

    public C1623M(Context context, C5675j c5675j) {
        this.f6989a = null;
        this.f6990b = null;
        this.f6991c = "";
        this.f6992d = "";
        this.f6993e = "";
        this.f6994f = false;
        try {
            m7635i(c5675j);
            m7634h(context);
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m7632a(Context context) {
        try {
            C5675j c5675jM7641a = AbstractC1624N.m7641a(context);
            if (c5675jM7641a != null) {
                AbstractC1640c.f7067Q = new C1623M(context, c5675jM7641a);
            } else {
                AbstractC1640c.f7067Q = m7633e(context);
            }
            AbstractC1640c.f7067Q.m7639f();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: e */
    public static C1623M m7633e(Context context) {
        return new C1623M(context);
    }

    /* JADX INFO: renamed from: h */
    private void m7634h(Context context) {
        if (context == null) {
            return;
        }
        try {
            SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(context);
            if (sharedPreferencesM20542c != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesM20542c.edit();
                editorEdit.putString("pref_stream_token", this.f6989a);
                editorEdit.putString("pref_stream_platform", this.f6991c);
                editorEdit.putString("pref_stream_playerbackend", this.f6992d);
                editorEdit.putString("pref_stream_playertype", this.f6993e);
                editorEdit.apply();
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m7635i(C5675j c5675j) {
        try {
            this.f6991c = c5675j.m28317B("platform").mo28179r();
            this.f6992d = c5675j.m28317B("playerBackend").mo28179r();
            this.f6993e = c5675j.m28317B("playerType").mo28179r();
            this.f6989a = c5675j.m28317B("hash_public2").mo28179r();
            this.f6994f = true;
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: b */
    public String m7636b() {
        return this.f6991c;
    }

    /* JADX INFO: renamed from: c */
    public String m7637c() {
        return this.f6992d;
    }

    /* JADX INFO: renamed from: d */
    public String m7638d() {
        return this.f6993e;
    }

    /* JADX INFO: renamed from: f */
    public String m7639f() {
        String str = this.f6989a;
        if (str != null && this.f6990b == null) {
            this.f6990b = AbstractC1636a.m7698a(str);
        }
        return this.f6990b;
    }

    /* JADX INFO: renamed from: g */
    public boolean m7640g() {
        return this.f6994f;
    }

    public C1623M(Context context) {
        this.f6989a = null;
        this.f6990b = null;
        this.f6991c = "";
        this.f6992d = "";
        this.f6993e = "";
        this.f6994f = false;
        try {
            SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(context);
            if (sharedPreferencesM20542c != null) {
                this.f6989a = sharedPreferencesM20542c.getString("pref_stream_token", "");
                this.f6991c = sharedPreferencesM20542c.getString("pref_stream_platform", "android");
                this.f6992d = sharedPreferencesM20542c.getString("pref_stream_playerbackend", "mediaplayer");
                this.f6993e = sharedPreferencesM20542c.getString("pref_stream_playertype", "mobile");
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }
}
