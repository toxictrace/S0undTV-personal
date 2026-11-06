package p252b5;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import java.util.List;
import p221Y4.C2968f;

/* JADX INFO: renamed from: b5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4282b {

    /* JADX INFO: renamed from: a */
    public final String f20016a;

    /* JADX INFO: renamed from: b */
    public final String f20017b;

    /* JADX INFO: renamed from: c */
    public final List f20018c;

    /* JADX INFO: renamed from: d */
    public final String f20019d;

    /* JADX INFO: renamed from: e */
    public final String f20020e;

    /* JADX INFO: renamed from: f */
    public final String f20021f;

    /* JADX INFO: renamed from: g */
    public final String f20022g;

    /* JADX INFO: renamed from: h */
    public final C2968f f20023h;

    public C4282b(String str, String str2, List list, String str3, String str4, String str5, String str6, C2968f c2968f) {
        this.f20016a = str;
        this.f20017b = str2;
        this.f20018c = list;
        this.f20019d = str3;
        this.f20020e = str4;
        this.f20021f = str5;
        this.f20022g = str6;
        this.f20023h = c2968f;
    }

    /* JADX INFO: renamed from: a */
    public static C4282b m22461a(Context context, C4266L c4266l, String str, String str2, List list, C2968f c2968f) {
        String packageName = context.getPackageName();
        String strM22437g = c4266l.m22437g();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        String strM22462b = m22462b(packageInfo);
        String str3 = packageInfo.versionName;
        if (str3 == null) {
            str3 = "0.0";
        }
        return new C4282b(str, str2, list, strM22437g, packageName, strM22462b, str3, c2968f);
    }

    /* JADX INFO: renamed from: b */
    private static String m22462b(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : Integer.toString(packageInfo.versionCode);
    }
}
