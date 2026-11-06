package p115M6;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import androidx.preference.C4032f;
import com.s0und.s0undtv.AbstractC5838j;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: M6.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1617G {
    /* JADX INFO: renamed from: a */
    public static String m7606a(Context context) {
        try {
            SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(context);
            String string = sharedPreferencesM20542c.getString("pref_ui_language", null);
            if (string != null) {
                return string;
            }
            String strM7607b = m7607b(context);
            sharedPreferencesM20542c.edit().putString("pref_ui_language", strM7607b).apply();
            return strM7607b;
        } catch (Exception unused) {
            return "en";
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m7607b(Context context) {
        List listAsList = Arrays.asList(context.getResources().getStringArray(AbstractC5838j.f25661a));
        Configuration configuration = Resources.getSystem().getConfiguration();
        String strM7608c = m7608c(Build.VERSION.SDK_INT >= 24 ? configuration.getLocales().get(0) : configuration.locale, listAsList);
        return strM7608c != null ? strM7608c : "en";
    }

    /* JADX INFO: renamed from: c */
    private static String m7608c(Locale locale, List list) {
        String language;
        String country = locale.getCountry();
        String language2 = locale.getLanguage();
        language2.getClass();
        switch (language2) {
            case "es":
                if (!country.isEmpty() && !country.equals("ES")) {
                    language = "es-419";
                    break;
                } else {
                    language = "es-ES";
                    break;
                }
                break;
            case "id":
                language = "in";
                break;
            case "nn":
            case "no":
                language = "nb";
                break;
            case "pt":
                if (!country.equals("PT")) {
                    language = "pt-BR";
                    break;
                } else {
                    language = "pt-PT";
                    break;
                }
                break;
            case "zh":
                if (!locale.getScript().equals("Hant") && !country.equals("TW") && !country.equals("HK") && !country.equals("MO")) {
                    language = "zh-CN";
                    break;
                } else {
                    language = "zh-TW";
                    break;
                }
                break;
            default:
                language = locale.getLanguage();
                break;
        }
        if (list.contains(language)) {
            return language;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static Context m7609d(Context context) {
        if (context == null) {
            return null;
        }
        Locale localeForLanguageTag = Locale.forLanguageTag(m7606a(context));
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(localeForLanguageTag);
        if (Build.VERSION.SDK_INT >= 24) {
            AbstractC1616F.m7605a();
            configuration.setLocales(AbstractC1615E.m7604a(new Locale[]{localeForLanguageTag}));
        }
        return context.createConfigurationContext(configuration);
    }
}
