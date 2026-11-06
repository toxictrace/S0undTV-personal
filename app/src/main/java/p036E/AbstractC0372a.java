package p036E;

import android.content.pm.PackageInfo;
import android.os.Build;

/* JADX INFO: renamed from: E.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0372a {

    /* JADX INFO: renamed from: E.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {
        /* JADX INFO: renamed from: a */
        static long m1640a(PackageInfo packageInfo) {
            return packageInfo.getLongVersionCode();
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m1639a(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? a.m1640a(packageInfo) : packageInfo.versionCode;
    }
}
