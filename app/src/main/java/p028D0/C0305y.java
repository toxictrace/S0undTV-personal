package p028D0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.List;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: D0.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0305y extends AbstractC0282b {

    /* JADX INFO: renamed from: e */
    private final Context f1167e;

    /* JADX INFO: renamed from: f */
    private C0291k f1168f;

    /* JADX INFO: renamed from: g */
    private AssetFileDescriptor f1169g;

    /* JADX INFO: renamed from: h */
    private InputStream f1170h;

    /* JADX INFO: renamed from: i */
    private long f1171i;

    /* JADX INFO: renamed from: j */
    private boolean f1172j;

    /* JADX INFO: renamed from: D0.y$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a extends C0288h {
        public a(String str) {
            super(str, null, 2000);
        }

        public a(String str, Throwable th, int i8) {
            super(str, th, i8);
        }
    }

    public C0305y(Context context) {
        super(false);
        this.f1167e = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i8) {
        return Uri.parse("rawresource:///" + i8);
    }

    /* JADX INFO: renamed from: u */
    private static AssetFileDescriptor m1286u(Context context, C0291k c0291k) throws a {
        Resources resourcesForApplication;
        int identifier;
        Uri uriNormalizeScheme = c0291k.f1091a.normalizeScheme();
        if (TextUtils.equals("rawresource", uriNormalizeScheme.getScheme())) {
            resourcesForApplication = context.getResources();
            List<String> pathSegments = uriNormalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new a("rawresource:// URI must have exactly one path element, found " + pathSegments.size());
            }
            identifier = m1287v(pathSegments.get(0));
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                throw new a("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only android.resource is supported.", null, 1004);
            }
            String strSubstring = (String) AbstractC1315o.m5662p(uriNormalizeScheme.getPath());
            if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager.NameNotFoundException e9) {
                    throw new a("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e9, 2005);
                }
            }
            if (strSubstring.matches("\\d+")) {
                identifier = m1287v(strSubstring);
            } else {
                identifier = resourcesForApplication.getIdentifier(packageName + ":" + strSubstring, "raw", null);
                if (identifier == 0) {
                    throw new a("Resource not found.", null, 2005);
                }
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resourcesForApplication.openRawResourceFd(identifier);
            if (assetFileDescriptorOpenRawResourceFd != null) {
                return assetFileDescriptorOpenRawResourceFd;
            }
            throw new a("Resource is compressed: " + uriNormalizeScheme, null, 2000);
        } catch (Resources.NotFoundException e10) {
            throw new a(null, e10, 2005);
        }
    }

    /* JADX INFO: renamed from: v */
    private static int m1287v(String str) throws a {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new a("Resource identifier must be an integer.", null, 1004);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // p028D0.InterfaceC0287g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void close() {
        /*
            r5 = this;
            r0 = 0
            r5.f1168f = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.InputStream r3 = r5.f1170h     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
            if (r3 == 0) goto L12
            r3.close()     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
            goto L12
        Le:
            r3 = move-exception
            goto L44
        L10:
            r3 = move-exception
            goto L3e
        L12:
            r5.f1170h = r0
            android.content.res.AssetFileDescriptor r3 = r5.f1169g     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            if (r3 == 0) goto L20
            r3.close()     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
            goto L20
        L1c:
            r1 = move-exception
            goto L32
        L1e:
            r3 = move-exception
            goto L2c
        L20:
            r5.f1169g = r0
            boolean r0 = r5.f1172j
            if (r0 == 0) goto L2b
            r5.f1172j = r2
            r5.m1225r()
        L2b:
            return
        L2c:
            D0.y$a r4 = new D0.y$a     // Catch: java.lang.Throwable -> L1c
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> L1c
            throw r4     // Catch: java.lang.Throwable -> L1c
        L32:
            r5.f1169g = r0
            boolean r0 = r5.f1172j
            if (r0 == 0) goto L3d
            r5.f1172j = r2
            r5.m1225r()
        L3d:
            throw r1
        L3e:
            D0.y$a r4 = new D0.y$a     // Catch: java.lang.Throwable -> Le
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> Le
            throw r4     // Catch: java.lang.Throwable -> Le
        L44:
            r5.f1170h = r0
            android.content.res.AssetFileDescriptor r4 = r5.f1169g     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            if (r4 == 0) goto L52
            r4.close()     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
            goto L52
        L4e:
            r1 = move-exception
            goto L64
        L50:
            r3 = move-exception
            goto L5e
        L52:
            r5.f1169g = r0
            boolean r0 = r5.f1172j
            if (r0 == 0) goto L5d
            r5.f1172j = r2
            r5.m1225r()
        L5d:
            throw r3
        L5e:
            D0.y$a r4 = new D0.y$a     // Catch: java.lang.Throwable -> L4e
            r4.<init>(r0, r3, r1)     // Catch: java.lang.Throwable -> L4e
            throw r4     // Catch: java.lang.Throwable -> L4e
        L64:
            r5.f1169g = r0
            boolean r0 = r5.f1172j
            if (r0 == 0) goto L6f
            r5.f1172j = r2
            r5.m1225r()
        L6f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p028D0.C0305y.close():void");
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: m */
    public Uri mo1220m() {
        C0291k c0291k = this.f1168f;
        if (c0291k != null) {
            return c0291k.f1091a;
        }
        return null;
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: o */
    public long mo1221o(C0291k c0291k) throws a {
        this.f1168f = c0291k;
        m1226s(c0291k);
        AssetFileDescriptor assetFileDescriptorM1286u = m1286u(this.f1167e, c0291k);
        this.f1169g = assetFileDescriptorM1286u;
        long length = assetFileDescriptorM1286u.getLength();
        FileInputStream fileInputStream = new FileInputStream(this.f1169g.getFileDescriptor());
        this.f1170h = fileInputStream;
        if (length != -1) {
            try {
                if (c0291k.f1097g > length) {
                    throw new a(null, null, 2008);
                }
            } catch (a e9) {
                throw e9;
            } catch (IOException e10) {
                throw new a(null, e10, 2000);
            }
        }
        long startOffset = this.f1169g.getStartOffset();
        long jSkip = fileInputStream.skip(c0291k.f1097g + startOffset) - startOffset;
        if (jSkip != c0291k.f1097g) {
            throw new a(null, null, 2008);
        }
        if (length == -1) {
            FileChannel channel = fileInputStream.getChannel();
            if (channel.size() == 0) {
                this.f1171i = -1L;
            } else {
                long size = channel.size() - channel.position();
                this.f1171i = size;
                if (size < 0) {
                    throw new a(null, null, 2008);
                }
            }
        } else {
            long j8 = length - jSkip;
            this.f1171i = j8;
            if (j8 < 0) {
                throw new C0288h(2008);
            }
        }
        long jMin = c0291k.f1098h;
        if (jMin != -1) {
            long j9 = this.f1171i;
            if (j9 != -1) {
                jMin = Math.min(j9, jMin);
            }
            this.f1171i = jMin;
        }
        this.f1172j = true;
        m1227t(c0291k);
        long j10 = c0291k.f1098h;
        return j10 != -1 ? j10 : this.f1171i;
    }

    @Override // p463y0.InterfaceC7880o
    public int read(byte[] bArr, int i8, int i9) throws a {
        if (i9 == 0) {
            return 0;
        }
        long j8 = this.f1171i;
        if (j8 == 0) {
            return -1;
        }
        if (j8 != -1) {
            try {
                i9 = (int) Math.min(j8, i9);
            } catch (IOException e9) {
                throw new a(null, e9, 2000);
            }
        }
        int i10 = ((InputStream) AbstractC0144e0.m396i(this.f1170h)).read(bArr, i8, i9);
        if (i10 == -1) {
            if (this.f1171i == -1) {
                return -1;
            }
            throw new a("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        long j9 = this.f1171i;
        if (j9 != -1) {
            this.f1171i = j9 - ((long) i10);
        }
        m1224q(i10);
        return i10;
    }
}
