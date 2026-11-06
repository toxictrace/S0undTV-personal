package p192V2;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: V2.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2599f extends AbstractC2597d {

    /* JADX INFO: renamed from: V2.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements AbstractC2597d.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f11024a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f11025b;

        a(Context context, String str) {
            this.f11024a = context;
            this.f11025b = str;
        }

        @Override // p192V2.AbstractC2597d.a
        /* JADX INFO: renamed from: a */
        public File mo12271a() {
            File cacheDir = this.f11024a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f11025b != null ? new File(cacheDir, this.f11025b) : cacheDir;
        }
    }

    public C2599f(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public C2599f(Context context, String str, long j8) {
        super(new a(context, str), j8);
    }
}
