package com.s0und.s0undtv.helpers;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.C4032f;
import java.util.List;
import p115M6.AbstractC1640c;
import p115M6.AbstractC1642e;
import p160R6.C2280l;
import p169S6.AbstractC2364j;
import p169S6.AbstractC2370p;
import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: com.s0und.s0undtv.helpers.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5834f {

    /* JADX INFO: renamed from: a */
    public static final C5834f f25650a = new C5834f();

    /* JADX INFO: renamed from: com.s0und.s0undtv.helpers.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private enum a {
        CHANNEL,
        CATEGORY;


        /* JADX INFO: renamed from: q */
        private static final /* synthetic */ InterfaceC2980a f25654q = AbstractC2981b.m13799a(m29350b());
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.helpers.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f25655a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.CHANNEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.CATEGORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f25655a = iArr;
        }
    }

    private C5834f() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m29338a(Context context) {
        try {
            SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(context);
            if (sharedPreferencesM20542c != null) {
                String string = sharedPreferencesM20542c.getString("pref_filtering_channels", "");
                String string2 = sharedPreferencesM20542c.getString("pref_filtering_categories", "");
                boolean z8 = sharedPreferencesM20542c.getBoolean("pref_filtering_use_filtering", false);
                boolean z9 = sharedPreferencesM20542c.getBoolean("pref_filtering_reruns", false);
                AbstractC1640c.f7068R = z8;
                AbstractC6232n.m31000b(string);
                AbstractC1640c.f7069S = (String[]) AbstractC6817n.m32506H0(string, new String[]{";"}, false, 0, 6, null).toArray(new String[0]);
                AbstractC6232n.m31000b(string2);
                AbstractC1640c.f7070T = (String[]) AbstractC6817n.m32506H0(string2, new String[]{";"}, false, 0, 6, null).toArray(new String[0]);
                AbstractC1640c.f7071U = z9;
                String[] strArr = AbstractC1640c.f7069S;
                if (strArr != null && strArr.length == 1 && AbstractC6232n.m30999a(strArr[0], "")) {
                    AbstractC1640c.f7069S = null;
                }
                String[] strArr2 = AbstractC1640c.f7070T;
                if (strArr2 != null && strArr2.length == 1 && AbstractC6232n.m30999a(strArr2[0], "")) {
                    AbstractC1640c.f7070T = null;
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m29339b(Context context, a aVar, String str) {
        try {
            SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(context);
            if (sharedPreferencesM20542c == null) {
                return;
            }
            String string = sharedPreferencesM20542c.getString("pref_filtering_channels", "");
            String string2 = sharedPreferencesM20542c.getString("pref_filtering_categories", "");
            SharedPreferences.Editor editorEdit = sharedPreferencesM20542c.edit();
            int i8 = b.f25655a[aVar.ordinal()];
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new C2280l();
                }
                if (string2 == null) {
                    return;
                } else {
                    editorEdit.putString("pref_filtering_categories", m29340c(string2, str));
                }
            } else if (string == null) {
                return;
            } else {
                editorEdit.putString("pref_filtering_channels", m29340c(string, str));
            }
            editorEdit.apply();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: c */
    private final String m29340c(String str, String str2) {
        if (str == null || str.length() == 0) {
            return str2;
        }
        List listM0 = AbstractC2370p.m11091m0(AbstractC6817n.m32506H0(str, new String[]{";"}, false, 0, 6, null));
        listM0.add(str2);
        return AbstractC2370p.m11073U(listM0, ";", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: d */
    public static final void m29341d(Context context, String str) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(str, "name");
        f25650a.m29339b(context, a.CATEGORY, str);
    }

    /* JADX INFO: renamed from: e */
    public static final void m29342e(Context context, String str) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(str, "name");
        f25650a.m29339b(context, a.CHANNEL, str);
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m29343f(String str) {
        AbstractC6232n.m31003e(str, "name");
        String[] strArr = AbstractC1640c.f7070T;
        if (strArr == null) {
            return false;
        }
        AbstractC6232n.m31002d(strArr, "FILTER_CATEGORIES");
        return AbstractC2364j.m11025z(strArr, str);
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m29344g(String str) {
        AbstractC6232n.m31003e(str, "name");
        String[] strArr = AbstractC1640c.f7069S;
        if (strArr == null) {
            return false;
        }
        AbstractC6232n.m31002d(strArr, "FILTER_CHANNELS");
        return AbstractC2364j.m11025z(strArr, str);
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m29345h(String str) {
        AbstractC6232n.m31003e(str, "streamType");
        return AbstractC1640c.f7071U && AbstractC6232n.m30999a(str, "rerun");
    }

    /* JADX INFO: renamed from: i */
    public static final void m29346i(Context context, String str) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(str, "name");
        f25650a.m29349l(context, a.CATEGORY, str);
    }

    /* JADX INFO: renamed from: j */
    public static final void m29347j(Context context, String str) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(str, "name");
        f25650a.m29349l(context, a.CHANNEL, str);
    }

    /* JADX INFO: renamed from: k */
    private final String m29348k(String str, String str2) {
        if (str == null || str.length() == 0) {
            return str;
        }
        List listM0 = AbstractC2370p.m11091m0(AbstractC6817n.m32506H0(str, new String[]{";"}, false, 0, 6, null));
        listM0.remove(str2);
        return AbstractC2370p.m11073U(listM0, ";", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: l */
    private final void m29349l(Context context, a aVar, String str) {
        try {
            SharedPreferences sharedPreferencesM20542c = C4032f.m20542c(context);
            if (sharedPreferencesM20542c == null) {
                return;
            }
            String string = sharedPreferencesM20542c.getString("pref_filtering_channels", "");
            String string2 = sharedPreferencesM20542c.getString("pref_filtering_categories", "");
            SharedPreferences.Editor editorEdit = sharedPreferencesM20542c.edit();
            int i8 = b.f25655a[aVar.ordinal()];
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new C2280l();
                }
                if (string2 == null) {
                    return;
                } else {
                    editorEdit.putString("pref_filtering_categories", m29348k(string2, str));
                }
            } else if (string == null) {
                return;
            } else {
                editorEdit.putString("pref_filtering_channels", m29348k(string, str));
            }
            editorEdit.apply();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }
}
