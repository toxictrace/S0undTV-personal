package p099L;

import android.os.Build;
import android.os.ext.SdkExtensions;

/* JADX INFO: renamed from: L.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1495c {

    /* JADX INFO: renamed from: a */
    public static final C1495c f6151a = new C1495c();

    /* JADX INFO: renamed from: b */
    public static final int f6152b;

    /* JADX INFO: renamed from: c */
    public static final int f6153c;

    /* JADX INFO: renamed from: d */
    public static final int f6154d;

    /* JADX INFO: renamed from: e */
    public static final int f6155e;

    /* JADX INFO: renamed from: L.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f6156a = new a();

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final int m6975a(int i8) {
            return SdkExtensions.getExtensionVersion(i8);
        }
    }

    static {
        int i8 = Build.VERSION.SDK_INT;
        f6152b = i8 >= 30 ? a.f6156a.m6975a(30) : 0;
        f6153c = i8 >= 30 ? a.f6156a.m6975a(31) : 0;
        f6154d = i8 >= 30 ? a.f6156a.m6975a(33) : 0;
        f6155e = i8 >= 30 ? a.f6156a.m6975a(1000000) : 0;
    }

    private C1495c() {
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m6974a() {
        return Build.VERSION.SDK_INT >= 36 && AbstractC1494b.m6973a() >= 3600001;
    }
}
