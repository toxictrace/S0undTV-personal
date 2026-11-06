package p233Z7;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.internal.platform.C6833d;
import p276d8.AbstractC5900N;
import p276d8.InterfaceC5921e0;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: Z7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3124a extends AbstractC3125b {

    /* JADX INFO: renamed from: h */
    public static final a f12859h = new a(null);

    /* JADX INFO: renamed from: i */
    private static final String f12860i = "PublicSuffixDatabase.list";

    /* JADX INFO: renamed from: g */
    private final String f12861g;

    /* JADX INFO: renamed from: Z7.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C3124a(String str) {
        AbstractC6232n.m31003e(str, "path");
        this.f12861g = str;
    }

    @Override // p233Z7.AbstractC3125b
    /* JADX INFO: renamed from: e */
    public InterfaceC5921e0 mo14231e() throws IOException {
        Context contextM32672b = C6833d.f29725a.m32672b();
        AssetManager assets = contextM32672b != null ? contextM32672b.getAssets() : null;
        if (assets == null) {
            if (Build.FINGERPRINT == null) {
                throw new IOException("Platform applicationContext not initialized. Possibly running Android unit test without Robolectric. Android tests should run with Robolectric and call OkHttp.initialize before test");
            }
            throw new IOException("Platform applicationContext not initialized. Startup Initializer possibly disabled, call OkHttp.initialize before test.");
        }
        InputStream inputStreamOpen = assets.open(mo14230d());
        AbstractC6232n.m31002d(inputStreamOpen, "open(...)");
        return AbstractC5900N.m29572l(inputStreamOpen);
    }

    @Override // p233Z7.AbstractC3125b
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public String mo14230d() {
        return this.f12861g;
    }

    public /* synthetic */ C3124a(String str, int i8, AbstractC6226h abstractC6226h) {
        this((i8 & 1) != 0 ? f12860i : str);
    }
}
