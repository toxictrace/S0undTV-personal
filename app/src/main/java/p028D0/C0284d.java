package p028D0;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Bundle;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.Objects;
import p010B0.AbstractC0144e0;

/* JADX INFO: renamed from: D0.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0284d extends AbstractC0282b {

    /* JADX INFO: renamed from: e */
    private final ContentResolver f1074e;

    /* JADX INFO: renamed from: f */
    private Uri f1075f;

    /* JADX INFO: renamed from: g */
    private AssetFileDescriptor f1076g;

    /* JADX INFO: renamed from: h */
    private FileInputStream f1077h;

    /* JADX INFO: renamed from: i */
    private long f1078i;

    /* JADX INFO: renamed from: j */
    private boolean f1079j;

    /* JADX INFO: renamed from: D0.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a extends C0288h {
        public a(IOException iOException, int i8) {
            super(iOException, i8);
        }
    }

    public C0284d(Context context) {
        super(false);
        this.f1074e = context.getContentResolver();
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
            r5.f1075f = r0
            r1 = 2000(0x7d0, float:2.803E-42)
            r2 = 0
            java.io.FileInputStream r3 = r5.f1077h     // Catch: java.lang.Throwable -> Le java.io.IOException -> L10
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
            r5.f1077h = r0
            android.content.res.AssetFileDescriptor r3 = r5.f1076g     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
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
            r5.f1076g = r0
            boolean r0 = r5.f1079j
            if (r0 == 0) goto L2b
            r5.f1079j = r2
            r5.m1225r()
        L2b:
            return
        L2c:
            D0.d$a r4 = new D0.d$a     // Catch: java.lang.Throwable -> L1c
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> L1c
            throw r4     // Catch: java.lang.Throwable -> L1c
        L32:
            r5.f1076g = r0
            boolean r0 = r5.f1079j
            if (r0 == 0) goto L3d
            r5.f1079j = r2
            r5.m1225r()
        L3d:
            throw r1
        L3e:
            D0.d$a r4 = new D0.d$a     // Catch: java.lang.Throwable -> Le
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> Le
            throw r4     // Catch: java.lang.Throwable -> Le
        L44:
            r5.f1077h = r0
            android.content.res.AssetFileDescriptor r4 = r5.f1076g     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L50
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
            r5.f1076g = r0
            boolean r0 = r5.f1079j
            if (r0 == 0) goto L5d
            r5.f1079j = r2
            r5.m1225r()
        L5d:
            throw r3
        L5e:
            D0.d$a r4 = new D0.d$a     // Catch: java.lang.Throwable -> L4e
            r4.<init>(r3, r1)     // Catch: java.lang.Throwable -> L4e
            throw r4     // Catch: java.lang.Throwable -> L4e
        L64:
            r5.f1076g = r0
            boolean r0 = r5.f1079j
            if (r0 == 0) goto L6f
            r5.f1079j = r2
            r5.m1225r()
        L6f:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p028D0.C0284d.close():void");
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: m */
    public Uri mo1220m() {
        return this.f1075f;
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: o */
    public long mo1221o(C0291k c0291k) throws a {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        try {
            Uri uriNormalizeScheme = c0291k.f1091a.normalizeScheme();
            this.f1075f = uriNormalizeScheme;
            m1226s(c0291k);
            if (Objects.equals(uriNormalizeScheme.getScheme(), "content")) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("android.provider.extra.ACCEPT_ORIGINAL_MEDIA_FORMAT", true);
                assetFileDescriptorOpenAssetFileDescriptor = this.f1074e.openTypedAssetFileDescriptor(uriNormalizeScheme, "*/*", bundle);
            } else {
                assetFileDescriptorOpenAssetFileDescriptor = this.f1074e.openAssetFileDescriptor(uriNormalizeScheme, "r");
            }
            this.f1076g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new a(new IOException("Could not open file descriptor for: " + uriNormalizeScheme), 2000);
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f1077h = fileInputStream;
            if (length != -1 && c0291k.f1097g > length) {
                throw new a(null, 2008);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(c0291k.f1097g + startOffset) - startOffset;
            if (jSkip != c0291k.f1097g) {
                throw new a(null, 2008);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.f1078i = -1L;
                } else {
                    long jPosition = size - channel.position();
                    this.f1078i = jPosition;
                    if (jPosition < 0) {
                        throw new a(null, 2008);
                    }
                }
            } else {
                long j8 = length - jSkip;
                this.f1078i = j8;
                if (j8 < 0) {
                    throw new a(null, 2008);
                }
            }
            long jMin = c0291k.f1098h;
            if (jMin != -1) {
                long j9 = this.f1078i;
                if (j9 != -1) {
                    jMin = Math.min(j9, jMin);
                }
                this.f1078i = jMin;
            }
            this.f1079j = true;
            m1227t(c0291k);
            long j10 = c0291k.f1098h;
            return j10 != -1 ? j10 : this.f1078i;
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
        long j8 = this.f1078i;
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
        int i10 = ((FileInputStream) AbstractC0144e0.m396i(this.f1077h)).read(bArr, i8, i9);
        if (i10 == -1) {
            return -1;
        }
        long j9 = this.f1078i;
        if (j9 != -1) {
            this.f1078i = j9 - ((long) i10);
        }
        m1224q(i10);
        return i10;
    }
}
