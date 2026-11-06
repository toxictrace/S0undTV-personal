package p024C5;

import android.util.Log;
import com.google.firebase.remoteconfig.internal.C5624f;
import com.google.firebase.remoteconfig.internal.C5625g;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p015B5.C0195i;
import p042E5.AbstractC0412d;
import p042E5.AbstractC0413e;

/* JADX INFO: renamed from: C5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0265a {

    /* JADX INFO: renamed from: a */
    C5624f f1031a;

    /* JADX INFO: renamed from: b */
    C5624f f1032b;

    C0265a(C5624f c5624f, C5624f c5624f2) {
        this.f1031a = c5624f;
        this.f1032b = c5624f2;
    }

    /* JADX INFO: renamed from: a */
    public static C0265a m1119a(C5624f c5624f, C5624f c5624f2) {
        return new C0265a(c5624f, c5624f2);
    }

    /* JADX INFO: renamed from: c */
    private String m1120c(String str) {
        String strM1121d = m1121d(this.f1031a, str);
        if (strM1121d != null) {
            return strM1121d;
        }
        String strM1121d2 = m1121d(this.f1032b, str);
        return strM1121d2 != null ? strM1121d2 : "";
    }

    /* JADX INFO: renamed from: d */
    private static String m1121d(C5624f c5624f, String str) {
        C5625g c5625gM27960f = c5624f.m27960f();
        if (c5625gM27960f == null) {
            return null;
        }
        try {
            return c5625gM27960f.m27973g().getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    AbstractC0413e m1122b(C5625g c5625g) throws C0195i {
        JSONArray jSONArrayM27976j = c5625g.m27976j();
        long jM27977k = c5625g.m27977k();
        HashSet hashSet = new HashSet();
        for (int i8 = 0; i8 < jSONArrayM27976j.length(); i8++) {
            try {
                JSONObject jSONObject = jSONArrayM27976j.getJSONObject(i8);
                String string = jSONObject.getString("rolloutId");
                JSONArray jSONArray = jSONObject.getJSONArray("affectedParameterKeys");
                if (jSONArray.length() > 1) {
                    Log.w("FirebaseRemoteConfig", String.format("Rollout has multiple affected parameter keys.Only the first key will be included in RolloutsState. rolloutId: %s, affectedParameterKeys: %s", string, jSONArray));
                }
                String strOptString = jSONArray.optString(0, "");
                hashSet.add(AbstractC0412d.m1900a().mo1896d(string).mo1898f(jSONObject.getString("variantId")).mo1894b(strOptString).mo1895c(m1120c(strOptString)).mo1897e(jM27977k).mo1893a());
            } catch (JSONException e9) {
                throw new C0195i("Exception parsing rollouts metadata to create RolloutsState.", e9);
            }
        }
        return AbstractC0413e.m1901a(hashSet);
    }
}
