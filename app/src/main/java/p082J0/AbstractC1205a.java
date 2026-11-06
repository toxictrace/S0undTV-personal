package p082J0;

import android.os.Build;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;

/* JADX INFO: renamed from: J0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1205a {
    /* JADX INFO: renamed from: a */
    public static byte[] m5302a(byte[] bArr) {
        return Build.VERSION.SDK_INT >= 27 ? bArr : AbstractC0144e0.m319A0(m5304c(AbstractC0144e0.m334H(bArr)));
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m5303b(byte[] bArr) {
        if (Build.VERSION.SDK_INT >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(AbstractC0144e0.m334H(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i8 = 0; i8 < jSONArray.length(); i8++) {
                if (i8 != 0) {
                    sb.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i8);
                sb.append("{\"k\":\"");
                sb.append(m5305d(jSONObject2.getString("k")));
                sb.append("\",\"kid\":\"");
                sb.append(m5305d(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return AbstractC0144e0.m319A0(sb.toString());
        } catch (JSONException e9) {
            AbstractC0172u.m609d("ClearKeyUtil", "Failed to adjust response data: " + AbstractC0144e0.m334H(bArr), e9);
            return bArr;
        }
    }

    /* JADX INFO: renamed from: c */
    private static String m5304c(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    /* JADX INFO: renamed from: d */
    private static String m5305d(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
