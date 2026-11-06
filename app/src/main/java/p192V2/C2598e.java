package p192V2;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import p120N2.C1745b;
import p156R2.InterfaceC2253f;

/* JADX INFO: renamed from: V2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2598e implements InterfaceC2594a {

    /* JADX INFO: renamed from: b */
    private final File f11019b;

    /* JADX INFO: renamed from: c */
    private final long f11020c;

    /* JADX INFO: renamed from: d */
    private final boolean f11021d;

    /* JADX INFO: renamed from: f */
    private C1745b f11023f;

    /* JADX INFO: renamed from: e */
    private final C2596c f11022e = new C2596c();

    /* JADX INFO: renamed from: a */
    private final C2603j f11018a = new C2603j();

    protected C2598e(File file, long j8, boolean z8) {
        this.f11019b = file;
        this.f11020c = j8;
        this.f11021d = z8;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC2594a m12272c(File file, long j8) {
        return new C2598e(file, j8, true);
    }

    /* JADX INFO: renamed from: d */
    private synchronized C1745b m12273d() {
        try {
            if (this.f11023f == null) {
                this.f11023f = C1745b.m8314k0(this.f11019b, 1, 1, this.f11020c, this.f11021d);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f11023f;
    }

    @Override // p192V2.InterfaceC2594a
    /* JADX INFO: renamed from: a */
    public void mo12265a(InterfaceC2253f interfaceC2253f, InterfaceC2594a.b bVar) {
        String strM12294b = this.f11018a.m12294b(interfaceC2253f);
        this.f11022e.m12267a(strM12294b);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strM12294b + " for for Key: " + interfaceC2253f);
            }
            try {
                C1745b c1745bM12273d = m12273d();
                if (c1745bM12273d.m8323y0(strM12294b) == null) {
                    C1745b.c cVarM8322c0 = c1745bM12273d.m8322c0(strM12294b);
                    if (cVarM8322c0 == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: " + strM12294b);
                    }
                    try {
                        if (bVar.mo11402a(cVarM8322c0.m8330f(0))) {
                            cVarM8322c0.m8329e();
                        }
                        cVarM8322c0.m8328b();
                    } catch (Throwable th) {
                        cVarM8322c0.m8328b();
                        throw th;
                    }
                }
            } catch (IOException e9) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e9);
                }
            }
            this.f11022e.m12268b(strM12294b);
        } catch (Throwable th2) {
            this.f11022e.m12268b(strM12294b);
            throw th2;
        }
    }

    @Override // p192V2.InterfaceC2594a
    /* JADX INFO: renamed from: b */
    public File mo12266b(InterfaceC2253f interfaceC2253f) {
        String strM12294b = this.f11018a.m12294b(interfaceC2253f);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strM12294b + " for for Key: " + interfaceC2253f);
        }
        try {
            C1745b.e eVarM8323y0 = m12273d().m8323y0(strM12294b);
            if (eVarM8323y0 != null) {
                return eVarM8323y0.m8345a(0);
            }
            return null;
        } catch (IOException e9) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e9);
            return null;
        }
    }
}
