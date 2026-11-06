package p260c3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import java.util.List;
import p156R2.C2255h;
import p156R2.C2256i;
import p156R2.InterfaceC2258k;
import p174T2.InterfaceC2453x;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: c3.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4340l implements InterfaceC2258k {

    /* JADX INFO: renamed from: b */
    public static final C2255h f20233b = C2255h.m10634e("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");

    /* JADX INFO: renamed from: a */
    private final Context f20234a;

    public C4340l(Context context) {
        this.f20234a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: d */
    private Context m22763d(Uri uri, String str) {
        if (str.equals(this.f20234a.getPackageName())) {
            return this.f20234a;
        }
        try {
            return this.f20234a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e9) {
            if (str.contains(this.f20234a.getPackageName())) {
                return this.f20234a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e9);
        }
    }

    /* JADX INFO: renamed from: e */
    private int m22764e(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e9) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e9);
        }
    }

    /* JADX INFO: renamed from: f */
    private int m22765f(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, "android");
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    /* JADX INFO: renamed from: g */
    private int m22766g(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return m22765f(context, uri);
        }
        if (pathSegments.size() == 1) {
            return m22764e(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2453x mo10067b(Uri uri, int i8, int i9, C2256i c2256i) {
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            Context contextM22763d = m22763d(uri, authority);
            int iM22766g = m22766g(contextM22763d, uri);
            Resources.Theme theme = ((String) AbstractC6725k.m32302e(authority)).equals(this.f20234a.getPackageName()) ? (Resources.Theme) c2256i.m10640c(f20233b) : null;
            return C4339k.m22762f(theme == null ? AbstractC4337i.m22757b(this.f20234a, contextM22763d, iM22766g) : AbstractC4337i.m22756a(this.f20234a, iM22766g, theme));
        }
        throw new IllegalStateException("Package name for " + uri + " is null or empty");
    }

    @Override // p156R2.InterfaceC2258k
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public boolean mo10066a(Uri uri, C2256i c2256i) {
        String scheme = uri.getScheme();
        return scheme != null && scheme.equals("android.resource");
    }
}
