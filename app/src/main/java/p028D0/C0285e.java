package p028D0;

import android.net.Uri;
import android.util.Base64;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p463y0.C7849G;

/* JADX INFO: renamed from: D0.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0285e extends AbstractC0282b {

    /* JADX INFO: renamed from: e */
    private C0291k f1080e;

    /* JADX INFO: renamed from: f */
    private byte[] f1081f;

    /* JADX INFO: renamed from: g */
    private int f1082g;

    /* JADX INFO: renamed from: h */
    private int f1083h;

    public C0285e() {
        super(false);
    }

    @Override // p028D0.InterfaceC0287g
    public void close() {
        if (this.f1081f != null) {
            this.f1081f = null;
            m1225r();
        }
        this.f1080e = null;
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: m */
    public Uri mo1220m() {
        C0291k c0291k = this.f1080e;
        if (c0291k != null) {
            return c0291k.f1091a;
        }
        return null;
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: o */
    public long mo1221o(C0291k c0291k) throws C7849G, C0288h {
        m1226s(c0291k);
        this.f1080e = c0291k;
        Uri uriNormalizeScheme = c0291k.f1091a.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        AbstractC1315o.m5657k("data".equals(scheme), "Unsupported scheme: %s", scheme);
        String[] strArrM428s1 = AbstractC0144e0.m428s1(uriNormalizeScheme.getSchemeSpecificPart(), ",");
        if (strArrM428s1.length != 2) {
            throw C7849G.m36771b("Unexpected URI format: " + uriNormalizeScheme, null);
        }
        String str = strArrM428s1[1];
        if (strArrM428s1[0].contains(";base64")) {
            try {
                this.f1081f = Base64.decode(str, 0);
            } catch (IllegalArgumentException e9) {
                throw C7849G.m36771b("Error while parsing Base64 encoded string: " + str, e9);
            }
        } else {
            this.f1081f = AbstractC0144e0.m319A0(URLDecoder.decode(str, StandardCharsets.US_ASCII.name()));
        }
        long j8 = c0291k.f1097g;
        byte[] bArr = this.f1081f;
        if (j8 > bArr.length) {
            this.f1081f = null;
            throw new C0288h(2008);
        }
        int i8 = (int) j8;
        this.f1082g = i8;
        int length = bArr.length - i8;
        this.f1083h = length;
        long j9 = c0291k.f1098h;
        if (j9 != -1) {
            this.f1083h = (int) Math.min(length, j9);
        }
        m1227t(c0291k);
        long j10 = c0291k.f1098h;
        return j10 != -1 ? j10 : this.f1083h;
    }

    @Override // p463y0.InterfaceC7880o
    public int read(byte[] bArr, int i8, int i9) {
        if (i9 == 0) {
            return 0;
        }
        int i10 = this.f1083h;
        if (i10 == 0) {
            return -1;
        }
        int iMin = Math.min(i9, i10);
        System.arraycopy(AbstractC0144e0.m396i(this.f1081f), this.f1082g, bArr, i8, iMin);
        this.f1082g += iMin;
        this.f1083h -= iMin;
        m1224q(iMin);
        return iMin;
    }
}
