package p273d5;

import org.json.JSONObject;
import p283e5.AbstractC5992F;
import p377o5.InterfaceC6790a;
import p396q5.C6964d;

/* JADX INFO: renamed from: d5.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5878j {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC6790a f26345a = new C6964d().m32976j(C5869a.f26296a).m32975i();

    /* JADX INFO: renamed from: a */
    static AbstractC5878j m29513a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        return m29514b(jSONObject.getString("rolloutId"), jSONObject.getString("parameterKey"), jSONObject.getString("parameterValue"), jSONObject.getString("variantId"), jSONObject.getLong("templateVersion"));
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC5878j m29514b(String str, String str2, String str3, String str4, long j8) {
        return new C5870b(str, str2, m29515i(str3), str4, j8);
    }

    /* JADX INFO: renamed from: i */
    private static String m29515i(String str) {
        return str.length() > 256 ? str.substring(0, 256) : str;
    }

    /* JADX INFO: renamed from: c */
    public abstract String mo29438c();

    /* JADX INFO: renamed from: d */
    public abstract String mo29439d();

    /* JADX INFO: renamed from: e */
    public abstract String mo29440e();

    /* JADX INFO: renamed from: f */
    public abstract long mo29441f();

    /* JADX INFO: renamed from: g */
    public abstract String mo29442g();

    /* JADX INFO: renamed from: h */
    public AbstractC5992F.e.d.AbstractC8130e m29516h() {
        return AbstractC5992F.e.d.AbstractC8130e.m30336a().mo30344d(AbstractC5992F.e.d.AbstractC8130e.b.m30346a().mo30351c(mo29442g()).mo30350b(mo29440e()).mo30349a()).mo30342b(mo29438c()).mo30343c(mo29439d()).mo30345e(mo29441f()).mo30341a();
    }
}
