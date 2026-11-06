package p028D0;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: D0.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0281a extends AbstractC0282b {

    /* JADX INFO: renamed from: e */
    private final AssetManager f1065e;

    /* JADX INFO: renamed from: f */
    private Uri f1066f;

    /* JADX INFO: renamed from: g */
    private InputStream f1067g;

    /* JADX INFO: renamed from: h */
    private long f1068h;

    /* JADX INFO: renamed from: i */
    private boolean f1069i;

    /* JADX INFO: renamed from: D0.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends C0288h {
        public a(Throwable th, int i8) {
            super(th, i8);
        }
    }

    public C0281a(Context context) {
        super(false);
        this.f1065e = context.getAssets();
    }

    @Override // p028D0.InterfaceC0287g
    public void close() {
        this.f1066f = null;
        try {
            try {
                InputStream inputStream = this.f1067g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f1067g = null;
                if (this.f1069i) {
                    this.f1069i = false;
                    m1225r();
                }
            } catch (IOException e9) {
                throw new a(e9, 2000);
            }
        } catch (Throwable th) {
            this.f1067g = null;
            if (this.f1069i) {
                this.f1069i = false;
                m1225r();
            }
            throw th;
        }
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: m */
    public Uri mo1220m() {
        return this.f1066f;
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: o */
    public long mo1221o(C0291k c0291k) throws a {
        try {
            Uri uri = c0291k.f1091a;
            this.f1066f = uri;
            String strSubstring = (String) AbstractC1315o.m5662p(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            m1226s(c0291k);
            InputStream inputStreamOpen = this.f1065e.open(strSubstring, 1);
            this.f1067g = inputStreamOpen;
            if (inputStreamOpen.skip(c0291k.f1097g) < c0291k.f1097g) {
                throw new a(null, 2008);
            }
            long j8 = c0291k.f1098h;
            if (j8 != -1) {
                this.f1068h = j8;
            } else {
                long jAvailable = this.f1067g.available();
                this.f1068h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.f1068h = -1L;
                }
            }
            this.f1069i = true;
            m1227t(c0291k);
            return this.f1068h;
        } catch (a e9) {
            throw e9;
        } catch (IOException e10) {
            throw new a(e10, e10 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // p463y0.InterfaceC7880o
    public int read(byte[] bArr, int i8, int i9) throws a {
        if (i9 == 0) {
            return 0;
        }
        long j8 = this.f1068h;
        if (j8 == 0) {
            return -1;
        }
        if (j8 != -1) {
            try {
                i9 = (int) Math.min(j8, i9);
            } catch (IOException e9) {
                throw new a(e9, 2000);
            }
        }
        int i10 = ((InputStream) AbstractC0144e0.m396i(this.f1067g)).read(bArr, i8, i9);
        if (i10 == -1) {
            return -1;
        }
        long j9 = this.f1068h;
        if (j9 != -1) {
            this.f1068h = j9 - ((long) i10);
        }
        m1224q(i10);
        return i10;
    }
}
