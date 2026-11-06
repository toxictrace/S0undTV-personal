package p108M;

import android.util.Base64;
import java.util.List;
import p126O.AbstractC1770h;

/* JADX INFO: renamed from: M.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1588f {

    /* JADX INFO: renamed from: a */
    private final String f6838a;

    /* JADX INFO: renamed from: b */
    private final String f6839b;

    /* JADX INFO: renamed from: c */
    private final String f6840c;

    /* JADX INFO: renamed from: d */
    private final List f6841d;

    /* JADX INFO: renamed from: e */
    private final int f6842e;

    /* JADX INFO: renamed from: f */
    private final String f6843f;

    /* JADX INFO: renamed from: g */
    private final String f6844g;

    /* JADX INFO: renamed from: h */
    private final String f6845h;

    public C1588f(String str, String str2, String str3, List list) {
        this(str, str2, str3, list, null, null);
    }

    /* JADX INFO: renamed from: a */
    private String m7427a(String str, String str2, String str3, String str4, String str5) {
        return str + "-" + str2 + "-" + str3 + "-" + str4 + "-" + str5;
    }

    /* JADX INFO: renamed from: b */
    public List m7428b() {
        return this.f6841d;
    }

    /* JADX INFO: renamed from: c */
    public int m7429c() {
        return this.f6842e;
    }

    /* JADX INFO: renamed from: d */
    String m7430d() {
        return this.f6845h;
    }

    /* JADX INFO: renamed from: e */
    public String m7431e() {
        return this.f6838a;
    }

    /* JADX INFO: renamed from: f */
    public String m7432f() {
        return this.f6839b;
    }

    /* JADX INFO: renamed from: g */
    public String m7433g() {
        return this.f6840c;
    }

    /* JADX INFO: renamed from: h */
    public String m7434h() {
        return this.f6843f;
    }

    /* JADX INFO: renamed from: i */
    public String m7435i() {
        return this.f6844g;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f6838a + ", mProviderPackage: " + this.f6839b + ", mQuery: " + this.f6840c + ", mSystemFont: " + this.f6843f + ", mVariationSettings: " + this.f6844g + ", mCertificates:");
        for (int i8 = 0; i8 < this.f6841d.size(); i8++) {
            sb.append(" [");
            List list = (List) this.f6841d.get(i8);
            for (int i9 = 0; i9 < list.size(); i9++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list.get(i9), 0));
                sb.append("\"");
            }
            sb.append(" ]");
        }
        sb.append("}");
        sb.append("mCertificatesArray: " + this.f6842e);
        return sb.toString();
    }

    public C1588f(String str, String str2, String str3, List list, String str4, String str5) {
        this.f6838a = (String) AbstractC1770h.m8443g(str);
        this.f6839b = (String) AbstractC1770h.m8443g(str2);
        this.f6840c = (String) AbstractC1770h.m8443g(str3);
        this.f6841d = (List) AbstractC1770h.m8443g(list);
        this.f6842e = 0;
        this.f6843f = str4;
        this.f6844g = str5;
        this.f6845h = m7427a(str, str2, str3, str4, str5);
    }
}
