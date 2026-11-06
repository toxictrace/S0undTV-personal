package p210X2;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;
import p156R2.InterfaceC2253f;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: X2.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2801h implements InterfaceC2253f {

    /* JADX INFO: renamed from: b */
    private final InterfaceC2802i f11760b;

    /* JADX INFO: renamed from: c */
    private final URL f11761c;

    /* JADX INFO: renamed from: d */
    private final String f11762d;

    /* JADX INFO: renamed from: e */
    private String f11763e;

    /* JADX INFO: renamed from: f */
    private URL f11764f;

    /* JADX INFO: renamed from: g */
    private volatile byte[] f11765g;

    /* JADX INFO: renamed from: h */
    private int f11766h;

    public C2801h(URL url) {
        this(url, InterfaceC2802i.f11768b);
    }

    /* JADX INFO: renamed from: d */
    private byte[] m13249d() {
        if (this.f11765g == null) {
            this.f11765g = m13252c().getBytes(InterfaceC2253f.f9565a);
        }
        return this.f11765g;
    }

    /* JADX INFO: renamed from: f */
    private String m13250f() {
        if (TextUtils.isEmpty(this.f11763e)) {
            String string = this.f11762d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) AbstractC6725k.m32302e(this.f11761c)).toString();
            }
            this.f11763e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$[]");
        }
        return this.f11763e;
    }

    /* JADX INFO: renamed from: g */
    private URL m13251g() {
        if (this.f11764f == null) {
            this.f11764f = new URL(m13250f());
        }
        return this.f11764f;
    }

    @Override // p156R2.InterfaceC2253f
    /* JADX INFO: renamed from: b */
    public void mo9456b(MessageDigest messageDigest) {
        messageDigest.update(m13249d());
    }

    /* JADX INFO: renamed from: c */
    public String m13252c() {
        String str = this.f11762d;
        return str != null ? str : ((URL) AbstractC6725k.m32302e(this.f11761c)).toString();
    }

    /* JADX INFO: renamed from: e */
    public Map m13253e() {
        return this.f11760b.mo13255a();
    }

    @Override // p156R2.InterfaceC2253f
    public boolean equals(Object obj) {
        if (obj instanceof C2801h) {
            C2801h c2801h = (C2801h) obj;
            if (m13252c().equals(c2801h.m13252c()) && this.f11760b.equals(c2801h.f11760b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public URL m13254h() {
        return m13251g();
    }

    @Override // p156R2.InterfaceC2253f
    public int hashCode() {
        if (this.f11766h == 0) {
            int iHashCode = m13252c().hashCode();
            this.f11766h = iHashCode;
            this.f11766h = (iHashCode * 31) + this.f11760b.hashCode();
        }
        return this.f11766h;
    }

    public String toString() {
        return m13252c();
    }

    public C2801h(String str) {
        this(str, InterfaceC2802i.f11768b);
    }

    public C2801h(URL url, InterfaceC2802i interfaceC2802i) {
        this.f11761c = (URL) AbstractC6725k.m32302e(url);
        this.f11762d = null;
        this.f11760b = (InterfaceC2802i) AbstractC6725k.m32302e(interfaceC2802i);
    }

    public C2801h(String str, InterfaceC2802i interfaceC2802i) {
        this.f11761c = null;
        this.f11762d = AbstractC6725k.m32300c(str);
        this.f11760b = (InterfaceC2802i) AbstractC6725k.m32302e(interfaceC2802i);
    }
}
