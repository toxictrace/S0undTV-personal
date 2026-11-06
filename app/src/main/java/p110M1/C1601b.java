package p110M1;

import android.os.Build;
import android.os.ext.SdkExtensions;

/* JADX INFO: renamed from: M1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1601b {

    /* JADX INFO: renamed from: a */
    public static final C1601b f6913a = new C1601b();

    /* JADX INFO: renamed from: M1.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f6914a = new a();

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final int m7504a() {
            return SdkExtensions.getExtensionVersion(31);
        }
    }

    /* JADX INFO: renamed from: M1.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f6915a = new b();

        private b() {
        }

        /* JADX INFO: renamed from: a */
        public final int m7505a() {
            return SdkExtensions.getExtensionVersion(1000000);
        }
    }

    private C1601b() {
    }

    /* JADX INFO: renamed from: a */
    public final int m7502a() {
        if (Build.VERSION.SDK_INT >= 33) {
            return b.f6915a.m7505a();
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public final int m7503b() {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 == 31 || i8 == 32) {
            return a.f6914a.m7504a();
        }
        return 0;
    }
}
