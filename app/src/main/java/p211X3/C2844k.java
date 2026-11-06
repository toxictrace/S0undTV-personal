package p211X3;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.util.AbstractC4474i;
import p018C.AbstractC0224m;
import p239a4.AbstractC3260m0;
import p282e4.C5986e;

/* JADX INFO: renamed from: X3.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2844k {

    /* JADX INFO: renamed from: a */
    public static final int f11886a = AbstractC2847n.f11890a;

    /* JADX INFO: renamed from: b */
    private static final C2844k f11887b = new C2844k();

    C2844k() {
    }

    /* JADX INFO: renamed from: f */
    public static C2844k m13370f() {
        return f11887b;
    }

    /* JADX INFO: renamed from: a */
    public int m13371a(Context context) {
        return AbstractC2847n.m13375a(context);
    }

    /* JADX INFO: renamed from: b */
    public Intent mo13352b(Context context, int i8, String str) {
        if (i8 != 1 && i8 != 2) {
            if (i8 != 3) {
                return null;
            }
            int i9 = AbstractC3260m0.f13224c;
            Uri uriFromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(uriFromParts);
            return intent;
        }
        if (context != null && AbstractC4474i.m23452d(context)) {
            int i10 = AbstractC3260m0.f13224c;
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("gcore_");
        sb.append(f11886a);
        sb.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append("-");
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append("-");
        if (context != null) {
            try {
                sb.append(C5986e.m30038a(context).m30035d(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String string = sb.toString();
        int i11 = AbstractC3260m0.f13224c;
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder builderAppendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!TextUtils.isEmpty(string)) {
            builderAppendQueryParameter.appendQueryParameter("pcampaignid", string);
        }
        intent3.setData(builderAppendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(524288);
        return intent3;
    }

    /* JADX INFO: renamed from: c */
    public PendingIntent mo13353c(Context context, int i8, int i9) {
        return m13372d(context, i8, i9, null);
    }

    /* JADX INFO: renamed from: d */
    public PendingIntent m13372d(Context context, int i8, int i9, String str) {
        Intent intentMo13352b = mo13352b(context, i8, str);
        if (intentMo13352b == null) {
            return null;
        }
        return AbstractC0224m.m854b(context, i9, intentMo13352b, 134217728, false);
    }

    /* JADX INFO: renamed from: e */
    public String mo13354e(int i8) {
        return AbstractC2847n.m13376b(i8);
    }

    /* JADX INFO: renamed from: g */
    public int mo13355g(Context context) {
        return mo13356h(context, f11886a);
    }

    /* JADX INFO: renamed from: h */
    public int mo13356h(Context context, int i8) {
        int iM13379e = AbstractC2847n.m13379e(context, i8);
        if (AbstractC2847n.m13380f(context, iM13379e)) {
            return 18;
        }
        return iM13379e;
    }

    /* JADX INFO: renamed from: i */
    public boolean m13373i(Context context, String str) {
        return AbstractC2847n.m13384j(context, str);
    }

    /* JADX INFO: renamed from: j */
    public boolean mo13357j(int i8) {
        return AbstractC2847n.m13382h(i8);
    }
}
