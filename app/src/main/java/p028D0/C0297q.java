package p028D0;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: D0.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0297q extends AbstractC0282b {

    /* JADX INFO: renamed from: e */
    private RandomAccessFile f1152e;

    /* JADX INFO: renamed from: f */
    private Uri f1153f;

    /* JADX INFO: renamed from: g */
    private long f1154g;

    /* JADX INFO: renamed from: h */
    private boolean f1155h;

    /* JADX INFO: renamed from: D0.q$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a extends C0288h {
        public a(Throwable th, int i8) {
            super(th, i8);
        }

        public a(String str, Throwable th, int i8) {
            super(str, th, i8);
        }
    }

    public C0297q() {
        super(false);
    }

    /* JADX INFO: renamed from: u */
    private static RandomAccessFile m1278u(Uri uri) throws a {
        try {
            return new RandomAccessFile((String) AbstractC1315o.m5662p(uri.getPath()), "r");
        } catch (FileNotFoundException e9) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new a(e9, ((e9.getCause() instanceof ErrnoException) && ((ErrnoException) e9.getCause()).errno == OsConstants.EACCES) ? 2006 : 2005);
            }
            throw new a(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e9, 1004);
        } catch (SecurityException e10) {
            throw new a(e10, 2006);
        } catch (RuntimeException e11) {
            throw new a(e11, 2000);
        }
    }

    @Override // p028D0.InterfaceC0287g
    public void close() {
        this.f1153f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f1152e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f1152e = null;
                if (this.f1155h) {
                    this.f1155h = false;
                    m1225r();
                }
            } catch (IOException e9) {
                throw new a(e9, 2000);
            }
        } catch (Throwable th) {
            this.f1152e = null;
            if (this.f1155h) {
                this.f1155h = false;
                m1225r();
            }
            throw th;
        }
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: m */
    public Uri mo1220m() {
        return this.f1153f;
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: o */
    public long mo1221o(C0291k c0291k) throws a {
        Uri uri = c0291k.f1091a;
        this.f1153f = uri;
        m1226s(c0291k);
        RandomAccessFile randomAccessFileM1278u = m1278u(uri);
        this.f1152e = randomAccessFileM1278u;
        try {
            randomAccessFileM1278u.seek(c0291k.f1097g);
            long length = c0291k.f1098h;
            if (length == -1) {
                length = this.f1152e.length() - c0291k.f1097g;
            }
            this.f1154g = length;
            if (length < 0) {
                throw new a(null, null, 2008);
            }
            this.f1155h = true;
            m1227t(c0291k);
            return this.f1154g;
        } catch (IOException e9) {
            throw new a(e9, 2000);
        }
    }

    @Override // p463y0.InterfaceC7880o
    public int read(byte[] bArr, int i8, int i9) throws a {
        if (i9 == 0) {
            return 0;
        }
        if (this.f1154g == 0) {
            return -1;
        }
        try {
            int i10 = ((RandomAccessFile) AbstractC0144e0.m396i(this.f1152e)).read(bArr, i8, (int) Math.min(this.f1154g, i9));
            if (i10 > 0) {
                this.f1154g -= (long) i10;
                m1224q(i10);
            }
            return i10;
        } catch (IOException e9) {
            throw new a(e9, 2000);
        }
    }
}
