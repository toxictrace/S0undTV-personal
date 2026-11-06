package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.util.C4473h;
import com.google.android.gms.common.util.InterfaceC4470e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p239a4.AbstractC3261n;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class GoogleSignInAccount extends AbstractC4252a implements ReflectedParcelable {

    /* JADX INFO: renamed from: n */
    final int f20850n;

    /* JADX INFO: renamed from: o */
    private final String f20851o;

    /* JADX INFO: renamed from: p */
    private final String f20852p;

    /* JADX INFO: renamed from: q */
    private final String f20853q;

    /* JADX INFO: renamed from: r */
    private final String f20854r;

    /* JADX INFO: renamed from: s */
    private final Uri f20855s;

    /* JADX INFO: renamed from: t */
    private String f20856t;

    /* JADX INFO: renamed from: u */
    private final long f20857u;

    /* JADX INFO: renamed from: v */
    private final String f20858v;

    /* JADX INFO: renamed from: w */
    final List f20859w;

    /* JADX INFO: renamed from: x */
    private final String f20860x;

    /* JADX INFO: renamed from: y */
    private final String f20861y;

    /* JADX INFO: renamed from: z */
    private final Set f20862z = new HashSet();
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new C4463a();

    /* JADX INFO: renamed from: A */
    public static final InterfaceC4470e f20849A = C4473h.m23448d();

    GoogleSignInAccount(int i8, String str, String str2, String str3, String str4, Uri uri, String str5, long j8, String str6, List list, String str7, String str8) {
        this.f20850n = i8;
        this.f20851o = str;
        this.f20852p = str2;
        this.f20853q = str3;
        this.f20854r = str4;
        this.f20855s = uri;
        this.f20856t = str5;
        this.f20857u = j8;
        this.f20858v = str6;
        this.f20859w = list;
        this.f20860x = str7;
        this.f20861y = str8;
    }

    /* JADX INFO: renamed from: w */
    public static GoogleSignInAccount m23418w(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l8, String str7, Set set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, l8.longValue(), AbstractC3261n.m14637d(str7), new ArrayList((Collection) AbstractC3261n.m14643j(set)), str5, str6);
    }

    /* JADX INFO: renamed from: x */
    public static GoogleSignInAccount m23419x(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j8 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i8 = 0; i8 < length; i8++) {
            hashSet.add(new Scope(jSONArray.getString(i8)));
        }
        GoogleSignInAccount googleSignInAccountM23418w = m23418w(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, uri, Long.valueOf(j8), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        googleSignInAccountM23418w.f20856t = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccountM23418w;
    }

    /* JADX INFO: renamed from: d */
    public String m23420d() {
        return this.f20854r;
    }

    /* JADX INFO: renamed from: e */
    public String m23421e() {
        return this.f20853q;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.f20858v.equals(this.f20858v) && googleSignInAccount.m23427u().equals(m23427u());
    }

    public int hashCode() {
        return ((this.f20858v.hashCode() + 527) * 31) + m23427u().hashCode();
    }

    /* JADX INFO: renamed from: l */
    public String m23422l() {
        return this.f20861y;
    }

    /* JADX INFO: renamed from: m */
    public String m23423m() {
        return this.f20860x;
    }

    /* JADX INFO: renamed from: n */
    public String m23424n() {
        return this.f20851o;
    }

    /* JADX INFO: renamed from: o */
    public String m23425o() {
        return this.f20852p;
    }

    /* JADX INFO: renamed from: r */
    public Uri m23426r() {
        return this.f20855s;
    }

    /* JADX INFO: renamed from: u */
    public Set m23427u() {
        HashSet hashSet = new HashSet(this.f20859w);
        hashSet.addAll(this.f20862z);
        return hashSet;
    }

    /* JADX INFO: renamed from: v */
    public String m23428v() {
        return this.f20856t;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i8) {
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22328j(parcel, 1, this.f20850n);
        AbstractC4254c.m22334p(parcel, 2, m23424n(), false);
        AbstractC4254c.m22334p(parcel, 3, m23425o(), false);
        AbstractC4254c.m22334p(parcel, 4, m23421e(), false);
        AbstractC4254c.m22334p(parcel, 5, m23420d(), false);
        AbstractC4254c.m22333o(parcel, 6, m23426r(), i8, false);
        AbstractC4254c.m22334p(parcel, 7, m23428v(), false);
        AbstractC4254c.m22331m(parcel, 8, this.f20857u);
        AbstractC4254c.m22334p(parcel, 9, this.f20858v, false);
        AbstractC4254c.m22337s(parcel, 10, this.f20859w, false);
        AbstractC4254c.m22334p(parcel, 11, m23423m(), false);
        AbstractC4254c.m22334p(parcel, 12, m23422l(), false);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }
}
