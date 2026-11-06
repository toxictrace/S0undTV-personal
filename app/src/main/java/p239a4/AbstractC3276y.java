package p239a4;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.util.AbstractC4474i;
import java.util.Locale;
import org.joda.time.DateTimeConstants;
import p099L.AbstractC1498f;
import p202W3.AbstractC2684b;
import p211X3.AbstractC2846m;
import p211X3.AbstractC2849p;
import p282e4.C5986e;
import p408s.C7176p;

/* JADX INFO: renamed from: a4.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3276y {

    /* JADX INFO: renamed from: a */
    private static final C7176p f13243a = new C7176p();

    /* JADX INFO: renamed from: b */
    private static Locale f13244b;

    /* JADX INFO: renamed from: a */
    public static String m14671a(Context context) {
        String packageName = context.getPackageName();
        try {
            return C5986e.m30038a(context).m30034c(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m14672b(Context context, int i8) {
        Resources resources = context.getResources();
        if (i8 == 1) {
            return resources.getString(AbstractC2684b.f11296d);
        }
        if (i8 != 2) {
            return i8 != 3 ? resources.getString(R.string.ok) : resources.getString(AbstractC2684b.f11293a);
        }
        return resources.getString(AbstractC2684b.f11302j);
    }

    /* JADX INFO: renamed from: c */
    public static String m14673c(Context context, int i8) {
        Resources resources = context.getResources();
        String strM14671a = m14671a(context);
        if (i8 == 1) {
            return resources.getString(AbstractC2684b.f11297e, strM14671a);
        }
        if (i8 == 2) {
            return AbstractC4474i.m23452d(context) ? resources.getString(AbstractC2684b.f11306n) : resources.getString(AbstractC2684b.f11303k, strM14671a);
        }
        if (i8 == 3) {
            return resources.getString(AbstractC2684b.f11294b, strM14671a);
        }
        if (i8 == 5) {
            return m14677g(context, "common_google_play_services_invalid_account_text", strM14671a);
        }
        if (i8 == 7) {
            return m14677g(context, "common_google_play_services_network_error_text", strM14671a);
        }
        if (i8 == 9) {
            return resources.getString(AbstractC2684b.f11301i, strM14671a);
        }
        if (i8 == 20) {
            return m14677g(context, "common_google_play_services_restricted_profile_text", strM14671a);
        }
        switch (i8) {
            case 16:
                return m14677g(context, "common_google_play_services_api_unavailable_text", strM14671a);
            case 17:
                return m14677g(context, "common_google_play_services_sign_in_failed_text", strM14671a);
            case 18:
                return resources.getString(AbstractC2684b.f11305m, strM14671a);
            default:
                return resources.getString(AbstractC2849p.f11898a, strM14671a);
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m14674d(Context context, int i8) {
        return (i8 == 6 || i8 == 19) ? m14677g(context, "common_google_play_services_resolution_required_text", m14671a(context)) : m14673c(context, i8);
    }

    /* JADX INFO: renamed from: e */
    public static String m14675e(Context context, int i8) {
        String strM14678h = i8 == 6 ? m14678h(context, "common_google_play_services_resolution_required_title") : m14676f(context, i8);
        return strM14678h == null ? context.getResources().getString(AbstractC2684b.f11300h) : strM14678h;
    }

    /* JADX INFO: renamed from: f */
    public static String m14676f(Context context, int i8) {
        Resources resources = context.getResources();
        switch (i8) {
            case 1:
                return resources.getString(AbstractC2684b.f11298f);
            case 2:
                return resources.getString(AbstractC2684b.f11304l);
            case 3:
                return resources.getString(AbstractC2684b.f11295c);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return m14678h(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return m14678h(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case DateTimeConstants.SEPTEMBER /* 9 */:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case DateTimeConstants.OCTOBER /* 10 */:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case DateTimeConstants.NOVEMBER /* 11 */:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case DateTimeConstants.DECEMBER /* 12 */:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                Log.e("GoogleApiAvailability", "Unexpected error code " + i8);
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return m14678h(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return m14678h(context, "common_google_play_services_restricted_profile_title");
        }
    }

    /* JADX INFO: renamed from: g */
    private static String m14677g(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String strM14678h = m14678h(context, str);
        if (strM14678h == null) {
            strM14678h = resources.getString(AbstractC2849p.f11898a);
        }
        return String.format(resources.getConfiguration().locale, strM14678h, str2);
    }

    /* JADX INFO: renamed from: h */
    private static String m14678h(Context context, String str) {
        C7176p c7176p = f13243a;
        synchronized (c7176p) {
            try {
                Locale localeM6987c = AbstractC1498f.m6980a(context.getResources().getConfiguration()).m6987c(0);
                if (!localeM6987c.equals(f13244b)) {
                    c7176p.clear();
                    f13244b = localeM6987c;
                }
                String str2 = (String) c7176p.get(str);
                if (str2 != null) {
                    return str2;
                }
                Resources resourcesM13374c = AbstractC2846m.m13374c(context);
                if (resourcesM13374c == null) {
                    return null;
                }
                int identifier = resourcesM13374c.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    Log.w("GoogleApiAvailability", "Missing resource: " + str);
                    return null;
                }
                String string = resourcesM13374c.getString(identifier);
                if (!TextUtils.isEmpty(string)) {
                    c7176p.put(str, string);
                    return string;
                }
                Log.w("GoogleApiAvailability", "Got empty resource: " + str);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
