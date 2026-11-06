package p165S2;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;

/* JADX INFO: renamed from: S2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2327c {
    /* JADX INFO: renamed from: a */
    public static boolean m10843a(Uri uri) {
        if (!m10846d(uri)) {
            return false;
        }
        for (String str : uri.getPathSegments()) {
            if (str != null && str.startsWith("picker")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m10844b(Uri uri) {
        return m10846d(uri) && !m10849g(uri);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m10845c() {
        return Build.VERSION.SDK_INT >= 30 && SdkExtensions.getExtensionVersion(30) >= 17;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m10846d(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: e */
    public static boolean m10847e(Uri uri) {
        return m10846d(uri) && m10849g(uri);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m10848f(int i8, int i9) {
        return i8 != Integer.MIN_VALUE && i9 != Integer.MIN_VALUE && i8 <= 512 && i9 <= 384;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m10849g(Uri uri) {
        return uri.getPathSegments().contains("video");
    }

    /* JADX INFO: renamed from: h */
    public static AssetFileDescriptor m10850h(Uri uri, ContentResolver contentResolver) {
        return MediaStore.openAssetFileDescriptor(contentResolver, uri, "r", null);
    }
}
