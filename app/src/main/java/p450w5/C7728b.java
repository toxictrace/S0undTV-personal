package p450w5;

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONException;
import org.json.JSONObject;
import p149Q4.C2178f;

/* JADX INFO: renamed from: w5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7728b {

    /* JADX INFO: renamed from: c */
    private static final String[] f33294c = {"*", "FCM", "GCM", ""};

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f33295a;

    /* JADX INFO: renamed from: b */
    private final String f33296b;

    public C7728b(C2178f c2178f) {
        this.f33295a = c2178f.m10307k().getSharedPreferences("com.google.android.gms.appid", 0);
        this.f33296b = m35594b(c2178f);
    }

    /* JADX INFO: renamed from: a */
    private String m35593a(String str, String str2) {
        return "|T|" + str + "|" + str2;
    }

    /* JADX INFO: renamed from: b */
    private static String m35594b(C2178f c2178f) {
        String strM10324d = c2178f.m10309n().m10324d();
        if (strM10324d != null) {
            return strM10324d;
        }
        String strM10323c = c2178f.m10309n().m10323c();
        if (!strM10323c.startsWith("1:") && !strM10323c.startsWith("2:")) {
            return strM10323c;
        }
        String[] strArrSplit = strM10323c.split(":");
        if (strArrSplit.length != 4) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: c */
    private static String m35595c(PublicKey publicKey) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
            bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & 255);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private String m35596d(String str) {
        try {
            return new JSONObject(str).getString("token");
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private PublicKey m35597e(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 8)));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e9) {
            Log.w("ContentValues", "Invalid key stored " + e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private String m35598g() {
        String string;
        synchronized (this.f33295a) {
            string = this.f33295a.getString("|S|id", null);
        }
        return string;
    }

    /* JADX INFO: renamed from: h */
    private String m35599h() {
        synchronized (this.f33295a) {
            try {
                String string = this.f33295a.getString("|S||P|", null);
                if (string == null) {
                    return null;
                }
                PublicKey publicKeyM35597e = m35597e(string);
                if (publicKeyM35597e == null) {
                    return null;
                }
                return m35595c(publicKeyM35597e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public String m35600f() {
        synchronized (this.f33295a) {
            try {
                String strM35598g = m35598g();
                if (strM35598g != null) {
                    return strM35598g;
                }
                return m35599h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public String m35601i() {
        synchronized (this.f33295a) {
            try {
                for (String str : f33294c) {
                    String string = this.f33295a.getString(m35593a(this.f33296b, str), null);
                    if (string != null && !string.isEmpty()) {
                        if (string.startsWith("{")) {
                            string = m35596d(string);
                        }
                        return string;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
